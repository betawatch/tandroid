// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lcb extends fg9 {
    public int c;
    public final /* synthetic */ tcb d;

    public lcb(tcb tcbVar) {
        this.d = tcbVar;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f == 1;
    }

    @Override // lg9
    public final int b() {
        tcb tcbVar = this.d;
        qcb[] qcbVarArr = tcbVar.h3;
        int length = (qcbVarArr == null ? 0 : qcbVarArr.length) + 1;
        if (length != this.c) {
            sz8 sz8Var = tcbVar.u3;
            if (sz8Var != null) {
                sz8Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // lg9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        tcb tcbVar;
        qcb[] qcbVarArr;
        if (hh9Var.f != 1 || (qcbVarArr = (tcbVar = this.d).h3) == null) {
            return;
        }
        int i2 = i - 1;
        qcb qcbVar = qcbVarArr[i2];
        final pcb pcbVar = (pcb) hh9Var.a;
        boolean z = tcbVar.v3 == i2;
        pcbVar.getClass();
        if (!TextUtils.isEmpty(qcbVar.d)) {
            pcbVar.setContentDescription(qcbVar.d);
        } else if (TextUtils.isEmpty(qcbVar.a)) {
            pcbVar.setContentDescription(null);
        } else {
            pcbVar.setContentDescription(qcbVar.a);
        }
        ValueAnimator valueAnimator = pcbVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            pcbVar.H = null;
        }
        pcbVar.setImageResource(0);
        pcbVar.a();
        final boolean I1 = pcbVar.I.I1();
        pcbVar.x = false;
        pcbVar.E = 1.0f;
        qm.g(ilc.t0).b(qcbVar.c, new nm() { // from class: ncb
            @Override // nm
            public final void a(TLRPC.Document document) {
                boolean z2 = !I1;
                pcb pcbVar2 = pcb.this;
                pcbVar2.setOnlyLastFrame(z2);
                pcbVar2.g(24, 24, document);
                pcbVar2.d();
            }
        });
        bm.g3(new g8b((Object) pcbVar, (byte) 6), 60L);
        pcbVar.l(z, false);
        pcbVar.setAlpha(tcbVar.x3);
        pcbVar.setScaleX(tcbVar.x3);
        pcbVar.setScaleY(tcbVar.x3);
        pcbVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        pcb pcbVar;
        tcb tcbVar = this.d;
        if (i == 0) {
            sz8 sz8Var = new sz8((byte) 11, tcbVar.getContext(), this);
            tcbVar.u3 = sz8Var;
            pcbVar = sz8Var;
        } else {
            pcbVar = new pcb(tcbVar, tcbVar.getContext());
        }
        return new qf9(pcbVar);
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        if (hh9Var.f == 1) {
            pcb pcbVar = (pcb) hh9Var.a;
            pcbVar.l(this.d.v3 == hh9Var.b() - 1, false);
            pcbVar.j();
        }
    }
}
