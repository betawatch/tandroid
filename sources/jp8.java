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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jp8 extends e {
    public static final em3 H = new em3((byte) 2);
    public final bp8 a;
    public final bp8 b;
    public t7 c;
    public a14 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final ip8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public jp8(HashMap hashMap, ArrayList arrayList, int i, boolean z, qx1 qx1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new ip8[2];
        this.a = new bp8(0, null, hashMap, arrayList, i, z, qx1Var, false);
        this.b = new bp8(1, null, hashMap, arrayList, i, z, qx1Var, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        bp8 bp8Var = this.a;
        if (bp8Var != null) {
            bp8Var.addThemeColorKeys(hashSet);
        }
        bp8 bp8Var2 = this.b;
        if (bp8Var2 != null) {
            bp8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ip8[] ip8VarArr;
        hrd.h(fqd.b5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = fqd.d5;
        hrd.l(aVar, 5, i, null);
        hrd.l(this.actionBar, 1, i, null);
        hrd.l(this.actionBar, 3, fqd.C5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        ww5 ww5Var = this.parentLayout;
        if (ww5Var != null && ((ActionBarLayout) ww5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(an.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new r46(this, (byte) 21));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new h40(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(oo6.M0(2131745323, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        hrd.X(searchField, i, null);
        hrd.v(searchField, i, null);
        hrd.D(searchField, fqd.Ge, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = fqd.S9;
        int i3 = fqd.T9;
        scrollSlidingTextTabStrip2.P = i2;
        scrollSlidingTextTabStrip2.Q = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, hyg.e(-1, 44, 83));
        this.h.setDelegate(new jc5(this, (byte) 18));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        hp8 hp8Var = new hp8(this, context);
        this.fragmentView = hp8Var;
        hp8Var.setWillNotDraw(false);
        bp8 bp8Var = this.a;
        bp8Var.setParentFragment(this);
        a14 a14Var = bp8Var.h0;
        this.d = a14Var;
        a14Var.setSizeNotifierLayout(hp8Var);
        int i4 = 0;
        while (i4 < 4) {
            View view = i4 != 0 ? i4 != 1 ? i4 != 2 ? bp8Var.g0 : bp8Var.f0 : bp8Var.e0 : bp8Var.d0;
            ((ViewGroup) view.getParent()).removeView(view);
            i4++;
        }
        FrameLayout frameLayout = bp8Var.d0;
        ye6 ye6Var = bp8Var.e0;
        wb wbVar = bp8Var.f0;
        View view2 = bp8Var.g0;
        a14 a14Var2 = bp8Var.h0;
        bp8 bp8Var2 = this.b;
        bp8Var2.d0 = frameLayout;
        bp8Var2.e0 = ye6Var;
        bp8Var2.h0 = a14Var2;
        bp8Var2.f0 = wbVar;
        bp8Var2.g0 = view2;
        bp8Var2.u0 = false;
        bp8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            ip8VarArr = this.n;
            if (i5 >= ip8VarArr.length) {
                break;
            }
            ip8 ip8Var = new ip8(this, context);
            ip8VarArr[i5] = ip8Var;
            float f2 = f;
            hp8Var.addView(ip8Var, hyg.c(-1.0f, -1));
            if (i5 == 0) {
                ip8 ip8Var2 = ip8VarArr[i5];
                ip8Var2.a = bp8Var;
                ip8Var2.d = bp8Var.O;
            } else if (i5 == 1) {
                ip8 ip8Var3 = ip8VarArr[i5];
                ip8Var3.a = bp8Var2;
                ip8Var3.d = bp8Var2.O;
                ip8Var3.setVisibility(8);
            }
            ip8VarArr[i5].d.setScrollingTouchSlop(1);
            ip8 ip8Var4 = ip8VarArr[i5];
            ip8Var4.b = (FrameLayout) ip8Var4.a.getFragmentView();
            ip8VarArr[i5].d.setClipToPadding(false);
            ip8 ip8Var5 = ip8VarArr[i5];
            ip8Var5.c = ip8Var5.a.getActionBar();
            ip8 ip8Var6 = ip8VarArr[i5];
            ip8Var6.addView(ip8Var6.b, hyg.c(-1.0f, -1));
            ip8 ip8Var7 = ip8VarArr[i5];
            ip8Var7.addView(ip8Var7.c, hyg.c(-2.0f, -1));
            ip8VarArr[i5].c.setVisibility(8);
            ip8VarArr[i5].d.setOnScrollListener(new bm1(this, ip8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        hp8Var.addView(this.actionBar, hyg.c(-2.0f, -1));
        hp8Var.addView(bp8Var.d0, hyg.e(-1, 48, 83));
        hp8Var.addView(bp8Var.e0, hyg.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        hp8Var.addView(bp8Var.f0, hyg.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, oo6.M0(2131748912, null), null);
            this.h.a(1, oo6.M0(2131750348, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(an.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                ip8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        w0(false);
        this.e = this.h.getCurrentTabId() == this.h.getFirstTabId();
        if (an.B(fqd.v0(null, fqd.b5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | TLObject.FLAG_13);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b5));
        arrayList.add(new jrd(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Ge));
        arrayList.add(new jrd(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.d5));
        int i = fqd.S9;
        arrayList.add(new jrd(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.T9));
        arrayList.add(new jrd(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.C5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (ird) null, i));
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
        bp8 bp8Var = this.a;
        if (bp8Var != null) {
            bp8Var.onConfigurationChanged(configuration);
        }
        bp8 bp8Var2 = this.b;
        if (bp8Var2 != null) {
            bp8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        bp8 bp8Var = this.a;
        if (bp8Var != null) {
            bp8Var.onFragmentDestroy();
        }
        bp8 bp8Var2 = this.b;
        if (bp8Var2 != null) {
            bp8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        bp8 bp8Var = this.a;
        if (bp8Var != null) {
            bp8Var.onPause();
        }
        bp8 bp8Var2 = this.b;
        if (bp8Var2 != null) {
            bp8Var2.onPause();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        t7 t7Var = this.c;
        if (t7Var != null) {
            t7Var.G(true);
            getParentActivity().getWindow().setSoftInputMode(32);
        }
        bp8 bp8Var = this.a;
        if (bp8Var != null) {
            bp8Var.onResume();
        }
        bp8 bp8Var2 = this.b;
        if (bp8Var2 != null) {
            bp8Var2.onResume();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            t7 t7Var = this.c;
            if (t7Var != null && t7Var.getSearchField() != null) {
                this.c.getSearchField().setCursorColor(fqd.v0(null, fqd.d5, false));
            }
            if (this.fragmentView != null) {
                boolean z = an.B(fqd.v0(null, fqd.b5, false)) >= 0.721f;
                int systemUiVisibility = this.fragmentView.getSystemUiVisibility();
                int i = z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193);
                if (i != systemUiVisibility) {
                    this.fragmentView.setSystemUiVisibility(i);
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        try {
            bp8 bp8Var = this.a;
            if (bp8Var != null && bp8Var.fragmentView != null) {
                bp8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
        try {
            bp8 bp8Var2 = this.b;
            if (bp8Var2 == null || bp8Var2.fragmentView == null) {
                return;
            }
            bp8Var2.onThemeColorsChanged();
        } catch (Exception e3) {
            lk4.g(e3, true);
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
            ip8[] ip8VarArr = this.n;
            if (i >= ip8VarArr.length) {
                this.fragmentView.invalidate();
                return;
            } else {
                ip8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            }
        }
    }

    public final void w0(boolean z) {
        ip8[] ip8VarArr;
        int i = 0;
        while (true) {
            ip8VarArr = this.n;
            if (i >= ip8VarArr.length) {
                break;
            }
            ip8VarArr[i].d.I0();
            i++;
        }
        ip8VarArr[z ? 1 : 0].d.getAdapter();
        ip8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((vh6) ip8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }
}
