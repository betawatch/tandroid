package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements pf7, ng7, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public qf7 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        xh8 R = xh8.R(context, attributeSet, b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) R.c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(R.G(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(R.G(1));
        }
        R.X();
    }

    @Override // pf7
    public final boolean a(uf7 uf7Var) {
        return this.a.q(uf7Var, null, 0);
    }

    @Override // ng7
    public final void b(qf7 qf7Var) {
        this.a = qf7Var;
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
        a((uf7) getAdapter().getItem(i));
    }
}
