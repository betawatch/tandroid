// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                hvb hvbVar = w22Var.a;
                vn vnVar = w22Var.B0;
                t12 t12Var = w22Var.N1;
                vn vnVar2 = w22Var.A0;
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
                    ux3.l(editable, t12Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                w22Var.M0 = codePointCount;
                w22Var.v0.a(codePointCount > 0, true);
                int i2 = w22Var.L0;
                if (i2 <= 0 || (i = i2 - w22Var.M0) > 100) {
                    vnVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new a91((Object) this, (byte) 13));
                    vnVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    vnVar2.c(ag6.E(j, ','), vnVar2.getVisibility() == 0, true);
                    if (vnVar2.getVisibility() != 0) {
                        vnVar2.setVisibility(0);
                        vnVar2.setAlpha(0.0f);
                        vnVar2.setScaleX(0.5f);
                        vnVar2.setScaleY(0.5f);
                    }
                    vnVar2.animate().setListener(null).cancel();
                    vnVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        jwb.U(vnVar2, lvb.p7, hvbVar);
                        z = false;
                    } else {
                        jwb.U(vnVar2, lvb.y6, hvbVar);
                        z = true;
                    }
                    vnVar.c(ag6.E(j, ','), false, true);
                    vnVar.setAlpha(1.0f);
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
                w1d w1dVar = (w1d) callback;
                if (!this.b) {
                    w1dVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    w1dVar.c.setSelection(editable.length());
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
                w1d w1dVar = (w1d) this.d;
                s1d s1dVar = w1dVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && s1dVar.getLayout() != null) {
                    w1dVar.O = s1dVar.getLayout().getLineLeft(0) - s1dVar.getScrollX();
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
                w1d w1dVar = (w1d) callback;
                if (!w1dVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        vzc vzcVar = w1dVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (vzcVar.y && vzcVar.r && vzcVar.E == -1) {
                            x89 x89Var = vzcVar.h;
                            if (x89Var == null) {
                                vzcVar.e0 = wub.f(vzcVar.e0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!x89Var.b()) {
                                vzcVar.h.setProgress(0.0f);
                                vzcVar.h.d();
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
