package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements o97, ma7, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public p97 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        on9 G = on9.G(context, attributeSet, b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) G.c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(G.u(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(G.u(1));
        }
        G.M();
    }

    @Override // o97
    public final boolean a(t97 t97Var) {
        return this.a.q(t97Var, null, 0);
    }

    @Override // ma7
    public final void b(p97 p97Var) {
        this.a = p97Var;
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
        a((t97) getAdapter().getItem(i));
    }
}
