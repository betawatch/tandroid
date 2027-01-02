// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hxd extends TLMethod {
    public long hash;
    public int limit;
    public String offset;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        aed aedVar;
        if (i != -1106673293) {
            aedVar = i != -535699004 ? null : new ced();
        } else {
            bed bedVar = new bed();
            bedVar.themes = new ArrayList<>();
            bedVar.chats = new ArrayList<>();
            bedVar.users = new ArrayList<>();
            aedVar = bedVar;
        }
        return (aed) TLObject.TLdeserialize("account.ChatThemes", aedVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.getUniqueGiftChatThemes";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-466818615);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }
}
