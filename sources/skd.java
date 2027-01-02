// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class skd extends TLObject {
    public ArrayList<wcc> entities;
    private int flags;
    public vpb id;
    public int min_age_confirm;
    public boolean popup;
    public String text;

    public static skd a(InputSerializedData inputSerializedData, int i, boolean z) {
        skd skdVar;
        if (2013922064 != i) {
            skdVar = null;
        } else {
            skdVar = new skd();
            skdVar.entities = new ArrayList<>();
        }
        return (skd) TLObject.TLdeserialize("help.termsOfService", skdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.termsOfService";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.popup = TLObject.hasFlag(readInt32, 1);
        this.id = vpb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.text = inputSerializedData.readString(z);
        this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.min_age_confirm = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2013922064);
        int flag = TLObject.setFlag(this.flags, 1, this.popup);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.id.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.text);
        Vector.serialize(outputSerializedData, this.entities);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.min_age_confirm);
        }
    }
}
