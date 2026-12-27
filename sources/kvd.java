// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kvd {
    public long a;
    public boolean b;
    public final ArrayList c;
    public final ArrayList d;
    public final byte e;
    public boolean f;
    public float g;
    public float h;

    /* JADX WARN: Multi-variable type inference failed */
    public kvd(int i) {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = i;
        for (int i2 = 0; i2 < i; i2++) {
            this.d.add(new jvd());
        }
    }

    public final void a(float f, float f2, Canvas canvas, Paint paint, RectF rectF) {
        jvd jvdVar;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            jvd jvdVar2 = (jvd) arrayList.get(i2);
            paint.setAlpha((int) (jvdVar2.f * 255.0f * f2));
            canvas.drawPoint(jvdVar2.a, jvdVar2.b, paint);
        }
        double d = (f - 90.0f) * 0.017453292519943295d;
        double sin = Math.sin(d);
        double d2 = -Math.cos(d);
        double width = rectF.width() / 2.0f;
        float centerX = (float) (((-d2) * width) + rectF.centerX());
        float centerY = (float) ((width * sin) + rectF.centerY());
        ArrayList arrayList2 = this.d;
        boolean z = true;
        int j = Utilities.j(arrayList2.size() / 12, 3, 1);
        int i3 = 0;
        while (i3 < j) {
            if (arrayList2.isEmpty()) {
                jvdVar = new jvd();
            } else {
                jvdVar = (jvd) arrayList2.get(i);
                arrayList2.remove(i);
            }
            if (this.b && this.f) {
                float f3 = (i3 + 1) / j;
                jvdVar.a = an.V1(this.g, centerX, f3);
                jvdVar.b = an.V1(this.h, centerY, f3);
            } else {
                jvdVar.a = centerX;
                jvdVar.b = centerY;
            }
            SecureRandom secureRandom = Utilities.b;
            double d3 = sin;
            double nextInt = (secureRandom.nextInt(q28.V1) - 70) * 0.017453292519943295d;
            if (nextInt < 0.0d) {
                nextInt += 6.283185307179586d;
            }
            jvdVar.c = (float) ((Math.cos(nextInt) * d3) - (Math.sin(nextInt) * d2));
            double sin2 = Math.sin(nextInt) * d3;
            double d4 = nextInt;
            jvd jvdVar3 = jvdVar;
            jvdVar3.d = (float) g09.d(d4, d2, sin2);
            jvdVar3.f = 1.0f;
            jvdVar3.h = 0.0f;
            if (this.b) {
                jvdVar3.g = secureRandom.nextInt(q28.d3) + 600;
                jvdVar3.e = (secureRandom.nextFloat() * 20.0f) + 30.0f;
            } else {
                jvdVar3.g = secureRandom.nextInt(100) + 400;
                jvdVar3.e = (secureRandom.nextFloat() * 4.0f) + 20.0f;
            }
            arrayList.add(jvdVar3);
            i3++;
            sin = d3;
            i = 0;
            z = true;
        }
        this.f = z;
        this.g = centerX;
        this.h = centerY;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long min = Math.min(20L, elapsedRealtime - this.a);
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            jvd jvdVar4 = (jvd) arrayList.get(i4);
            float f4 = jvdVar4.h;
            float f5 = jvdVar4.g;
            if (f4 >= f5) {
                if (arrayList2.size() < this.e) {
                    arrayList2.add(jvdVar4);
                }
                arrayList.remove(i4);
                i4--;
                size2--;
            } else {
                jvdVar4.f = 1.0f - an.F.getInterpolation(f4 / f5);
                float f6 = jvdVar4.a;
                float f7 = jvdVar4.c;
                float f8 = jvdVar4.e;
                float f9 = min;
                jvdVar4.a = cz6.c(f7 * f8, f9, 200.0f, f6);
                jvdVar4.b = (((jvdVar4.d * f8) * f9) / 200.0f) + jvdVar4.b;
                jvdVar4.h += f9;
            }
            i4++;
        }
        this.a = elapsedRealtime;
    }

    public kvd() {
        this(40);
    }
}
