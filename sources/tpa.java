// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class tpa extends ky0 implements as7 {
    public final s1a h1;
    public final p30 i1;
    public final Drawable j1;
    public TextView k1;
    public int l1;
    public boolean m1;
    public final spa n1;
    public int o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tpa(Context context, spa spaVar, stb stbVar) {
        super(1, stbVar, context, false);
        final byte b = 1;
        final byte b2 = 0;
        es7.e().b(this, es7.G4);
        this.n1 = spaVar;
        F();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.j1 = mutate;
        int i = xtb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(xtb.v0(i, this.H0), PorterDuff.Mode.MULTIPLY));
        a66 a66Var = new a66((byte) 24, context, this);
        this.b = a66Var;
        a66Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        s1a s1aVar = new s1a((byte) 3, context, this);
        this.h1 = s1aVar;
        getContext();
        s1aVar.setLayoutManager(new v86(1, false));
        p30 p30Var = new p30(this, context, (byte) 15);
        this.i1 = p30Var;
        s1aVar.setAdapter(p30Var);
        s1aVar.setVerticalScrollBarEnabled(false);
        s1aVar.setClipToPadding(false);
        s1aVar.setEnabled(true);
        vub.l(s1aVar, 21, xtb.A5, stbVar);
        s1aVar.setOnScrollListener(new mu7(this, (byte) 23));
        s1aVar.setOnItemClickListener(new d99(this, (byte) 9));
        this.b.addView(s1aVar, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.b.addView(view, tye.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        vub.h(xtb.d6, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = xtb.Zi;
        vub.X(textView, i3, null);
        textView.setGravity(17);
        eg0 f0 = xtb.f0(xtb.w0(null, i3, false) & 268435455, 0, -1);
        rub g = vub.g(i3, 15);
        textView.setBackground(f0);
        vub.j(textView, f0, null, g, null);
        textView.setPadding(ol.M(33.0f), 0, ol.M(33.0f), 0);
        textView.setText(pf6.M0(2131752562, null).toUpperCase());
        textView.setTypeface(ol.o());
        b6Var.addView(textView, tye.e(-2, -1, 51));
        LinearLayout j = dn9.j(context, 0);
        eg0 f02 = xtb.f0(xtb.w0(null, i3, false) & 268435455, 0, -1);
        rub g2 = vub.g(i3, 15);
        j.setBackground(f02);
        vub.j(j, f02, null, g2, null);
        j.setPadding(ol.M(33.0f), 0, ol.M(33.0f), 0);
        b6Var.addView(j, tye.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        op8.v(textView2, 1, 13.0f);
        vub.X(textView2, xtb.cj, null);
        textView2.setGravity(17);
        int M = ol.M(11.0f);
        int i4 = xtb.bj;
        ShapeDrawable b0 = xtb.b0(M, xtb.w0(null, i4, false));
        rub M2 = vub.M(i4);
        textView2.setBackground(b0);
        vub.j(textView2, b0, M2, null, null);
        textView2.setMinWidth(ol.M(23.0f));
        textView2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), ol.M(1.0f));
        TextView m = op8.m(j, textView2, tye.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        vub.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(ol.M(8.0f));
        m.setText(pf6.M0(2131745355, null).toUpperCase());
        m.setTypeface(ol.o());
        j.addView(m, tye.r(-2, -2, 16));
        vub.h(i, stbVar, b6Var);
        this.b.addView(b6Var, tye.e(-1, 48, 83));
        textView.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        vub.X(textView, xtb.q7, stbVar);
        textView.setText(pf6.M0(2131744483, null));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: rpa
            public final /* synthetic */ tpa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                tpa tpaVar = this.b;
                switch (b3) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.c(new ah6(jh6.f(i5), (byte) 5));
                        }
                        tpaVar.dismiss();
                        break;
                    default:
                        tpaVar.dismiss();
                        break;
                }
            }
        });
        vub.X(m, xtb.n5, stbVar);
        m.setText(pf6.M0(2131751998, null).toUpperCase());
        j.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        j.setOnClickListener(new View.OnClickListener(this) { // from class: rpa
            public final /* synthetic */ tpa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                tpa tpaVar = this.b;
                switch (b3) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.c(new ah6(jh6.f(i5), (byte) 5));
                        }
                        tpaVar.dismiss();
                        break;
                    default:
                        tpaVar.dismiss();
                        break;
                }
            }
        });
        textView2.setVisibility(8);
        p30Var.f();
    }

    public static ih6 y0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = jh6.f(i2).J;
            if (i < arrayList.size()) {
                return (ih6) arrayList.get(i);
            }
            i -= arrayList.size();
        }
        return null;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.G4) {
            if (jh6.g() == 0) {
                dismiss();
            } else {
                this.i1.f();
            }
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        es7.e().n(this, es7.G4);
    }

    @Override // ky0
    public final void l0() {
        try {
            super.l0();
            int v0 = xtb.v0(xtb.h5, this.H0);
            Drawable drawable = this.j1;
            if (drawable == null || v0 == this.o1) {
                return;
            }
            this.o1 = v0;
            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ky0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        s1a s1aVar = this.h1;
        if (s1aVar.getChildCount() <= 0) {
            int paddingTop = s1aVar.getPaddingTop();
            this.l1 = paddingTop;
            s1aVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = s1aVar.getChildAt(0);
        wb9 wb9Var = (wb9) s1aVar.H(childAt);
        int top = childAt.getTop() - ol.M(8.0f);
        if (top > 0 && wb9Var != null && wb9Var.b() == 0) {
            i = top;
        }
        if (this.l1 != i) {
            this.l1 = i;
            s1aVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }
}
