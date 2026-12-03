// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class t8a extends mc9 implements dcb {
    public final /* synthetic */ k9a f3;
    public final /* synthetic */ k9a g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8a(k9a k9aVar, Context context, w73 w73Var) {
        super(context, w73Var);
        this.g3 = k9aVar;
        this.f3 = k9aVar;
    }

    @Override // dcb
    public final void b(int[] iArr) {
        iArr[0] = ol.M(this.f3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.g3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
