// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mef implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nef b;

    public /* synthetic */ mef(nef nefVar, byte b) {
        this.a = b;
        this.b = nefVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        a79 a79Var;
        byte b = this.a;
        nef nefVar = this.b;
        switch (b) {
            case 0:
                if (nefVar.L) {
                    if (nefVar.K.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        pm.Y3(nefVar.K, true, 0.1f, true, true);
                    } else if (nefVar.K.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        pm.Y3(nefVar.K, false, 0.1f, true, true);
                    }
                }
                soa soaVar = nefVar.H;
                if (soaVar != null && nefVar.R != 2) {
                    soaVar.a(!TextUtils.isEmpty(editable), true);
                    break;
                }
                break;
            default:
                if (!nefVar.P) {
                    byte b2 = nefVar.R;
                    if (b2 == 0) {
                        a79 animatedDrawable = nefVar.a.getAnimatedDrawable();
                        if (nefVar.n.length() <= 0) {
                            if (animatedDrawable != nefVar.f0[3] || nefVar.n.getTransformationMethod() != null) {
                                a79[] a79VarArr = nefVar.f0;
                                if (animatedDrawable != a79VarArr[5]) {
                                    a79VarArr[2].L(-1);
                                    a79 a79Var2 = nefVar.f0[2];
                                    if (animatedDrawable != a79Var2) {
                                        nefVar.a.setAnimation(a79Var2);
                                        nefVar.f0[2].J(49, false, false);
                                    }
                                    nefVar.a.d();
                                    break;
                                }
                            }
                            nefVar.a.setAnimation(nefVar.f0[4]);
                            nefVar.f0[4].P(false, 0.0f);
                            nefVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = nefVar.n.getTransformationMethod();
                            a79[] a79VarArr2 = nefVar.f0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != a79VarArr2[3]) {
                                    a79 a79Var3 = a79VarArr2[2];
                                    if (animatedDrawable == a79Var3) {
                                        if (a79Var3.e0 < 49) {
                                            a79Var3.L(49);
                                            break;
                                        }
                                    } else {
                                        nefVar.a.setAnimation(a79Var3);
                                        nefVar.f0[2].L(49);
                                        nefVar.f0[2].P(false, 0.0f);
                                        nefVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != a79VarArr2[3] && animatedDrawable != (a79Var = a79VarArr2[5])) {
                                nefVar.a.setAnimation(a79Var);
                                nefVar.f0[5].P(false, 0.0f);
                                nefVar.a.d();
                                break;
                            }
                        }
                    } else if (b2 == 1) {
                        try {
                            nefVar.f0[6].L((int) ((Math.min(1.0f, nefVar.n.getLayout().getLineWidth(0) / nefVar.n.getWidth()) * 142.0f) + 18.0f));
                            nefVar.a.d();
                            break;
                        } catch (Exception e) {
                            qe4.g(e, true);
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
