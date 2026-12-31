// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qee extends TLMethod {
    public boolean emojis;
    public String emoticon;
    private int flags;
    public long hash;
    public ArrayList<String> lang_code;
    public int limit;
    public int offset;
    public String q;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -2100698480) {
            tLObject = i != 1611711796 ? null : new hnd();
        } else {
            gnd gndVar = new gnd();
            gndVar.stickers = new ArrayList<>();
            tLObject = gndVar;
        }
        return (fnd) TLObject.TLdeserialize("messages.FoundStickers", tLObject, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.searchStickers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(699516522);
        int flag = TLObject.setFlag(this.flags, 1, this.emojis);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.q);
        outputSerializedData.writeString(this.emoticon);
        Vector.serializeString(outputSerializedData, this.lang_code);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }
}
