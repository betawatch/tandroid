// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class v12 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ v12(KeyEvent.Callback callback, byte b) {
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
                x22 x22Var = (x22) callback;
                stb stbVar = x22Var.a;
                vn vnVar = x22Var.B0;
                u12 u12Var = x22Var.N1;
                vn vnVar2 = x22Var.A0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    l22 l22Var = x22Var.H1;
                    if (l22Var != null) {
                        l22Var.P(l22Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    tx3.l(editable, u12Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                x22Var.M0 = codePointCount;
                x22Var.v0.a(codePointCount > 0, true);
                int i2 = x22Var.L0;
                if (i2 <= 0 || (i = i2 - x22Var.M0) > 100) {
                    vnVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new a91((Object) this, (byte) 13));
                    vnVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    vnVar2.c(qf6.E(j, ','), vnVar2.getVisibility() == 0, true);
                    if (vnVar2.getVisibility() != 0) {
                        vnVar2.setVisibility(0);
                        vnVar2.setAlpha(0.0f);
                        vnVar2.setScaleX(0.5f);
                        vnVar2.setScaleY(0.5f);
                    }
                    vnVar2.animate().setListener(null).cancel();
                    vnVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        uub.U(vnVar2, wtb.p7, stbVar);
                        z = false;
                    } else {
                        uub.U(vnVar2, wtb.y6, stbVar);
                        z = true;
                    }
                    vnVar.c(qf6.E(j, ','), false, true);
                    vnVar.setAlpha(1.0f);
                }
                if (x22Var.d2 != z) {
                    x22Var.d2 = z;
                    x22Var.R1.invalidate();
                }
                if (!x22Var.h1) {
                    if (u12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(u12Var.getText().toString().trim())) {
                        z2 = true;
                    }
                    x22Var.Z0(z2);
                }
                x22Var.P(true);
                return;
            default:
                j0d j0dVar = (j0d) callback;
                if (!this.b) {
                    j0dVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    j0dVar.c.setSelection(editable.length());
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
                j0d j0dVar = (j0d) this.d;
                f0d f0dVar = j0dVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && f0dVar.getLayout() != null) {
                    j0dVar.O = f0dVar.getLayout().getLineLeft(0) - f0dVar.getScrollX();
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
                x22 x22Var = (x22) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (x22Var.G4 == null) {
                    x22Var.U();
                }
                if (x22Var.G4.getAdapter() != null) {
                    x22Var.G4.setReversed(false);
                    x22Var.G4.getAdapter().U(charSequence, x22Var.N1.getEditText().getSelectionStart(), null, false, false);
                    x22Var.l1();
                    break;
                }
                break;
            default:
                this.b = i3 > 0 && TextUtils.equals(charSequence, "0");
                j0d j0dVar = (j0d) callback;
                if (!j0dVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        fyc fycVar = j0dVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (fycVar.y && fycVar.r && fycVar.E == -1) {
                            o79 o79Var = fycVar.h;
                            if (o79Var == null) {
                                fycVar.e0 = ep9.y(fycVar.e0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!o79Var.b()) {
                                fycVar.h.setProgress(0.0f);
                                fycVar.h.d();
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
