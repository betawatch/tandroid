// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fcb extends zf9 {
    public int c;
    public final /* synthetic */ ncb d;

    public fcb(ncb ncbVar) {
        this.d = ncbVar;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 1;
    }

    @Override // fg9
    public final int b() {
        ncb ncbVar = this.d;
        kcb[] kcbVarArr = ncbVar.h3;
        int length = (kcbVarArr == null ? 0 : kcbVarArr.length) + 1;
        if (length != this.c) {
            lz8 lz8Var = ncbVar.u3;
            if (lz8Var != null) {
                lz8Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // fg9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        ncb ncbVar;
        kcb[] kcbVarArr;
        if (bh9Var.f != 1 || (kcbVarArr = (ncbVar = this.d).h3) == null) {
            return;
        }
        int i2 = i - 1;
        kcb kcbVar = kcbVarArr[i2];
        final jcb jcbVar = (jcb) bh9Var.a;
        boolean z = ncbVar.v3 == i2;
        jcbVar.getClass();
        if (!TextUtils.isEmpty(kcbVar.d)) {
            jcbVar.setContentDescription(kcbVar.d);
        } else if (TextUtils.isEmpty(kcbVar.a)) {
            jcbVar.setContentDescription(null);
        } else {
            jcbVar.setContentDescription(kcbVar.a);
        }
        ValueAnimator valueAnimator = jcbVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            jcbVar.H = null;
        }
        jcbVar.setImageResource(0);
        jcbVar.a();
        final boolean I1 = jcbVar.I.I1();
        jcbVar.x = false;
        jcbVar.E = 1.0f;
        qm.g(wkc.t0).b(kcbVar.c, new nm() { // from class: hcb
            @Override // nm
            public final void a(TLRPC.Document document) {
                boolean z2 = !I1;
                jcb jcbVar2 = jcb.this;
                jcbVar2.setOnlyLastFrame(z2);
                jcbVar2.g(24, 24, document);
                jcbVar2.d();
            }
        });
        bm.g3(new u8b((Object) jcbVar, (byte) 5), 60L);
        jcbVar.l(z, false);
        jcbVar.setAlpha(ncbVar.x3);
        jcbVar.setScaleX(ncbVar.x3);
        jcbVar.setScaleY(ncbVar.x3);
        jcbVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        jcb jcbVar;
        ncb ncbVar = this.d;
        if (i == 0) {
            lz8 lz8Var = new lz8((byte) 11, ncbVar.getContext(), this);
            ncbVar.u3 = lz8Var;
            jcbVar = lz8Var;
        } else {
            jcbVar = new jcb(ncbVar, ncbVar.getContext());
        }
        return new kf9(jcbVar);
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        if (bh9Var.f == 1) {
            jcb jcbVar = (jcb) bh9Var.a;
            jcbVar.l(this.d.v3 == bh9Var.b() - 1, false);
            jcbVar.j();
        }
    }
}
