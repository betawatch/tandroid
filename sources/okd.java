// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class okd extends TLObject {
    public ArrayList<fec> entities;
    private int flags;
    public nub id;
    public int min_age_confirm;
    public boolean popup;
    public String text;

    public static okd a(InputSerializedData inputSerializedData, int i, boolean z) {
        okd okdVar;
        if (2013922064 != i) {
            okdVar = null;
        } else {
            okdVar = new okd();
            okdVar.entities = new ArrayList<>();
        }
        return (okd) TLObject.TLdeserialize("help.termsOfService", okdVar, inputSerializedData, i, z);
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
        this.id = nub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.text = inputSerializedData.readString(z);
        this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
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
