// default package

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pd1 implements TextWatcher {
    public int a;
    public boolean b;
    public final /* synthetic */ ud1 c;

    public pd1(ud1 ud1Var) {
        this.c = ud1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ud1 ud1Var = this.c;
        md1 md1Var = ud1Var.g0;
        ko koVar = ud1Var.w;
        ud1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = ud1Var.getCaptionLimit();
        int i = ud1Var.x;
        String valueOf = i + 25 > captionLimit ? String.valueOf(captionLimit - i) : null;
        koVar.a();
        koVar.setText(valueOf);
        koVar.setTextColor(ud1Var.x >= captionLimit ? -1280137 : -1);
        if (ud1Var.x > captionLimit && !ztc.h(ud1Var.b0).p() && ud1Var.x < ud1Var.getCaptionPremiumLimit() && ud1Var.x > this.a && (ud1Var.e() || ep7.s1(ud1Var.b0).N3())) {
            int i2 = -ud1Var.R;
            ud1Var.R = i2;
            cm.D3(i2, koVar, null);
            uy0.H.a();
        }
        int i3 = ud1Var.x;
        this.a = i3;
        boolean z = i3 > captionLimit;
        if (z != this.b) {
            ud1Var.q(z);
        }
        this.b = z;
        if (!ud1Var.c0) {
            cm.r(md1Var);
            cm.g3(md1Var, 1500L);
        }
        ud1Var.c0 = false;
        cm.f3(new rt0(this, (byte) 20));
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ud1 ud1Var = this.c;
        ObjectAnimator objectAnimator = ud1Var.j0;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            ud1Var.e0 = ud1Var.f.getEditText().getScrollY();
            ud1Var.d0 = true;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ud1 ud1Var = this.c;
        od1 od1Var = ud1Var.f;
        if (od1Var.getEditText().h) {
            return;
        }
        if (ud1Var.Q == null) {
            qd1 qd1Var = new qd1(ud1Var, ud1Var.getContext(), ud1Var.y, LaunchActivity.Q(), new y93(), (byte) 0);
            ud1Var.Q = qd1Var;
            ud1Var.a0 = new xn0(ud1Var.S, qd1Var, 0, false);
            ud1Var.Q.p(new uu6(ud1Var));
            jn0 jn0Var = ud1Var.k0;
            if (jn0Var != null) {
                qd1 qd1Var2 = ud1Var.Q;
                hn0 c = jn0Var.c(qd1Var2, null, false);
                c.q(pfe.i(ud1Var.a));
                qd1Var2.setBackgroundDrawable(c);
            }
            ud1Var.b.addView(ud1Var.Q, zdf.e(-1, -1, 83));
            ud1Var.w();
        }
        if (ud1Var.Q.getAdapter() != null) {
            pd7 adapter = ud1Var.Q.getAdapter();
            ep7.s1(ud1Var.b0).X1(Long.valueOf(ud1Var.y));
            TLRPC.Chat M0 = ep7.s1(ud1Var.b0).M0(Long.valueOf(-ud1Var.y));
            adapter.getClass();
            adapter.p0 = M0;
            ud1Var.Q.getAdapter().U(charSequence, od1Var.getEditText().getSelectionStart(), null, false, false);
        }
    }
}
