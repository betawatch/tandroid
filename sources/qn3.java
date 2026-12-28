// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qn3 {
    public final int a;
    public final nn3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public String g;
    public final ArrayList h = new ArrayList();
    public boolean i = false;

    public qn3(int i, nn3 nn3Var) {
        this.a = i;
        this.b = nn3Var;
    }

    public final void a() {
        if (this.c || this.e) {
            return;
        }
        this.c = true;
        boolean z = this.d;
        int i = this.a;
        if (!z) {
            pn3 pn3Var = new pn3(this, (byte) 0);
            xl7 b0 = xl7.b0(i);
            b0.a.b(new u03(this, b0, pn3Var, (byte) 5));
            return;
        }
        mpd mpdVar = new mpd();
        mpdVar.limit = 20;
        String str = this.g;
        if (str == null) {
            str = "";
        }
        mpdVar.offset = str;
        ConnectionsManager.getInstance(i).sendRequest(mpdVar, new fg(this, (byte) 18));
    }
}
