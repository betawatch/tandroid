// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sab extends dg9 {
    public int g3;
    public final /* synthetic */ sbb h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sab(sbb sbbVar, Context context) {
        super(context, null);
        this.h3 = sbbVar;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        xab xabVar;
        super.onMeasure(i, i2);
        if (this.g3 != getMeasuredHeight() && (xabVar = this.h3.X) != null) {
            xabVar.f();
        }
        this.g3 = getMeasuredHeight();
    }
}
