// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ixd extends TLMethod {
    public boolean app_sandbox;
    private int flags;
    public boolean no_muted;
    public ArrayList<Long> other_uids;
    public byte[] secret;
    public String token;
    public int token_type;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new ctd((byte) 14));
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.registerDevice";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-326762118);
        int flag = TLObject.setFlag(this.flags, 1, this.no_muted);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.token_type);
        outputSerializedData.writeString(this.token);
        outputSerializedData.writeBool(this.app_sandbox);
        outputSerializedData.writeByteArray(this.secret);
        Vector.serializeLong(outputSerializedData, this.other_uids);
    }
}
