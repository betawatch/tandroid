// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ht8 extends FrameLayout implements xue {
    public final ave a;
    public final TextView b;
    public final pi2 c;
    public final fg3 d;
    public boolean e;
    public final un f;
    public final ec6 h;
    public boolean n;

    public ht8(qt8 qt8Var, e eVar) {
        super(eVar.getContext());
        q33 q33Var = q33.h;
        this.f = new un(320L, q33Var);
        this.n = false;
        Context context = eVar.getContext();
        ave resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout j = s98.j(context, 0);
        addView(j, f2i.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(md6.M0(2131746216, null));
        j.addView(textView, f2i.r(-2, -2, 51));
        pi2 pi2Var = new pi2(context);
        this.c = pi2Var;
        pi2Var.getDrawable().r(true, true);
        pi2Var.b(0.3f, 165L, q33Var);
        pi2Var.setTypeface(pm.o());
        pi2Var.setTextSize(pm.M(11.0f));
        pi2Var.setPadding(pm.M(4.33f), 0, pm.M(4.33f), 0);
        pi2Var.setGravity(3);
        j.addView(pi2Var, f2i.t(-1, 17, 51, 4, 1, 4, 0));
        fg3 fg3Var = new fg3(null, context, true, yhf.w0, resourceProvider);
        this.d = fg3Var;
        fg3Var.setBackgroundColor(0);
        fg3Var.setDialogCellDelegate(new ku8(this, eVar, context));
        fg3Var.K = (byte) 15;
        fg3Var.L = (byte) 83;
        addView(fg3Var, f2i.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        ec6 ec6Var = new ec6();
        this.h = ec6Var;
        int i = eve.c6;
        ec6Var.f(eve.q1(1.25f, eve.u0(i, resourceProvider)), eve.q1(0.8f, eve.u0(i, resourceProvider)));
        ec6Var.j(8.0f);
    }

    public final void a(jlb jlbVar, ArrayList arrayList) {
        String S;
        boolean z = this.n;
        boolean z2 = jlbVar == null || jlbVar.participants_count > 0;
        pi2 pi2Var = this.c;
        pi2Var.a();
        pi2Var.setPivotX(0.0f);
        if (z) {
            pi2Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(q33.h).start();
        } else {
            pi2Var.setAlpha(z2 ? 1.0f : 0.0f);
            pi2Var.setScaleX(z2 ? 1.0f : 0.0f);
            pi2Var.setScaleY(z2 ? 1.0f : 0.0f);
        }
        if (jlbVar != null) {
            int[] iArr = new int[1];
            boolean E1 = pm.E1();
            int i = jlbVar.participants_count;
            if (E1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = md6.S(iArr, i);
            }
            pi2Var.c(md6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            boolean z3 = arrayList == null || arrayList.isEmpty();
            this.e = z3;
            fg3 fg3Var = this.d;
            if (z3) {
                fg3Var.Z(-jlbVar.id, null, 0, false, z);
            } else {
                n57 n57Var = (n57) b50.g(1, arrayList);
                long j = -jlbVar.id;
                int i2 = n57Var.k.date;
                if (fg3Var.K0 != j) {
                    fg3Var.B4 = -1;
                }
                fg3Var.K0 = j;
                fg3Var.F4 = System.currentTimeMillis();
                fg3Var.i1 = n57Var;
                fg3Var.y2 = false;
                fg3Var.Q0 = false;
                fg3Var.U0 = i2;
                int i3 = n57Var.k.edit_date;
                fg3Var.V0 = 0;
                fg3Var.W0 = false;
                fg3Var.o1 = n57Var.j1();
                fg3Var.X0 = 0;
                fg3Var.Y0 = 0;
                fg3Var.Z0 = 0;
                fg3Var.a1 = n57Var.T4();
                fg3Var.j1 = arrayList;
                n57 n57Var2 = fg3Var.i1;
                if (n57Var2 != null) {
                    fg3Var.b1 = n57Var2.k.send_state;
                }
                fg3Var.h0(0, z);
            }
        }
        if (!z) {
            this.f.g(this.e, true);
        }
        invalidate();
        this.n = true;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.F6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float e = this.f.e(this.e);
        if (e > 0.0f) {
            ec6 ec6Var = this.h;
            ec6Var.setAlpha((int) (e * 255.0f));
            RectF rectF = pm.P;
            fg3 fg3Var = this.d;
            rectF.set(fg3Var.getX() + pm.M(fg3Var.L + 6), fg3Var.getY() + pm.M(38.0f), (getWidth() * 0.5f) + fg3Var.getX() + pm.M(fg3Var.L + 6), fg3Var.getY() + pm.M(46.33f));
            ec6Var.e(rectF);
            ec6Var.draw(canvas);
            rectF.set(fg3Var.getX() + pm.M(fg3Var.L + 6), fg3Var.getY() + pm.M(56.0f), (getWidth() * 0.36f) + fg3Var.getX() + pm.M(fg3Var.L + 6), fg3Var.getY() + pm.M(64.33f));
            ec6Var.e(rectF);
            ec6Var.draw(canvas);
            rectF.set(((fg3Var.getX() + fg3Var.getWidth()) - pm.M(16.0f)) - pm.M(43.0f), fg3Var.getY() + pm.M(12.0f), (fg3Var.getX() + fg3Var.getWidth()) - pm.M(16.0f), fg3Var.getY() + pm.M(20.33f));
            ec6Var.e(rectF);
            ec6Var.draw(canvas);
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(102.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        int u0 = eve.u0(eve.F6, this.a);
        RectF rectF = ProfileActivity.o7;
        pi2 pi2Var = this.c;
        pi2Var.setTextColor(u0);
        pi2Var.setBackground(eve.a0(pm.M(9.0f), pm.M(9.0f), eve.q1(0.1f, u0)));
        this.b.setTextColor(u0);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.h == drawable || super.verifyDrawable(drawable);
    }
}
