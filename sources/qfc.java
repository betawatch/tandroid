// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qfc extends pfc {
    public final /* synthetic */ byte a;

    public qfc(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                break;
            default:
                this.emoticon = "";
                break;
        }
    }

    @Override // pfc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.value = inputSerializedData.readInt32(z);
                break;
            default:
                this.value = inputSerializedData.readInt32(z);
                this.emoticon = inputSerializedData.readString(z);
                break;
        }
    }
}
