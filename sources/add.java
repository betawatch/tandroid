// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class add extends ycd {
    public static final int constructor = 29770178;
    public int center_color;
    public int edge_color;
    public int end_date;
    public cwc gift;
    public int text_color;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "webPageAttributeStarGiftAuction";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        gxc gxcVar;
        this.gift = cwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.end_date = inputSerializedData.readInt32(z);
        cwc cwcVar = this.gift;
        if (cwcVar == null || (gxcVar = cwcVar.background) == null) {
            return;
        }
        this.center_color = gxcVar.center_color;
        this.edge_color = gxcVar.edge_color;
        this.text_color = gxcVar.text_color;
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        this.gift.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.end_date);
    }
}
