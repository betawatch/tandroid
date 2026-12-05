// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class apb extends k2b {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public apb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // k2b
    public final void a() {
        j2b j2bVar = new j2b(this.s);
        this.a = j2bVar;
        j2bVar.N = rt7.q1;
        int i = 0;
        j2bVar.L = false;
        j2bVar.G = false;
        j2bVar.J = true;
        j2bVar.H = true;
        j2bVar.I = false;
        j2bVar.m = true;
        j2bVar.h = true;
        if (this.w) {
            j2bVar.k = pl.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                j2b j2bVar2 = this.a;
                j2bVar2.l = new y22(this, (byte) 10);
                j2bVar2.r = (byte) 17;
                j2bVar2.s = (byte) 18;
                j2bVar2.t = (byte) 19;
                j2bVar2.P = lvb.G6;
                j2bVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(mo2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // k2b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
