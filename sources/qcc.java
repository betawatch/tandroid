// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class qcc implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ucc b;

    public /* synthetic */ qcc(ucc uccVar, byte b) {
        this.a = b;
        this.b = uccVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        t69 t69Var;
        byte b = this.a;
        ucc uccVar = this.b;
        switch (b) {
            case 0:
                if (!uccVar.N) {
                    byte b2 = uccVar.P;
                    if (b2 != 0) {
                        if (b2 != 1) {
                            if (b2 == 8 && editable.length() > 0) {
                                uccVar.M0(true);
                                break;
                            }
                        } else {
                            try {
                                uccVar.g0[6].K((int) ((Math.min(1.0f, uccVar.n.getLayout().getLineWidth(0) / uccVar.n.getWidth()) * 142.0f) + 18.0f));
                                uccVar.a.d();
                                break;
                            } catch (Exception e) {
                                zd4.g(e, true);
                                return;
                            }
                        }
                    } else {
                        t69 animatedDrawable = uccVar.a.getAnimatedDrawable();
                        if (uccVar.n.length() <= 0) {
                            if (animatedDrawable != uccVar.g0[3] || uccVar.n.getTransformationMethod() != null) {
                                t69[] t69VarArr = uccVar.g0;
                                if (animatedDrawable != t69VarArr[5]) {
                                    t69VarArr[2].K(-1);
                                    t69 t69Var2 = uccVar.g0[2];
                                    if (animatedDrawable != t69Var2) {
                                        uccVar.a.setAnimation(t69Var2);
                                        uccVar.g0[2].I(49, false, false);
                                    }
                                    uccVar.a.d();
                                    break;
                                }
                            }
                            uccVar.a.setAnimation(uccVar.g0[4]);
                            uccVar.g0[4].O(false, 0.0f);
                            uccVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = uccVar.n.getTransformationMethod();
                            t69[] t69VarArr2 = uccVar.g0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != t69VarArr2[3]) {
                                    t69 t69Var3 = t69VarArr2[2];
                                    if (animatedDrawable == t69Var3) {
                                        if (t69Var3.b0 < 49) {
                                            t69Var3.K(49);
                                            break;
                                        }
                                    } else {
                                        uccVar.a.setAnimation(t69Var3);
                                        uccVar.g0[2].K(49);
                                        uccVar.g0[2].O(false, 0.0f);
                                        uccVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != t69VarArr2[3] && animatedDrawable != (t69Var = t69VarArr2[5])) {
                                uccVar.a.setAnimation(t69Var);
                                uccVar.g0[5].O(false, 0.0f);
                                uccVar.a.d();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                if (uccVar.G) {
                    if (uccVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        gl.U3(uccVar.F, true, 0.1f, true, true);
                        break;
                    } else if (uccVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        gl.U3(uccVar.F, false, 0.1f, true, true);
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
