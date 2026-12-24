// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class fub extends v6b {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public fub(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // v6b
    public final void a() {
        u6b u6bVar = new u6b(this.s);
        this.a = u6bVar;
        u6bVar.N = xw7.q1;
        int i = 0;
        u6bVar.L = false;
        u6bVar.G = false;
        u6bVar.J = true;
        u6bVar.H = true;
        u6bVar.I = false;
        u6bVar.m = true;
        u6bVar.h = true;
        if (this.w) {
            u6bVar.k = bm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                u6b u6bVar2 = this.a;
                u6bVar2.l = new w22(this, (byte) 11);
                u6bVar2.r = (byte) 17;
                u6bVar2.s = (byte) 18;
                u6bVar2.t = (byte) 19;
                u6bVar2.P = p0c.A6;
                u6bVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(fp2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // v6b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
