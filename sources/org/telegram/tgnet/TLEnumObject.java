package org.telegram.tgnet;

import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
