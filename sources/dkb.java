// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dkb extends an9 {
    public int c;
    public final /* synthetic */ lkb d;

    public dkb(lkb lkbVar) {
        this.d = lkbVar;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 1;
    }

    @Override // gn9
    public final int b() {
        lkb lkbVar = this.d;
        ikb[] ikbVarArr = lkbVar.k3;
        int length = (ikbVarArr == null ? 0 : ikbVarArr.length) + 1;
        if (length != this.c) {
            l69 l69Var = lkbVar.x3;
            if (l69Var != null) {
                l69Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // gn9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        lkb lkbVar;
        ikb[] ikbVarArr;
        if (co9Var.f != 1 || (ikbVarArr = (lkbVar = this.d).k3) == null) {
            return;
        }
        int i2 = i - 1;
        ikb ikbVar = ikbVarArr[i2];
        final hkb hkbVar = (hkb) co9Var.a;
        boolean z = lkbVar.y3 == i2;
        hkbVar.getClass();
        if (!TextUtils.isEmpty(ikbVar.d)) {
            hkbVar.setContentDescription(ikbVar.d);
        } else if (TextUtils.isEmpty(ikbVar.a)) {
            hkbVar.setContentDescription(null);
        } else {
            hkbVar.setContentDescription(ikbVar.a);
        }
        ValueAnimator valueAnimator = hkbVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            hkbVar.K = null;
        }
        hkbVar.setImageResource(0);
        hkbVar.a();
        final boolean I1 = hkbVar.L.I1();
        hkbVar.x = false;
        hkbVar.H = 1.0f;
        rm.g(ztc.w0).b(ikbVar.c, new om() { // from class: fkb
            @Override // om
            public final void a(TLRPC.Document document) {
                boolean z2 = !I1;
                hkb hkbVar2 = hkb.this;
                hkbVar2.setOnlyLastFrame(z2);
                hkbVar2.g(24, 24, document);
                hkbVar2.d();
            }
        });
        cm.g3(new ibb((Object) hkbVar, (byte) 11), 60L);
        hkbVar.l(z, false);
        hkbVar.setAlpha(lkbVar.A3);
        hkbVar.setScaleX(lkbVar.A3);
        hkbVar.setScaleY(lkbVar.A3);
        hkbVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        hkb hkbVar;
        lkb lkbVar = this.d;
        if (i == 0) {
            l69 l69Var = new l69((byte) 11, lkbVar.getContext(), this);
            lkbVar.x3 = l69Var;
            hkbVar = l69Var;
        } else {
            hkbVar = new hkb(lkbVar, lkbVar.getContext());
        }
        return new lm9(hkbVar);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        if (co9Var.f == 1) {
            hkb hkbVar = (hkb) co9Var.a;
            hkbVar.l(this.d.y3 == co9Var.b() - 1, false);
            hkbVar.j();
        }
    }
}
