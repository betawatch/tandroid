// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class lgb extends wcb {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public lgb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // wcb
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        vcb vcbVar = new vcb(this.s);
        this.a = vcbVar;
        vcbVar.N = v18.p1;
        int i3 = 0;
        vcbVar.L = false;
        vcbVar.G = false;
        vcbVar.J = true;
        vcbVar.H = true;
        vcbVar.I = false;
        vcbVar.m = true;
        vcbVar.h = true;
        byte b = this.w;
        if (b == 1) {
            vcbVar.k = cm.M(24.0f);
        }
        this.r = new Paint[b == 2 ? 40 : 20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i3 >= paintArr.length) {
                break;
            }
            paintArr[i3] = new Paint(1);
            if (b == 2) {
                if (i3 >= 20) {
                    f2 = (i3 - 20) / 19.0f;
                    i = -1005568;
                    i2 = -2062336;
                } else if (i3 % 5 == 0) {
                    f = -2340;
                } else {
                    f2 = i3 / 19.0f;
                    i = -10645;
                    i2 = -20165;
                }
                f = lq2.f(f2, i, i2);
            } else {
                f = lq2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        vcb vcbVar2 = this.a;
        vcbVar2.l = new f42(this, (byte) 10);
        vcbVar2.r = (byte) 17;
        vcbVar2.s = (byte) 18;
        vcbVar2.t = (byte) 19;
        if (b == 2) {
            vcbVar2.M = true;
            vcbVar2.r = (byte) 9;
            vcbVar2.s = (byte) 11;
            vcbVar2.t = (byte) 13;
            vcbVar2.o = 1.6f;
            vcbVar2.x = (short) 1400;
            vcbVar2.y = (short) 1600;
            vcbVar2.K = true;
        }
        vcbVar2.P = j6c.A6;
        vcbVar2.c();
    }

    @Override // wcb
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
