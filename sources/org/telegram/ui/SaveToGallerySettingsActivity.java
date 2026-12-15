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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class SaveToGallerySettingsActivity extends org.telegram.ui.ActionBar.e {
    public int a;
    public int addExceptionRow;
    public long b;
    public i2a c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public f2a n;
    public gg9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public final void c0(evb evbVar, int i) {
        for (int i2 = 0; i2 < evbVar.getChildCount(); i2++) {
            View childAt = evbVar.getChildAt(i2);
            if ((childAt instanceof jb9) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                ezb M = izb.M(i);
                cyb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                izb.j(childAt, background, M, null, resourceProvider);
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 11));
        if (this.c != null) {
            boolean z = this.d;
            eva evaVar = this.simpleActionBar;
            if (z) {
                evaVar.setTitle(ki6.M0(2131747537, null));
            } else {
                evaVar.setTitle(ki6.M0(2131745567, null));
            }
        } else {
            int i = this.a;
            eva evaVar2 = this.simpleActionBar;
            if (i == 1) {
                evaVar2.setTitle(ki6.M0(2131745559, null));
            } else if (i == 2) {
                evaVar2.setTitle(ki6.M0(2131745566, null));
            } else {
                evaVar2.setTitle(ki6.M0(2131745568, null));
            }
        }
        gg9 gg9Var = new gg9(context, null);
        this.r = gg9Var;
        gg9Var.y1();
        this.r.setSectionsDrawBackground(true);
        ve3 ve3Var = new ve3();
        ve3Var.n(400L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.r.setItemAnimator(ve3Var);
        this.r.setLayoutManager(new qb6());
        gg9 gg9Var2 = this.r;
        f2a f2aVar = new f2a(this);
        this.n = f2aVar;
        gg9Var2.setAdapter(f2aVar);
        this.r.setOnItemClickListener(new e2a(this));
        this.r.setOnItemLongClickListener(new e2a(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(yxb.f(gyb.xi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            textView.setText(ki6.M0(this.d ? 2131754425 : 2131745583, null));
            textView.setGravity(17);
            textView.setTypeface(bm.o());
            izb.X(textView, gyb.Bi, null);
            frameLayout2.addView(textView, l3f.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new su8(this, (byte) 14));
            frameLayout.addView(frameLayout2, l3f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        f0();
        return this.fragmentView;
    }

    public final j2a d0() {
        i2a i2aVar = this.c;
        return i2aVar != null ? i2aVar : t9f.a(this.a);
    }

    public final void e0() {
        if (this.d) {
            return;
        }
        if (this.c == null) {
            t9f.f(this.a);
            return;
        }
        LongSparseArray l = getUserConfig().l(this.a);
        i2a i2aVar = this.c;
        l.put(i2aVar.d, i2aVar);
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
            arrayList2.add(new g2a(9));
            arrayList2.add(new g2a(3));
        }
        arrayList2.add(new g2a(5, ki6.M0(2131745569, null)));
        this.e = arrayList2.size();
        arrayList2.add(new g2a(6));
        this.f = arrayList2.size();
        arrayList2.add(new g2a(6));
        if (this.c != null) {
            M0 = ki6.M0(2131745564, null);
        } else {
            int i = this.a;
            M0 = i == 1 ? ki6.M0(2131745562, null) : i == 4 ? ki6.M0(2131745565, null) : i == 2 ? ki6.M0(2131745563, null) : null;
        }
        arrayList2.add(new g2a(7, M0));
        if (d0().b) {
            arrayList2.add(new g2a(5, ki6.M0(2131748386, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new g2a(8));
            this.h = arrayList2.size();
            arrayList2.add(new g2a(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new g2a(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new g2a((i2a) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new g2a(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new g2a(4));
            }
            arrayList2.add(new g2a(10));
        }
        f2a f2aVar = this.n;
        if (f2aVar != null) {
            if (arrayList != null) {
                f2aVar.E(arrayList, arrayList2);
            } else {
                f2aVar.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final gg9 getListViewForSimpleGlass() {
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
            i2a i2aVar = (i2a) ilc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = i2aVar;
            if (i2aVar == null) {
                this.d = true;
                this.c = new i2a();
                k2a a = t9f.a(this.a);
                i2a i2aVar2 = this.c;
                i2aVar2.a = a.a;
                i2aVar2.b = a.b;
                i2aVar2.c = a.c;
                i2aVar2.d = this.b;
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
