package org.telegram.tgnet;

import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
