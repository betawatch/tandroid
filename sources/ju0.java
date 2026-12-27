// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ju0 extends FrameLayout implements q6f, yu5 {
    public boolean H;
    public boolean I;
    public boolean J;
    public final int a;
    public final long b;
    public final bqd c;
    public final fu0 d;
    public final r6f e;
    public final le f;
    public final wb h;
    public final FrameLayout n;
    public final y71 r;
    public final int s;
    public m6f w;
    public final Rect x;
    public int y;

    public ju0(Context context, int i, long j, bqd bqdVar, fu0 fu0Var) {
        super(context);
        this.x = new Rect();
        this.I = true;
        this.a = i;
        this.b = j;
        this.c = bqdVar;
        this.d = fu0Var;
        this.e = new r6f(this, an.p);
        this.s = fqd.u0(fqd.X5, bqdVar);
        le leVar = new le(context, fu0Var);
        this.f = leVar;
        leVar.setFillViewport(true);
        leVar.setVerticalScrollBarEnabled(false);
        leVar.setOverScrollMode(2);
        wb wbVar = new wb((byte) 2, context, this);
        this.h = wbVar;
        leVar.addView(wbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(leVar, hyg.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        y71 g = uwb.g(24, bqdVar, context, true);
        this.r = g;
        g.setOnClickListener(new j1(this, (byte) 24));
        frameLayout.addView(g, hyg.d(-1, 48.0f, q28.D1, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, hyg.e(-1, -2, 80));
        j();
    }

    @Override // yu5
    public final void a(mxb mxbVar, RectF rectF) {
        mxbVar.b = true;
    }

    @Override // q6f
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        m6f m6fVar = this.w;
        if (m6fVar != null) {
            c6f g = g6f.g(m6fVar);
            if (g != null) {
                g.p = null;
            }
            m6f m6fVar2 = this.w;
            c6f g2 = g6f.g(m6fVar2);
            if (g2 != null && g2.o) {
                g6f.i();
                g2.p = null;
                g6f.a.remove(g2.a);
                m6fVar2.n();
                m6fVar2.f = null;
                m6fVar2.g = null;
                m6fVar2.d = null;
                g6f.E();
            }
            this.w = null;
        }
        this.e.r();
    }

    @Override // yu5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.drawColor(this.s);
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            wb wbVar = this.h;
            int left = wbVar.getLeft();
            le leVar = this.f;
            canvas.translate(left - leVar.getScrollX(), wbVar.getTop() - leVar.getScrollY());
            this.e.c(canvas, wbVar.getWidth());
            canvas.restore();
        }
    }

    public final void f() {
        String d;
        if (this.J || this.w == null || !this.H || !this.I || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        this.J = true;
        this.w.m(getWidth());
        i();
        m6f m6fVar = this.w;
        int[] iArr = x6f.a;
        bqd bqdVar = this.c;
        boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("colorScheme", a ? "dark" : "light");
            JSONObject u = nz0.u(bqdVar, true);
            if (u != null) {
                jSONObject.put("params", u);
            }
            JSONObject f = x6f.f();
            f.put("padding", "8px 16px");
            jSONObject.put("text", f);
            d = jSONObject.toString();
        } catch (Exception e) {
            lk4.g(e, true);
            d = x6f.d(a);
        }
        m6fVar.k(d);
        m6f m6fVar2 = this.w;
        r6f r6fVar = this.e;
        r6fVar.b(m6fVar2);
        r6fVar.q(true);
        c6f g = g6f.g(this.w);
        if (g != null) {
            g.p = this;
        }
        g6f.u(this.w);
        wb wbVar = this.h;
        wbVar.requestLayout();
        wbVar.invalidate();
    }

    public final void g() {
        if (this.J) {
            this.J = false;
            r6f r6fVar = this.e;
            r6fVar.q(false);
            r6fVar.r();
            m6f m6fVar = this.w;
            if (m6fVar != null) {
                g6f.r(m6fVar);
            }
        }
    }

    public View getBottomBar() {
        return this.n;
    }

    public View getWidgetView() {
        return this.h;
    }

    @Override // q6f
    public final void h() {
        this.h.invalidate();
        this.d.a();
    }

    public final void i() {
        if (this.w == null || getHeight() <= 0) {
            return;
        }
        float f = an.p;
        float M = an.M(72.0f);
        m6f m6fVar = this.w;
        Rect rect = this.x;
        float f2 = rect.top / f;
        float f3 = rect.bottom / f;
        float f4 = rect.left / f;
        float f5 = rect.right / f;
        float f6 = this.y / f;
        float f7 = M / f;
        float height = getHeight() / f;
        synchronized (m6fVar) {
            String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(f7), Float.valueOf(height));
            if (format.equals(m6fVar.w)) {
                return;
            }
            m6fVar.w = format;
            m6fVar.x = true;
            an.h3(new l6f(m6fVar, (byte) 1));
        }
    }

    public final void j() {
        String M0;
        fu0 fu0Var = this.d;
        iu0 iu0Var = fu0Var.a;
        TLRPC.Dialog U0 = iu0Var.getMessagesController().U0(iu0Var.a);
        if (U0 == null || U0.top_message == 0 || fu0Var.a.m0()) {
            M0 = oo6.M0(2131744368, null);
        } else {
            iu0 iu0Var2 = fu0Var.a;
            TLRPC.User b2 = iu0Var2.getMessagesController().b2(Long.valueOf(iu0Var2.a));
            M0 = (b2 == null || !b2.bot_has_main_app) ? oo6.M0(2131752955, null) : oo6.M0(2131746272, null);
        }
        this.r.i(M0, false, true);
    }

    @Override // q6f
    public final void k() {
        this.h.requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H = true;
        f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = false;
        g();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m6f m6fVar = this.w;
        if (m6fVar != null && this.J) {
            m6fVar.m(i);
            i();
        }
        an.h3(new f00(this, (byte) 28));
    }

    public void setActive(boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        if (z) {
            f();
        } else {
            g();
        }
    }

    public void setChromeTop(int i) {
        if (this.y == i) {
            return;
        }
        this.y = i;
        i();
    }

    public void setWidget(TL_bots.TL_botProfileWidget tL_botProfileWidget) {
        m6f m6fVar;
        ConcurrentHashMap concurrentHashMap = g6f.a;
        if (tL_botProfileWidget == null || tL_botProfileWidget.payload == null) {
            m6fVar = null;
        } else {
            StringBuilder sb = new StringBuilder("tg-widget:profile/");
            int i = this.a;
            sb.append(i);
            sb.append("/");
            long j = this.b;
            sb.append(j);
            sb.append("/");
            sb.append(Arrays.hashCode(tL_botProfileWidget.payload));
            sb.append("/");
            sb.append(tL_botProfileWidget.can_query ? 1 : 0);
            sb.append(tL_botProfileWidget.background_query ? 1 : 0);
            String sb2 = sb.toString();
            ConcurrentHashMap concurrentHashMap2 = g6f.a;
            c6f c6fVar = (c6f) concurrentHashMap2.get(sb2);
            if (c6fVar == null) {
                c6f c6fVar2 = new c6f(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, c6fVar2);
                ms7 b0 = ms7.b0(c6fVar2.b);
                b0.a.b(new h3f(b0, c6fVar2, (byte) 8));
            } else {
                c6fVar.s = tL_botProfileWidget.public_data_hash;
                g6f.a(c6fVar, g6f.C(tL_botProfileWidget.chat_data), g6f.C(tL_botProfileWidget.public_data));
            }
            m6fVar = g6f.h(sb2);
        }
        if (m6fVar == this.w) {
            return;
        }
        c();
        this.w = m6fVar;
        f();
    }

    @Override // q6f
    public final void d() {
    }

    @Override // q6f
    public void setCursor(String str) {
    }
}
