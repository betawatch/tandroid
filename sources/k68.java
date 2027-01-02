// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k68 extends View implements xue {
    public boolean H;
    public int I;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final ave d;
    public final Drawable e;
    public final tre f;
    public final sd h;
    public final Paint n;
    public tre r;
    public int s;
    public boolean w;
    public w68 x;
    public w68 y;

    public k68(int i, long j, ave aveVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        rd7 w1 = rd7.w1(i);
        us usVar = w1.r4;
        jlb O0 = w1.O0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !lc2.V(O0);
        this.c = z2;
        this.d = aveVar;
        Drawable e = b50.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        fwe.x(this, e, eve.k6, aveVar, PorterDuff.Mode.SRC_IN);
        String M0 = md6.M0(z ? z2 ? 2131752489 : 2131752494 : 2131752473, null);
        if (z && !z2 && rd7.w1(i).d4.getInt("boostingappearance", 0) < 3) {
            vz0 vz0Var = w1.K3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (vz0Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, vz0Var.i(false));
                int max = Math.max(0, w1.K3.i(false));
                int min2 = Math.min(min, w1.K3.j());
                int max2 = Math.max(max, w1.K3.j());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            int min3 = Math.min(i3, usVar.n2.f());
            int min4 = Math.min(i2, usVar.n2.f());
            vz0 vz0Var2 = w1.L3;
            if (vz0Var2 != null) {
                int min5 = Math.min(min3, vz0Var2.i(false));
                int max3 = Math.max(min4, w1.L3.i(false));
                min3 = Math.min(min5, w1.L3.j());
                min4 = Math.max(max3, w1.L3.j());
            }
            int min6 = Math.min(min3, usVar.o2.f());
            int max4 = Math.max(min4, usVar.o2.f());
            int min7 = Math.min(min6, usVar.p2.f());
            int max5 = Math.max(max4, usVar.p2.f());
            int min8 = Math.min(min7, usVar.x2.f());
            int max6 = Math.max(max5, usVar.x2.f());
            int min9 = Math.min(min8, usVar.y2.f());
            int max7 = Math.max(max6, usVar.y2.f());
            int i4 = O0 != null ? O0.level : 0;
            if (i4 < max7) {
                this.h = new sd(Math.max(i4, min9), aveVar, context, true);
            }
        }
        setContentDescription(M0);
        this.f = new tre(M0, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = pm.M(64.0f) / 2;
        if (md6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        sr3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - pm.M(171.0f);
        sd sdVar = this.h;
        int M2 = sdVar != null ? pm.M(8.0f) + sdVar.getIntrinsicWidth() : 0;
        tre treVar = this.f;
        treVar.p = measuredWidth - M2;
        float measuredWidth2 = md6.a0 ? (getMeasuredWidth() - treVar.j()) - pm.M(71.0f) : pm.M(71.0f);
        treVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (sdVar != null) {
            int j = (int) (treVar.j() + measuredWidth2 + pm.M(6.0f));
            sdVar.setBounds(j, 0, j, getHeight());
            sdVar.draw(canvas);
        }
        ave aveVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = md6.a0 ? pm.M(58.0f) : getMeasuredWidth() - pm.M(24.0f);
            this.y.setBounds(M3 - pm.M(11.0f), qm8.E(11.0f, getMeasuredHeight(), 2), M3, (pm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(pm.O(3.0f), eve.u0(eve.X5, aveVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = md6.a0 ? pm.M(58.0f) : getMeasuredWidth() - pm.M(24.0f);
            this.y.setBounds(M4 - pm.M(11.0f), qm8.E(11.0f, getMeasuredHeight(), 2), M4, (pm.M(11.0f) + getMeasuredHeight()) / 2);
            w68 w68Var = this.y;
            float O = pm.O(3.0f);
            int i = eve.X5;
            w68Var.f(O, eve.u0(i, aveVar));
            this.y.draw(canvas);
            int M5 = M4 - pm.M(18.0f);
            this.x.setBounds(M5 - pm.M(11.0f), qm8.E(11.0f, getMeasuredHeight(), 2), M5, (pm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(pm.O(3.0f), eve.u0(i, aveVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - pm.M(116.0f)) - Math.min(treVar.j() + (sdVar == null ? 0 : pm.M(12.0f) + sdVar.getIntrinsicWidth()), getMeasuredWidth() - pm.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = pm.P;
            rectF.set(md6.a0 ? pm.M(15.0f) : tm6.B(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - pm.M(22.0f)) / 2.0f, md6.a0 ? pm.M(33.0f) + min : getMeasuredWidth() - pm.M(15.0f), (pm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), this.n);
            tre treVar2 = this.r;
            treVar2.p = measuredWidth3;
            treVar2.e(canvas, md6.a0 ? pm.M(24.0f) : tm6.B(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint c = aveVar != null ? aveVar.c("paintDivider") : null;
            if (c == null) {
                c = eve.h0;
            }
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(71.0f) : 0), getMeasuredHeight() - 1, c);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(w8d w8dVar) {
        w68 w68Var;
        int u0;
        ArrayList<Integer> arrayList;
        if (w8dVar == null) {
            return;
        }
        String str = w8dVar.first_name;
        String trim = str == null ? "" : str.trim();
        int indexOf = trim.indexOf(" ");
        if (indexOf > 0) {
            trim = trim.substring(0, indexOf);
        }
        this.r = new tre(lw3.m(trim, eve.i2.getFontMetricsInt(), false, null, 0), 13.0f, pm.o());
        w68 w68Var2 = this.x;
        if (w68Var2 != null) {
            w68Var2.e(null);
        }
        xtb xtbVar = w8dVar.emoji_status;
        boolean z = xtbVar instanceof ztb;
        int i = this.a;
        if (z) {
            ztb ztbVar = (ztb) xtbVar;
            int i2 = w68.j;
            int i3 = ztbVar.center_color | (-16777216);
            w68Var = new w68(i3, i3, i3, ztbVar.document_id);
            this.x = w68Var;
        } else {
            if (hif.n(w8dVar) >= 0) {
                w68 c = w68.c(i, hif.n(w8dVar));
                c.a = pm.M(11.0f);
                c.d();
                w68Var = c;
            } else {
                w68Var = null;
            }
            this.x = w68Var;
        }
        if (w68Var != null) {
            w68Var.e(this);
        }
        amc amcVar = w8dVar.color;
        boolean z2 = amcVar instanceof dmc;
        Paint paint = this.n;
        ave aveVar = this.d;
        if (z2) {
            dmc dmcVar = (dmc) amcVar;
            boolean a = aveVar != null ? aveVar.a() : eve.I.o();
            int i4 = (!a || (dmcVar.flags & 1) == 0) ? dmcVar.accent_color : dmcVar.dark_accent_color;
            if (!a || (arrayList = dmcVar.dark_colors) == null) {
                arrayList = dmcVar.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(eve.q1(0.1f, i4));
            w68 w68Var3 = new w68(intValue, intValue2, intValue3, dmcVar.gift_emoji_id);
            w68Var3.a = pm.M(11.0f);
            w68Var3.d();
            this.y = w68Var3;
            w68Var3.e(this);
            return;
        }
        int f = hif.f(w8dVar);
        if (f < 7) {
            int i5 = eve.l8[f];
            this.s = i5;
            u0 = eve.u0(i5, aveVar);
        } else {
            vz0 vz0Var = rd7.w1(yhf.w0).K3;
            hd7 g = vz0Var != null ? vz0Var.g(f) : null;
            if (g != null) {
                this.s = -1;
                u0 = g.f();
            } else {
                int i6 = eve.l8[0];
                this.s = i6;
                u0 = eve.u0(i6, aveVar);
            }
        }
        this.r.m(u0);
        paint.setColor(eve.q1(0.1f, u0));
        w68 a2 = w68.a(i, f);
        a2.a = pm.M(11.0f);
        a2.d();
        this.y = a2;
    }

    @Override // xue
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? eve.g6 : eve.k6;
        ave aveVar = this.d;
        int u0 = eve.u0(i2, aveVar);
        if (!this.H || this.I != u0) {
            this.H = true;
            this.I = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(eve.u0(z ? eve.A6 : eve.k6, aveVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int u02 = eve.u0(i, aveVar);
        this.r.m(u02);
        paint.setColor(eve.q1(0.1f, u02));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
