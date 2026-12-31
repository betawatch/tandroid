// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ksb extends TLObject {
    public int date;
    public long inviter_id;
    public String rank;
    public long user_id;

    public static ksb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject nsbVar;
        switch (i) {
            case -1600962725:
                nsbVar = new nsb((byte) 1);
                break;
            case -1070776313:
                nsbVar = new qsb((byte) 1);
                break;
            case -925415106:
                nsbVar = new qsb((byte) 0);
                break;
            case -636267638:
                nsbVar = new psb((byte) 0);
                break;
            case -503814216:
                nsbVar = new osb();
                break;
            case -489233354:
                nsbVar = new nsb((byte) 0);
                break;
            case -462696732:
                nsbVar = new psb((byte) 1);
                break;
            case 56677842:
                nsbVar = new msb();
                break;
            case 954703838:
                nsbVar = new lsb();
                break;
            default:
                nsbVar = null;
                break;
        }
        return (ksb) TLObject.TLdeserialize("ChatParticipant", nsbVar, inputSerializedData, i, z);
    }
}
