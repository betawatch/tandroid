// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e0b extends z79 {
    public int c;
    public final /* synthetic */ l0b d;

    public e0b(l0b l0bVar) {
        this.d = l0bVar;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return z89Var.f == 1;
    }

    @Override // d89
    public final int b() {
        l0b l0bVar = this.d;
        j0b[] j0bVarArr = l0bVar.j3;
        int length = (j0bVarArr == null ? 0 : j0bVarArr.length) + 1;
        if (length != this.c) {
            zf8 zf8Var = l0bVar.w3;
            if (zf8Var != null) {
                zf8Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // d89
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        l0b l0bVar;
        j0b[] j0bVarArr;
        if (z89Var.f != 1 || (j0bVarArr = (l0bVar = this.d).j3) == null) {
            return;
        }
        int i2 = i - 1;
        j0b j0bVar = j0bVarArr[i2];
        final i0b i0bVar = (i0b) z89Var.a;
        boolean z = l0bVar.x3 == i2;
        i0bVar.getClass();
        if (!TextUtils.isEmpty(j0bVar.d)) {
            i0bVar.setContentDescription(j0bVar.d);
        } else if (TextUtils.isEmpty(j0bVar.a)) {
            i0bVar.setContentDescription(null);
        } else {
            i0bVar.setContentDescription(j0bVar.a);
        }
        ValueAnimator valueAnimator = i0bVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            i0bVar.K = null;
        }
        i0bVar.setImageResource(0);
        i0bVar.a();
        final boolean K1 = i0bVar.L.K1();
        i0bVar.x = false;
        i0bVar.H = 1.0f;
        en.g(yhf.w0).b(j0bVar.c, new bn() { // from class: g0b
            @Override // bn
            public final void a(dsb dsbVar) {
                boolean z2 = !K1;
                i0b i0bVar2 = i0b.this;
                i0bVar2.setOnlyLastFrame(z2);
                i0bVar2.g(24, 24, dsbVar);
                i0bVar2.d();
            }
        });
        pm.i3(new kqa((Object) i0bVar, (byte) 15), 60L);
        i0bVar.l(z, false);
        i0bVar.setAlpha(l0bVar.z3);
        i0bVar.setScaleX(l0bVar.z3);
        i0bVar.setScaleY(l0bVar.z3);
        i0bVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        i0b i0bVar;
        l0b l0bVar = this.d;
        if (i == 0) {
            zf8 zf8Var = new zf8((byte) 15, l0bVar.getContext(), this);
            l0bVar.w3 = zf8Var;
            i0bVar = zf8Var;
        } else {
            i0bVar = new i0b(l0bVar, l0bVar.getContext());
        }
        return new k79(i0bVar);
    }

    @Override // d89
    public final void y(z89 z89Var) {
        if (z89Var.f == 1) {
            i0b i0bVar = (i0b) z89Var.a;
            i0bVar.l(this.d.x3 == z89Var.b() - 1, false);
            i0bVar.j();
        }
    }
}
