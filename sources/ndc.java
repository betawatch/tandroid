// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ndc extends ViewGroup {
    public final /* synthetic */ n38 a;
    public final /* synthetic */ pdc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ndc(pdc pdcVar, Context context, n38 n38Var) {
        super(context);
        this.b = pdcVar;
        this.a = n38Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        pdc pdcVar = this.b;
        aVar = ((e) pdcVar).actionBar;
        aVar2 = ((e) pdcVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) pdcVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        y81 y81Var = pdcVar.E;
        y81Var.layout(0, 0, y81Var.getMeasuredWidth(), pdcVar.E.getMeasuredHeight());
        n38 n38Var = this.a;
        n38Var.layout(0, 0, n38Var.getMeasuredWidth(), n38Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        pdc pdcVar = this.b;
        aVar = ((e) pdcVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        y81 y81Var = pdcVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        aVar2 = ((e) pdcVar).actionBar;
        y81Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ol.M(3.0f) + aVar2.getMeasuredHeight(), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        setMeasuredDimension(size, size2);
    }
}
