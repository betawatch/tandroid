// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class pcb extends bi9 {
    public int f3;
    public final /* synthetic */ pdb g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pcb(pdb pdbVar, Context context) {
        super(context, null);
        this.g3 = pdbVar;
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        ucb ucbVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (ucbVar = this.g3.X) != null) {
            ucbVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
