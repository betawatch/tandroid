// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d51 extends FrameLayout {
    public float H;
    public final int a;
    public final nd0 b;
    public final wf0 c;
    public final LinearLayout d;
    public final xo e;
    public final xo f;
    public final lj2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public d51(wu1 wu1Var, wue wueVar, Activity activity) {
        super(activity);
        this.a = wu1Var.getCurrentAccount();
        this.r = false;
        wf0 wf0Var = new wf0(activity);
        this.c = wf0Var;
        s8d b2 = wu1Var.getMessagesController().b2(Long.valueOf(this.w));
        nd0 nd0Var = new nd0((wue) null);
        this.b = nd0Var;
        nd0Var.p(b2);
        wf0Var.setRoundRadius(pm.M(16.0f));
        wf0Var.g(b2, nd0Var);
        addView(wf0Var, g2i.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        xo xoVar = new xo(activity, false, false, false);
        this.e = xoVar;
        xoVar.n = false;
        xoVar.getDrawable().r(true, false);
        xoVar.setTypeface(pm.o());
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setText(iif.r(b2));
        bwe.U(xoVar, ave.A6, wueVar);
        xoVar.setEllipsizeByGradient(true);
        linearLayout.addView(xoVar, g2i.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        xo xoVar2 = new xo(activity, false, false, false);
        this.f = xoVar2;
        xoVar2.n = false;
        xoVar2.getDrawable().r(true, false);
        xoVar2.setTextSize(pm.M(13.0f));
        xoVar2.setText(rf6.M0(2131753654, null));
        bwe.U(xoVar2, ave.Re, wueVar);
        xoVar2.setEllipsizeByGradient(true);
        linearLayout.addView(xoVar2, g2i.o(-1, 17));
        addView(linearLayout, g2i.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        lj2 lj2Var = new lj2(activity);
        this.h = lj2Var;
        lj2Var.getDrawable().r(true, true);
        lj2Var.b(0.75f, 350L, t43.h);
        lj2Var.setScaleProperty(0.6f);
        lj2Var.setTypeface(pm.o());
        int M = pm.M(14.0f);
        int i = ave.xi;
        int u0 = ave.u0(i, wueVar);
        int s = ave.s(ave.u0(i, wueVar), ave.q1(0.12f, -1));
        rq9 h0 = ave.h0(M, M, M, M, u0, s, s);
        xve M2 = bwe.M(i);
        lj2Var.setBackground(h0);
        bwe.j(lj2Var, h0, M2, null, wueVar);
        lj2Var.setTextSize(pm.M(14.0f));
        lj2Var.setGravity(5);
        bwe.U(lj2Var, ave.Bi, wueVar);
        lj2Var.setPadding(pm.M(13.0f), 0, pm.M(13.0f), 0);
        lj2Var.setOnClickListener(new j1(this, (byte) 27));
        lj2Var.setOnWidthUpdatedListener(new c51(this, (byte) 0));
        lj2Var.setText(rf6.M0(this.r ? 2131753655 : 2131753652, null));
        addView(lj2Var, g2i.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_mini_customize);
        int i2 = ave.c6;
        rq9 L = ave.L(ave.u0(i2, wueVar), 0, 0);
        xve M3 = bwe.M(i2);
        imageView.setBackground(L);
        bwe.j(imageView, L, null, M3, wueVar);
        bwe.s(imageView, ave.Oe, wueVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new b0(this, wu1Var, wueVar, (byte) 11));
        addView(imageView, g2i.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
    }

    public final void a(int i, long j, long j2, String str) {
        this.s = j;
        this.w = j2;
        this.y = str;
        this.x = i;
        this.r = (i & 1) != 0;
        s8d b2 = gg7.w1(this.a).b2(Long.valueOf(j2));
        nd0 nd0Var = this.b;
        nd0Var.p(b2);
        this.c.g(b2, nd0Var);
        this.e.setText(iif.r(b2));
        this.f.setText(rf6.M0(this.r ? 2131753653 : 2131753654, null));
        this.h.setText(rf6.M0(this.r ? 2131753655 : 2131753652, null));
    }

    public final void b() {
        float f = this.H;
        float c = this.h.getDrawable().c() + f + r1.getPaddingLeft() + r1.getPaddingRight() + pm.M(12.0f);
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
