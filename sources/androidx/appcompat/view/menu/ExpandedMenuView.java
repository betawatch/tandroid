package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements e37, c47, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public f37 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        lu6 J0 = lu6.J0(context, attributeSet, b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) J0.c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(J0.D0(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(J0.D0(1));
        }
        J0.O0();
    }

    @Override // e37
    public final boolean a(j37 j37Var) {
        return this.a.q(j37Var, null, 0);
    }

    @Override // c47
    public final void b(f37 f37Var) {
        this.a = f37Var;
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
        a((j37) getAdapter().getItem(i));
    }
}
