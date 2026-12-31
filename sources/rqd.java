// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class rqd extends TLObject {
    public long attributes_hash;
    public int count;
    public int flags;
    public String next_offset;
    public int unlisted_count;
    public ArrayList<fwc> gifts = new ArrayList<>();
    public ArrayList<hwc> attributes = new ArrayList<>();
    public ArrayList<iqb> chats = new ArrayList<>();
    public ArrayList<iwc> counters = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    public static rqd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (rqd) TLObject.TLdeserialize("payments.ResaleStarGifts", i != -1803939105 ? i != 1330206437 ? null : new sqd() : new tqd(), inputSerializedData, i, z);
    }
}
