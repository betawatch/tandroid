// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kie extends TLMethod {
    public int hash;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        urd urdVar;
        if (i == -1551326360) {
            urdVar = new urd();
        } else if (i != 785918357) {
            urdVar = null;
        } else {
            trd trdVar = new trd();
            trdVar.gifts = new ArrayList<>();
            trdVar.chats = new ArrayList<>();
            trdVar.users = new ArrayList<>();
            urdVar = trdVar;
        }
        return (srd) TLObject.TLdeserialize("payments.StarGifts", urdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.getStarGifts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1000983152);
        outputSerializedData.writeInt32(this.hash);
    }
}
