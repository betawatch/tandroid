// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cac implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gac b;

    public /* synthetic */ cac(gac gacVar, byte b) {
        this.a = b;
        this.b = gacVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        j49 j49Var;
        byte b = this.a;
        gac gacVar = this.b;
        switch (b) {
            case 0:
                if (!gacVar.N) {
                    byte b2 = gacVar.P;
                    if (b2 != 0) {
                        if (b2 != 1) {
                            if (b2 == 8 && editable.length() > 0) {
                                gacVar.L0(true);
                                break;
                            }
                        } else {
                            try {
                                gacVar.g0[6].K((int) ((Math.min(1.0f, gacVar.n.getLayout().getLineWidth(0) / gacVar.n.getWidth()) * 142.0f) + 18.0f));
                                gacVar.a.d();
                                break;
                            } catch (Exception e) {
                                yc4.g(e, true);
                                return;
                            }
                        }
                    } else {
                        j49 animatedDrawable = gacVar.a.getAnimatedDrawable();
                        if (gacVar.n.length() <= 0) {
                            if (animatedDrawable != gacVar.g0[3] || gacVar.n.getTransformationMethod() != null) {
                                j49[] j49VarArr = gacVar.g0;
                                if (animatedDrawable != j49VarArr[5]) {
                                    j49VarArr[2].K(-1);
                                    j49 j49Var2 = gacVar.g0[2];
                                    if (animatedDrawable != j49Var2) {
                                        gacVar.a.setAnimation(j49Var2);
                                        gacVar.g0[2].I(49, false, false);
                                    }
                                    gacVar.a.d();
                                    break;
                                }
                            }
                            gacVar.a.setAnimation(gacVar.g0[4]);
                            gacVar.g0[4].O(false, 0.0f);
                            gacVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = gacVar.n.getTransformationMethod();
                            j49[] j49VarArr2 = gacVar.g0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != j49VarArr2[3]) {
                                    j49 j49Var3 = j49VarArr2[2];
                                    if (animatedDrawable == j49Var3) {
                                        if (j49Var3.b0 < 49) {
                                            j49Var3.K(49);
                                            break;
                                        }
                                    } else {
                                        gacVar.a.setAnimation(j49Var3);
                                        gacVar.g0[2].K(49);
                                        gacVar.g0[2].O(false, 0.0f);
                                        gacVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != j49VarArr2[3] && animatedDrawable != (j49Var = j49VarArr2[5])) {
                                gacVar.a.setAnimation(j49Var);
                                gacVar.g0[5].O(false, 0.0f);
                                gacVar.a.d();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                if (gacVar.G) {
                    if (gacVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        gl.U3(gacVar.F, true, 0.1f, true, true);
                        break;
                    } else if (gacVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        gl.U3(gacVar.F, false, 0.1f, true, true);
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
