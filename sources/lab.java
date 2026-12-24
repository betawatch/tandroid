// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class lab extends v6b {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public lab(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // v6b
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        u6b u6bVar = new u6b(this.s);
        this.a = u6bVar;
        u6bVar.N = xw7.p1;
        int i3 = 0;
        u6bVar.L = false;
        u6bVar.G = false;
        u6bVar.J = true;
        u6bVar.H = true;
        u6bVar.I = false;
        u6bVar.m = true;
        u6bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            u6bVar.k = bm.M(24.0f);
        }
        this.r = new Paint[b == 2 ? 40 : 20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i3 >= paintArr.length) {
                break;
            }
            paintArr[i3] = new Paint(1);
            if (b == 2) {
                if (i3 >= 20) {
                    f2 = (i3 - 20) / 19.0f;
                    i = -1005568;
                    i2 = -2062336;
                } else if (i3 % 5 == 0) {
                    f = -2340;
                } else {
                    f2 = i3 / 19.0f;
                    i = -10645;
                    i2 = -20165;
                }
                f = fp2.f(f2, i, i2);
            } else {
                f = fp2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        u6b u6bVar2 = this.a;
        u6bVar2.l = new w22(this, (byte) 10);
        u6bVar2.r = (byte) 17;
        u6bVar2.s = (byte) 18;
        u6bVar2.t = (byte) 19;
        if (b == 2) {
            u6bVar2.M = true;
            u6bVar2.r = (byte) 9;
            u6bVar2.s = (byte) 11;
            u6bVar2.t = (byte) 13;
            u6bVar2.o = 1.6f;
            u6bVar2.x = (short) 1400;
            u6bVar2.y = (short) 1600;
            u6bVar2.K = true;
        }
        u6bVar2.P = p0c.A6;
        u6bVar2.c();
    }

    @Override // v6b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
