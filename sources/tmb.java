// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class tmb extends d0b {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public tmb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // d0b
    public final void a() {
        c0b c0bVar = new c0b(this.s);
        this.a = c0bVar;
        c0bVar.N = nr7.q1;
        int i = 0;
        c0bVar.L = false;
        c0bVar.G = false;
        c0bVar.J = true;
        c0bVar.H = true;
        c0bVar.I = false;
        c0bVar.m = true;
        c0bVar.h = true;
        if (this.w) {
            c0bVar.k = gl.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                c0b c0bVar2 = this.a;
                c0bVar2.l = new l22(this, (byte) 10);
                c0bVar2.r = (byte) 17;
                c0bVar2.s = (byte) 18;
                c0bVar2.t = (byte) 19;
                c0bVar2.P = ctb.G6;
                c0bVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(yn2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // d0b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
