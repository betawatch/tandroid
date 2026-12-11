// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sfc implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tfc b;

    public /* synthetic */ sfc(tfc tfcVar, byte b) {
        this.a = b;
        this.b = tfcVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        z99 z99Var;
        byte b = this.a;
        tfc tfcVar = this.b;
        switch (b) {
            case 0:
                if (tfcVar.I) {
                    if (tfcVar.H.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        am.W3(tfcVar.H, true, 0.1f, true, true);
                    } else if (tfcVar.H.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        am.W3(tfcVar.H, false, 0.1f, true, true);
                    }
                }
                tta ttaVar = tfcVar.E;
                if (ttaVar != null && tfcVar.O != 2) {
                    ttaVar.a(!TextUtils.isEmpty(editable), true);
                    break;
                }
                break;
            default:
                if (!tfcVar.M) {
                    byte b2 = tfcVar.O;
                    if (b2 == 0) {
                        z99 animatedDrawable = tfcVar.a.getAnimatedDrawable();
                        if (tfcVar.n.length() <= 0) {
                            if (animatedDrawable != tfcVar.c0[3] || tfcVar.n.getTransformationMethod() != null) {
                                z99[] z99VarArr = tfcVar.c0;
                                if (animatedDrawable != z99VarArr[5]) {
                                    z99VarArr[2].L(-1);
                                    z99 z99Var2 = tfcVar.c0[2];
                                    if (animatedDrawable != z99Var2) {
                                        tfcVar.a.setAnimation(z99Var2);
                                        tfcVar.c0[2].J(49, false, false);
                                    }
                                    tfcVar.a.d();
                                    break;
                                }
                            }
                            tfcVar.a.setAnimation(tfcVar.c0[4]);
                            tfcVar.c0[4].P(false, 0.0f);
                            tfcVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = tfcVar.n.getTransformationMethod();
                            z99[] z99VarArr2 = tfcVar.c0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != z99VarArr2[3]) {
                                    z99 z99Var3 = z99VarArr2[2];
                                    if (animatedDrawable == z99Var3) {
                                        if (z99Var3.b0 < 49) {
                                            z99Var3.L(49);
                                            break;
                                        }
                                    } else {
                                        tfcVar.a.setAnimation(z99Var3);
                                        tfcVar.c0[2].L(49);
                                        tfcVar.c0[2].P(false, 0.0f);
                                        tfcVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != z99VarArr2[3] && animatedDrawable != (z99Var = z99VarArr2[5])) {
                                tfcVar.a.setAnimation(z99Var);
                                tfcVar.c0[5].P(false, 0.0f);
                                tfcVar.a.d();
                                break;
                            }
                        }
                    } else if (b2 == 1) {
                        try {
                            tfcVar.c0[6].L((int) ((Math.min(1.0f, tfcVar.n.getLayout().getLineWidth(0) / tfcVar.n.getWidth()) * 142.0f) + 18.0f));
                            tfcVar.a.d();
                            break;
                        } catch (Exception e) {
                            lf4.g(e, true);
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
