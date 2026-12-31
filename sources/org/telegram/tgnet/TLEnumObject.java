package org.telegram.tgnet;

import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
