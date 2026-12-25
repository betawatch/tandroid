// default package

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class me1 implements TextWatcher {
    public int a;
    public boolean b;
    public final /* synthetic */ re1 c;

    public me1(re1 re1Var) {
        this.c = re1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        re1 re1Var = this.c;
        je1 je1Var = re1Var.g0;
        kp kpVar = re1Var.w;
        re1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = re1Var.getCaptionLimit();
        int i = re1Var.x;
        String valueOf = i + 25 > captionLimit ? String.valueOf(captionLimit - i) : null;
        kpVar.a();
        kpVar.setText(valueOf);
        kpVar.setTextColor(re1Var.x >= captionLimit ? -1280137 : -1);
        if (re1Var.x > captionLimit && !yuc.h(re1Var.b0).p() && re1Var.x < re1Var.getCaptionPremiumLimit() && re1Var.x > this.a && (re1Var.e() || cq7.w1(re1Var.b0).S3())) {
            int i2 = -re1Var.R;
            re1Var.R = i2;
            cn.E3(i2, kpVar, null);
            sz0.H.a();
        }
        int i3 = re1Var.x;
        this.a = i3;
        boolean z = i3 > captionLimit;
        if (z != this.b) {
            re1Var.q(z);
        }
        this.b = z;
        if (!re1Var.c0) {
            cn.r(je1Var);
            cn.h3(je1Var, 1500L);
        }
        re1Var.c0 = false;
        cn.g3(new pu0(this, (byte) 22));
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        re1 re1Var = this.c;
        ObjectAnimator objectAnimator = re1Var.j0;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            re1Var.e0 = re1Var.f.getEditText().getScrollY();
            re1Var.d0 = true;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        re1 re1Var = this.c;
        le1 le1Var = re1Var.f;
        if (le1Var.getEditText().h) {
            return;
        }
        if (re1Var.Q == null) {
            ne1 ne1Var = new ne1(re1Var, re1Var.getContext(), re1Var.y, LaunchActivity.R(), new ab3(), (byte) 0);
            re1Var.Q = ne1Var;
            re1Var.a0 = new wo0(re1Var.S, ne1Var, 0, false);
            re1Var.Q.p(new bw6(re1Var));
            jo0 jo0Var = re1Var.k0;
            if (jo0Var != null) {
                ne1 ne1Var2 = re1Var.Q;
                ho0 c = jo0Var.c(ne1Var2, null, false);
                c.q(che.i(re1Var.a));
                ne1Var2.setBackgroundDrawable(c);
            }
            re1Var.b.addView(re1Var.Q, eff.e(-1, -1, 83));
            re1Var.w();
        }
        if (re1Var.Q.getAdapter() != null) {
            ne7 adapter = re1Var.Q.getAdapter();
            cq7.w1(re1Var.b0).b2(Long.valueOf(re1Var.y));
            TLRPC.Chat O0 = cq7.w1(re1Var.b0).O0(Long.valueOf(-re1Var.y));
            adapter.getClass();
            adapter.p0 = O0;
            re1Var.Q.getAdapter().U(charSequence, le1Var.getEditText().getSelectionStart(), null, false, false);
        }
    }
}
