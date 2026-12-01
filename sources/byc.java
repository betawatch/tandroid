// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class byc extends View {
    public final /* synthetic */ hyc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public byc(hyc hycVar, Context context) {
        super(context);
        this.a = hycVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
