// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class sqc implements dqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ InputSerializedData b;

    public /* synthetic */ sqc(InputSerializedData inputSerializedData, byte b) {
        this.a = b;
        this.b = inputSerializedData;
    }

    @Override // dqc
    public final Object a(Object obj) {
        byte b = this.a;
        InputSerializedData inputSerializedData = this.b;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        switch (b) {
            case 0:
                return Long.valueOf(inputSerializedData.readInt64(booleanValue));
            case 1:
                return Integer.valueOf(inputSerializedData.readInt32(booleanValue));
            case 2:
                return inputSerializedData.readString(booleanValue);
            default:
                return inputSerializedData.readByteArray(booleanValue);
        }
    }
}
