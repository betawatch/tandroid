// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l4b extends w0b {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l4b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // w0b
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        v0b v0bVar = new v0b(this.s);
        this.a = v0bVar;
        v0bVar.N = ds7.p1;
        int i3 = 0;
        v0bVar.L = false;
        v0bVar.G = false;
        v0bVar.J = true;
        v0bVar.H = true;
        v0bVar.I = false;
        v0bVar.m = true;
        v0bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            v0bVar.k = ol.M(24.0f);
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
                f = lo2.f(f2, i, i2);
            } else {
                f = lo2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        v0b v0bVar2 = this.a;
        v0bVar2.l = new y22(this, (byte) 9);
        v0bVar2.r = (byte) 17;
        v0bVar2.s = (byte) 18;
        v0bVar2.t = (byte) 19;
        if (b == 2) {
            v0bVar2.M = true;
            v0bVar2.r = (byte) 9;
            v0bVar2.s = (byte) 11;
            v0bVar2.t = (byte) 13;
            v0bVar2.o = 1.6f;
            v0bVar2.x = (short) 1400;
            v0bVar2.y = (short) 1600;
            v0bVar2.K = true;
        }
        v0bVar2.P = wtb.G6;
        v0bVar2.c();
    }

    @Override // w0b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
