// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class o9d extends TLObject {
    public ArrayList<TLRPC.MessageEntity> entities;
    private int flags;
    public vxb id;
    public int min_age_confirm;
    public boolean popup;
    public String text;

    public static o9d a(InputSerializedData inputSerializedData, int i, boolean z) {
        o9d o9dVar;
        if (2013922064 != i) {
            o9dVar = null;
        } else {
            o9dVar = new o9d();
            o9dVar.entities = new ArrayList<>();
        }
        return (o9d) TLObject.TLdeserialize("help.termsOfService", o9dVar, inputSerializedData, i, z);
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
        this.id = vxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.text = inputSerializedData.readString(z);
        this.entities = Vector.deserialize(inputSerializedData, new j57((byte) 28), z);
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
