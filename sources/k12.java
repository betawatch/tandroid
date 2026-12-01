// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class k12 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final /* synthetic */ e c;
    public final /* synthetic */ j22 d;

    public k12(j22 j22Var, e eVar) {
        this.d = j22Var;
        this.c = eVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        int i;
        j22 j22Var = this.d;
        atb atbVar = j22Var.a;
        hn hnVar = j22Var.A0;
        j12 j12Var = j22Var.Y1;
        int i2 = j22Var.N2;
        hn hnVar2 = j22Var.B0;
        if (this.b != TextUtils.isEmpty(editable)) {
            x12 x12Var = j22Var.H1;
            if (x12Var != null) {
                x12Var.P(x12Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z2 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            yw3.l(editable, j12Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        j22Var.M0 = codePointCount;
        j22Var.v0.a(codePointCount > 0, true);
        int i3 = j22Var.L0;
        if (i3 <= 0 || (i = i3 - j22Var.M0) > 100) {
            hnVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new n81(this, (byte) 14));
            hnVar.setAlpha(0.0f);
            z = true;
        } else {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            hnVar2.c(ue6.E(j, ','), hnVar2.getVisibility() == 0, true);
            if (hnVar2.getVisibility() != 0) {
                hnVar2.setVisibility(0);
                hnVar2.setAlpha(0.0f);
                hnVar2.setScaleX(0.5f);
                hnVar2.setScaleY(0.5f);
            }
            hnVar2.animate().setListener(null).cancel();
            hnVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                cub.U(hnVar2, etb.p7, atbVar);
                z = false;
            } else {
                cub.U(hnVar2, etb.y6, atbVar);
                z = true;
            }
            hnVar.c(ue6.E(j, ','), false, true);
            hnVar.setAlpha(1.0f);
        }
        if (j22Var.d2 != z) {
            j22Var.d2 = z;
            j22Var.R1.invalidate();
        }
        if (!j22Var.i3 && !fg7.s1(i2).M3() && !dgc.h(i2).p() && j22Var.M0 > fg7.s1(i2).l4.p1.f() && j22Var.M0 < fg7.s1(i2).l4.q1.f()) {
            j22Var.i3 = true;
            j22Var.b1(this.c);
        }
        if (j22Var.h1) {
            if (j12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(j12Var.getText().toString().trim())) {
                z2 = true;
            }
            j22Var.Z0(z2);
        }
        j22Var.P(true);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        j22 j22Var = this.d;
        if (j22Var.G4 == null) {
            j22Var.U();
        }
        if (j22Var.G4.getAdapter() != null) {
            j22Var.G4.setReversed(true);
            j22Var.G4.getAdapter().U(charSequence, j22Var.Y1.getEditText().getSelectionStart(), null, false, false);
            j22Var.l1();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
