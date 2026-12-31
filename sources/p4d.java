// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p4d extends a2d {
    public bnc peer;
    public long query_id;
    public b9c result;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateJoinChatWebViewDecision";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject e9cVar;
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.query_id = inputSerializedData.readInt64(z);
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1734105024:
                e9cVar = new e9c();
                break;
            case -1374344599:
                e9cVar = new c9c();
                break;
            case -689719277:
                e9cVar = new f9c();
                break;
            case 251265428:
                e9cVar = new d9c();
                break;
            default:
                e9cVar = null;
                break;
        }
        this.result = (b9c) TLObject.TLdeserialize("JoinChatBotResult", e9cVar, inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1112768912);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.query_id);
        this.result.serializeToStream(outputSerializedData);
    }
}
