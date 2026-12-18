// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class s1a extends ViewGroup {
    public final int a;
    public final /* synthetic */ t1a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1a(t1a t1aVar, Context context) {
        super(context);
        this.b = t1aVar;
        this.a = cm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        v1a v1aVar = this.b.w;
        int measuredWidth = v1aVar.getMeasuredWidth();
        int measuredHeight = v1aVar.getMeasuredHeight();
        int i5 = this.a;
        v1aVar.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        v1a v1aVar = this.b.w;
        v1aVar.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = v1aVar.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), v1aVar.getMeasuredHeight());
    }
}
