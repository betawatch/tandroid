// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rwc extends zsc {
    private int flags;
    public cic peer;
    public s1d wallpaper;
    public boolean wallpaper_overridden;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatePeerWallpaper";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.wallpaper_overridden = TLObject.hasFlag(readInt32, 2);
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.wallpaper = s1d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1371598819);
        int flag = TLObject.setFlag(this.flags, 2, this.wallpaper_overridden);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.wallpaper != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.wallpaper.serializeToStream(outputSerializedData);
        }
    }
}
