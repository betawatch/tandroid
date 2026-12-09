// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h9b extends hf9 {
    public int g3;
    public final /* synthetic */ hab h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9b(hab habVar, Context context) {
        super(context, null);
        this.h3 = habVar;
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        m9b m9bVar;
        super.onMeasure(i, i2);
        if (this.g3 != getMeasuredHeight() && (m9bVar = this.h3.X) != null) {
            m9bVar.f();
        }
        this.g3 = getMeasuredHeight();
    }
}
