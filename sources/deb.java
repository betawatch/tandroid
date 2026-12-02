// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
