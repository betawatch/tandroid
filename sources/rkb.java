// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rkb extends zxa {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public rkb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // zxa
    public final void a() {
        yxa yxaVar = new yxa(this.s);
        this.a = yxaVar;
        yxaVar.N = op7.q1;
        int i = 0;
        yxaVar.L = false;
        yxaVar.G = false;
        yxaVar.J = true;
        yxaVar.H = true;
        yxaVar.I = false;
        yxaVar.m = true;
        yxaVar.h = true;
        if (this.w) {
            yxaVar.k = hm.L(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                yxa yxaVar2 = this.a;
                yxaVar2.l = new q22(this, (byte) 10);
                yxaVar2.r = (byte) 17;
                yxaVar2.s = (byte) 18;
                yxaVar2.t = (byte) 19;
                yxaVar2.P = brb.G6;
                yxaVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(co2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // zxa
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
