// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h5b extends t99 {
    public int c;
    public final /* synthetic */ p5b d;

    public h5b(p5b p5bVar) {
        this.d = p5bVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 1;
    }

    @Override // aa9
    public final int b() {
        p5b p5bVar = this.d;
        m5b[] m5bVarArr = p5bVar.g3;
        int length = (m5bVarArr == null ? 0 : m5bVarArr.length) + 1;
        if (length != this.c) {
            fi9 fi9Var = p5bVar.t3;
            if (fi9Var != null) {
                fi9Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // aa9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        p5b p5bVar;
        m5b[] m5bVarArr;
        if (xa9Var.f != 1 || (m5bVarArr = (p5bVar = this.d).g3) == null) {
            return;
        }
        int i2 = i - 1;
        m5b m5bVar = m5bVarArr[i2];
        final l5b l5bVar = (l5b) xa9Var.a;
        boolean z = p5bVar.u3 == i2;
        l5bVar.getClass();
        if (!TextUtils.isEmpty(m5bVar.d)) {
            l5bVar.setContentDescription(m5bVar.d);
        } else if (TextUtils.isEmpty(m5bVar.a)) {
            l5bVar.setContentDescription(null);
        } else {
            l5bVar.setContentDescription(m5bVar.a);
        }
        ValueAnimator valueAnimator = l5bVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            l5bVar.H = null;
        }
        l5bVar.setImageResource(0);
        l5bVar.a();
        final boolean D1 = l5bVar.I.D1();
        l5bVar.x = false;
        l5bVar.E = 1.0f;
        wm.g(aec.t0).b(m5bVar.c, new tm() { // from class: j5b
            @Override // tm
            public final void a(TLRPC.Document document) {
                boolean z2 = !D1;
                l5b l5bVar2 = l5b.this;
                l5bVar2.setOnlyLastFrame(z2);
                l5bVar2.g(24, 24, document);
                l5bVar2.d();
            }
        });
        hm.d3(new mma((Object) l5bVar, (byte) 21), 60L);
        l5bVar.l(z, false);
        l5bVar.setAlpha(p5bVar.w3);
        l5bVar.setScaleX(p5bVar.w3);
        l5bVar.setScaleY(p5bVar.w3);
        l5bVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        l5b l5bVar;
        p5b p5bVar = this.d;
        if (i == 0) {
            fi9 fi9Var = new fi9((byte) 10, p5bVar.getContext(), this);
            p5bVar.t3 = fi9Var;
            l5bVar = fi9Var;
        } else {
            l5bVar = new l5b(p5bVar, p5bVar.getContext());
        }
        return new e99(l5bVar);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        if (xa9Var.f == 1) {
            l5b l5bVar = (l5b) xa9Var.a;
            l5bVar.l(this.d.u3 == xa9Var.b() - 1, false);
            l5bVar.j();
        }
    }
}
