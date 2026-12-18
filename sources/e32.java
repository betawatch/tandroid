// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e32 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final /* synthetic */ e c;
    public final /* synthetic */ d42 d;

    public e32(d42 d42Var, e eVar) {
        this.d = d42Var;
        this.c = eVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        int i;
        d42 d42Var = this.d;
        f6c f6cVar = d42Var.a;
        ko koVar = d42Var.D0;
        d32 d32Var = d42Var.b2;
        int i2 = d42Var.Q2;
        ko koVar2 = d42Var.E0;
        if (this.b != TextUtils.isEmpty(editable)) {
            r32 r32Var = d42Var.K1;
            if (r32Var != null) {
                r32Var.O(r32Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z2 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            m14.l(editable, d32Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        d42Var.P0 = codePointCount;
        d42Var.y0.a(codePointCount > 0, true);
        int i3 = d42Var.O0;
        if (i3 <= 0 || (i = i3 - d42Var.P0) > 100) {
            koVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new fa1(this, (byte) 15));
            koVar.setAlpha(0.0f);
            z = true;
        } else {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            koVar2.c(on6.E(j, ','), koVar2.getVisibility() == 0, true);
            if (koVar2.getVisibility() != 0) {
                koVar2.setVisibility(0);
                koVar2.setAlpha(0.0f);
                koVar2.setScaleX(0.5f);
                koVar2.setScaleY(0.5f);
            }
            koVar2.animate().setListener(null).cancel();
            koVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                m7c.U(koVar2, j6c.j7, f6cVar);
                z = false;
            } else {
                m7c.U(koVar2, j6c.s6, f6cVar);
                z = true;
            }
            koVar.c(on6.E(j, ','), false, true);
            koVar.setAlpha(1.0f);
        }
        if (d42Var.g2 != z) {
            d42Var.g2 = z;
            d42Var.U1.invalidate();
        }
        if (!d42Var.l3 && !ep7.s1(i2).N3() && !ztc.h(i2).p() && d42Var.P0 > ep7.s1(i2).q4.q1.f() && d42Var.P0 < ep7.s1(i2).q4.r1.f()) {
            d42Var.l3 = true;
            d42Var.b1(this.c);
        }
        if (d42Var.k1) {
            if (d32Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(d32Var.getText().toString().trim())) {
                z2 = true;
            }
            d42Var.Z0(z2);
        }
        d42Var.O(true);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        d42 d42Var = this.d;
        if (d42Var.J4 == null) {
            d42Var.T();
        }
        if (d42Var.J4.getAdapter() != null) {
            d42Var.J4.setReversed(true);
            d42Var.J4.getAdapter().U(charSequence, d42Var.b2.getEditText().getSelectionStart(), null, false, false);
            d42Var.l1();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
