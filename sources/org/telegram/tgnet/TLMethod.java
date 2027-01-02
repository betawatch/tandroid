package org.telegram.tgnet;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class TLMethod<T extends TLObject> extends TLObject {
    public abstract T deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z);

    @Override // org.telegram.tgnet.TLObject
    public abstract String getName();

    public String toString() {
        return getName() + "@" + Integer.toHexString(hashCode());
    }
}
