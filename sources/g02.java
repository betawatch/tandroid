// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g02 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ g02(KeyEvent.Callback callback, byte b) {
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
                f12 f12Var = (f12) callback;
                ave aveVar = f12Var.a;
                xo xoVar = f12Var.E0;
                f02 f02Var = f12Var.Q1;
                xo xoVar2 = f12Var.D0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    t02 t02Var = f12Var.K1;
                    if (t02Var != null) {
                        t02Var.O(t02Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    lw3.l(editable, f02Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                f12Var.P0 = codePointCount;
                f12Var.y0.a(codePointCount > 0, true);
                int i2 = f12Var.O0;
                if (i2 <= 0 || (i = i2 - f12Var.P0) > 100) {
                    xoVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new cz0(this, (byte) 15));
                    xoVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    xoVar2.c(md6.E(j, ','), xoVar2.getVisibility() == 0, true);
                    if (xoVar2.getVisibility() != 0) {
                        xoVar2.setVisibility(0);
                        xoVar2.setAlpha(0.0f);
                        xoVar2.setScaleX(0.5f);
                        xoVar2.setScaleY(0.5f);
                    }
                    xoVar2.animate().setListener(null).cancel();
                    xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        fwe.U(xoVar2, eve.j7, aveVar);
                        z = false;
                    } else {
                        fwe.U(xoVar2, eve.s6, aveVar);
                        z = true;
                    }
                    xoVar.c(md6.E(j, ','), false, true);
                    xoVar.setAlpha(1.0f);
                }
                if (f12Var.g2 != z) {
                    f12Var.g2 = z;
                    f12Var.U1.invalidate();
                }
                if (!f12Var.k1) {
                    if (f02Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(f02Var.getText().toString().trim())) {
                        z2 = true;
                    }
                    f12Var.Z0(z2);
                }
                f12Var.O(true);
                return;
            default:
                a3g a3gVar = (a3g) callback;
                if (!this.b) {
                    a3gVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    a3gVar.c.setSelection(editable.length());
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
                a3g a3gVar = (a3g) this.d;
                w2g w2gVar = a3gVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && w2gVar.getLayout() != null) {
                    a3gVar.R = w2gVar.getLayout().getLineLeft(0) - w2gVar.getScrollX();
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
                f12 f12Var = (f12) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (f12Var.J4 == null) {
                    f12Var.T();
                }
                if (f12Var.J4.getAdapter() != null) {
                    f12Var.J4.setReversed(false);
                    f12Var.J4.getAdapter().U(charSequence, f12Var.Q1.getEditText().getSelectionStart(), null, false, false);
                    f12Var.l1();
                    break;
                }
                break;
            default:
                this.b = i3 > 0 && TextUtils.equals(charSequence, "0");
                a3g a3gVar = (a3g) callback;
                if (!a3gVar.V && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        x0g x0gVar = a3gVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (x0gVar.y && x0gVar.r && x0gVar.H == -1) {
                            p39 p39Var = x0gVar.h;
                            if (p39Var == null) {
                                x0gVar.h0 = dja.x(x0gVar.h0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!p39Var.b()) {
                                x0gVar.h.setProgress(0.0f);
                                x0gVar.h.d();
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
