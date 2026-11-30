// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v02 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ v02(KeyEvent.Callback callback, byte b) {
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
                s12 s12Var = (s12) callback;
                in inVar = s12Var.u1;
                u02 u02Var = s12Var.B2;
                in inVar2 = s12Var.t1;
                if (this.c != TextUtils.isEmpty(editable)) {
                    k12 k12Var = s12Var.v2;
                    if (k12Var != null) {
                        k12Var.E(k12Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    bw3.l(editable, u02Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                s12Var.F1 = codePointCount;
                s12Var.o1.a(codePointCount > 0, true);
                int i2 = s12Var.E1;
                if (i2 <= 0 || (i = i2 - s12Var.F1) > 100) {
                    inVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new lb1((Object) this, (byte) 11));
                    inVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    inVar2.c(xd6.E(j, ','), inVar2.getVisibility() == 0, true);
                    if (inVar2.getVisibility() != 0) {
                        inVar2.setVisibility(0);
                        inVar2.setAlpha(0.0f);
                        inVar2.setScaleX(0.5f);
                        inVar2.setScaleY(0.5f);
                    }
                    inVar2.animate().setListener(null).cancel();
                    inVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        vsb.U(inVar2, xrb.p7, s12Var.J0);
                        z = false;
                    } else {
                        vsb.U(inVar2, xrb.y6, s12Var.J0);
                        z = true;
                    }
                    inVar.c(xd6.E(j, ','), false, true);
                    inVar.setAlpha(1.0f);
                }
                if (s12Var.R2 != z) {
                    s12Var.R2 = z;
                    s12Var.F2.invalidate();
                }
                if (!s12Var.W1) {
                    if (u02Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(u02Var.getText().toString().trim())) {
                        z2 = true;
                    }
                    s12Var.x1(z2);
                }
                s12Var.J0(true);
                return;
            default:
                jyc jycVar = (jyc) callback;
                if (!this.b) {
                    jycVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    jycVar.c.setSelection(editable.length());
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
                jyc jycVar = (jyc) this.d;
                eyc eycVar = jycVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && eycVar.getLayout() != null) {
                    jycVar.O = eycVar.getLayout().getLineLeft(0) - eycVar.getScrollX();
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
                s12 s12Var = (s12) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (s12Var.B4 == null) {
                    s12Var.P0();
                }
                if (s12Var.B4.getAdapter() != null) {
                    s12Var.B4.setReversed(false);
                    s12Var.B4.getAdapter().U(charSequence, s12Var.B2.getEditText().getSelectionStart(), null, false, false);
                    s12Var.F1();
                    break;
                }
                break;
            default:
                this.b = i3 > 0 && TextUtils.equals(charSequence, "0");
                jyc jycVar = (jyc) callback;
                if (!jycVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        ewc ewcVar = jycVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (ewcVar.y && ewcVar.r && ewcVar.E == -1) {
                            s59 s59Var = ewcVar.h;
                            if (s59Var == null) {
                                ewcVar.e0 = irb.f(ewcVar.e0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!s59Var.b()) {
                                ewcVar.h.setProgress(0.0f);
                                ewcVar.h.d();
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
