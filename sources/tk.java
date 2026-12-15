// default package

import android.net.Uri;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
