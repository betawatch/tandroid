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
public final class ajd extends TLMethod {
    public ArrayList<Integer> albums;
    public String caption;
    public ArrayList<TLRPC.MessageEntity> entities;
    public int flags;
    public TLRPC.InputPeer fwd_from_id;
    public int fwd_from_story;
    public boolean fwd_modified;
    public TLRPC.InputMedia media;
    public ArrayList<TL_stories.MediaArea> media_areas;
    public TLRPC.InputDocument music;
    public boolean noforwards;
    public TLRPC.InputPeer peer;
    public int period;
    public boolean pinned;
    public ArrayList<TLRPC.InputPrivacyRule> privacy_rules;
    public long random_id;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.sendStory";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1885443944);
        int flag = TLObject.setFlag(this.flags, 4, this.pinned);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.noforwards);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 128, this.fwd_modified);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 1, this.caption != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 256, this.albums != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 512, this.music != null);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        this.peer.serializeToStream(outputSerializedData);
        this.media.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 32)) {
            Vector.serialize(outputSerializedData, this.media_areas);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.caption);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        Vector.serialize(outputSerializedData, this.privacy_rules);
        outputSerializedData.writeInt64(this.random_id);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.period);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.fwd_from_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.fwd_from_story);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            Vector.serializeInt(outputSerializedData, this.albums);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.music.serializeToStream(outputSerializedData);
        }
    }
}
