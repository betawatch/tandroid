// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class nnb extends x0b {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public nnb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // x0b
    public final void a() {
        w0b w0bVar = new w0b(this.s);
        this.a = w0bVar;
        w0bVar.N = es7.q1;
        int i = 0;
        w0bVar.L = false;
        w0bVar.G = false;
        w0bVar.J = true;
        w0bVar.H = true;
        w0bVar.I = false;
        w0bVar.m = true;
        w0bVar.h = true;
        if (this.w) {
            w0bVar.k = ol.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                w0b w0bVar2 = this.a;
                w0bVar2.l = new y22(this, (byte) 10);
                w0bVar2.r = (byte) 17;
                w0bVar2.s = (byte) 18;
                w0bVar2.t = (byte) 19;
                w0bVar2.P = xtb.G6;
                w0bVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(lo2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // x0b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
