// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o1b extends zxa {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o1b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // zxa
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        yxa yxaVar = new yxa(this.s);
        this.a = yxaVar;
        yxaVar.N = op7.p1;
        int i3 = 0;
        yxaVar.L = false;
        yxaVar.G = false;
        yxaVar.J = true;
        yxaVar.H = true;
        yxaVar.I = false;
        yxaVar.m = true;
        yxaVar.h = true;
        byte b = this.w;
        if (b == 1) {
            yxaVar.k = hm.L(24.0f);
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
                f = co2.f(f2, i, i2);
            } else {
                f = co2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        yxa yxaVar2 = this.a;
        yxaVar2.l = new q22(this, (byte) 9);
        yxaVar2.r = (byte) 17;
        yxaVar2.s = (byte) 18;
        yxaVar2.t = (byte) 19;
        if (b == 2) {
            yxaVar2.M = true;
            yxaVar2.r = (byte) 9;
            yxaVar2.s = (byte) 11;
            yxaVar2.t = (byte) 13;
            yxaVar2.o = 1.6f;
            yxaVar2.x = (short) 1400;
            yxaVar2.y = (short) 1600;
            yxaVar2.K = true;
        }
        yxaVar2.P = brb.G6;
        yxaVar2.c();
    }

    @Override // zxa
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
