// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hm3 extends e {
    public static final em3 y = new em3((byte) 0);
    public yp3 a;
    public ContactsActivity b;
    public t7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public gm3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
        hashSet.add(Integer.valueOf(fqd.X5));
        yp3 yp3Var = this.a;
        if (yp3Var != null) {
            yp3Var.addThemeColorKeys(hashSet);
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.addThemeColorKeys(hashSet);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        float f;
        ContactsActivity contactsActivity = this.b;
        yp3 yp3Var = this.a;
        gm3[] gm3VarArr = this.f;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setTitle(oo6.M0(2131753641, null));
        ww5 ww5Var = this.parentLayout;
        if (ww5Var != null && ((ActionBarLayout) ww5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(an.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 12));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new h40(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(oo6.M0(2131745398, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, hyg.e(-1, 44, 83));
        this.e.setDelegate(new gk3((Object) this, (byte) 1));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        fm3 fm3Var = new fm3(this, context);
        this.fragmentView = fm3Var;
        fm3Var.setWillNotDraw(false);
        yp3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < gm3VarArr.length) {
            gm3 gm3Var = new gm3(this, context);
            gm3VarArr[i] = gm3Var;
            fm3Var.addView(gm3Var, hyg.c(-1.0f, -1));
            if (i == 0) {
                gm3 gm3Var2 = gm3VarArr[i];
                gm3Var2.a = yp3Var;
                f = f2;
                gm3Var2.d = yp3Var.i0[0].a;
                yp3Var.p3();
                fp3 fp3Var = yp3Var.G0;
                gm3Var2.e = fp3Var != null ? fp3Var.e0 : null;
            } else {
                f = f2;
                if (i == 1) {
                    gm3 gm3Var3 = gm3VarArr[i];
                    gm3Var3.a = contactsActivity;
                    gm3Var3.d = contactsActivity.d;
                    gm3Var3.setVisibility(8);
                }
            }
            gm3VarArr[i].d.setScrollingTouchSlop(1);
            gm3 gm3Var4 = gm3VarArr[i];
            gm3Var4.b = (FrameLayout) gm3Var4.a.getFragmentView();
            gm3 gm3Var5 = gm3VarArr[i];
            gm3Var5.c = gm3Var5.a.getActionBar() != null ? gm3VarArr[i].a.getActionBar() : gm3VarArr[i].a.getSimpleActionBar();
            gm3 gm3Var6 = gm3VarArr[i];
            gm3Var6.addView(gm3Var6.b, hyg.c(-1.0f, -1));
            an.F2(gm3VarArr[i].c);
            gm3 gm3Var7 = gm3VarArr[i];
            gm3Var7.addView(gm3Var7.c, hyg.c(-2.0f, -1));
            gm3VarArr[i].c.setVisibility(8);
            int i2 = 0;
            while (i2 < 2) {
                pn9 pn9Var = i2 == 0 ? gm3VarArr[i].d : gm3VarArr[i].e;
                if (pn9Var != null) {
                    pn9Var.setClipToPadding(false);
                    pn9Var.setOnScrollListener(new bm1(this, pn9Var.getOnScrollListener(), (byte) 3));
                }
                i2++;
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        fm3Var.addView(this.actionBar, hyg.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, oo6.M0(2131753644, null), null);
            this.e.a(1, oo6.M0(2131753643, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(an.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                gm3VarArr[0].f = currentTabId;
            }
            this.e.c();
        }
        z0(false);
        this.x = this.e.getCurrentTabId() == this.e.getFirstTabId();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.C8));
        arrayList.add(new jrd(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.D8));
        arrayList.add(new jrd(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.E8));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (ird) null, fqd.F8));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.x;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        yp3 yp3Var = this.a;
        if (yp3Var != null) {
            yp3Var.onFragmentDestroy();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        yp3 yp3Var = this.a;
        if (yp3Var != null) {
            yp3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        yp3 yp3Var = this.a;
        if (yp3Var != null) {
            yp3Var.onResume();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onResume();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            yp3 yp3Var = this.a;
            if (yp3Var != null && yp3Var.fragmentView != null) {
                yp3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity == null || contactsActivity.fragmentView == null) {
                return;
            }
            contactsActivity.onThemeColorsChanged();
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    public final void w0(TLRPC.User user) {
        if (wp7.O2(user)) {
            dl.t0(oo6.M0(2131751028, null), this);
        } else {
            wp7.w1(this.currentAccount).u(user.id);
            dl.t0(oo6.M0(2131743210, null), this);
        }
        finishFragment();
    }

    public final void x0(float f) {
        gm3[] gm3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < gm3VarArr.length; i++) {
            int i2 = (int) f;
            gm3VarArr[i].d.setPinnedSectionOffsetY(i2);
            uca ucaVar = gm3VarArr[i].e;
            if (ucaVar != null) {
                ucaVar.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void y0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = oo6.M0(2131753646, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = an.X2(oo6.a0("AreYouSureBlockContact2", null, 2131754072, a03.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(oo6.M0(2131753647, null), new db2((Object) this, (Object) user, (byte) 25));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                hrd.X(textView, fqd.k7, null);
            }
        }
    }

    public final void z0(boolean z) {
        gm3[] gm3VarArr = this.f;
        for (int i = 0; i < gm3VarArr.length; i++) {
            gm3VarArr[i].d.I0();
            uca ucaVar = gm3VarArr[i].e;
            if (ucaVar != null) {
                ucaVar.I0();
            }
        }
        int i2 = 0;
        while (i2 < 2) {
            pn9 pn9Var = i2 == 0 ? gm3VarArr[z ? 1 : 0].d : gm3VarArr[z ? 1 : 0].e;
            if (pn9Var != null) {
                pn9Var.getAdapter();
                pn9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((vh6) pn9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
            i2++;
        }
    }
}
