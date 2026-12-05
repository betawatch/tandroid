// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cfc extends ViewGroup {
    public final /* synthetic */ v48 a;
    public final /* synthetic */ efc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfc(efc efcVar, Context context, v48 v48Var) {
        super(context);
        this.b = efcVar;
        this.a = v48Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        efc efcVar = this.b;
        aVar = ((e) efcVar).actionBar;
        aVar2 = ((e) efcVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) efcVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        z81 z81Var = efcVar.E;
        z81Var.layout(0, 0, z81Var.getMeasuredWidth(), efcVar.E.getMeasuredHeight());
        v48 v48Var = this.a;
        v48Var.layout(0, 0, v48Var.getMeasuredWidth(), v48Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        efc efcVar = this.b;
        aVar = ((e) efcVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        z81 z81Var = efcVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        aVar2 = ((e) efcVar).actionBar;
        z81Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pl.M(3.0f) + aVar2.getMeasuredHeight(), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        setMeasuredDimension(size, size2);
    }
}
