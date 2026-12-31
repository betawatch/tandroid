// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class m5d extends a2d {
    public knc notify_settings;
    public kjc peer;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateNotifySettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject pjcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1613493288:
                pjcVar = new pjc();
                break;
            case -1261946036:
                pjcVar = new qjc();
                break;
            case -1103664743:
                pjcVar = new njc();
                break;
            case -1073230141:
                pjcVar = new mjc();
                break;
            case -703403793:
                pjcVar = new ljc();
                break;
            case 577659656:
                pjcVar = new ojc();
                break;
            default:
                pjcVar = null;
                break;
        }
        this.peer = (kjc) TLObject.TLdeserialize("NotifyPeer", pjcVar, inputSerializedData, readInt32, z);
        this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1094555409);
        this.peer.serializeToStream(outputSerializedData);
        this.notify_settings.serializeToStream(outputSerializedData);
    }
}
