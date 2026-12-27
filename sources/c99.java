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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class c99 extends FrameLayout implements ypd {
    public final bqd a;
    public final TextView b;
    public final ln2 c;
    public final ul3 d;
    public boolean e;
    public final go f;
    public final un6 h;
    public boolean n;

    public c99(e eVar) {
        super(eVar.getContext());
        c93 c93Var = c93.h;
        this.f = new go(320L, c93Var);
        this.n = false;
        Context context = eVar.getContext();
        bqd resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout j = dd9.j(context, 0);
        addView(j, hyg.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(an.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(oo6.M0(2131746249, null));
        j.addView(textView, hyg.r(-2, -2, 51));
        ln2 ln2Var = new ln2(context);
        this.c = ln2Var;
        ln2Var.getDrawable().r(true, true);
        ln2Var.b(0.3f, 165L, c93Var);
        ln2Var.setTypeface(an.o());
        ln2Var.setTextSize(an.M(11.0f));
        ln2Var.setPadding(an.M(4.33f), 0, an.M(4.33f), 0);
        ln2Var.setGravity(3);
        j.addView(ln2Var, hyg.t(-1, 17, 51, 4, 1, 4, 0));
        ul3 ul3Var = new ul3(null, context, true, aee.w0, resourceProvider);
        this.d = ul3Var;
        ul3Var.setBackgroundColor(0);
        ul3Var.setDialogCellDelegate(new z89((s79) this, eVar, context));
        ul3Var.K = (byte) 15;
        ul3Var.L = (byte) 83;
        addView(ul3Var, hyg.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        un6 un6Var = new un6();
        this.h = un6Var;
        int i = fqd.c6;
        un6Var.g(fqd.q1(1.25f, fqd.u0(i, resourceProvider)), fqd.q1(0.8f, fqd.u0(i, resourceProvider)));
        un6Var.k(8.0f);
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        String S;
        boolean z = this.n;
        boolean z2 = chat == null || chat.participants_count > 0;
        ln2 ln2Var = this.c;
        ln2Var.a();
        ln2Var.setPivotX(0.0f);
        if (z) {
            ln2Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(c93.h).start();
        } else {
            ln2Var.setAlpha(z2 ? 1.0f : 0.0f);
            ln2Var.setScaleX(z2 ? 1.0f : 0.0f);
            ln2Var.setScaleY(z2 ? 1.0f : 0.0f);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean E1 = an.E1();
            int i = chat.participants_count;
            if (E1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = oo6.S(iArr, i);
            }
            ln2Var.c(oo6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            boolean z3 = arrayList == null || arrayList.isEmpty();
            this.e = z3;
            ul3 ul3Var = this.d;
            if (z3) {
                ul3Var.b0(-chat.id, null, 0, false, z);
            } else {
                hh7 hh7Var = (hh7) w50.g(1, arrayList);
                long j = -chat.id;
                int i2 = hh7Var.k.date;
                if (ul3Var.K0 != j) {
                    ul3Var.B4 = -1;
                }
                ul3Var.K0 = j;
                ul3Var.F4 = System.currentTimeMillis();
                ul3Var.i1 = hh7Var;
                ul3Var.y2 = false;
                ul3Var.Q0 = false;
                ul3Var.U0 = i2;
                int i3 = hh7Var.k.edit_date;
                ul3Var.V0 = 0;
                ul3Var.W0 = false;
                ul3Var.o1 = hh7Var.i1();
                ul3Var.X0 = 0;
                ul3Var.Y0 = 0;
                ul3Var.Z0 = 0;
                ul3Var.a1 = hh7Var.R4();
                ul3Var.j1 = arrayList;
                hh7 hh7Var2 = ul3Var.i1;
                if (hh7Var2 != null) {
                    ul3Var.b1 = hh7Var2.k.send_state;
                }
                ul3Var.i0(0, z);
            }
        }
        if (!z) {
            this.f.g(this.e, true);
        }
        invalidate();
        this.n = true;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.F6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float e = this.f.e(this.e);
        if (e > 0.0f) {
            un6 un6Var = this.h;
            un6Var.setAlpha((int) (e * 255.0f));
            RectF rectF = an.P;
            ul3 ul3Var = this.d;
            rectF.set(ul3Var.getX() + an.M(ul3Var.L + 6), ul3Var.getY() + an.M(38.0f), (getWidth() * 0.5f) + ul3Var.getX() + an.M(ul3Var.L + 6), ul3Var.getY() + an.M(46.33f));
            un6Var.f(rectF);
            un6Var.draw(canvas);
            rectF.set(ul3Var.getX() + an.M(ul3Var.L + 6), ul3Var.getY() + an.M(56.0f), (getWidth() * 0.36f) + ul3Var.getX() + an.M(ul3Var.L + 6), ul3Var.getY() + an.M(64.33f));
            un6Var.f(rectF);
            un6Var.draw(canvas);
            rectF.set(((ul3Var.getX() + ul3Var.getWidth()) - an.M(16.0f)) - an.M(43.0f), ul3Var.getY() + an.M(12.0f), (ul3Var.getX() + ul3Var.getWidth()) - an.M(16.0f), ul3Var.getY() + an.M(20.33f));
            un6Var.f(rectF);
            un6Var.draw(canvas);
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(102.0f), TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        int u0 = fqd.u0(fqd.F6, this.a);
        RectF rectF = ProfileActivity.o7;
        ln2 ln2Var = this.c;
        ln2Var.setTextColor(u0);
        ln2Var.setBackground(fqd.a0(an.M(9.0f), an.M(9.0f), fqd.q1(0.1f, u0)));
        this.b.setTextColor(u0);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.h == drawable || super.verifyDrawable(drawable);
    }
}
