// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qkd extends pkd {
    public int expires;
    public okd terms_of_service;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.termsOfServiceUpdate";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.expires = inputSerializedData.readInt32(z);
        this.terms_of_service = okd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(686618977);
        outputSerializedData.writeInt32(this.expires);
        this.terms_of_service.serializeToStream(outputSerializedData);
    }
}
