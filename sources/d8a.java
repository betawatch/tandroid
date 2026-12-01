// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class d8a extends tb9 implements jbb {
    public final /* synthetic */ u8a f3;
    public final /* synthetic */ u8a g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8a(u8a u8aVar, Context context, d73 d73Var) {
        super(context, d73Var);
        this.g3 = u8aVar;
        this.f3 = u8aVar;
    }

    @Override // jbb
    public final void b(int[] iArr) {
        iArr[0] = gl.M(this.f3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.g3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
