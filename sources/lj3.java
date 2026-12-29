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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lj3 extends e {
    public static final ij3 y = new ij3((byte) 0);
    public an3 a;
    public ContactsActivity b;
    public r7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public kj3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
        an3 an3Var = this.a;
        if (an3Var != null) {
            an3Var.addThemeColorKeys(hashSet);
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.addThemeColorKeys(hashSet);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ContactsActivity contactsActivity = this.b;
        an3 an3Var = this.a;
        kj3[] kj3VarArr = this.f;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setTitle(fj6.M0(2131753641, null));
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(nm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 12));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
        a.O();
        a.L = new s30(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, euh.e(-1, 44, 83));
        this.e.setDelegate(new be3((Object) this, (byte) 2));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        jj3 jj3Var = new jj3(this, context);
        this.fragmentView = jj3Var;
        jj3Var.setWillNotDraw(false);
        an3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < kj3VarArr.length) {
            kj3 kj3Var = new kj3(this, context);
            kj3VarArr[i] = kj3Var;
            float f2 = f;
            jj3Var.addView(kj3Var, euh.c(-1.0f, -1));
            if (i == 0) {
                kj3 kj3Var2 = kj3VarArr[i];
                kj3Var2.a = an3Var;
                kj3Var2.d = an3Var.i0[0].a;
                an3Var.p3();
                im3 im3Var = an3Var.G0;
                kj3Var2.e = im3Var != null ? im3Var.e0 : null;
            } else if (i == 1) {
                kj3 kj3Var3 = kj3VarArr[i];
                kj3Var3.a = contactsActivity;
                kj3Var3.d = contactsActivity.d;
                kj3Var3.setVisibility(8);
            }
            kj3VarArr[i].d.setScrollingTouchSlop(1);
            kj3 kj3Var4 = kj3VarArr[i];
            kj3Var4.b = (FrameLayout) kj3Var4.a.getFragmentView();
            kj3 kj3Var5 = kj3VarArr[i];
            kj3Var5.c = kj3Var5.a.getActionBar() != null ? kj3VarArr[i].a.getActionBar() : kj3VarArr[i].a.getSimpleActionBar();
            kj3 kj3Var6 = kj3VarArr[i];
            kj3Var6.addView(kj3Var6.b, euh.c(-1.0f, -1));
            nm.F2(kj3VarArr[i].c);
            kj3 kj3Var7 = kj3VarArr[i];
            kj3Var7.addView(kj3Var7.c, euh.c(-2.0f, -1));
            kj3VarArr[i].c.setVisibility(8);
            int i2 = 0;
            while (i2 < 2) {
                ch9 ch9Var = i2 == 0 ? kj3VarArr[i].d : kj3VarArr[i].e;
                if (ch9Var != null) {
                    ch9Var.setClipToPadding(false);
                    ch9Var.setOnScrollListener(new sk1(this, ch9Var.getOnScrollListener(), (byte) 3));
                }
                i2++;
            }
            i++;
            f = f2;
        }
        float f3 = f;
        jj3Var.addView(this.actionBar, euh.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, fj6.M0(2131753644, null), null);
            this.e.a(1, fj6.M0(2131753643, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(nm.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                kj3VarArr[0].f = currentTabId;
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
        arrayList.add(new cne(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.C8));
        arrayList.add(new cne(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.D8));
        arrayList.add(new cne(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.E8));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (bne) null, yle.F8));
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
        an3 an3Var = this.a;
        if (an3Var != null) {
            an3Var.onFragmentDestroy();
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
        an3 an3Var = this.a;
        if (an3Var != null) {
            an3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        an3 an3Var = this.a;
        if (an3Var != null) {
            an3Var.onResume();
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
            an3 an3Var = this.a;
            if (an3Var != null && an3Var.fragmentView != null) {
                an3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity == null || contactsActivity.fragmentView == null) {
                return;
            }
            contactsActivity.onThemeColorsChanged();
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    public final void w0(k2d k2dVar) {
        if (mk7.O2(k2dVar)) {
            qk.t0(fj6.M0(2131751028, null), this);
        } else {
            mk7.w1(this.currentAccount).u(k2dVar.id);
            qk.t0(fj6.M0(2131743176, null), this);
        }
        finishFragment();
    }

    public final void x0(float f) {
        kj3[] kj3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < kj3VarArr.length; i++) {
            int i2 = (int) f;
            kj3VarArr[i].d.setPinnedSectionOffsetY(i2);
            le8 le8Var = kj3VarArr[i].e;
            if (le8Var != null) {
                le8Var.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void y0(k2d k2dVar) {
        if (k2dVar != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fj6.M0(2131753646, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = nm.X2(fj6.a0("AreYouSureBlockContact2", null, 2131754072, jx2.m(0, k2dVar.first_name, k2dVar.last_name)));
            alertDialog$Builder.j(fj6.M0(2131753647, null), new f92((Object) this, (Object) k2dVar, (byte) 25));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, null);
            }
        }
    }

    public final void z0(boolean z) {
        kj3[] kj3VarArr = this.f;
        for (int i = 0; i < kj3VarArr.length; i++) {
            kj3VarArr[i].d.I0();
            le8 le8Var = kj3VarArr[i].e;
            if (le8Var != null) {
                le8Var.I0();
            }
        }
        int i2 = 0;
        while (i2 < 2) {
            ch9 ch9Var = i2 == 0 ? kj3VarArr[z ? 1 : 0].d : kj3VarArr[z ? 1 : 0].e;
            if (ch9Var != null) {
                ch9Var.getAdapter();
                ch9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((xb6) ch9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
            i2++;
        }
    }
}
