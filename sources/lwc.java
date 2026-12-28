// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lwc extends zsc {
    public hic notify_settings;
    public ugc peer;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateNotifySettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject zgcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1613493288:
                zgcVar = new zgc();
                break;
            case -1261946036:
                zgcVar = new ahc();
                break;
            case -1103664743:
                zgcVar = new xgc();
                break;
            case -1073230141:
                zgcVar = new wgc();
                break;
            case -703403793:
                zgcVar = new vgc();
                break;
            case 577659656:
                zgcVar = new ygc();
                break;
            default:
                zgcVar = null;
                break;
        }
        this.peer = (ugc) TLObject.TLdeserialize("NotifyPeer", zgcVar, inputSerializedData, readInt32, z);
        this.notify_settings = hic.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1094555409);
        this.peer.serializeToStream(outputSerializedData);
        this.notify_settings.serializeToStream(outputSerializedData);
    }
}
