// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class iib extends teb {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public iib(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // teb
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        seb sebVar = new seb(this.s);
        this.a = sebVar;
        sebVar.N = j38.p1;
        int i3 = 0;
        sebVar.L = false;
        sebVar.G = false;
        sebVar.J = true;
        sebVar.H = true;
        sebVar.I = false;
        sebVar.m = true;
        sebVar.h = true;
        byte b = this.w;
        if (b == 1) {
            sebVar.k = cn.M(24.0f);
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
                f = or2.f(f2, i, i2);
            } else {
                f = or2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        seb sebVar2 = this.a;
        sebVar2.l = new c52(this, (byte) 10);
        sebVar2.r = (byte) 17;
        sebVar2.s = (byte) 18;
        sebVar2.t = (byte) 19;
        if (b == 2) {
            sebVar2.M = true;
            sebVar2.r = (byte) 9;
            sebVar2.s = (byte) 11;
            sebVar2.t = (byte) 13;
            sebVar2.o = 1.6f;
            sebVar2.x = (short) 1400;
            sebVar2.y = (short) 1600;
            sebVar2.K = true;
        }
        sebVar2.P = l8c.A6;
        sebVar2.c();
    }

    @Override // teb
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
