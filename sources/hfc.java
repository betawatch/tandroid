// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hfc implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lfc b;

    public /* synthetic */ hfc(lfc lfcVar, byte b) {
        this.a = b;
        this.b = lfcVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        d99 d99Var;
        byte b = this.a;
        lfc lfcVar = this.b;
        switch (b) {
            case 0:
                if (!lfcVar.N) {
                    byte b2 = lfcVar.P;
                    if (b2 != 0) {
                        if (b2 != 1) {
                            if (b2 == 8 && editable.length() > 0) {
                                lfcVar.M0(true);
                                break;
                            }
                        } else {
                            try {
                                lfcVar.g0[6].L((int) ((Math.min(1.0f, lfcVar.n.getLayout().getLineWidth(0) / lfcVar.n.getWidth()) * 142.0f) + 18.0f));
                                lfcVar.a.d();
                                break;
                            } catch (Exception e) {
                                if4.g(e, true);
                                return;
                            }
                        }
                    } else {
                        d99 animatedDrawable = lfcVar.a.getAnimatedDrawable();
                        if (lfcVar.n.length() <= 0) {
                            if (animatedDrawable != lfcVar.g0[3] || lfcVar.n.getTransformationMethod() != null) {
                                d99[] d99VarArr = lfcVar.g0;
                                if (animatedDrawable != d99VarArr[5]) {
                                    d99VarArr[2].L(-1);
                                    d99 d99Var2 = lfcVar.g0[2];
                                    if (animatedDrawable != d99Var2) {
                                        lfcVar.a.setAnimation(d99Var2);
                                        lfcVar.g0[2].J(49, false, false);
                                    }
                                    lfcVar.a.d();
                                    break;
                                }
                            }
                            lfcVar.a.setAnimation(lfcVar.g0[4]);
                            lfcVar.g0[4].P(false, 0.0f);
                            lfcVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = lfcVar.n.getTransformationMethod();
                            d99[] d99VarArr2 = lfcVar.g0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != d99VarArr2[3]) {
                                    d99 d99Var3 = d99VarArr2[2];
                                    if (animatedDrawable == d99Var3) {
                                        if (d99Var3.b0 < 49) {
                                            d99Var3.L(49);
                                            break;
                                        }
                                    } else {
                                        lfcVar.a.setAnimation(d99Var3);
                                        lfcVar.g0[2].L(49);
                                        lfcVar.g0[2].P(false, 0.0f);
                                        lfcVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != d99VarArr2[3] && animatedDrawable != (d99Var = d99VarArr2[5])) {
                                lfcVar.a.setAnimation(d99Var);
                                lfcVar.g0[5].P(false, 0.0f);
                                lfcVar.a.d();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                if (lfcVar.G) {
                    if (lfcVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        ul.V3(lfcVar.F, true, 0.1f, true, true);
                        break;
                    } else if (lfcVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        ul.V3(lfcVar.F, false, 0.1f, true, true);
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
