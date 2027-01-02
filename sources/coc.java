// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class coc extends TLObject {
    public boolean chosen;
    public boolean correct;
    public int flags;
    public byte[] option;
    public ArrayList<ylc> recent_voters;
    public int voters;

    public static coc a(InputSerializedData inputSerializedData, int i, boolean z) {
        coc docVar;
        if (i == 910500618) {
            docVar = new doc();
        } else if (i != 997055186) {
            docVar = null;
        } else {
            docVar = new eoc();
            docVar.recent_voters = new ArrayList<>();
        }
        return (coc) TLObject.TLdeserialize("PollAnswerVoters", docVar, inputSerializedData, i, z);
    }
}
