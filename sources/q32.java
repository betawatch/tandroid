// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q32 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ q32(KeyEvent.Callback callback, byte b) {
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
                s42 s42Var = (s42) callback;
                bqd bqdVar = s42Var.a;
                ip ipVar = s42Var.E0;
                p32 p32Var = s42Var.Q1;
                ip ipVar2 = s42Var.D0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    g42 g42Var = s42Var.K1;
                    if (g42Var != null) {
                        g42Var.N(g42Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    o24.l(editable, p32Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                s42Var.P0 = codePointCount;
                s42Var.y0.a(codePointCount > 0, true);
                int i2 = s42Var.O0;
                if (i2 <= 0 || (i = i2 - s42Var.P0) > 100) {
                    ipVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new k01(this, (byte) 16));
                    ipVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    ipVar2.c(oo6.E(j, ','), ipVar2.getVisibility() == 0, true);
                    if (ipVar2.getVisibility() != 0) {
                        ipVar2.setVisibility(0);
                        ipVar2.setAlpha(0.0f);
                        ipVar2.setScaleX(0.5f);
                        ipVar2.setScaleY(0.5f);
                    }
                    ipVar2.animate().setListener(null).cancel();
                    ipVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        hrd.U(ipVar2, fqd.j7, bqdVar);
                        z = false;
                    } else {
                        hrd.U(ipVar2, fqd.s6, bqdVar);
                        z = true;
                    }
                    ipVar.c(oo6.E(j, ','), false, true);
                    ipVar.setAlpha(1.0f);
                }
                if (s42Var.g2 != z) {
                    s42Var.g2 = z;
                    s42Var.U1.invalidate();
                }
                if (!s42Var.k1) {
                    if (p32Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(p32Var.getText().toString().trim())) {
                        z2 = true;
                    }
                    s42Var.Z0(z2);
                }
                s42Var.N(true);
                return;
            default:
                mze mzeVar = (mze) callback;
                if (!this.b) {
                    mzeVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    mzeVar.c.setSelection(editable.length());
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
                mze mzeVar = (mze) this.d;
                ize izeVar = mzeVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && izeVar.getLayout() != null) {
                    mzeVar.R = izeVar.getLayout().getLineLeft(0) - izeVar.getScrollX();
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
                s42 s42Var = (s42) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (s42Var.J4 == null) {
                    s42Var.T();
                }
                if (s42Var.J4.getAdapter() != null) {
                    s42Var.J4.setReversed(false);
                    s42Var.J4.getAdapter().U(charSequence, s42Var.Q1.getEditText().getSelectionStart(), null, false, false);
                    s42Var.l1();
                    break;
                }
                break;
            default:
                this.b = i3 > 0 && TextUtils.equals(charSequence, "0");
                mze mzeVar = (mze) callback;
                if (!mzeVar.V && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        gxe gxeVar = mzeVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (gxeVar.y && gxeVar.r && gxeVar.H == -1) {
                            ti9 ti9Var = gxeVar.h;
                            if (ti9Var == null) {
                                gxeVar.h0 = uwb.y(gxeVar.h0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!ti9Var.b()) {
                                gxeVar.h.setProgress(0.0f);
                                gxeVar.h.d();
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
