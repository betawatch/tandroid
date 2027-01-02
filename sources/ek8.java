// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ek8 extends jk8 {
    public final /* synthetic */ byte J;
    public final /* synthetic */ st K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ek8(st stVar, Context context, int i, byte b) {
        super(context, i, null, null);
        this.J = b;
        this.K = stVar;
    }

    @Override // jk8
    public final boolean f() {
        switch (this.J) {
            case 2:
                gk8 gk8Var = (gk8) this.K.e;
                tve tveVar = gk8Var.c;
                View I = tveVar.I(this);
                z89 W = I == null ? null : tveVar.W(I);
                if (W == null) {
                    return true;
                }
                int b = W.b();
                int i = gk8Var.H;
                return (i == gk8Var.n && b == (gk8Var.r0 + i) - 1) ? false : true;
            default:
                return super.f();
        }
    }

    @Override // jk8
    public final boolean g(jk8 jk8Var) {
        int b;
        switch (this.J) {
            case 2:
                gk8 gk8Var = (gk8) this.K.e;
                tve tveVar = gk8Var.c;
                View I = tveVar.I(jk8Var);
                z89 W = I == null ? null : tveVar.W(I);
                if (W == null || (b = W.b()) == -1) {
                    return false;
                }
                return gk8Var.x[b - gk8Var.r0];
            default:
                return super.g(jk8Var);
        }
    }

    @Override // jk8
    public final void h(k00 k00Var, ActionMode actionMode) {
        byte b = this.J;
        st stVar = this.K;
        switch (b) {
            case 0:
                break;
            case 1:
                if (k00Var.isFocused() && k00Var.hasSelection()) {
                    Menu menu = actionMode.getMenu();
                    if (menu.findItem(R.id.copy) != null) {
                        ku1.M6(menu, ((gk8) stVar.e).f.h, false, true, true, true);
                        break;
                    }
                }
                break;
            default:
                if (k00Var.isFocused() && k00Var.hasSelection()) {
                    Menu menu2 = actionMode.getMenu();
                    if (menu2.findItem(R.id.copy) != null) {
                        ku1.M6(menu2, ((gk8) stVar.e).f.h, false, true, true, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // jk8
    public final void i(jk8 jk8Var, boolean z) {
        int b;
        switch (this.J) {
            case 2:
                gk8 gk8Var = (gk8) this.K.e;
                gk8Var.c.getChildCount();
                if (z && gk8Var.P) {
                    Arrays.fill(gk8Var.x, false);
                    for (int i = gk8Var.r0; i < gk8Var.r0 + gk8Var.H; i++) {
                        z89 N = gk8Var.c.N(i);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof jk8) {
                                ((jk8) view).r.a(false, true);
                            }
                        }
                    }
                }
                super.i(jk8Var, z);
                tve tveVar = gk8Var.c;
                View I = tveVar.I(jk8Var);
                z89 W = I == null ? null : tveVar.W(I);
                if (W != null && (b = W.b()) != -1) {
                    gk8Var.x[b - gk8Var.r0] = z;
                }
                gk8Var.s0();
                break;
            default:
                super.i(jk8Var, z);
                break;
        }
    }

    @Override // jk8
    public final void j(boolean z) {
        byte b = this.J;
        st stVar = this.K;
        switch (b) {
            case 0:
                ((gk8) stVar.e).w0(this, z);
                break;
            case 1:
                ((gk8) stVar.e).w0(this, z);
                break;
            default:
                ((gk8) stVar.e).w0(this, z);
                break;
        }
    }

    @Override // jk8
    public final void k(jk8 jk8Var) {
        byte b = this.J;
        st stVar = this.K;
        switch (b) {
            case 0:
                ((gk8) stVar.e).x0(jk8Var);
                break;
            case 1:
                ((gk8) stVar.e).x0(jk8Var);
                break;
            default:
                ((gk8) stVar.e).x0(jk8Var);
                break;
        }
    }

    @Override // jk8
    public final boolean m(ArrayList arrayList) {
        byte b = this.J;
        st stVar = this.K;
        k00 k00Var = this.d;
        switch (b) {
            case 0:
                gk8 gk8Var = (gk8) stVar.e;
                if (arrayList.isEmpty()) {
                    return false;
                }
                k00Var.getText().replace(k00Var.getSelectionStart(), k00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = 0;
                while (!arrayList.isEmpty() && i < gk8Var.n) {
                    for (int length = gk8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = gk8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    gk8Var.w[i] = (CharSequence) arrayList.remove(0);
                    gk8Var.H++;
                    i++;
                }
                gk8Var.D0();
                gk8Var.k0 = (gk8Var.r0 + i) - 1;
                gk8Var.b.f();
                return true;
            case 1:
            default:
                return super.m(arrayList);
            case 2:
                gk8 gk8Var2 = (gk8) stVar.e;
                if (!arrayList.isEmpty()) {
                    gk8Var2.c.getClass();
                    int U = RecyclerView.U(this) - gk8Var2.r0;
                    if (U >= 0) {
                        k00Var.getText().replace(k00Var.getSelectionStart(), k00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                        int i2 = U + 1;
                        while (!arrayList.isEmpty() && i2 < gk8Var2.n) {
                            for (int length2 = gk8Var2.w.length - 1; length2 > i2; length2--) {
                                CharSequence[] charSequenceArr2 = gk8Var2.w;
                                charSequenceArr2[length2] = charSequenceArr2[length2 - 1];
                            }
                            gk8Var2.w[i2] = (CharSequence) arrayList.remove(0);
                            gk8Var2.H++;
                            i2++;
                        }
                        gk8Var2.D0();
                        gk8Var2.k0 = (gk8Var2.r0 + i2) - 1;
                        gk8Var2.b.f();
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // jk8
    public final boolean p() {
        switch (this.J) {
            case 2:
                return ((gk8) this.K.e).P;
            default:
                return super.p();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek8(st stVar, Context context, int i, gl6 gl6Var) {
        super(context, i, gl6Var, null);
        this.J = (byte) 2;
        this.K = stVar;
    }

    private final void q(k00 k00Var, ActionMode actionMode) {
    }
}
