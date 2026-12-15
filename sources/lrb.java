// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lrb extends w4b {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public lrb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // w4b
    public final void a() {
        v4b v4bVar = new v4b(this.s);
        this.a = v4bVar;
        v4bVar.N = ov7.q1;
        int i = 0;
        v4bVar.L = false;
        v4bVar.G = false;
        v4bVar.J = true;
        v4bVar.H = true;
        v4bVar.I = false;
        v4bVar.m = true;
        v4bVar.h = true;
        if (this.w) {
            v4bVar.k = bm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                v4b v4bVar2 = this.a;
                v4bVar2.l = new d32(this, (byte) 11);
                v4bVar2.r = (byte) 17;
                v4bVar2.s = (byte) 18;
                v4bVar2.t = (byte) 19;
                v4bVar2.P = vxb.A6;
                v4bVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(hp2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // w4b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
