package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_stories_updateAlbum extends TLMethod<TL_stories.TL_storyAlbum> {
    public ArrayList<Integer> add_stories;
    public int album_id;
    public ArrayList<Integer> delete_stories;
    private int flags;
    public ArrayList<Integer> order;
    public TLRPC.InputPeer peer;
    public String title;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1582455222);
        int flag = TLObject.setFlag(this.flags, 1, this.title != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.delete_stories != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.add_stories != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.order != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.album_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serializeInt(outputSerializedData, this.delete_stories);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serializeInt(outputSerializedData, this.add_stories);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serializeInt(outputSerializedData, this.order);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stories.TL_storyAlbum deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.TL_storyAlbum.TLdeserialize(inputSerializedData, i, z);
    }
}
