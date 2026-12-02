// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ldc implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pdc b;

    public /* synthetic */ ldc(pdc pdcVar, byte b) {
        this.a = b;
        this.b = pdcVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        l79 l79Var;
        byte b = this.a;
        pdc pdcVar = this.b;
        switch (b) {
            case 0:
                if (!pdcVar.N) {
                    byte b2 = pdcVar.P;
                    if (b2 != 0) {
                        if (b2 != 1) {
                            if (b2 == 8 && editable.length() > 0) {
                                pdcVar.M0(true);
                                break;
                            }
                        } else {
                            try {
                                pdcVar.g0[6].K((int) ((Math.min(1.0f, pdcVar.n.getLayout().getLineWidth(0) / pdcVar.n.getWidth()) * 142.0f) + 18.0f));
                                pdcVar.a.d();
                                break;
                            } catch (Exception e) {
                                ve4.g(e, true);
                                return;
                            }
                        }
                    } else {
                        l79 animatedDrawable = pdcVar.a.getAnimatedDrawable();
                        if (pdcVar.n.length() <= 0) {
                            if (animatedDrawable != pdcVar.g0[3] || pdcVar.n.getTransformationMethod() != null) {
                                l79[] l79VarArr = pdcVar.g0;
                                if (animatedDrawable != l79VarArr[5]) {
                                    l79VarArr[2].K(-1);
                                    l79 l79Var2 = pdcVar.g0[2];
                                    if (animatedDrawable != l79Var2) {
                                        pdcVar.a.setAnimation(l79Var2);
                                        pdcVar.g0[2].I(49, false, false);
                                    }
                                    pdcVar.a.d();
                                    break;
                                }
                            }
                            pdcVar.a.setAnimation(pdcVar.g0[4]);
                            pdcVar.g0[4].O(false, 0.0f);
                            pdcVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = pdcVar.n.getTransformationMethod();
                            l79[] l79VarArr2 = pdcVar.g0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != l79VarArr2[3]) {
                                    l79 l79Var3 = l79VarArr2[2];
                                    if (animatedDrawable == l79Var3) {
                                        if (l79Var3.b0 < 49) {
                                            l79Var3.K(49);
                                            break;
                                        }
                                    } else {
                                        pdcVar.a.setAnimation(l79Var3);
                                        pdcVar.g0[2].K(49);
                                        pdcVar.g0[2].O(false, 0.0f);
                                        pdcVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != l79VarArr2[3] && animatedDrawable != (l79Var = l79VarArr2[5])) {
                                pdcVar.a.setAnimation(l79Var);
                                pdcVar.g0[5].O(false, 0.0f);
                                pdcVar.a.d();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                if (pdcVar.G) {
                    if (pdcVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        ol.U3(pdcVar.F, true, 0.1f, true, true);
                        break;
                    } else if (pdcVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        ol.U3(pdcVar.F, false, 0.1f, true, true);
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
