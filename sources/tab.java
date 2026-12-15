// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tab extends eg9 {
    public int g3;
    public final /* synthetic */ tbb h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tab(tbb tbbVar, Context context) {
        super(context, null);
        this.h3 = tbbVar;
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        yab yabVar;
        super.onMeasure(i, i2);
        if (this.g3 != getMeasuredHeight() && (yabVar = this.h3.X) != null) {
            yabVar.f();
        }
        this.g3 = getMeasuredHeight();
    }
}
