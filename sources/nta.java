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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nta extends vy0 implements nv7 {
    public final wc9 h1;
    public final t82 i1;
    public final Drawable j1;
    public TextView k1;
    public int l1;
    public boolean m1;
    public final mta n1;
    public int o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nta(Context context, mta mtaVar, yxb yxbVar) {
        super(1, yxbVar, context, false);
        final byte b = 1;
        final byte b2 = 0;
        rv7.e().b(this, rv7.I4);
        this.n1 = mtaVar;
        G();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.j1 = mutate;
        int i = cyb.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(cyb.u0(i, this.H0), PorterDuff.Mode.MULTIPLY));
        s86 s86Var = new s86((byte) 24, context, this);
        this.b = s86Var;
        s86Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        wc9 wc9Var = new wc9((byte) 5, context, this);
        this.h1 = wc9Var;
        getContext();
        wc9Var.setLayoutManager(new nb6(1, false));
        t82 t82Var = new t82(this, context, (byte) 14);
        this.i1 = t82Var;
        wc9Var.setAdapter(t82Var);
        wc9Var.setVerticalScrollBarEnabled(false);
        wc9Var.setClipToPadding(false);
        wc9Var.setEnabled(true);
        ezb.l(wc9Var, 21, cyb.u5, yxbVar);
        wc9Var.setOnScrollListener(new zo7(this, (byte) 25));
        wc9Var.setOnItemClickListener(new gc9(this, (byte) 10));
        this.b.addView(wc9Var, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.b.addView(view, h3f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        ezb.h(cyb.X5, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = cyb.Ri;
        ezb.X(textView, i3, null);
        textView.setGravity(17);
        wv9 c0 = cyb.c0(cyb.v0(null, i3, false) & 268435455, 0, -1);
        azb g = ezb.g(i3, 15);
        textView.setBackground(c0);
        ezb.j(textView, c0, null, g, null);
        textView.setPadding(bm.M(33.0f), 0, bm.M(33.0f), 0);
        textView.setText(hi6.M0(2131752564, null).toUpperCase());
        textView.setTypeface(bm.o());
        b6Var.addView(textView, h3f.e(-2, -1, 51));
        LinearLayout i4 = ps9.i(context, 0);
        wv9 c02 = cyb.c0(cyb.v0(null, i3, false) & 268435455, 0, -1);
        azb g2 = ezb.g(i3, 15);
        i4.setBackground(c02);
        ezb.j(i4, c02, null, g2, null);
        i4.setPadding(bm.M(33.0f), 0, bm.M(33.0f), 0);
        b6Var.addView(i4, h3f.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        ct8.w(textView2, 1, 13.0f);
        ezb.X(textView2, cyb.Ui, null);
        textView2.setGravity(17);
        int M = bm.M(11.0f);
        int i5 = cyb.Ti;
        ShapeDrawable Y = cyb.Y(M, cyb.v0(null, i5, false));
        azb M2 = ezb.M(i5);
        textView2.setBackground(Y);
        ezb.j(textView2, Y, M2, null, null);
        textView2.setMinWidth(bm.M(23.0f));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(1.0f));
        TextView m = ct8.m(i4, textView2, h3f.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        ezb.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(bm.M(8.0f));
        m.setText(hi6.M0(2131745274, null).toUpperCase());
        m.setTypeface(bm.o());
        i4.addView(m, h3f.r(-2, -2, 16));
        ezb.h(i, yxbVar, b6Var);
        this.b.addView(b6Var, h3f.e(-1, 48, 83));
        textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        ezb.X(textView, cyb.k7, yxbVar);
        textView.setText(hi6.M0(2131744400, null));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: lta
            public final /* synthetic */ nta b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                nta ntaVar = this.b;
                switch (b3) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new sj6(bk6.f(i6), (byte) 5));
                        }
                        ntaVar.dismiss();
                        break;
                    default:
                        ntaVar.dismiss();
                        break;
                }
            }
        });
        ezb.X(m, cyb.h5, yxbVar);
        m.setText(hi6.M0(2131752000, null).toUpperCase());
        i4.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        i4.setOnClickListener(new View.OnClickListener(this) { // from class: lta
            public final /* synthetic */ nta b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                nta ntaVar = this.b;
                switch (b3) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new sj6(bk6.f(i6), (byte) 5));
                        }
                        ntaVar.dismiss();
                        break;
                    default:
                        ntaVar.dismiss();
                        break;
                }
            }
        });
        textView2.setVisibility(8);
        t82Var.f();
    }

    public static ak6 y0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = bk6.f(i2).J;
            if (i < arrayList.size()) {
                return (ak6) arrayList.get(i);
            }
            i -= arrayList.size();
        }
        return null;
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.I4) {
            if (bk6.g() == 0) {
                dismiss();
            } else {
                this.i1.f();
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        rv7.e().n(this, rv7.I4);
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            int u0 = cyb.u0(cyb.b5, this.H0);
            Drawable drawable = this.j1;
            if (drawable == null || u0 == this.o1) {
                return;
            }
            this.o1 = u0;
            drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void z0() {
        wc9 wc9Var = this.h1;
        if (wc9Var.getChildCount() <= 0) {
            int paddingTop = wc9Var.getPaddingTop();
            this.l1 = paddingTop;
            wc9Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = wc9Var.getChildAt(0);
        nf9 nf9Var = (nf9) wc9Var.I(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && nf9Var != null && nf9Var.b() == 0) {
            i = top;
        }
        if (this.l1 != i) {
            this.l1 = i;
            wc9Var.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }
}
