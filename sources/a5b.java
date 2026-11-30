// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a5b extends k99 {
    public int c;
    public final /* synthetic */ i5b d;

    public a5b(i5b i5bVar) {
        this.d = i5bVar;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 1;
    }

    @Override // r99
    public final int b() {
        i5b i5bVar = this.d;
        f5b[] f5bVarArr = i5bVar.g3;
        int length = (f5bVarArr == null ? 0 : f5bVarArr.length) + 1;
        if (length != this.c) {
            vs8 vs8Var = i5bVar.t3;
            if (vs8Var != null) {
                vs8Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // r99
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        i5b i5bVar;
        f5b[] f5bVarArr;
        if (na9Var.f != 1 || (f5bVarArr = (i5bVar = this.d).g3) == null) {
            return;
        }
        int i2 = i - 1;
        f5b f5bVar = f5bVarArr[i2];
        final e5b e5bVar = (e5b) na9Var.a;
        boolean z = i5bVar.u3 == i2;
        e5bVar.getClass();
        if (!TextUtils.isEmpty(f5bVar.d)) {
            e5bVar.setContentDescription(f5bVar.d);
        } else if (TextUtils.isEmpty(f5bVar.a)) {
            e5bVar.setContentDescription(null);
        } else {
            e5bVar.setContentDescription(f5bVar.a);
        }
        ValueAnimator valueAnimator = e5bVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            e5bVar.H = null;
        }
        e5bVar.setImageResource(0);
        e5bVar.a();
        final boolean E1 = e5bVar.I.E1();
        e5bVar.x = false;
        e5bVar.E = 1.0f;
        vl.g(pdc.t0).b(f5bVar.c, new sl() { // from class: c5b
            @Override // sl
            public final void a(TLRPC.Document document) {
                boolean z2 = !E1;
                e5b e5bVar2 = e5b.this;
                e5bVar2.setOnlyLastFrame(z2);
                e5bVar2.g(24, 24, document);
                e5bVar2.d();
            }
        });
        gl.e3(new epa((Object) e5bVar, (byte) 19), 60L);
        e5bVar.l(z, false);
        e5bVar.setAlpha(i5bVar.w3);
        e5bVar.setScaleX(i5bVar.w3);
        e5bVar.setScaleY(i5bVar.w3);
        e5bVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        e5b e5bVar;
        i5b i5bVar = this.d;
        if (i == 0) {
            vs8 vs8Var = new vs8((byte) 11, i5bVar.getContext(), this);
            i5bVar.t3 = vs8Var;
            e5bVar = vs8Var;
        } else {
            e5bVar = new e5b(i5bVar, i5bVar.getContext());
        }
        return new v89(e5bVar);
    }

    @Override // r99
    public final void y(na9 na9Var) {
        if (na9Var.f == 1) {
            e5b e5bVar = (e5b) na9Var.a;
            e5bVar.l(this.d.u3 == na9Var.b() - 1, false);
            e5bVar.j();
        }
    }
}
