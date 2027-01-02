// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p4c extends TLObject {
    public itc data;
    public int flags;
    public m4c front_side;
    public rtc plain_data;
    public m4c reverse_side;
    public m4c selfie;
    public kuc type;
    public ArrayList<m4c> translation = new ArrayList<>();
    public ArrayList<m4c> files = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputSecureValue";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.type = kuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.data = (itc) TLObject.TLdeserialize("secureData", -1964327229 != readInt32 ? null : new itc(), inputSerializedData, readInt32, z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.front_side = m4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reverse_side = m4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.selfie = m4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        byte b = 20;
        if (TLObject.hasFlag(this.flags, 64)) {
            this.translation = Vector.deserialize(inputSerializedData, new ffb(b), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.files = Vector.deserialize(inputSerializedData, new ffb(b), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.plain_data = rtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-618540889);
        int flag = TLObject.setFlag(this.flags, 1, this.data != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.front_side != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.reverse_side != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.selfie != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32, this.plain_data != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeInt32(this.type.constructor);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.data.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.front_side.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reverse_side.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.selfie.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            Vector.serialize(outputSerializedData, this.translation);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            Vector.serialize(outputSerializedData, this.files);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.plain_data.serializeToStream(outputSerializedData);
        }
    }
}
