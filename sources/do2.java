// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class do2 extends ho2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ jo2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public do2(jo2 jo2Var, Context context, byte b) {
        super(jo2Var, context);
        this.h = b;
        byte b2 = 5;
        final byte b3 = 0;
        byte b4 = 3;
        switch (b) {
            case 1:
                this.n = jo2Var;
                super(jo2Var, context);
                ogf ogfVar = new ogf(context, jo2Var.a, 0, false, new yn2(jo2Var, b2), new zn2(jo2Var, b2), null, jo2Var.K0);
                this.d = ogfVar;
                ogfVar.z1();
                ogf ogfVar2 = this.d;
                ogfVar2.j3.r = false;
                ogfVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, pm.M(60.0f) + pm.n);
                this.d.l(new un2(this, b4));
                this.c.addView(this.d, 0, f2i.c(-1.0f, -1));
                a aVar = new a(context, jo2Var.K0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i = eve.A6;
                fwe.l(aVar2, 5, i, jo2Var.K0);
                fwe.l(this.a, 3, eve.t8, jo2Var.K0);
                this.a.setBackButtonImage(R.drawable.ic_ab_back);
                fwe.l(this.a, 1, eve.s8, jo2Var.K0);
                this.a.setTitle(md6.M0(2131751809, null));
                this.a.getTitleTextView().setTranslationX(-pm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new yf2(this, (byte) 6));
                this.c.addView(this.a, f2i.e(-1, 56, 48));
                LinearLayout j = s98.j(context, 0);
                j.setPadding(pm.M(7.0f), 0, pm.M(7.0f), pm.M(12.0f));
                e61 e61Var = new e61(jo2Var.K0, context, true);
                e61Var.e();
                int i2 = eve.X5;
                e61Var.setColor(im2.f(0.125f, eve.u0(i2, jo2Var.K0), eve.u0(i, jo2Var.K0)));
                e61Var.setText(md6.M0(2131751823, null));
                e61Var.f();
                if (e61Var.getBackground() != null) {
                    Drawable background = e61Var.getBackground();
                    ave aveVar = jo2Var.K0;
                    e61Var.setBackground(background);
                    awe o = fwe.o(e61Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        zve zveVar = new zve();
                        o.e = zveVar;
                        zveVar.c(i2, i, 3, 0.125f, aveVar);
                        zveVar.g = fwe.t(background);
                    }
                }
                e61Var.setOnClickListener(new View.OnClickListener(this) { // from class: io2
                    public final /* synthetic */ do2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b5 = b3;
                        do2 do2Var = this.b;
                        switch (b5) {
                            case 0:
                                do2Var.n.F1.f(false, true);
                                break;
                            default:
                                do2Var.n.F1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(e61Var, f2i.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                final byte b5 = 1;
                e61 e61Var2 = new e61(jo2Var.K0, context, true);
                e61Var2.setText(md6.M0(2131751825, null));
                e61Var2.f();
                e61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: io2
                    public final /* synthetic */ do2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b5;
                        do2 do2Var = this.b;
                        switch (b52) {
                            case 0:
                                do2Var.n.F1.f(false, true);
                                break;
                            default:
                                do2Var.n.F1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(e61Var2, f2i.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(j, f2i.f(-2.0f, -1, 80, 0, 0, 0, pm.n));
                a();
                break;
            default:
                this.n = jo2Var;
                pm.F2(this.b);
                ogf ogfVar3 = new ogf(context, jo2Var.a, 0, false, new yn2(jo2Var, b4), new zn2(jo2Var, (byte) 2), null, jo2Var.K0);
                this.d = ogfVar3;
                ogfVar3.z1();
                ogf ogfVar4 = this.d;
                ogfVar4.j3.r = false;
                ogfVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, pm.M(60.0f) + pm.n);
                this.c.addView(jo2Var.z1, f2i.g());
                this.c.addView(this.d, 0, f2i.c(-1.0f, -1));
                this.c.addView(jo2Var.B1, f2i.g());
                a aVar3 = new a(context, jo2Var.K0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                fwe.l(this.a, 5, eve.A6, jo2Var.K0);
                fwe.l(this.a, 3, eve.t8, jo2Var.K0);
                a aVar4 = this.a;
                boolean z = jo2Var.G1;
                aVar4.setBackButtonImage(z ? R.drawable.ic_ab_close : R.drawable.ic_ab_back);
                fwe.l(this.a, 1, eve.s8, jo2Var.K0);
                this.a.setTitle(md6.M0(2131751911, null));
                this.a.getTitleTextView().setTranslationX(-pm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new yf2(this, (byte) 4));
                this.c.addView(this.a, f2i.e(-1, 56, 48));
                this.c.addView(jo2Var.x1, f2i.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                t6 y = this.a.y();
                y.setGlassMode(true);
                y.setTranslationX(-pm.M(7.0f));
                y.a(3, R.drawable.outline_header_search);
                e61 e61Var3 = new e61(jo2Var.K0, getContext(), true);
                jo2Var.r1 = e61Var3;
                e61Var3.f();
                jo2Var.r1.setText(md6.M0(2131747363, null));
                jo2Var.r1.setOnClickListener(new x71(this, (byte) 21));
                if (z) {
                    jo2Var.r1.setVisibility(8);
                }
                this.c.addView(jo2Var.r1, f2i.f(48.0f, -1, 80, pm.M(12.0f), 0, pm.M(12.0f), pm.M(12.0f) + pm.n));
                a();
                break;
        }
    }

    @Override // ho2
    public final float b() {
        switch (this.h) {
            case 0:
                return twh.a(this.n.l1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override // ho2
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.x1.setTranslationY(Math.max(pm.M(8.0f) + pm.m, b() + pm.M(4.0f)));
                break;
            default:
                super.c();
                break;
        }
    }
}
