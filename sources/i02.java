// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i02 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final /* synthetic */ e c;
    public final /* synthetic */ f12 d;

    public i02(f12 f12Var, e eVar) {
        this.d = f12Var;
        this.c = eVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        int i;
        f12 f12Var = this.d;
        ave aveVar = f12Var.a;
        xo xoVar = f12Var.D0;
        h02 h02Var = f12Var.b2;
        int i2 = f12Var.Q2;
        xo xoVar2 = f12Var.E0;
        if (this.b != TextUtils.isEmpty(editable)) {
            t02 t02Var = f12Var.K1;
            if (t02Var != null) {
                t02Var.O(t02Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z2 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            lw3.l(editable, h02Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        f12Var.P0 = codePointCount;
        f12Var.y0.a(codePointCount > 0, true);
        int i3 = f12Var.O0;
        if (i3 <= 0 || (i = i3 - f12Var.P0) > 100) {
            xoVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new cz0(this, (byte) 16));
            xoVar.setAlpha(0.0f);
            z = true;
        } else {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            xoVar2.c(md6.E(j, ','), xoVar2.getVisibility() == 0, true);
            if (xoVar2.getVisibility() != 0) {
                xoVar2.setVisibility(0);
                xoVar2.setAlpha(0.0f);
                xoVar2.setScaleX(0.5f);
                xoVar2.setScaleY(0.5f);
            }
            xoVar2.animate().setListener(null).cancel();
            xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                fwe.U(xoVar2, eve.j7, aveVar);
                z = false;
            } else {
                fwe.U(xoVar2, eve.s6, aveVar);
                z = true;
            }
            xoVar.c(md6.E(j, ','), false, true);
            xoVar.setAlpha(1.0f);
        }
        if (f12Var.g2 != z) {
            f12Var.g2 = z;
            f12Var.U1.invalidate();
        }
        if (!f12Var.l3 && !rd7.w1(i2).R3() && !yhf.h(i2).p() && f12Var.P0 > rd7.w1(i2).r4.y1.f() && f12Var.P0 < rd7.w1(i2).r4.z1.f()) {
            f12Var.l3 = true;
            f12Var.b1(this.c);
        }
        if (f12Var.k1) {
            if (h02Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(h02Var.getText().toString().trim())) {
                z2 = true;
            }
            f12Var.Z0(z2);
        }
        f12Var.O(true);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        f12 f12Var = this.d;
        if (f12Var.J4 == null) {
            f12Var.T();
        }
        if (f12Var.J4.getAdapter() != null) {
            f12Var.J4.setReversed(true);
            f12Var.J4.getAdapter().U(charSequence, f12Var.b2.getEditText().getSelectionStart(), null, false, false);
            f12Var.l1();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
