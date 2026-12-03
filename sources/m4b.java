// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class m4b extends x0b {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m4b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // x0b
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        w0b w0bVar = new w0b(this.s);
        this.a = w0bVar;
        w0bVar.N = es7.p1;
        int i3 = 0;
        w0bVar.L = false;
        w0bVar.G = false;
        w0bVar.J = true;
        w0bVar.H = true;
        w0bVar.I = false;
        w0bVar.m = true;
        w0bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            w0bVar.k = pl.M(24.0f);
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
                f = mo2.f(f2, i, i2);
            } else {
                f = mo2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        w0b w0bVar2 = this.a;
        w0bVar2.l = new z22(this, (byte) 9);
        w0bVar2.r = (byte) 17;
        w0bVar2.s = (byte) 18;
        w0bVar2.t = (byte) 19;
        if (b == 2) {
            w0bVar2.M = true;
            w0bVar2.r = (byte) 9;
            w0bVar2.s = (byte) 11;
            w0bVar2.t = (byte) 13;
            w0bVar2.o = 1.6f;
            w0bVar2.x = (short) 1400;
            w0bVar2.y = (short) 1600;
            w0bVar2.K = true;
        }
        w0bVar2.P = wtb.G6;
        w0bVar2.c();
    }

    @Override // x0b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
