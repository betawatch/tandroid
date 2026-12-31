// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dd implements y57 {
    public final zc H;
    public String I;
    public final ArrayList J;
    public String K;
    public String L;
    public boolean M;
    public boolean N;
    public int O;
    public String P;
    public final ArrayList Q;
    public String R;
    public boolean S;
    public final ArrayList T;
    public final b1 U;
    public final ArrayList V;
    public final int a;
    public final View b;
    public final yoa c;
    public final wue d;
    public final hm2 e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public boolean h;
    public Drawable n;
    public final int[] r = new int[2];
    public int s = TLObject.FLAG_31;
    public final gc w = new gc(this, 0);
    public ViewTreeObserver x;
    public final oc y;

    public dd(int i, View view, hm2 hm2Var, wue wueVar) {
        this.a = i;
        this.b = view;
        this.e = hm2Var;
        this.c = (yoa) hm2Var.b;
        this.d = wueVar;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 4, wueVar, view.getContext());
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.J = new ArrayList();
        this.K = "";
        this.O = -1;
        this.Q = new ArrayList();
        this.T = new ArrayList();
        this.U = new b1(this, (byte) 8);
        this.V = new ArrayList();
        this.y = oc.c(i);
        zc zcVar = new zc(this, view.getContext());
        this.H = zcVar;
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(zcVar, g2i.o(ws7.m4, -2));
    }

    public static tfd e(String str, ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (TextUtils.equals(((tfd) arrayList.get(i)).id, str)) {
                return (tfd) arrayList.get(i);
            }
        }
        return null;
    }

    @Override // y57
    public final boolean a() {
        return false;
    }

    @Override // y57
    public final void b(yoa yoaVar, t7 t7Var) {
        boolean z;
        boolean z2 = this.h;
        boolean z3 = yoaVar != null;
        this.h = z3;
        float f = z3 ? 0.0f : 1.0f;
        View view = this.b;
        view.setAlpha(f);
        int i = wc.h;
        if (ave.q1(0.06f, ave.u0(ave.Fe, this.d)) != 0 && (z = this.h) != z2) {
            if (z) {
                this.n = view.getBackground();
                view.setBackground(null);
            } else {
                Drawable drawable = this.n;
                if (drawable != null) {
                    view.setBackground(drawable);
                    this.n = null;
                }
            }
        }
        ViewTreeObserver viewTreeObserver = this.x;
        gc gcVar = this.w;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.x.removeOnPreDrawListener(gcVar);
            }
            this.x = null;
        }
        if (this.h) {
            int[] iArr = this.r;
            view.getLocationInWindow(iArr);
            this.s = iArr[1];
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            this.x = viewTreeObserver2;
            viewTreeObserver2.addOnPreDrawListener(gcVar);
        }
        if (this.h) {
            return;
        }
        zc zcVar = this.H;
        if (zcVar.a.isFocused()) {
            pm.x1(zcVar.a);
        }
        zcVar.a.clearFocus();
    }

    @Override // y57
    public final boolean c(t7 t7Var, RectF rectF) {
        View view = this.b;
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        return true;
    }

    @Override // y57
    public final boolean d() {
        return true;
    }

    @Override // y57
    public final boolean f() {
        return false;
    }

    @Override // y57
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // y57
    public final int getButtonsGlassBackgroundColor() {
        return ((ar1) this.e.f).j();
    }

    @Override // y57
    public final um0 getButtonsGlassColorProvider() {
        return (ar1) this.e.f;
    }

    @Override // y57
    public final int getMenuAnchorTint() {
        int i = wc.h;
        return ave.q1(0.06f, ave.u0(ave.Fe, this.d));
    }

    @Override // y57
    public final int getMenuDimAlpha() {
        return 51;
    }

    @Override // y57
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // y57
    public final um0 getMenuGlassColorProvider() {
        return (um0) this.e.e;
    }

    @Override // y57
    public final View getMenuHostView() {
        return this.b;
    }

    @Override // y57
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // y57
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // y57
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // y57
    public final wue getMenuResourcesProvider() {
        return this.d;
    }

    @Override // y57
    public final int getMenuRise() {
        return 0;
    }

    @Override // y57
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // y57
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // y57
    public final View getMenuView() {
        return this.b;
    }

    @Override // y57
    public final yoa getOpenMenuOverlay() {
        if (this.h) {
            return this.c;
        }
        return null;
    }

    @Override // y57
    public final boolean h() {
        return true;
    }

    @Override // y57
    public final boolean i() {
        return false;
    }

    @Override // y57
    public final /* synthetic */ float j(RectF rectF) {
        zo6.b(this, rectF);
        return 0.0f;
    }

    @Override // y57
    public final boolean k() {
        return true;
    }

    @Override // y57
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // y57
    public final cn0 m(yoa yoaVar) {
        hm2 hm2Var = this.e;
        cn0 c = ((en0) hm2Var.c).c(yoaVar, null, false);
        c.q((um0) hm2Var.e);
        qp8.s(c, pm.M(22.0f), 6.0f);
        return c;
    }

    @Override // y57
    public final boolean n() {
        return false;
    }

    public final void o(boolean z) {
        String str;
        zc zcVar = this.H;
        byte b = 0;
        if (z) {
            pm.r(this.U);
            if (this.O >= 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
                this.O = -1;
            }
            ArrayList arrayList = this.J;
            arrayList.clear();
            this.L = null;
            this.M = false;
            this.N = false;
            if (TextUtils.isEmpty(this.K)) {
                ArrayList arrayList2 = this.Q;
                if (!arrayList2.isEmpty()) {
                    arrayList.addAll(arrayList2);
                    this.L = this.R;
                    this.M = this.S;
                    zcVar.c();
                    return;
                }
            }
        }
        if (this.N || this.M || (str = this.I) == null) {
            return;
        }
        this.N = true;
        String str2 = this.K;
        String str3 = this.L;
        ye2 ye2Var = new ye2((Object) this, (Object) str2, (byte) 2);
        oc ocVar = this.y;
        ocVar.getClass();
        tzd tzdVar = new tzd();
        tzdVar.provider = str;
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
        }
        tzdVar.query = str2;
        tzdVar.offset = TextUtils.isEmpty(str3) ? null : str3;
        tzdVar.limit = 20;
        this.O = ConnectionsManager.getInstance(ocVar.a).sendRequestTyped(tzdVar, new mc(b), ye2Var);
        zcVar.c();
    }

    @Override // y57
    public final void setMenuGlassFrostedProgress(float f) {
        h45 h45Var = (h45) this.e.d;
        if (h45Var != null) {
            h45Var.l(f);
        }
    }
}
