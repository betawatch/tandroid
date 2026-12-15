// default package

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hz0 extends FrameLayout {
    public static final HashMap L = new HashMap();
    public static final HashMap M = new HashMap();
    public static TextPaint N;
    public boolean E;
    public final RectF F;
    public ValueAnimator G;
    public float H;
    public int I;
    public final HashSet J;
    public final HashSet K;
    public final Paint a;
    public boolean b;
    public boolean c;
    public final ActionBarLayout d;
    public final fz0 e;
    public int f;
    public final fm h;
    public int n;
    public final fm r;
    public boolean s;
    public final gn w;
    public int x;
    public boolean y;

    public hz0(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        f73 f73Var = f73.h;
        this.h = new fm(this, 200L, f73Var, 0);
        this.r = new fm(this, 200L, f73Var, 0);
        this.w = new gn(this, 0L, 200L, f73Var);
        this.x = wkc.t0;
        this.F = new RectF();
        this.J = new HashSet();
        this.K = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(vxb.v0(null, vxb.U6, false));
        fz0 fz0Var = new fz0(this, this);
        this.e = fz0Var;
        jrc.l(this, fz0Var);
        n();
        o(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TextPaint getTextPaint() {
        if (N == null) {
            TextPaint textPaint = new TextPaint(1);
            N = textPaint;
            textPaint.setTypeface(bm.o());
            N.setTextSize(bm.M(17.0f));
        }
        return N;
    }

    public static String p(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(35);
        return indexOf >= 0 ? str.substring(0, indexOf + 1) : str;
    }

    public final void b() {
        ValueAnimator valueAnimator;
        ArrayList<gz0> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        gz0 gz0Var = (gz0) o40.h(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.I1;
        pz0 pz0Var = launchActivity == null ? null : launchActivity.x0;
        if (pz0Var != null && (valueAnimator = pz0Var.d) != null) {
            valueAnimator.cancel();
            pz0Var.d = null;
        }
        if (size == 1 || pz0Var == null) {
            e(gz0Var);
        } else {
            pz0Var.f();
        }
    }

    public final ez0 c(gz0 gz0Var) {
        ArrayList<ez0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabDrawables.size(); i++) {
            if (tabDrawables.get(i).a == gz0Var) {
                return tabDrawables.get(i);
            }
        }
        return null;
    }

    public final void d(RectF rectF, float f) {
        rectF.set(bm.M(4.0f), (getHeight() - bm.M(4.0f)) - bm.M(50.0f), getWidth() - bm.M(4.0f), getHeight() - bm.M(4.0f));
        rectF.offset(0.0f, (-bm.M(8.0f)) * f);
        float U1 = bm.U1(1.0f, 0.95f, Math.abs(f));
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float width = rectF.width();
        float height = rectF.height();
        float f2 = (width / 2.0f) * U1;
        rectF.left = centerX - f2;
        rectF.right = centerX + f2;
        float f3 = (height / 2.0f) * U1;
        rectF.top = centerY - f3;
        rectF.bottom = centerY + f3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        getTabs();
        ArrayList<ez0> tabDrawables = getTabDrawables();
        if (this.H > 0.0f) {
            this.a.setColor(this.h.a(this.f, false));
            super.dispatchDraw(canvas);
            int a = this.r.a(this.n, false);
            float d = this.w.d(this.s);
            if (this.b) {
                int i = 0;
                while (i < tabDrawables.size()) {
                    ez0 ez0Var = tabDrawables.get(i);
                    float c = ez0Var.c();
                    float b = ez0Var.b();
                    if (b <= 0.0f || c > 1.99f) {
                        canvas2 = canvas;
                    } else {
                        RectF rectF = this.F;
                        d(rectF, c);
                        ez0Var.w = 0.0f;
                        boolean z = d > 0.5f;
                        ez0Var.m = a;
                        ez0Var.o = z;
                        canvas2 = canvas;
                        ez0Var.a(bm.M(18.0f), b, 1.0f, canvas2, rectF);
                    }
                    i++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        fz0 fz0Var;
        if (!this.b || getTabs().isEmpty() || (fz0Var = this.e) == null || !fz0Var.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final void e(gz0 gz0Var) {
        gw1 gw1Var;
        ws1 ws1Var;
        e Q = LaunchActivity.Q();
        if (Q == null || Q.getParentActivity() == null) {
            return;
        }
        boolean z = Q instanceof gw1;
        if (z && (ws1Var = (gw1Var = (gw1) Q).a0) != null) {
            ws1Var.V();
            gw1Var.a0.N0(true, false, true);
        }
        if (gz0Var.J == null) {
            new y0(this, gz0Var, (byte) 9).a(Q);
            if (gz0Var.C) {
                if (z && ((gw1) Q).a() == gz0Var.a.c) {
                    return;
                }
                this.c = true;
                bm.g3(new xw0(this, Q, gw1.da(gz0Var.a.c), (byte) 2), 220L);
                return;
            }
            return;
        }
        e sheetFragment = this.d.getSheetFragment();
        o oVar = gz0Var.J;
        px pxVar = oVar.L;
        bz0.a(pxVar);
        sheetFragment.addSheet(pxVar);
        ox oxVar = pxVar.c;
        pxVar.h = false;
        pxVar.n = false;
        ValueAnimator valueAnimator = pxVar.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = pxVar.F;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        pxVar.y = 0.0f;
        pxVar.x = 0.0f;
        pxVar.r();
        pxVar.A();
        oxVar.invalidate();
        oxVar.requestLayout();
        oVar.W(sheetFragment.getParentActivity(), sheetFragment);
        pxVar.q(sheetFragment);
        pxVar.o();
        h(this.x, gz0Var, false);
    }

    public final void f() {
        ArrayList<gz0> tabs = getTabs();
        ArrayList<ez0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabs.size(); i++) {
            tabs.get(i).a();
        }
        tabs.clear();
        for (int i2 = 0; i2 < tabDrawables.size(); i2++) {
            tabDrawables.get(i2).d = -1;
        }
        n();
        o(true);
        invalidate();
        tabs.isEmpty();
    }

    public final void g(gz0 gz0Var, qmc qmcVar) {
        String str;
        if (gz0Var == null) {
            qmcVar.a(Boolean.TRUE);
            return;
        }
        if (!gz0Var.y) {
            h(this.x, gz0Var, true);
            qmcVar.a(Boolean.TRUE);
            return;
        }
        TLRPC.User X1 = ij7.s1(gz0Var.a.a).X1(Long.valueOf(gz0Var.a.c));
        if (X1 != null) {
            str = by2.m(0, X1.first_name, X1.last_name);
        } else {
            z9d z9dVar = gz0Var.a;
            str = z9dVar.g == 6 ? z9dVar.e : null;
        }
        boolean[] zArr = {false};
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = fi6.M0(2131752892, null);
        alertDialog$Builder.j(fi6.M0(2131752891, null), new rh(this, zArr, gz0Var, qmcVar, r9));
        alertDialog$Builder.g(fi6.M0(2131752564, null), new cf(zArr, (Object) qmcVar, (Object) r9, (byte) 8));
        de[] deVarArr = {deVar};
        deVar.setOnDismissListener(new cz0(zArr, qmcVar));
        deVarArr[0].show();
        xyb.X((TextView) deVarArr[0].d(-1), vxb.k7, null);
    }

    public Paint getBackgroundPaint() {
        return this.a;
    }

    public int getExpandedHeight() {
        int size = getTabs().size();
        if (size == 0) {
            return 0;
        }
        return size == 1 ? bm.M(60.0f) : bm.M(68.0f);
    }

    public ArrayList<ez0> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = M;
        ArrayList<ez0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList != null) {
            return arrayList;
        }
        Integer valueOf2 = Integer.valueOf(i);
        ArrayList<ez0> arrayList2 = new ArrayList<>();
        hashMap.put(valueOf2, arrayList2);
        return arrayList2;
    }

    public ArrayList<gz0> getTabs() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = L;
        ArrayList<gz0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList != null) {
            return arrayList;
        }
        Integer valueOf2 = Integer.valueOf(i);
        ArrayList<gz0> arrayList2 = new ArrayList<>();
        hashMap.put(valueOf2, arrayList2);
        return arrayList2;
    }

    public final boolean h(int i, gz0 gz0Var, boolean z) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = L;
        ArrayList arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList arrayList2 = new ArrayList();
            hashMap.put(valueOf2, arrayList2);
            arrayList = arrayList2;
        }
        Integer valueOf3 = Integer.valueOf(i);
        HashMap hashMap2 = M;
        ArrayList arrayList3 = (ArrayList) hashMap2.get(valueOf3);
        if (arrayList3 == null) {
            Integer valueOf4 = Integer.valueOf(i);
            arrayList3 = new ArrayList();
            hashMap2.put(valueOf4, arrayList3);
        }
        arrayList.remove(gz0Var);
        if (z) {
            gz0Var.a();
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            ez0 ez0Var = (ez0) arrayList3.get(i2);
            int indexOf = arrayList.indexOf(ez0Var.a);
            ez0Var.d = indexOf;
            if (indexOf >= 0) {
                ez0Var.c = indexOf;
            }
        }
        n();
        bm.g3(new xw0(this, arrayList3, gz0Var, (byte) 3), 320L);
        o(true);
        invalidate();
        fz0 fz0Var = this.e;
        if (fz0Var != null) {
            fz0Var.i();
        }
        return arrayList.isEmpty();
    }

    public final void i(int i, boolean z) {
        if (i != this.f) {
            ActionBarLayout actionBarLayout = this.d;
            if (!actionBarLayout.R || actionBarLayout.U) {
                z = false;
            }
            this.f = i;
            int s = vxb.s(i, vxb.p1((bm.B(i) > 0.721f ? 1 : (bm.B(i) == 0.721f ? 0 : -1)) < 0 ? 0.08f : 0.75f, -1));
            this.n = s;
            this.s = bm.B(s) < 0.721f;
            if (!z) {
                this.h.a(this.f, true);
                this.r.a(this.n, true);
                this.w.f(this.s, true);
            }
            invalidate();
        }
    }

    public final boolean j(float f, float f2, int i) {
        ArrayList<gz0> tabs = getTabs();
        ArrayList<ez0> tabDrawables = getTabDrawables();
        if (this.b) {
            gz0 gz0Var = tabs.isEmpty() ? null : tabs.get(0);
            ez0 c = c(gz0Var);
            if (c != null) {
                tv9 tv9Var = c.l;
                float c2 = c.c();
                RectF rectF = this.F;
                d(rectF, c2);
                byte b = 2;
                if (i == 0 || i == 2) {
                    boolean contains = tv9Var.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    this.E = !contains && rectF.contains(f, f2);
                    tv9Var.setState(this.y ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : new int[0]);
                } else if (i == 1 || i == 3) {
                    if (this.E && i == 1) {
                        b();
                    } else if (this.y && i == 1) {
                        g(gz0Var, new jn0(b));
                    }
                    this.y = false;
                    this.E = false;
                    tv9Var.setState(new int[0]);
                }
                for (int i2 = 0; i2 < tabDrawables.size(); i2++) {
                    if (tabDrawables.get(i2) != c) {
                        tabDrawables.get(i2).l.setState(new int[0]);
                    }
                }
            } else {
                this.E = false;
                this.y = false;
            }
        } else {
            this.E = false;
            this.y = false;
        }
        return this.E || this.y;
    }

    public final gz0 k(xa7 xa7Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        if (xa7Var == null || (message = xa7Var.k) == null || (messageMedia = message.media) == null || (webPage = messageMedia.webpage) == null) {
            return null;
        }
        return m(webPage);
    }

    public final gz0 l(z9d z9dVar) {
        Integer valueOf = Integer.valueOf(this.x);
        HashMap hashMap = L;
        ArrayList arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(this.x);
            ArrayList arrayList2 = new ArrayList();
            hashMap.put(valueOf2, arrayList2);
            arrayList = arrayList2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            gz0 gz0Var = (gz0) arrayList.get(i);
            if (z9dVar.equals(gz0Var.a)) {
                e(gz0Var);
                return gz0Var;
            }
        }
        return null;
    }

    public final gz0 m(TLRPC.WebPage webPage) {
        if (webPage == null) {
            return null;
        }
        ArrayList<gz0> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            gz0 gz0Var = tabs.get(i);
            o oVar = gz0Var.J;
            if (oVar != null && !oVar.e0.isEmpty()) {
                Object h = o40.h(1, gz0Var.J.e0);
                if ((h instanceof TLRPC.WebPage) && ((TLRPC.WebPage) h).id == webPage.id) {
                    e(gz0Var);
                    return gz0Var;
                }
            }
        }
        return null;
    }

    public final void n() {
        CharSequence m;
        ArrayList<gz0> tabs = getTabs();
        ArrayList<ez0> tabDrawables = getTabDrawables();
        CharSequence charSequence = null;
        for (int i = 0; i < tabDrawables.size(); i++) {
            ez0 ez0Var = tabDrawables.get(i);
            if (tabs.size() <= 1 || ez0Var.c != 0) {
                m = oy3.m(ez0Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                ez0Var.v = null;
            } else {
                m = oy3.m(fi6.G(tabs.size() - 1, "BotMoreTabs", ez0Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    ez0Var.v = null;
                } else {
                    ez0Var.v = new mub(m, 17.0f, bm.o());
                }
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(fi6.a0(null, null, 2131754744, ""));
        } else {
            setImportantForAccessibility(1);
            if (charSequence == null) {
                charSequence = "";
            }
            setContentDescription(fi6.a0(null, null, 2131754744, charSequence));
        }
    }

    public final void o(boolean z) {
        if (this.I != getExpandedHeight()) {
            ValueAnimator valueAnimator = this.G;
            if (valueAnimator != null) {
                this.G = null;
                valueAnimator.cancel();
            }
            this.I = getExpandedHeight();
            Iterator it = this.K.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, this.I);
                this.G = ofFloat;
                ofFloat.addUpdateListener(new g0(this, (byte) 21));
                this.G.addListener(new h0(this, (byte) 28));
                this.G.setDuration(250L);
                this.G.setInterpolator(kb.w);
                this.G.start();
            } else {
                this.H = this.I;
                invalidate();
            }
            Object parent = getParent();
            if (parent instanceof View) {
                WeakHashMap weakHashMap = jrc.a;
                zqc.c((View) parent);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return j(motionEvent.getX(), motionEvent.getY(), motionEvent.getAction()) || super.onTouchEvent(motionEvent);
    }

    public void setCurrentAccount(int i) {
        if (this.x != i) {
            this.x = i;
            o(false);
            invalidate();
        }
    }

    public void setNavigationBarColor(int i) {
        i(i, true);
    }

    public void setupTab(ez0 ez0Var) {
        int a = this.r.a(this.n, false);
        float d = this.w.d(this.s);
        ez0Var.w = 0.0f;
        boolean z = d > 0.5f;
        ez0Var.m = a;
        ez0Var.o = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        return true;
    }
}
