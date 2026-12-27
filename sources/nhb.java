// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nhb extends e11 implements m28 {
    public final FrameLayout R1;
    public kce S1;
    public boolean T1;

    public nhb(Context context, bqd bqdVar) {
        super(context, (e) null, false, false, bqdVar);
        pn9 pn9Var = this.m1;
        int i = this.v0;
        pn9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new if9(this, (byte) 16));
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.m1.setItemAnimator(kh3Var);
        int i2 = fqd.X5;
        q0(i2);
        G(i2);
        this.n1.setTitle(oo6.M0(2131744604, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        nj6 nj6Var = new nj6(context, bqdVar);
        frameLayout.setPadding(0, an.M(11.0f), 0, an.M(11.0f));
        nj6Var.setTextSize(1, 12.0f);
        hrd.X(nj6Var, fqd.v6, bqdVar);
        hrd.G(nj6Var, fqd.Rc, bqdVar);
        nj6Var.setText(an.S2(oo6.M0(2131744420, null), -1, 0, new ubb((Object) this, (byte) 10), null));
        nj6Var.setGravity(17);
        nj6Var.setMaxWidth(ls5.a(nj6Var.getText(), nj6Var.getPaint()));
        frameLayout.addView(nj6Var, hyg.e(-2, -1, 17));
        hrd.h(fqd.b5, bqdVar, frameLayout);
        this.b.addView(new gs4(getContext()), hyg.c(-1.0f, -1));
        kce kceVar = this.S1;
        if (kceVar != null) {
            kceVar.O(false);
        }
    }

    @Override // d01
    public final void C() {
        super.C();
        q28.f(this.a).n(this, q28.B3);
        q28.f(this.a).n(this, q28.E3);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(this.m1, getContext(), this.a, 0, true, new hy8(this, (byte) 29), this.K0);
        this.S1 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131744604, null);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kce kceVar;
        if ((i == q28.B3 || i == q28.E3) && (kceVar = this.S1) != null) {
            kceVar.O(true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        du1 du1Var;
        long j = tfb.v(this.a, false).m().amount;
        e R = LaunchActivity.R();
        if (R instanceof qx1) {
            qx1 qx1Var = (qx1) R;
            if (qx1Var.g8() && (du1Var = qx1Var.e0) != null) {
                du1Var.W();
            }
        }
        super.show();
        q28.f(this.a).b(this, q28.B3);
        q28.f(this.a).b(this, q28.E3);
    }
}
