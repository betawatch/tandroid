// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class iq2 extends mq2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ oq2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq2(oq2 oq2Var, Context context, byte b) {
        super(oq2Var, context);
        this.h = b;
        byte b2 = 2;
        final byte b3 = 0;
        byte b4 = 3;
        byte b5 = 5;
        switch (b) {
            case 1:
                this.n = oq2Var;
                super(oq2Var, context);
                qfc qfcVar = new qfc(context, oq2Var.a, 0, false, new cq2(oq2Var, b5), new dq2(oq2Var, b5), null, oq2Var.H0);
                this.d = qfcVar;
                qfcVar.y1();
                qfc qfcVar2 = this.d;
                qfcVar2.g3.r = false;
                qfcVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, pl.M(60.0f) + pl.n);
                this.d.j(new hq2(this, b2));
                this.c.addView(this.d, 0, sye.c(-1.0f, -1));
                a aVar = new a(context, oq2Var.H0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i = wtb.G6;
                uub.l(aVar2, 5, i, oq2Var.H0);
                uub.l(this.a, 3, wtb.z8, oq2Var.H0);
                this.a.setBackButtonImage(R.drawable.ic_ab_back);
                uub.l(this.a, 1, wtb.y8, oq2Var.H0);
                this.a.setTitle(qf6.M0(2131751843, null));
                this.a.getTitleTextView().setTranslationX(-pl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new fp2(this, b5));
                this.c.addView(this.a, sye.e(-1, 56, 48));
                LinearLayout i2 = ep9.i(context, 0);
                i2.setPadding(pl.M(7.0f), 0, pl.M(7.0f), pl.M(12.0f));
                b61 b61Var = new b61(oq2Var.H0, context, true);
                b61Var.e();
                int i3 = wtb.d6;
                b61Var.setColor(mo2.f(0.125f, wtb.v0(i3, oq2Var.H0), wtb.v0(i, oq2Var.H0)));
                b61Var.setText(qf6.M0(2131751857, null));
                b61Var.f();
                if (b61Var.getBackground() != null) {
                    Drawable background = b61Var.getBackground();
                    stb stbVar = oq2Var.H0;
                    b61Var.setBackground(background);
                    pub o = uub.o(b61Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        oub oubVar = new oub();
                        o.e = oubVar;
                        oubVar.c(i3, i, 3, 0.125f, stbVar);
                        oubVar.g = uub.t(background);
                    }
                }
                b61Var.setOnClickListener(new View.OnClickListener(this) { // from class: nq2
                    public final /* synthetic */ iq2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b3;
                        iq2 iq2Var = this.b;
                        switch (b6) {
                            case 0:
                                iq2Var.n.C1.f(false, true);
                                break;
                            default:
                                iq2Var.n.C1.f(true, true);
                                break;
                        }
                    }
                });
                i2.addView(b61Var, sye.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                final byte b6 = 1;
                b61 b61Var2 = new b61(oq2Var.H0, context, true);
                b61Var2.setText(qf6.M0(2131751859, null));
                b61Var2.f();
                b61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: nq2
                    public final /* synthetic */ iq2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b6;
                        iq2 iq2Var = this.b;
                        switch (b62) {
                            case 0:
                                iq2Var.n.C1.f(false, true);
                                break;
                            default:
                                iq2Var.n.C1.f(true, true);
                                break;
                        }
                    }
                });
                i2.addView(b61Var2, sye.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(i2, sye.f(-2.0f, -1, 80, 0, 0, 0, pl.n));
                a();
                break;
            default:
                this.n = oq2Var;
                pl.D2(this.b);
                qfc qfcVar3 = new qfc(context, oq2Var.a, 0, false, new cq2(oq2Var, b4), new dq2(oq2Var, b2), null, oq2Var.H0);
                this.d = qfcVar3;
                qfcVar3.y1();
                qfc qfcVar4 = this.d;
                qfcVar4.g3.r = false;
                qfcVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, pl.M(60.0f) + pl.n);
                this.c.addView(oq2Var.w1, sye.g());
                this.c.addView(this.d, 0, sye.c(-1.0f, -1));
                this.c.addView(oq2Var.y1, sye.g());
                a aVar3 = new a(context, oq2Var.H0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                uub.l(this.a, 5, wtb.G6, oq2Var.H0);
                uub.l(this.a, 3, wtb.z8, oq2Var.H0);
                a aVar4 = this.a;
                boolean z = oq2Var.D1;
                aVar4.setBackButtonImage(z ? R.drawable.ic_ab_close : R.drawable.ic_ab_back);
                uub.l(this.a, 1, wtb.y8, oq2Var.H0);
                this.a.setTitle(qf6.M0(2131751945, null));
                this.a.getTitleTextView().setTranslationX(-pl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new fp2(this, b4));
                this.c.addView(this.a, sye.e(-1, 56, 48));
                this.c.addView(oq2Var.u1, sye.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                r6 w = this.a.w();
                w.setGlassMode(true);
                w.setTranslationX(-pl.M(7.0f));
                w.a(3, R.drawable.outline_header_search);
                b61 b61Var3 = new b61(oq2Var.H0, getContext(), true);
                oq2Var.o1 = b61Var3;
                b61Var3.f();
                oq2Var.o1.setText(qf6.M0(2131747545, null));
                oq2Var.o1.setOnClickListener(new s91(this, (byte) 19));
                if (z) {
                    oq2Var.o1.setVisibility(8);
                }
                this.c.addView(oq2Var.o1, sye.f(48.0f, -1, 80, pl.M(12.0f), 0, pl.M(12.0f), pl.M(12.0f) + pl.n));
                a();
                break;
        }
    }

    @Override // mq2
    public final float b() {
        switch (this.h) {
            case 0:
                return ure.a(this.n.i1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override // mq2
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.u1.setTranslationY(Math.max(pl.M(8.0f) + pl.m, b() + pl.M(4.0f)));
                break;
            default:
                super.c();
                break;
        }
    }
}
