// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class a91 extends e {
    public y81 a;
    public oo9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public a91(Bundle bundle) {
        super(bundle);
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 14));
        this.simpleActionBar.setTitle(qo6.M0(2131747477, null));
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        lh3 lh3Var = new lh3();
        lh3Var.C = false;
        lh3Var.m = false;
        this.b.setItemAnimator(lh3Var);
        this.b.setLayoutManager(new xh6());
        oo9 oo9Var2 = this.b;
        y81 y81Var = new y81(this);
        this.a = y81Var;
        oo9Var2.setAdapter(y81Var);
        this.b.setOnItemClickListener(new tg0(this, (byte) 22));
        frameLayout.addView(this.b);
        h0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0() {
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
        arrayList2.add(new z81(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new z81(2, (r81) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new z81(3, null));
            arrayList2.add(new z81(4, null));
        }
        arrayList2.add(new z81(3, null));
        y81 y81Var = this.a;
        if (y81Var != null) {
            if (arrayList != null) {
                y81Var.E(arrayList, arrayList2);
            } else {
                y81Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.e = getArguments().getInt(TeXSymbolParser.TYPE_ATTR);
        h0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
