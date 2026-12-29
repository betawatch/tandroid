// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class hmc extends TLObject {
    public boolean chosen;
    public boolean correct;
    public int flags;
    public byte[] option;
    public ArrayList<ukc> recent_voters;
    public int voters;

    public static hmc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (hmc) TLObject.TLdeserialize("PollAnswerVoters", i != 910500618 ? i != 997055186 ? null : new TLRPC.TL_pollAnswerVoters_layer223() : new imc(), inputSerializedData, i, z);
    }
}
