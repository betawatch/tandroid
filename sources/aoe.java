// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class aoe extends TLMethod {
    private int flags;
    public wyb password;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        evd evdVar;
        if (-422514943 != i) {
            evdVar = null;
        } else {
            evdVar = new evd();
            evdVar.dcs = new ArrayList<>();
        }
        return (evd) TLObject.TLdeserialize("wallet.secretPhraseParts", evdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.exportSecretPhrase";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1871197780);
        int flag = TLObject.setFlag(this.flags, 1, this.password != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.password.serializeToStream(outputSerializedData);
        }
    }
}
