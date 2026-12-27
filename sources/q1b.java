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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q1b extends d01 implements m28 {
    public final uca k1;
    public final la2 l1;
    public final Drawable m1;
    public TextView n1;
    public int o1;
    public boolean p1;
    public final p1b q1;
    public int r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1b(Context context, p1b p1bVar, bqd bqdVar) {
        super(1, bqdVar, context, false);
        final byte b = 1;
        final byte b2 = 0;
        q28.e().b(this, q28.M4);
        this.q1 = p1bVar;
        D();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.m1 = mutate;
        int i = fqd.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(fqd.u0(i, this.K0), PorterDuff.Mode.MULTIPLY));
        ye6 ye6Var = new ye6((byte) 24, context, this);
        this.b = ye6Var;
        ye6Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        uca ucaVar = new uca((byte) 4, context, this);
        this.k1 = ucaVar;
        getContext();
        ucaVar.setLayoutManager(new vh6(1, false));
        la2 la2Var = new la2(this, context, (byte) 14);
        this.l1 = la2Var;
        ucaVar.setAdapter(la2Var);
        ucaVar.setVerticalScrollBarEnabled(false);
        ucaVar.setClipToPadding(false);
        ucaVar.setEnabled(true);
        hrd.l(ucaVar, 21, fqd.u5, bqdVar);
        ucaVar.setOnScrollListener(new nj7(this, (byte) 26));
        ucaVar.setOnItemClickListener(new if9(this, (byte) 11));
        this.b.addView(ucaVar, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.b.addView(view, hyg.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 27);
        hrd.h(fqd.X5, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = fqd.Ri;
        hrd.X(textView, i3, null);
        textView.setGravity(17);
        f3a d0 = fqd.d0(fqd.v0(null, i3, false) & 268435455, 0, -1);
        drd g = hrd.g(i3, 15);
        textView.setBackground(d0);
        hrd.j(textView, d0, null, g, null);
        textView.setPadding(an.M(33.0f), 0, an.M(33.0f), 0);
        textView.setText(oo6.M0(2131752532, null).toUpperCase());
        textView.setTypeface(an.o());
        b6Var.addView(textView, hyg.e(-2, -1, 51));
        LinearLayout j = dd9.j(context, 0);
        f3a d02 = fqd.d0(fqd.v0(null, i3, false) & 268435455, 0, -1);
        drd g2 = hrd.g(i3, 15);
        j.setBackground(d02);
        hrd.j(j, d02, null, g2, null);
        j.setPadding(an.M(33.0f), 0, an.M(33.0f), 0);
        b6Var.addView(j, hyg.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        g09.w(textView2, 1, 13.0f);
        hrd.X(textView2, fqd.Ui, null);
        textView2.setGravity(17);
        int M = an.M(11.0f);
        int i4 = fqd.Ti;
        ShapeDrawable Z = fqd.Z(M, fqd.v0(null, i4, false));
        drd M2 = hrd.M(i4);
        textView2.setBackground(Z);
        hrd.j(textView2, Z, M2, null, null);
        textView2.setMinWidth(an.M(23.0f));
        textView2.setPadding(an.M(8.0f), 0, an.M(8.0f), an.M(1.0f));
        TextView l = dd9.l(j, textView2, hyg.t(-2, 23, 16, 0, 0, 10, 0), context);
        l.setTextSize(1, 14.0f);
        hrd.X(l, i3, null);
        l.setGravity(17);
        l.setCompoundDrawablePadding(an.M(8.0f));
        l.setText(oo6.M0(2131745196, null).toUpperCase());
        l.setTypeface(an.o());
        j.addView(l, hyg.r(-2, -2, 16));
        hrd.h(i, bqdVar, b6Var);
        this.b.addView(b6Var, hyg.e(-1, 48, 83));
        textView.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        hrd.X(textView, fqd.k7, bqdVar);
        textView.setText(oo6.M0(2131744293, null));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: o1b
            public final /* synthetic */ q1b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                q1b q1bVar = this.b;
                switch (b3) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new aq6(jq6.f(i5), (byte) 5));
                        }
                        q1bVar.dismiss();
                        break;
                    default:
                        q1bVar.dismiss();
                        break;
                }
            }
        });
        hrd.X(l, fqd.h5, bqdVar);
        l.setText(oo6.M0(2131751964, null).toUpperCase());
        j.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        j.setOnClickListener(new View.OnClickListener(this) { // from class: o1b
            public final /* synthetic */ q1b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                q1b q1bVar = this.b;
                switch (b3) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new aq6(jq6.f(i5), (byte) 5));
                        }
                        q1bVar.dismiss();
                        break;
                    default:
                        q1bVar.dismiss();
                        break;
                }
            }
        });
        textView2.setVisibility(8);
        la2Var.f();
    }

    public static iq6 z0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = jq6.f(i2).M;
            if (i < arrayList.size()) {
                return (iq6) arrayList.get(i);
            }
            i -= arrayList.size();
        }
        return null;
    }

    public final void A0() {
        uca ucaVar = this.k1;
        if (ucaVar.getChildCount() <= 0) {
            int paddingTop = ucaVar.getPaddingTop();
            this.o1 = paddingTop;
            ucaVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = ucaVar.getChildAt(0);
        zm9 zm9Var = (zm9) ucaVar.J(childAt);
        int top = childAt.getTop() - an.M(8.0f);
        if (top > 0 && zm9Var != null && zm9Var.b() == 0) {
            i = top;
        }
        if (this.o1 != i) {
            this.o1 = i;
            ucaVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.M4) {
            if (jq6.g() == 0) {
                dismiss();
            } else {
                this.l1.f();
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        q28.e().n(this, q28.M4);
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            int u0 = fqd.u0(fqd.b5, this.K0);
            Drawable drawable = this.m1;
            if (drawable == null || u0 == this.r1) {
                return;
            }
            this.r1 = u0;
            drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // d01
    public final boolean z() {
        return false;
    }
}
