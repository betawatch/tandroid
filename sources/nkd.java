// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class nkd extends mkd {
    public wmc custom_pending_suggestion;
    public int expires;
    public int flags;
    public ylc peer;
    public boolean proxy;
    public String psa_message;
    public String psa_type;
    public ArrayList<String> pending_suggestions = new ArrayList<>();
    public ArrayList<String> dismissed_suggestions = new ArrayList<>();
    public ArrayList<jlb> chats = new ArrayList<>();
    public ArrayList<w8d> users = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.promoData";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.proxy = TLObject.hasFlag(readInt32, 1);
        this.expires = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.psa_type = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.psa_message = inputSerializedData.readString(z);
        }
        this.pending_suggestions = Vector.deserializeString(inputSerializedData, z);
        this.dismissed_suggestions = Vector.deserializeString(inputSerializedData, z);
        if (TLObject.hasFlag(this.flags, 16)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.custom_pending_suggestion = (wmc) TLObject.TLdeserialize("pendingSuggestion", -404214254 != readInt322 ? null : new wmc(), inputSerializedData, readInt322, z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new j0d((byte) 8), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(145021050);
        int flag = TLObject.setFlag(this.flags, 1, this.proxy);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.peer != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.psa_type != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.psa_message != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.custom_pending_suggestion != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeInt32(this.expires);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.peer.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.psa_type);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.psa_message);
        }
        Vector.serializeString(outputSerializedData, this.pending_suggestions);
        Vector.serializeString(outputSerializedData, this.dismissed_suggestions);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.custom_pending_suggestion.serializeToStream(outputSerializedData);
        }
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
