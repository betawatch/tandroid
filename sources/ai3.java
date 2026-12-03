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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ai3 extends e {
    public static final xh3 y = new xh3((byte) 0);
    public sl3 a;
    public ContactsActivity b;
    public r7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public zh3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
        sl3 sl3Var = this.a;
        if (sl3Var != null) {
            sl3Var.addThemeColorKeys(hashSet);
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
        sl3 sl3Var = this.a;
        zh3[] zh3VarArr = this.f;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setTitle(qf6.M0(2131753672, null));
        so5 so5Var = this.parentLayout;
        if (so5Var != null && ((ActionBarLayout) so5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(pl.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 11));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.w().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new p20(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(qf6.M0(2131745548, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, sye.e(-1, 44, 83));
        this.e.setDelegate(new vu2(this));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        yh3 yh3Var = new yh3(this, context);
        this.fragmentView = yh3Var;
        yh3Var.setWillNotDraw(false);
        sl3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < zh3VarArr.length) {
            zh3 zh3Var = new zh3(this, context);
            zh3VarArr[i] = zh3Var;
            yh3Var.addView(zh3Var, sye.c(-1.0f, -1));
            if (i == 0) {
                zh3 zh3Var2 = zh3VarArr[i];
                zh3Var2.a = sl3Var;
                f = f2;
                zh3Var2.d = sl3Var.f0[0].a;
                sl3Var.i3();
                zk3 zk3Var = sl3Var.D0;
                zh3Var2.e = zk3Var != null ? zk3Var.b0 : null;
            } else {
                f = f2;
                if (i == 1) {
                    zh3 zh3Var3 = zh3VarArr[i];
                    zh3Var3.a = contactsActivity;
                    zh3Var3.d = contactsActivity.d;
                    zh3Var3.setVisibility(8);
                }
            }
            zh3VarArr[i].d.setScrollingTouchSlop(1);
            zh3 zh3Var4 = zh3VarArr[i];
            zh3Var4.b = (FrameLayout) zh3Var4.a.getFragmentView();
            zh3 zh3Var5 = zh3VarArr[i];
            zh3Var5.c = zh3Var5.a.getActionBar() != null ? zh3VarArr[i].a.getActionBar() : zh3VarArr[i].a.getSimpleActionBar();
            zh3 zh3Var6 = zh3VarArr[i];
            zh3Var6.addView(zh3Var6.b, sye.c(-1.0f, -1));
            pl.D2(zh3VarArr[i].c);
            zh3 zh3Var7 = zh3VarArr[i];
            zh3Var7.addView(zh3Var7.c, sye.c(-2.0f, -1));
            zh3VarArr[i].c.setVisibility(8);
            int i2 = 0;
            while (i2 < 2) {
                mc9 mc9Var = i2 == 0 ? zh3VarArr[i].d : zh3VarArr[i].e;
                if (mc9Var != null) {
                    mc9Var.setClipToPadding(false);
                    mc9Var.setOnScrollListener(new dk1(this, mc9Var.getOnScrollListener(), (byte) 3));
                }
                i2++;
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        yh3Var.addView(this.actionBar, sye.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, qf6.M0(2131753675, null), null);
            this.e.a(1, qf6.M0(2131753674, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(pl.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                zh3VarArr[0].f = currentTabId;
            }
            this.e.c();
        }
        r0(false);
        this.x = this.e.getCurrentTabId() == this.e.getFirstTabId();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.I8));
        arrayList.add(new wub(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.J8));
        arrayList.add(new wub(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.K8));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (vub) null, wtb.L8));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.x;
    }

    public final void o0(TLRPC.User user) {
        if (ah7.K2(user)) {
            rj.t0(qf6.M0(2131751062, null), this);
        } else {
            ah7.s1(this.currentAccount).u(user.id);
            rj.t0(qf6.M0(2131743399, null), this);
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        sl3 sl3Var = this.a;
        if (sl3Var != null) {
            sl3Var.onFragmentDestroy();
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
        sl3 sl3Var = this.a;
        if (sl3Var != null) {
            sl3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        sl3 sl3Var = this.a;
        if (sl3Var != null) {
            sl3Var.onResume();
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
            sl3 sl3Var = this.a;
            if (sl3Var != null && sl3Var.fragmentView != null) {
                sl3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity == null || contactsActivity.fragmentView == null) {
                return;
            }
            contactsActivity.onThemeColorsChanged();
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    public final void p0(float f) {
        zh3[] zh3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < zh3VarArr.length; i++) {
            int i2 = (int) f;
            zh3VarArr[i].d.setPinnedSectionOffsetY(i2);
            s1a s1aVar = zh3VarArr[i].e;
            if (s1aVar != null) {
                s1aVar.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void q0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qf6.M0(2131753677, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = pl.U2(qf6.a0("AreYouSureBlockContact2", null, 2131754104, jx2.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(qf6.M0(2131753678, null), new f92((Object) this, (Object) user, (byte) 23));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            showDialog(qdVar);
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, null);
            }
        }
    }

    public final void r0(boolean z) {
        zh3[] zh3VarArr = this.f;
        for (int i = 0; i < zh3VarArr.length; i++) {
            zh3VarArr[i].d.G0();
            s1a s1aVar = zh3VarArr[i].e;
            if (s1aVar != null) {
                s1aVar.G0();
            }
        }
        int i2 = 0;
        while (i2 < 2) {
            mc9 mc9Var = i2 == 0 ? zh3VarArr[z ? 1 : 0].d : zh3VarArr[z ? 1 : 0].e;
            if (mc9Var != null) {
                mc9Var.getAdapter();
                mc9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((w86) mc9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
            i2++;
        }
    }
}
