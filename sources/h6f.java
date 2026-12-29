// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h6f implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i6f b;

    public /* synthetic */ h6f(i6f i6fVar, byte b) {
        this.a = b;
        this.b = i6fVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ic9 ic9Var;
        byte b = this.a;
        i6f i6fVar = this.b;
        switch (b) {
            case 0:
                if (i6fVar.L) {
                    if (i6fVar.K.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        nm.Y3(i6fVar.K, true, 0.1f, true, true);
                    } else if (i6fVar.K.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        nm.Y3(i6fVar.K, false, 0.1f, true, true);
                    }
                }
                jva jvaVar = i6fVar.H;
                if (jvaVar != null && i6fVar.R != 2) {
                    jvaVar.a(!TextUtils.isEmpty(editable), true);
                    break;
                }
                break;
            default:
                if (!i6fVar.P) {
                    byte b2 = i6fVar.R;
                    if (b2 == 0) {
                        ic9 animatedDrawable = i6fVar.a.getAnimatedDrawable();
                        if (i6fVar.n.length() <= 0) {
                            if (animatedDrawable != i6fVar.f0[3] || i6fVar.n.getTransformationMethod() != null) {
                                ic9[] ic9VarArr = i6fVar.f0;
                                if (animatedDrawable != ic9VarArr[5]) {
                                    ic9VarArr[2].L(-1);
                                    ic9 ic9Var2 = i6fVar.f0[2];
                                    if (animatedDrawable != ic9Var2) {
                                        i6fVar.a.setAnimation(ic9Var2);
                                        i6fVar.f0[2].J(49, false, false);
                                    }
                                    i6fVar.a.d();
                                    break;
                                }
                            }
                            i6fVar.a.setAnimation(i6fVar.f0[4]);
                            i6fVar.f0[4].P(false, 0.0f);
                            i6fVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = i6fVar.n.getTransformationMethod();
                            ic9[] ic9VarArr2 = i6fVar.f0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != ic9VarArr2[3]) {
                                    ic9 ic9Var3 = ic9VarArr2[2];
                                    if (animatedDrawable == ic9Var3) {
                                        if (ic9Var3.e0 < 49) {
                                            ic9Var3.L(49);
                                            break;
                                        }
                                    } else {
                                        i6fVar.a.setAnimation(ic9Var3);
                                        i6fVar.f0[2].L(49);
                                        i6fVar.f0[2].P(false, 0.0f);
                                        i6fVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != ic9VarArr2[3] && animatedDrawable != (ic9Var = ic9VarArr2[5])) {
                                i6fVar.a.setAnimation(ic9Var);
                                i6fVar.f0[5].P(false, 0.0f);
                                i6fVar.a.d();
                                break;
                            }
                        }
                    } else if (b2 == 1) {
                        try {
                            i6fVar.f0[6].L((int) ((Math.min(1.0f, i6fVar.n.getLayout().getLineWidth(0) / i6fVar.n.getWidth()) * 142.0f) + 18.0f));
                            i6fVar.a.d();
                            break;
                        } catch (Exception e) {
                            ug4.g(e, true);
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
