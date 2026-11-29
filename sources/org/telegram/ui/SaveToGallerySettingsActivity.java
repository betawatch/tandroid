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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class SaveToGallerySettingsActivity extends org.telegram.ui.ActionBar.e {
    public int a;
    public int addExceptionRow;
    public long b;
    public bw9 c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public yv9 n;
    public u99 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public final void b0(xnb xnbVar, int i) {
        for (int i2 = 0; i2 < xnbVar.getChildCount(); i2++) {
            View childAt = xnbVar.getChildAt(i2);
            if ((childAt instanceof t49) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                wrb M = asb.M(i);
                wqb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                asb.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final cw9 c0() {
        bw9 bw9Var = this.c;
        return bw9Var != null ? bw9Var : o1f.a(this.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ge0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 12));
        if (this.c != null) {
            boolean z = this.d;
            eoa eoaVar = this.simpleActionBar;
            if (z) {
                eoaVar.setTitle(nd6.M0(2131747590, null));
            } else {
                eoaVar.setTitle(nd6.M0(2131745623, null));
            }
        } else {
            int i = this.a;
            eoa eoaVar2 = this.simpleActionBar;
            if (i == 1) {
                eoaVar2.setTitle(nd6.M0(2131745615, null));
            } else if (i == 2) {
                eoaVar2.setTitle(nd6.M0(2131745622, null));
            } else {
                eoaVar2.setTitle(nd6.M0(2131745624, null));
            }
        }
        u99 u99Var = new u99(context, null);
        this.r = u99Var;
        u99Var.t1();
        this.r.setSectionsDrawBackground(true);
        hd3 hd3Var = new hd3();
        hd3Var.n(400L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        this.r.setItemAnimator(hd3Var);
        this.r.setLayoutManager(new v66());
        u99 u99Var2 = this.r;
        yv9 yv9Var = new yv9(this);
        this.n = yv9Var;
        u99Var2.setAdapter(yv9Var);
        this.r.setOnItemClickListener(new xv9(this));
        this.r.setOnItemLongClickListener(new xv9(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(sqb.f(brb.Fi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            textView.setText(nd6.M0(this.d ? 2131754425 : 2131745639, null));
            textView.setGravity(17);
            textView.setTypeface(hm.o());
            asb.X(textView, brb.Ji, null);
            frameLayout2.addView(textView, dve.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new uo8(this, (byte) 14));
            frameLayout.addView(frameLayout2, dve.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        e0();
        return this.fragmentView;
    }

    public final void d0() {
        if (this.d) {
            return;
        }
        if (this.c == null) {
            o1f.f(this.a);
            return;
        }
        LongSparseArray l = getUserConfig().l(this.a);
        bw9 bw9Var = this.c;
        l.put(bw9Var.d, bw9Var);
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
            arrayList2.add(new zv9(9));
            arrayList2.add(new zv9(3));
        }
        arrayList2.add(new zv9(5, nd6.M0(2131745625, null)));
        this.e = arrayList2.size();
        arrayList2.add(new zv9(6));
        this.f = arrayList2.size();
        arrayList2.add(new zv9(6));
        if (this.c != null) {
            M0 = nd6.M0(2131745620, null);
        } else {
            int i = this.a;
            M0 = i == 1 ? nd6.M0(2131745618, null) : i == 4 ? nd6.M0(2131745621, null) : i == 2 ? nd6.M0(2131745619, null) : null;
        }
        arrayList2.add(new zv9(7, M0));
        if (c0().b) {
            arrayList2.add(new zv9(5, nd6.M0(2131748390, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new zv9(8));
            this.h = arrayList2.size();
            arrayList2.add(new zv9(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new zv9(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new zv9((bw9) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new zv9(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new zv9(4));
            }
            arrayList2.add(new zv9(10));
        }
        yv9 yv9Var = this.n;
        if (yv9Var != null) {
            if (arrayList != null) {
                yv9Var.E(arrayList, arrayList2);
            } else {
                yv9Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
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
            bw9 bw9Var = (bw9) aec.h(this.currentAccount).l(this.a).get(this.b);
            this.c = bw9Var;
            if (bw9Var == null) {
                this.d = true;
                this.c = new bw9();
                dw9 a = o1f.a(this.a);
                bw9 bw9Var2 = this.c;
                bw9Var2.a = a.a;
                bw9Var2.b = a.b;
                bw9Var2.c = a.c;
                bw9Var2.d = this.b;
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
