// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class shc implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ thc b;

    public /* synthetic */ shc(thc thcVar, byte b) {
        this.a = b;
        this.b = thcVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        db9 db9Var;
        byte b = this.a;
        thc thcVar = this.b;
        switch (b) {
            case 0:
                if (thcVar.I) {
                    if (thcVar.H.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        bm.W3(thcVar.H, true, 0.1f, true, true);
                    } else if (thcVar.H.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        bm.W3(thcVar.H, false, 0.1f, true, true);
                    }
                }
                eva evaVar = thcVar.E;
                if (evaVar != null && thcVar.O != 2) {
                    evaVar.a(!TextUtils.isEmpty(editable), true);
                    break;
                }
                break;
            default:
                if (!thcVar.M) {
                    byte b2 = thcVar.O;
                    if (b2 == 0) {
                        db9 animatedDrawable = thcVar.a.getAnimatedDrawable();
                        if (thcVar.n.length() <= 0) {
                            if (animatedDrawable != thcVar.c0[3] || thcVar.n.getTransformationMethod() != null) {
                                db9[] db9VarArr = thcVar.c0;
                                if (animatedDrawable != db9VarArr[5]) {
                                    db9VarArr[2].L(-1);
                                    db9 db9Var2 = thcVar.c0[2];
                                    if (animatedDrawable != db9Var2) {
                                        thcVar.a.setAnimation(db9Var2);
                                        thcVar.c0[2].J(49, false, false);
                                    }
                                    thcVar.a.d();
                                    break;
                                }
                            }
                            thcVar.a.setAnimation(thcVar.c0[4]);
                            thcVar.c0[4].P(false, 0.0f);
                            thcVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = thcVar.n.getTransformationMethod();
                            db9[] db9VarArr2 = thcVar.c0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != db9VarArr2[3]) {
                                    db9 db9Var3 = db9VarArr2[2];
                                    if (animatedDrawable == db9Var3) {
                                        if (db9Var3.b0 < 49) {
                                            db9Var3.L(49);
                                            break;
                                        }
                                    } else {
                                        thcVar.a.setAnimation(db9Var3);
                                        thcVar.c0[2].L(49);
                                        thcVar.c0[2].P(false, 0.0f);
                                        thcVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != db9VarArr2[3] && animatedDrawable != (db9Var = db9VarArr2[5])) {
                                thcVar.a.setAnimation(db9Var);
                                thcVar.c0[5].P(false, 0.0f);
                                thcVar.a.d();
                                break;
                            }
                        }
                    } else if (b2 == 1) {
                        try {
                            thcVar.c0[6].L((int) ((Math.min(1.0f, thcVar.n.getLayout().getLineWidth(0) / thcVar.n.getWidth()) * 142.0f) + 18.0f));
                            thcVar.a.d();
                            break;
                        } catch (Exception e) {
                            bg4.g(e, true);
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
