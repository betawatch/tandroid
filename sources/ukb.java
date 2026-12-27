// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ukb extends on9 {
    public int c;
    public final /* synthetic */ clb d;

    public ukb(clb clbVar) {
        this.d = clbVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 1;
    }

    @Override // un9
    public final int b() {
        clb clbVar = this.d;
        zkb[] zkbVarArr = clbVar.j3;
        int length = (zkbVarArr == null ? 0 : zkbVarArr.length) + 1;
        if (length != this.c) {
            v69 v69Var = clbVar.w3;
            if (v69Var != null) {
                v69Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // un9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        clb clbVar;
        zkb[] zkbVarArr;
        if (qo9Var.f != 1 || (zkbVarArr = (clbVar = this.d).j3) == null) {
            return;
        }
        int i2 = i - 1;
        zkb zkbVar = zkbVarArr[i2];
        final ykb ykbVar = (ykb) qo9Var.a;
        boolean z = clbVar.x3 == i2;
        ykbVar.getClass();
        if (!TextUtils.isEmpty(zkbVar.d)) {
            ykbVar.setContentDescription(zkbVar.d);
        } else if (TextUtils.isEmpty(zkbVar.a)) {
            ykbVar.setContentDescription(null);
        } else {
            ykbVar.setContentDescription(zkbVar.a);
        }
        ValueAnimator valueAnimator = ykbVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            ykbVar.K = null;
        }
        ykbVar.setImageResource(0);
        ykbVar.a();
        final boolean K1 = ykbVar.L.K1();
        ykbVar.x = false;
        ykbVar.H = 1.0f;
        pn.g(aee.w0).b(zkbVar.c, new mn() { // from class: wkb
            @Override // mn
            public final void a(TLRPC.Document document) {
                boolean z2 = !K1;
                ykb ykbVar2 = ykb.this;
                ykbVar2.setOnlyLastFrame(z2);
                ykbVar2.g(24, 24, document);
                ykbVar2.d();
            }
        });
        an.i3(new ubb((Object) ykbVar, (byte) 14), 60L);
        ykbVar.l(z, false);
        ykbVar.setAlpha(clbVar.z3);
        ykbVar.setScaleX(clbVar.z3);
        ykbVar.setScaleY(clbVar.z3);
        ykbVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        ykb ykbVar;
        clb clbVar = this.d;
        if (i == 0) {
            v69 v69Var = new v69((byte) 11, clbVar.getContext(), this);
            clbVar.w3 = v69Var;
            ykbVar = v69Var;
        } else {
            ykbVar = new ykb(clbVar, clbVar.getContext());
        }
        return new zm9(ykbVar);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        if (qo9Var.f == 1) {
            ykb ykbVar = (ykb) qo9Var.a;
            ykbVar.l(this.d.x3 == qo9Var.b() - 1, false);
            ykbVar.j();
        }
    }
}
