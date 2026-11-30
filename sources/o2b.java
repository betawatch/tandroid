// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o2b extends zya {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o2b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // zya
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        yya yyaVar = new yya(this.s);
        this.a = yyaVar;
        yyaVar.N = lq7.p1;
        int i3 = 0;
        yyaVar.L = false;
        yyaVar.G = false;
        yyaVar.J = true;
        yyaVar.H = true;
        yyaVar.I = false;
        yyaVar.m = true;
        yyaVar.h = true;
        byte b = this.w;
        if (b == 1) {
            yyaVar.k = hl.M(24.0f);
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
                f = fn2.f(f2, i, i2);
            } else {
                f = fn2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        yya yyaVar2 = this.a;
        yyaVar2.l = new u12(this, (byte) 9);
        yyaVar2.r = (byte) 17;
        yyaVar2.s = (byte) 18;
        yyaVar2.t = (byte) 19;
        if (b == 2) {
            yyaVar2.M = true;
            yyaVar2.r = (byte) 9;
            yyaVar2.s = (byte) 11;
            yyaVar2.t = (byte) 13;
            yyaVar2.o = 1.6f;
            yyaVar2.x = (short) 1400;
            yyaVar2.y = (short) 1600;
            yyaVar2.K = true;
        }
        yyaVar2.P = xrb.G6;
        yyaVar2.c();
    }

    @Override // zya
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
