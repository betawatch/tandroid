package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class TL_masks {

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    public static class maskVariant extends TLObject {
        public static final int constructor = 1698417445;
        public TLRPC.Document document;
        public long id;
        public String platform;

        public static maskVariant TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (maskVariant) TLObject.TLdeserialize((Class<maskVariant>) maskVariant.class, i == 1698417445 ? new maskVariant() : null, inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.platform = inputSerializedData.readString(z);
            this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeString(this.platform);
            this.document.serializeToStream(outputSerializedData);
        }
    }
}
