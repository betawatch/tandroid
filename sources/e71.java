// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class e71 extends e {
    public d83 a;
    public a89 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public e71(Bundle bundle) {
        super(bundle);
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ye0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 14));
        this.simpleActionBar.setTitle(md6.M0(2131747444, null));
        a89 a89Var = new a89(context, null);
        this.b = a89Var;
        a89Var.z1();
        this.b.setSectionsDrawBackground(true);
        wb3 wb3Var = new wb3();
        wb3Var.C = false;
        wb3Var.m = false;
        this.b.setItemAnimator(wb3Var);
        this.b.setLayoutManager(new h66());
        a89 a89Var2 = this.b;
        d83 d83Var = new d83(this, (byte) 3);
        this.a = d83Var;
        a89Var2.setAdapter(d83Var);
        this.b.setOnItemClickListener(new tf0(this, (byte) 22));
        frameLayout.addView(this.b);
        e0();
        return this.fragmentView;
    }

    public final void e0() {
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
        arrayList2.add(new d71(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new d71(2, (w61) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new d71(3, null));
            arrayList2.add(new d71(4, null));
        }
        arrayList2.add(new d71(3, null));
        d83 d83Var = this.a;
        if (d83Var != null) {
            if (arrayList != null) {
                d83Var.E(arrayList, arrayList2);
            } else {
                d83Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.e = getArguments().getInt(TeXSymbolParser.TYPE_ATTR);
        e0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
