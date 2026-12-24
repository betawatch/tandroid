package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_messages_receivedQueue extends TLMethod<Vector<Vector.Long>> {
    public int max_qts;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1436924774);
        outputSerializedData.writeInt32(this.max_qts);
    }

    @Override // org.telegram.tgnet.TLMethod
    public Vector<Vector.Long> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserializeLong(inputSerializedData, i, z);
    }
}
