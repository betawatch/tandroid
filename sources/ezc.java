// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ezc extends rvc {
    public zkc notify_settings;
    public mjc peer;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateNotifySettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject rjcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1613493288:
                rjcVar = new rjc();
                break;
            case -1261946036:
                rjcVar = new sjc();
                break;
            case -1103664743:
                rjcVar = new pjc();
                break;
            case -1073230141:
                rjcVar = new ojc();
                break;
            case -703403793:
                rjcVar = new njc();
                break;
            case 577659656:
                rjcVar = new qjc();
                break;
            default:
                rjcVar = null;
                break;
        }
        this.peer = (mjc) TLObject.TLdeserialize("NotifyPeer", rjcVar, inputSerializedData, readInt32, z);
        this.notify_settings = zkc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1094555409);
        this.peer.serializeToStream(outputSerializedData);
        this.notify_settings.serializeToStream(outputSerializedData);
    }
}
