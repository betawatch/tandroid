// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qsb extends lsb {
    public final /* synthetic */ byte a;

    public /* synthetic */ qsb(byte b) {
        this.a = b;
    }

    @Override // lsb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.user_id = inputSerializedData.readInt32(z);
                this.inviter_id = inputSerializedData.readInt32(z);
                this.date = inputSerializedData.readInt32(z);
                break;
            default:
                this.user_id = inputSerializedData.readInt64(z);
                this.inviter_id = inputSerializedData.readInt64(z);
                this.date = inputSerializedData.readInt32(z);
                break;
        }
    }
}
