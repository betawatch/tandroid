// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class p71 extends e {
    public n71 a;
    public ag9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public p71(Bundle bundle) {
        super(bundle);
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    public final void a0() {
        ArrayList arrayList;
        boolean z = this.isPaused;
        ArrayList arrayList2 = this.c;
        if (z || this.a == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        }
        arrayList2.clear();
        arrayList2.add(new o71(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new o71(2, (g71) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new o71(3, null));
            arrayList2.add(new o71(4, null));
        }
        arrayList2.add(new o71(3, null));
        n71 n71Var = this.a;
        if (n71Var != null) {
            if (arrayList != null) {
                n71Var.E(arrayList, arrayList2);
            } else {
                n71Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 14));
        this.simpleActionBar.setTitle(fi6.M0(2131747554, null));
        ag9 ag9Var = new ag9(context, null);
        this.b = ag9Var;
        ag9Var.y1();
        this.b.setSectionsDrawBackground(true);
        ve3 ve3Var = new ve3();
        ve3Var.C = false;
        ve3Var.m = false;
        this.b.setItemAnimator(ve3Var);
        this.b.setLayoutManager(new lb6());
        ag9 ag9Var2 = this.b;
        n71 n71Var = new n71(this);
        this.a = n71Var;
        ag9Var2.setAdapter(n71Var);
        this.b.setOnItemClickListener(new mh0(this, (byte) 20));
        frameLayout.addView(this.b);
        a0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.e = getArguments().getInt(TeXSymbolParser.TYPE_ATTR);
        a0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
