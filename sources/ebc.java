// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ebc extends p8c {
    public TLRPC.Peer peer;
    public long query_id;
    public g4c result;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateJoinChatWebViewDecision";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject j4cVar;
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.query_id = inputSerializedData.readInt64(z);
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1734105024:
                j4cVar = new j4c();
                break;
            case -1374344599:
                j4cVar = new h4c();
                break;
            case -689719277:
                j4cVar = new k4c();
                break;
            case 251265428:
                j4cVar = new i4c();
                break;
            default:
                j4cVar = null;
                break;
        }
        this.result = (g4c) TLObject.TLdeserialize("JoinChatBotResult", j4cVar, inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1112768912);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.query_id);
        this.result.serializeToStream(outputSerializedData);
    }
}
