// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v02 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final /* synthetic */ e c;
    public final /* synthetic */ s12 d;

    public v02(s12 s12Var, e eVar) {
        this.d = s12Var;
        this.c = eVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        int i;
        s12 s12Var = this.d;
        wue wueVar = s12Var.a;
        xo xoVar = s12Var.D0;
        u02 u02Var = s12Var.b2;
        int i2 = s12Var.Q2;
        xo xoVar2 = s12Var.E0;
        if (this.b != TextUtils.isEmpty(editable)) {
            g12 g12Var = s12Var.K1;
            if (g12Var != null) {
                g12Var.N(g12Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z2 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            wx3.l(editable, u02Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        s12Var.P0 = codePointCount;
        s12Var.y0.a(codePointCount > 0, true);
        int i3 = s12Var.O0;
        if (i3 <= 0 || (i = i3 - s12Var.P0) > 100) {
            xoVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new hz0(this, (byte) 16));
            xoVar.setAlpha(0.0f);
            z = true;
        } else {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            xoVar2.c(rf6.E(j, ','), xoVar2.getVisibility() == 0, true);
            if (xoVar2.getVisibility() != 0) {
                xoVar2.setVisibility(0);
                xoVar2.setAlpha(0.0f);
                xoVar2.setScaleX(0.5f);
                xoVar2.setScaleY(0.5f);
            }
            xoVar2.animate().setListener(null).cancel();
            xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                bwe.U(xoVar2, ave.j7, wueVar);
                z = false;
            } else {
                bwe.U(xoVar2, ave.s6, wueVar);
                z = true;
            }
            xoVar.c(rf6.E(j, ','), false, true);
            xoVar.setAlpha(1.0f);
        }
        if (s12Var.g2 != z) {
            s12Var.g2 = z;
            s12Var.U1.invalidate();
        }
        if (!s12Var.l3 && !gg7.w1(i2).R3() && !zhf.h(i2).p() && s12Var.P0 > gg7.w1(i2).r4.y1.f() && s12Var.P0 < gg7.w1(i2).r4.z1.f()) {
            s12Var.l3 = true;
            s12Var.b1(this.c);
        }
        if (s12Var.k1) {
            if (u02Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(u02Var.getText().toString().trim())) {
                z2 = true;
            }
            s12Var.Z0(z2);
        }
        s12Var.N(true);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        s12 s12Var = this.d;
        if (s12Var.J4 == null) {
            s12Var.T();
        }
        if (s12Var.J4.getAdapter() != null) {
            s12Var.J4.setReversed(true);
            s12Var.J4.getAdapter().U(charSequence, s12Var.b2.getEditText().getSelectionStart(), null, false, false);
            s12Var.l1();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
