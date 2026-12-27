package org.telegram.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class SaveToGallerySettingsActivity extends org.telegram.ui.ActionBar.e {
    public int a;
    public int addExceptionRow;
    public long b;
    public daa c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public aaa n;
    public pn9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 11));
        if (this.c != null) {
            boolean z = this.d;
            o3b o3bVar = this.simpleActionBar;
            if (z) {
                o3bVar.setTitle(oo6.M0(2131747460, null));
            } else {
                o3bVar.setTitle(oo6.M0(2131745489, null));
            }
        } else {
            int i = this.a;
            o3b o3bVar2 = this.simpleActionBar;
            if (i == 1) {
                o3bVar2.setTitle(oo6.M0(2131745481, null));
            } else if (i == 2) {
                o3bVar2.setTitle(oo6.M0(2131745488, null));
            } else {
                o3bVar2.setTitle(oo6.M0(2131745490, null));
            }
        }
        pn9 pn9Var = new pn9(context, null);
        this.r = pn9Var;
        pn9Var.z1();
        this.r.setSectionsDrawBackground(true);
        kh3 kh3Var = new kh3();
        kh3Var.n(400L);
        kh3Var.o(c93.h);
        kh3Var.C = false;
        kh3Var.m = false;
        this.r.setItemAnimator(kh3Var);
        this.r.setLayoutManager(new vh6());
        pn9 pn9Var2 = this.r;
        aaa aaaVar = new aaa(this);
        this.n = aaaVar;
        pn9Var2.setAdapter(aaaVar);
        this.r.setOnItemClickListener(new z9a(this));
        this.r.setOnItemLongClickListener(new z9a(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(xpd.f(fqd.xi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            textView.setText(oo6.M0(this.d ? 2131754425 : 2131745505, null));
            textView.setGravity(17);
            textView.setTypeface(an.o());
            hrd.X(textView, fqd.Bi, null);
            frameLayout2.addView(textView, hyg.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new py8(this, (byte) 17));
            frameLayout.addView(frameLayout2, hyg.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        m0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.r;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(cnd cndVar, int i) {
        for (int i2 = 0; i2 < cndVar.getChildCount(); i2++) {
            View childAt = cndVar.getChildAt(i2);
            if ((childAt instanceof ti9) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                drd M = hrd.M(i);
                bqd resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                hrd.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final eaa k0() {
        daa daaVar = this.c;
        return daaVar != null ? daaVar : u4h.a(this.a);
    }

    public final void l0() {
        if (this.d) {
            return;
        }
        if (this.c == null) {
            u4h.f(this.a);
            return;
        }
        LongSparseArray l = getUserConfig().l(this.a);
        daa daaVar = this.c;
        l.put(daaVar.d, daaVar);
        getUserConfig().z(this.a, l);
    }

    public final void m0() {
        ArrayList arrayList;
        String M0;
        this.maxVideoSizeRow = -1;
        this.addExceptionRow = -1;
        this.deleteAllExceptionsRow = -1;
        boolean z = this.isPaused;
        ArrayList arrayList2 = this.s;
        if (z || this.n == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        }
        arrayList2.clear();
        if (this.c != null) {
            arrayList2.add(new baa(9));
            arrayList2.add(new baa(3));
        }
        arrayList2.add(new baa(5, oo6.M0(2131745491, null)));
        this.e = arrayList2.size();
        arrayList2.add(new baa(6));
        this.f = arrayList2.size();
        arrayList2.add(new baa(6));
        if (this.c != null) {
            M0 = oo6.M0(2131745486, null);
        } else {
            int i = this.a;
            M0 = i == 1 ? oo6.M0(2131745484, null) : i == 4 ? oo6.M0(2131745487, null) : i == 2 ? oo6.M0(2131745485, null) : null;
        }
        arrayList2.add(new baa(7, M0));
        if (k0().b) {
            arrayList2.add(new baa(5, oo6.M0(2131748307, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new baa(8));
            this.h = arrayList2.size();
            arrayList2.add(new baa(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new baa(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new baa((daa) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new baa(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new baa(4));
            }
            arrayList2.add(new baa(10));
        }
        aaa aaaVar = this.n;
        if (aaaVar != null) {
            if (arrayList != null) {
                aaaVar.E(arrayList, arrayList2);
            } else {
                aaaVar.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.a = getArguments().getInt(TeXSymbolParser.TYPE_ATTR);
        this.w = getUserConfig().l(this.a);
        long j = getArguments().getLong("dialog_id");
        this.b = j;
        if (j != 0) {
            daa daaVar = (daa) aee.h(this.currentAccount).l(this.a).get(this.b);
            this.c = daaVar;
            if (daaVar == null) {
                this.d = true;
                this.c = new daa();
                faa a = u4h.a(this.a);
                daa daaVar2 = this.c;
                daaVar2.a = a.a;
                daaVar2.b = a.b;
                daaVar2.c = a.c;
                daaVar2.d = this.b;
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
