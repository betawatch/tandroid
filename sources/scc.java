// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class scc extends ViewGroup {
    public final /* synthetic */ x28 a;
    public final /* synthetic */ ucc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public scc(ucc uccVar, Context context, x28 x28Var) {
        super(context);
        this.b = uccVar;
        this.a = x28Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        ucc uccVar = this.b;
        aVar = ((e) uccVar).actionBar;
        aVar2 = ((e) uccVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) uccVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        m81 m81Var = uccVar.E;
        m81Var.layout(0, 0, m81Var.getMeasuredWidth(), uccVar.E.getMeasuredHeight());
        x28 x28Var = this.a;
        x28Var.layout(0, 0, x28Var.getMeasuredWidth(), x28Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ucc uccVar = this.b;
        aVar = ((e) uccVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        m81 m81Var = uccVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        aVar2 = ((e) uccVar).actionBar;
        m81Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(3.0f) + aVar2.getMeasuredHeight(), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        setMeasuredDimension(size, size2);
    }
}
