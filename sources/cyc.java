// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class cyc extends View {
    public final /* synthetic */ iyc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cyc(iyc iycVar, Context context) {
        super(context);
        this.a = iycVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
