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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rg3 extends e {
    public static final og3 y = new og3((byte) 0);
    public dk3 a;
    public ContactsActivity b;
    public t7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public qg3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.X5));
        dk3 dk3Var = this.a;
        if (dk3Var != null) {
            dk3Var.addThemeColorKeys(hashSet);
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
        dk3 dk3Var = this.a;
        qg3[] qg3VarArr = this.f;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setTitle(md6.M0(2131753641, null));
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(pm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 13));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
        a.O();
        a.L = new m30(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(md6.M0(2131745365, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, f2i.e(-1, 44, 83));
        this.e.setDelegate(new se3((Object) this, (byte) 1));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        pg3 pg3Var = new pg3(this, context);
        this.fragmentView = pg3Var;
        pg3Var.setWillNotDraw(false);
        dk3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < qg3VarArr.length) {
            qg3 qg3Var = new qg3(this, context);
            qg3VarArr[i] = qg3Var;
            pg3Var.addView(qg3Var, f2i.c(-1.0f, -1));
            if (i == 0) {
                qg3 qg3Var2 = qg3VarArr[i];
                qg3Var2.a = dk3Var;
                f = f2;
                qg3Var2.d = dk3Var.i0[0].a;
                dk3Var.p3();
                mj3 mj3Var = dk3Var.G0;
                qg3Var2.e = mj3Var != null ? mj3Var.e0 : null;
            } else {
                f = f2;
                if (i == 1) {
                    qg3 qg3Var3 = qg3VarArr[i];
                    qg3Var3.a = contactsActivity;
                    qg3Var3.d = contactsActivity.d;
                    qg3Var3.setVisibility(8);
                }
            }
            qg3VarArr[i].d.setScrollingTouchSlop(1);
            qg3 qg3Var4 = qg3VarArr[i];
            qg3Var4.b = (FrameLayout) qg3Var4.a.getFragmentView();
            qg3 qg3Var5 = qg3VarArr[i];
            qg3Var5.c = qg3Var5.a.getActionBar() != null ? qg3VarArr[i].a.getActionBar() : qg3VarArr[i].a.getSimpleActionBar();
            qg3 qg3Var6 = qg3VarArr[i];
            qg3Var6.addView(qg3Var6.b, f2i.c(-1.0f, -1));
            pm.F2(qg3VarArr[i].c);
            qg3 qg3Var7 = qg3VarArr[i];
            qg3Var7.addView(qg3Var7.c, f2i.c(-2.0f, -1));
            qg3VarArr[i].c.setVisibility(8);
            int i2 = 0;
            while (i2 < 2) {
                a89 a89Var = i2 == 0 ? qg3VarArr[i].d : qg3VarArr[i].e;
                if (a89Var != null) {
                    a89Var.setClipToPadding(false);
                    a89Var.setOnScrollListener(new tj1(this, a89Var.getOnScrollListener(), (byte) 3));
                }
                i2++;
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        pg3Var.addView(this.actionBar, f2i.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, md6.M0(2131753644, null), null);
            this.e.a(1, md6.M0(2131753643, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(pm.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                qg3VarArr[0].f = currentTabId;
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
        arrayList.add(new hwe(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.C8));
        arrayList.add(new hwe(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.D8));
        arrayList.add(new hwe(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.E8));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (gwe) null, eve.F8));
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
        dk3 dk3Var = this.a;
        if (dk3Var != null) {
            dk3Var.onFragmentDestroy();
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
        dk3 dk3Var = this.a;
        if (dk3Var != null) {
            dk3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        dk3 dk3Var = this.a;
        if (dk3Var != null) {
            dk3Var.onResume();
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
            dk3 dk3Var = this.a;
            if (dk3Var != null && dk3Var.fragmentView != null) {
                dk3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity == null || contactsActivity.fragmentView == null) {
                return;
            }
            contactsActivity.onThemeColorsChanged();
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    public final void w0(w8d w8dVar) {
        if (rd7.O2(w8dVar)) {
            sk.t0(md6.M0(2131751028, null), this);
        } else {
            rd7.w1(this.currentAccount).u(w8dVar.id);
            sk.t0(md6.M0(2131743112, null), this);
        }
        finishFragment();
    }

    public final void x0(float f) {
        qg3[] qg3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < qg3VarArr.length; i++) {
            int i2 = (int) f;
            qg3VarArr[i].d.setPinnedSectionOffsetY(i2);
            b78 b78Var = qg3VarArr[i].e;
            if (b78Var != null) {
                b78Var.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void y0(w8d w8dVar) {
        if (w8dVar != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(2131753646, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = pm.X2(md6.a0("AreYouSureBlockContact2", null, 2131754072, wu2.m(0, w8dVar.first_name, w8dVar.last_name)));
            alertDialog$Builder.j(md6.M0(2131753647, null), new i72((Object) this, (Object) w8dVar, (byte) 25));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                fwe.X(textView, eve.k7, null);
            }
        }
    }

    public final void z0(boolean z) {
        qg3[] qg3VarArr = this.f;
        for (int i = 0; i < qg3VarArr.length; i++) {
            qg3VarArr[i].d.I0();
            b78 b78Var = qg3VarArr[i].e;
            if (b78Var != null) {
                b78Var.I0();
            }
        }
        int i2 = 0;
        while (i2 < 2) {
            a89 a89Var = i2 == 0 ? qg3VarArr[z ? 1 : 0].d : qg3VarArr[z ? 1 : 0].e;
            if (a89Var != null) {
                a89Var.getAdapter();
                a89Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((h66) a89Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
            i2++;
        }
    }
}
