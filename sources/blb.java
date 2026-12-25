// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class blb extends tn9 {
    public int c;
    public final /* synthetic */ jlb d;

    public blb(jlb jlbVar) {
        this.d = jlbVar;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 1;
    }

    @Override // zn9
    public final int b() {
        jlb jlbVar = this.d;
        glb[] glbVarArr = jlbVar.j3;
        int length = (glbVarArr == null ? 0 : glbVarArr.length) + 1;
        if (length != this.c) {
            a79 a79Var = jlbVar.w3;
            if (a79Var != null) {
                a79Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // zn9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        jlb jlbVar;
        glb[] glbVarArr;
        if (vo9Var.f != 1 || (glbVarArr = (jlbVar = this.d).j3) == null) {
            return;
        }
        int i2 = i - 1;
        glb glbVar = glbVarArr[i2];
        final flb flbVar = (flb) vo9Var.a;
        boolean z = jlbVar.x3 == i2;
        flbVar.getClass();
        if (!TextUtils.isEmpty(glbVar.d)) {
            flbVar.setContentDescription(glbVar.d);
        } else if (TextUtils.isEmpty(glbVar.a)) {
            flbVar.setContentDescription(null);
        } else {
            flbVar.setContentDescription(glbVar.a);
        }
        ValueAnimator valueAnimator = flbVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            flbVar.K = null;
        }
        flbVar.setImageResource(0);
        flbVar.a();
        final boolean K1 = flbVar.L.K1();
        flbVar.x = false;
        flbVar.H = 1.0f;
        rn.g(yuc.w0).b(glbVar.c, new on() { // from class: dlb
            @Override // on
            public final void a(TLRPC.Document document) {
                boolean z2 = !K1;
                flb flbVar2 = flb.this;
                flbVar2.setOnlyLastFrame(z2);
                flbVar2.g(24, 24, document);
                flbVar2.d();
            }
        });
        cn.h3(new gab((Object) flbVar, (byte) 16), 60L);
        flbVar.l(z, false);
        flbVar.setAlpha(jlbVar.z3);
        flbVar.setScaleX(jlbVar.z3);
        flbVar.setScaleY(jlbVar.z3);
        flbVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        flb flbVar;
        jlb jlbVar = this.d;
        if (i == 0) {
            a79 a79Var = new a79((byte) 11, jlbVar.getContext(), this);
            jlbVar.w3 = a79Var;
            flbVar = a79Var;
        } else {
            flbVar = new flb(jlbVar, jlbVar.getContext());
        }
        return new en9(flbVar);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        if (vo9Var.f == 1) {
            flb flbVar = (flb) vo9Var.a;
            flbVar.l(this.d.x3 == vo9Var.b() - 1, false);
            flbVar.j();
        }
    }
}
