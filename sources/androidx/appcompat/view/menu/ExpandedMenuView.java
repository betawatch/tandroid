package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements n67, l77, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public o67 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        du9 u = du9.u(context, attributeSet, b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) u.c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(u.l(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(u.l(1));
        }
        u.x();
    }

    @Override // n67
    public final boolean a(s67 s67Var) {
        return this.a.q(s67Var, null, 0);
    }

    @Override // l77
    public final void b(o67 o67Var) {
        this.a = o67Var;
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
        a((s67) getAdapter().getItem(i));
    }
}
