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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g56 extends e implements f38, View.OnClickListener, hg4, opd {
    public final HashMap H;
    public final ArrayList I;
    public lp5 J;
    public int K;
    public int L;
    public int M;
    public final ig4 a;
    public wy4 b;
    public c5b c;
    public e56 d;
    public ScrollView e;
    public f56 f;
    public uo9 h;
    public di6 n;
    public omb r;
    public d56 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public g56() {
        super(null);
        this.a = new ig4(3, this, m93.h, 350L, 0.0f);
        this.H = new HashMap();
        this.I = new ArrayList();
    }

    @Override // opd
    public final View X() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.Ki));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.Ji));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.y = false;
        this.I.clear();
        this.H.clear();
        this.J = null;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(xo6.M0(2131748790, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 0));
        c5b a = this.simpleActionBar.E().a(1, R.drawable.outline_header_search);
        this.c = a;
        a.setContentDescription(xo6.M0(2131745395, null));
        c5b c5bVar = this.c;
        c5bVar.N();
        c5bVar.H0 = new j40(this, (byte) 13);
        this.c.setSearchFieldHint(xo6.M0(2131745395, null));
        me meVar = new me((byte) 29, context, (Object) this);
        this.fragmentView = meVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        f56 f56Var = new f56(this, context);
        this.f = f56Var;
        this.e.addView(f56Var, mgf.c(-2.0f, -1));
        this.d = new e56(this, context);
        pt4 pt4Var = new pt4(context, null);
        pt4Var.setViewType(6);
        pt4Var.x = false;
        omb ombVar = new omb(context, pt4Var, 0, null);
        this.r = ombVar;
        ombVar.addView(pt4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(xo6.M0(2131747789, null));
        this.r.e.setText("");
        this.r.e(j03.r(this.currentAccount).y(), true);
        this.n = new di6(1, false);
        this.s = new d56(this, context);
        uo9 uo9Var = new uo9(context, null);
        this.h = uo9Var;
        uo9Var.z1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        this.h.setVerticalScrollbarPosition(xo6.a0 ? 1 : 2);
        meVar.addView(this.h, mgf.c(-1.0f, -1));
        meVar.addView(this.r);
        this.h.setOnItemClickListener(new ep4(this, (byte) 8));
        this.h.setOnScrollListener(new bt2(this, (byte) 24));
        ag0 ag0Var = new ag0(false);
        ag0Var.l = (short) 180;
        ag0Var.invalidateSelf();
        wy4 wy4Var = new wy4(this.resourceProvider, context, false);
        this.b = wy4Var;
        wy4Var.c.setImageDrawable(ag0Var);
        this.b.e(false, false);
        this.b.setContentDescription(xo6.M0(2131747816, null));
        this.b.setOnClickListener(new e95(this, (byte) 15));
        d56 d56Var = this.s;
        if (d56Var != null && !this.y) {
            this.r.setVisibility(d56Var.b() != 2 ? (byte) 4 : (byte) 0);
        }
        meVar.addView(this.d, mgf.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        meVar.addView(this.b, wy4.b());
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        omb ombVar;
        if (i == j38.O) {
            k0();
        } else {
            if (i != j38.N || (ombVar = this.r) == null) {
                return;
            }
            ombVar.e(false, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f7));
        arrayList.add(new p9c(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.g7));
        arrayList.add(new p9c(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.h7));
        arrayList.add(new p9c(this.h, 4, new Class[]{l66.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.Ji));
        arrayList.add(new p9c(this.h, 4, new Class[]{l66.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.c7));
        arrayList.add(new p9c(this.h, 4, new Class[]{l66.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.e7));
        arrayList.add(new p9c(this.h, 262148, new Class[]{l66.class}, new String[]{"statusTextView"}, (Drawable[]) null, (o9c) null, l8c.h6));
        arrayList.add(new p9c(this.f, 0, new Class[]{lp5.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Li));
        arrayList.add(new p9c(this.f, 0, new Class[]{lp5.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Mi));
        return arrayList;
    }

    public final void i0() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = cn.M(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        zi0.i(this.h, this.K, this.L, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.K, 0, this.L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.y = false;
        d56 d56Var = this.s;
        if (d56Var.h) {
            d56Var.h = false;
            d56Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(xo6.M0(2131747789, null));
        this.r.e.setText("");
    }

    public final void k0() {
        ArrayList arrayList = new ArrayList(j03.r(this.currentAccount).e0);
        this.w = arrayList;
        Collections.sort(arrayList, new d53((byte) 27));
        omb ombVar = this.r;
        if (ombVar != null) {
            ombVar.e(false, true);
        }
        d56 d56Var = this.s;
        if (d56Var != null) {
            d56Var.f();
        }
    }

    public final void l0(int i, View view) {
        l66 l66Var;
        g03 contact;
        byte b = 1;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = j03.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
                return;
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        if (!(view instanceof l66) || (contact = (l66Var = (l66) view).getContact()) == null) {
            return;
        }
        lp5 lp5Var = (lp5) this.H.get(contact.b);
        if (lp5Var != null) {
            this.f.a(lp5Var);
        } else {
            lp5 lp5Var2 = new lp5(getParentActivity(), null, contact, true, this.resourceProvider);
            f56 f56Var = this.f;
            ArrayList arrayList = f56Var.c;
            g56 g56Var = f56Var.f;
            g56Var.I.add(lp5Var2);
            g56Var.H.put(lp5Var2.getKey(), lp5Var2);
            AnimatorSet animatorSet = f56Var.a;
            if (animatorSet != null) {
                animatorSet.setupEndValues();
                f56Var.a.cancel();
            }
            f56Var.b = false;
            AnimatorSet animatorSet2 = new AnimatorSet();
            f56Var.a = animatorSet2;
            animatorSet2.addListener(new so4((Object) f56Var, (byte) 15));
            f56Var.a.setInterpolator(m93.h);
            f56Var.a.setDuration(320L);
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(lp5Var2, (Property<lp5, Float>) View.SCALE_X, 0.75f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(lp5Var2, (Property<lp5, Float>) View.SCALE_Y, 0.75f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(lp5Var2, (Property<lp5, Float>) View.ALPHA, 0.0f, 1.0f));
            f56Var.addView(lp5Var2);
            g56Var.e.post(new u46(f56Var, b));
            lp5Var2.setOnClickListener(this);
        }
        this.b.e(!this.I.isEmpty(), true);
        boolean z = lp5Var == null;
        fl2 fl2Var = l66Var.e;
        if (fl2Var != null) {
            fl2Var.a(z, true);
        }
    }

    public final void m0() {
        ArrayList arrayList = this.I;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                g03 contact = ((lp5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", j03.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            tk4.g(e, true);
        }
        finishFragment();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        l66 l66Var;
        g03 contact;
        lp5 lp5Var = (lp5) view;
        if (!lp5Var.H) {
            lp5 lp5Var2 = this.J;
            if (lp5Var2 != null) {
                lp5Var2.a();
            }
            this.J = lp5Var;
            lp5Var.b();
            return;
        }
        this.J = null;
        this.f.a(lp5Var);
        this.b.e(!this.I.isEmpty(), true);
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if ((childAt instanceof l66) && (contact = (l66Var = (l66) childAt).getContact()) != null) {
                boolean containsKey = this.H.containsKey(contact.b);
                fl2 fl2Var = l66Var.e;
                if (fl2Var != null) {
                    fl2Var.a(containsKey, true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        j38.f(this.currentAccount).b(this, j38.O);
        j38.f(this.currentAccount).b(this, j38.N);
        k0();
        if (!hwc.h(this.currentAccount).L) {
            j03.r(this.currentAccount).l();
            hwc.h(this.currentAccount).L = true;
            hwc.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.f(this.currentAccount).n(this, j38.O);
        j38.f(this.currentAccount).n(this, j38.N);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.K = i2;
        this.L = i4;
        i0();
        e56 e56Var = this.d;
        if (e56Var != null) {
            e56Var.setTranslationY(cn.M(4.0f) + a.getCurrentActionBarHeight() + this.K);
        }
        wy4 wy4Var = this.b;
        if (wy4Var != null) {
            wy4Var.setTranslationY(-Math.max(this.L, this.M));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            uo9 uo9Var = this.h;
            if (uo9Var != null) {
                uo9Var.F1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof lp5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // opd
    public final void q(rqd rqdVar) {
        this.M = rqdVar.a.f(8).d;
        wy4 wy4Var = this.b;
        if (wy4Var != null) {
            wy4Var.setTranslationY(-Math.max(this.L, r2));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            i0();
            int paddingTop2 = this.h.getPaddingTop();
            if (paddingTop2 != paddingTop) {
                this.h.scrollBy(0, paddingTop - paddingTop2);
            }
        }
    }

    @Override // opd
    public final void V() {
    }

    @Override // opd
    public final void z() {
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
