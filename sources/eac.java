// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class eac extends ViewGroup {
    public final /* synthetic */ m08 a;
    public final /* synthetic */ gac b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eac(gac gacVar, Context context, m08 m08Var) {
        super(context);
        this.b = gacVar;
        this.a = m08Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        gac gacVar = this.b;
        aVar = ((e) gacVar).actionBar;
        aVar2 = ((e) gacVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) gacVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        b81 b81Var = gacVar.E;
        b81Var.layout(0, 0, b81Var.getMeasuredWidth(), gacVar.E.getMeasuredHeight());
        m08 m08Var = this.a;
        m08Var.layout(0, 0, m08Var.getMeasuredWidth(), m08Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        gac gacVar = this.b;
        aVar = ((e) gacVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        b81 b81Var = gacVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        aVar2 = ((e) gacVar).actionBar;
        b81Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(3.0f) + aVar2.getMeasuredHeight(), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        setMeasuredDimension(size, size2);
    }
}
