// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a0c extends wcb {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a0c(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // wcb
    public final void a() {
        vcb vcbVar = new vcb(this.s);
        this.a = vcbVar;
        vcbVar.N = v18.q1;
        int i = 0;
        vcbVar.L = false;
        vcbVar.G = false;
        vcbVar.J = true;
        vcbVar.H = true;
        vcbVar.I = false;
        vcbVar.m = true;
        vcbVar.h = true;
        if (this.w) {
            vcbVar.k = cm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                vcb vcbVar2 = this.a;
                vcbVar2.l = new f42(this, (byte) 11);
                vcbVar2.r = (byte) 17;
                vcbVar2.s = (byte) 18;
                vcbVar2.t = (byte) 19;
                vcbVar2.P = j6c.A6;
                vcbVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(lq2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // wcb
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
