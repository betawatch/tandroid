// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fkb extends oo9 {
    public int i3;
    public final /* synthetic */ elb j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fkb(elb elbVar, Context context) {
        super(context, null);
        this.j3 = elbVar;
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        kkb kkbVar;
        super.onMeasure(i, i2);
        if (this.i3 != getMeasuredHeight() && (kkbVar = this.j3.a0) != null) {
            kkbVar.f();
        }
        this.i3 = getMeasuredHeight();
    }
}
