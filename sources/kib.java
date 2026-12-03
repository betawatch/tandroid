// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
