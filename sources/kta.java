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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kta extends dz0 implements ax7 {
    public final le8 k1;
    public final n82 l1;
    public final Drawable m1;
    public TextView n1;
    public int o1;
    public boolean p1;
    public final jta q1;
    public int r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kta(Context context, jta jtaVar, ule uleVar) {
        super(1, uleVar, context, false);
        final byte b = 1;
        final byte b2 = 0;
        ex7.e().b(this, ex7.M4);
        this.q1 = jtaVar;
        D();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.m1 = mutate;
        int i = yle.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(yle.u0(i, this.K0), PorterDuff.Mode.MULTIPLY));
        tx5 tx5Var = new tx5((byte) 28, context, this);
        this.b = tx5Var;
        tx5Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        le8 le8Var = new le8((byte) 6, context, this);
        this.k1 = le8Var;
        getContext();
        le8Var.setLayoutManager(new xb6(1, false));
        n82 n82Var = new n82(this, context, (byte) 24);
        this.l1 = n82Var;
        le8Var.setAdapter(n82Var);
        le8Var.setVerticalScrollBarEnabled(false);
        le8Var.setClipToPadding(false);
        le8Var.setEnabled(true);
        ane.l(le8Var, 21, yle.u5, uleVar);
        le8Var.setOnScrollListener(new xd7(this, (byte) 29));
        le8Var.setOnItemClickListener(new c99(this, (byte) 11));
        this.b.addView(le8Var, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.b.addView(view, euh.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        sn8 sn8Var = new sn8(context, b2);
        ane.h(yle.X5, null, sn8Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = yle.Ri;
        ane.X(textView, i3, null);
        textView.setGravity(17);
        qw9 d0 = yle.d0(yle.v0(null, i3, false) & 268435455, 0, -1);
        wme g = ane.g(i3, 15);
        textView.setBackground(d0);
        ane.j(textView, d0, null, g, null);
        textView.setPadding(nm.M(33.0f), 0, nm.M(33.0f), 0);
        textView.setText(fj6.M0(2131752532, null).toUpperCase());
        textView.setTypeface(nm.o());
        sn8Var.addView(textView, euh.e(-2, -1, 51));
        LinearLayout j = y69.j(context, 0);
        qw9 d02 = yle.d0(yle.v0(null, i3, false) & 268435455, 0, -1);
        wme g2 = ane.g(i3, 15);
        j.setBackground(d02);
        ane.j(j, d02, null, g2, null);
        j.setPadding(nm.M(33.0f), 0, nm.M(33.0f), 0);
        sn8Var.addView(j, euh.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        nu8.w(textView2, 1, 13.0f);
        ane.X(textView2, yle.Ui, null);
        textView2.setGravity(17);
        int M = nm.M(11.0f);
        int i4 = yle.Ti;
        ShapeDrawable Z = yle.Z(M, yle.v0(null, i4, false));
        wme M2 = ane.M(i4);
        textView2.setBackground(Z);
        ane.j(textView2, Z, M2, null, null);
        textView2.setMinWidth(nm.M(23.0f));
        textView2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), nm.M(1.0f));
        TextView l = y69.l(j, textView2, euh.t(-2, 23, 16, 0, 0, 10, 0), context);
        l.setTextSize(1, 14.0f);
        ane.X(l, i3, null);
        l.setGravity(17);
        l.setCompoundDrawablePadding(nm.M(8.0f));
        l.setText(fj6.M0(2131745163, null).toUpperCase());
        l.setTypeface(nm.o());
        j.addView(l, euh.r(-2, -2, 16));
        ane.h(i, uleVar, sn8Var);
        this.b.addView(sn8Var, euh.e(-1, 48, 83));
        textView.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        ane.X(textView, yle.k7, uleVar);
        textView.setText(fj6.M0(2131744260, null));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: ita
            public final /* synthetic */ kta b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                kta ktaVar = this.b;
                switch (b3) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new qk6(zk6.f(i5), (byte) 5));
                        }
                        ktaVar.dismiss();
                        break;
                    default:
                        ktaVar.dismiss();
                        break;
                }
            }
        });
        ane.X(l, yle.h5, uleVar);
        l.setText(fj6.M0(2131751964, null).toUpperCase());
        j.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        j.setOnClickListener(new View.OnClickListener(this) { // from class: ita
            public final /* synthetic */ kta b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                kta ktaVar = this.b;
                switch (b3) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new qk6(zk6.f(i5), (byte) 5));
                        }
                        ktaVar.dismiss();
                        break;
                    default:
                        ktaVar.dismiss();
                        break;
                }
            }
        });
        textView2.setVisibility(8);
        n82Var.f();
    }

    public static yk6 z0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = zk6.f(i2).M;
            if (i < arrayList.size()) {
                return (yk6) arrayList.get(i);
            }
            i -= arrayList.size();
        }
        return null;
    }

    public final void A0() {
        le8 le8Var = this.k1;
        if (le8Var.getChildCount() <= 0) {
            int paddingTop = le8Var.getPaddingTop();
            this.o1 = paddingTop;
            le8Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = le8Var.getChildAt(0);
        mg9 mg9Var = (mg9) le8Var.J(childAt);
        int top = childAt.getTop() - nm.M(8.0f);
        if (top > 0 && mg9Var != null && mg9Var.b() == 0) {
            i = top;
        }
        if (this.o1 != i) {
            this.o1 = i;
            le8Var.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.M4) {
            if (zk6.g() == 0) {
                dismiss();
            } else {
                this.l1.f();
            }
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        ex7.e().n(this, ex7.M4);
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            int u0 = yle.u0(yle.b5, this.K0);
            Drawable drawable = this.m1;
            if (drawable == null || u0 == this.r1) {
                return;
            }
            this.r1 = u0;
            drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // dz0
    public final boolean z() {
        return false;
    }
}
