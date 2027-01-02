// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n68 extends FrameLayout {
    public long a;
    public qwc b;
    public wwc c;
    public final FrameLayout d;
    public final yz4 e;
    public final vf0 f;
    public final c05 h;
    public dsb n;

    public n68(ave aveVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        yz4 yz4Var = new yz4(aveVar, frameLayout, false);
        this.e = yz4Var;
        frameLayout.setBackground(yz4Var);
        addView(frameLayout, f2i.e(-1, -1, jq7.D1));
        bai.b(frameLayout, 0.025f, 1.25f);
        vf0 vf0Var = new vf0(context);
        this.f = vf0Var;
        frameLayout.addView(vf0Var, f2i.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (!z) {
            this.h = null;
            return;
        }
        c05 c05Var = new c05(context);
        this.h = c05Var;
        addView(c05Var, f2i.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
    }

    public final void a(int i, kxc kxcVar) {
        int i2;
        int i3;
        this.a = kxcVar.id;
        if (i % 3 == 1) {
            i3 = pm.M(4.0f);
            i2 = pm.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(vci.b(kxcVar), kxcVar);
        this.b = (qwc) nva.i(kxcVar.attributes, qwc.class);
        this.c = (wwc) nva.i(kxcVar.attributes, wwc.class);
        qwc qwcVar = this.b;
        yz4 yz4Var = this.e;
        yz4Var.d(qwcVar);
        yz4Var.e(this.c);
    }

    public final void b(boolean z, boolean z2) {
        this.e.f(z, z2);
        float f = z ? 0.9f : 1.0f;
        vf0 vf0Var = this.f;
        if (z2) {
            vf0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        vf0Var.animate().cancel();
        vf0Var.setScaleX(f);
        vf0Var.setScaleY(f);
    }

    public final void c(dsb dsbVar, cwc cwcVar) {
        vf0 vf0Var = this.f;
        if (dsbVar == null) {
            vf0Var.c();
            this.n = null;
        } else {
            if (this.n == dsbVar) {
                return;
            }
            this.n = dsbVar;
            qnc y = sc4.y(dsbVar.thumbs, pm.M(100.0f), false, null, false);
            vf0Var.k(vo5.b(dsbVar), "100_100", vo5.c(y, dsbVar), "100_100", iuh.e(dsbVar, eve.U6, 0.3f, null), cwcVar);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
