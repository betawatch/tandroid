package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements se7, qf7, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public te7 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        sg8 T = sg8.T(context, attributeSet, b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) T.c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(T.J(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(T.J(1));
        }
        T.X();
    }

    @Override // se7
    public final boolean a(xe7 xe7Var) {
        return this.a.q(xe7Var, null, 0);
    }

    @Override // qf7
    public final void b(te7 te7Var) {
        this.a = te7Var;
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
        a((xe7) getAdapter().getItem(i));
    }
}
