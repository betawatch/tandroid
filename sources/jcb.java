// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jcb extends dg9 {
    public int c;
    public final /* synthetic */ rcb d;

    public jcb(rcb rcbVar) {
        this.d = rcbVar;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return fh9Var.f == 1;
    }

    @Override // jg9
    public final int b() {
        rcb rcbVar = this.d;
        ocb[] ocbVarArr = rcbVar.h3;
        int length = (ocbVarArr == null ? 0 : ocbVarArr.length) + 1;
        if (length != this.c) {
            qz8 qz8Var = rcbVar.u3;
            if (qz8Var != null) {
                qz8Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // jg9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        rcb rcbVar;
        ocb[] ocbVarArr;
        if (fh9Var.f != 1 || (ocbVarArr = (rcbVar = this.d).h3) == null) {
            return;
        }
        int i2 = i - 1;
        ocb ocbVar = ocbVarArr[i2];
        final ncb ncbVar = (ncb) fh9Var.a;
        boolean z = rcbVar.v3 == i2;
        ncbVar.getClass();
        if (!TextUtils.isEmpty(ocbVar.d)) {
            ncbVar.setContentDescription(ocbVar.d);
        } else if (TextUtils.isEmpty(ocbVar.a)) {
            ncbVar.setContentDescription(null);
        } else {
            ncbVar.setContentDescription(ocbVar.a);
        }
        ValueAnimator valueAnimator = ncbVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            ncbVar.H = null;
        }
        ncbVar.setImageResource(0);
        ncbVar.a();
        final boolean I1 = ncbVar.I.I1();
        ncbVar.x = false;
        ncbVar.E = 1.0f;
        qm.g(glc.t0).b(ocbVar.c, new nm() { // from class: lcb
            @Override // nm
            public final void a(TLRPC.Document document) {
                boolean z2 = !I1;
                ncb ncbVar2 = ncb.this;
                ncbVar2.setOnlyLastFrame(z2);
                ncbVar2.g(24, 24, document);
                ncbVar2.d();
            }
        });
        bm.g3(new y8b((Object) ncbVar, (byte) 5), 60L);
        ncbVar.l(z, false);
        ncbVar.setAlpha(rcbVar.x3);
        ncbVar.setScaleX(rcbVar.x3);
        ncbVar.setScaleY(rcbVar.x3);
        ncbVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        ncb ncbVar;
        rcb rcbVar = this.d;
        if (i == 0) {
            qz8 qz8Var = new qz8((byte) 11, rcbVar.getContext(), this);
            rcbVar.u3 = qz8Var;
            ncbVar = qz8Var;
        } else {
            ncbVar = new ncb(rcbVar, rcbVar.getContext());
        }
        return new of9(ncbVar);
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        if (fh9Var.f == 1) {
            ncb ncbVar = (ncb) fh9Var.a;
            ncbVar.l(this.d.v3 == fh9Var.b() - 1, false);
            ncbVar.j();
        }
    }
}
