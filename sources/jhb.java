// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jhb extends udb {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public jhb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // udb
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        tdb tdbVar = new tdb(this.s);
        this.a = tdbVar;
        tdbVar.N = v28.p1;
        int i3 = 0;
        tdbVar.L = false;
        tdbVar.G = false;
        tdbVar.J = true;
        tdbVar.H = true;
        tdbVar.I = false;
        tdbVar.m = true;
        tdbVar.h = true;
        byte b = this.w;
        if (b == 1) {
            tdbVar.k = cn.M(24.0f);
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
                f = mr2.f(f2, i, i2);
            } else {
                f = mr2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        tdb tdbVar2 = this.a;
        tdbVar2.l = new a52(this, (byte) 10);
        tdbVar2.r = (byte) 17;
        tdbVar2.s = (byte) 18;
        tdbVar2.t = (byte) 19;
        if (b == 2) {
            tdbVar2.M = true;
            tdbVar2.r = (byte) 9;
            tdbVar2.s = (byte) 11;
            tdbVar2.t = (byte) 13;
            tdbVar2.o = 1.6f;
            tdbVar2.x = (short) 1400;
            tdbVar2.y = (short) 1600;
            tdbVar2.K = true;
        }
        tdbVar2.P = d7c.A6;
        tdbVar2.c();
    }

    @Override // udb
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
