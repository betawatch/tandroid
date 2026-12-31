// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t02 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ t02(KeyEvent.Callback callback, byte b) {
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
                wue wueVar = s12Var.a;
                xo xoVar = s12Var.E0;
                s02 s02Var = s12Var.Q1;
                xo xoVar2 = s12Var.D0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    g12 g12Var = s12Var.K1;
                    if (g12Var != null) {
                        g12Var.N(g12Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    wx3.l(editable, s02Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                s12Var.P0 = codePointCount;
                s12Var.y0.a(codePointCount > 0, true);
                int i2 = s12Var.O0;
                if (i2 <= 0 || (i = i2 - s12Var.P0) > 100) {
                    xoVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new hz0(this, (byte) 15));
                    xoVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    xoVar2.c(rf6.E(j, ','), xoVar2.getVisibility() == 0, true);
                    if (xoVar2.getVisibility() != 0) {
                        xoVar2.setVisibility(0);
                        xoVar2.setAlpha(0.0f);
                        xoVar2.setScaleX(0.5f);
                        xoVar2.setScaleY(0.5f);
                    }
                    xoVar2.animate().setListener(null).cancel();
                    xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        bwe.U(xoVar2, ave.j7, wueVar);
                        z = false;
                    } else {
                        bwe.U(xoVar2, ave.s6, wueVar);
                        z = true;
                    }
                    xoVar.c(rf6.E(j, ','), false, true);
                    xoVar.setAlpha(1.0f);
                }
                if (s12Var.g2 != z) {
                    s12Var.g2 = z;
                    s12Var.U1.invalidate();
                }
                if (!s12Var.k1) {
                    if (s02Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(s02Var.getText().toString().trim())) {
                        z2 = true;
                    }
                    s12Var.Z0(z2);
                }
                s12Var.N(true);
                return;
            default:
                d3g d3gVar = (d3g) callback;
                if (!this.b) {
                    d3gVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    d3gVar.c.setSelection(editable.length());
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
                d3g d3gVar = (d3g) this.d;
                z2g z2gVar = d3gVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && z2gVar.getLayout() != null) {
                    d3gVar.R = z2gVar.getLayout().getLineLeft(0) - z2gVar.getScrollX();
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
                if (s12Var.J4 == null) {
                    s12Var.T();
                }
                if (s12Var.J4.getAdapter() != null) {
                    s12Var.J4.setReversed(false);
                    s12Var.J4.getAdapter().U(charSequence, s12Var.Q1.getEditText().getSelectionStart(), null, false, false);
                    s12Var.l1();
                    break;
                }
                break;
            default:
                this.b = i3 > 0 && TextUtils.equals(charSequence, "0");
                d3g d3gVar = (d3g) callback;
                if (!d3gVar.V && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        b1g b1gVar = d3gVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (b1gVar.y && b1gVar.r && b1gVar.H == -1) {
                            d79 d79Var = b1gVar.h;
                            if (d79Var == null) {
                                b1gVar.h0 = loa.y(b1gVar.h0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!d79Var.b()) {
                                b1gVar.h.setProgress(0.0f);
                                b1gVar.h.d();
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
