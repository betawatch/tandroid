// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q3b extends u99 {
    public int f3;
    public final /* synthetic */ q4b g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3b(q4b q4bVar, Context context) {
        super(context, null);
        this.g3 = q4bVar;
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        v3b v3bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (v3bVar = this.g3.X) != null) {
            v3bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
