// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qnb extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int end_minute;
    public int start_minute;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "businessWeeklyOpen";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.start_minute = inputSerializedData.readInt32(z);
        this.end_minute = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(302717625);
        outputSerializedData.writeInt32(this.start_minute);
        outputSerializedData.writeInt32(this.end_minute);
    }
}
