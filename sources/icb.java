// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class icb extends cg9 {
    public int c;
    public final /* synthetic */ qcb d;

    public icb(qcb qcbVar) {
        this.d = qcbVar;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 1;
    }

    @Override // ig9
    public final int b() {
        qcb qcbVar = this.d;
        ncb[] ncbVarArr = qcbVar.h3;
        int length = (ncbVarArr == null ? 0 : ncbVarArr.length) + 1;
        if (length != this.c) {
            pz8 pz8Var = qcbVar.u3;
            if (pz8Var != null) {
                pz8Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // ig9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        qcb qcbVar;
        ncb[] ncbVarArr;
        if (eh9Var.f != 1 || (ncbVarArr = (qcbVar = this.d).h3) == null) {
            return;
        }
        int i2 = i - 1;
        ncb ncbVar = ncbVarArr[i2];
        final mcb mcbVar = (mcb) eh9Var.a;
        boolean z = qcbVar.v3 == i2;
        mcbVar.getClass();
        if (!TextUtils.isEmpty(ncbVar.d)) {
            mcbVar.setContentDescription(ncbVar.d);
        } else if (TextUtils.isEmpty(ncbVar.a)) {
            mcbVar.setContentDescription(null);
        } else {
            mcbVar.setContentDescription(ncbVar.a);
        }
        ValueAnimator valueAnimator = mcbVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            mcbVar.H = null;
        }
        mcbVar.setImageResource(0);
        mcbVar.a();
        final boolean I1 = mcbVar.I.I1();
        mcbVar.x = false;
        mcbVar.E = 1.0f;
        qm.g(dlc.t0).b(ncbVar.c, new nm() { // from class: kcb
            @Override // nm
            public final void a(TLRPC.Document document) {
                boolean z2 = !I1;
                mcb mcbVar2 = mcb.this;
                mcbVar2.setOnlyLastFrame(z2);
                mcbVar2.g(24, 24, document);
                mcbVar2.d();
            }
        });
        bm.g3(new x8b((Object) mcbVar, (byte) 5), 60L);
        mcbVar.l(z, false);
        mcbVar.setAlpha(qcbVar.x3);
        mcbVar.setScaleX(qcbVar.x3);
        mcbVar.setScaleY(qcbVar.x3);
        mcbVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        mcb mcbVar;
        qcb qcbVar = this.d;
        if (i == 0) {
            pz8 pz8Var = new pz8((byte) 11, qcbVar.getContext(), this);
            qcbVar.u3 = pz8Var;
            mcbVar = pz8Var;
        } else {
            mcbVar = new mcb(qcbVar, qcbVar.getContext());
        }
        return new nf9(mcbVar);
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        if (eh9Var.f == 1) {
            mcb mcbVar = (mcb) eh9Var.a;
            mcbVar.l(this.d.v3 == eh9Var.b() - 1, false);
            mcbVar.j();
        }
    }
}
