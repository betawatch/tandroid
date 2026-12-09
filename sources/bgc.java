// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bgc implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fgc b;

    public /* synthetic */ bgc(fgc fgcVar, byte b) {
        this.a = b;
        this.b = fgcVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ia9 ia9Var;
        byte b = this.a;
        fgc fgcVar = this.b;
        switch (b) {
            case 0:
                if (!fgcVar.N) {
                    byte b2 = fgcVar.P;
                    if (b2 != 0) {
                        if (b2 != 1) {
                            if (b2 == 8 && editable.length() > 0) {
                                fgcVar.M0(true);
                                break;
                            }
                        } else {
                            try {
                                fgcVar.g0[6].L((int) ((Math.min(1.0f, fgcVar.n.getLayout().getLineWidth(0) / fgcVar.n.getWidth()) * 142.0f) + 18.0f));
                                fgcVar.a.d();
                                break;
                            } catch (Exception e) {
                                mf4.g(e, true);
                                return;
                            }
                        }
                    } else {
                        ia9 animatedDrawable = fgcVar.a.getAnimatedDrawable();
                        if (fgcVar.n.length() <= 0) {
                            if (animatedDrawable != fgcVar.g0[3] || fgcVar.n.getTransformationMethod() != null) {
                                ia9[] ia9VarArr = fgcVar.g0;
                                if (animatedDrawable != ia9VarArr[5]) {
                                    ia9VarArr[2].L(-1);
                                    ia9 ia9Var2 = fgcVar.g0[2];
                                    if (animatedDrawable != ia9Var2) {
                                        fgcVar.a.setAnimation(ia9Var2);
                                        fgcVar.g0[2].J(49, false, false);
                                    }
                                    fgcVar.a.d();
                                    break;
                                }
                            }
                            fgcVar.a.setAnimation(fgcVar.g0[4]);
                            fgcVar.g0[4].P(false, 0.0f);
                            fgcVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = fgcVar.n.getTransformationMethod();
                            ia9[] ia9VarArr2 = fgcVar.g0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != ia9VarArr2[3]) {
                                    ia9 ia9Var3 = ia9VarArr2[2];
                                    if (animatedDrawable == ia9Var3) {
                                        if (ia9Var3.b0 < 49) {
                                            ia9Var3.L(49);
                                            break;
                                        }
                                    } else {
                                        fgcVar.a.setAnimation(ia9Var3);
                                        fgcVar.g0[2].L(49);
                                        fgcVar.g0[2].P(false, 0.0f);
                                        fgcVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != ia9VarArr2[3] && animatedDrawable != (ia9Var = ia9VarArr2[5])) {
                                fgcVar.a.setAnimation(ia9Var);
                                fgcVar.g0[5].P(false, 0.0f);
                                fgcVar.a.d();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                if (fgcVar.G) {
                    if (fgcVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        bm.W3(fgcVar.F, true, 0.1f, true, true);
                        break;
                    } else if (fgcVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        bm.W3(fgcVar.F, false, 0.1f, true, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
