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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class SaveToGallerySettingsActivity extends org.telegram.ui.ActionBar.e {
    public int a;
    public int addExceptionRow;
    public long b;
    public m1a c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public va3 n;
    public kf9 r;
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
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 14));
        if (this.c != null) {
            boolean z = this.d;
            mta mtaVar = this.simpleActionBar;
            if (z) {
                mtaVar.setTitle(ki6.M0(2131747460, null));
            } else {
                mtaVar.setTitle(ki6.M0(2131745489, null));
            }
        } else {
            int i = this.a;
            mta mtaVar2 = this.simpleActionBar;
            if (i == 1) {
                mtaVar2.setTitle(ki6.M0(2131745481, null));
            } else if (i == 2) {
                mtaVar2.setTitle(ki6.M0(2131745488, null));
            } else {
                mtaVar2.setTitle(ki6.M0(2131745490, null));
            }
        }
        kf9 kf9Var = new kf9(context, null);
        this.r = kf9Var;
        kf9Var.z1();
        this.r.setSectionsDrawBackground(true);
        qe3 qe3Var = new qe3();
        qe3Var.n(400L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.r.setItemAnimator(qe3Var);
        this.r.setLayoutManager(new tb6());
        kf9 kf9Var2 = this.r;
        va3 va3Var = new va3(this, (byte) 5);
        this.n = va3Var;
        kf9Var2.setAdapter(va3Var);
        this.r.setOnItemClickListener(new j1a(this));
        this.r.setOnItemLongClickListener(new j1a(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(sie.f(aje.xi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            textView.setText(ki6.M0(this.d ? 2131754425 : 2131745505, null));
            textView.setGravity(17);
            textView.setTypeface(nm.o());
            cke.X(textView, aje.Bi, null);
            frameLayout2.addView(textView, nqh.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new fr8(this, (byte) 17));
            frameLayout.addView(frameLayout2, nqh.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        m0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.r;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(xfe xfeVar, int i) {
        for (int i2 = 0; i2 < xfeVar.getChildCount(); i2++) {
            View childAt = xfeVar.getChildAt(i2);
            if ((childAt instanceof sa9) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                yje M = cke.M(i);
                wie resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                cke.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final n1a k0() {
        m1a m1aVar = this.c;
        return m1aVar != null ? m1aVar : ywh.a(this.a);
    }

    public final void l0() {
        if (this.d) {
            return;
        }
        if (this.c == null) {
            ywh.f(this.a);
            return;
        }
        LongSparseArray l = getUserConfig().l(this.a);
        m1a m1aVar = this.c;
        l.put(m1aVar.d, m1aVar);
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
            arrayList2.add(new k1a(9));
            arrayList2.add(new k1a(3));
        }
        arrayList2.add(new k1a(5, ki6.M0(2131745491, null)));
        this.e = arrayList2.size();
        arrayList2.add(new k1a(6));
        this.f = arrayList2.size();
        arrayList2.add(new k1a(6));
        if (this.c != null) {
            M0 = ki6.M0(2131745486, null);
        } else {
            int i = this.a;
            M0 = i == 1 ? ki6.M0(2131745484, null) : i == 4 ? ki6.M0(2131745487, null) : i == 2 ? ki6.M0(2131745485, null) : null;
        }
        arrayList2.add(new k1a(7, M0));
        if (k0().b) {
            arrayList2.add(new k1a(5, ki6.M0(2131748307, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new k1a(8));
            this.h = arrayList2.size();
            arrayList2.add(new k1a(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new k1a(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new k1a((m1a) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new k1a(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new k1a(4));
            }
            arrayList2.add(new k1a(10));
        }
        va3 va3Var = this.n;
        if (va3Var != null) {
            if (arrayList != null) {
                va3Var.E(arrayList, arrayList2);
            } else {
                va3Var.f();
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
            m1a m1aVar = (m1a) b6f.h(this.currentAccount).l(this.a).get(this.b);
            this.c = m1aVar;
            if (m1aVar == null) {
                this.d = true;
                this.c = new m1a();
                o1a a = ywh.a(this.a);
                m1a m1aVar2 = this.c;
                m1aVar2.a = a.a;
                m1aVar2.b = a.b;
                m1aVar2.c = a.c;
                m1aVar2.d = this.b;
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
