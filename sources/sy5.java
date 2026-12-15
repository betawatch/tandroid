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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sy5 extends e implements nv7, View.OnClickListener, pb4, kcd {
    public final HashMap E;
    public final ArrayList F;
    public ij5 G;
    public int H;
    public int I;
    public int J;
    public final qb4 a;
    public vt4 b;
    public iva c;
    public qy5 d;
    public ScrollView e;
    public ry5 f;
    public dg9 h;
    public nb6 n;
    public wcb r;
    public py5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public sy5() {
        super(null);
        this.a = new qb4(3, this, f73.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    @Override // kcd
    public final View S() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.N7));
        hashSet.add(Integer.valueOf(cyb.Ki));
        hashSet.add(Integer.valueOf(cyb.O7));
        hashSet.add(Integer.valueOf(cyb.M7));
        hashSet.add(Integer.valueOf(cyb.L7));
        hashSet.add(Integer.valueOf(cyb.K7));
        hashSet.add(Integer.valueOf(cyb.J7));
        hashSet.add(Integer.valueOf(cyb.I7));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.s6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.Ji));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
    }

    public final void c0() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = bm.M(4.0f) + ((int) f);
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
        this.simpleActionBar.setTitle(hi6.M0(2131748872, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ny5(this, (byte) 0));
        iva a = this.simpleActionBar.D().a(1, R.drawable.outline_header_search);
        this.c = a;
        a.setContentDescription(hi6.M0(2131745476, null));
        iva ivaVar = this.c;
        ivaVar.N();
        byte b = 13;
        ivaVar.E0 = new y20(this, b);
        this.c.setSearchFieldHint(hi6.M0(2131745476, null));
        kd kdVar = new kd((byte) 28, context, (Object) this);
        this.fragmentView = kdVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        ry5 ry5Var = new ry5(this, context);
        this.f = ry5Var;
        this.e.addView(ry5Var, h3f.c(-2.0f, -1));
        this.d = new qy5(this, context);
        qo4 qo4Var = new qo4(context, null);
        qo4Var.setViewType(6);
        qo4Var.x = false;
        wcb wcbVar = new wcb(context, qo4Var, 0, null);
        this.r = wcbVar;
        wcbVar.addView(qo4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(hi6.M0(2131747869, null));
        this.r.e.setText("");
        this.r.e(by2.r(this.currentAccount).y(), true);
        this.n = new nb6(1, false);
        this.s = new py5(this, context);
        dg9 dg9Var = new dg9(context, null);
        this.h = dg9Var;
        dg9Var.y1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        this.h.setVerticalScrollbarPosition(hi6.a0 ? 1 : 2);
        kdVar.addView(this.h, h3f.c(-1.0f, -1));
        kdVar.addView(this.r);
        this.h.setOnItemClickListener(new zk4(this, (byte) 7));
        this.h.setOnScrollListener(new br2(this, (byte) 23));
        pe0 pe0Var = new pe0(false);
        pe0Var.l = (short) 180;
        pe0Var.invalidateSelf();
        vt4 vt4Var = new vt4(this.resourceProvider, context, false);
        this.b = vt4Var;
        vt4Var.c.setImageDrawable(pe0Var);
        this.b.e(false, false);
        this.b.setContentDescription(hi6.M0(2131747896, null));
        this.b.setOnClickListener(new qg5(this, b));
        py5 py5Var = this.s;
        if (py5Var != null && !this.y) {
            this.r.setVisibility(py5Var.b() != 2 ? (byte) 4 : (byte) 0);
        }
        kdVar.addView(this.d, h3f.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        kdVar.addView(this.b, vt4.b());
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        return this.fragmentView;
    }

    public final void d0() {
        this.y = false;
        py5 py5Var = this.s;
        if (py5Var.h) {
            py5Var.h = false;
            py5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(hi6.M0(2131747869, null));
        this.r.e.setText("");
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wcb wcbVar;
        if (i == rv7.O) {
            e0();
        } else {
            if (i != rv7.N || (wcbVar = this.r) == null) {
                return;
            }
            wcbVar.e(false, true);
        }
    }

    public final void e0() {
        ArrayList arrayList = new ArrayList(by2.r(this.currentAccount).b0);
        this.w = arrayList;
        Collections.sort(arrayList, new v23((byte) 27));
        wcb wcbVar = this.r;
        if (wcbVar != null) {
            wcbVar.e(false, true);
        }
        py5 py5Var = this.s;
        if (py5Var != null) {
            py5Var.f();
        }
    }

    public final void f0(int i, View view) {
        xz5 xz5Var;
        yx2 contact;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = by2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
                return;
            } catch (Exception e) {
                bg4.g(e, true);
                return;
            }
        }
        if (!(view instanceof xz5) || (contact = (xz5Var = (xz5) view).getContact()) == null) {
            return;
        }
        ij5 ij5Var = (ij5) this.E.get(contact.b);
        if (ij5Var != null) {
            this.f.a(ij5Var);
        } else {
            ij5 ij5Var2 = new ij5(getParentActivity(), null, contact, true, this.resourceProvider);
            ry5 ry5Var = this.f;
            ArrayList arrayList = ry5Var.c;
            sy5 sy5Var = ry5Var.f;
            sy5Var.F.add(ij5Var2);
            sy5Var.E.put(ij5Var2.getKey(), ij5Var2);
            AnimatorSet animatorSet = ry5Var.a;
            if (animatorSet != null) {
                animatorSet.setupEndValues();
                ry5Var.a.cancel();
            }
            ry5Var.b = false;
            AnimatorSet animatorSet2 = new AnimatorSet();
            ry5Var.a = animatorSet2;
            animatorSet2.addListener(new px4((Object) ry5Var, (byte) 13));
            ry5Var.a.setInterpolator(f73.h);
            ry5Var.a.setDuration(320L);
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(ij5Var2, (Property<ij5, Float>) View.SCALE_X, 0.75f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ij5Var2, (Property<ij5, Float>) View.SCALE_Y, 0.75f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(ij5Var2, (Property<ij5, Float>) View.ALPHA, 0.0f, 1.0f));
            ry5Var.addView(ij5Var2);
            sy5Var.e.post(new wb5(ry5Var, (byte) 25));
            ij5Var2.setOnClickListener(this);
        }
        this.b.e(!this.F.isEmpty(), true);
        boolean z = ij5Var == null;
        yi2 yi2Var = xz5Var.e;
        if (yi2Var != null) {
            yi2Var.a(z, true);
        }
    }

    public final void g0() {
        ArrayList arrayList = this.F;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                yx2 contact = ((ij5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", by2.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            bg4.g(e, true);
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.f7));
        arrayList.add(new gzb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.g7));
        arrayList.add(new gzb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.h7));
        arrayList.add(new gzb(this.h, 4, new Class[]{xz5.class}, new String[]{"textView"}, (Drawable[]) null, (fzb) null, cyb.Ji));
        arrayList.add(new gzb(this.h, 4, new Class[]{xz5.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.c7));
        arrayList.add(new gzb(this.h, 4, new Class[]{xz5.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.e7));
        arrayList.add(new gzb(this.h, 262148, new Class[]{xz5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (fzb) null, cyb.h6));
        arrayList.add(new gzb(this.f, 0, new Class[]{ij5.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Li));
        arrayList.add(new gzb(this.f, 0, new Class[]{ij5.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Mi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        xz5 xz5Var;
        yx2 contact;
        ij5 ij5Var = (ij5) view;
        if (!ij5Var.E) {
            ij5 ij5Var2 = this.G;
            if (ij5Var2 != null) {
                ij5Var2.a();
            }
            this.G = ij5Var;
            ij5Var.b();
            return;
        }
        this.G = null;
        this.f.a(ij5Var);
        this.b.e(!this.F.isEmpty(), true);
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if ((childAt instanceof xz5) && (contact = (xz5Var = (xz5) childAt).getContact()) != null) {
                boolean containsKey = this.E.containsKey(contact.b);
                yi2 yi2Var = xz5Var.e;
                if (yi2Var != null) {
                    yi2Var.a(containsKey, true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rv7.f(this.currentAccount).b(this, rv7.O);
        rv7.f(this.currentAccount).b(this, rv7.N);
        e0();
        if (!dlc.h(this.currentAccount).I) {
            by2.r(this.currentAccount).l();
            dlc.h(this.currentAccount).I = true;
            dlc.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rv7.f(this.currentAccount).n(this, rv7.O);
        rv7.f(this.currentAccount).n(this, rv7.N);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        c0();
        qy5 qy5Var = this.d;
        if (qy5Var != null) {
            qy5Var.setTranslationY(bm.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
        }
        vt4 vt4Var = this.b;
        if (vt4Var != null) {
            vt4Var.setTranslationY(-Math.max(this.I, this.J));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            dg9 dg9Var = this.h;
            if (dg9Var != null) {
                dg9Var.E1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof ij5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // kcd
    public final void p(ndd nddVar) {
        this.J = nddVar.a.f(8).d;
        vt4 vt4Var = this.b;
        if (vt4Var != null) {
            vt4Var.setTranslationY(-Math.max(this.I, r2));
        }
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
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

    @Override // kcd
    public final void Q() {
    }

    @Override // kcd
    public final void x() {
    }

    @Override // pb4
    public final void E(float f, int i) {
    }
}
