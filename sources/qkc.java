// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qkc extends TLObject implements TL_keyboard.KeyboardButtonProto {
    public static final /* synthetic */ int a = 0;
    private int flags;
    public orc style;
    public qrc text;
    public bxb type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageButton";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.text = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.type = bxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.style = (orc) TLObject.TLdeserialize("richButtonStyle", 63312061 != readInt32 ? null : new orc(), inputSerializedData, readInt32, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1764381832);
        int flag = TLObject.setFlag(this.flags, 1, this.style != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.text.serializeToStream(outputSerializedData);
        this.type.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.style.serializeToStream(outputSerializedData);
        }
    }
}
