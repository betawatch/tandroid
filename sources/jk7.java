// default package

import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_getSavedMusicIds;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jk7 {
    public final int a;
    public final HashSet b = new HashSet();
    public boolean c;
    public boolean d;

    public jk7(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.c = true;
        TLMethod_account_getSavedMusicIds tLMethod_account_getSavedMusicIds = new TLMethod_account_getSavedMusicIds();
        tLMethod_account_getSavedMusicIds.hash = 0L;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getSavedMusicIds, new ef5(this, (byte) 12));
    }
}
