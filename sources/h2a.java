// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class h2a extends ViewGroup {
    public final int a;
    public final /* synthetic */ i2a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2a(i2a i2aVar, Context context) {
        super(context);
        this.b = i2aVar;
        this.a = cn.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k2a k2aVar = this.b.w;
        int measuredWidth = k2aVar.getMeasuredWidth();
        int measuredHeight = k2aVar.getMeasuredHeight();
        int i5 = this.a;
        k2aVar.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        k2a k2aVar = this.b.w;
        k2aVar.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = k2aVar.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), k2aVar.getMeasuredHeight());
    }
}
