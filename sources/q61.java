// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q61 extends FrameLayout {
    public float H;
    public final int a;
    public final je0 b;
    public final vg0 c;
    public final LinearLayout d;
    public final ip e;
    public final ip f;
    public final ln2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public q61(qx1 qx1Var, bqd bqdVar, Activity activity) {
        super(activity);
        this.a = qx1Var.getCurrentAccount();
        this.r = false;
        vg0 vg0Var = new vg0(activity);
        this.c = vg0Var;
        TLRPC.User b2 = qx1Var.getMessagesController().b2(Long.valueOf(this.w));
        je0 je0Var = new je0((bqd) null);
        this.b = je0Var;
        je0Var.q(b2);
        vg0Var.setRoundRadius(an.M(16.0f));
        vg0Var.g(b2, je0Var);
        addView(vg0Var, hyg.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        ip ipVar = new ip(activity, false, false, false);
        this.e = ipVar;
        ipVar.n = false;
        ipVar.getDrawable().r(true, false);
        ipVar.setTypeface(an.o());
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setText(nee.r(b2));
        hrd.U(ipVar, fqd.A6, bqdVar);
        ipVar.setEllipsizeByGradient(true);
        linearLayout.addView(ipVar, hyg.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        ip ipVar2 = new ip(activity, false, false, false);
        this.f = ipVar2;
        ipVar2.n = false;
        ipVar2.getDrawable().r(true, false);
        ipVar2.setTextSize(an.M(13.0f));
        ipVar2.setText(oo6.M0(2131753654, null));
        hrd.U(ipVar2, fqd.Re, bqdVar);
        ipVar2.setEllipsizeByGradient(true);
        linearLayout.addView(ipVar2, hyg.o(-1, 17));
        addView(linearLayout, hyg.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        ln2 ln2Var = new ln2(activity);
        this.h = ln2Var;
        ln2Var.getDrawable().r(true, true);
        ln2Var.b(0.75f, 350L, c93.h);
        ln2Var.setScaleProperty(0.6f);
        ln2Var.setTypeface(an.o());
        int M = an.M(14.0f);
        int i = fqd.xi;
        int u0 = fqd.u0(i, bqdVar);
        int s = fqd.s(fqd.u0(i, bqdVar), fqd.q1(0.12f, -1));
        f3a h0 = fqd.h0(M, M, M, M, u0, s, s);
        drd M2 = hrd.M(i);
        ln2Var.setBackground(h0);
        hrd.j(ln2Var, h0, M2, null, bqdVar);
        ln2Var.setTextSize(an.M(14.0f));
        ln2Var.setGravity(5);
        hrd.U(ln2Var, fqd.Bi, bqdVar);
        ln2Var.setPadding(an.M(13.0f), 0, an.M(13.0f), 0);
        ln2Var.setOnClickListener(new j1(this, (byte) 27));
        ln2Var.setOnWidthUpdatedListener(new p61(this, (byte) 0));
        ln2Var.setText(oo6.M0(this.r ? 2131753655 : 2131753652, null));
        addView(ln2Var, hyg.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_mini_customize);
        int i2 = fqd.c6;
        f3a L = fqd.L(fqd.u0(i2, bqdVar), 0, 0);
        drd M3 = hrd.M(i2);
        imageView.setBackground(L);
        hrd.j(imageView, L, null, M3, bqdVar);
        hrd.s(imageView, fqd.Oe, bqdVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new b0(this, qx1Var, bqdVar, (byte) 11));
        addView(imageView, hyg.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
    }

    public final void a(int i, long j, long j2, String str) {
        this.s = j;
        this.w = j2;
        this.y = str;
        this.x = i;
        this.r = (i & 1) != 0;
        TLRPC.User b2 = wp7.w1(this.a).b2(Long.valueOf(j2));
        je0 je0Var = this.b;
        je0Var.q(b2);
        this.c.g(b2, je0Var);
        this.e.setText(nee.r(b2));
        this.f.setText(oo6.M0(this.r ? 2131753653 : 2131753654, null));
        this.h.setText(oo6.M0(this.r ? 2131753655 : 2131753652, null));
    }

    public final void b() {
        float f = this.H;
        float c = this.h.getDrawable().c() + f + r1.getPaddingLeft() + r1.getPaddingRight() + an.M(12.0f);
        this.e.setRightPadding(c);
        this.f.setRightPadding(c);
    }

    public void setLeftMargin(float f) {
        this.H = f;
        this.c.setTranslationX(f);
        this.d.setTranslationX(f);
        b();
    }
}
