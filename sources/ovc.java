// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ovc extends zsc {
    public cic peer;
    public long query_id;
    public fac result;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateJoinChatWebViewDecision";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject iacVar;
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.query_id = inputSerializedData.readInt64(z);
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1734105024:
                iacVar = new iac();
                break;
            case -1374344599:
                iacVar = new gac();
                break;
            case -689719277:
                iacVar = new jac();
                break;
            case 251265428:
                iacVar = new hac();
                break;
            default:
                iacVar = null;
                break;
        }
        this.result = (fac) TLObject.TLdeserialize("JoinChatBotResult", iacVar, inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1112768912);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.query_id);
        this.result.serializeToStream(outputSerializedData);
    }
}
