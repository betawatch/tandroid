// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c22 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final /* synthetic */ e c;
    public final /* synthetic */ b32 d;

    public c22(b32 b32Var, e eVar) {
        this.d = b32Var;
        this.c = eVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        int i;
        b32 b32Var = this.d;
        nvb nvbVar = b32Var.a;
        ao aoVar = b32Var.A0;
        b22 b22Var = b32Var.Y1;
        int i2 = b32Var.N2;
        ao aoVar2 = b32Var.B0;
        if (this.b != TextUtils.isEmpty(editable)) {
            p22 p22Var = b32Var.H1;
            if (p22Var != null) {
                p22Var.P(p22Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z2 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            yx3.l(editable, b22Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        b32Var.M0 = codePointCount;
        b32Var.v0.a(codePointCount > 0, true);
        int i3 = b32Var.L0;
        if (i3 <= 0 || (i = i3 - b32Var.M0) > 100) {
            aoVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new f91(this, (byte) 14));
            aoVar.setAlpha(0.0f);
            z = true;
        } else {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            aoVar2.c(fg6.E(j, ','), aoVar2.getVisibility() == 0, true);
            if (aoVar2.getVisibility() != 0) {
                aoVar2.setVisibility(0);
                aoVar2.setAlpha(0.0f);
                aoVar2.setScaleX(0.5f);
                aoVar2.setScaleY(0.5f);
            }
            aoVar2.animate().setListener(null).cancel();
            aoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                qwb.U(aoVar2, svb.p7, nvbVar);
                z = false;
            } else {
                qwb.U(aoVar2, svb.y6, nvbVar);
                z = true;
            }
            aoVar.c(fg6.E(j, ','), false, true);
            aoVar.setAlpha(1.0f);
        }
        if (b32Var.d2 != z) {
            b32Var.d2 = z;
            b32Var.R1.invalidate();
        }
        if (!b32Var.i3 && !qh7.s1(i2).N3() && !uic.h(i2).p() && b32Var.M0 > qh7.s1(i2).n4.r1.f() && b32Var.M0 < qh7.s1(i2).n4.s1.f()) {
            b32Var.i3 = true;
            b32Var.b1(this.c);
        }
        if (b32Var.h1) {
            if (b22Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(b22Var.getText().toString().trim())) {
                z2 = true;
            }
            b32Var.Z0(z2);
        }
        b32Var.P(true);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        b32 b32Var = this.d;
        if (b32Var.G4 == null) {
            b32Var.U();
        }
        if (b32Var.G4.getAdapter() != null) {
            b32Var.G4.setReversed(true);
            b32Var.G4.getAdapter().U(charSequence, b32Var.Y1.getEditText().getSelectionStart(), null, false, false);
            b32Var.l1();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
