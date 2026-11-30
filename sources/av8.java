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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class av8 extends FrameLayout implements hqb {
    public final kqb a;
    public final TextView b;
    public final mj2 c;
    public final xf3 d;
    public boolean e;
    public final lm f;
    public final zb6 h;
    public boolean n;

    public av8(e eVar) {
        super(eVar.getContext());
        t43 t43Var = t43.h;
        this.f = new lm(320L, t43Var);
        this.n = false;
        Context context = eVar.getContext();
        kqb resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout j = ck9.j(context, 0);
        addView(j, que.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(sc6.M0(2131746404, null));
        j.addView(textView, que.r(-2, -2, 51));
        mj2 mj2Var = new mj2(context);
        this.c = mj2Var;
        mj2Var.getDrawable().r(true, true);
        mj2Var.b(0.3f, 165L, t43Var);
        mj2Var.setTypeface(gl.o());
        mj2Var.setTextSize(gl.M(11.0f));
        mj2Var.setPadding(gl.M(4.33f), 0, gl.M(4.33f), 0);
        mj2Var.setGravity(3);
        j.addView(mj2Var, que.t(-1, 17, 51, 4, 1, 4, 0));
        xf3 xf3Var = new xf3(null, context, true, pdc.t0, resourceProvider);
        this.d = xf3Var;
        xf3Var.setBackgroundColor(0);
        xf3Var.setDialogCellDelegate(new xu8((st8) this, eVar, context));
        xf3Var.I = (byte) 15;
        xf3Var.J = (byte) 83;
        addView(xf3Var, que.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        zb6 zb6Var = new zb6();
        this.h = zb6Var;
        int i = pqb.i6;
        zb6Var.f(pqb.p1(1.25f, pqb.v0(i, resourceProvider)), pqb.p1(0.8f, pqb.v0(i, resourceProvider)));
        zb6Var.j(8.0f);
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        String S;
        boolean z = this.n;
        boolean z2 = chat == null || chat.participants_count > 0;
        mj2 mj2Var = this.c;
        mj2Var.a();
        mj2Var.setPivotX(0.0f);
        if (z) {
            mj2Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(t43.h).start();
        } else {
            mj2Var.setAlpha(z2 ? 1.0f : 0.0f);
            mj2Var.setScaleX(z2 ? 1.0f : 0.0f);
            mj2Var.setScaleY(z2 ? 1.0f : 0.0f);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean B1 = gl.B1();
            int i = chat.participants_count;
            if (B1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = sc6.S(iArr, i);
            }
            mj2Var.c(sc6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            boolean z3 = arrayList == null || arrayList.isEmpty();
            this.e = z3;
            xf3 xf3Var = this.d;
            if (z3) {
                xf3Var.e0(-chat.id, null, 0, false, z);
            } else {
                y57 y57Var = (y57) b00.g(1, arrayList);
                long j = -chat.id;
                int i2 = y57Var.k.date;
                if (xf3Var.I0 != j) {
                    xf3Var.y4 = -1;
                }
                xf3Var.I0 = j;
                xf3Var.C4 = System.currentTimeMillis();
                xf3Var.g1 = y57Var;
                xf3Var.v2 = false;
                xf3Var.O0 = false;
                xf3Var.S0 = i2;
                int i3 = y57Var.k.edit_date;
                xf3Var.T0 = 0;
                xf3Var.U0 = false;
                xf3Var.m1 = y57Var.e1();
                xf3Var.V0 = 0;
                xf3Var.W0 = 0;
                xf3Var.X0 = 0;
                xf3Var.Y0 = y57Var.E4();
                xf3Var.h1 = arrayList;
                y57 y57Var2 = xf3Var.g1;
                if (y57Var2 != null) {
                    xf3Var.Z0 = y57Var2.k.send_state;
                }
                xf3Var.j0(0, z);
            }
        }
        if (!z) {
            this.f.f(this.e, true);
        }
        invalidate();
        this.n = true;
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.L6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            zb6 zb6Var = this.h;
            zb6Var.setAlpha((int) (d * 255.0f));
            RectF rectF = gl.P;
            xf3 xf3Var = this.d;
            rectF.set(xf3Var.getX() + gl.M(xf3Var.J + 6), xf3Var.getY() + gl.M(38.0f), (getWidth() * 0.5f) + xf3Var.getX() + gl.M(xf3Var.J + 6), xf3Var.getY() + gl.M(46.33f));
            zb6Var.e(rectF);
            zb6Var.draw(canvas);
            rectF.set(xf3Var.getX() + gl.M(xf3Var.J + 6), xf3Var.getY() + gl.M(56.0f), (getWidth() * 0.36f) + xf3Var.getX() + gl.M(xf3Var.J + 6), xf3Var.getY() + gl.M(64.33f));
            zb6Var.e(rectF);
            zb6Var.draw(canvas);
            rectF.set(((xf3Var.getX() + xf3Var.getWidth()) - gl.M(16.0f)) - gl.M(43.0f), xf3Var.getY() + gl.M(12.0f), (xf3Var.getX() + xf3Var.getWidth()) - gl.M(16.0f), xf3Var.getY() + gl.M(20.33f));
            zb6Var.e(rectF);
            zb6Var.draw(canvas);
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(102.0f), TLObject.FLAG_30));
    }

    @Override // hqb
    public final void updateColors() {
        int v0 = pqb.v0(pqb.L6, this.a);
        RectF rectF = ProfileActivity.Z6;
        mj2 mj2Var = this.c;
        mj2Var.setTextColor(v0);
        mj2Var.setBackground(pqb.c0(gl.M(9.0f), gl.M(9.0f), pqb.p1(0.1f, v0)));
        this.b.setTextColor(v0);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.h == drawable || super.verifyDrawable(drawable);
    }
}
