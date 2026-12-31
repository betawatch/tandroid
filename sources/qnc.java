// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class qnc extends TLObject {
    public boolean checkedExpired;
    public int flags;
    public int max_read_id;
    public bnc peer;
    public ArrayList<e0d> stories = new ArrayList<>();

    public static qnc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qnc) TLObject.TLdeserialize("PeerStories", i != -2045664768 ? i != -1707742823 ? null : new rnc() : new TL_stories.TL_peerStories_layer162(), inputSerializedData, i, z);
    }
}
