// default package

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_uploadRingtone;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class j3a implements r28 {
    public final int a;
    public final String b;
    public boolean c;

    public j3a(String str, int i) {
        this.a = i;
        this.b = str;
        v28.f(i).a(this, v28.W1);
        v28.f(i).a(this, v28.X1);
        mk4.I(i).k0(false, ConnectionsManager.FileTypeAudio, str, true);
    }

    public final void a() {
        int i = this.a;
        v28.f(i).n(this, v28.W1);
        v28.f(i).n(this, v28.X1);
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.W1) {
            String str = (String) objArr[0];
            if (this.c || !str.equals(this.b)) {
                return;
            }
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            TLMethod_account_uploadRingtone tLMethod_account_uploadRingtone = new TLMethod_account_uploadRingtone();
            tLMethod_account_uploadRingtone.file = inputFile;
            tLMethod_account_uploadRingtone.file_name = inputFile.name;
            String F = mk4.F(new File(inputFile.name));
            tLMethod_account_uploadRingtone.mime_type = F;
            if ("ogg".equals(F)) {
                tLMethod_account_uploadRingtone.mime_type = "audio/ogg";
            } else {
                tLMethod_account_uploadRingtone.mime_type = "audio/mpeg";
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_uploadRingtone, new qk5(this, (byte) 28));
        }
    }
}
