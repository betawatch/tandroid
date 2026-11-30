// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class olb extends zya {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public olb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // zya
    public final void a() {
        yya yyaVar = new yya(this.s);
        this.a = yyaVar;
        yyaVar.N = lq7.q1;
        int i = 0;
        yyaVar.L = false;
        yyaVar.G = false;
        yyaVar.J = true;
        yyaVar.H = true;
        yyaVar.I = false;
        yyaVar.m = true;
        yyaVar.h = true;
        if (this.w) {
            yyaVar.k = hl.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                yya yyaVar2 = this.a;
                yyaVar2.l = new u12(this, (byte) 10);
                yyaVar2.r = (byte) 17;
                yyaVar2.s = (byte) 18;
                yyaVar2.t = (byte) 19;
                yyaVar2.P = xrb.G6;
                yyaVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(fn2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // zya
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
