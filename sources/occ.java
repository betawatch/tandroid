// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class occ implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ scc b;

    public /* synthetic */ occ(scc sccVar, byte b) {
        this.a = b;
        this.b = sccVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        r69 r69Var;
        byte b = this.a;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                if (!sccVar.N) {
                    byte b2 = sccVar.P;
                    if (b2 != 0) {
                        if (b2 != 1) {
                            if (b2 == 8 && editable.length() > 0) {
                                sccVar.L0(true);
                                break;
                            }
                        } else {
                            try {
                                sccVar.g0[6].K((int) ((Math.min(1.0f, sccVar.n.getLayout().getLineWidth(0) / sccVar.n.getWidth()) * 142.0f) + 18.0f));
                                sccVar.a.d();
                                break;
                            } catch (Exception e) {
                                ae4.g(e, true);
                                return;
                            }
                        }
                    } else {
                        r69 animatedDrawable = sccVar.a.getAnimatedDrawable();
                        if (sccVar.n.length() <= 0) {
                            if (animatedDrawable != sccVar.g0[3] || sccVar.n.getTransformationMethod() != null) {
                                r69[] r69VarArr = sccVar.g0;
                                if (animatedDrawable != r69VarArr[5]) {
                                    r69VarArr[2].K(-1);
                                    r69 r69Var2 = sccVar.g0[2];
                                    if (animatedDrawable != r69Var2) {
                                        sccVar.a.setAnimation(r69Var2);
                                        sccVar.g0[2].I(49, false, false);
                                    }
                                    sccVar.a.d();
                                    break;
                                }
                            }
                            sccVar.a.setAnimation(sccVar.g0[4]);
                            sccVar.g0[4].O(false, 0.0f);
                            sccVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = sccVar.n.getTransformationMethod();
                            r69[] r69VarArr2 = sccVar.g0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != r69VarArr2[3]) {
                                    r69 r69Var3 = r69VarArr2[2];
                                    if (animatedDrawable == r69Var3) {
                                        if (r69Var3.b0 < 49) {
                                            r69Var3.K(49);
                                            break;
                                        }
                                    } else {
                                        sccVar.a.setAnimation(r69Var3);
                                        sccVar.g0[2].K(49);
                                        sccVar.g0[2].O(false, 0.0f);
                                        sccVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != r69VarArr2[3] && animatedDrawable != (r69Var = r69VarArr2[5])) {
                                sccVar.a.setAnimation(r69Var);
                                sccVar.g0[5].O(false, 0.0f);
                                sccVar.a.d();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                if (sccVar.G) {
                    if (sccVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        gl.U3(sccVar.F, true, 0.1f, true, true);
                        break;
                    } else if (sccVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        gl.U3(sccVar.F, false, 0.1f, true, true);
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
