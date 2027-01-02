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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class SaveToGallerySettingsActivity extends org.telegram.ui.ActionBar.e {
    public int a;
    public int addExceptionRow;
    public long b;
    public zs9 c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public d83 n;
    public a89 r;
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
        this.simpleActionBar.setBackButtonDrawable(new ye0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 19));
        if (this.c != null) {
            boolean z = this.d;
            sja sjaVar = this.simpleActionBar;
            if (z) {
                sjaVar.setTitle(md6.M0(2131747427, null));
            } else {
                sjaVar.setTitle(md6.M0(2131745456, null));
            }
        } else {
            int i = this.a;
            sja sjaVar2 = this.simpleActionBar;
            if (i == 1) {
                sjaVar2.setTitle(md6.M0(2131745448, null));
            } else if (i == 2) {
                sjaVar2.setTitle(md6.M0(2131745455, null));
            } else {
                sjaVar2.setTitle(md6.M0(2131745457, null));
            }
        }
        a89 a89Var = new a89(context, null);
        this.r = a89Var;
        a89Var.z1();
        this.r.setSectionsDrawBackground(true);
        wb3 wb3Var = new wb3();
        wb3Var.n(400L);
        wb3Var.o(q33.h);
        wb3Var.C = false;
        wb3Var.m = false;
        this.r.setItemAnimator(wb3Var);
        this.r.setLayoutManager(new h66());
        a89 a89Var2 = this.r;
        d83 d83Var = new d83(this, (byte) 7);
        this.n = d83Var;
        a89Var2.setAdapter(d83Var);
        this.r.setOnItemClickListener(new ws9(this));
        this.r.setOnItemLongClickListener(new ws9(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(wue.f(eve.xi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            textView.setText(md6.M0(this.d ? 2131754425 : 2131745472, null));
            textView.setGravity(17);
            textView.setTypeface(pm.o());
            fwe.X(textView, eve.Bi, null);
            frameLayout2.addView(textView, f2i.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new cl8(this, (byte) 17));
            frameLayout.addView(frameLayout2, f2i.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        k0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.r;
    }

    public final void h0(ase aseVar, int i) {
        for (int i2 = 0; i2 < aseVar.getChildCount(); i2++) {
            View childAt = aseVar.getChildAt(i2);
            if ((childAt instanceof p39) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                bwe M = fwe.M(i);
                ave resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                fwe.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final at9 i0() {
        zs9 zs9Var = this.c;
        return zs9Var != null ? zs9Var : e9i.a(this.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.d) {
            return;
        }
        if (this.c == null) {
            e9i.f(this.a);
            return;
        }
        LongSparseArray l = getUserConfig().l(this.a);
        zs9 zs9Var = this.c;
        l.put(zs9Var.d, zs9Var);
        getUserConfig().z(this.a, l);
    }

    public final void k0() {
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
            arrayList2.add(new xs9(9));
            arrayList2.add(new xs9(3));
        }
        arrayList2.add(new xs9(5, md6.M0(2131745458, null)));
        this.e = arrayList2.size();
        arrayList2.add(new xs9(6));
        this.f = arrayList2.size();
        arrayList2.add(new xs9(6));
        if (this.c != null) {
            M0 = md6.M0(2131745453, null);
        } else {
            int i = this.a;
            M0 = i == 1 ? md6.M0(2131745451, null) : i == 4 ? md6.M0(2131745454, null) : i == 2 ? md6.M0(2131745452, null) : null;
        }
        arrayList2.add(new xs9(7, M0));
        if (i0().b) {
            arrayList2.add(new xs9(5, md6.M0(2131748274, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new xs9(8));
            this.h = arrayList2.size();
            arrayList2.add(new xs9(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new xs9(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new xs9((zs9) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new xs9(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new xs9(4));
            }
            arrayList2.add(new xs9(10));
        }
        d83 d83Var = this.n;
        if (d83Var != null) {
            if (arrayList != null) {
                d83Var.E(arrayList, arrayList2);
            } else {
                d83Var.f();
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
            zs9 zs9Var = (zs9) yhf.h(this.currentAccount).l(this.a).get(this.b);
            this.c = zs9Var;
            if (zs9Var == null) {
                this.d = true;
                this.c = new zs9();
                bt9 a = e9i.a(this.a);
                zs9 zs9Var2 = this.c;
                zs9Var2.a = a.a;
                zs9Var2.b = a.b;
                zs9Var2.c = a.c;
                zs9Var2.d = this.b;
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
