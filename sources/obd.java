// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class obd extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String country_code;
    private int flags;
    public ArrayList<String> patterns;
    public ArrayList<String> prefixes;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.countryCode";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.country_code = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.prefixes = Vector.deserializeString(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.patterns = Vector.deserializeString(inputSerializedData, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1107543535);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.country_code);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeString(outputSerializedData, this.prefixes);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serializeString(outputSerializedData, this.patterns);
        }
    }
}
