// default package

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class he1 implements TextWatcher {
    public int a;
    public boolean b;
    public final /* synthetic */ me1 c;

    public he1(me1 me1Var) {
        this.c = me1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        me1 me1Var = this.c;
        ee1 ee1Var = me1Var.g0;
        ip ipVar = me1Var.w;
        me1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = me1Var.getCaptionLimit();
        int i = me1Var.x;
        String valueOf = i + 25 > captionLimit ? String.valueOf(captionLimit - i) : null;
        ipVar.a();
        ipVar.setText(valueOf);
        ipVar.setTextColor(me1Var.x >= captionLimit ? -1280137 : -1);
        if (me1Var.x > captionLimit && !aee.h(me1Var.b0).p() && me1Var.x < me1Var.getCaptionPremiumLimit() && me1Var.x > this.a && (me1Var.e() || wp7.w1(me1Var.b0).T3())) {
            int i2 = -me1Var.R;
            me1Var.R = i2;
            an.F3(i2, ipVar, null);
            oz0.H.a();
        }
        int i3 = me1Var.x;
        this.a = i3;
        boolean z = i3 > captionLimit;
        if (z != this.b) {
            me1Var.q(z);
        }
        this.b = z;
        if (!me1Var.c0) {
            an.r(ee1Var);
            an.i3(ee1Var, 1500L);
        }
        me1Var.c0 = false;
        an.h3(new lu0(this, (byte) 22));
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        me1 me1Var = this.c;
        ObjectAnimator objectAnimator = me1Var.j0;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            me1Var.e0 = me1Var.f.getEditText().getScrollY();
            me1Var.d0 = true;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        me1 me1Var = this.c;
        ge1 ge1Var = me1Var.f;
        if (ge1Var.getEditText().h) {
            return;
        }
        if (me1Var.Q == null) {
            ie1 ie1Var = new ie1(me1Var, me1Var.getContext(), me1Var.y, LaunchActivity.R(), new ta3(), (byte) 0);
            me1Var.Q = ie1Var;
            me1Var.a0 = new to0(me1Var.S, ie1Var, 0, false);
            me1Var.Q.p(new vv6(me1Var));
            go0 go0Var = me1Var.k0;
            if (go0Var != null) {
                ie1 ie1Var2 = me1Var.Q;
                eo0 c = go0Var.c(ie1Var2, null, false);
                c.q(d0g.i(me1Var.a));
                ie1Var2.setBackgroundDrawable(c);
            }
            me1Var.b.addView(me1Var.Q, hyg.e(-1, -1, 83));
            me1Var.w();
        }
        if (me1Var.Q.getAdapter() != null) {
            ge7 adapter = me1Var.Q.getAdapter();
            wp7.w1(me1Var.b0).b2(Long.valueOf(me1Var.y));
            TLRPC.Chat O0 = wp7.w1(me1Var.b0).O0(Long.valueOf(-me1Var.y));
            adapter.getClass();
            adapter.p0 = O0;
            me1Var.Q.getAdapter().U(charSequence, ge1Var.getEditText().getSelectionStart(), null, false, false);
        }
    }
}
