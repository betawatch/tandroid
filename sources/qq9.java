// default package

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qq9 implements ss7 {
    public final int a;
    public final String b;
    public boolean c;

    public qq9(String str, int i) {
        this.a = i;
        this.b = str;
        ws7.f(i).a(this, ws7.W1);
        ws7.f(i).a(this, ws7.X1);
        le4.I(i).k0(false, ConnectionsManager.FileTypeAudio, str, true);
    }

    public final void a() {
        int i = this.a;
        ws7.f(i).n(this, ws7.W1);
        ws7.f(i).n(this, ws7.X1);
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.W1) {
            String str = (String) objArr[0];
            if (this.c || !str.equals(this.b)) {
                return;
            }
            k1c k1cVar = (k1c) objArr[1];
            mzd mzdVar = new mzd();
            mzdVar.file = k1cVar;
            mzdVar.file_name = k1cVar.name;
            String F = le4.F(new File(k1cVar.name));
            mzdVar.mime_type = F;
            if ("ogg".equals(F)) {
                mzdVar.mime_type = "audio/ogg";
            } else {
                mzdVar.mime_type = "audio/mpeg";
            }
            ConnectionsManager.getInstance(this.a).sendRequest(mzdVar, new zg5(this, (byte) 27));
        }
    }
}
