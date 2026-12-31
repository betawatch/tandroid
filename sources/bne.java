// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class bne extends TLMethod {
    public String endpoint;
    private int flags;
    public String payload;
    public boolean post;
    public String query;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return (otd) TLObject.TLdeserialize("toncenter.apiResponse", -1399980519 != i ? null : new otd(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "toncenter.performApiRequest";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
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
}
