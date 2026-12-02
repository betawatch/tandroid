// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class hq2 extends lq2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ nq2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq2(nq2 nq2Var, Context context, byte b) {
        super(nq2Var, context);
        this.h = b;
        byte b2 = 2;
        final byte b3 = 0;
        byte b4 = 3;
        byte b5 = 5;
        switch (b) {
            case 1:
                this.n = nq2Var;
                super(nq2Var, context);
                qfc qfcVar = new qfc(context, nq2Var.a, 0, false, new bq2(nq2Var, b5), new cq2(nq2Var, b5), null, nq2Var.H0);
                this.d = qfcVar;
                qfcVar.y1();
                qfc qfcVar2 = this.d;
                qfcVar2.g3.r = false;
                qfcVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, ol.M(60.0f) + ol.n);
                this.d.j(new gq2(this, b2));
                this.c.addView(this.d, 0, tye.c(-1.0f, -1));
                a aVar = new a(context, nq2Var.H0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i = xtb.G6;
                vub.l(aVar2, 5, i, nq2Var.H0);
                vub.l(this.a, 3, xtb.z8, nq2Var.H0);
                this.a.setBackButtonImage(R.drawable.ic_ab_back);
                vub.l(this.a, 1, xtb.y8, nq2Var.H0);
                this.a.setTitle(pf6.M0(2131751843, null));
                this.a.getTitleTextView().setTranslationX(-ol.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ep2(this, b5));
                this.c.addView(this.a, tye.e(-1, 56, 48));
                LinearLayout j = dn9.j(context, 0);
                j.setPadding(ol.M(7.0f), 0, ol.M(7.0f), ol.M(12.0f));
                a61 a61Var = new a61(nq2Var.H0, context, true);
                a61Var.e();
                int i2 = xtb.d6;
                a61Var.setColor(lo2.f(0.125f, xtb.v0(i2, nq2Var.H0), xtb.v0(i, nq2Var.H0)));
                a61Var.setText(pf6.M0(2131751857, null));
                a61Var.f();
                if (a61Var.getBackground() != null) {
                    Drawable background = a61Var.getBackground();
                    stb stbVar = nq2Var.H0;
                    a61Var.setBackground(background);
                    qub o = vub.o(a61Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        pub pubVar = new pub();
                        o.e = pubVar;
                        pubVar.c(i2, i, 3, 0.125f, stbVar);
                        pubVar.g = vub.t(background);
                    }
                }
                a61Var.setOnClickListener(new View.OnClickListener(this) { // from class: mq2
                    public final /* synthetic */ hq2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b3;
                        hq2 hq2Var = this.b;
                        switch (b6) {
                            case 0:
                                hq2Var.n.C1.f(false, true);
                                break;
                            default:
                                hq2Var.n.C1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(a61Var, tye.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                final byte b6 = 1;
                a61 a61Var2 = new a61(nq2Var.H0, context, true);
                a61Var2.setText(pf6.M0(2131751859, null));
                a61Var2.f();
                a61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: mq2
                    public final /* synthetic */ hq2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b6;
                        hq2 hq2Var = this.b;
                        switch (b62) {
                            case 0:
                                hq2Var.n.C1.f(false, true);
                                break;
                            default:
                                hq2Var.n.C1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(a61Var2, tye.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(j, tye.f(-2.0f, -1, 80, 0, 0, 0, ol.n));
                a();
                break;
            default:
                this.n = nq2Var;
                ol.C2(this.b);
                qfc qfcVar3 = new qfc(context, nq2Var.a, 0, false, new bq2(nq2Var, b4), new cq2(nq2Var, b2), null, nq2Var.H0);
                this.d = qfcVar3;
                qfcVar3.y1();
                qfc qfcVar4 = this.d;
                qfcVar4.g3.r = false;
                qfcVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, ol.M(60.0f) + ol.n);
                this.c.addView(nq2Var.w1, tye.g());
                this.c.addView(this.d, 0, tye.c(-1.0f, -1));
                this.c.addView(nq2Var.y1, tye.g());
                a aVar3 = new a(context, nq2Var.H0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                vub.l(this.a, 5, xtb.G6, nq2Var.H0);
                vub.l(this.a, 3, xtb.z8, nq2Var.H0);
                a aVar4 = this.a;
                boolean z = nq2Var.D1;
                aVar4.setBackButtonImage(z ? R.drawable.ic_ab_close : R.drawable.ic_ab_back);
                vub.l(this.a, 1, xtb.y8, nq2Var.H0);
                this.a.setTitle(pf6.M0(2131751945, null));
                this.a.getTitleTextView().setTranslationX(-ol.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ep2(this, b4));
                this.c.addView(this.a, tye.e(-1, 56, 48));
                this.c.addView(nq2Var.u1, tye.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                r6 w = this.a.w();
                w.setGlassMode(true);
                w.setTranslationX(-ol.M(7.0f));
                w.a(3, R.drawable.outline_header_search);
                a61 a61Var3 = new a61(nq2Var.H0, getContext(), true);
                nq2Var.o1 = a61Var3;
                a61Var3.f();
                nq2Var.o1.setText(pf6.M0(2131747545, null));
                nq2Var.o1.setOnClickListener(new r91(this, (byte) 19));
                if (z) {
                    nq2Var.o1.setVisibility(8);
                }
                this.c.addView(nq2Var.o1, tye.f(48.0f, -1, 80, ol.M(12.0f), 0, ol.M(12.0f), ol.M(12.0f) + ol.n));
                a();
                break;
        }
    }

    @Override // lq2
    public final float b() {
        switch (this.h) {
            case 0:
                return vre.a(this.n.i1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override // lq2
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.u1.setTranslationY(Math.max(ol.M(8.0f) + ol.m, b() + ol.M(4.0f)));
                break;
            default:
                super.c();
                break;
        }
    }
}
