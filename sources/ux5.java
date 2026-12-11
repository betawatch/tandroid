// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Property;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ux5 extends e implements nu7, View.OnClickListener, za4, had {
    public final HashMap E;
    public final ArrayList F;
    public li5 G;
    public int H;
    public int I;
    public int J;
    public final ab4 a;
    public gt4 b;
    public xta c;
    public sx5 d;
    public ScrollView e;
    public tx5 f;
    public ye9 h;
    public pa6 n;
    public gbb r;
    public rx5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public ux5() {
        super(null);
        this.a = new ab4(3, this, r63.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    @Override // had
    public final View S() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.Qi));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.Pi));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
    }

    public final void c0() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = am.M(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        oh0.i(this.h, this.H, this.I, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.H, 0, this.I);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.y = false;
        this.F.clear();
        this.E.clear();
        this.G = null;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(jh6.M0(2131748881, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 0));
        xta a = this.simpleActionBar.D().a(1, R.drawable.outline_header_search);
        this.c = a;
        a.setContentDescription(jh6.M0(2131745492, null));
        xta xtaVar = this.c;
        xtaVar.N();
        byte b = 13;
        xtaVar.E0 = new y20(this, b);
        this.c.setSearchFieldHint(jh6.M0(2131745492, null));
        jd jdVar = new jd((byte) 28, context, (Object) this);
        this.fragmentView = jdVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        tx5 tx5Var = new tx5(this, context);
        this.f = tx5Var;
        this.e.addView(tx5Var, b1f.c(-2.0f, -1));
        this.d = new sx5(this, context);
        ao4 ao4Var = new ao4(context, null);
        ao4Var.setViewType(6);
        ao4Var.x = false;
        gbb gbbVar = new gbb(context, ao4Var, 0, null);
        this.r = gbbVar;
        gbbVar.addView(ao4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(jh6.M0(2131747885, null));
        this.r.e.setText("");
        this.r.e(px2.r(this.currentAccount).y(), true);
        this.n = new pa6(1, false);
        this.s = new rx5(this, context);
        ye9 ye9Var = new ye9(context, null);
        this.h = ye9Var;
        ye9Var.y1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        this.h.setVerticalScrollbarPosition(jh6.a0 ? 1 : 2);
        jdVar.addView(this.h, b1f.c(-1.0f, -1));
        jdVar.addView(this.r);
        this.h.setOnItemClickListener(new lk4(this, (byte) 7));
        this.h.setOnScrollListener(new pq2(this, (byte) 23));
        oe0 oe0Var = new oe0(false);
        oe0Var.l = (short) 180;
        oe0Var.invalidateSelf();
        gt4 gt4Var = new gt4(this.resourceProvider, context, false);
        this.b = gt4Var;
        gt4Var.c.setImageDrawable(oe0Var);
        this.b.e(false, false);
        this.b.setContentDescription(jh6.M0(2131747912, null));
        this.b.setOnClickListener(new tf5(this, b));
        rx5 rx5Var = this.s;
        if (rx5Var != null && !this.y) {
            this.r.setVisibility(rx5Var.b() != 2 ? (byte) 4 : (byte) 0);
        }
        jdVar.addView(this.d, b1f.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        jdVar.addView(this.b, gt4.b());
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        return this.fragmentView;
    }

    public final void d0() {
        this.y = false;
        rx5 rx5Var = this.s;
        if (rx5Var.h) {
            rx5Var.h = false;
            rx5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(jh6.M0(2131747885, null));
        this.r.e.setText("");
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gbb gbbVar;
        if (i == ru7.O) {
            e0();
        } else {
            if (i != ru7.N || (gbbVar = this.r) == null) {
                return;
            }
            gbbVar.e(false, true);
        }
    }

    public final void e0() {
        ArrayList arrayList = new ArrayList(px2.r(this.currentAccount).b0);
        this.w = arrayList;
        Collections.sort(arrayList, new j23((byte) 27));
        gbb gbbVar = this.r;
        if (gbbVar != null) {
            gbbVar.e(false, true);
        }
        rx5 rx5Var = this.s;
        if (rx5Var != null) {
            rx5Var.f();
        }
    }

    public final void f0(int i, View view) {
        zy5 zy5Var;
        mx2 contact;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = px2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
                return;
            } catch (Exception e) {
                lf4.g(e, true);
                return;
            }
        }
        if (!(view instanceof zy5) || (contact = (zy5Var = (zy5) view).getContact()) == null) {
            return;
        }
        li5 li5Var = (li5) this.E.get(contact.b);
        if (li5Var != null) {
            this.f.a(li5Var);
        } else {
            li5 li5Var2 = new li5(getParentActivity(), null, contact, true, this.resourceProvider);
            tx5 tx5Var = this.f;
            ArrayList arrayList = tx5Var.c;
            ux5 ux5Var = tx5Var.f;
            ux5Var.F.add(li5Var2);
            ux5Var.E.put(li5Var2.getKey(), li5Var2);
            AnimatorSet animatorSet = tx5Var.a;
            if (animatorSet != null) {
                animatorSet.setupEndValues();
                tx5Var.a.cancel();
            }
            tx5Var.b = false;
            AnimatorSet animatorSet2 = new AnimatorSet();
            tx5Var.a = animatorSet2;
            animatorSet2.addListener(new ax4((Object) tx5Var, (byte) 12));
            tx5Var.a.setInterpolator(r63.h);
            tx5Var.a.setDuration(320L);
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(li5Var2, (Property<li5, Float>) View.SCALE_X, 0.75f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(li5Var2, (Property<li5, Float>) View.SCALE_Y, 0.75f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(li5Var2, (Property<li5, Float>) View.ALPHA, 0.0f, 1.0f));
            tx5Var.addView(li5Var2);
            ux5Var.e.post(new cb5(tx5Var, (byte) 24));
            li5Var2.setOnClickListener(this);
        }
        this.b.e(!this.F.isEmpty(), true);
        boolean z = li5Var == null;
        mi2 mi2Var = zy5Var.e;
        if (mi2Var != null) {
            mi2Var.a(z, true);
        }
    }

    public final void g0() {
        ArrayList arrayList = this.F;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                mx2 contact = ((li5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", px2.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            lf4.g(e, true);
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l7));
        arrayList.add(new jxb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.m7));
        arrayList.add(new jxb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.n7));
        arrayList.add(new jxb(this.h, 4, new Class[]{zy5.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.Pi));
        arrayList.add(new jxb(this.h, 4, new Class[]{zy5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.i7));
        arrayList.add(new jxb(this.h, 4, new Class[]{zy5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.k7));
        arrayList.add(new jxb(this.h, 262148, new Class[]{zy5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (ixb) null, jwb.n6));
        arrayList.add(new jxb(this.f, 0, new Class[]{li5.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ri));
        arrayList.add(new jxb(this.f, 0, new Class[]{li5.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Si));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zy5 zy5Var;
        mx2 contact;
        li5 li5Var = (li5) view;
        if (!li5Var.E) {
            li5 li5Var2 = this.G;
            if (li5Var2 != null) {
                li5Var2.a();
            }
            this.G = li5Var;
            li5Var.b();
            return;
        }
        this.G = null;
        this.f.a(li5Var);
        this.b.e(!this.F.isEmpty(), true);
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if ((childAt instanceof zy5) && (contact = (zy5Var = (zy5) childAt).getContact()) != null) {
                boolean containsKey = this.E.containsKey(contact.b);
                mi2 mi2Var = zy5Var.e;
                if (mi2Var != null) {
                    mi2Var.a(containsKey, true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ru7.f(this.currentAccount).b(this, ru7.O);
        ru7.f(this.currentAccount).b(this, ru7.N);
        e0();
        if (!djc.h(this.currentAccount).I) {
            px2.r(this.currentAccount).l();
            djc.h(this.currentAccount).I = true;
            djc.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.f(this.currentAccount).n(this, ru7.O);
        ru7.f(this.currentAccount).n(this, ru7.N);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        c0();
        sx5 sx5Var = this.d;
        if (sx5Var != null) {
            sx5Var.setTranslationY(am.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
        }
        gt4 gt4Var = this.b;
        if (gt4Var != null) {
            gt4Var.setTranslationY(-Math.max(this.I, this.J));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ye9 ye9Var = this.h;
            if (ye9Var != null) {
                ye9Var.E1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof li5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // had
    public final void p(kbd kbdVar) {
        this.J = kbdVar.a.f(8).d;
        gt4 gt4Var = this.b;
        if (gt4Var != null) {
            gt4Var.setTranslationY(-Math.max(this.I, r2));
        }
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            c0();
            int paddingTop2 = this.h.getPaddingTop();
            if (paddingTop2 != paddingTop) {
                this.h.scrollBy(0, paddingTop - paddingTop2);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // had
    public final void Q() {
    }

    @Override // had
    public final void x() {
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
