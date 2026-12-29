// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class n0e extends TLMethod {
    private int flags;
    public int limit;
    public String link;
    public int offset_date;
    public sbc offset_user;
    public g8c peer;
    public String q;
    public boolean requested;
    public boolean subscription_expired;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        kdd kddVar;
        if (-2118733814 != i) {
            kddVar = null;
        } else {
            kddVar = new kdd();
            kddVar.importers = new ArrayList<>();
            kddVar.users = new ArrayList<>();
        }
        return (kdd) TLObject.TLdeserialize("messages.chatInviteImporters", kddVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getChatInviteImporters";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-553329330);
        int flag = TLObject.setFlag(this.flags, 1, this.requested);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.subscription_expired);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.link != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.q != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.link);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.q);
        }
        outputSerializedData.writeInt32(this.offset_date);
        this.offset_user.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.limit);
    }
}
