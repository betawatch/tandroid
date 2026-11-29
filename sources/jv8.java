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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class jv8 extends FrameLayout implements tqb {
    public final wqb a;
    public final TextView b;
    public final lk2 c;
    public final xg3 d;
    public boolean e;
    public final mn f;
    public final uc6 h;
    public boolean n;

    public jv8(e eVar) {
        super(eVar.getContext());
        r53 r53Var = r53.h;
        this.f = new mn(320L, r53Var);
        this.n = false;
        Context context = eVar.getContext();
        wqb resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout j = mk9.j(context, 0);
        addView(j, dve.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(nd6.M0(2131746380, null));
        j.addView(textView, dve.r(-2, -2, 51));
        lk2 lk2Var = new lk2(context);
        this.c = lk2Var;
        lk2Var.getDrawable().r(true, true);
        lk2Var.b(0.3f, 165L, r53Var);
        lk2Var.setTypeface(hm.o());
        lk2Var.setTextSize(hm.L(11.0f));
        lk2Var.setPadding(hm.L(4.33f), 0, hm.L(4.33f), 0);
        lk2Var.setGravity(3);
        j.addView(lk2Var, dve.t(-1, 17, 51, 4, 1, 4, 0));
        xg3 xg3Var = new xg3(null, context, true, aec.t0, resourceProvider);
        this.d = xg3Var;
        xg3Var.setBackgroundColor(0);
        xg3Var.setDialogCellDelegate(new gv8((bu8) this, eVar, context));
        xg3Var.I = (byte) 15;
        xg3Var.J = (byte) 83;
        addView(xg3Var, dve.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        uc6 uc6Var = new uc6();
        this.h = uc6Var;
        int i = brb.i6;
        uc6Var.f(brb.p1(1.25f, brb.v0(i, resourceProvider)), brb.p1(0.8f, brb.v0(i, resourceProvider)));
        uc6Var.j(8.0f);
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        String S;
        boolean z = this.n;
        boolean z2 = chat == null || chat.participants_count > 0;
        lk2 lk2Var = this.c;
        lk2Var.a();
        lk2Var.setPivotX(0.0f);
        if (z) {
            lk2Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(r53.h).start();
        } else {
            lk2Var.setAlpha(z2 ? 1.0f : 0.0f);
            lk2Var.setScaleX(z2 ? 1.0f : 0.0f);
            lk2Var.setScaleY(z2 ? 1.0f : 0.0f);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean A1 = hm.A1();
            int i = chat.participants_count;
            if (A1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = nd6.S(iArr, i);
            }
            lk2Var.c(nd6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            boolean z3 = arrayList == null || arrayList.isEmpty();
            this.e = z3;
            xg3 xg3Var = this.d;
            if (z3) {
                xg3Var.f0(-chat.id, null, 0, false, z);
            } else {
                s67 s67Var = (s67) b10.g(1, arrayList);
                long j = -chat.id;
                int i2 = s67Var.k.date;
                if (xg3Var.I0 != j) {
                    xg3Var.y4 = -1;
                }
                xg3Var.I0 = j;
                xg3Var.C4 = System.currentTimeMillis();
                xg3Var.g1 = s67Var;
                xg3Var.v2 = false;
                xg3Var.O0 = false;
                xg3Var.S0 = i2;
                int i3 = s67Var.k.edit_date;
                xg3Var.T0 = 0;
                xg3Var.U0 = false;
                xg3Var.m1 = s67Var.e1();
                xg3Var.V0 = 0;
                xg3Var.W0 = 0;
                xg3Var.X0 = 0;
                xg3Var.Y0 = s67Var.E4();
                xg3Var.h1 = arrayList;
                s67 s67Var2 = xg3Var.g1;
                if (s67Var2 != null) {
                    xg3Var.Z0 = s67Var2.k.send_state;
                }
                xg3Var.k0(0, z);
            }
        }
        if (!z) {
            this.f.f(this.e, true);
        }
        invalidate();
        this.n = true;
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.L6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            uc6 uc6Var = this.h;
            uc6Var.setAlpha((int) (d * 255.0f));
            RectF rectF = hm.P;
            xg3 xg3Var = this.d;
            rectF.set(xg3Var.getX() + hm.L(xg3Var.J + 6), xg3Var.getY() + hm.L(38.0f), (getWidth() * 0.5f) + xg3Var.getX() + hm.L(xg3Var.J + 6), xg3Var.getY() + hm.L(46.33f));
            uc6Var.e(rectF);
            uc6Var.draw(canvas);
            rectF.set(xg3Var.getX() + hm.L(xg3Var.J + 6), xg3Var.getY() + hm.L(56.0f), (getWidth() * 0.36f) + xg3Var.getX() + hm.L(xg3Var.J + 6), xg3Var.getY() + hm.L(64.33f));
            uc6Var.e(rectF);
            uc6Var.draw(canvas);
            rectF.set(((xg3Var.getX() + xg3Var.getWidth()) - hm.L(16.0f)) - hm.L(43.0f), xg3Var.getY() + hm.L(12.0f), (xg3Var.getX() + xg3Var.getWidth()) - hm.L(16.0f), xg3Var.getY() + hm.L(20.33f));
            uc6Var.e(rectF);
            uc6Var.draw(canvas);
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(102.0f), TLObject.FLAG_30));
    }

    @Override // tqb
    public final void updateColors() {
        int v0 = brb.v0(brb.L6, this.a);
        RectF rectF = ProfileActivity.e7;
        lk2 lk2Var = this.c;
        lk2Var.setTextColor(v0);
        lk2Var.setBackground(brb.c0(hm.L(9.0f), hm.L(9.0f), brb.p1(0.1f, v0)));
        this.b.setTextColor(v0);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.h == drawable || super.verifyDrawable(drawable);
    }
}
