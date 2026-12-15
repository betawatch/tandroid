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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class SaveToGallerySettingsActivity extends org.telegram.ui.ActionBar.e {
    public int a;
    public int addExceptionRow;
    public long b;
    public c2a c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public z1a n;
    public ag9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public final void c0(tub tubVar, int i) {
        for (int i2 = 0; i2 < tubVar.getChildCount(); i2++) {
            View childAt = tubVar.getChildAt(i2);
            if ((childAt instanceof db9) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                tyb M = xyb.M(i);
                rxb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                xyb.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 11));
        if (this.c != null) {
            boolean z = this.d;
            yua yuaVar = this.simpleActionBar;
            if (z) {
                yuaVar.setTitle(fi6.M0(2131747537, null));
            } else {
                yuaVar.setTitle(fi6.M0(2131745567, null));
            }
        } else {
            int i = this.a;
            yua yuaVar2 = this.simpleActionBar;
            if (i == 1) {
                yuaVar2.setTitle(fi6.M0(2131745559, null));
            } else if (i == 2) {
                yuaVar2.setTitle(fi6.M0(2131745566, null));
            } else {
                yuaVar2.setTitle(fi6.M0(2131745568, null));
            }
        }
        ag9 ag9Var = new ag9(context, null);
        this.r = ag9Var;
        ag9Var.y1();
        this.r.setSectionsDrawBackground(true);
        ve3 ve3Var = new ve3();
        ve3Var.n(400L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.r.setItemAnimator(ve3Var);
        this.r.setLayoutManager(new lb6());
        ag9 ag9Var2 = this.r;
        z1a z1aVar = new z1a(this);
        this.n = z1aVar;
        ag9Var2.setAdapter(z1aVar);
        this.r.setOnItemClickListener(new y1a(this));
        this.r.setOnItemLongClickListener(new y1a(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(nxb.f(vxb.xi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            textView.setText(fi6.M0(this.d ? 2131754425 : 2131745583, null));
            textView.setGravity(17);
            textView.setTypeface(bm.o());
            xyb.X(textView, vxb.Bi, null);
            frameLayout2.addView(textView, x2f.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new mu8(this, (byte) 14));
            frameLayout.addView(frameLayout2, x2f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        f0();
        return this.fragmentView;
    }

    public final d2a d0() {
        c2a c2aVar = this.c;
        return c2aVar != null ? c2aVar : f9f.a(this.a);
    }

    public final void e0() {
        if (this.d) {
            return;
        }
        if (this.c == null) {
            f9f.f(this.a);
            return;
        }
        LongSparseArray l = getUserConfig().l(this.a);
        c2a c2aVar = this.c;
        l.put(c2aVar.d, c2aVar);
        getUserConfig().z(this.a, l);
    }

    public final void f0() {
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
            arrayList2.add(new a2a(9));
            arrayList2.add(new a2a(3));
        }
        arrayList2.add(new a2a(5, fi6.M0(2131745569, null)));
        this.e = arrayList2.size();
        arrayList2.add(new a2a(6));
        this.f = arrayList2.size();
        arrayList2.add(new a2a(6));
        if (this.c != null) {
            M0 = fi6.M0(2131745564, null);
        } else {
            int i = this.a;
            M0 = i == 1 ? fi6.M0(2131745562, null) : i == 4 ? fi6.M0(2131745565, null) : i == 2 ? fi6.M0(2131745563, null) : null;
        }
        arrayList2.add(new a2a(7, M0));
        if (d0().b) {
            arrayList2.add(new a2a(5, fi6.M0(2131748386, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new a2a(8));
            this.h = arrayList2.size();
            arrayList2.add(new a2a(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new a2a(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new a2a((c2a) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new a2a(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new a2a(4));
            }
            arrayList2.add(new a2a(10));
        }
        z1a z1aVar = this.n;
        if (z1aVar != null) {
            if (arrayList != null) {
                z1aVar.E(arrayList, arrayList2);
            } else {
                z1aVar.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.r;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.a = getArguments().getInt(TeXSymbolParser.TYPE_ATTR);
        this.w = getUserConfig().l(this.a);
        long j = getArguments().getLong("dialog_id");
        this.b = j;
        if (j != 0) {
            c2a c2aVar = (c2a) wkc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = c2aVar;
            if (c2aVar == null) {
                this.d = true;
                this.c = new c2a();
                e2a a = f9f.a(this.a);
                c2a c2aVar2 = this.c;
                c2aVar2.a = a.a;
                c2aVar2.b = a.b;
                c2aVar2.c = a.c;
                c2aVar2.d = this.b;
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        f0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
