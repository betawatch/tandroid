// default package

import java.io.File;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pw9 implements ax7 {
    public final int a;
    public final String b;
    public boolean c;

    public pw9(String str, int i) {
        this.a = i;
        this.b = str;
        ex7.f(i).a(this, ex7.W1);
        ex7.f(i).a(this, ex7.X1);
        pg4.I(i).k0(false, ConnectionsManager.FileTypeAudio, str, true);
    }

    public final void a() {
        int i = this.a;
        ex7.f(i).n(this, ex7.W1);
        ex7.f(i).n(this, ex7.X1);
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.W1) {
            String str = (String) objArr[0];
            if (this.c || !str.equals(this.b)) {
                return;
            }
            g6c g6cVar = (g6c) objArr[1];
            kqd kqdVar = new kqd();
            kqdVar.file = g6cVar;
            kqdVar.file_name = g6cVar.name;
            String F = pg4.F(new File(g6cVar.name));
            kqdVar.mime_type = F;
            if ("ogg".equals(F)) {
                kqdVar.mime_type = "audio/ogg";
            } else {
                kqdVar.mime_type = "audio/mpeg";
            }
            ConnectionsManager.getInstance(this.a).sendRequest(kqdVar, new yj5(this, (byte) 27));
        }
    }
}
