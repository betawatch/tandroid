// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l7b extends sb9 {
    public int c;
    public final /* synthetic */ t7b d;

    public l7b(t7b t7bVar) {
        this.d = t7bVar;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 1;
    }

    @Override // bc9
    public final int b() {
        t7b t7bVar = this.d;
        q7b[] q7bVarArr = t7bVar.g3;
        int length = (q7bVarArr == null ? 0 : q7bVarArr.length) + 1;
        if (length != this.c) {
            hv8 hv8Var = t7bVar.t3;
            if (hv8Var != null) {
                hv8Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // bc9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        t7b t7bVar;
        q7b[] q7bVarArr;
        if (yc9Var.f != 1 || (q7bVarArr = (t7bVar = this.d).g3) == null) {
            return;
        }
        int i2 = i - 1;
        q7b q7bVar = q7bVarArr[i2];
        final p7b p7bVar = (p7b) yc9Var.a;
        boolean z = t7bVar.u3 == i2;
        p7bVar.getClass();
        if (!TextUtils.isEmpty(q7bVar.d)) {
            p7bVar.setContentDescription(q7bVar.d);
        } else if (TextUtils.isEmpty(q7bVar.a)) {
            p7bVar.setContentDescription(null);
        } else {
            p7bVar.setContentDescription(q7bVar.a);
        }
        ValueAnimator valueAnimator = p7bVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            p7bVar.H = null;
        }
        p7bVar.setImageResource(0);
        p7bVar.a();
        final boolean H1 = p7bVar.I.H1();
        p7bVar.x = false;
        p7bVar.E = 1.0f;
        vl.g(bgc.t0).b(q7bVar.c, new sl() { // from class: n7b
            @Override // sl
            public final void a(TLRPC.Document document) {
                boolean z2 = !H1;
                p7b p7bVar2 = p7b.this;
                p7bVar2.setOnlyLastFrame(z2);
                p7bVar2.g(24, 24, document);
                p7bVar2.d();
            }
        });
        gl.e3(new hoa((Object) p7bVar, (byte) 22), 60L);
        p7bVar.l(z, false);
        p7bVar.setAlpha(t7bVar.w3);
        p7bVar.setScaleX(t7bVar.w3);
        p7bVar.setScaleY(t7bVar.w3);
        p7bVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        p7b p7bVar;
        t7b t7bVar = this.d;
        if (i == 0) {
            hv8 hv8Var = new hv8((byte) 11, t7bVar.getContext(), this);
            t7bVar.t3 = hv8Var;
            p7bVar = hv8Var;
        } else {
            p7bVar = new p7b(t7bVar, t7bVar.getContext());
        }
        return new db9(p7bVar);
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        if (yc9Var.f == 1) {
            p7b p7bVar = (p7b) yc9Var.a;
            p7bVar.l(this.d.u3 == yc9Var.b() - 1, false);
            p7bVar.j();
        }
    }
}
