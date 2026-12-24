// default package

import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_getSavedMusicIds;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jq7 {
    public final int a;
    public final HashSet b = new HashSet();
    public boolean c;
    public boolean d;

    public jq7(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.c = true;
        TLMethod_account_getSavedMusicIds tLMethod_account_getSavedMusicIds = new TLMethod_account_getSavedMusicIds();
        tLMethod_account_getSavedMusicIds.hash = 0L;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getSavedMusicIds, new uk5(this, (byte) 12));
    }
}
