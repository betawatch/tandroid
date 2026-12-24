// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class amb extends to9 {
    public int c;
    public final /* synthetic */ imb d;

    public amb(imb imbVar) {
        this.d = imbVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 1;
    }

    @Override // zo9
    public final int b() {
        imb imbVar = this.d;
        fmb[] fmbVarArr = imbVar.j3;
        int length = (fmbVarArr == null ? 0 : fmbVarArr.length) + 1;
        if (length != this.c) {
            x79 x79Var = imbVar.w3;
            if (x79Var != null) {
                x79Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // zo9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        imb imbVar;
        fmb[] fmbVarArr;
        if (vp9Var.f != 1 || (fmbVarArr = (imbVar = this.d).j3) == null) {
            return;
        }
        int i2 = i - 1;
        fmb fmbVar = fmbVarArr[i2];
        final emb embVar = (emb) vp9Var.a;
        boolean z = imbVar.x3 == i2;
        embVar.getClass();
        if (!TextUtils.isEmpty(fmbVar.d)) {
            embVar.setContentDescription(fmbVar.d);
        } else if (TextUtils.isEmpty(fmbVar.a)) {
            embVar.setContentDescription(null);
        } else {
            embVar.setContentDescription(fmbVar.a);
        }
        ValueAnimator valueAnimator = embVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            embVar.K = null;
        }
        embVar.setImageResource(0);
        embVar.a();
        final boolean J1 = embVar.L.J1();
        embVar.x = false;
        embVar.H = 1.0f;
        rn.g(hwc.w0).b(fmbVar.c, new on() { // from class: cmb
            @Override // on
            public final void a(TLRPC.Document document) {
                boolean z2 = !J1;
                emb embVar2 = emb.this;
                embVar2.setOnlyLastFrame(z2);
                embVar2.g(24, 24, document);
                embVar2.d();
            }
        });
        cn.h3(new adb((Object) embVar, (byte) 14), 60L);
        embVar.l(z, false);
        embVar.setAlpha(imbVar.z3);
        embVar.setScaleX(imbVar.z3);
        embVar.setScaleY(imbVar.z3);
        embVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        emb embVar;
        imb imbVar = this.d;
        if (i == 0) {
            x79 x79Var = new x79((byte) 11, imbVar.getContext(), this);
            imbVar.w3 = x79Var;
            embVar = x79Var;
        } else {
            embVar = new emb(imbVar, imbVar.getContext());
        }
        return new eo9(embVar);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        if (vp9Var.f == 1) {
            emb embVar = (emb) vp9Var.a;
            embVar.l(this.d.x3 == vp9Var.b() - 1, false);
            embVar.j();
        }
    }
}
