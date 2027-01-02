// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ec8 extends e {
    public static final og3 H = new og3((byte) 2);
    public final wb8 a;
    public final wb8 b;
    public t7 c;
    public zu3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final dc8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public ec8(HashMap hashMap, ArrayList arrayList, int i, boolean z, ku1 ku1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new dc8[2];
        this.a = new wb8(0, null, hashMap, arrayList, i, z, ku1Var, false);
        this.b = new wb8(1, null, hashMap, arrayList, i, z, ku1Var, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        wb8 wb8Var = this.a;
        if (wb8Var != null) {
            wb8Var.addThemeColorKeys(hashSet);
        }
        wb8 wb8Var2 = this.b;
        if (wb8Var2 != null) {
            wb8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        dc8[] dc8VarArr;
        fwe.h(eve.b5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = eve.d5;
        byte b = 5;
        fwe.l(aVar, 5, i, null);
        fwe.l(this.actionBar, 1, i, null);
        fwe.l(this.actionBar, 3, eve.C5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(pm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 27));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
        a.O();
        a.L = new m30(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(md6.M0(2131745290, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        fwe.X(searchField, i, null);
        fwe.v(searchField, i, null);
        fwe.D(searchField, eve.Ge, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = eve.S9;
        int i3 = eve.T9;
        scrollSlidingTextTabStrip2.P = i2;
        scrollSlidingTextTabStrip2.Q = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, f2i.e(-1, 44, 83));
        this.h.setDelegate(new vm7(this, b));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        cc8 cc8Var = new cc8(this, context);
        this.fragmentView = cc8Var;
        cc8Var.setWillNotDraw(false);
        wb8 wb8Var = this.a;
        wb8Var.setParentFragment(this);
        zu3 zu3Var = wb8Var.h0;
        this.d = zu3Var;
        zu3Var.setSizeNotifierLayout(cc8Var);
        int i4 = 0;
        while (i4 < 4) {
            View view = i4 != 0 ? i4 != 1 ? i4 != 2 ? wb8Var.g0 : wb8Var.f0 : wb8Var.e0 : wb8Var.d0;
            ((ViewGroup) view.getParent()).removeView(view);
            i4++;
        }
        FrameLayout frameLayout = wb8Var.d0;
        ks5 ks5Var = wb8Var.e0;
        wb wbVar = wb8Var.f0;
        View view2 = wb8Var.g0;
        zu3 zu3Var2 = wb8Var.h0;
        wb8 wb8Var2 = this.b;
        wb8Var2.d0 = frameLayout;
        wb8Var2.e0 = ks5Var;
        wb8Var2.h0 = zu3Var2;
        wb8Var2.f0 = wbVar;
        wb8Var2.g0 = view2;
        wb8Var2.u0 = false;
        wb8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            dc8VarArr = this.n;
            if (i5 >= dc8VarArr.length) {
                break;
            }
            dc8 dc8Var = new dc8(this, context);
            dc8VarArr[i5] = dc8Var;
            float f2 = f;
            cc8Var.addView(dc8Var, f2i.c(-1.0f, -1));
            if (i5 == 0) {
                dc8 dc8Var2 = dc8VarArr[i5];
                dc8Var2.a = wb8Var;
                dc8Var2.d = wb8Var.O;
            } else if (i5 == 1) {
                dc8 dc8Var3 = dc8VarArr[i5];
                dc8Var3.a = wb8Var2;
                dc8Var3.d = wb8Var2.O;
                dc8Var3.setVisibility(8);
            }
            dc8VarArr[i5].d.setScrollingTouchSlop(1);
            dc8 dc8Var4 = dc8VarArr[i5];
            dc8Var4.b = (FrameLayout) dc8Var4.a.getFragmentView();
            dc8VarArr[i5].d.setClipToPadding(false);
            dc8 dc8Var5 = dc8VarArr[i5];
            dc8Var5.c = dc8Var5.a.getActionBar();
            dc8 dc8Var6 = dc8VarArr[i5];
            dc8Var6.addView(dc8Var6.b, f2i.c(-1.0f, -1));
            dc8 dc8Var7 = dc8VarArr[i5];
            dc8Var7.addView(dc8Var7.c, f2i.c(-2.0f, -1));
            dc8VarArr[i5].c.setVisibility(8);
            dc8VarArr[i5].d.setOnScrollListener(new tj1(this, dc8VarArr[i5].d.getOnScrollListener(), (byte) 7));
            i5++;
            f = f2;
        }
        float f3 = f;
        cc8Var.addView(this.actionBar, f2i.c(-2.0f, -1));
        cc8Var.addView(wb8Var.d0, f2i.e(-1, 48, 83));
        cc8Var.addView(wb8Var.e0, f2i.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        cc8Var.addView(wb8Var.f0, f2i.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, md6.M0(2131748912, null), null);
            this.h.a(1, md6.M0(2131750348, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(pm.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                dc8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        w0(false);
        this.e = this.h.getCurrentTabId() == this.h.getFirstTabId();
        if (pm.B(eve.v0(null, eve.b5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | TLObject.FLAG_13);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b5));
        arrayList.add(new hwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Ge));
        arrayList.add(new hwe(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.d5));
        int i = eve.S9;
        arrayList.add(new hwe(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.T9));
        arrayList.add(new hwe(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.C5));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (gwe) null, i));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.e;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        wb8 wb8Var = this.a;
        if (wb8Var != null) {
            wb8Var.onConfigurationChanged(configuration);
        }
        wb8 wb8Var2 = this.b;
        if (wb8Var2 != null) {
            wb8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        wb8 wb8Var = this.a;
        if (wb8Var != null) {
            wb8Var.onFragmentDestroy();
        }
        wb8 wb8Var2 = this.b;
        if (wb8Var2 != null) {
            wb8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        wb8 wb8Var = this.a;
        if (wb8Var != null) {
            wb8Var.onPause();
        }
        wb8 wb8Var2 = this.b;
        if (wb8Var2 != null) {
            wb8Var2.onPause();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        t7 t7Var = this.c;
        if (t7Var != null) {
            t7Var.H(true);
            getParentActivity().getWindow().setSoftInputMode(32);
        }
        wb8 wb8Var = this.a;
        if (wb8Var != null) {
            wb8Var.onResume();
        }
        wb8 wb8Var2 = this.b;
        if (wb8Var2 != null) {
            wb8Var2.onResume();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            t7 t7Var = this.c;
            if (t7Var != null && t7Var.getSearchField() != null) {
                this.c.getSearchField().setCursorColor(eve.v0(null, eve.d5, false));
            }
            if (this.fragmentView != null) {
                boolean z = pm.B(eve.v0(null, eve.b5, false)) >= 0.721f;
                int systemUiVisibility = this.fragmentView.getSystemUiVisibility();
                int i = z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193);
                if (i != systemUiVisibility) {
                    this.fragmentView.setSystemUiVisibility(i);
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        try {
            wb8 wb8Var = this.a;
            if (wb8Var != null && wb8Var.fragmentView != null) {
                wb8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
        try {
            wb8 wb8Var2 = this.b;
            if (wb8Var2 == null || wb8Var2.fragmentView == null) {
                return;
            }
            wb8Var2.onThemeColorsChanged();
        } catch (Exception e3) {
            xc4.g(e3, true);
        }
    }

    public final void u0(String str) {
        this.c.getSearchField().setText(str);
        this.c.getSearchField().setSelection(str.length());
        this.actionBar.H();
    }

    public final void v0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            dc8[] dc8VarArr = this.n;
            if (i >= dc8VarArr.length) {
                this.fragmentView.invalidate();
                return;
            } else {
                dc8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            }
        }
    }

    public final void w0(boolean z) {
        dc8[] dc8VarArr;
        int i = 0;
        while (true) {
            dc8VarArr = this.n;
            if (i >= dc8VarArr.length) {
                break;
            }
            dc8VarArr[i].d.I0();
            i++;
        }
        dc8VarArr[z ? 1 : 0].d.getAdapter();
        dc8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((h66) dc8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }
}
