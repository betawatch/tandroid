// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class utf extends View {
    public final /* synthetic */ auf a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public utf(auf aufVar, Context context) {
        super(context);
        this.a = aufVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
