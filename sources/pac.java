// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pac extends ViewGroup {
    public final /* synthetic */ x08 a;
    public final /* synthetic */ rac b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pac(rac racVar, Context context, x08 x08Var) {
        super(context);
        this.b = racVar;
        this.a = x08Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        rac racVar = this.b;
        aVar = ((e) racVar).actionBar;
        aVar2 = ((e) racVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) racVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        b91 b91Var = racVar.E;
        b91Var.layout(0, 0, b91Var.getMeasuredWidth(), racVar.E.getMeasuredHeight());
        x08 x08Var = this.a;
        x08Var.layout(0, 0, x08Var.getMeasuredWidth(), x08Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        rac racVar = this.b;
        aVar = ((e) racVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        b91 b91Var = racVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        aVar2 = ((e) racVar).actionBar;
        b91Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hm.L(3.0f) + aVar2.getMeasuredHeight(), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        setMeasuredDimension(size, size2);
    }
}
