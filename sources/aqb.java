// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class aqb extends k3b {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public aqb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // k3b
    public final void a() {
        j3b j3bVar = new j3b(this.s);
        this.a = j3bVar;
        j3bVar.N = ru7.q1;
        int i = 0;
        j3bVar.L = false;
        j3bVar.G = false;
        j3bVar.J = true;
        j3bVar.H = true;
        j3bVar.I = false;
        j3bVar.m = true;
        j3bVar.h = true;
        if (this.w) {
            j3bVar.k = am.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                j3b j3bVar2 = this.a;
                j3bVar2.l = new d32(this, (byte) 11);
                j3bVar2.r = (byte) 17;
                j3bVar2.s = (byte) 18;
                j3bVar2.t = (byte) 19;
                j3bVar2.P = jwb.G6;
                j3bVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(vo2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // k3b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
