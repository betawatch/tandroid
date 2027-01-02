// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lef implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mef b;

    public /* synthetic */ lef(mef mefVar, byte b) {
        this.a = b;
        this.b = mefVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        n39 n39Var;
        byte b = this.a;
        mef mefVar = this.b;
        switch (b) {
            case 0:
                if (mefVar.L) {
                    if (mefVar.K.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        pm.Y3(mefVar.K, true, 0.1f, true, true);
                    } else if (mefVar.K.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        pm.Y3(mefVar.K, false, 0.1f, true, true);
                    }
                }
                vja vjaVar = mefVar.H;
                if (vjaVar != null && mefVar.R != 2) {
                    vjaVar.a(!TextUtils.isEmpty(editable), true);
                    break;
                }
                break;
            default:
                if (!mefVar.P) {
                    byte b2 = mefVar.R;
                    if (b2 == 0) {
                        n39 animatedDrawable = mefVar.a.getAnimatedDrawable();
                        if (mefVar.n.length() <= 0) {
                            if (animatedDrawable != mefVar.f0[3] || mefVar.n.getTransformationMethod() != null) {
                                n39[] n39VarArr = mefVar.f0;
                                if (animatedDrawable != n39VarArr[5]) {
                                    n39VarArr[2].L(-1);
                                    n39 n39Var2 = mefVar.f0[2];
                                    if (animatedDrawable != n39Var2) {
                                        mefVar.a.setAnimation(n39Var2);
                                        mefVar.f0[2].J(49, false, false);
                                    }
                                    mefVar.a.d();
                                    break;
                                }
                            }
                            mefVar.a.setAnimation(mefVar.f0[4]);
                            mefVar.f0[4].P(false, 0.0f);
                            mefVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = mefVar.n.getTransformationMethod();
                            n39[] n39VarArr2 = mefVar.f0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != n39VarArr2[3]) {
                                    n39 n39Var3 = n39VarArr2[2];
                                    if (animatedDrawable == n39Var3) {
                                        if (n39Var3.e0 < 49) {
                                            n39Var3.L(49);
                                            break;
                                        }
                                    } else {
                                        mefVar.a.setAnimation(n39Var3);
                                        mefVar.f0[2].L(49);
                                        mefVar.f0[2].P(false, 0.0f);
                                        mefVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != n39VarArr2[3] && animatedDrawable != (n39Var = n39VarArr2[5])) {
                                mefVar.a.setAnimation(n39Var);
                                mefVar.f0[5].P(false, 0.0f);
                                mefVar.a.d();
                                break;
                            }
                        }
                    } else if (b2 == 1) {
                        try {
                            mefVar.f0[6].L((int) ((Math.min(1.0f, mefVar.n.getLayout().getLineWidth(0) / mefVar.n.getWidth()) * 142.0f) + 18.0f));
                            mefVar.a.d();
                            break;
                        } catch (Exception e) {
                            xc4.g(e, true);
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
