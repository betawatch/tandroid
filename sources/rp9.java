// default package

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rp9 implements kp7 {
    public final int a;
    public final String b;
    public boolean c;

    public rp9(String str, int i) {
        this.a = i;
        this.b = str;
        op7.f(i).a(this, op7.U1);
        op7.f(i).a(this, op7.V1);
        ad4.G(i).h0(false, ConnectionsManager.FileTypeAudio, str, true);
    }

    public final void a() {
        int i = this.a;
        op7.f(i).n(this, op7.U1);
        op7.f(i).n(this, op7.V1);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.U1) {
            String str = (String) objArr[0];
            if (this.c || !str.equals(this.b)) {
                return;
            }
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            TL_account.uploadRingtone uploadringtone = new TL_account.uploadRingtone();
            uploadringtone.file = inputFile;
            uploadringtone.file_name = inputFile.name;
            String D = ad4.D(new File(inputFile.name));
            uploadringtone.mime_type = D;
            if ("ogg".equals(D)) {
                uploadringtone.mime_type = "audio/ogg";
            } else {
                uploadringtone.mime_type = "audio/mpeg";
            }
            ConnectionsManager.getInstance(this.a).sendRequest(uploadringtone, new o35(this, (byte) 29));
        }
    }
}
