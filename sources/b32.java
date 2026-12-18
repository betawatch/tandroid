// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b32 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ b32(KeyEvent.Callback callback, byte b) {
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
                d42 d42Var = (d42) callback;
                f6c f6cVar = d42Var.a;
                ko koVar = d42Var.E0;
                a32 a32Var = d42Var.Q1;
                ko koVar2 = d42Var.D0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    r32 r32Var = d42Var.K1;
                    if (r32Var != null) {
                        r32Var.O(r32Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    m14.l(editable, a32Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                d42Var.P0 = codePointCount;
                d42Var.y0.a(codePointCount > 0, true);
                int i2 = d42Var.O0;
                if (i2 <= 0 || (i = i2 - d42Var.P0) > 100) {
                    koVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new fa1((Object) this, (byte) 14));
                    koVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    koVar2.c(on6.E(j, ','), koVar2.getVisibility() == 0, true);
                    if (koVar2.getVisibility() != 0) {
                        koVar2.setVisibility(0);
                        koVar2.setAlpha(0.0f);
                        koVar2.setScaleX(0.5f);
                        koVar2.setScaleY(0.5f);
                    }
                    koVar2.animate().setListener(null).cancel();
                    koVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        m7c.U(koVar2, j6c.j7, f6cVar);
                        z = false;
                    } else {
                        m7c.U(koVar2, j6c.s6, f6cVar);
                        z = true;
                    }
                    koVar.c(on6.E(j, ','), false, true);
                    koVar.setAlpha(1.0f);
                }
                if (d42Var.g2 != z) {
                    d42Var.g2 = z;
                    d42Var.U1.invalidate();
                }
                if (!d42Var.k1) {
                    if (a32Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(a32Var.getText().toString().trim())) {
                        z2 = true;
                    }
                    d42Var.Z0(z2);
                }
                d42Var.O(true);
                return;
            default:
                efd efdVar = (efd) callback;
                if (!this.b) {
                    efdVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    efdVar.c.setSelection(editable.length());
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
                efd efdVar = (efd) this.d;
                afd afdVar = efdVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && afdVar.getLayout() != null) {
                    efdVar.R = afdVar.getLayout().getLineLeft(0) - afdVar.getScrollX();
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
                d42 d42Var = (d42) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (d42Var.J4 == null) {
                    d42Var.T();
                }
                if (d42Var.J4.getAdapter() != null) {
                    d42Var.J4.setReversed(false);
                    d42Var.J4.getAdapter().U(charSequence, d42Var.Q1.getEditText().getSelectionStart(), null, false, false);
                    d42Var.l1();
                    break;
                }
                break;
            default:
                this.b = i3 > 0 && TextUtils.equals(charSequence, "0");
                efd efdVar = (efd) callback;
                if (!efdVar.V && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        add addVar = efdVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (addVar.y && addVar.r && addVar.H == -1) {
                            ei9 ei9Var = addVar.h;
                            if (ei9Var == null) {
                                addVar.h0 = cyb.y(addVar.h0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!ei9Var.b()) {
                                addVar.h.setProgress(0.0f);
                                addVar.h.d();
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
