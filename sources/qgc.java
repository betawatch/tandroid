// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class qgc extends aec {
    public boolean for_both;
    public boolean same;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionSetChatWallPaper";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.same = TLObject.hasFlag(readInt32, 1);
        this.for_both = TLObject.hasFlag(this.flags, 2);
        this.wallpaper = m4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1348510708);
        int flag = TLObject.setFlag(this.flags, 1, this.same);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.for_both);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.wallpaper.serializeToStream(outputSerializedData);
    }
}
