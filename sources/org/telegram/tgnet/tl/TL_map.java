package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public class TL_map {

    /* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
}
