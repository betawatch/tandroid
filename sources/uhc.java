// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class uhc implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;

    public /* synthetic */ uhc(vhc vhcVar, byte b) {
        this.a = b;
        this.b = vhcVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        eb9 eb9Var;
        byte b = this.a;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                if (vhcVar.I) {
                    if (vhcVar.H.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        bm.W3(vhcVar.H, true, 0.1f, true, true);
                    } else if (vhcVar.H.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        bm.W3(vhcVar.H, false, 0.1f, true, true);
                    }
                }
                fva fvaVar = vhcVar.E;
                if (fvaVar != null && vhcVar.O != 2) {
                    fvaVar.a(!TextUtils.isEmpty(editable), true);
                    break;
                }
                break;
            default:
                if (!vhcVar.M) {
                    byte b2 = vhcVar.O;
                    if (b2 == 0) {
                        eb9 animatedDrawable = vhcVar.a.getAnimatedDrawable();
                        if (vhcVar.n.length() <= 0) {
                            if (animatedDrawable != vhcVar.c0[3] || vhcVar.n.getTransformationMethod() != null) {
                                eb9[] eb9VarArr = vhcVar.c0;
                                if (animatedDrawable != eb9VarArr[5]) {
                                    eb9VarArr[2].L(-1);
                                    eb9 eb9Var2 = vhcVar.c0[2];
                                    if (animatedDrawable != eb9Var2) {
                                        vhcVar.a.setAnimation(eb9Var2);
                                        vhcVar.c0[2].J(49, false, false);
                                    }
                                    vhcVar.a.d();
                                    break;
                                }
                            }
                            vhcVar.a.setAnimation(vhcVar.c0[4]);
                            vhcVar.c0[4].P(false, 0.0f);
                            vhcVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = vhcVar.n.getTransformationMethod();
                            eb9[] eb9VarArr2 = vhcVar.c0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != eb9VarArr2[3]) {
                                    eb9 eb9Var3 = eb9VarArr2[2];
                                    if (animatedDrawable == eb9Var3) {
                                        if (eb9Var3.b0 < 49) {
                                            eb9Var3.L(49);
                                            break;
                                        }
                                    } else {
                                        vhcVar.a.setAnimation(eb9Var3);
                                        vhcVar.c0[2].L(49);
                                        vhcVar.c0[2].P(false, 0.0f);
                                        vhcVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != eb9VarArr2[3] && animatedDrawable != (eb9Var = eb9VarArr2[5])) {
                                vhcVar.a.setAnimation(eb9Var);
                                vhcVar.c0[5].P(false, 0.0f);
                                vhcVar.a.d();
                                break;
                            }
                        }
                    } else if (b2 == 1) {
                        try {
                            vhcVar.c0[6].L((int) ((Math.min(1.0f, vhcVar.n.getLayout().getLineWidth(0) / vhcVar.n.getWidth()) * 142.0f) + 18.0f));
                            vhcVar.a.d();
                            break;
                        } catch (Exception e) {
                            cg4.g(e, true);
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
