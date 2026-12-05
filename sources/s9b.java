// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class s9b extends sd9 {
    public int c;
    public final /* synthetic */ aab d;

    public s9b(aab aabVar) {
        this.d = aabVar;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 1;
    }

    @Override // yd9
    public final int b() {
        aab aabVar = this.d;
        x9b[] x9bVarArr = aabVar.g3;
        int length = (x9bVarArr == null ? 0 : x9bVarArr.length) + 1;
        if (length != this.c) {
            fx8 fx8Var = aabVar.t3;
            if (fx8Var != null) {
                fx8Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // yd9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        aab aabVar;
        x9b[] x9bVarArr;
        if (ue9Var.f != 1 || (x9bVarArr = (aabVar = this.d).g3) == null) {
            return;
        }
        int i2 = i - 1;
        x9b x9bVar = x9bVarArr[i2];
        final w9b w9bVar = (w9b) ue9Var.a;
        boolean z = aabVar.u3 == i2;
        w9bVar.getClass();
        if (!TextUtils.isEmpty(x9bVar.d)) {
            w9bVar.setContentDescription(x9bVar.d);
        } else if (TextUtils.isEmpty(x9bVar.a)) {
            w9bVar.setContentDescription(null);
        } else {
            w9bVar.setContentDescription(x9bVar.a);
        }
        ValueAnimator valueAnimator = w9bVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            w9bVar.H = null;
        }
        w9bVar.setImageResource(0);
        w9bVar.a();
        final boolean H1 = w9bVar.I.H1();
        w9bVar.x = false;
        w9bVar.E = 1.0f;
        em.g(nic.t0).b(x9bVar.c, new bm() { // from class: u9b
            @Override // bm
            public final void a(TLRPC.Document document) {
                boolean z2 = !H1;
                w9b w9bVar2 = w9b.this;
                w9bVar2.setOnlyLastFrame(z2);
                w9bVar2.g(24, 24, document);
                w9bVar2.d();
            }
        });
        pl.f3(new yma((Object) w9bVar, (byte) 28), 60L);
        w9bVar.l(z, false);
        w9bVar.setAlpha(aabVar.w3);
        w9bVar.setScaleX(aabVar.w3);
        w9bVar.setScaleY(aabVar.w3);
        w9bVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        w9b w9bVar;
        aab aabVar = this.d;
        if (i == 0) {
            fx8 fx8Var = new fx8((byte) 10, aabVar.getContext(), this);
            aabVar.t3 = fx8Var;
            w9bVar = fx8Var;
        } else {
            w9bVar = new w9b(aabVar, aabVar.getContext());
        }
        return new dd9(w9bVar);
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        if (ue9Var.f == 1) {
            w9b w9bVar = (w9b) ue9Var.a;
            w9bVar.l(this.d.u3 == ue9Var.b() - 1, false);
            w9bVar.j();
        }
    }
}
