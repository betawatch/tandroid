// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mcc extends x9c {
    public TLRPC.Peer peer;
    public long query_id;
    public n5c result;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateJoinChatWebViewDecision";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject q5cVar;
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.query_id = inputSerializedData.readInt64(z);
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1734105024:
                q5cVar = new q5c();
                break;
            case -1374344599:
                q5cVar = new o5c();
                break;
            case -689719277:
                q5cVar = new r5c();
                break;
            case 251265428:
                q5cVar = new p5c();
                break;
            default:
                q5cVar = null;
                break;
        }
        this.result = (n5c) TLObject.TLdeserialize("JoinChatBotResult", q5cVar, inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1112768912);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.query_id);
        this.result.serializeToStream(outputSerializedData);
    }
}
