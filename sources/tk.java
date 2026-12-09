// default package

import android.net.Uri;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
