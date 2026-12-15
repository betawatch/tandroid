// default package

import android.net.Uri;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class tk implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk b;

    public /* synthetic */ tk(vk vkVar, byte b) {
        this.a = b;
        this.b = vkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vk vkVar = this.b;
        switch (b) {
            case 0:
                vkVar.a.unregisterReceiver(vkVar.d);
                break;
            case 1:
                vkVar.a();
                break;
            default:
                Uri uri = vk.g;
                vkVar.b();
                break;
        }
    }
}
