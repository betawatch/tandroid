// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bab extends be9 {
    public int c;
    public final /* synthetic */ jab d;

    public bab(jab jabVar) {
        this.d = jabVar;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 1;
    }

    @Override // ie9
    public final int b() {
        jab jabVar = this.d;
        gab[] gabVarArr = jabVar.h3;
        int length = (gabVarArr == null ? 0 : gabVarArr.length) + 1;
        if (length != this.c) {
            ox8 ox8Var = jabVar.u3;
            if (ox8Var != null) {
                ox8Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // ie9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        jab jabVar;
        gab[] gabVarArr;
        if (ef9Var.f != 1 || (gabVarArr = (jabVar = this.d).h3) == null) {
            return;
        }
        int i2 = i - 1;
        gab gabVar = gabVarArr[i2];
        final fab fabVar = (fab) ef9Var.a;
        boolean z = jabVar.v3 == i2;
        fabVar.getClass();
        if (!TextUtils.isEmpty(gabVar.d)) {
            fabVar.setContentDescription(gabVar.d);
        } else if (TextUtils.isEmpty(gabVar.a)) {
            fabVar.setContentDescription(null);
        } else {
            fabVar.setContentDescription(gabVar.a);
        }
        ValueAnimator valueAnimator = fabVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            fabVar.H = null;
        }
        fabVar.setImageResource(0);
        fabVar.a();
        final boolean I1 = fabVar.I.I1();
        fabVar.x = false;
        fabVar.E = 1.0f;
        jm.g(uic.t0).b(gabVar.c, new gm() { // from class: dab
            @Override // gm
            public final void a(TLRPC.Document document) {
                boolean z2 = !I1;
                fab fabVar2 = fab.this;
                fabVar2.setOnlyLastFrame(z2);
                fabVar2.g(24, 24, document);
                fabVar2.d();
            }
        });
        ul.f3(new kna((Object) fabVar, (byte) 28), 60L);
        fabVar.l(z, false);
        fabVar.setAlpha(jabVar.x3);
        fabVar.setScaleX(jabVar.x3);
        fabVar.setScaleY(jabVar.x3);
        fabVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        fab fabVar;
        jab jabVar = this.d;
        if (i == 0) {
            ox8 ox8Var = new ox8((byte) 11, jabVar.getContext(), this);
            jabVar.u3 = ox8Var;
            fabVar = ox8Var;
        } else {
            fabVar = new fab(jabVar, jabVar.getContext());
        }
        return new md9(fabVar);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        if (ef9Var.f == 1) {
            fab fabVar = (fab) ef9Var.a;
            fabVar.l(this.d.v3 == ef9Var.b() - 1, false);
            fabVar.j();
        }
    }
}
