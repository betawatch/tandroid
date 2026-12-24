// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kkc implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lkc b;

    public /* synthetic */ kkc(lkc lkcVar, byte b) {
        this.a = b;
        this.b = lkcVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        cd9 cd9Var;
        byte b = this.a;
        lkc lkcVar = this.b;
        switch (b) {
            case 0:
                if (lkcVar.I) {
                    if (lkcVar.H.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        bm.X3(lkcVar.H, true, 0.1f, true, true);
                    } else if (lkcVar.H.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        bm.X3(lkcVar.H, false, 0.1f, true, true);
                    }
                }
                gxa gxaVar = lkcVar.E;
                if (gxaVar != null && lkcVar.O != 2) {
                    gxaVar.a(!TextUtils.isEmpty(editable), true);
                    break;
                }
                break;
            default:
                if (!lkcVar.M) {
                    byte b2 = lkcVar.O;
                    if (b2 == 0) {
                        cd9 animatedDrawable = lkcVar.a.getAnimatedDrawable();
                        if (lkcVar.n.length() <= 0) {
                            if (animatedDrawable != lkcVar.c0[3] || lkcVar.n.getTransformationMethod() != null) {
                                cd9[] cd9VarArr = lkcVar.c0;
                                if (animatedDrawable != cd9VarArr[5]) {
                                    cd9VarArr[2].L(-1);
                                    cd9 cd9Var2 = lkcVar.c0[2];
                                    if (animatedDrawable != cd9Var2) {
                                        lkcVar.a.setAnimation(cd9Var2);
                                        lkcVar.c0[2].J(49, false, false);
                                    }
                                    lkcVar.a.d();
                                    break;
                                }
                            }
                            lkcVar.a.setAnimation(lkcVar.c0[4]);
                            lkcVar.c0[4].P(false, 0.0f);
                            lkcVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = lkcVar.n.getTransformationMethod();
                            cd9[] cd9VarArr2 = lkcVar.c0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != cd9VarArr2[3]) {
                                    cd9 cd9Var3 = cd9VarArr2[2];
                                    if (animatedDrawable == cd9Var3) {
                                        if (cd9Var3.b0 < 49) {
                                            cd9Var3.L(49);
                                            break;
                                        }
                                    } else {
                                        lkcVar.a.setAnimation(cd9Var3);
                                        lkcVar.c0[2].L(49);
                                        lkcVar.c0[2].P(false, 0.0f);
                                        lkcVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != cd9VarArr2[3] && animatedDrawable != (cd9Var = cd9VarArr2[5])) {
                                lkcVar.a.setAnimation(cd9Var);
                                lkcVar.c0[5].P(false, 0.0f);
                                lkcVar.a.d();
                                break;
                            }
                        }
                    } else if (b2 == 1) {
                        try {
                            lkcVar.c0[6].L((int) ((Math.min(1.0f, lkcVar.n.getLayout().getLineWidth(0) / lkcVar.n.getWidth()) * 142.0f) + 18.0f));
                            lkcVar.a.d();
                            break;
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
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
