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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kh3 extends e {
    public static final hh3 y = new hh3((byte) 0);
    public bl3 a;
    public ContactsActivity b;
    public r7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public jh3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
        bl3 bl3Var = this.a;
        if (bl3Var != null) {
            bl3Var.addThemeColorKeys(hashSet);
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
        bl3 bl3Var = this.a;
        jh3[] jh3VarArr = this.f;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setTitle(nd6.M0(2131753648, null));
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(hm.L(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 12));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.u().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new q20(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, dve.e(-1, 44, 83));
        this.e.setDelegate(new jcd((Object) this, (byte) 28));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ih3 ih3Var = new ih3(this, context);
        this.fragmentView = ih3Var;
        ih3Var.setWillNotDraw(false);
        bl3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < jh3VarArr.length) {
            jh3 jh3Var = new jh3(this, context);
            jh3VarArr[i] = jh3Var;
            ih3Var.addView(jh3Var, dve.c(-1.0f, -1));
            if (i == 0) {
                jh3 jh3Var2 = jh3VarArr[i];
                jh3Var2.a = bl3Var;
                f = f2;
                jh3Var2.d = bl3Var.f0[0].a;
                bl3Var.i3();
                hk3 hk3Var = bl3Var.D0;
                jh3Var2.e = hk3Var != null ? hk3Var.b0 : null;
            } else {
                f = f2;
                if (i == 1) {
                    jh3 jh3Var3 = jh3VarArr[i];
                    jh3Var3.a = contactsActivity;
                    jh3Var3.d = contactsActivity.d;
                    jh3Var3.setVisibility(8);
                }
            }
            jh3VarArr[i].d.setScrollingTouchSlop(1);
            jh3 jh3Var4 = jh3VarArr[i];
            jh3Var4.b = (FrameLayout) jh3Var4.a.getFragmentView();
            jh3 jh3Var5 = jh3VarArr[i];
            jh3Var5.c = jh3Var5.a.getActionBar();
            jh3 jh3Var6 = jh3VarArr[i];
            jh3Var6.addView(jh3Var6.b, dve.c(-1.0f, -1));
            hm.B2(jh3VarArr[i].c);
            jh3 jh3Var7 = jh3VarArr[i];
            jh3Var7.addView(jh3Var7.c, dve.c(-2.0f, -1));
            jh3VarArr[i].c.setVisibility(8);
            int i2 = 0;
            while (i2 < 2) {
                u99 u99Var = i2 == 0 ? jh3VarArr[i].d : jh3VarArr[i].e;
                if (u99Var != null) {
                    u99Var.setClipToPadding(false);
                    u99Var.setOnScrollListener(new ck1(this, u99Var.getOnScrollListener(), (byte) 3));
                }
                i2++;
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        ih3Var.addView(this.actionBar, dve.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, nd6.M0(2131753651, null), null);
            this.e.a(1, nd6.M0(2131753650, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(hm.L(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                jh3VarArr[0].f = currentTabId;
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
        arrayList.add(new csb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.I8));
        arrayList.add(new csb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.J8));
        arrayList.add(new csb(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.K8));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (bsb) null, brb.L8));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.x;
    }

    public final void o0(TLRPC.User user) {
        if (ye7.L2(user)) {
            jk.t0(nd6.M0(2131751038, null), this);
        } else {
            ye7.t1(this.currentAccount).u(user.id);
            jk.t0(nd6.M0(2131743384, null), this);
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        bl3 bl3Var = this.a;
        if (bl3Var != null) {
            bl3Var.onFragmentDestroy();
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
        bl3 bl3Var = this.a;
        if (bl3Var != null) {
            bl3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bl3 bl3Var = this.a;
        if (bl3Var != null) {
            bl3Var.onResume();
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
            bl3 bl3Var = this.a;
            if (bl3Var != null && bl3Var.fragmentView != null) {
                bl3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity == null || contactsActivity.fragmentView == null) {
                return;
            }
            contactsActivity.onThemeColorsChanged();
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    public final void p0(float f) {
        jh3[] jh3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < jh3VarArr.length; i++) {
            int i2 = (int) f;
            jh3VarArr[i].d.setPinnedSectionOffsetY(i2);
            az9 az9Var = jh3VarArr[i].e;
            if (az9Var != null) {
                az9Var.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void q0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = nd6.M0(2131753653, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = hm.S2(nd6.a0("AreYouSureBlockContact2", null, 2131754080, rw2.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(nd6.M0(2131753654, null), new t82((Object) this, (Object) user, (byte) 23));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            showDialog(ieVar);
            TextView textView = (TextView) ieVar.c(-1);
            if (textView != null) {
                asb.X(textView, brb.q7, null);
            }
        }
    }

    public final void r0(boolean z) {
        jh3[] jh3VarArr = this.f;
        for (int i = 0; i < jh3VarArr.length; i++) {
            jh3VarArr[i].d.E0();
            az9 az9Var = jh3VarArr[i].e;
            if (az9Var != null) {
                az9Var.E0();
            }
        }
        int i2 = 0;
        while (i2 < 2) {
            u99 u99Var = i2 == 0 ? jh3VarArr[z ? 1 : 0].d : jh3VarArr[z ? 1 : 0].e;
            if (u99Var != null) {
                u99Var.getAdapter();
                u99Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((v66) u99Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
            i2++;
        }
    }
}
