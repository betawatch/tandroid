// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tlb extends no9 {
    public int c;
    public final /* synthetic */ bmb d;

    public tlb(bmb bmbVar) {
        this.d = bmbVar;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 1;
    }

    @Override // to9
    public final int b() {
        bmb bmbVar = this.d;
        ylb[] ylbVarArr = bmbVar.j3;
        int length = (ylbVarArr == null ? 0 : ylbVarArr.length) + 1;
        if (length != this.c) {
            u79 u79Var = bmbVar.w3;
            if (u79Var != null) {
                u79Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // to9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        bmb bmbVar;
        ylb[] ylbVarArr;
        if (pp9Var.f != 1 || (ylbVarArr = (bmbVar = this.d).j3) == null) {
            return;
        }
        int i2 = i - 1;
        ylb ylbVar = ylbVarArr[i2];
        final xlb xlbVar = (xlb) pp9Var.a;
        boolean z = bmbVar.x3 == i2;
        xlbVar.getClass();
        if (!TextUtils.isEmpty(ylbVar.d)) {
            xlbVar.setContentDescription(ylbVar.d);
        } else if (TextUtils.isEmpty(ylbVar.a)) {
            xlbVar.setContentDescription(null);
        } else {
            xlbVar.setContentDescription(ylbVar.a);
        }
        ValueAnimator valueAnimator = xlbVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            xlbVar.K = null;
        }
        xlbVar.setImageResource(0);
        xlbVar.a();
        final boolean K1 = xlbVar.L.K1();
        xlbVar.x = false;
        xlbVar.H = 1.0f;
        pn.g(mfe.w0).b(ylbVar.c, new mn() { // from class: vlb
            @Override // mn
            public final void a(TLRPC.Document document) {
                boolean z2 = !K1;
                xlb xlbVar2 = xlb.this;
                xlbVar2.setOnlyLastFrame(z2);
                xlbVar2.g(24, 24, document);
                xlbVar2.d();
            }
        });
        an.i3(new tcb((Object) xlbVar, (byte) 14), 60L);
        xlbVar.l(z, false);
        xlbVar.setAlpha(bmbVar.z3);
        xlbVar.setScaleX(bmbVar.z3);
        xlbVar.setScaleY(bmbVar.z3);
        xlbVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        xlb xlbVar;
        bmb bmbVar = this.d;
        if (i == 0) {
            u79 u79Var = new u79((byte) 11, bmbVar.getContext(), this);
            bmbVar.w3 = u79Var;
            xlbVar = u79Var;
        } else {
            xlbVar = new xlb(bmbVar, bmbVar.getContext());
        }
        return new yn9(xlbVar);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        if (pp9Var.f == 1) {
            xlb xlbVar = (xlb) pp9Var.a;
            xlbVar.l(this.d.x3 == pp9Var.b() - 1, false);
            xlbVar.j();
        }
    }
}
