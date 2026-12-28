// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class b4e extends TLMethod {
    public int flags;
    public p5c peer;
    public String ref;
    public String to_lang;
    public String tone;
    public ArrayList<Integer> id = new ArrayList<>();
    public ArrayList<d7c> text = new ArrayList<>();

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        hed hedVar;
        if (1107532175 != i) {
            hedVar = null;
        } else {
            hedVar = new hed();
            hedVar.result = new ArrayList<>();
        }
        return (hed) TLObject.TLdeserialize("messages.translatedRichMessage", hedVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.translateRichMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(262611257);
        int flag = TLObject.setFlag(this.flags, 4, this.tone != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.ref != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.peer.serializeToStream(outputSerializedData);
            Vector.serializeInt(outputSerializedData, this.id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.text);
        }
        outputSerializedData.writeString(this.to_lang);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.tone);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.ref);
        }
    }
}
