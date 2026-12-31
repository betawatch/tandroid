// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class f7a extends rb9 implements z8b {
    public final /* synthetic */ u7a i3;
    public final /* synthetic */ u7a j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7a(u7a u7aVar, Context context, j63 j63Var) {
        super(context, j63Var);
        this.j3 = u7aVar;
        this.i3 = u7aVar;
    }

    @Override // z8b
    public final void b(int[] iArr) {
        iArr[0] = pm.M(this.i3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.j3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
