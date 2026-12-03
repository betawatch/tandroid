// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class deb extends fa6 {
    public final /* synthetic */ feb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public deb(feb febVar, Context context, float f) {
        super(context, f);
        this.u0 = febVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
