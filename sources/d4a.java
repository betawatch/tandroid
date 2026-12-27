// default package

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class d4a implements a38 {
    public final int a;
    public final String b;
    public boolean c;

    public d4a(String str, int i) {
        this.a = i;
        this.b = str;
        e38.f(i).a(this, e38.W1);
        e38.f(i).a(this, e38.X1);
        hk4.I(i).k0(false, ConnectionsManager.FileTypeAudio, str, true);
    }

    public final void a() {
        int i = this.a;
        e38.f(i).n(this, e38.W1);
        e38.f(i).n(this, e38.X1);
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.W1) {
            String str = (String) objArr[0];
            if (this.c || !str.equals(this.b)) {
                return;
            }
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            kvc kvcVar = new kvc();
            kvcVar.file = inputFile;
            kvcVar.file_name = inputFile.name;
            String F = hk4.F(new File(inputFile.name));
            kvcVar.mime_type = F;
            if ("ogg".equals(F)) {
                kvcVar.mime_type = "audio/ogg";
            } else {
                kvcVar.mime_type = "audio/mpeg";
            }
            ConnectionsManager.getInstance(this.a).sendRequest(kvcVar, new lk5(this, (byte) 28));
        }
    }
}
