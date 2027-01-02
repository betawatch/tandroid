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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dd implements o37 {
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
    public final bka c;
    public final ave d;
    public final ll2 e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public boolean h;
    public Drawable n;
    public final int[] r = new int[2];
    public int s = TLObject.FLAG_31;
    public final gc w = new gc(this, 0);
    public ViewTreeObserver x;
    public final oc y;

    public dd(int i, View view, ll2 ll2Var, ave aveVar) {
        this.a = i;
        this.b = view;
        this.e = ll2Var;
        this.c = (bka) ll2Var.b;
        this.d = aveVar;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 4, aveVar, view.getContext());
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
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(zcVar, f2i.o(jq7.m4, -2));
    }

    public static wfd e(String str, ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (TextUtils.equals(((wfd) arrayList.get(i)).id, str)) {
                return (wfd) arrayList.get(i);
            }
        }
        return null;
    }

    @Override // o37
    public final boolean a() {
        return false;
    }

    @Override // o37
    public final void b(bka bkaVar, t7 t7Var) {
        boolean z;
        boolean z2 = this.h;
        boolean z3 = bkaVar != null;
        this.h = z3;
        float f = z3 ? 0.0f : 1.0f;
        View view = this.b;
        view.setAlpha(f);
        int i = wc.h;
        if (eve.q1(0.06f, eve.u0(eve.Fe, this.d)) != 0 && (z = this.h) != z2) {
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

    @Override // o37
    public final boolean c(t7 t7Var, RectF rectF) {
        View view = this.b;
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        return true;
    }

    @Override // o37
    public final boolean d() {
        return true;
    }

    @Override // o37
    public final boolean f() {
        return false;
    }

    @Override // o37
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // o37
    public final int getButtonsGlassBackgroundColor() {
        return ((tq1) this.e.f).m();
    }

    @Override // o37
    public final rm0 getButtonsGlassColorProvider() {
        return (tq1) this.e.f;
    }

    @Override // o37
    public final int getMenuAnchorTint() {
        int i = wc.h;
        return eve.q1(0.06f, eve.u0(eve.Fe, this.d));
    }

    @Override // o37
    public final int getMenuDimAlpha() {
        return 51;
    }

    @Override // o37
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // o37
    public final rm0 getMenuGlassColorProvider() {
        return (rm0) this.e.e;
    }

    @Override // o37
    public final View getMenuHostView() {
        return this.b;
    }

    @Override // o37
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // o37
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // o37
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // o37
    public final ave getMenuResourcesProvider() {
        return this.d;
    }

    @Override // o37
    public final int getMenuRise() {
        return 0;
    }

    @Override // o37
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // o37
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // o37
    public final View getMenuView() {
        return this.b;
    }

    @Override // o37
    public final bka getOpenMenuOverlay() {
        if (this.h) {
            return this.c;
        }
        return null;
    }

    @Override // o37
    public final boolean h() {
        return true;
    }

    @Override // o37
    public final boolean i() {
        return false;
    }

    @Override // o37
    public final /* synthetic */ float j(RectF rectF) {
        tm6.b(this, rectF);
        return 0.0f;
    }

    @Override // o37
    public final boolean k() {
        return true;
    }

    @Override // o37
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // o37
    public final zm0 m(bka bkaVar) {
        ll2 ll2Var = this.e;
        zm0 c = ((bn0) ll2Var.c).c(bkaVar, null, false);
        c.q((rm0) ll2Var.e);
        qm8.s(c, pm.M(22.0f), 6.0f);
        return c;
    }

    @Override // o37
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
        de2 de2Var = new de2((Object) this, (Object) str2, (byte) 2);
        oc ocVar = this.y;
        ocVar.getClass();
        yzd yzdVar = new yzd();
        yzdVar.provider = str;
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
        }
        yzdVar.query = str2;
        yzdVar.offset = TextUtils.isEmpty(str3) ? null : str3;
        yzdVar.limit = 20;
        this.O = ConnectionsManager.getInstance(ocVar.a).sendRequestTyped(yzdVar, new mc(b), de2Var);
        zcVar.c();
    }

    @Override // o37
    public final void setMenuGlassFrostedProgress(float f) {
        l25 l25Var = (l25) this.e.d;
        if (l25Var != null) {
            l25Var.l(f);
        }
    }
}
