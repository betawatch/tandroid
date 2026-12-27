// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ihb extends e11 implements m28 {
    public final yk2 R1;
    public final FrameLayout S1;
    public final TLRPC.User T1;
    public final Runnable U1;
    public kce V1;
    public boolean W1;

    public ihb(Context context, bqd bqdVar, TLRPC.User user, Runnable runnable) {
        super(context, (e) null, false, false, bqdVar);
        this.T1 = user;
        this.U1 = runnable;
        this.t1 = 0.2f;
        q28.f(this.a).b(this, q28.C3);
        q28.f(this.a).b(this, q28.E3);
        D();
        pn9 pn9Var = this.m1;
        int i = this.v0;
        final byte b = 0;
        pn9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new if9(this, (byte) 14));
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.m1.setItemAnimator(kh3Var);
        q0(fqd.c5);
        yk2 yk2Var = new yk2(context, bqdVar, (byte) 6);
        this.R1 = yk2Var;
        ((TextView) yk2Var.c).setText(oo6.M0(2131749278, null));
        nj6 nj6Var = (nj6) yk2Var.d;
        final byte b2 = 1;
        nj6Var.setText(TextUtils.concat(an.X2(oo6.a0(null, null, 2131749280, nee.l(user))), " ", an.I2(an.U2(oo6.M0(2131749279, null).replace(' ', (char) 160), new Runnable(this) { // from class: hhb
            public final /* synthetic */ ihb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar;
                byte b3 = b;
                ihb ihbVar = this.b;
                switch (b3) {
                    case 0:
                        z8b z8bVar = new z8b(ihbVar.getContext());
                        if (!an.S1() && !an.w1(ihbVar.i1) && (eVar = ihbVar.i1) != null) {
                            z8bVar.U(eVar);
                        }
                        z8bVar.show();
                        break;
                    default:
                        f31.u(ihbVar.getContext(), oo6.M0(2131744419, null));
                        break;
                }
            }
        }), true)));
        nj6Var.setMaxWidth(ls5.a(nj6Var.getText(), nj6Var.getPaint()) + 1);
        this.n1.setTitle(F0());
        je0 je0Var = new je0((bqd) null);
        je0Var.q(user);
        ((vg0) yk2Var.b).g(user, je0Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        nj6 nj6Var2 = new nj6(context, bqdVar);
        frameLayout.setPadding(0, an.M(11.0f), 0, an.M(11.0f));
        nj6Var2.setTextSize(1, 12.0f);
        hrd.X(nj6Var2, fqd.v6, bqdVar);
        hrd.G(nj6Var2, fqd.Rc, bqdVar);
        nj6Var2.setText(an.S2(oo6.M0(2131744420, null), -1, 0, new Runnable(this) { // from class: hhb
            public final /* synthetic */ ihb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar;
                byte b3 = b2;
                ihb ihbVar = this.b;
                switch (b3) {
                    case 0:
                        z8b z8bVar = new z8b(ihbVar.getContext());
                        if (!an.S1() && !an.w1(ihbVar.i1) && (eVar = ihbVar.i1) != null) {
                            z8bVar.U(eVar);
                        }
                        z8bVar.show();
                        break;
                    default:
                        f31.u(ihbVar.getContext(), oo6.M0(2131744419, null));
                        break;
                }
            }
        }, null));
        nj6Var2.setGravity(17);
        nj6Var2.setMaxWidth(ls5.a(nj6Var2.getText(), nj6Var2.getPaint()));
        frameLayout.addView(nj6Var2, hyg.e(-2, -1, 17));
        hrd.h(fqd.b5, bqdVar, frameLayout);
        this.b.addView(new gs4(getContext()), hyg.c(-1.0f, -1));
        kce kceVar = this.V1;
        if (kceVar != null) {
            kceVar.O(false);
        }
    }

    @Override // d01
    public final void C() {
        super.C();
        q28.f(this.a).n(this, q28.C3);
        q28.f(this.a).n(this, q28.E3);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(this.m1, getContext(), this.a, 0, true, new hy8(this, (byte) 27), this.K0);
        this.V1 = kceVar;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        yk2 yk2Var = this.R1;
        if (yk2Var == null) {
            return null;
        }
        return ((TextView) yk2Var.c).getText();
    }

    public final void U0(zae zaeVar, long j, Boolean bool, String str) {
        Runnable runnable;
        if (getContext() != null) {
            if ((bool.booleanValue() || str != null) && (runnable = this.U1) != null) {
                runnable.run();
            }
            super.dismiss();
            e T = LaunchActivity.T();
            te6 te6Var = LaunchActivity.N1.z0;
            if (T != null) {
                if (!bool.booleanValue()) {
                    if (str != null) {
                        w51.b0(T).Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, str)).j();
                    }
                } else {
                    p51 L = w51.b0(T).L(R.raw.stars_send, oo6.M0(2131744553, null), an.X2(oo6.G((int) zaeVar.C, "StarsGiftSentPopupInfo", nee.l(this.T1))), oo6.M0(2131742998, null), new hc7((byte) 4, j));
                    L.j = 5000;
                    L.k(true);
                    if (te6Var != null) {
                        te6Var.c(true);
                    }
                    tfb.v(this.a, false).Q(true);
                }
            }
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kce kceVar;
        if ((i == q28.C3 || i == q28.E3) && (kceVar = this.V1) != null) {
            kceVar.O(true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        du1 du1Var;
        e R = LaunchActivity.R();
        if (R instanceof qx1) {
            qx1 qx1Var = (qx1) R;
            if (qx1Var.g8() && (du1Var = qx1Var.e0) != null) {
                du1Var.W();
            }
        }
        super.show();
    }
}
