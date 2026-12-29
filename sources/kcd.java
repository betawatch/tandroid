// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kcd extends jcd {
    public int expires;
    public icd terms_of_service;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.termsOfServiceUpdate";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.expires = inputSerializedData.readInt32(z);
        this.terms_of_service = icd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(686618977);
        outputSerializedData.writeInt32(this.expires);
        this.terms_of_service.serializeToStream(outputSerializedData);
    }
}
