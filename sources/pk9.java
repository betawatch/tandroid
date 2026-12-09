// default package

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pk9 extends FrameLayout implements zu7, uta {
    public final int a;
    public final LinearLayout b;
    public final io c;
    public final io d;
    public final wo2[] e;
    public final wo2[] f;
    public SpannableString h;
    public glc n;
    public long r;
    public long s;
    public long w;
    public boolean x;

    public pk9(int i, iwb iwbVar, Context context) {
        super(context);
        this.e = new wo2[1];
        this.f = new wo2[1];
        this.r = -1L;
        this.a = i;
        int M = bm.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(bm.M(13.0f), 0, bm.M(14.0f), 0);
        addView(linearLayout, k1f.c(-1.0f, -2));
        io a = a(context, iwbVar);
        this.c = a;
        linearLayout.addView(a, k1f.r(-2, 18, 5));
        io a2 = a(context, iwbVar);
        this.d = a2;
        linearLayout.addView(a2, k1f.r(-2, 18, 5));
        b(false);
    }

    public static io a(Context context, iwb iwbVar) {
        io ioVar = new io(context, false, true, false);
        ioVar.n = true;
        ioVar.setTypeface(bm.o());
        ioVar.setTextSize(bm.M(14.0f));
        ioVar.setGravity(5);
        lxb.U(ioVar, nwb.G6, iwbVar);
        return ioVar;
    }

    public final void b(boolean z) {
        s5b s5bVar;
        ik ikVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        s5b v = s5b.v(i, false);
        s5b v2 = s5b.v(i, true);
        long j = v.m().amount;
        ik p = v2.p();
        if (c75.c(i)) {
            s5bVar = v2;
            ikVar = ik.j(Math.max(0L, c.D(i).A()) + p.b, jk.b);
        } else {
            s5bVar = v2;
            ikVar = p;
        }
        boolean z4 = v.e;
        io ioVar = this.d;
        io ioVar2 = this.c;
        if (z4 && s5bVar.e) {
            this.s = Math.max(0L, p.b);
            this.w = c75.c(i) ? Math.max(0L, c.D(i).A()) : 0L;
            ioVar2.c(y7b.b1(false, "⭐️".concat(kh6.E(j, ' ')), 0.7f, this.e), z, true);
            if (ikVar.l()) {
                ioVar.setVisibility(8);
            } else {
                ioVar.setVisibility(0);
                String concat = "⭐️".concat(ikVar.o(2).d());
                wo2[] wo2VarArr = this.f;
                ioVar.c(y7b.b1(true, concat, 0.7f, wo2VarArr), z, true);
                wo2 wo2Var = wo2VarArr[0];
                if (wo2Var != null) {
                    wo2Var.a(nwb.Xl);
                }
            }
            this.r = j;
            return;
        }
        if (this.h == null) {
            SpannableString spannableString = new SpannableString("x");
            this.h = spannableString;
            z2 = false;
            z3 = true;
            spannableString.setSpan(new tg6(bm.M(48.0f), ioVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        ioVar2.c(this.h, z2, z3);
        ioVar.setVisibility(8);
        this.r = -1L;
        this.w = 0L;
        this.s = 0L;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.B3 || i == dv7.e4) {
            b(true);
        }
    }

    public View getContent() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b(false);
        int i = this.a;
        dv7.f(i).a(this, dv7.B3);
        dv7.f(i).a(this, dv7.e4);
        if (c75.c(i) && c.D(i).y() == null) {
            c.D(i).M();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        dv7.f(i).n(this, dv7.B3);
        dv7.f(i).n(this, dv7.e4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        glc glcVar = this.n;
        if (glcVar == null || i == i3) {
            return;
        }
        glcVar.a(Integer.valueOf(i));
    }

    public void setOnWidthChanged(glc glcVar) {
        this.n = glcVar;
    }

    public void setSearchCloseMorph(float f) {
        this.b.setAlpha(1.0f - Utilities.l(2.0f * f));
        boolean z = f > 0.0f;
        if (this.x == z || getBackground() == null) {
            return;
        }
        this.x = z;
        getBackground().setAlpha(z ? 0 : dv7.d4);
        invalidate();
    }
}
