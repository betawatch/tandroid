// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class mq2 extends qq2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ sq2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq2(sq2 sq2Var, Context context, byte b) {
        super(sq2Var, context);
        this.h = b;
        byte b2 = 2;
        final byte b3 = 0;
        byte b4 = 3;
        byte b5 = 5;
        switch (b) {
            case 1:
                this.n = sq2Var;
                super(sq2Var, context);
                mhc mhcVar = new mhc(context, sq2Var.a, 0, false, new gq2(sq2Var, b5), new hq2(sq2Var, b5), null, sq2Var.H0);
                this.d = mhcVar;
                mhcVar.y1();
                mhc mhcVar2 = this.d;
                mhcVar2.h3.r = false;
                mhcVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, ul.M(60.0f) + ul.n);
                this.d.j(new lq2(this, b2));
                this.c.addView(this.d, 0, n0f.c(-1.0f, -1));
                a aVar = new a(context, sq2Var.H0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i = svb.G6;
                qwb.l(aVar2, 5, i, sq2Var.H0);
                qwb.l(this.a, 3, svb.z8, sq2Var.H0);
                this.a.setBackButtonImage(R.drawable.ic_ab_back);
                qwb.l(this.a, 1, svb.y8, sq2Var.H0);
                this.a.setTitle(fg6.M0(2131751844, null));
                this.a.getTitleTextView().setTranslationX(-ul.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new jp2(this, b5));
                this.c.addView(this.a, n0f.e(-1, 56, 48));
                LinearLayout j = to9.j(context, 0);
                j.setPadding(ul.M(7.0f), 0, ul.M(7.0f), ul.M(12.0f));
                g61 g61Var = new g61(sq2Var.H0, context, true);
                g61Var.e();
                int i2 = svb.d6;
                g61Var.setColor(qo2.f(0.125f, svb.w0(i2, sq2Var.H0), svb.w0(i, sq2Var.H0)));
                g61Var.setText(fg6.M0(2131751858, null));
                g61Var.f();
                if (g61Var.getBackground() != null) {
                    Drawable background = g61Var.getBackground();
                    nvb nvbVar = sq2Var.H0;
                    g61Var.setBackground(background);
                    lwb o = qwb.o(g61Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        kwb kwbVar = new kwb();
                        o.e = kwbVar;
                        kwbVar.c(i2, i, 3, 0.125f, nvbVar);
                        kwbVar.g = qwb.t(background);
                    }
                }
                g61Var.setOnClickListener(new View.OnClickListener(this) { // from class: rq2
                    public final /* synthetic */ mq2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b3;
                        mq2 mq2Var = this.b;
                        switch (b6) {
                            case 0:
                                mq2Var.n.C1.f(false, true);
                                break;
                            default:
                                mq2Var.n.C1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(g61Var, n0f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                final byte b6 = 1;
                g61 g61Var2 = new g61(sq2Var.H0, context, true);
                g61Var2.setText(fg6.M0(2131751860, null));
                g61Var2.f();
                g61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: rq2
                    public final /* synthetic */ mq2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b6;
                        mq2 mq2Var = this.b;
                        switch (b62) {
                            case 0:
                                mq2Var.n.C1.f(false, true);
                                break;
                            default:
                                mq2Var.n.C1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(g61Var2, n0f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(j, n0f.f(-2.0f, -1, 80, 0, 0, 0, ul.n));
                a();
                break;
            default:
                this.n = sq2Var;
                ul.D2(this.b);
                mhc mhcVar3 = new mhc(context, sq2Var.a, 0, false, new gq2(sq2Var, b4), new hq2(sq2Var, b2), null, sq2Var.H0);
                this.d = mhcVar3;
                mhcVar3.y1();
                mhc mhcVar4 = this.d;
                mhcVar4.h3.r = false;
                mhcVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, ul.M(60.0f) + ul.n);
                this.c.addView(sq2Var.w1, n0f.g());
                this.c.addView(this.d, 0, n0f.c(-1.0f, -1));
                this.c.addView(sq2Var.y1, n0f.g());
                a aVar3 = new a(context, sq2Var.H0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                qwb.l(this.a, 5, svb.G6, sq2Var.H0);
                qwb.l(this.a, 3, svb.z8, sq2Var.H0);
                a aVar4 = this.a;
                boolean z = sq2Var.D1;
                aVar4.setBackButtonImage(z ? R.drawable.ic_ab_close : R.drawable.ic_ab_back);
                qwb.l(this.a, 1, svb.y8, sq2Var.H0);
                this.a.setTitle(fg6.M0(2131751946, null));
                this.a.getTitleTextView().setTranslationX(-ul.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new jp2(this, b4));
                this.c.addView(this.a, n0f.e(-1, 56, 48));
                this.c.addView(sq2Var.u1, n0f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                s6 x = this.a.x();
                x.setGlassMode(true);
                x.setTranslationX(-ul.M(7.0f));
                x.a(3, R.drawable.outline_header_search);
                g61 g61Var3 = new g61(sq2Var.H0, getContext(), true);
                sq2Var.o1 = g61Var3;
                g61Var3.f();
                sq2Var.o1.setText(fg6.M0(2131747506, null));
                sq2Var.o1.setOnClickListener(new x91(this, (byte) 19));
                if (z) {
                    sq2Var.o1.setVisibility(8);
                }
                this.c.addView(sq2Var.o1, n0f.f(48.0f, -1, 80, ul.M(12.0f), 0, ul.M(12.0f), ul.M(12.0f) + ul.n));
                a();
                break;
        }
    }

    @Override // qq2
    public final float b() {
        switch (this.h) {
            case 0:
                return pte.a(this.n.i1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override // qq2
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.u1.setTranslationY(Math.max(ul.M(8.0f) + ul.m, b() + ul.M(4.0f)));
                break;
            default:
                super.c();
                break;
        }
    }
}
