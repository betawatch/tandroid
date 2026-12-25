// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class njb extends un9 {
    public int i3;
    public final /* synthetic */ mkb j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public njb(mkb mkbVar, Context context) {
        super(context, null);
        this.j3 = mkbVar;
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        sjb sjbVar;
        super.onMeasure(i, i2);
        if (this.i3 != getMeasuredHeight() && (sjbVar = this.j3.a0) != null) {
            sjbVar.f();
        }
        this.i3 = getMeasuredHeight();
    }
}
