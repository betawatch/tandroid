// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class qnb extends TLObject {
    public int date;
    public long inviter_id;
    public String rank;
    public long user_id;

    public static qnb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tnbVar;
        switch (i) {
            case -1600962725:
                tnbVar = new tnb((byte) 1);
                break;
            case -1070776313:
                tnbVar = new wnb((byte) 1);
                break;
            case -925415106:
                tnbVar = new wnb((byte) 0);
                break;
            case -636267638:
                tnbVar = new vnb((byte) 0);
                break;
            case -503814216:
                tnbVar = new unb();
                break;
            case -489233354:
                tnbVar = new tnb((byte) 0);
                break;
            case -462696732:
                tnbVar = new vnb((byte) 1);
                break;
            case 56677842:
                tnbVar = new snb();
                break;
            case 954703838:
                tnbVar = new rnb();
                break;
            default:
                tnbVar = null;
                break;
        }
        return (qnb) TLObject.TLdeserialize("ChatParticipant", tnbVar, inputSerializedData, i, z);
    }
}
