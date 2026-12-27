// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gld extends neb {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public gld(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // neb
    public final void a() {
        meb mebVar = new meb(this.s);
        this.a = mebVar;
        mebVar.N = e38.q1;
        int i = 0;
        mebVar.L = false;
        mebVar.G = false;
        mebVar.J = true;
        mebVar.H = true;
        mebVar.I = false;
        mebVar.m = true;
        mebVar.h = true;
        if (this.w) {
            mebVar.k = an.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                meb mebVar2 = this.a;
                mebVar2.l = new v42(this, (byte) 11);
                mebVar2.r = (byte) 17;
                mebVar2.s = (byte) 18;
                mebVar2.t = (byte) 19;
                mebVar2.P = ord.A6;
                mebVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(gr2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // neb
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
