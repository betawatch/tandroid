package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements i57, g67, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public j57 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        is9 s = is9.s(context, attributeSet, b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) s.c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(s.k(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(s.k(1));
        }
        s.x();
    }

    @Override // i57
    public final boolean a(n57 n57Var) {
        return this.a.q(n57Var, null, 0);
    }

    @Override // g67
    public final void b(j57 j57Var) {
        this.a = j57Var;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        a((n57) getAdapter().getItem(i));
    }
}
