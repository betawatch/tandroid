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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class SaveToGallerySettingsActivity extends org.telegram.ui.ActionBar.e {
    public int a;
    public int addExceptionRow;
    public long b;
    public sy9 c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public py9 n;
    public mc9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public final void b0(uqb uqbVar, int i) {
        for (int i2 = 0; i2 < uqbVar.getChildCount(); i2++) {
            View childAt = uqbVar.getChildAt(i2);
            if ((childAt instanceof o79) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                rub M = vub.M(i);
                stb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                vub.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final ty9 c0() {
        sy9 sy9Var = this.c;
        return sy9Var != null ? sy9Var : a5f.a(this.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new de0(false));
        byte b = 11;
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, b));
        if (this.c != null) {
            boolean z = this.d;
            bra braVar = this.simpleActionBar;
            if (z) {
                braVar.setTitle(pf6.M0(2131747609, null));
            } else {
                braVar.setTitle(pf6.M0(2131745642, null));
            }
        } else {
            int i = this.a;
            bra braVar2 = this.simpleActionBar;
            if (i == 1) {
                braVar2.setTitle(pf6.M0(2131745634, null));
            } else if (i == 2) {
                braVar2.setTitle(pf6.M0(2131745641, null));
            } else {
                braVar2.setTitle(pf6.M0(2131745643, null));
            }
        }
        mc9 mc9Var = new mc9(context, null);
        this.r = mc9Var;
        mc9Var.y1();
        this.r.setSectionsDrawBackground(true);
        yd3 yd3Var = new yd3();
        yd3Var.n(400L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.r.setItemAnimator(yd3Var);
        this.r.setLayoutManager(new v86());
        mc9 mc9Var2 = this.r;
        py9 py9Var = new py9(this);
        this.n = py9Var;
        mc9Var2.setAdapter(py9Var);
        this.r.setOnItemClickListener(new oy9(this));
        this.r.setOnItemLongClickListener(new oy9(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(otb.f(xtb.Fi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            textView.setText(pf6.M0(this.d ? 2131754425 : 2131745658, null));
            textView.setGravity(17);
            textView.setTypeface(ol.o());
            vub.X(textView, xtb.Ji, null);
            frameLayout2.addView(textView, tye.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new xs8(this, b));
            frameLayout.addView(frameLayout2, tye.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        e0();
        return this.fragmentView;
    }

    public final void d0() {
        if (this.d) {
            return;
        }
        if (this.c == null) {
            a5f.f(this.a);
            return;
        }
        LongSparseArray l = getUserConfig().l(this.a);
        sy9 sy9Var = this.c;
        l.put(sy9Var.d, sy9Var);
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
            arrayList2.add(new qy9(9));
            arrayList2.add(new qy9(3));
        }
        arrayList2.add(new qy9(5, pf6.M0(2131745644, null)));
        this.e = arrayList2.size();
        arrayList2.add(new qy9(6));
        this.f = arrayList2.size();
        arrayList2.add(new qy9(6));
        if (this.c != null) {
            M0 = pf6.M0(2131745639, null);
        } else {
            int i = this.a;
            M0 = i == 1 ? pf6.M0(2131745637, null) : i == 4 ? pf6.M0(2131745640, null) : i == 2 ? pf6.M0(2131745638, null) : null;
        }
        arrayList2.add(new qy9(7, M0));
        if (c0().b) {
            arrayList2.add(new qy9(5, pf6.M0(2131748411, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new qy9(8));
            this.h = arrayList2.size();
            arrayList2.add(new qy9(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new qy9(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new qy9((sy9) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new qy9(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new qy9(4));
            }
            arrayList2.add(new qy9(10));
        }
        py9 py9Var = this.n;
        if (py9Var != null) {
            if (arrayList != null) {
                py9Var.E(arrayList, arrayList2);
            } else {
                py9Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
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
            sy9 sy9Var = (sy9) ygc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = sy9Var;
            if (sy9Var == null) {
                this.d = true;
                this.c = new sy9();
                uy9 a = a5f.a(this.a);
                sy9 sy9Var2 = this.c;
                sy9Var2.a = a.a;
                sy9Var2.b = a.b;
                sy9Var2.c = a.c;
                sy9Var2.d = this.b;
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
