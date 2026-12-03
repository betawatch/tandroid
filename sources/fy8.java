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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class fy8 extends FrameLayout implements ptb {
    public final stb a;
    public final TextView b;
    public final uk2 c;
    public final nh3 d;
    public boolean e;
    public final um f;
    public final we6 h;
    public boolean n;

    public fy8(e eVar) {
        super(eVar.getContext());
        k63 k63Var = k63.h;
        this.f = new um(320L, k63Var);
        this.n = false;
        Context context = eVar.getContext();
        stb resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout i = ep9.i(context, 0);
        addView(i, sye.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(qf6.M0(2131746399, null));
        i.addView(textView, sye.r(-2, -2, 51));
        uk2 uk2Var = new uk2(context);
        this.c = uk2Var;
        uk2Var.getDrawable().r(true, true);
        uk2Var.b(0.3f, 165L, k63Var);
        uk2Var.setTypeface(pl.o());
        uk2Var.setTextSize(pl.M(11.0f));
        uk2Var.setPadding(pl.M(4.33f), 0, pl.M(4.33f), 0);
        uk2Var.setGravity(3);
        i.addView(uk2Var, sye.t(-1, 17, 51, 4, 1, 4, 0));
        nh3 nh3Var = new nh3(null, context, true, ygc.t0, resourceProvider);
        this.d = nh3Var;
        nh3Var.setBackgroundColor(0);
        nh3Var.setDialogCellDelegate(new cy8((ww8) this, eVar, context));
        nh3Var.I = (byte) 15;
        nh3Var.J = (byte) 83;
        addView(nh3Var, sye.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        we6 we6Var = new we6();
        this.h = we6Var;
        int i2 = wtb.i6;
        we6Var.f(wtb.p1(1.25f, wtb.v0(i2, resourceProvider)), wtb.p1(0.8f, wtb.v0(i2, resourceProvider)));
        we6Var.j(8.0f);
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        String S;
        boolean z = this.n;
        boolean z2 = chat == null || chat.participants_count > 0;
        uk2 uk2Var = this.c;
        uk2Var.a();
        uk2Var.setPivotX(0.0f);
        if (z) {
            uk2Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(k63.h).start();
        } else {
            uk2Var.setAlpha(z2 ? 1.0f : 0.0f);
            uk2Var.setScaleX(z2 ? 1.0f : 0.0f);
            uk2Var.setScaleY(z2 ? 1.0f : 0.0f);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean C1 = pl.C1();
            int i = chat.participants_count;
            if (C1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = qf6.S(iArr, i);
            }
            uk2Var.c(qf6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            boolean z3 = arrayList == null || arrayList.isEmpty();
            this.e = z3;
            nh3 nh3Var = this.d;
            if (z3) {
                nh3Var.f0(-chat.id, null, 0, false, z);
            } else {
                u87 u87Var = (u87) a10.g(1, arrayList);
                long j = -chat.id;
                int i2 = u87Var.k.date;
                if (nh3Var.I0 != j) {
                    nh3Var.y4 = -1;
                }
                nh3Var.I0 = j;
                nh3Var.C4 = System.currentTimeMillis();
                nh3Var.g1 = u87Var;
                nh3Var.v2 = false;
                nh3Var.O0 = false;
                nh3Var.S0 = i2;
                int i3 = u87Var.k.edit_date;
                nh3Var.T0 = 0;
                nh3Var.U0 = false;
                nh3Var.m1 = u87Var.f1();
                nh3Var.V0 = 0;
                nh3Var.W0 = 0;
                nh3Var.X0 = 0;
                nh3Var.Y0 = u87Var.F4();
                nh3Var.h1 = arrayList;
                u87 u87Var2 = nh3Var.g1;
                if (u87Var2 != null) {
                    nh3Var.Z0 = u87Var2.k.send_state;
                }
                nh3Var.k0(0, z);
            }
        }
        if (!z) {
            this.f.f(this.e, true);
        }
        invalidate();
        this.n = true;
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.L6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            we6 we6Var = this.h;
            we6Var.setAlpha((int) (d * 255.0f));
            RectF rectF = pl.P;
            nh3 nh3Var = this.d;
            rectF.set(nh3Var.getX() + pl.M(nh3Var.J + 6), nh3Var.getY() + pl.M(38.0f), (getWidth() * 0.5f) + nh3Var.getX() + pl.M(nh3Var.J + 6), nh3Var.getY() + pl.M(46.33f));
            we6Var.e(rectF);
            we6Var.draw(canvas);
            rectF.set(nh3Var.getX() + pl.M(nh3Var.J + 6), nh3Var.getY() + pl.M(56.0f), (getWidth() * 0.36f) + nh3Var.getX() + pl.M(nh3Var.J + 6), nh3Var.getY() + pl.M(64.33f));
            we6Var.e(rectF);
            we6Var.draw(canvas);
            rectF.set(((nh3Var.getX() + nh3Var.getWidth()) - pl.M(16.0f)) - pl.M(43.0f), nh3Var.getY() + pl.M(12.0f), (nh3Var.getX() + nh3Var.getWidth()) - pl.M(16.0f), nh3Var.getY() + pl.M(20.33f));
            we6Var.e(rectF);
            we6Var.draw(canvas);
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(102.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        int v0 = wtb.v0(wtb.L6, this.a);
        RectF rectF = ProfileActivity.a7;
        uk2 uk2Var = this.c;
        uk2Var.setTextColor(v0);
        uk2Var.setBackground(wtb.c0(pl.M(9.0f), pl.M(9.0f), wtb.p1(0.1f, v0)));
        this.b.setTextColor(v0);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.h == drawable || super.verifyDrawable(drawable);
    }
}
