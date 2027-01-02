// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class q5d extends e2d {
    public hmc notify_settings;
    public cic peer;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateNotifySettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject hicVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1613493288:
                hicVar = new hic();
                break;
            case -1261946036:
                hicVar = new iic();
                break;
            case -1103664743:
                hicVar = new fic();
                break;
            case -1073230141:
                hicVar = new eic();
                break;
            case -703403793:
                hicVar = new dic();
                break;
            case 577659656:
                hicVar = new gic();
                break;
            default:
                hicVar = null;
                break;
        }
        this.peer = (cic) TLObject.TLdeserialize("NotifyPeer", hicVar, inputSerializedData, readInt32, z);
        this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1094555409);
        this.peer.serializeToStream(outputSerializedData);
        this.notify_settings.serializeToStream(outputSerializedData);
    }
}
