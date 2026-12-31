// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class t1b extends gya {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public t1b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // gya
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        fya fyaVar = new fya(this.s);
        this.a = fyaVar;
        fyaVar.N = ws7.p1;
        int i3 = 0;
        fyaVar.L = false;
        fyaVar.G = false;
        fyaVar.J = true;
        fyaVar.H = true;
        fyaVar.I = false;
        fyaVar.m = true;
        fyaVar.h = true;
        byte b = this.w;
        if (b == 1) {
            fyaVar.k = pm.M(24.0f);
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
                f = en2.f(f2, i, i2);
            } else {
                f = en2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        fya fyaVar2 = this.a;
        fyaVar2.l = new u12(this, (byte) 10);
        fyaVar2.r = (byte) 17;
        fyaVar2.s = (byte) 18;
        fyaVar2.t = (byte) 19;
        if (b == 2) {
            fyaVar2.M = true;
            fyaVar2.r = (byte) 9;
            fyaVar2.s = (byte) 11;
            fyaVar2.t = (byte) 13;
            fyaVar2.o = 1.6f;
            fyaVar2.x = (short) 1400;
            fyaVar2.y = (short) 1600;
            fyaVar2.K = true;
        }
        fyaVar2.P = ave.A6;
        fyaVar2.c();
    }

    @Override // gya
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
