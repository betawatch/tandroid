// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class brd extends ard {
    public ArrayList<dwc> auctions;
    public ArrayList<jlb> chats;
    public ArrayList<w8d> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starGiftActiveAuctions";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.auctions = Vector.deserialize(inputSerializedData, new kmd((byte) 21), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
        this.chats = Vector.deserialize(inputSerializedData, new j0d((byte) 8), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1359565892);
        Vector.serialize(outputSerializedData, this.auctions);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
