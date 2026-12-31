// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lfd extends TLObject {
    public static final /* synthetic */ int a = 0;
    public byte[] tmp_password;
    public int valid_until;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.tmpPassword";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.tmp_password = inputSerializedData.readByteArray(z);
        this.valid_until = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-614138572);
        outputSerializedData.writeByteArray(this.tmp_password);
        outputSerializedData.writeInt32(this.valid_until);
    }
}
