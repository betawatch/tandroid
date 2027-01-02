// default package

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jm9 implements fq7 {
    public final int a;
    public final String b;
    public boolean c;

    public jm9(String str, int i) {
        this.a = i;
        this.b = str;
        jq7.f(i).a(this, jq7.W1);
        jq7.f(i).a(this, jq7.X1);
        sc4.I(i).k0(false, ConnectionsManager.FileTypeAudio, str, true);
    }

    public final void a() {
        int i = this.a;
        jq7.f(i).n(this, jq7.W1);
        jq7.f(i).n(this, jq7.X1);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.W1) {
            String str = (String) objArr[0];
            if (this.c || !str.equals(this.b)) {
                return;
            }
            qzb qzbVar = (qzb) objArr[1];
            rzd rzdVar = new rzd();
            rzdVar.file = qzbVar;
            rzdVar.file_name = qzbVar.name;
            String F = sc4.F(new File(qzbVar.name));
            rzdVar.mime_type = F;
            if ("ogg".equals(F)) {
                rzdVar.mime_type = "audio/ogg";
            } else {
                rzdVar.mime_type = "audio/mpeg";
            }
            ConnectionsManager.getInstance(this.a).sendRequest(rzdVar, new df5(this, (byte) 27));
        }
    }
}
