package org.telegram.tgnet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class AbstractSerializedData implements InputSerializedData, OutputSerializedData {
    private TLDataSourceType dataSourceType = TLDataSourceType.UNKNOWN;

    @Override // org.telegram.tgnet.InputSerializedData
    public TLDataSourceType getDataSourceType() {
        return this.dataSourceType;
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public final double readDouble(boolean z) {
        return Double.longBitsToDouble(readInt64(z));
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public final float readFloat(boolean z) {
        return Float.intBitsToFloat(readInt32(z));
    }

    public void setDataSourceType(TLDataSourceType tLDataSourceType) {
        this.dataSourceType = tLDataSourceType;
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public final /* synthetic */ void writeBool(boolean z) {
        tm6.c(this, z);
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public final void writeDouble(double d) {
        writeInt64(Double.doubleToRawLongBits(d));
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public final void writeFloat(float f) {
        writeInt32(Float.floatToIntBits(f));
    }
}
