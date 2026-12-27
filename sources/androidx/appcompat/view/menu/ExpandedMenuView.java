package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements gf7, eg7, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public hf7 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        sh8 T = sh8.T(context, attributeSet, b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) T.c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(T.J(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(T.J(1));
        }
        T.X();
    }

    @Override // gf7
    public final boolean a(lf7 lf7Var) {
        return this.a.q(lf7Var, null, 0);
    }

    @Override // eg7
    public final void b(hf7 hf7Var) {
        this.a = hf7Var;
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
        a((lf7) getAdapter().getItem(i));
    }
}
