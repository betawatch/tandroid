// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p2f implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q2f b;

    public /* synthetic */ p2f(q2f q2fVar, byte b) {
        this.a = b;
        this.b = q2fVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        pa9 pa9Var;
        byte b = this.a;
        q2f q2fVar = this.b;
        switch (b) {
            case 0:
                if (q2fVar.L) {
                    if (q2fVar.K.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        nm.Y3(q2fVar.K, true, 0.1f, true, true);
                    } else if (q2fVar.K.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        nm.Y3(q2fVar.K, false, 0.1f, true, true);
                    }
                }
                pta ptaVar = q2fVar.H;
                if (ptaVar != null && q2fVar.R != 2) {
                    ptaVar.a(!TextUtils.isEmpty(editable), true);
                    break;
                }
                break;
            default:
                if (!q2fVar.P) {
                    byte b2 = q2fVar.R;
                    if (b2 == 0) {
                        pa9 animatedDrawable = q2fVar.a.getAnimatedDrawable();
                        if (q2fVar.n.length() <= 0) {
                            if (animatedDrawable != q2fVar.f0[3] || q2fVar.n.getTransformationMethod() != null) {
                                pa9[] pa9VarArr = q2fVar.f0;
                                if (animatedDrawable != pa9VarArr[5]) {
                                    pa9VarArr[2].L(-1);
                                    pa9 pa9Var2 = q2fVar.f0[2];
                                    if (animatedDrawable != pa9Var2) {
                                        q2fVar.a.setAnimation(pa9Var2);
                                        q2fVar.f0[2].J(49, false, false);
                                    }
                                    q2fVar.a.d();
                                    break;
                                }
                            }
                            q2fVar.a.setAnimation(q2fVar.f0[4]);
                            q2fVar.f0[4].P(false, 0.0f);
                            q2fVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = q2fVar.n.getTransformationMethod();
                            pa9[] pa9VarArr2 = q2fVar.f0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != pa9VarArr2[3]) {
                                    pa9 pa9Var3 = pa9VarArr2[2];
                                    if (animatedDrawable == pa9Var3) {
                                        if (pa9Var3.e0 < 49) {
                                            pa9Var3.L(49);
                                            break;
                                        }
                                    } else {
                                        q2fVar.a.setAnimation(pa9Var3);
                                        q2fVar.f0[2].L(49);
                                        q2fVar.f0[2].P(false, 0.0f);
                                        q2fVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != pa9VarArr2[3] && animatedDrawable != (pa9Var = pa9VarArr2[5])) {
                                q2fVar.a.setAnimation(pa9Var);
                                q2fVar.f0[5].P(false, 0.0f);
                                q2fVar.a.d();
                                break;
                            }
                        }
                    } else if (b2 == 1) {
                        try {
                            q2fVar.f0[6].L((int) ((Math.min(1.0f, q2fVar.n.getLayout().getLineWidth(0) / q2fVar.n.getWidth()) * 142.0f) + 18.0f));
                            q2fVar.a.d();
                            break;
                        } catch (Exception e) {
                            tg4.g(e, true);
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
