// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class uoc extends TLObject {
    public boolean chosen;
    public boolean correct;
    public int flags;
    public byte[] option;
    public ArrayList<bnc> recent_voters;
    public int voters;

    public static uoc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (uoc) TLObject.TLdeserialize("PollAnswerVoters", i != 910500618 ? i != 997055186 ? null : new TLRPC.TL_pollAnswerVoters_layer223() : new voc(), inputSerializedData, i, z);
    }
}
