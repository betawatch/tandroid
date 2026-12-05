// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c8b extends td9 {
    public int f3;
    public final /* synthetic */ c9b g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8b(c9b c9bVar, Context context) {
        super(context, null);
        this.g3 = c9bVar;
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        h8b h8bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (h8bVar = this.g3.X) != null) {
            h8bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
