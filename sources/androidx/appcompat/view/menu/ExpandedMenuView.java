package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements i87, g97, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public j87 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        wa7 L = wa7.L(context, attributeSet, b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) L.c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(L.z(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(L.z(1));
        }
        L.Q();
    }

    @Override // i87
    public final boolean a(n87 n87Var) {
        return this.a.q(n87Var, null, 0);
    }

    @Override // g97
    public final void b(j87 j87Var) {
        this.a = j87Var;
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
        a((n87) getAdapter().getItem(i));
    }
}
