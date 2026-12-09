// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class eqb extends o3b {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public eqb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // o3b
    public final void a() {
        n3b n3bVar = new n3b(this.s);
        this.a = n3bVar;
        n3bVar.N = dv7.q1;
        int i = 0;
        n3bVar.L = false;
        n3bVar.G = false;
        n3bVar.J = true;
        n3bVar.H = true;
        n3bVar.I = false;
        n3bVar.m = true;
        n3bVar.h = true;
        if (this.w) {
            n3bVar.k = bm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                n3b n3bVar2 = this.a;
                n3bVar2.l = new h32(this, (byte) 10);
                n3bVar2.r = (byte) 17;
                n3bVar2.s = (byte) 18;
                n3bVar2.t = (byte) 19;
                n3bVar2.P = nwb.G6;
                n3bVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(vo2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // o3b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
