// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class feb extends ai9 {
    public int c;
    public final /* synthetic */ neb d;

    public feb(neb nebVar) {
        this.d = nebVar;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 1;
    }

    @Override // gi9
    public final int b() {
        neb nebVar = this.d;
        keb[] kebVarArr = nebVar.g3;
        int length = (kebVarArr == null ? 0 : kebVarArr.length) + 1;
        if (length != this.c) {
            g19 g19Var = nebVar.t3;
            if (g19Var != null) {
                g19Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // gi9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        neb nebVar;
        keb[] kebVarArr;
        if (cj9Var.f != 1 || (kebVarArr = (nebVar = this.d).g3) == null) {
            return;
        }
        int i2 = i - 1;
        keb kebVar = kebVarArr[i2];
        final jeb jebVar = (jeb) cj9Var.a;
        boolean z = nebVar.u3 == i2;
        jebVar.getClass();
        if (!TextUtils.isEmpty(kebVar.d)) {
            jebVar.setContentDescription(kebVar.d);
        } else if (TextUtils.isEmpty(kebVar.a)) {
            jebVar.setContentDescription(null);
        } else {
            jebVar.setContentDescription(kebVar.a);
        }
        ValueAnimator valueAnimator = jebVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            jebVar.H = null;
        }
        jebVar.setImageResource(0);
        jebVar.a();
        final boolean J1 = jebVar.I.J1();
        jebVar.x = false;
        jebVar.E = 1.0f;
        qm.g(znc.t0).b(kebVar.c, new nm() { // from class: heb
            @Override // nm
            public final void a(TLRPC.Document document) {
                boolean z2 = !J1;
                jeb jebVar2 = jeb.this;
                jebVar2.setOnlyLastFrame(z2);
                jebVar2.g(24, 24, document);
                jebVar2.d();
            }
        });
        bm.h3(new mcb((Object) jebVar, (byte) 3), 60L);
        jebVar.l(z, false);
        jebVar.setAlpha(nebVar.w3);
        jebVar.setScaleX(nebVar.w3);
        jebVar.setScaleY(nebVar.w3);
        jebVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        jeb jebVar;
        neb nebVar = this.d;
        if (i == 0) {
            g19 g19Var = new g19((byte) 11, nebVar.getContext(), this);
            nebVar.t3 = g19Var;
            jebVar = g19Var;
        } else {
            jebVar = new jeb(nebVar, nebVar.getContext());
        }
        return new lh9(jebVar);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        if (cj9Var.f == 1) {
            jeb jebVar = (jeb) cj9Var.a;
            jebVar.l(this.d.u3 == cj9Var.b() - 1, false);
            jebVar.j();
        }
    }
}
