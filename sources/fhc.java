// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class fhc extends TLObject {
    public long channel_id;
    public boolean comments;
    public int flags;
    public int max_id;
    public int read_max_id;
    public ArrayList<bnc> recent_repliers = new ArrayList<>();
    public int replies;
    public int replies_pts;

    public static fhc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (fhc) TLObject.TLdeserialize("MessageReplies", i != -2083123262 ? i != 1093204652 ? null : new hhc() : new ghc(), inputSerializedData, i, z);
    }
}
