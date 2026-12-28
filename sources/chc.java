// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class chc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public ArrayList<String> crypto_currencies;
    private int flags;
    public String id;
    public String name;
    public boolean supports_base_currencies;
    public boolean supports_limits;
    public boolean supports_quote;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "onrampProviderInfo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.supports_base_currencies = TLObject.hasFlag(readInt32, 1);
        this.supports_limits = TLObject.hasFlag(this.flags, 2);
        this.supports_quote = TLObject.hasFlag(this.flags, 4);
        this.id = inputSerializedData.readString(z);
        this.name = inputSerializedData.readString(z);
        this.crypto_currencies = Vector.deserializeString(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(230847874);
        int flag = TLObject.setFlag(this.flags, 1, this.supports_base_currencies);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.supports_limits);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.supports_quote);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.name);
        Vector.serializeString(outputSerializedData, this.crypto_currencies);
    }
}
