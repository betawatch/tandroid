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
public final class q62 extends jk8 {
    public final /* synthetic */ byte J = 0;
    public final /* synthetic */ st K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q62(st stVar, Context context, int i, n62 n62Var, ave aveVar) {
        super(context, i, n62Var, aveVar);
        this.K = stVar;
        ((s62) stVar.e).O.getChildCount();
    }

    @Override // jk8
    public final boolean f() {
        switch (this.J) {
            case 1:
                s62 s62Var = (s62) this.K.e;
                tve tveVar = s62Var.O;
                View I = tveVar.I(this);
                z89 W = I == null ? null : tveVar.W(I);
                if (W == null) {
                    return true;
                }
                int b = W.b();
                int i = s62Var.e0;
                return (i == s62Var.b0 && b == (s62Var.I0 + i) - 1) ? false : true;
            default:
                return super.f();
        }
    }

    @Override // jk8
    public final boolean g(jk8 jk8Var) {
        int b;
        switch (this.J) {
            case 1:
                s62 s62Var = (s62) this.K.e;
                tve tveVar = s62Var.O;
                View I = tveVar.I(jk8Var);
                z89 W = I == null ? null : tveVar.W(I);
                if (W == null || (b = W.b()) == -1) {
                    return false;
                }
                return s62Var.d0[b - s62Var.I0];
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
                if (k00Var.isFocused() && k00Var.hasSelection()) {
                    Menu menu = actionMode.getMenu();
                    if (menu.findItem(R.id.copy) != null) {
                        ku1.M6(menu, ((ku1) ((s62) stVar.e).d.n1).h, false, true, true, true);
                        break;
                    }
                }
                break;
            default:
                s62 s62Var = (s62) stVar.e;
                if (s62Var.M && k00Var.isFocused() && k00Var.hasSelection()) {
                    Menu menu2 = actionMode.getMenu();
                    if (menu2.findItem(R.id.copy) != null) {
                        ku1.M6(menu2, ((ku1) s62Var.d.n1).h, false, true, true, true);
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
            case 1:
                s62 s62Var = (s62) this.K.e;
                if (z && s62Var.r0 && !s62Var.q0) {
                    Arrays.fill(s62Var.d0, false);
                    for (int i = s62Var.I0; i < s62Var.I0 + s62Var.e0; i++) {
                        z89 N = s62Var.O.N(i);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof jk8) {
                                ((jk8) view).r.a(false, true);
                            }
                        }
                    }
                }
                super.i(jk8Var, z);
                tve tveVar = s62Var.O;
                View I = tveVar.I(jk8Var);
                z89 W = I == null ? null : tveVar.W(I);
                if (W != null && (b = W.b()) != -1) {
                    s62Var.d0[b - s62Var.I0] = z;
                }
                s62Var.i0();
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
                s62 s62Var = (s62) stVar.e;
                q33 q33Var = s62.H1;
                s62Var.q0(this, z);
                break;
            default:
                s62 s62Var2 = (s62) stVar.e;
                q33 q33Var2 = s62.H1;
                s62Var2.q0(this, z);
                break;
        }
    }

    @Override // jk8
    public final void k(jk8 jk8Var) {
        byte b = this.J;
        st stVar = this.K;
        switch (b) {
            case 0:
                s62 s62Var = (s62) stVar.e;
                q33 q33Var = s62.H1;
                s62Var.r0(jk8Var);
                break;
            default:
                s62 s62Var2 = (s62) stVar.e;
                q33 q33Var2 = s62.H1;
                s62Var2.r0(jk8Var);
                break;
        }
    }

    @Override // jk8
    public final void l(k00 k00Var) {
        byte b = this.J;
        st stVar = this.K;
        switch (b) {
            case 0:
                ((s62) stVar.e).d.A0(k00Var, true);
                break;
            default:
                ((s62) stVar.e).d.A0(k00Var, true);
                break;
        }
    }

    @Override // jk8
    public final boolean m(ArrayList arrayList) {
        switch (this.J) {
            case 1:
                s62 s62Var = (s62) this.K.e;
                if (arrayList.isEmpty()) {
                    return false;
                }
                s62Var.O.getClass();
                int U = RecyclerView.U(this) - s62Var.I0;
                if (U < 0) {
                    return false;
                }
                k00 k00Var = this.d;
                k00Var.getText().replace(k00Var.getSelectionStart(), k00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < s62Var.b0) {
                    for (int length = s62Var.c0.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = s62Var.c0;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    s62Var.c0[i] = (CharSequence) arrayList.remove(0);
                    s62Var.e0++;
                    i++;
                }
                s62Var.C0();
                s62Var.z0 = (s62Var.I0 + i) - 1;
                s62Var.O.setItemAnimator(s62Var.P);
                s62Var.N.f();
                return true;
            default:
                return super.m(arrayList);
        }
    }

    @Override // jk8
    public final boolean p() {
        switch (this.J) {
            case 1:
                return ((s62) this.K.e).r0;
            default:
                return super.p();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q62(st stVar, Context context, int i) {
        super(context, i, null, null);
        this.K = stVar;
    }
}
