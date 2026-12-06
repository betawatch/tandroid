// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jfc extends ViewGroup {
    public final /* synthetic */ c58 a;
    public final /* synthetic */ lfc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jfc(lfc lfcVar, Context context, c58 c58Var) {
        super(context);
        this.b = lfcVar;
        this.a = c58Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        lfc lfcVar = this.b;
        aVar = ((e) lfcVar).actionBar;
        aVar2 = ((e) lfcVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) lfcVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        e91 e91Var = lfcVar.E;
        e91Var.layout(0, 0, e91Var.getMeasuredWidth(), lfcVar.E.getMeasuredHeight());
        c58 c58Var = this.a;
        c58Var.layout(0, 0, c58Var.getMeasuredWidth(), c58Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        lfc lfcVar = this.b;
        aVar = ((e) lfcVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        e91 e91Var = lfcVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        aVar2 = ((e) lfcVar).actionBar;
        e91Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ul.M(3.0f) + aVar2.getMeasuredHeight(), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        setMeasuredDimension(size, size2);
    }
}
