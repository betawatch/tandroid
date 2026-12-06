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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class SaveToGallerySettingsActivity extends org.telegram.ui.ActionBar.e {
    public int a;
    public int addExceptionRow;
    public long b;
    public k0a c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public h0a n;
    public ce9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public final void b0(osb osbVar, int i) {
        for (int i2 = 0; i2 < osbVar.getChildCount(); i2++) {
            View childAt = osbVar.getChildAt(i2);
            if ((childAt instanceof g99) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                mwb M = qwb.M(i);
                nvb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                qwb.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final l0a c0() {
        k0a k0aVar = this.c;
        return k0aVar != null ? k0aVar : y6f.a(this.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new je0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 11));
        if (this.c != null) {
            boolean z = this.d;
            ata ataVar = this.simpleActionBar;
            if (z) {
                ataVar.setTitle(fg6.M0(2131747570, null));
            } else {
                ataVar.setTitle(fg6.M0(2131745600, null));
            }
        } else {
            int i = this.a;
            ata ataVar2 = this.simpleActionBar;
            if (i == 1) {
                ataVar2.setTitle(fg6.M0(2131745592, null));
            } else if (i == 2) {
                ataVar2.setTitle(fg6.M0(2131745599, null));
            } else {
                ataVar2.setTitle(fg6.M0(2131745601, null));
            }
        }
        ce9 ce9Var = new ce9(context, null);
        this.r = ce9Var;
        ce9Var.y1();
        this.r.setSectionsDrawBackground(true);
        ee3 ee3Var = new ee3();
        ee3Var.n(400L);
        ee3Var.o(n63.h);
        ee3Var.C = false;
        ee3Var.m = false;
        this.r.setItemAnimator(ee3Var);
        this.r.setLayoutManager(new l96());
        ce9 ce9Var2 = this.r;
        h0a h0aVar = new h0a(this);
        this.n = h0aVar;
        ce9Var2.setAdapter(h0aVar);
        this.r.setOnItemClickListener(new g0a(this));
        this.r.setOnItemLongClickListener(new g0a(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(jvb.f(svb.Di, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            textView.setText(fg6.M0(this.d ? 2131754425 : 2131745616, null));
            textView.setGravity(17);
            textView.setTypeface(ul.o());
            qwb.X(textView, svb.Hi, null);
            frameLayout2.addView(textView, n0f.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new gu8(this, (byte) 12));
            frameLayout.addView(frameLayout2, n0f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        e0();
        return this.fragmentView;
    }

    public final void d0() {
        if (this.d) {
            return;
        }
        if (this.c == null) {
            y6f.f(this.a);
            return;
        }
        LongSparseArray l = getUserConfig().l(this.a);
        k0a k0aVar = this.c;
        l.put(k0aVar.d, k0aVar);
        getUserConfig().z(this.a, l);
    }

    public final void e0() {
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
            arrayList2.add(new i0a(9));
            arrayList2.add(new i0a(3));
        }
        arrayList2.add(new i0a(5, fg6.M0(2131745602, null)));
        this.e = arrayList2.size();
        arrayList2.add(new i0a(6));
        this.f = arrayList2.size();
        arrayList2.add(new i0a(6));
        if (this.c != null) {
            M0 = fg6.M0(2131745597, null);
        } else {
            int i = this.a;
            M0 = i == 1 ? fg6.M0(2131745595, null) : i == 4 ? fg6.M0(2131745598, null) : i == 2 ? fg6.M0(2131745596, null) : null;
        }
        arrayList2.add(new i0a(7, M0));
        if (c0().b) {
            arrayList2.add(new i0a(5, fg6.M0(2131748412, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new i0a(8));
            this.h = arrayList2.size();
            arrayList2.add(new i0a(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new i0a(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new i0a((k0a) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new i0a(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new i0a(4));
            }
            arrayList2.add(new i0a(10));
        }
        h0a h0aVar = this.n;
        if (h0aVar != null) {
            if (arrayList != null) {
                h0aVar.E(arrayList, arrayList2);
            } else {
                h0aVar.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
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
            k0a k0aVar = (k0a) uic.h(this.currentAccount).l(this.a).get(this.b);
            this.c = k0aVar;
            if (k0aVar == null) {
                this.d = true;
                this.c = new k0a();
                m0a a = y6f.a(this.a);
                k0a k0aVar2 = this.c;
                k0aVar2.a = a.a;
                k0aVar2.b = a.b;
                k0aVar2.c = a.c;
                k0aVar2.d = this.b;
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
