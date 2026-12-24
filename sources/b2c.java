// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b2c extends teb {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b2c(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // teb
    public final void a() {
        seb sebVar = new seb(this.s);
        this.a = sebVar;
        sebVar.N = j38.q1;
        int i = 0;
        sebVar.L = false;
        sebVar.G = false;
        sebVar.J = true;
        sebVar.H = true;
        sebVar.I = false;
        sebVar.m = true;
        sebVar.h = true;
        if (this.w) {
            sebVar.k = cn.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                seb sebVar2 = this.a;
                sebVar2.l = new c52(this, (byte) 11);
                sebVar2.r = (byte) 17;
                sebVar2.s = (byte) 18;
                sebVar2.t = (byte) 19;
                sebVar2.P = l8c.A6;
                sebVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(or2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // teb
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
