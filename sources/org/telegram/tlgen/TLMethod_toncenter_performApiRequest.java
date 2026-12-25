package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_toncenter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public class TLMethod_toncenter_performApiRequest extends TLMethod<TL_toncenter.apiResponse> {
    public String endpoint;
    private int flags;
    public String payload;
    public boolean post;
    public String query;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1921262239);
        int flag = TLObject.setFlag(this.flags, 1, this.post);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.query != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.payload != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.endpoint);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.query);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.payload);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_toncenter.apiResponse deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_toncenter.apiResponse.TLdeserialize(inputSerializedData, i, z);
    }
}
