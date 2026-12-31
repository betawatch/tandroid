// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dyb extends TLObject {
    public boolean autofill_new_broadcasts;
    public boolean autofill_new_correspondents;
    public boolean autofill_public_groups;
    private int flags;
    public int id;
    public wsb photo;
    public String title;

    public static dyb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (dyb) TLObject.TLdeserialize("folder", -11252123 != i ? null : new dyb(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "folder";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.autofill_new_broadcasts = TLObject.hasFlag(readInt32, 1);
        this.autofill_public_groups = TLObject.hasFlag(this.flags, 2);
        this.autofill_new_correspondents = TLObject.hasFlag(this.flags, 4);
        this.id = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-11252123);
        int flag = TLObject.setFlag(this.flags, 1, this.autofill_new_broadcasts);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.autofill_public_groups);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.autofill_new_correspondents);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.photo.serializeToStream(outputSerializedData);
        }
    }
}
