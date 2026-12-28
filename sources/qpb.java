// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qpb extends TLObject {
    public ArrayList<rpb> colors;
    private int flags;
    public TLRPC.Document icon;
    public String name;

    public static qpb a(InputSerializedData inputSerializedData, int i, boolean z) {
        qpb qpbVar;
        if (-1297663893 != i) {
            qpbVar = null;
        } else {
            qpbVar = new qpb();
            qpbVar.colors = new ArrayList<>();
        }
        return (qpb) TLObject.TLdeserialize("attachMenuBotIcon", qpbVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "attachMenuBotIcon";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.name = inputSerializedData.readString(z);
        this.icon = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        byte b = 1;
        if (TLObject.hasFlag(this.flags, 1)) {
            this.colors = Vector.deserialize(inputSerializedData, new dpb(b), z);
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
