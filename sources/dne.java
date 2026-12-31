// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dne extends TLMethod {
    public int date;
    public int flags;
    public int pts;
    public int pts_limit;
    public int pts_total_limit;
    public int qts;
    public int qts_limit;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject vtdVar;
        switch (i) {
            case -1215313344:
                vtdVar = new vtd();
                break;
            case 130363219:
                vtdVar = new xtd();
                break;
            case 1258196845:
                vtdVar = new ytd();
                break;
            case 1567990072:
                vtdVar = new wtd();
                break;
            default:
                vtdVar = null;
                break;
        }
        return (utd) TLObject.TLdeserialize("updates.Difference", vtdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "updates.getDifference";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(432207715);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.pts);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.pts_limit);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.pts_total_limit);
        }
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.qts);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.qts_limit);
        }
    }
}
