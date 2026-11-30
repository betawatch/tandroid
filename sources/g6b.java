// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g6b extends qa9 {
    public int c;
    public final /* synthetic */ o6b d;

    public g6b(o6b o6bVar) {
        this.d = o6bVar;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 1;
    }

    @Override // xa9
    public final int b() {
        o6b o6bVar = this.d;
        l6b[] l6bVarArr = o6bVar.g3;
        int length = (l6bVarArr == null ? 0 : l6bVarArr.length) + 1;
        if (length != this.c) {
            eu8 eu8Var = o6bVar.t3;
            if (eu8Var != null) {
                eu8Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // xa9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        o6b o6bVar;
        l6b[] l6bVarArr;
        if (ub9Var.f != 1 || (l6bVarArr = (o6bVar = this.d).g3) == null) {
            return;
        }
        int i2 = i - 1;
        l6b l6bVar = l6bVarArr[i2];
        final k6b k6bVar = (k6b) ub9Var.a;
        boolean z = o6bVar.u3 == i2;
        k6bVar.getClass();
        if (!TextUtils.isEmpty(l6bVar.d)) {
            k6bVar.setContentDescription(l6bVar.d);
        } else if (TextUtils.isEmpty(l6bVar.a)) {
            k6bVar.setContentDescription(null);
        } else {
            k6bVar.setContentDescription(l6bVar.a);
        }
        ValueAnimator valueAnimator = k6bVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            k6bVar.H = null;
        }
        k6bVar.setImageResource(0);
        k6bVar.a();
        final boolean E1 = k6bVar.I.E1();
        k6bVar.x = false;
        k6bVar.E = 1.0f;
        wl.g(wec.t0).b(l6bVar.c, new tl() { // from class: i6b
            @Override // tl
            public final void a(TLRPC.Document document) {
                boolean z2 = !E1;
                k6b k6bVar2 = k6b.this;
                k6bVar2.setOnlyLastFrame(z2);
                k6bVar2.g(24, 24, document);
                k6bVar2.d();
            }
        });
        hl.e3(new lqa((Object) k6bVar, (byte) 20), 60L);
        k6bVar.l(z, false);
        k6bVar.setAlpha(o6bVar.w3);
        k6bVar.setScaleX(o6bVar.w3);
        k6bVar.setScaleY(o6bVar.w3);
        k6bVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        k6b k6bVar;
        o6b o6bVar = this.d;
        if (i == 0) {
            eu8 eu8Var = new eu8((byte) 11, o6bVar.getContext(), this);
            o6bVar.t3 = eu8Var;
            k6bVar = eu8Var;
        } else {
            k6bVar = new k6b(o6bVar, o6bVar.getContext());
        }
        return new ba9(k6bVar);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        if (ub9Var.f == 1) {
            k6b k6bVar = (k6b) ub9Var.a;
            k6bVar.l(this.d.u3 == ub9Var.b() - 1, false);
            k6bVar.j();
        }
    }
}
