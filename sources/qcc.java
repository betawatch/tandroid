// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qcc extends ViewGroup {
    public final /* synthetic */ w28 a;
    public final /* synthetic */ scc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qcc(scc sccVar, Context context, w28 w28Var) {
        super(context);
        this.b = sccVar;
        this.a = w28Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        scc sccVar = this.b;
        aVar = ((e) sccVar).actionBar;
        aVar2 = ((e) sccVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) sccVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        m81 m81Var = sccVar.E;
        m81Var.layout(0, 0, m81Var.getMeasuredWidth(), sccVar.E.getMeasuredHeight());
        w28 w28Var = this.a;
        w28Var.layout(0, 0, w28Var.getMeasuredWidth(), w28Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        scc sccVar = this.b;
        aVar = ((e) sccVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        m81 m81Var = sccVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        aVar2 = ((e) sccVar).actionBar;
        m81Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(3.0f) + aVar2.getMeasuredHeight(), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        setMeasuredDimension(size, size2);
    }
}
