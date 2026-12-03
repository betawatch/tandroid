// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u12 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ u12(KeyEvent.Callback callback, byte b) {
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
                w22 w22Var = (w22) callback;
                rtb rtbVar = w22Var.a;
                un unVar = w22Var.B0;
                t12 t12Var = w22Var.N1;
                un unVar2 = w22Var.A0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    k22 k22Var = w22Var.H1;
                    if (k22Var != null) {
                        k22Var.P(k22Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    sx3.l(editable, t12Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                w22Var.M0 = codePointCount;
                w22Var.v0.a(codePointCount > 0, true);
                int i2 = w22Var.L0;
                if (i2 <= 0 || (i = i2 - w22Var.M0) > 100) {
                    unVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new z81((Object) this, (byte) 13));
                    unVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    unVar2.c(of6.E(j, ','), unVar2.getVisibility() == 0, true);
                    if (unVar2.getVisibility() != 0) {
                        unVar2.setVisibility(0);
                        unVar2.setAlpha(0.0f);
                        unVar2.setScaleX(0.5f);
                        unVar2.setScaleY(0.5f);
                    }
                    unVar2.animate().setListener(null).cancel();
                    unVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        uub.U(unVar2, wtb.p7, rtbVar);
                        z = false;
                    } else {
                        uub.U(unVar2, wtb.y6, rtbVar);
                        z = true;
                    }
                    unVar.c(of6.E(j, ','), false, true);
                    unVar.setAlpha(1.0f);
                }
                if (w22Var.d2 != z) {
                    w22Var.d2 = z;
                    w22Var.R1.invalidate();
                }
                if (!w22Var.h1) {
                    if (t12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(t12Var.getText().toString().trim())) {
                        z2 = true;
                    }
                    w22Var.Z0(z2);
                }
                w22Var.P(true);
                return;
            default:
                i0d i0dVar = (i0d) callback;
                if (!this.b) {
                    i0dVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    i0dVar.c.setSelection(editable.length());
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
                i0d i0dVar = (i0d) this.d;
                e0d e0dVar = i0dVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && e0dVar.getLayout() != null) {
                    i0dVar.O = e0dVar.getLayout().getLineLeft(0) - e0dVar.getScrollX();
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
                w22 w22Var = (w22) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (w22Var.G4 == null) {
                    w22Var.U();
                }
                if (w22Var.G4.getAdapter() != null) {
                    w22Var.G4.setReversed(false);
                    w22Var.G4.getAdapter().U(charSequence, w22Var.N1.getEditText().getSelectionStart(), null, false, false);
                    w22Var.l1();
                    break;
                }
                break;
            default:
                this.b = i3 > 0 && TextUtils.equals(charSequence, "0");
                i0d i0dVar = (i0d) callback;
                if (!i0dVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        eyc eycVar = i0dVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (eycVar.y && eycVar.r && eycVar.E == -1) {
                            n79 n79Var = eycVar.h;
                            if (n79Var == null) {
                                eycVar.e0 = ttb.f(eycVar.e0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!n79Var.b()) {
                                eycVar.h.setProgress(0.0f);
                                eycVar.h.d();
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
