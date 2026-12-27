// default package

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e3a implements m28 {
    public final int a;
    public final String b;
    public boolean c;

    public e3a(String str, int i) {
        this.a = i;
        this.b = str;
        q28.f(i).a(this, q28.W1);
        q28.f(i).a(this, q28.X1);
        gk4.I(i).k0(false, ConnectionsManager.FileTypeAudio, str, true);
    }

    public final void a() {
        int i = this.a;
        q28.f(i).n(this, q28.W1);
        q28.f(i).n(this, q28.X1);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.W1) {
            String str = (String) objArr[0];
            if (this.c || !str.equals(this.b)) {
                return;
            }
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            cuc cucVar = new cuc();
            cucVar.file = inputFile;
            cucVar.file_name = inputFile.name;
            String F = gk4.F(new File(inputFile.name));
            cucVar.mime_type = F;
            if ("ogg".equals(F)) {
                cucVar.mime_type = "audio/ogg";
            } else {
                cucVar.mime_type = "audio/mpeg";
            }
            ConnectionsManager.getInstance(this.a).sendRequest(cucVar, new jk5(this, (byte) 28));
        }
    }
}
