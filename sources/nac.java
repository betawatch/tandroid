// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nac implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rac b;

    public /* synthetic */ nac(rac racVar, byte b) {
        this.a = b;
        this.b = racVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        q49 q49Var;
        byte b = this.a;
        rac racVar = this.b;
        switch (b) {
            case 0:
                if (!racVar.N) {
                    byte b2 = racVar.P;
                    if (b2 != 0) {
                        if (b2 != 1) {
                            if (b2 == 8 && editable.length() > 0) {
                                racVar.M0(true);
                                break;
                            }
                        } else {
                            try {
                                racVar.g0[6].K((int) ((Math.min(1.0f, racVar.n.getLayout().getLineWidth(0) / racVar.n.getWidth()) * 142.0f) + 18.0f));
                                racVar.a.d();
                                break;
                            } catch (Exception e) {
                                fd4.g(e, true);
                                return;
                            }
                        }
                    } else {
                        q49 animatedDrawable = racVar.a.getAnimatedDrawable();
                        if (racVar.n.length() <= 0) {
                            if (animatedDrawable != racVar.g0[3] || racVar.n.getTransformationMethod() != null) {
                                q49[] q49VarArr = racVar.g0;
                                if (animatedDrawable != q49VarArr[5]) {
                                    q49VarArr[2].K(-1);
                                    q49 q49Var2 = racVar.g0[2];
                                    if (animatedDrawable != q49Var2) {
                                        racVar.a.setAnimation(q49Var2);
                                        racVar.g0[2].I(49, false, false);
                                    }
                                    racVar.a.d();
                                    break;
                                }
                            }
                            racVar.a.setAnimation(racVar.g0[4]);
                            racVar.g0[4].O(false, 0.0f);
                            racVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = racVar.n.getTransformationMethod();
                            q49[] q49VarArr2 = racVar.g0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != q49VarArr2[3]) {
                                    q49 q49Var3 = q49VarArr2[2];
                                    if (animatedDrawable == q49Var3) {
                                        if (q49Var3.b0 < 49) {
                                            q49Var3.K(49);
                                            break;
                                        }
                                    } else {
                                        racVar.a.setAnimation(q49Var3);
                                        racVar.g0[2].K(49);
                                        racVar.g0[2].O(false, 0.0f);
                                        racVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != q49VarArr2[3] && animatedDrawable != (q49Var = q49VarArr2[5])) {
                                racVar.a.setAnimation(q49Var);
                                racVar.g0[5].O(false, 0.0f);
                                racVar.a.d();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                if (racVar.G) {
                    if (racVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        hm.T3(racVar.F, true, 0.1f, true, true);
                        break;
                    } else if (racVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        hm.T3(racVar.F, false, 0.1f, true, true);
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
