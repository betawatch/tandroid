package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_messages_getCustomEmojiDocuments extends TLMethod<Vector<TLRPC.Document>> {
    public ArrayList<Long> document_id = new ArrayList<>();

    @Override // org.telegram.tgnet.TLMethod
    public Vector<TLRPC.Document> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new j0c((byte) 21));
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-643100844);
        Vector.serializeLong(outputSerializedData, this.document_id);
    }
}
