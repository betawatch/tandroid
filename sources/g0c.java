// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class g0c {
    public long a;
    public boolean b;
    public final ArrayList c;
    public final ArrayList d;
    public final byte e;
    public boolean f;
    public float g;
    public float h;

    /* JADX WARN: Multi-variable type inference failed */
    public g0c(int i) {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = i;
        for (int i2 = 0; i2 < i; i2++) {
            this.d.add(new f0c());
        }
    }

    public final void a(float f, float f2, Canvas canvas, Paint paint, RectF rectF) {
        f0c f0cVar;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            f0c f0cVar2 = (f0c) arrayList.get(i2);
            paint.setAlpha((int) (f0cVar2.f * 255.0f * f2));
            canvas.drawPoint(f0cVar2.a, f0cVar2.b, paint);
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
                f0cVar = new f0c();
            } else {
                f0cVar = (f0c) arrayList2.get(i);
                arrayList2.remove(i);
            }
            if (this.b && this.f) {
                float f3 = (i3 + 1) / j;
                f0cVar.a = pl.T1(this.g, centerX, f3);
                f0cVar.b = pl.T1(this.h, centerY, f3);
            } else {
                f0cVar.a = centerX;
                f0cVar.b = centerY;
            }
            SecureRandom secureRandom = Utilities.b;
            double d3 = sin;
            double nextInt = (secureRandom.nextInt(rt7.V1) - 70) * 0.017453292519943295d;
            if (nextInt < 0.0d) {
                nextInt += 6.283185307179586d;
            }
            f0cVar.c = (float) ((Math.cos(nextInt) * d3) - (Math.sin(nextInt) * d2));
            double sin2 = Math.sin(nextInt) * d3;
            double d4 = nextInt;
            f0c f0cVar3 = f0cVar;
            f0cVar3.d = (float) xq8.d(d4, d2, sin2);
            f0cVar3.f = 1.0f;
            f0cVar3.h = 0.0f;
            if (this.b) {
                f0cVar3.g = secureRandom.nextInt(rt7.d3) + 600;
                f0cVar3.e = (secureRandom.nextFloat() * 20.0f) + 30.0f;
            } else {
                f0cVar3.g = secureRandom.nextInt(100) + 400;
                f0cVar3.e = (secureRandom.nextFloat() * 4.0f) + 20.0f;
            }
            arrayList.add(f0cVar3);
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
            f0c f0cVar4 = (f0c) arrayList.get(i4);
            float f4 = f0cVar4.h;
            float f5 = f0cVar4.g;
            if (f4 >= f5) {
                if (arrayList2.size() < this.e) {
                    arrayList2.add(f0cVar4);
                }
                arrayList.remove(i4);
                i4--;
                size2--;
            } else {
                f0cVar4.f = 1.0f - pl.F.getInterpolation(f4 / f5);
                float f6 = f0cVar4.a;
                float f7 = f0cVar4.c;
                float f8 = f0cVar4.e;
                float f9 = min;
                f0cVar4.a = wx6.d(f7 * f8, f9, 200.0f, f6);
                f0cVar4.b = (((f0cVar4.d * f8) * f9) / 200.0f) + f0cVar4.b;
                f0cVar4.h += f9;
            }
            i4++;
        }
        this.a = elapsedRealtime;
    }

    public g0c() {
        this(40);
    }
}
