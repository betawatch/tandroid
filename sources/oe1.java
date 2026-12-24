// default package

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oe1 implements TextWatcher {
    public int a;
    public boolean b;
    public final /* synthetic */ te1 c;

    public oe1(te1 te1Var) {
        this.c = te1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        te1 te1Var = this.c;
        le1 le1Var = te1Var.g0;
        kp kpVar = te1Var.w;
        te1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = te1Var.getCaptionLimit();
        int i = te1Var.x;
        String valueOf = i + 25 > captionLimit ? String.valueOf(captionLimit - i) : null;
        kpVar.a();
        kpVar.setText(valueOf);
        kpVar.setTextColor(te1Var.x >= captionLimit ? -1280137 : -1);
        if (te1Var.x > captionLimit && !hwc.h(te1Var.b0).p() && te1Var.x < te1Var.getCaptionPremiumLimit() && te1Var.x > this.a && (te1Var.e() || pq7.v1(te1Var.b0).R3())) {
            int i2 = -te1Var.R;
            te1Var.R = i2;
            cn.E3(i2, kpVar, null);
            tz0.H.a();
        }
        int i3 = te1Var.x;
        this.a = i3;
        boolean z = i3 > captionLimit;
        if (z != this.b) {
            te1Var.q(z);
        }
        this.b = z;
        if (!te1Var.c0) {
            cn.r(le1Var);
            cn.h3(le1Var, 1500L);
        }
        te1Var.c0 = false;
        cn.g3(new qu0(this, (byte) 22));
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        te1 te1Var = this.c;
        ObjectAnimator objectAnimator = te1Var.j0;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            te1Var.e0 = te1Var.f.getEditText().getScrollY();
            te1Var.d0 = true;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        te1 te1Var = this.c;
        ne1 ne1Var = te1Var.f;
        if (ne1Var.getEditText().h) {
            return;
        }
        if (te1Var.Q == null) {
            pe1 pe1Var = new pe1(te1Var, te1Var.getContext(), te1Var.y, LaunchActivity.R(), new cb3(), (byte) 0);
            te1Var.Q = pe1Var;
            te1Var.a0 = new xo0(te1Var.S, pe1Var, 0, false);
            te1Var.Q.p(new ew6(te1Var));
            ko0 ko0Var = te1Var.k0;
            if (ko0Var != null) {
                pe1 pe1Var2 = te1Var.Q;
                io0 c = ko0Var.c(pe1Var2, null, false);
                c.q(fie.i(te1Var.a));
                pe1Var2.setBackgroundDrawable(c);
            }
            te1Var.b.addView(te1Var.Q, mgf.e(-1, -1, 83));
            te1Var.w();
        }
        if (te1Var.Q.getAdapter() != null) {
            cf7 adapter = te1Var.Q.getAdapter();
            pq7.v1(te1Var.b0).a2(Long.valueOf(te1Var.y));
            TLRPC.Chat N0 = pq7.v1(te1Var.b0).N0(Long.valueOf(-te1Var.y));
            adapter.getClass();
            adapter.p0 = N0;
            te1Var.Q.getAdapter().U(charSequence, ne1Var.getEditText().getSelectionStart(), null, false, false);
        }
    }
}
