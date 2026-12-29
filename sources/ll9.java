// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ll9 extends FrameLayout implements rle {
    public int a;
    public l9d b;
    public ioc c;
    public hoc d;
    public final FrameLayout e;
    public final l8f f;
    public final fq0 h;
    public zf1 n;
    public FrameLayout r;
    public w61 s;
    public final /* synthetic */ ml9 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll9(ml9 ml9Var, Context context) {
        super(context);
        this.w = ml9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, nm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, euh.e(-1, -1, ex7.D1));
        int i = ml9.u1;
        fq0 fq0Var = new fq0(context, ml9Var.K0);
        TextView textView = (TextView) fq0Var.b;
        this.h = fq0Var;
        fq0Var.e = new kl9(this, (byte) 0);
        if (ml9Var.n1) {
            textView.setText(fj6.M0(2131745763, null));
        } else if (ml9Var.o1) {
            textView.setText(fj6.M0(2131745724, null));
        } else {
            textView.setText(fj6.M0(2131745772, null));
        }
        ((ff0) fq0Var.d).a(yle.u0(yle.A6, ml9Var.K0));
        ane.h(yle.b5, ml9Var.K0, fq0Var);
        addView(fq0Var, euh.e(-1, -2, 55));
        l8f l8fVar = new l8f(context, ml9Var.a, 0, true, new ps8(this, (byte) 9), new o79((Object) this, (byte) 7), null, ml9Var.K0);
        this.f = l8fVar;
        l8fVar.setClipToPadding(false);
        l8fVar.i3.j1(true);
        l8fVar.setOnScrollListener(new xd7(this, (byte) 15));
        frameLayout.addView(l8fVar, euh.c(-1.0f, -1));
    }

    public final void a(int i) {
        this.a = i;
        this.h.a(i != 0);
        l8f l8fVar = this.f;
        if (l8fVar != null) {
            l8fVar.j3.O(true);
        }
    }

    public final void b(hoc hocVar) {
        this.b = null;
        this.c = null;
        this.d = hocVar;
        this.f.j3.O(false);
        if (this.n != null) {
            nm.i3(new kl9(this, (byte) 1), 120L);
        }
    }

    @Override // rle
    public final void updateColors() {
        ff0 ff0Var;
        try {
            fq0 fq0Var = this.h;
            if (fq0Var == null || (ff0Var = (ff0) fq0Var.d) == null) {
                return;
            }
            int i = yle.A6;
            ml9 ml9Var = this.w;
            int i2 = ml9.u1;
            ff0Var.a(yle.u0(i, ml9Var.K0));
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
