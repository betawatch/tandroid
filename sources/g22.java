// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g22 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final /* synthetic */ e c;
    public final /* synthetic */ f32 d;

    public g22(f32 f32Var, e eVar) {
        this.d = f32Var;
        this.c = eVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        int i;
        f32 f32Var = this.d;
        iwb iwbVar = f32Var.a;
        io ioVar = f32Var.A0;
        f22 f22Var = f32Var.Y1;
        int i2 = f32Var.N2;
        io ioVar2 = f32Var.B0;
        if (this.b != TextUtils.isEmpty(editable)) {
            t22 t22Var = f32Var.H1;
            if (t22Var != null) {
                t22Var.P(t22Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z2 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            dy3.l(editable, f22Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        f32Var.M0 = codePointCount;
        f32Var.v0.a(codePointCount > 0, true);
        int i3 = f32Var.L0;
        if (i3 <= 0 || (i = i3 - f32Var.M0) > 100) {
            ioVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new l91(this, (byte) 14));
            ioVar.setAlpha(0.0f);
            z = true;
        } else {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            ioVar2.c(kh6.E(j, ','), ioVar2.getVisibility() == 0, true);
            if (ioVar2.getVisibility() != 0) {
                ioVar2.setVisibility(0);
                ioVar2.setAlpha(0.0f);
                ioVar2.setScaleX(0.5f);
                ioVar2.setScaleY(0.5f);
            }
            ioVar2.animate().setListener(null).cancel();
            ioVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                lxb.U(ioVar2, nwb.p7, iwbVar);
                z = false;
            } else {
                lxb.U(ioVar2, nwb.y6, iwbVar);
                z = true;
            }
            ioVar.c(kh6.E(j, ','), false, true);
            ioVar.setAlpha(1.0f);
        }
        if (f32Var.d2 != z) {
            f32Var.d2 = z;
            f32Var.R1.invalidate();
        }
        if (!f32Var.i3 && !xi7.s1(i2).N3() && !njc.h(i2).p() && f32Var.M0 > xi7.s1(i2).n4.r1.f() && f32Var.M0 < xi7.s1(i2).n4.s1.f()) {
            f32Var.i3 = true;
            f32Var.b1(this.c);
        }
        if (f32Var.h1) {
            if (f22Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(f22Var.getText().toString().trim())) {
                z2 = true;
            }
            f32Var.Z0(z2);
        }
        f32Var.P(true);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        f32 f32Var = this.d;
        if (f32Var.G4 == null) {
            f32Var.U();
        }
        if (f32Var.G4.getAdapter() != null) {
            f32Var.G4.setReversed(true);
            f32Var.G4.getAdapter().U(charSequence, f32Var.Y1.getEditText().getSelectionStart(), null, false, false);
            f32Var.l1();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
