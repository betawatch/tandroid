// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class c2a extends ViewGroup {
    public final int a;
    public final /* synthetic */ d2a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2a(d2a d2aVar, Context context) {
        super(context);
        this.b = d2aVar;
        this.a = an.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        f2a f2aVar = this.b.w;
        int measuredWidth = f2aVar.getMeasuredWidth();
        int measuredHeight = f2aVar.getMeasuredHeight();
        int i5 = this.a;
        f2aVar.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        f2a f2aVar = this.b.w;
        f2aVar.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = f2aVar.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), f2aVar.getMeasuredHeight());
    }
}
