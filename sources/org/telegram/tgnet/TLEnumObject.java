package org.telegram.tgnet;

import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class TLEnumObject<T extends TLEnum> extends TLObject {
    public final T value;

    public TLEnumObject(T t) {
        this.value = t;
    }

    public static <T extends TLEnum> TLEnumObject<T> TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z, Vector.TLDeserializer<T> tLDeserializer) {
        T deserialize = tLDeserializer.deserialize(inputSerializedData, i, z);
        if (deserialize != null) {
            return new TLEnumObject<>(deserialize);
        }
        return null;
    }

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return this.value.name();
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        this.value.serializeToStream(outputSerializedData);
    }
}
