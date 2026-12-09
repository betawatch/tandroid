// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dgc extends ViewGroup {
    public final /* synthetic */ j68 a;
    public final /* synthetic */ fgc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgc(fgc fgcVar, Context context, j68 j68Var) {
        super(context);
        this.b = fgcVar;
        this.a = j68Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        fgc fgcVar = this.b;
        aVar = ((e) fgcVar).actionBar;
        aVar2 = ((e) fgcVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) fgcVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        k91 k91Var = fgcVar.E;
        k91Var.layout(0, 0, k91Var.getMeasuredWidth(), fgcVar.E.getMeasuredHeight());
        j68 j68Var = this.a;
        j68Var.layout(0, 0, j68Var.getMeasuredWidth(), j68Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        fgc fgcVar = this.b;
        aVar = ((e) fgcVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        k91 k91Var = fgcVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        aVar2 = ((e) fgcVar).actionBar;
        k91Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(3.0f) + aVar2.getMeasuredHeight(), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        setMeasuredDimension(size, size2);
    }
}
