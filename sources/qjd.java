// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qjd extends TLObject {
    public static final /* synthetic */ int a = 0;
    public ArrayList<rjd> country_codes;
    public String default_name;
    private int flags;
    public boolean hidden;
    public String iso2;
    public String name;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.country";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.hidden = TLObject.hasFlag(readInt32, 1);
        this.iso2 = inputSerializedData.readString(z);
        this.default_name = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.name = inputSerializedData.readString(z);
        }
        this.country_codes = Vector.deserialize(inputSerializedData, new mid((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1014526429);
        int flag = TLObject.setFlag(this.flags, 1, this.hidden);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.iso2);
        outputSerializedData.writeString(this.default_name);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.name);
        }
        Vector.serialize(outputSerializedData, this.country_codes);
    }
}
