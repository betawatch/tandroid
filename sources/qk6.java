// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qk6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk6 b;

    public /* synthetic */ qk6(vk6 vk6Var, byte b) {
        this.a = b;
        this.b = vk6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        vk6 vk6Var = this.b;
        switch (b) {
            case 0:
                vk6Var.v0.finishFragment();
                break;
            default:
                vk6Var.v0.finishFragment();
                break;
        }
    }
}
