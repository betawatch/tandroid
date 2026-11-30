// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ap2 extends fp2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ hp2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap2(hp2 hp2Var, Context context, byte b) {
        super(hp2Var, context);
        this.h = b;
        byte b2 = 3;
        byte b3 = 5;
        final byte b4 = 0;
        final byte b5 = 1;
        switch (b) {
            case 1:
                this.n = hp2Var;
                super(hp2Var, context);
                odc odcVar = new odc(context, hp2Var.a, 0, false, new vo2(hp2Var, b3), new wo2(hp2Var, b3), null, hp2Var.J0);
                this.d = odcVar;
                odcVar.u1();
                odc odcVar2 = this.d;
                odcVar2.g3.r = false;
                odcVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, hl.M(60.0f) + hl.n);
                this.d.j(new dp2(this, b5));
                this.c.addView(this.d, 0, rwe.c(-1.0f, -1));
                a aVar = new a(context, hp2Var.J0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i = xrb.G6;
                vsb.l(aVar2, 5, i, hp2Var.J0);
                vsb.l(this.a, 3, xrb.z8, hp2Var.J0);
                this.a.setBackButtonImage(R.drawable.ic_ab_back);
                vsb.l(this.a, 1, xrb.y8, hp2Var.J0);
                this.a.setTitle(xd6.M0(2131751843, null));
                this.a.getTitleTextView().setTranslationX(-hl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ug2(this, (byte) 6));
                this.c.addView(this.a, rwe.e(-1, 56, 48));
                LinearLayout i2 = jl9.i(context, 0);
                i2.setPadding(hl.M(7.0f), 0, hl.M(7.0f), hl.M(12.0f));
                d51 d51Var = new d51(hp2Var.J0, context, true);
                d51Var.e();
                int i3 = xrb.d6;
                d51Var.setColor(fn2.f(0.125f, xrb.v0(i3, hp2Var.J0), xrb.v0(i, hp2Var.J0)));
                d51Var.setText(xd6.M0(2131751857, null));
                d51Var.f();
                if (d51Var.getBackground() != null) {
                    Drawable background = d51Var.getBackground();
                    trb trbVar = hp2Var.J0;
                    d51Var.setBackground(background);
                    qsb o = vsb.o(d51Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        psb psbVar = new psb();
                        o.e = psbVar;
                        psbVar.c(i3, i, 3, 0.125f, trbVar);
                        psbVar.g = vsb.t(background);
                    }
                }
                d51Var.setOnClickListener(new View.OnClickListener(this) { // from class: gp2
                    public final /* synthetic */ ap2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b4;
                        ap2 ap2Var = this.b;
                        switch (b6) {
                            case 0:
                                ap2Var.n.G1.f(false, true);
                                break;
                            default:
                                ap2Var.n.G1.f(true, true);
                                break;
                        }
                    }
                });
                i2.addView(d51Var, rwe.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                d51 d51Var2 = new d51(hp2Var.J0, context, true);
                d51Var2.setText(xd6.M0(2131751859, null));
                d51Var2.f();
                d51Var2.setOnClickListener(new View.OnClickListener(this) { // from class: gp2
                    public final /* synthetic */ ap2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        ap2 ap2Var = this.b;
                        switch (b6) {
                            case 0:
                                ap2Var.n.G1.f(false, true);
                                break;
                            default:
                                ap2Var.n.G1.f(true, true);
                                break;
                        }
                    }
                });
                i2.addView(d51Var2, rwe.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(i2, rwe.f(-2.0f, -1, 80, 0, 0, 0, hl.n));
                a();
                break;
            default:
                this.n = hp2Var;
                hl.C2(this.b);
                odc odcVar3 = new odc(context, hp2Var.a, 0, false, new vo2(hp2Var, b2), new wo2(hp2Var, (byte) 2), null, hp2Var.J0);
                this.d = odcVar3;
                odcVar3.u1();
                odc odcVar4 = this.d;
                odcVar4.g3.r = false;
                odcVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, hl.M(60.0f) + hl.n);
                this.c.addView(hp2Var.A1, rwe.g());
                this.c.addView(this.d, 0, rwe.c(-1.0f, -1));
                this.c.addView(hp2Var.C1, rwe.g());
                a aVar3 = new a(context, hp2Var.J0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                vsb.l(this.a, 5, xrb.G6, hp2Var.J0);
                vsb.l(this.a, 3, xrb.z8, hp2Var.J0);
                a aVar4 = this.a;
                boolean z = hp2Var.H1;
                aVar4.setBackButtonImage(z ? R.drawable.ic_ab_close : R.drawable.ic_ab_back);
                vsb.l(this.a, 1, xrb.y8, hp2Var.J0);
                this.a.setTitle(xd6.M0(2131751945, null));
                this.a.getTitleTextView().setTranslationX(-hl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ug2(this, (byte) 4));
                this.c.addView(this.a, rwe.e(-1, 56, 48));
                this.c.addView(hp2Var.y1, rwe.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                r6 t = this.a.t();
                t.setGlassMode(true);
                t.setTranslationX(-hl.M(7.0f));
                t.a(3, R.drawable.outline_header_search);
                d51 d51Var3 = new d51(hp2Var.J0, getContext(), true);
                hp2Var.s1 = d51Var3;
                d51Var3.f();
                hp2Var.s1.setText(xd6.M0(2131747550, null));
                hp2Var.s1.setOnClickListener(new t81(this, (byte) 19));
                if (z) {
                    hp2Var.s1.setVisibility(8);
                }
                this.c.addView(hp2Var.s1, rwe.f(48.0f, -1, 80, hl.M(12.0f), 0, hl.M(12.0f), hl.M(12.0f) + hl.n));
                a();
                break;
        }
    }

    @Override // fp2
    public final float b() {
        switch (this.h) {
            case 0:
                return ope.a(this.n.m1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override // fp2
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.y1.setTranslationY(Math.max(hl.M(8.0f) + hl.m, b() + hl.M(4.0f)));
                break;
            default:
                super.c();
                break;
        }
    }
}
