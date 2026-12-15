// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class cr2 extends gr2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ir2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr2(ir2 ir2Var, Context context, byte b) {
        super(ir2Var, context);
        this.h = b;
        byte b2 = 2;
        byte b3 = 3;
        byte b4 = 5;
        final byte b5 = 0;
        switch (b) {
            case 1:
                this.n = ir2Var;
                super(ir2Var, context);
                yjc yjcVar = new yjc(context, ir2Var.a, 0, false, new wq2(ir2Var, b4), new xq2(ir2Var, b4), null, ir2Var.H0);
                this.d = yjcVar;
                yjcVar.y1();
                yjc yjcVar2 = this.d;
                yjcVar2.h3.r = false;
                yjcVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, bm.M(60.0f) + bm.n);
                this.d.k(new br2(this, b2));
                this.c.addView(this.d, 0, j3f.c(-1.0f, -1));
                a aVar = new a(context, ir2Var.H0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i = eyb.A6;
                gzb.l(aVar2, 5, i, ir2Var.H0);
                gzb.l(this.a, 3, eyb.t8, ir2Var.H0);
                this.a.setBackButtonImage(R.drawable.ic_ab_back);
                gzb.l(this.a, 1, eyb.s8, ir2Var.H0);
                this.a.setTitle(ii6.M0(2131751845, null));
                this.a.getTitleTextView().setTranslationX(-bm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ui2(this, (byte) 6));
                this.c.addView(this.a, j3f.e(-1, 56, 48));
                LinearLayout i2 = qs9.i(context, 0);
                i2.setPadding(bm.M(7.0f), 0, bm.M(7.0f), bm.M(12.0f));
                o61 o61Var = new o61(ir2Var.H0, context, true);
                o61Var.e();
                int i3 = eyb.X5;
                o61Var.setColor(hp2.f(0.125f, eyb.u0(i3, ir2Var.H0), eyb.u0(i, ir2Var.H0)));
                o61Var.setText(ii6.M0(2131751859, null));
                o61Var.f();
                if (o61Var.getBackground() != null) {
                    Drawable background = o61Var.getBackground();
                    ayb aybVar = ir2Var.H0;
                    o61Var.setBackground(background);
                    bzb o = gzb.o(o61Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        azb azbVar = new azb();
                        o.e = azbVar;
                        azbVar.c(i3, i, 3, 0.125f, aybVar);
                        azbVar.g = gzb.t(background);
                    }
                }
                o61Var.setOnClickListener(new View.OnClickListener(this) { // from class: hr2
                    public final /* synthetic */ cr2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        cr2 cr2Var = this.b;
                        switch (b6) {
                            case 0:
                                cr2Var.n.C1.f(false, true);
                                break;
                            default:
                                cr2Var.n.C1.f(true, true);
                                break;
                        }
                    }
                });
                i2.addView(o61Var, j3f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                final byte b6 = 1;
                o61 o61Var2 = new o61(ir2Var.H0, context, true);
                o61Var2.setText(ii6.M0(2131751861, null));
                o61Var2.f();
                o61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: hr2
                    public final /* synthetic */ cr2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b6;
                        cr2 cr2Var = this.b;
                        switch (b62) {
                            case 0:
                                cr2Var.n.C1.f(false, true);
                                break;
                            default:
                                cr2Var.n.C1.f(true, true);
                                break;
                        }
                    }
                });
                i2.addView(o61Var2, j3f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(i2, j3f.f(-2.0f, -1, 80, 0, 0, 0, bm.n));
                a();
                break;
            default:
                this.n = ir2Var;
                bm.E2(this.b);
                yjc yjcVar3 = new yjc(context, ir2Var.a, 0, false, new wq2(ir2Var, b3), new xq2(ir2Var, b2), null, ir2Var.H0);
                this.d = yjcVar3;
                yjcVar3.y1();
                yjc yjcVar4 = this.d;
                yjcVar4.h3.r = false;
                yjcVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, bm.M(60.0f) + bm.n);
                this.c.addView(ir2Var.w1, j3f.g());
                this.c.addView(this.d, 0, j3f.c(-1.0f, -1));
                this.c.addView(ir2Var.y1, j3f.g());
                a aVar3 = new a(context, ir2Var.H0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                gzb.l(this.a, 5, eyb.A6, ir2Var.H0);
                gzb.l(this.a, 3, eyb.t8, ir2Var.H0);
                a aVar4 = this.a;
                boolean z = ir2Var.D1;
                aVar4.setBackButtonImage(z ? R.drawable.ic_ab_close : R.drawable.ic_ab_back);
                gzb.l(this.a, 1, eyb.s8, ir2Var.H0);
                this.a.setTitle(ii6.M0(2131751947, null));
                this.a.getTitleTextView().setTranslationX(-bm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ui2(this, (byte) 4));
                this.c.addView(this.a, j3f.e(-1, 56, 48));
                this.c.addView(ir2Var.u1, j3f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                s6 x = this.a.x();
                x.setGlassMode(true);
                x.setTranslationX(-bm.M(7.0f));
                x.a(3, R.drawable.outline_header_search);
                o61 o61Var3 = new o61(ir2Var.H0, getContext(), true);
                ir2Var.o1 = o61Var3;
                o61Var3.f();
                ir2Var.o1.setText(ii6.M0(2131747473, null));
                ir2Var.o1.setOnClickListener(new x81(this, (byte) 20));
                if (z) {
                    ir2Var.o1.setVisibility(8);
                }
                this.c.addView(ir2Var.o1, j3f.f(48.0f, -1, 80, bm.M(12.0f), 0, bm.M(12.0f), bm.M(12.0f) + bm.n));
                a();
                break;
        }
    }

    @Override // gr2
    public final float b() {
        switch (this.h) {
            case 0:
                return iwe.a(this.n.i1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override // gr2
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
