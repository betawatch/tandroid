// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cib extends neb {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public cib(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // neb
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        meb mebVar = new meb(this.s);
        this.a = mebVar;
        mebVar.N = e38.p1;
        int i3 = 0;
        mebVar.L = false;
        mebVar.G = false;
        mebVar.J = true;
        mebVar.H = true;
        mebVar.I = false;
        mebVar.m = true;
        mebVar.h = true;
        byte b = this.w;
        if (b == 1) {
            mebVar.k = an.M(24.0f);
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
                f = gr2.f(f2, i, i2);
            } else {
                f = gr2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        meb mebVar2 = this.a;
        mebVar2.l = new v42(this, (byte) 10);
        mebVar2.r = (byte) 17;
        mebVar2.s = (byte) 18;
        mebVar2.t = (byte) 19;
        if (b == 2) {
            mebVar2.M = true;
            mebVar2.r = (byte) 9;
            mebVar2.s = (byte) 11;
            mebVar2.t = (byte) 13;
            mebVar2.o = 1.6f;
            mebVar2.x = (short) 1400;
            mebVar2.y = (short) 1600;
            mebVar2.K = true;
        }
        mebVar2.P = ord.A6;
        mebVar2.c();
    }

    @Override // neb
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
