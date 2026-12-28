// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class pjc extends TLObject {
    public boolean chosen;
    public boolean correct;
    public int flags;
    public byte[] option;
    public ArrayList<cic> recent_voters;
    public int voters;

    public static pjc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (pjc) TLObject.TLdeserialize("PollAnswerVoters", i != 910500618 ? i != 997055186 ? null : new TLRPC.TL_pollAnswerVoters_layer223() : new qjc(), inputSerializedData, i, z);
    }
}
