// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lbc extends ViewGroup {
    public final /* synthetic */ t18 a;
    public final /* synthetic */ nbc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lbc(nbc nbcVar, Context context, t18 t18Var) {
        super(context);
        this.b = nbcVar;
        this.a = t18Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        nbc nbcVar = this.b;
        aVar = ((e) nbcVar).actionBar;
        aVar2 = ((e) nbcVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) nbcVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        b81 b81Var = nbcVar.E;
        b81Var.layout(0, 0, b81Var.getMeasuredWidth(), nbcVar.E.getMeasuredHeight());
        t18 t18Var = this.a;
        t18Var.layout(0, 0, t18Var.getMeasuredWidth(), t18Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        nbc nbcVar = this.b;
        aVar = ((e) nbcVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        b81 b81Var = nbcVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        aVar2 = ((e) nbcVar).actionBar;
        b81Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hl.M(3.0f) + aVar2.getMeasuredHeight(), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        setMeasuredDimension(size, size2);
    }
}
