// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class d3a implements ox9 {
    public final /* synthetic */ m3a a;
    public final /* synthetic */ j3a b;

    public d3a(j3a j3aVar, m3a m3aVar) {
        this.b = j3aVar;
        this.a = m3aVar;
    }

    @Override // ox9
    public final boolean L(px9 px9Var) {
        return false;
    }

    @Override // ox9
    public final boolean N1(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override // ox9
    public final void Y0(CharSequence charSequence) {
        jz9 jz9Var = this.b.I;
        if (jz9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        jz9Var.a.C4(charSequence.toString());
    }

    @Override // ox9
    public final void a(px9 px9Var) {
        jz9 jz9Var = this.b.I;
        if (jz9Var != null) {
            b0a b0aVar = jz9Var.a;
            b0aVar.q4(px9Var);
            b0aVar.s3.B(px9Var, true);
        }
    }

    @Override // ox9
    public final boolean g() {
        j3a j3aVar = this.b;
        jz9 jz9Var = j3aVar.I;
        if (jz9Var == null || j3aVar.a == null) {
            return false;
        }
        return jz9Var.a.d5();
    }

    @Override // ox9
    public final void t(int i, int i2) {
        py9 py9Var;
        j3a j3aVar = this.b;
        jz9 jz9Var = j3aVar.I;
        if (jz9Var == null || j3aVar.a == null || (py9Var = jz9Var.a.U3) == null) {
            return;
        }
        py9Var.f(i, i2);
    }

    @Override // ox9
    public final boolean v0(px9 px9Var) {
        return false;
    }

    @Override // ox9
    public final void v1(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            l3c.d(pagetablecell, editable);
        }
        j3a j3aVar = this.b;
        j3aVar.w.requestLayout();
        jz9 jz9Var = j3aVar.I;
        if (jz9Var == null || j3aVar.a == null) {
            return;
        }
        jz9Var.a();
    }

    @Override // ox9
    public final void x(final px9 px9Var, final int i, final int i2) {
        jz9 jz9Var;
        final m6c textSelectionHelper;
        final int l;
        j3a j3aVar = this.b;
        if (j3aVar.K || i == i2 || (jz9Var = j3aVar.I) == null || (textSelectionHelper = jz9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (!(textSelectionHelper.w() && textSelectionHelper.W == j3aVar) && (l = j3aVar.l(this.a.b)) >= 0) {
            j3aVar.post(new Runnable() { // from class: c3a
                @Override // java.lang.Runnable
                public final void run() {
                    j3a j3aVar2 = d3a.this.b;
                    px9 px9Var2 = px9Var;
                    int length = px9Var2.length();
                    int i3 = i2;
                    if (length < i3 || px9Var2.getSelectionStart() == px9Var2.getSelectionEnd() || !textSelectionHelper.i0(j3aVar2, l, i, i3)) {
                        return;
                    }
                    j3aVar2.K = true;
                    px9Var2.setSelection(i3);
                    j3aVar2.K = false;
                }
            });
        }
    }

    @Override // ox9
    public final void w0() {
    }

    @Override // ox9
    public final void F1(px9 px9Var) {
    }
}
