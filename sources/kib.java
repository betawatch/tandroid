// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class kib extends mh6 {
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
