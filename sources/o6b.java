// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class o6b extends mc9 {
    public int f3;
    public final /* synthetic */ p7b g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6b(p7b p7bVar, Context context) {
        super(context, null);
        this.g3 = p7bVar;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        u6b u6bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (u6bVar = this.g3.X) != null) {
            u6bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
