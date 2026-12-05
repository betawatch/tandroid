// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class afc implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ efc b;

    public /* synthetic */ afc(efc efcVar, byte b) {
        this.a = b;
        this.b = efcVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        u89 u89Var;
        byte b = this.a;
        efc efcVar = this.b;
        switch (b) {
            case 0:
                if (!efcVar.N) {
                    byte b2 = efcVar.P;
                    if (b2 != 0) {
                        if (b2 != 1) {
                            if (b2 == 8 && editable.length() > 0) {
                                efcVar.M0(true);
                                break;
                            }
                        } else {
                            try {
                                efcVar.g0[6].L((int) ((Math.min(1.0f, efcVar.n.getLayout().getLineWidth(0) / efcVar.n.getWidth()) * 142.0f) + 18.0f));
                                efcVar.a.d();
                                break;
                            } catch (Exception e) {
                                ef4.g(e, true);
                                return;
                            }
                        }
                    } else {
                        u89 animatedDrawable = efcVar.a.getAnimatedDrawable();
                        if (efcVar.n.length() <= 0) {
                            if (animatedDrawable != efcVar.g0[3] || efcVar.n.getTransformationMethod() != null) {
                                u89[] u89VarArr = efcVar.g0;
                                if (animatedDrawable != u89VarArr[5]) {
                                    u89VarArr[2].L(-1);
                                    u89 u89Var2 = efcVar.g0[2];
                                    if (animatedDrawable != u89Var2) {
                                        efcVar.a.setAnimation(u89Var2);
                                        efcVar.g0[2].J(49, false, false);
                                    }
                                    efcVar.a.d();
                                    break;
                                }
                            }
                            efcVar.a.setAnimation(efcVar.g0[4]);
                            efcVar.g0[4].P(false, 0.0f);
                            efcVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = efcVar.n.getTransformationMethod();
                            u89[] u89VarArr2 = efcVar.g0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != u89VarArr2[3]) {
                                    u89 u89Var3 = u89VarArr2[2];
                                    if (animatedDrawable == u89Var3) {
                                        if (u89Var3.b0 < 49) {
                                            u89Var3.L(49);
                                            break;
                                        }
                                    } else {
                                        efcVar.a.setAnimation(u89Var3);
                                        efcVar.g0[2].L(49);
                                        efcVar.g0[2].P(false, 0.0f);
                                        efcVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != u89VarArr2[3] && animatedDrawable != (u89Var = u89VarArr2[5])) {
                                efcVar.a.setAnimation(u89Var);
                                efcVar.g0[5].P(false, 0.0f);
                                efcVar.a.d();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                if (efcVar.G) {
                    if (efcVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        pl.V3(efcVar.F, true, 0.1f, true, true);
                        break;
                    } else if (efcVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        pl.V3(efcVar.F, false, 0.1f, true, true);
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
