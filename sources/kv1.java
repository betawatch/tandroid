// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kv1 extends m0f {
    public s67 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final /* synthetic */ zv1 h;

    public kv1(zv1 zv1Var) {
        this.h = zv1Var;
    }

    @Override // m0f
    public final void a() {
        s67 s67Var = this.a;
        zv1 zv1Var = this.h;
        iu1 iu1Var = zv1Var.D0;
        if (s67Var != null) {
            iu1Var.O();
            int indexOf = zv1Var.M6.indexOf(this.a) + zv1Var.D0.K;
            if (indexOf >= 0) {
                zv1Var.C0.h1(indexOf, (int) ((this.e + this.g) - zv1Var.Q9), this.f);
            }
        } else {
            iu1Var.O();
            zv1Var.C0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        zv1Var.B3 = true;
        zv1Var.Hd(false);
        hm.c3(new zo1(this, (byte) 11));
    }

    @Override // m0f
    public final void c() {
        zv1 zv1Var = this.h;
        zv1Var.ga = zv1Var.getNotificationCenter().p(zv1.Jd, zv1Var.ga, true);
        ws1 ws1Var = zv1Var.Ua;
        if (ws1Var.n) {
            ws1Var.e();
        }
    }

    @Override // m0f
    public final void d(View view) {
        if (view instanceof bd2) {
            bd2 bd2Var = (bd2) view;
            bd2Var.setDelegate(null);
            bd2Var.setResourcesProvider(null);
        }
    }
}
