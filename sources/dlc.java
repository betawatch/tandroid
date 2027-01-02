// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dlc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public boolean align_center;
    public boolean align_right;
    public int colspan;
    public int flags;
    public boolean header;
    public int rowspan;
    public qrc text;
    public boolean valign_bottom;
    public boolean valign_middle;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageTableCell";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.header = TLObject.hasFlag(readInt32, 1);
        this.align_center = TLObject.hasFlag(this.flags, 8);
        this.align_right = TLObject.hasFlag(this.flags, 16);
        this.valign_middle = TLObject.hasFlag(this.flags, 32);
        this.valign_bottom = TLObject.hasFlag(this.flags, 64);
        if (TLObject.hasFlag(this.flags, 128)) {
            this.text = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.colspan = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.rowspan = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(878078826);
        int flag = TLObject.setFlag(this.flags, 1, this.header);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.align_center);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16, this.align_right);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 32, this.valign_middle);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 64, this.valign_bottom);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 128, this.text != null);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        if (TLObject.hasFlag(this.flags, 128)) {
            this.text.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.colspan);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.rowspan);
        }
    }
}
