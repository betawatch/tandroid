package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements ce7, af7, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public de7 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        e29 T = e29.T(context, attributeSet, b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) T.c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(T.G(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(T.G(1));
        }
        T.X();
    }

    @Override // ce7
    public final boolean a(he7 he7Var) {
        return this.a.q(he7Var, null, 0);
    }

    @Override // af7
    public final void b(de7 de7Var) {
        this.a = de7Var;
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
        a((he7) getAdapter().getItem(i));
    }
}
