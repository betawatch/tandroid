// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b8c extends c8c {
    @Override // c8c, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        hxb hxbVar = new hxb();
        this.type = hxbVar;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        hxbVar.same_peer = TLObject.hasFlag(readInt32, 1);
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.text = inputSerializedData.readString(z);
        hxbVar.query = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            hxbVar.peer_types = Vector.deserializeEnum(inputSerializedData, new ffb((byte) 14), z);
        }
        this.flags &= -4;
    }
}
