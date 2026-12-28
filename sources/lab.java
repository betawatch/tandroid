// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lab extends jf9 {
    public int c;
    public final /* synthetic */ tab d;

    public lab(tab tabVar) {
        this.d = tabVar;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return kg9Var.f == 1;
    }

    @Override // of9
    public final int b() {
        tab tabVar = this.d;
        qab[] qabVarArr = tabVar.j3;
        int length = (qabVarArr == null ? 0 : qabVarArr.length) + 1;
        if (length != this.c) {
            cu8 cu8Var = tabVar.w3;
            if (cu8Var != null) {
                cu8Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // of9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        tab tabVar;
        qab[] qabVarArr;
        if (kg9Var.f != 1 || (qabVarArr = (tabVar = this.d).j3) == null) {
            return;
        }
        int i2 = i - 1;
        qab qabVar = qabVarArr[i2];
        final pab pabVar = (pab) kg9Var.a;
        boolean z = tabVar.x3 == i2;
        pabVar.getClass();
        if (!TextUtils.isEmpty(qabVar.d)) {
            pabVar.setContentDescription(qabVar.d);
        } else if (TextUtils.isEmpty(qabVar.a)) {
            pabVar.setContentDescription(null);
        } else {
            pabVar.setContentDescription(qabVar.a);
        }
        ValueAnimator valueAnimator = pabVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            pabVar.K = null;
        }
        pabVar.setImageResource(0);
        pabVar.a();
        final boolean K1 = pabVar.L.K1();
        pabVar.x = false;
        pabVar.H = 1.0f;
        cn.g(b6f.w0).b(qabVar.c, new zm() { // from class: nab
            @Override // zm
            public final void a(TLRPC.Document document) {
                boolean z2 = !K1;
                pab pabVar2 = pab.this;
                pabVar2.setOnlyLastFrame(z2);
                pabVar2.g(24, 24, document);
                pabVar2.d();
            }
        });
        nm.i3(new zya((Object) pabVar, (byte) 17), 60L);
        pabVar.l(z, false);
        pabVar.setAlpha(tabVar.z3);
        pabVar.setScaleX(tabVar.z3);
        pabVar.setScaleY(tabVar.z3);
        pabVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        pab pabVar;
        tab tabVar = this.d;
        if (i == 0) {
            cu8 cu8Var = new cu8((byte) 12, tabVar.getContext(), this);
            tabVar.w3 = cu8Var;
            pabVar = cu8Var;
        } else {
            pabVar = new pab(tabVar, tabVar.getContext());
        }
        return new ue9(pabVar);
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        if (kg9Var.f == 1) {
            pab pabVar = (pab) kg9Var.a;
            pabVar.l(this.d.x3 == kg9Var.b() - 1, false);
            pabVar.j();
        }
    }
}
