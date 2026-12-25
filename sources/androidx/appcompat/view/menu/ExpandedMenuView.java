package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements af7, yf7, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public bf7 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        xg8 R = xg8.R(context, attributeSet, b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) R.c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(R.G(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(R.G(1));
        }
        R.X();
    }

    @Override // af7
    public final boolean a(ff7 ff7Var) {
        return this.a.q(ff7Var, null, 0);
    }

    @Override // yf7
    public final void b(bf7 bf7Var) {
        this.a = bf7Var;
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
        a((ff7) getAdapter().getItem(i));
    }
}
