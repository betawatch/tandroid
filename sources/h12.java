// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class h12 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ h12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.d = callback;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        int i;
        byte b = this.a;
        boolean z2 = false;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                j22 j22Var = (j22) callback;
                atb atbVar = j22Var.a;
                hn hnVar = j22Var.B0;
                g12 g12Var = j22Var.N1;
                hn hnVar2 = j22Var.A0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    x12 x12Var = j22Var.H1;
                    if (x12Var != null) {
                        x12Var.P(x12Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    yw3.l(editable, g12Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                j22Var.M0 = codePointCount;
                j22Var.v0.a(codePointCount > 0, true);
                int i2 = j22Var.L0;
                if (i2 <= 0 || (i = i2 - j22Var.M0) > 100) {
                    hnVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new n81((Object) this, (byte) 13));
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
                if (!j22Var.h1) {
                    if (g12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(g12Var.getText().toString().trim())) {
                        z2 = true;
                    }
                    j22Var.Z0(z2);
                }
                j22Var.P(true);
                return;
            default:
                ozc ozcVar = (ozc) callback;
                if (!this.b) {
                    ozcVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    ozcVar.c.setSelection(editable.length());
                    return;
                } catch (Throwable th) {
                    this.c = false;
                    throw th;
                }
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                break;
            default:
                ozc ozcVar = (ozc) this.d;
                kzc kzcVar = ozcVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && kzcVar.getLayout() != null) {
                    ozcVar.O = kzcVar.getLayout().getLineLeft(0) - kzcVar.getScrollX();
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                j22 j22Var = (j22) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (j22Var.G4 == null) {
                    j22Var.U();
                }
                if (j22Var.G4.getAdapter() != null) {
                    j22Var.G4.setReversed(false);
                    j22Var.G4.getAdapter().U(charSequence, j22Var.N1.getEditText().getSelectionStart(), null, false, false);
                    j22Var.l1();
                    break;
                }
                break;
            default:
                this.b = i3 > 0 && TextUtils.equals(charSequence, "0");
                ozc ozcVar = (ozc) callback;
                if (!ozcVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        jxc jxcVar = ozcVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (jxcVar.y && jxcVar.r && jxcVar.E == -1) {
                            w69 w69Var = jxcVar.h;
                            if (w69Var == null) {
                                jxcVar.e0 = psb.f(jxcVar.e0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!w69Var.b()) {
                                jxcVar.h.setProgress(0.0f);
                                jxcVar.h.d();
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }
}
