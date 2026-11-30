// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                hn hnVar = s12Var.u1;
                u02 u02Var = s12Var.B2;
                hn hnVar2 = s12Var.t1;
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
                    yv3.l(editable, u02Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                s12Var.F1 = codePointCount;
                s12Var.o1.a(codePointCount > 0, true);
                int i2 = s12Var.E1;
                if (i2 <= 0 || (i = i2 - s12Var.F1) > 100) {
                    hnVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new lb1((Object) this, (byte) 11));
                    hnVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    hnVar2.c(sc6.E(j, ','), hnVar2.getVisibility() == 0, true);
                    if (hnVar2.getVisibility() != 0) {
                        hnVar2.setVisibility(0);
                        hnVar2.setAlpha(0.0f);
                        hnVar2.setScaleX(0.5f);
                        hnVar2.setScaleY(0.5f);
                    }
                    hnVar2.animate().setListener(null).cancel();
                    hnVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        nrb.U(hnVar2, pqb.p7, s12Var.J0);
                        z = false;
                    } else {
                        nrb.U(hnVar2, pqb.y6, s12Var.J0);
                        z = true;
                    }
                    hnVar.c(sc6.E(j, ','), false, true);
                    hnVar.setAlpha(1.0f);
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
                ywc ywcVar = (ywc) callback;
                if (!this.b) {
                    ywcVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    ywcVar.c.setSelection(editable.length());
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
                ywc ywcVar = (ywc) this.d;
                twc twcVar = ywcVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && twcVar.getLayout() != null) {
                    ywcVar.O = twcVar.getLayout().getLineLeft(0) - twcVar.getScrollX();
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
                ywc ywcVar = (ywc) callback;
                if (!ywcVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        uuc uucVar = ywcVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (uucVar.y && uucVar.r && uucVar.E == -1) {
                            m49 m49Var = uucVar.h;
                            if (m49Var == null) {
                                uucVar.e0 = mqb.f(uucVar.e0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!m49Var.b()) {
                                uucVar.h.setProgress(0.0f);
                                uucVar.h.d();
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
