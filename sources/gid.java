// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class gid extends TLMethod {
    public String caption;
    public int flags;
    public int id;
    public TLRPC.InputMedia media;
    public TLRPC.InputDocument music;
    public TLRPC.InputPeer peer;
    public ArrayList<TL_stories.MediaArea> media_areas = new ArrayList<>();
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public ArrayList<TLRPC.InputPrivacyRule> privacy_rules = new ArrayList<>();

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.editStory";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(744728363);
        int flag = TLObject.setFlag(this.flags, 1, this.media != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.music != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.media_areas);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.caption);
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.privacy_rules);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.music.serializeToStream(outputSerializedData);
        }
    }
}
