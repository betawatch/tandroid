package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements o57, m67, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public p57 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        c27 I = c27.I(context, attributeSet, b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) I.c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(I.B(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(I.B(1));
        }
        I.N();
    }

    @Override // o57
    public final boolean a(t57 t57Var) {
        return this.a.q(t57Var, null, 0);
    }

    @Override // m67
    public final void b(p57 p57Var) {
        this.a = p57Var;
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
        a((t57) getAdapter().getItem(i));
    }
}
