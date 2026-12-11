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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class SaveToGallerySettingsActivity extends org.telegram.ui.ActionBar.e {
    public int a;
    public int addExceptionRow;
    public long b;
    public w0a c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public t0a n;
    public ye9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public final void c0(ftb ftbVar, int i) {
        for (int i2 = 0; i2 < ftbVar.getChildCount(); i2++) {
            View childAt = ftbVar.getChildAt(i2);
            if ((childAt instanceof ca9) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                dxb M = hxb.M(i);
                ewb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                hxb.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 11));
        if (this.c != null) {
            boolean z = this.d;
            qta qtaVar = this.simpleActionBar;
            if (z) {
                qtaVar.setTitle(jh6.M0(2131747553, null));
            } else {
                qtaVar.setTitle(jh6.M0(2131745583, null));
            }
        } else {
            int i = this.a;
            qta qtaVar2 = this.simpleActionBar;
            if (i == 1) {
                qtaVar2.setTitle(jh6.M0(2131745575, null));
            } else if (i == 2) {
                qtaVar2.setTitle(jh6.M0(2131745582, null));
            } else {
                qtaVar2.setTitle(jh6.M0(2131745584, null));
            }
        }
        ye9 ye9Var = new ye9(context, null);
        this.r = ye9Var;
        ye9Var.y1();
        this.r.setSectionsDrawBackground(true);
        he3 he3Var = new he3();
        he3Var.n(400L);
        he3Var.o(r63.h);
        he3Var.C = false;
        he3Var.m = false;
        this.r.setItemAnimator(he3Var);
        this.r.setLayoutManager(new pa6());
        ye9 ye9Var2 = this.r;
        t0a t0aVar = new t0a(this);
        this.n = t0aVar;
        ye9Var2.setAdapter(t0aVar);
        this.r.setOnItemClickListener(new s0a(this));
        this.r.setOnItemLongClickListener(new s0a(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(awb.f(jwb.Di, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            textView.setText(jh6.M0(this.d ? 2131754425 : 2131745599, null));
            textView.setGravity(17);
            textView.setTypeface(am.o());
            hxb.X(textView, jwb.Hi, null);
            frameLayout2.addView(textView, b1f.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new mt8(this, (byte) 15));
            frameLayout.addView(frameLayout2, b1f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        f0();
        return this.fragmentView;
    }

    public final x0a d0() {
        w0a w0aVar = this.c;
        return w0aVar != null ? w0aVar : k7f.a(this.a);
    }

    public final void e0() {
        if (this.d) {
            return;
        }
        if (this.c == null) {
            k7f.f(this.a);
            return;
        }
        LongSparseArray l = getUserConfig().l(this.a);
        w0a w0aVar = this.c;
        l.put(w0aVar.d, w0aVar);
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
            arrayList2.add(new u0a(9));
            arrayList2.add(new u0a(3));
        }
        arrayList2.add(new u0a(5, jh6.M0(2131745585, null)));
        this.e = arrayList2.size();
        arrayList2.add(new u0a(6));
        this.f = arrayList2.size();
        arrayList2.add(new u0a(6));
        if (this.c != null) {
            M0 = jh6.M0(2131745580, null);
        } else {
            int i = this.a;
            M0 = i == 1 ? jh6.M0(2131745578, null) : i == 4 ? jh6.M0(2131745581, null) : i == 2 ? jh6.M0(2131745579, null) : null;
        }
        arrayList2.add(new u0a(7, M0));
        if (d0().b) {
            arrayList2.add(new u0a(5, jh6.M0(2131748395, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new u0a(8));
            this.h = arrayList2.size();
            arrayList2.add(new u0a(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new u0a(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new u0a((w0a) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new u0a(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new u0a(4));
            }
            arrayList2.add(new u0a(10));
        }
        t0a t0aVar = this.n;
        if (t0aVar != null) {
            if (arrayList != null) {
                t0aVar.E(arrayList, arrayList2);
            } else {
                t0aVar.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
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
            w0a w0aVar = (w0a) djc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = w0aVar;
            if (w0aVar == null) {
                this.d = true;
                this.c = new w0a();
                y0a a = k7f.a(this.a);
                w0a w0aVar2 = this.c;
                w0aVar2.a = a.a;
                w0aVar2.b = a.b;
                w0aVar2.c = a.c;
                w0aVar2.d = this.b;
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
