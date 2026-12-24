// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tsc implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ usc b;

    public /* synthetic */ tsc(usc uscVar, byte b) {
        this.a = b;
        this.b = uscVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        vj9 vj9Var;
        byte b = this.a;
        usc uscVar = this.b;
        switch (b) {
            case 0:
                if (uscVar.L) {
                    if (uscVar.K.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        cn.X3(uscVar.K, true, 0.1f, true, true);
                    } else if (uscVar.K.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        cn.X3(uscVar.K, false, 0.1f, true, true);
                    }
                }
                y4b y4bVar = uscVar.H;
                if (y4bVar != null && uscVar.R != 2) {
                    y4bVar.a(!TextUtils.isEmpty(editable), true);
                    break;
                }
                break;
            default:
                if (!uscVar.P) {
                    byte b2 = uscVar.R;
                    if (b2 == 0) {
                        vj9 animatedDrawable = uscVar.a.getAnimatedDrawable();
                        if (uscVar.n.length() <= 0) {
                            if (animatedDrawable != uscVar.f0[3] || uscVar.n.getTransformationMethod() != null) {
                                vj9[] vj9VarArr = uscVar.f0;
                                if (animatedDrawable != vj9VarArr[5]) {
                                    vj9VarArr[2].L(-1);
                                    vj9 vj9Var2 = uscVar.f0[2];
                                    if (animatedDrawable != vj9Var2) {
                                        uscVar.a.setAnimation(vj9Var2);
                                        uscVar.f0[2].J(49, false, false);
                                    }
                                    uscVar.a.d();
                                    break;
                                }
                            }
                            uscVar.a.setAnimation(uscVar.f0[4]);
                            uscVar.f0[4].P(false, 0.0f);
                            uscVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = uscVar.n.getTransformationMethod();
                            vj9[] vj9VarArr2 = uscVar.f0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != vj9VarArr2[3]) {
                                    vj9 vj9Var3 = vj9VarArr2[2];
                                    if (animatedDrawable == vj9Var3) {
                                        if (vj9Var3.e0 < 49) {
                                            vj9Var3.L(49);
                                            break;
                                        }
                                    } else {
                                        uscVar.a.setAnimation(vj9Var3);
                                        uscVar.f0[2].L(49);
                                        uscVar.f0[2].P(false, 0.0f);
                                        uscVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != vj9VarArr2[3] && animatedDrawable != (vj9Var = vj9VarArr2[5])) {
                                uscVar.a.setAnimation(vj9Var);
                                uscVar.f0[5].P(false, 0.0f);
                                uscVar.a.d();
                                break;
                            }
                        }
                    } else if (b2 == 1) {
                        try {
                            uscVar.f0[6].L((int) ((Math.min(1.0f, uscVar.n.getLayout().getLineWidth(0) / uscVar.n.getWidth()) * 142.0f) + 18.0f));
                            uscVar.a.d();
                            break;
                        } catch (Exception e) {
                            tk4.g(e, true);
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
