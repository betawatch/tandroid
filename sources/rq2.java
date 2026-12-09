// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rq2 extends vq2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ xq2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rq2(xq2 xq2Var, Context context, byte b) {
        super(xq2Var, context);
        this.h = b;
        byte b2 = 2;
        final byte b3 = 0;
        byte b4 = 3;
        byte b5 = 5;
        switch (b) {
            case 1:
                this.n = xq2Var;
                super(xq2Var, context);
                gic gicVar = new gic(context, xq2Var.a, 0, false, new lq2(xq2Var, b5), new mq2(xq2Var, b5), null, xq2Var.H0);
                this.d = gicVar;
                gicVar.y1();
                gic gicVar2 = this.d;
                gicVar2.h3.r = false;
                gicVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, bm.M(60.0f) + bm.n);
                this.d.j(new qq2(this, b2));
                this.c.addView(this.d, 0, k1f.c(-1.0f, -1));
                a aVar = new a(context, xq2Var.H0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i = nwb.G6;
                lxb.l(aVar2, 5, i, xq2Var.H0);
                lxb.l(this.a, 3, nwb.z8, xq2Var.H0);
                this.a.setBackButtonImage(R.drawable.ic_ab_back);
                lxb.l(this.a, 1, nwb.y8, xq2Var.H0);
                this.a.setTitle(kh6.M0(2131751844, null));
                this.a.getTitleTextView().setTranslationX(-bm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new op2(this, b5));
                this.c.addView(this.a, k1f.e(-1, 56, 48));
                LinearLayout j = op9.j(context, 0);
                j.setPadding(bm.M(7.0f), 0, bm.M(7.0f), bm.M(12.0f));
                l61 l61Var = new l61(xq2Var.H0, context, true);
                l61Var.e();
                int i2 = nwb.d6;
                l61Var.setColor(vo2.f(0.125f, nwb.w0(i2, xq2Var.H0), nwb.w0(i, xq2Var.H0)));
                l61Var.setText(kh6.M0(2131751858, null));
                l61Var.f();
                if (l61Var.getBackground() != null) {
                    Drawable background = l61Var.getBackground();
                    iwb iwbVar = xq2Var.H0;
                    l61Var.setBackground(background);
                    gxb o = lxb.o(l61Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        fxb fxbVar = new fxb();
                        o.e = fxbVar;
                        fxbVar.c(i2, i, 3, 0.125f, iwbVar);
                        fxbVar.g = lxb.t(background);
                    }
                }
                l61Var.setOnClickListener(new View.OnClickListener(this) { // from class: wq2
                    public final /* synthetic */ rq2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b3;
                        rq2 rq2Var = this.b;
                        switch (b6) {
                            case 0:
                                rq2Var.n.C1.f(false, true);
                                break;
                            default:
                                rq2Var.n.C1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(l61Var, k1f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                final byte b6 = 1;
                l61 l61Var2 = new l61(xq2Var.H0, context, true);
                l61Var2.setText(kh6.M0(2131751860, null));
                l61Var2.f();
                l61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: wq2
                    public final /* synthetic */ rq2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b6;
                        rq2 rq2Var = this.b;
                        switch (b62) {
                            case 0:
                                rq2Var.n.C1.f(false, true);
                                break;
                            default:
                                rq2Var.n.C1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(l61Var2, k1f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(j, k1f.f(-2.0f, -1, 80, 0, 0, 0, bm.n));
                a();
                break;
            default:
                this.n = xq2Var;
                bm.E2(this.b);
                gic gicVar3 = new gic(context, xq2Var.a, 0, false, new lq2(xq2Var, b4), new mq2(xq2Var, b2), null, xq2Var.H0);
                this.d = gicVar3;
                gicVar3.y1();
                gic gicVar4 = this.d;
                gicVar4.h3.r = false;
                gicVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, bm.M(60.0f) + bm.n);
                this.c.addView(xq2Var.w1, k1f.g());
                this.c.addView(this.d, 0, k1f.c(-1.0f, -1));
                this.c.addView(xq2Var.y1, k1f.g());
                a aVar3 = new a(context, xq2Var.H0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                lxb.l(this.a, 5, nwb.G6, xq2Var.H0);
                lxb.l(this.a, 3, nwb.z8, xq2Var.H0);
                a aVar4 = this.a;
                boolean z = xq2Var.D1;
                aVar4.setBackButtonImage(z ? R.drawable.ic_ab_close : R.drawable.ic_ab_back);
                lxb.l(this.a, 1, nwb.y8, xq2Var.H0);
                this.a.setTitle(kh6.M0(2131751946, null));
                this.a.getTitleTextView().setTranslationX(-bm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new op2(this, b4));
                this.c.addView(this.a, k1f.e(-1, 56, 48));
                this.c.addView(xq2Var.u1, k1f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                s6 x = this.a.x();
                x.setGlassMode(true);
                x.setTranslationX(-bm.M(7.0f));
                x.a(3, R.drawable.outline_header_search);
                l61 l61Var3 = new l61(xq2Var.H0, getContext(), true);
                xq2Var.o1 = l61Var3;
                l61Var3.f();
                xq2Var.o1.setText(kh6.M0(2131747497, null));
                xq2Var.o1.setOnClickListener(new u81(this, (byte) 20));
                if (z) {
                    xq2Var.o1.setVisibility(8);
                }
                this.c.addView(xq2Var.o1, k1f.f(48.0f, -1, 80, bm.M(12.0f), 0, bm.M(12.0f), bm.M(12.0f) + bm.n));
                a();
                break;
        }
    }

    @Override // vq2
    public final float b() {
        switch (this.h) {
            case 0:
                return iue.a(this.n.i1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override // vq2
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.u1.setTranslationY(Math.max(bm.M(8.0f) + bm.m, b() + bm.M(4.0f)));
                break;
            default:
                super.c();
                break;
        }
    }
}
