package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class TL_map {

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class getMapPacks extends TLMethod<Vector<TLRPC.Document>> {
        public static final int constructor = -530863222;
        public ArrayList<Long> roots = new ArrayList<>();
        public int version;

        @Override // org.telegram.tgnet.TLMethod
        public Vector<TLRPC.Document> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return Vector.TLDeserialize(inputSerializedData, i, z, new pzb((byte) 7));
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.version);
            Vector.serializeLong(outputSerializedData, this.roots);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    /* loaded from: classes3.dex */
    public static class mapIndex extends TLObject {
        public static final int constructor = 1567563288;
        public TLRPC.Document glyphs;
        public TLRPC.Document index;
        public TLRPC.Document style;

        public static mapIndex TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (mapIndex) TLObject.TLdeserialize(mapIndex.class, i == 1567563288 ? new mapIndex() : null, inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.index = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.style = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.glyphs = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.index.serializeToStream(outputSerializedData);
            this.style.serializeToStream(outputSerializedData);
            this.glyphs.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class getMapIndex extends TLMethod<mapIndex> {
        public static final int constructor = -1230682608;
        public int version;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.version);
        }

        @Override // org.telegram.tgnet.TLMethod
        public mapIndex deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return mapIndex.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
