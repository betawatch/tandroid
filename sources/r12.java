// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r12 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ r12(KeyEvent.Callback callback, byte b) {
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
                o22 o22Var = (o22) callback;
                jo joVar = o22Var.u1;
                q12 q12Var = o22Var.B2;
                jo joVar2 = o22Var.t1;
                if (this.c != TextUtils.isEmpty(editable)) {
                    g22 g22Var = o22Var.v2;
                    if (g22Var != null) {
                        g22Var.E(g22Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    uw3.l(editable, q12Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                o22Var.F1 = codePointCount;
                o22Var.o1.a(codePointCount > 0, true);
                int i2 = o22Var.E1;
                if (i2 <= 0 || (i = i2 - o22Var.F1) > 100) {
                    joVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new c91((Object) this, (byte) 13));
                    joVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    joVar2.c(nd6.E(j, ','), joVar2.getVisibility() == 0, true);
                    if (joVar2.getVisibility() != 0) {
                        joVar2.setVisibility(0);
                        joVar2.setAlpha(0.0f);
                        joVar2.setScaleX(0.5f);
                        joVar2.setScaleY(0.5f);
                    }
                    joVar2.animate().setListener(null).cancel();
                    joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        asb.U(joVar2, brb.p7, o22Var.J0);
                        z = false;
                    } else {
                        asb.U(joVar2, brb.y6, o22Var.J0);
                        z = true;
                    }
                    joVar.c(nd6.E(j, ','), false, true);
                    joVar.setAlpha(1.0f);
                }
                if (o22Var.R2 != z) {
                    o22Var.R2 = z;
                    o22Var.F2.invalidate();
                }
                if (!o22Var.W1) {
                    if (q12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(q12Var.getText().toString().trim())) {
                        z2 = true;
                    }
                    o22Var.x1(z2);
                }
                o22Var.J0(true);
                return;
            default:
                ixc ixcVar = (ixc) callback;
                if (!this.b) {
                    ixcVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    ixcVar.c.setSelection(editable.length());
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
                ixc ixcVar = (ixc) this.d;
                exc excVar = ixcVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && excVar.getLayout() != null) {
                    ixcVar.O = excVar.getLayout().getLineLeft(0) - excVar.getScrollX();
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
                o22 o22Var = (o22) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (o22Var.B4 == null) {
                    o22Var.P0();
                }
                if (o22Var.B4.getAdapter() != null) {
                    o22Var.B4.setReversed(false);
                    o22Var.B4.getAdapter().U(charSequence, o22Var.B2.getEditText().getSelectionStart(), null, false, false);
                    o22Var.F1();
                    break;
                }
                break;
            default:
                this.b = i3 > 0 && TextUtils.equals(charSequence, "0");
                ixc ixcVar = (ixc) callback;
                if (!ixcVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        evc evcVar = ixcVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (evcVar.y && evcVar.r && evcVar.E == -1) {
                            t49 t49Var = evcVar.h;
                            if (t49Var == null) {
                                evcVar.e0 = yqb.f(evcVar.e0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!t49Var.b()) {
                                evcVar.h.setProgress(0.0f);
                                evcVar.h.d();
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
