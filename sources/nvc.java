// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class nvc extends View {
    public final /* synthetic */ tvc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nvc(tvc tvcVar, Context context) {
        super(context);
        this.a = tvcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
