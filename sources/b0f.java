// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b0f {
    public long a;
    public boolean b;
    public final ArrayList c;
    public final ArrayList d;
    public final byte e;
    public boolean f;
    public float g;
    public float h;

    /* JADX WARN: Multi-variable type inference failed */
    public b0f(int i) {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = i;
        for (int i2 = 0; i2 < i; i2++) {
            this.d.add(new a0f());
        }
    }

    public final void a(float f, float f2, Canvas canvas, Paint paint, RectF rectF) {
        a0f a0fVar;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            a0f a0fVar2 = (a0f) arrayList.get(i2);
            paint.setAlpha((int) (a0fVar2.f * 255.0f * f2));
            canvas.drawPoint(a0fVar2.a, a0fVar2.b, paint);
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
                a0fVar = new a0f();
            } else {
                a0fVar = (a0f) arrayList2.get(i);
                arrayList2.remove(i);
            }
            if (this.b && this.f) {
                float f3 = (i3 + 1) / j;
                a0fVar.a = pm.V1(this.g, centerX, f3);
                a0fVar.b = pm.V1(this.h, centerY, f3);
            } else {
                a0fVar.a = centerX;
                a0fVar.b = centerY;
            }
            SecureRandom secureRandom = Utilities.b;
            double d3 = sin;
            double nextInt = (secureRandom.nextInt(jq7.V1) - 70) * 0.017453292519943295d;
            if (nextInt < 0.0d) {
                nextInt += 6.283185307179586d;
            }
            a0fVar.c = (float) ((Math.cos(nextInt) * d3) - (Math.sin(nextInt) * d2));
            double sin2 = Math.sin(nextInt) * d3;
            double d4 = nextInt;
            a0f a0fVar3 = a0fVar;
            a0fVar3.d = (float) qm8.d(d4, d2, sin2);
            a0fVar3.f = 1.0f;
            a0fVar3.h = 0.0f;
            if (this.b) {
                a0fVar3.g = secureRandom.nextInt(jq7.d3) + 600;
                a0fVar3.e = (secureRandom.nextFloat() * 20.0f) + 30.0f;
            } else {
                a0fVar3.g = secureRandom.nextInt(100) + 400;
                a0fVar3.e = (secureRandom.nextFloat() * 4.0f) + 20.0f;
            }
            arrayList.add(a0fVar3);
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
            a0f a0fVar4 = (a0f) arrayList.get(i4);
            float f4 = a0fVar4.h;
            float f5 = a0fVar4.g;
            if (f4 >= f5) {
                if (arrayList2.size() < this.e) {
                    arrayList2.add(a0fVar4);
                }
                arrayList.remove(i4);
                i4--;
                size2--;
            } else {
                a0fVar4.f = 1.0f - pm.F.getInterpolation(f4 / f5);
                float f6 = a0fVar4.a;
                float f7 = a0fVar4.c;
                float f8 = a0fVar4.e;
                float f9 = min;
                a0fVar4.a = tm6.f(f7 * f8, f9, 200.0f, f6);
                a0fVar4.b = (((a0fVar4.d * f8) * f9) / 200.0f) + a0fVar4.b;
                a0fVar4.h += f9;
            }
            i4++;
        }
        this.a = elapsedRealtime;
    }

    public b0f() {
        this(40);
    }
}
