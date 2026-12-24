package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class TLMethod_messages_getMapPacks extends TLMethod<Vector<TLRPC.Document>> {
    public ArrayList<Long> roots = new ArrayList<>();
    public int version;

    @Override // org.telegram.tgnet.TLMethod
    public Vector<TLRPC.Document> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new ttb((byte) 16));
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-530863222);
        outputSerializedData.writeInt32(this.version);
        Vector.serializeLong(outputSerializedData, this.roots);
    }
}
