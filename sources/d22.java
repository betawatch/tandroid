// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class d22 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ d22(KeyEvent.Callback callback, byte b) {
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
                f32 f32Var = (f32) callback;
                iwb iwbVar = f32Var.a;
                io ioVar = f32Var.B0;
                c22 c22Var = f32Var.N1;
                io ioVar2 = f32Var.A0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    t22 t22Var = f32Var.H1;
                    if (t22Var != null) {
                        t22Var.P(t22Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    dy3.l(editable, c22Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                f32Var.M0 = codePointCount;
                f32Var.v0.a(codePointCount > 0, true);
                int i2 = f32Var.L0;
                if (i2 <= 0 || (i = i2 - f32Var.M0) > 100) {
                    ioVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new l91((Object) this, (byte) 13));
                    ioVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    ioVar2.c(kh6.E(j, ','), ioVar2.getVisibility() == 0, true);
                    if (ioVar2.getVisibility() != 0) {
                        ioVar2.setVisibility(0);
                        ioVar2.setAlpha(0.0f);
                        ioVar2.setScaleX(0.5f);
                        ioVar2.setScaleY(0.5f);
                    }
                    ioVar2.animate().setListener(null).cancel();
                    ioVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        lxb.U(ioVar2, nwb.p7, iwbVar);
                        z = false;
                    } else {
                        lxb.U(ioVar2, nwb.y6, iwbVar);
                        z = true;
                    }
                    ioVar.c(kh6.E(j, ','), false, true);
                    ioVar.setAlpha(1.0f);
                }
                if (f32Var.d2 != z) {
                    f32Var.d2 = z;
                    f32Var.R1.invalidate();
                }
                if (!f32Var.h1) {
                    if (c22Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(c22Var.getText().toString().trim())) {
                        z2 = true;
                    }
                    f32Var.Z0(z2);
                }
                f32Var.P(true);
                return;
            default:
                z2d z2dVar = (z2d) callback;
                if (!this.b) {
                    z2dVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    z2dVar.c.setSelection(editable.length());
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
                z2d z2dVar = (z2d) this.d;
                v2d v2dVar = z2dVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && v2dVar.getLayout() != null) {
                    z2dVar.O = v2dVar.getLayout().getLineLeft(0) - v2dVar.getScrollX();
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
                f32 f32Var = (f32) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (f32Var.G4 == null) {
                    f32Var.U();
                }
                if (f32Var.G4.getAdapter() != null) {
                    f32Var.G4.setReversed(false);
                    f32Var.G4.getAdapter().U(charSequence, f32Var.N1.getEditText().getSelectionStart(), null, false, false);
                    f32Var.l1();
                    break;
                }
                break;
            default:
                this.b = i3 > 0 && TextUtils.equals(charSequence, "0");
                z2d z2dVar = (z2d) callback;
                if (!z2dVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        v0d v0dVar = z2dVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (v0dVar.y && v0dVar.r && v0dVar.E == -1) {
                            la9 la9Var = v0dVar.h;
                            if (la9Var == null) {
                                v0dVar.e0 = kwb.f(v0dVar.e0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!la9Var.b()) {
                                v0dVar.h.setProgress(0.0f);
                                v0dVar.h.d();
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
