// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
