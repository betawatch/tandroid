// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class v0c extends udb {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v0c(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // udb
    public final void a() {
        tdb tdbVar = new tdb(this.s);
        this.a = tdbVar;
        tdbVar.N = v28.q1;
        int i = 0;
        tdbVar.L = false;
        tdbVar.G = false;
        tdbVar.J = true;
        tdbVar.H = true;
        tdbVar.I = false;
        tdbVar.m = true;
        tdbVar.h = true;
        if (this.w) {
            tdbVar.k = cn.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                tdb tdbVar2 = this.a;
                tdbVar2.l = new a52(this, (byte) 11);
                tdbVar2.r = (byte) 17;
                tdbVar2.s = (byte) 18;
                tdbVar2.t = (byte) 19;
                tdbVar2.P = d7c.A6;
                tdbVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(mr2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // udb
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
