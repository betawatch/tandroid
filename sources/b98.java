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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b98 extends View implements tue {
    public boolean H;
    public int I;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final wue d;
    public final Drawable e;
    public final ore f;
    public final sd h;
    public final Paint n;
    public ore r;
    public int s;
    public boolean w;
    public p98 x;
    public p98 y;

    public b98(int i, long j, wue wueVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        gg7 w1 = gg7.w1(i);
        us usVar = w1.r4;
        iqb O0 = w1.O0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !gd2.V(O0);
        this.c = z2;
        this.d = wueVar;
        Drawable e = c50.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        bwe.x(this, e, ave.k6, wueVar, PorterDuff.Mode.SRC_IN);
        String M0 = rf6.M0(z ? z2 ? 2131752489 : 2131752494 : 2131752473, null);
        if (z && !z2 && gg7.w1(i).d4.getInt("boostingappearance", 0) < 3) {
            a01 a01Var = w1.K3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (a01Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, a01Var.i(false));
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
            a01 a01Var2 = w1.L3;
            if (a01Var2 != null) {
                int min5 = Math.min(min3, a01Var2.i(false));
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
                this.h = new sd(Math.max(i4, min9), wueVar, context, true);
            }
        }
        setContentDescription(M0);
        this.f = new ore(M0, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = pm.M(64.0f) / 2;
        if (rf6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        ct3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - pm.M(171.0f);
        sd sdVar = this.h;
        int M2 = sdVar != null ? pm.M(8.0f) + sdVar.getIntrinsicWidth() : 0;
        ore oreVar = this.f;
        oreVar.p = measuredWidth - M2;
        float measuredWidth2 = rf6.a0 ? (getMeasuredWidth() - oreVar.j()) - pm.M(71.0f) : pm.M(71.0f);
        oreVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (sdVar != null) {
            int j = (int) (oreVar.j() + measuredWidth2 + pm.M(6.0f));
            sdVar.setBounds(j, 0, j, getHeight());
            sdVar.draw(canvas);
        }
        wue wueVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = rf6.a0 ? pm.M(58.0f) : getMeasuredWidth() - pm.M(24.0f);
            this.y.setBounds(M3 - pm.M(11.0f), qp8.E(11.0f, getMeasuredHeight(), 2), M3, (pm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(pm.O(3.0f), ave.u0(ave.X5, wueVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = rf6.a0 ? pm.M(58.0f) : getMeasuredWidth() - pm.M(24.0f);
            this.y.setBounds(M4 - pm.M(11.0f), qp8.E(11.0f, getMeasuredHeight(), 2), M4, (pm.M(11.0f) + getMeasuredHeight()) / 2);
            p98 p98Var = this.y;
            float O = pm.O(3.0f);
            int i = ave.X5;
            p98Var.f(O, ave.u0(i, wueVar));
            this.y.draw(canvas);
            int M5 = M4 - pm.M(18.0f);
            this.x.setBounds(M5 - pm.M(11.0f), qp8.E(11.0f, getMeasuredHeight(), 2), M5, (pm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(pm.O(3.0f), ave.u0(i, wueVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - pm.M(116.0f)) - Math.min(oreVar.j() + (sdVar == null ? 0 : pm.M(12.0f) + sdVar.getIntrinsicWidth()), getMeasuredWidth() - pm.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = pm.P;
            rectF.set(rf6.a0 ? pm.M(15.0f) : zo6.A(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - pm.M(22.0f)) / 2.0f, rf6.a0 ? pm.M(33.0f) + min : getMeasuredWidth() - pm.M(15.0f), (pm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), this.n);
            ore oreVar2 = this.r;
            oreVar2.p = measuredWidth3;
            oreVar2.e(canvas, rf6.a0 ? pm.M(24.0f) : zo6.A(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint c = wueVar != null ? wueVar.c("paintDivider") : null;
            if (c == null) {
                c = ave.h0;
            }
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(71.0f) : 0), getMeasuredHeight() - 1, c);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(s8d s8dVar) {
        p98 p98Var;
        int u0;
        ArrayList<Integer> arrayList;
        if (s8dVar == null) {
            return;
        }
        String str = s8dVar.first_name;
        String trim = str == null ? "" : str.trim();
        int indexOf = trim.indexOf(" ");
        if (indexOf > 0) {
            trim = trim.substring(0, indexOf);
        }
        this.r = new ore(wx3.m(trim, ave.i2.getFontMetricsInt(), false, null, 0), 13.0f, pm.o());
        p98 p98Var2 = this.x;
        if (p98Var2 != null) {
            p98Var2.e(null);
        }
        rwb rwbVar = s8dVar.emoji_status;
        boolean z = rwbVar instanceof twb;
        int i = this.a;
        if (z) {
            twb twbVar = (twb) rwbVar;
            int i2 = p98.j;
            int i3 = twbVar.center_color | (-16777216);
            p98Var = new p98(i3, i3, i3, twbVar.document_id);
            this.x = p98Var;
        } else {
            if (iif.n(s8dVar) >= 0) {
                p98 c = p98.c(i, iif.n(s8dVar));
                c.a = pm.M(11.0f);
                c.d();
                p98Var = c;
            } else {
                p98Var = null;
            }
            this.x = p98Var;
        }
        if (p98Var != null) {
            p98Var.e(this);
        }
        dnc dncVar = s8dVar.color;
        boolean z2 = dncVar instanceof gnc;
        Paint paint = this.n;
        wue wueVar = this.d;
        if (z2) {
            gnc gncVar = (gnc) dncVar;
            boolean a = wueVar != null ? wueVar.a() : ave.I.o();
            int i4 = (!a || (gncVar.flags & 1) == 0) ? gncVar.accent_color : gncVar.dark_accent_color;
            if (!a || (arrayList = gncVar.dark_colors) == null) {
                arrayList = gncVar.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(ave.q1(0.1f, i4));
            p98 p98Var3 = new p98(intValue, intValue2, intValue3, gncVar.gift_emoji_id);
            p98Var3.a = pm.M(11.0f);
            p98Var3.d();
            this.y = p98Var3;
            p98Var3.e(this);
            return;
        }
        int f = iif.f(s8dVar);
        if (f < 7) {
            int i5 = ave.l8[f];
            this.s = i5;
            u0 = ave.u0(i5, wueVar);
        } else {
            a01 a01Var = gg7.w1(zhf.w0).K3;
            wf7 g = a01Var != null ? a01Var.g(f) : null;
            if (g != null) {
                this.s = -1;
                u0 = g.f();
            } else {
                int i6 = ave.l8[0];
                this.s = i6;
                u0 = ave.u0(i6, wueVar);
            }
        }
        this.r.m(u0);
        paint.setColor(ave.q1(0.1f, u0));
        p98 a2 = p98.a(i, f);
        a2.a = pm.M(11.0f);
        a2.d();
        this.y = a2;
    }

    @Override // tue
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? ave.g6 : ave.k6;
        wue wueVar = this.d;
        int u0 = ave.u0(i2, wueVar);
        if (!this.H || this.I != u0) {
            this.H = true;
            this.I = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(ave.u0(z ? ave.A6 : ave.k6, wueVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int u02 = ave.u0(i, wueVar);
        this.r.m(u02);
        paint.setColor(ave.q1(0.1f, u02));
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
