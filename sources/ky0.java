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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ky0 extends FrameLayout {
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
    public final iy0 e;
    public int f;
    public final kl h;
    public int n;
    public final kl r;
    public boolean s;
    public final lm w;
    public int x;
    public boolean y;

    public ky0(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        q53 q53Var = q53.h;
        this.h = new kl(this, 200L, q53Var, 0);
        this.r = new kl(this, 200L, q53Var, 0);
        this.w = new lm(this, 0L, 200L, q53Var);
        this.x = dgc.t0;
        this.F = new RectF();
        this.J = new HashSet();
        this.K = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(etb.w0(null, etb.a7, false));
        iy0 iy0Var = new iy0(this, this);
        this.e = iy0Var;
        pmc.l(this, iy0Var);
        n();
        o(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TextPaint getTextPaint() {
        if (N == null) {
            TextPaint textPaint = new TextPaint(1);
            N = textPaint;
            textPaint.setTypeface(gl.o());
            N.setTextSize(gl.M(17.0f));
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
        ArrayList<jy0> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        jy0 jy0Var = (jy0) m00.g(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.H1;
        sy0 sy0Var = launchActivity == null ? null : launchActivity.x0;
        if (sy0Var != null && (valueAnimator = sy0Var.d) != null) {
            valueAnimator.cancel();
            sy0Var.d = null;
        }
        if (size == 1 || sy0Var == null) {
            e(jy0Var);
        } else {
            sy0Var.f();
        }
    }

    public final hy0 c(jy0 jy0Var) {
        ArrayList<hy0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabDrawables.size(); i++) {
            if (tabDrawables.get(i).a == jy0Var) {
                return tabDrawables.get(i);
            }
        }
        return null;
    }

    public final void d(RectF rectF, float f) {
        rectF.set(gl.M(4.0f), (getHeight() - gl.M(4.0f)) - gl.M(50.0f), getWidth() - gl.M(4.0f), getHeight() - gl.M(4.0f));
        rectF.offset(0.0f, (-gl.M(8.0f)) * f);
        float S1 = gl.S1(1.0f, 0.95f, Math.abs(f));
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float width = rectF.width();
        float height = rectF.height();
        float f2 = (width / 2.0f) * S1;
        rectF.left = centerX - f2;
        rectF.right = centerX + f2;
        float f3 = (height / 2.0f) * S1;
        rectF.top = centerY - f3;
        rectF.bottom = centerY + f3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        getTabs();
        ArrayList<hy0> tabDrawables = getTabDrawables();
        if (this.H > 0.0f) {
            this.a.setColor(this.h.a(this.f, false));
            super.dispatchDraw(canvas);
            int a = this.r.a(this.n, false);
            float d = this.w.d(this.s);
            if (this.b) {
                int i = 0;
                while (i < tabDrawables.size()) {
                    hy0 hy0Var = tabDrawables.get(i);
                    float c = hy0Var.c();
                    float b = hy0Var.b();
                    if (b <= 0.0f || c > 1.99f) {
                        canvas2 = canvas;
                    } else {
                        RectF rectF = this.F;
                        d(rectF, c);
                        hy0Var.w = 0.0f;
                        boolean z = d > 0.5f;
                        hy0Var.m = a;
                        hy0Var.o = z;
                        canvas2 = canvas;
                        hy0Var.a(gl.M(18.0f), b, 1.0f, canvas2, rectF);
                    }
                    i++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        iy0 iy0Var;
        if (!this.b || getTabs().isEmpty() || (iy0Var = this.e) == null || !iy0Var.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final void e(jy0 jy0Var) {
        ov1 ov1Var;
        as1 as1Var;
        e Q = LaunchActivity.Q();
        if (Q == null || Q.getParentActivity() == null) {
            return;
        }
        boolean z = Q instanceof ov1;
        if (z && (as1Var = (ov1Var = (ov1) Q).a0) != null) {
            as1Var.V();
            ov1Var.a0.O0(true, false, true);
        }
        if (jy0Var.J == null) {
            new y0(this, jy0Var, (byte) 8).a(Q);
            if (jy0Var.C) {
                if (z && ((ov1) Q).a() == jy0Var.a.c) {
                    return;
                }
                this.c = true;
                gl.e3(new fv0(this, Q, ov1.ga(jy0Var.a.c), (byte) 3), 220L);
                return;
            }
            return;
        }
        e sheetFragment = this.d.getSheetFragment();
        o oVar = jy0Var.J;
        rw rwVar = oVar.L;
        ey0.a(rwVar);
        sheetFragment.addSheet(rwVar);
        qw qwVar = rwVar.c;
        rwVar.h = false;
        rwVar.n = false;
        ValueAnimator valueAnimator = rwVar.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = rwVar.F;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        rwVar.y = 0.0f;
        rwVar.x = 0.0f;
        rwVar.r();
        rwVar.A();
        qwVar.invalidate();
        qwVar.requestLayout();
        oVar.W(sheetFragment.getParentActivity(), sheetFragment);
        rwVar.q(sheetFragment);
        rwVar.o();
        h(this.x, jy0Var, false);
    }

    public final void f() {
        ArrayList<jy0> tabs = getTabs();
        ArrayList<hy0> tabDrawables = getTabDrawables();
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

    public final void g(jy0 jy0Var, vhc vhcVar) {
        String str;
        if (jy0Var == null) {
            vhcVar.a(Boolean.TRUE);
            return;
        }
        if (!jy0Var.y) {
            h(this.x, jy0Var, true);
            vhcVar.a(Boolean.TRUE);
            return;
        }
        TLRPC.User X1 = fg7.s1(jy0Var.a.a).X1(Long.valueOf(jy0Var.a.c));
        if (X1 != null) {
            str = pw2.m(0, X1.first_name, X1.last_name);
        } else {
            z4d z4dVar = jy0Var.a;
            str = z4dVar.g == 6 ? z4dVar.e : null;
        }
        boolean[] zArr = {false};
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = ue6.M0(2131752890, null);
        alertDialog$Builder.j(ue6.M0(2131752889, null), new wg(this, zArr, jy0Var, vhcVar, r9));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new he(zArr, (Object) vhcVar, (Object) r9, (byte) 8));
        hd[] hdVarArr = {hdVar};
        hdVar.setOnDismissListener(new fy0(zArr, vhcVar));
        hdVarArr[0].show();
        cub.X((TextView) hdVarArr[0].c(-1), etb.q7, null);
    }

    public Paint getBackgroundPaint() {
        return this.a;
    }

    public int getExpandedHeight() {
        int size = getTabs().size();
        if (size == 0) {
            return 0;
        }
        return size == 1 ? gl.M(60.0f) : gl.M(68.0f);
    }

    public ArrayList<hy0> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = M;
        ArrayList<hy0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList != null) {
            return arrayList;
        }
        Integer valueOf2 = Integer.valueOf(i);
        ArrayList<hy0> arrayList2 = new ArrayList<>();
        hashMap.put(valueOf2, arrayList2);
        return arrayList2;
    }

    public ArrayList<jy0> getTabs() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = L;
        ArrayList<jy0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList != null) {
            return arrayList;
        }
        Integer valueOf2 = Integer.valueOf(i);
        ArrayList<jy0> arrayList2 = new ArrayList<>();
        hashMap.put(valueOf2, arrayList2);
        return arrayList2;
    }

    public final boolean h(int i, jy0 jy0Var, boolean z) {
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
        arrayList.remove(jy0Var);
        if (z) {
            jy0Var.a();
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            hy0 hy0Var = (hy0) arrayList3.get(i2);
            int indexOf = arrayList.indexOf(hy0Var.a);
            hy0Var.d = indexOf;
            if (indexOf >= 0) {
                hy0Var.c = indexOf;
            }
        }
        n();
        gl.e3(new fv0(this, arrayList3, jy0Var, (byte) 4), 320L);
        o(true);
        invalidate();
        iy0 iy0Var = this.e;
        if (iy0Var != null) {
            iy0Var.i();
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
            int v = etb.v(i, etb.p1((gl.B(i) > 0.721f ? 1 : (gl.B(i) == 0.721f ? 0 : -1)) < 0 ? 0.08f : 0.75f, -1));
            this.n = v;
            this.s = gl.B(v) < 0.721f;
            if (!z) {
                this.h.a(this.f, true);
                this.r.a(this.n, true);
                this.w.f(this.s, true);
            }
            invalidate();
        }
    }

    public final boolean j(float f, float f2, int i) {
        ArrayList<jy0> tabs = getTabs();
        ArrayList<hy0> tabDrawables = getTabDrawables();
        if (this.b) {
            jy0 jy0Var = tabs.isEmpty() ? null : tabs.get(0);
            hy0 c = c(jy0Var);
            if (c != null) {
                rf0 rf0Var = c.l;
                float c2 = c.c();
                RectF rectF = this.F;
                d(rectF, c2);
                byte b = 2;
                if (i == 0 || i == 2) {
                    boolean contains = rf0Var.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    this.E = !contains && rectF.contains(f, f2);
                    rf0Var.setState(this.y ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : new int[0]);
                } else if (i == 1 || i == 3) {
                    if (this.E && i == 1) {
                        b();
                    } else if (this.y && i == 1) {
                        g(jy0Var, new mm0(b));
                    }
                    this.y = false;
                    this.E = false;
                    rf0Var.setState(new int[0]);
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

    public final jy0 k(z77 z77Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        if (z77Var == null || (message = z77Var.k) == null || (messageMedia = message.media) == null || (webPage = messageMedia.webpage) == null) {
            return null;
        }
        return m(webPage);
    }

    public final jy0 l(z4d z4dVar) {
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
            jy0 jy0Var = (jy0) arrayList.get(i);
            if (z4dVar.equals(jy0Var.a)) {
                e(jy0Var);
                return jy0Var;
            }
        }
        return null;
    }

    public final jy0 m(TLRPC.WebPage webPage) {
        if (webPage == null) {
            return null;
        }
        ArrayList<jy0> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            jy0 jy0Var = tabs.get(i);
            o oVar = jy0Var.J;
            if (oVar != null && !oVar.e0.isEmpty()) {
                Object g = m00.g(1, jy0Var.J.e0);
                if ((g instanceof TLRPC.WebPage) && ((TLRPC.WebPage) g).id == webPage.id) {
                    e(jy0Var);
                    return jy0Var;
                }
            }
        }
        return null;
    }

    public final void n() {
        CharSequence m;
        ArrayList<jy0> tabs = getTabs();
        ArrayList<hy0> tabDrawables = getTabDrawables();
        CharSequence charSequence = null;
        for (int i = 0; i < tabDrawables.size(); i++) {
            hy0 hy0Var = tabDrawables.get(i);
            if (tabs.size() <= 1 || hy0Var.c != 0) {
                m = yw3.m(hy0Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                hy0Var.v = null;
            } else {
                m = yw3.m(ue6.G(tabs.size() - 1, "BotMoreTabs", hy0Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    hy0Var.v = null;
                } else {
                    hy0Var.v = new upb(m, 17.0f, gl.o());
                }
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(ue6.a0(null, null, 2131754744, ""));
        } else {
            setImportantForAccessibility(1);
            if (charSequence == null) {
                charSequence = "";
            }
            setContentDescription(ue6.a0(null, null, 2131754744, charSequence));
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
                this.G.setInterpolator(gb.w);
                this.G.start();
            } else {
                this.H = this.I;
                invalidate();
            }
            Object parent = getParent();
            if (parent instanceof View) {
                WeakHashMap weakHashMap = pmc.a;
                fmc.c((View) parent);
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

    public void setupTab(hy0 hy0Var) {
        int a = this.r.a(this.n, false);
        float d = this.w.d(this.s);
        hy0Var.w = 0.0f;
        boolean z = d > 0.5f;
        hy0Var.m = a;
        hy0Var.o = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        return true;
    }
}
