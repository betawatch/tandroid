// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t32 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final /* synthetic */ e c;
    public final /* synthetic */ s42 d;

    public t32(s42 s42Var, e eVar) {
        this.d = s42Var;
        this.c = eVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        int i;
        s42 s42Var = this.d;
        bqd bqdVar = s42Var.a;
        ip ipVar = s42Var.D0;
        s32 s32Var = s42Var.b2;
        int i2 = s42Var.Q2;
        ip ipVar2 = s42Var.E0;
        if (this.b != TextUtils.isEmpty(editable)) {
            g42 g42Var = s42Var.K1;
            if (g42Var != null) {
                g42Var.N(g42Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z2 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            o24.l(editable, s32Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        s42Var.P0 = codePointCount;
        s42Var.y0.a(codePointCount > 0, true);
        int i3 = s42Var.O0;
        if (i3 <= 0 || (i = i3 - s42Var.P0) > 100) {
            ipVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new k01(this, (byte) 17));
            ipVar.setAlpha(0.0f);
            z = true;
        } else {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            ipVar2.c(oo6.E(j, ','), ipVar2.getVisibility() == 0, true);
            if (ipVar2.getVisibility() != 0) {
                ipVar2.setVisibility(0);
                ipVar2.setAlpha(0.0f);
                ipVar2.setScaleX(0.5f);
                ipVar2.setScaleY(0.5f);
            }
            ipVar2.animate().setListener(null).cancel();
            ipVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                hrd.U(ipVar2, fqd.j7, bqdVar);
                z = false;
            } else {
                hrd.U(ipVar2, fqd.s6, bqdVar);
                z = true;
            }
            ipVar.c(oo6.E(j, ','), false, true);
            ipVar.setAlpha(1.0f);
        }
        if (s42Var.g2 != z) {
            s42Var.g2 = z;
            s42Var.U1.invalidate();
        }
        if (!s42Var.l3 && !wp7.w1(i2).T3() && !aee.h(i2).p() && s42Var.P0 > wp7.w1(i2).r4.w1.f() && s42Var.P0 < wp7.w1(i2).r4.x1.f()) {
            s42Var.l3 = true;
            s42Var.b1(this.c);
        }
        if (s42Var.k1) {
            if (s32Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(s32Var.getText().toString().trim())) {
                z2 = true;
            }
            s42Var.Z0(z2);
        }
        s42Var.N(true);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        s42 s42Var = this.d;
        if (s42Var.J4 == null) {
            s42Var.T();
        }
        if (s42Var.J4.getAdapter() != null) {
            s42Var.J4.setReversed(true);
            s42Var.J4.getAdapter().U(charSequence, s42Var.b2.getEditText().getSelectionStart(), null, false, false);
            s42Var.l1();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
