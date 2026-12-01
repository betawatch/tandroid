// default package

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class tr9 implements kr7 {
    public final int a;
    public final String b;
    public boolean c;

    public tr9(String str, int i) {
        this.a = i;
        this.b = str;
        or7.f(i).a(this, or7.U1);
        or7.f(i).a(this, or7.V1);
        ud4.H(i).j0(false, ConnectionsManager.FileTypeAudio, str, true);
    }

    public final void a() {
        int i = this.a;
        or7.f(i).n(this, or7.U1);
        or7.f(i).n(this, or7.V1);
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.U1) {
            String str = (String) objArr[0];
            if (this.c || !str.equals(this.b)) {
                return;
            }
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            TL_account.uploadRingtone uploadringtone = new TL_account.uploadRingtone();
            uploadringtone.file = inputFile;
            uploadringtone.file_name = inputFile.name;
            String E = ud4.E(new File(inputFile.name));
            uploadringtone.mime_type = E;
            if ("ogg".equals(E)) {
                uploadringtone.mime_type = "audio/ogg";
            } else {
                uploadringtone.mime_type = "audio/mpeg";
            }
            ConnectionsManager.getInstance(this.a).sendRequest(uploadringtone, new l45(this, (byte) 29));
        }
    }
}
