// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class g51 extends FrameLayout {
    public float E;
    public final int a;
    public final ad0 b;
    public final mf0 c;
    public final LinearLayout d;
    public final jo e;
    public final jo f;
    public final ol2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public g51(gw1 gw1Var, rxb rxbVar, Activity activity) {
        super(activity);
        this.a = gw1Var.getCurrentAccount();
        this.r = false;
        mf0 mf0Var = new mf0(activity);
        this.c = mf0Var;
        TLRPC.User X1 = gw1Var.getMessagesController().X1(Long.valueOf(this.w));
        ad0 ad0Var = new ad0((rxb) null);
        this.b = ad0Var;
        ad0Var.q(X1);
        mf0Var.setRoundRadius(bm.M(16.0f));
        mf0Var.g(X1, ad0Var);
        addView(mf0Var, x2f.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        jo joVar = new jo(activity, false, false, false);
        this.e = joVar;
        joVar.n = false;
        joVar.getDrawable().r(true, false);
        joVar.setTypeface(bm.o());
        joVar.setTextSize(bm.M(14.0f));
        joVar.setText(klc.r(X1));
        xyb.U(joVar, vxb.A6, rxbVar);
        joVar.setEllipsizeByGradient(true);
        linearLayout.addView(joVar, x2f.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        jo joVar2 = new jo(activity, false, false, false);
        this.f = joVar2;
        joVar2.n = false;
        joVar2.getDrawable().r(true, false);
        joVar2.setTextSize(bm.M(13.0f));
        joVar2.setText(fi6.M0(2131753686, null));
        xyb.U(joVar2, vxb.Re, rxbVar);
        joVar2.setEllipsizeByGradient(true);
        linearLayout.addView(joVar2, x2f.o(-1, 17));
        addView(linearLayout, x2f.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        ol2 ol2Var = new ol2(activity);
        this.h = ol2Var;
        ol2Var.getDrawable().r(true, true);
        ol2Var.b(0.75f, 350L, f73.h);
        ol2Var.setScaleProperty(0.6f);
        ol2Var.setTypeface(bm.o());
        int M = bm.M(14.0f);
        int i = vxb.xi;
        int u0 = vxb.u0(i, rxbVar);
        int s = vxb.s(vxb.u0(i, rxbVar), vxb.p1(0.12f, -1));
        tv9 g0 = vxb.g0(M, M, M, M, u0, s, s);
        tyb M2 = xyb.M(i);
        ol2Var.setBackground(g0);
        xyb.j(ol2Var, g0, M2, null, rxbVar);
        ol2Var.setTextSize(bm.M(14.0f));
        ol2Var.setGravity(5);
        xyb.U(ol2Var, vxb.Bi, rxbVar);
        ol2Var.setPadding(bm.M(13.0f), 0, bm.M(13.0f), 0);
        ol2Var.setOnClickListener(new k1(this, (byte) 26));
        ol2Var.setOnWidthUpdatedListener(new f51(this, (byte) 0));
        ol2Var.setText(fi6.M0(this.r ? 2131753687 : 2131753684, null));
        addView(ol2Var, x2f.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_mini_customize);
        int i2 = vxb.c6;
        tv9 K = vxb.K(vxb.u0(i2, rxbVar), 0, 0);
        tyb M3 = xyb.M(i2);
        imageView.setBackground(K);
        xyb.j(imageView, K, null, M3, rxbVar);
        xyb.s(imageView, vxb.Oe, rxbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new c0(this, gw1Var, rxbVar, (byte) 11));
        addView(imageView, x2f.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
    }

    public final void a(int i, long j, long j2, String str) {
        this.s = j;
        this.w = j2;
        this.y = str;
        this.x = i;
        this.r = (i & 1) != 0;
        TLRPC.User X1 = ij7.s1(this.a).X1(Long.valueOf(j2));
        ad0 ad0Var = this.b;
        ad0Var.q(X1);
        this.c.g(X1, ad0Var);
        this.e.setText(klc.r(X1));
        this.f.setText(fi6.M0(this.r ? 2131753685 : 2131753686, null));
        this.h.setText(fi6.M0(this.r ? 2131753687 : 2131753684, null));
    }

    public final void b() {
        float f = this.E;
        float c = this.h.getDrawable().c() + f + r1.getPaddingLeft() + r1.getPaddingRight() + bm.M(12.0f);
        this.e.setRightPadding(c);
        this.f.setRightPadding(c);
    }

    public void setLeftMargin(float f) {
        this.E = f;
        this.c.setTranslationX(f);
        this.d.setTranslationX(f);
        b();
    }
}
