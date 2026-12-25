package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public class TLMethod_agent_connect extends TLMethod<TL_agent.settings> {
    public String key;
    public String provider;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-14388756);
        outputSerializedData.writeString(this.provider);
        outputSerializedData.writeString(this.key);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_agent.settings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_agent.settings.TLdeserialize(inputSerializedData, i, z);
    }
}
