// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class m71 extends e {
    public k71 a;
    public ye9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public m71(Bundle bundle) {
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
        arrayList2.add(new l71(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new l71(2, (d71) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new l71(3, null));
            arrayList2.add(new l71(4, null));
        }
        arrayList2.add(new l71(3, null));
        k71 k71Var = this.a;
        if (k71Var != null) {
            if (arrayList != null) {
                k71Var.E(arrayList, arrayList2);
            } else {
                k71Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 14));
        this.simpleActionBar.setTitle(jh6.M0(2131747570, null));
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.y1();
        this.b.setSectionsDrawBackground(true);
        he3 he3Var = new he3();
        he3Var.C = false;
        he3Var.m = false;
        this.b.setItemAnimator(he3Var);
        this.b.setLayoutManager(new pa6());
        ye9 ye9Var2 = this.b;
        k71 k71Var = new k71(this);
        this.a = k71Var;
        ye9Var2.setAdapter(k71Var);
        this.b.setOnItemClickListener(new mh0(this, (byte) 20));
        frameLayout.addView(this.b);
        a0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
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
