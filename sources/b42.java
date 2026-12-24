// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b42 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final /* synthetic */ e c;
    public final /* synthetic */ a52 d;

    public b42(a52 a52Var, e eVar) {
        this.d = a52Var;
        this.c = eVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        int i;
        a52 a52Var = this.d;
        h8c h8cVar = a52Var.a;
        kp kpVar = a52Var.D0;
        a42 a42Var = a52Var.b2;
        int i2 = a52Var.Q2;
        kp kpVar2 = a52Var.E0;
        if (this.b != TextUtils.isEmpty(editable)) {
            o42 o42Var = a52Var.K1;
            if (o42Var != null) {
                o42Var.O(o42Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z2 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            u24.l(editable, a42Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        a52Var.P0 = codePointCount;
        a52Var.y0.a(codePointCount > 0, true);
        int i3 = a52Var.O0;
        if (i3 <= 0 || (i = i3 - a52Var.P0) > 100) {
            kpVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new q01(this, (byte) 17));
            kpVar.setAlpha(0.0f);
            z = true;
        } else {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            kpVar2.c(xo6.E(j, ','), kpVar2.getVisibility() == 0, true);
            if (kpVar2.getVisibility() != 0) {
                kpVar2.setVisibility(0);
                kpVar2.setAlpha(0.0f);
                kpVar2.setScaleX(0.5f);
                kpVar2.setScaleY(0.5f);
            }
            kpVar2.animate().setListener(null).cancel();
            kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                n9c.U(kpVar2, l8c.j7, h8cVar);
                z = false;
            } else {
                n9c.U(kpVar2, l8c.s6, h8cVar);
                z = true;
            }
            kpVar.c(xo6.E(j, ','), false, true);
            kpVar.setAlpha(1.0f);
        }
        if (a52Var.g2 != z) {
            a52Var.g2 = z;
            a52Var.U1.invalidate();
        }
        if (!a52Var.l3 && !pq7.v1(i2).R3() && !hwc.h(i2).p() && a52Var.P0 > pq7.v1(i2).r4.v1.f() && a52Var.P0 < pq7.v1(i2).r4.w1.f()) {
            a52Var.l3 = true;
            a52Var.b1(this.c);
        }
        if (a52Var.k1) {
            if (a42Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(a42Var.getText().toString().trim())) {
                z2 = true;
            }
            a52Var.Z0(z2);
        }
        a52Var.O(true);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        a52 a52Var = this.d;
        if (a52Var.J4 == null) {
            a52Var.T();
        }
        if (a52Var.J4.getAdapter() != null) {
            a52Var.J4.setReversed(true);
            a52Var.J4.getAdapter().U(charSequence, a52Var.b2.getEditText().getSelectionStart(), null, false, false);
            a52Var.l1();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
