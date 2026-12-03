// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mdc extends ViewGroup {
    public final /* synthetic */ m38 a;
    public final /* synthetic */ odc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mdc(odc odcVar, Context context, m38 m38Var) {
        super(context);
        this.b = odcVar;
        this.a = m38Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        odc odcVar = this.b;
        aVar = ((e) odcVar).actionBar;
        aVar2 = ((e) odcVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) odcVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        y81 y81Var = odcVar.E;
        y81Var.layout(0, 0, y81Var.getMeasuredWidth(), odcVar.E.getMeasuredHeight());
        m38 m38Var = this.a;
        m38Var.layout(0, 0, m38Var.getMeasuredWidth(), m38Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        odc odcVar = this.b;
        aVar = ((e) odcVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        y81 y81Var = odcVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        aVar2 = ((e) odcVar).actionBar;
        y81Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ol.M(3.0f) + aVar2.getMeasuredHeight(), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        setMeasuredDimension(size, size2);
    }
}
