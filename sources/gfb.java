// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gfb extends TLObject {
    public ArrayList<hfb> colors;
    private int flags;
    public dsb icon;
    public String name;

    public static gfb a(InputSerializedData inputSerializedData, int i, boolean z) {
        gfb gfbVar;
        if (-1297663893 != i) {
            gfbVar = null;
        } else {
            gfbVar = new gfb();
            gfbVar.colors = new ArrayList<>();
        }
        return (gfb) TLObject.TLdeserialize("attachMenuBotIcon", gfbVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "attachMenuBotIcon";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.name = inputSerializedData.readString(z);
        this.icon = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.colors = Vector.deserialize(inputSerializedData, new ffb((byte) 0), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1297663893);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.name);
        this.icon.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.colors);
        }
    }
}
