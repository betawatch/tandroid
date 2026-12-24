// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class i3a extends ViewGroup {
    public final int a;
    public final /* synthetic */ j3a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3a(j3a j3aVar, Context context) {
        super(context);
        this.b = j3aVar;
        this.a = cn.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        l3a l3aVar = this.b.w;
        int measuredWidth = l3aVar.getMeasuredWidth();
        int measuredHeight = l3aVar.getMeasuredHeight();
        int i5 = this.a;
        l3aVar.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        l3a l3aVar = this.b.w;
        l3aVar.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = l3aVar.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), l3aVar.getMeasuredHeight());
    }
}
