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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d56 extends e implements r28, View.OnClickListener, fg4, eod {
    public final HashMap H;
    public final ArrayList I;
    public hp5 J;
    public int K;
    public int L;
    public int M;
    public final gg4 a;
    public uy4 b;
    public c4b c;
    public b56 d;
    public ScrollView e;
    public c56 f;
    public un9 h;
    public bi6 n;
    public plb r;
    public a56 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public d56() {
        super(null);
        this.a = new gg4(3, this, k93.h, 350L, 0.0f);
        this.H = new HashMap();
        this.I = new ArrayList();
    }

    @Override // eod
    public final View X() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.Ki));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.Ji));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.y = false;
        this.I.clear();
        this.H.clear();
        this.J = null;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(uo6.M0(2131748793, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 0));
        c4b a = this.simpleActionBar.F().a(1, R.drawable.outline_header_search);
        this.c = a;
        a.setContentDescription(uo6.M0(2131745398, null));
        c4b c4bVar = this.c;
        c4bVar.N();
        c4bVar.H0 = new j40(this, (byte) 13);
        this.c.setSearchFieldHint(uo6.M0(2131745398, null));
        me meVar = new me((byte) 29, context, (Object) this);
        this.fragmentView = meVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        c56 c56Var = new c56(this, context);
        this.f = c56Var;
        this.e.addView(c56Var, eff.c(-2.0f, -1));
        this.d = new b56(this, context);
        nt4 nt4Var = new nt4(context, null);
        nt4Var.setViewType(6);
        nt4Var.x = false;
        plb plbVar = new plb(context, nt4Var, 0, null);
        this.r = plbVar;
        plbVar.addView(nt4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(uo6.M0(2131747792, null));
        this.r.e.setText("");
        this.r.e(h03.r(this.currentAccount).y(), true);
        this.n = new bi6(1, false);
        this.s = new a56(this, context);
        un9 un9Var = new un9(context, null);
        this.h = un9Var;
        un9Var.z1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        this.h.setVerticalScrollbarPosition(uo6.a0 ? 1 : 2);
        meVar.addView(this.h, eff.c(-1.0f, -1));
        meVar.addView(this.r);
        this.h.setOnItemClickListener(new cp4(this, (byte) 8));
        this.h.setOnScrollListener(new zs2(this, (byte) 24));
        ag0 ag0Var = new ag0(false);
        ag0Var.l = (short) 180;
        ag0Var.invalidateSelf();
        uy4 uy4Var = new uy4(this.resourceProvider, context, false);
        this.b = uy4Var;
        uy4Var.c.setImageDrawable(ag0Var);
        this.b.e(false, false);
        this.b.setContentDescription(uo6.M0(2131747819, null));
        this.b.setOnClickListener(new w75(this, (byte) 16));
        a56 a56Var = this.s;
        if (a56Var != null && !this.y) {
            this.r.setVisibility(a56Var.b() != 2 ? (byte) 4 : (byte) 0);
        }
        meVar.addView(this.d, eff.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        meVar.addView(this.b, uy4.b());
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        plb plbVar;
        if (i == v28.O) {
            k0();
        } else {
            if (i != v28.N || (plbVar = this.r) == null) {
                return;
            }
            plbVar.e(false, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f7));
        arrayList.add(new h8c(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.g7));
        arrayList.add(new h8c(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.h7));
        arrayList.add(new h8c(this.h, 4, new Class[]{i66.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.Ji));
        arrayList.add(new h8c(this.h, 4, new Class[]{i66.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.c7));
        arrayList.add(new h8c(this.h, 4, new Class[]{i66.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.e7));
        arrayList.add(new h8c(this.h, 262148, new Class[]{i66.class}, new String[]{"statusTextView"}, (Drawable[]) null, (g8c) null, d7c.h6));
        arrayList.add(new h8c(this.f, 0, new Class[]{hp5.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Li));
        arrayList.add(new h8c(this.f, 0, new Class[]{hp5.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Mi));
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
        a56 a56Var = this.s;
        if (a56Var.h) {
            a56Var.h = false;
            a56Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(uo6.M0(2131747792, null));
        this.r.e.setText("");
    }

    public final void k0() {
        ArrayList arrayList = new ArrayList(h03.r(this.currentAccount).e0);
        this.w = arrayList;
        Collections.sort(arrayList, new b53((byte) 27));
        plb plbVar = this.r;
        if (plbVar != null) {
            plbVar.e(false, true);
        }
        a56 a56Var = this.s;
        if (a56Var != null) {
            a56Var.f();
        }
    }

    public final void l0(int i, View view) {
        i66 i66Var;
        e03 contact;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = h03.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
                return;
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        if (!(view instanceof i66) || (contact = (i66Var = (i66) view).getContact()) == null) {
            return;
        }
        hp5 hp5Var = (hp5) this.H.get(contact.b);
        if (hp5Var != null) {
            this.f.a(hp5Var);
        } else {
            hp5 hp5Var2 = new hp5(getParentActivity(), null, contact, true, this.resourceProvider);
            c56 c56Var = this.f;
            ArrayList arrayList = c56Var.c;
            d56 d56Var = c56Var.f;
            d56Var.I.add(hp5Var2);
            d56Var.H.put(hp5Var2.getKey(), hp5Var2);
            AnimatorSet animatorSet = c56Var.a;
            if (animatorSet != null) {
                animatorSet.setupEndValues();
                c56Var.a.cancel();
            }
            c56Var.b = false;
            AnimatorSet animatorSet2 = new AnimatorSet();
            c56Var.a = animatorSet2;
            animatorSet2.addListener(new qo4((Object) c56Var, (byte) 15));
            c56Var.a.setInterpolator(k93.h);
            c56Var.a.setDuration(320L);
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(hp5Var2, (Property<hp5, Float>) View.SCALE_X, 0.75f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(hp5Var2, (Property<hp5, Float>) View.SCALE_Y, 0.75f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(hp5Var2, (Property<hp5, Float>) View.ALPHA, 0.0f, 1.0f));
            c56Var.addView(hp5Var2);
            d56Var.e.post(new q46(c56Var, (byte) 3));
            hp5Var2.setOnClickListener(this);
        }
        this.b.e(!this.I.isEmpty(), true);
        boolean z = hp5Var == null;
        dl2 dl2Var = i66Var.e;
        if (dl2Var != null) {
            dl2Var.a(z, true);
        }
    }

    public final void m0() {
        ArrayList arrayList = this.I;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                e03 contact = ((hp5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", h03.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            rk4.g(e, true);
        }
        finishFragment();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        i66 i66Var;
        e03 contact;
        hp5 hp5Var = (hp5) view;
        if (!hp5Var.H) {
            hp5 hp5Var2 = this.J;
            if (hp5Var2 != null) {
                hp5Var2.a();
            }
            this.J = hp5Var;
            hp5Var.b();
            return;
        }
        this.J = null;
        this.f.a(hp5Var);
        this.b.e(!this.I.isEmpty(), true);
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if ((childAt instanceof i66) && (contact = (i66Var = (i66) childAt).getContact()) != null) {
                boolean containsKey = this.H.containsKey(contact.b);
                dl2 dl2Var = i66Var.e;
                if (dl2Var != null) {
                    dl2Var.a(containsKey, true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.O);
        v28.f(this.currentAccount).b(this, v28.N);
        k0();
        if (!yuc.h(this.currentAccount).L) {
            h03.r(this.currentAccount).l();
            yuc.h(this.currentAccount).L = true;
            yuc.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.O);
        v28.f(this.currentAccount).n(this, v28.N);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.K = i2;
        this.L = i4;
        i0();
        b56 b56Var = this.d;
        if (b56Var != null) {
            b56Var.setTranslationY(cn.M(4.0f) + a.getCurrentActionBarHeight() + this.K);
        }
        uy4 uy4Var = this.b;
        if (uy4Var != null) {
            uy4Var.setTranslationY(-Math.max(this.L, this.M));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            un9 un9Var = this.h;
            if (un9Var != null) {
                un9Var.F1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof hp5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // eod
    public final void q(ipd ipdVar) {
        this.M = ipdVar.a.f(8).d;
        uy4 uy4Var = this.b;
        if (uy4Var != null) {
            uy4Var.setTranslationY(-Math.max(this.L, r2));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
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

    @Override // eod
    public final void V() {
    }

    @Override // eod
    public final void z() {
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
