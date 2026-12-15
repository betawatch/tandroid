// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class kmb extends gp5 {
    public final /* synthetic */ smb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kmb(smb smbVar, Context context) {
        super(context);
        this.a = smbVar;
    }

    @Override // gp5, android.view.View
    public final void invalidate() {
        super.invalidate();
        k40 k40Var = this.a.G0;
        if (k40Var != null) {
            k40Var.m();
        }
    }
}
