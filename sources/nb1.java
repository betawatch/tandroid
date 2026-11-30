// default package

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nb1 implements TextWatcher {
    public int a;
    public boolean b;
    public final /* synthetic */ sb1 c;

    public nb1(sb1 sb1Var) {
        this.c = sb1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        sb1 sb1Var = this.c;
        jb1 jb1Var = sb1Var.d0;
        in inVar = sb1Var.w;
        sb1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = sb1Var.getCaptionLimit();
        int i = sb1Var.x;
        String valueOf = i + 25 > captionLimit ? String.valueOf(captionLimit - i) : null;
        inVar.a();
        inVar.setText(valueOf);
        inVar.setTextColor(sb1Var.x >= captionLimit ? -1280137 : -1);
        if (sb1Var.x > captionLimit && !wec.h(sb1Var.V).p() && sb1Var.x < sb1Var.getCaptionPremiumLimit() && sb1Var.x > this.a && (sb1Var.e() || ef7.s1(sb1Var.V).M3())) {
            int i2 = -sb1Var.O;
            sb1Var.O = i2;
            hl.B3(i2, inVar, null);
            yw0.E.a();
        }
        int i3 = sb1Var.x;
        this.a = i3;
        boolean z = i3 > captionLimit;
        if (z != this.b) {
            sb1Var.q(z);
        }
        this.b = z;
        if (!sb1Var.W) {
            hl.r(jb1Var);
            hl.e3(jb1Var, 1500L);
        }
        sb1Var.W = false;
        hl.d3(new fv0(this, (byte) 18));
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        sb1 sb1Var = this.c;
        ObjectAnimator objectAnimator = sb1Var.g0;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            sb1Var.b0 = sb1Var.f.getEditText().getScrollY();
            sb1Var.a0 = true;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        sb1 sb1Var = this.c;
        mb1 mb1Var = sb1Var.f;
        if (mb1Var.getEditText().h) {
            return;
        }
        if (sb1Var.N == null) {
            ob1 ob1Var = new ob1(sb1Var, sb1Var.getContext(), sb1Var.y, LaunchActivity.Q(), new j63(), (byte) 0);
            sb1Var.N = ob1Var;
            sb1Var.U = new xl0(sb1Var.P, ob1Var, 0, false);
            sb1Var.N.p(new al6(sb1Var, (byte) 13));
            ll0 ll0Var = sb1Var.h0;
            if (ll0Var != null) {
                ob1 ob1Var2 = sb1Var.N;
                jl0 c = ll0Var.c(ob1Var2, null, false);
                c.q(cyd.i(sb1Var.a));
                ob1Var2.setBackgroundDrawable(c);
            }
            sb1Var.b.addView(sb1Var.N, rwe.e(-1, -1, 83));
            sb1Var.w();
        }
        if (sb1Var.N.getAdapter() != null) {
            x37 adapter = sb1Var.N.getAdapter();
            ef7.s1(sb1Var.V).X1(Long.valueOf(sb1Var.y));
            TLRPC.Chat M0 = ef7.s1(sb1Var.V).M0(Long.valueOf(-sb1Var.y));
            adapter.getClass();
            adapter.m0 = M0;
            sb1Var.N.getAdapter().U(charSequence, mb1Var.getEditText().getSelectionStart(), null, false, false);
        }
    }
}
