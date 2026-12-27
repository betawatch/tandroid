// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lae implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mae b;

    public /* synthetic */ lae(mae maeVar, byte b) {
        this.a = b;
        this.b = maeVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        qi9 qi9Var;
        byte b = this.a;
        mae maeVar = this.b;
        switch (b) {
            case 0:
                if (maeVar.L) {
                    if (maeVar.K.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        an.Y3(maeVar.K, true, 0.1f, true, true);
                    } else if (maeVar.K.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        an.Y3(maeVar.K, false, 0.1f, true, true);
                    }
                }
                r3b r3bVar = maeVar.H;
                if (r3bVar != null && maeVar.R != 2) {
                    r3bVar.a(!TextUtils.isEmpty(editable), true);
                    break;
                }
                break;
            default:
                if (!maeVar.P) {
                    byte b2 = maeVar.R;
                    if (b2 == 0) {
                        qi9 animatedDrawable = maeVar.a.getAnimatedDrawable();
                        if (maeVar.n.length() <= 0) {
                            if (animatedDrawable != maeVar.f0[3] || maeVar.n.getTransformationMethod() != null) {
                                qi9[] qi9VarArr = maeVar.f0;
                                if (animatedDrawable != qi9VarArr[5]) {
                                    qi9VarArr[2].L(-1);
                                    qi9 qi9Var2 = maeVar.f0[2];
                                    if (animatedDrawable != qi9Var2) {
                                        maeVar.a.setAnimation(qi9Var2);
                                        maeVar.f0[2].J(49, false, false);
                                    }
                                    maeVar.a.d();
                                    break;
                                }
                            }
                            maeVar.a.setAnimation(maeVar.f0[4]);
                            maeVar.f0[4].P(false, 0.0f);
                            maeVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = maeVar.n.getTransformationMethod();
                            qi9[] qi9VarArr2 = maeVar.f0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != qi9VarArr2[3]) {
                                    qi9 qi9Var3 = qi9VarArr2[2];
                                    if (animatedDrawable == qi9Var3) {
                                        if (qi9Var3.e0 < 49) {
                                            qi9Var3.L(49);
                                            break;
                                        }
                                    } else {
                                        maeVar.a.setAnimation(qi9Var3);
                                        maeVar.f0[2].L(49);
                                        maeVar.f0[2].P(false, 0.0f);
                                        maeVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != qi9VarArr2[3] && animatedDrawable != (qi9Var = qi9VarArr2[5])) {
                                maeVar.a.setAnimation(qi9Var);
                                maeVar.f0[5].P(false, 0.0f);
                                maeVar.a.d();
                                break;
                            }
                        }
                    } else if (b2 == 1) {
                        try {
                            maeVar.f0[6].L((int) ((Math.min(1.0f, maeVar.n.getLayout().getLineWidth(0) / maeVar.n.getWidth()) * 142.0f) + 18.0f));
                            maeVar.a.d();
                            break;
                        } catch (Exception e) {
                            lk4.g(e, true);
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
