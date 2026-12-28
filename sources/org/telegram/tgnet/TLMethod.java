package org.telegram.tgnet;

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class TLMethod<T extends TLObject> extends TLObject {
    public abstract T deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z);

    @Override // org.telegram.tgnet.TLObject
    public abstract String getName();

    public String toString() {
        return getName() + "@" + Integer.toHexString(hashCode());
    }
}
