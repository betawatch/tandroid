// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class kib extends nh6 {
    public final /* synthetic */ lib S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kib(lib libVar, Context context, float f) {
        super(context, f);
        this.S = libVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
