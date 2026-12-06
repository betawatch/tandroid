// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class laa extends ce9 implements beb {
    public final /* synthetic */ cba g3;
    public final /* synthetic */ cba h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public laa(cba cbaVar, Context context, b83 b83Var) {
        super(context, b83Var);
        this.h3 = cbaVar;
        this.g3 = cbaVar;
    }

    @Override // beb
    public final void b(int[] iArr) {
        iArr[0] = ul.M(this.g3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.h3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
