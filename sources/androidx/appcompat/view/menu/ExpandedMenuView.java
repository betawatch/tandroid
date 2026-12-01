package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements j57, h67, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public k57 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        gs9 s = gs9.s(context, attributeSet, b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) s.c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(s.k(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(s.k(1));
        }
        s.x();
    }

    @Override // j57
    public final boolean a(o57 o57Var) {
        return this.a.q(o57Var, null, 0);
    }

    @Override // h67
    public final void b(k57 k57Var) {
        this.a = k57Var;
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
        a((o57) getAdapter().getItem(i));
    }
}
