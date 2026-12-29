// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ecb extends bh9 {
    public int c;
    public final /* synthetic */ mcb d;

    public ecb(mcb mcbVar) {
        this.d = mcbVar;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.f == 1;
    }

    @Override // gh9
    public final int b() {
        mcb mcbVar = this.d;
        jcb[] jcbVarArr = mcbVar.j3;
        int length = (jcbVarArr == null ? 0 : jcbVarArr.length) + 1;
        if (length != this.c) {
            vv8 vv8Var = mcbVar.w3;
            if (vv8Var != null) {
                vv8Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // gh9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        mcb mcbVar;
        jcb[] jcbVarArr;
        if (ci9Var.f != 1 || (jcbVarArr = (mcbVar = this.d).j3) == null) {
            return;
        }
        int i2 = i - 1;
        jcb jcbVar = jcbVarArr[i2];
        final icb icbVar = (icb) ci9Var.a;
        boolean z = mcbVar.x3 == i2;
        icbVar.getClass();
        if (!TextUtils.isEmpty(jcbVar.d)) {
            icbVar.setContentDescription(jcbVar.d);
        } else if (TextUtils.isEmpty(jcbVar.a)) {
            icbVar.setContentDescription(null);
        } else {
            icbVar.setContentDescription(jcbVar.a);
        }
        ValueAnimator valueAnimator = icbVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            icbVar.K = null;
        }
        icbVar.setImageResource(0);
        icbVar.a();
        final boolean K1 = icbVar.L.K1();
        icbVar.x = false;
        icbVar.H = 1.0f;
        cn.g(t9f.w0).b(jcbVar.c, new zm() { // from class: gcb
            @Override // zm
            public final void a(TLRPC.Document document) {
                boolean z2 = !K1;
                icb icbVar2 = icb.this;
                icbVar2.setOnlyLastFrame(z2);
                icbVar2.g(24, 24, document);
                icbVar2.d();
            }
        });
        nm.i3(new qwa((Object) icbVar, (byte) 19), 60L);
        icbVar.l(z, false);
        icbVar.setAlpha(mcbVar.z3);
        icbVar.setScaleX(mcbVar.z3);
        icbVar.setScaleY(mcbVar.z3);
        icbVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        icb icbVar;
        mcb mcbVar = this.d;
        if (i == 0) {
            vv8 vv8Var = new vv8((byte) 12, mcbVar.getContext(), this);
            mcbVar.w3 = vv8Var;
            icbVar = vv8Var;
        } else {
            icbVar = new icb(mcbVar, mcbVar.getContext());
        }
        return new mg9(icbVar);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        if (ci9Var.f == 1) {
            icb icbVar = (icb) ci9Var.a;
            icbVar.l(this.d.x3 == ci9Var.b() - 1, false);
            icbVar.j();
        }
    }
}
