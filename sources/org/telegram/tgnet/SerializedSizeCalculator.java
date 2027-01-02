package org.telegram.tgnet;

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class SerializedSizeCalculator implements OutputSerializedData {
    private int length;

    private void addByteArray(int i) {
        this.length += ((i <= 253 ? 1 : 4) + i + 3) & (-4);
    }

    private static void logNull(String str) {
        if (i21.a) {
            xc4.d(str);
            xc4.g(new Throwable(), true);
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public int getPosition() {
        return this.length;
    }

    public int length() {
        return this.length;
    }

    public void reset() {
        this.length = 0;
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void skip(int i) {
        this.length += i;
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public final /* synthetic */ void writeBool(boolean z) {
        tm6.c(this, z);
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeByte(int i) {
        this.length++;
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeByteArray(byte[] bArr) {
        if (bArr == null) {
            logNull("write byte array error");
        } else {
            addByteArray(bArr.length);
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeByteBuffer(NativeByteBuffer nativeByteBuffer) {
        if (nativeByteBuffer == null || nativeByteBuffer.buffer == null) {
            logNull("write byte buffer error");
        } else {
            addByteArray(nativeByteBuffer.limit());
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeBytes(byte[] bArr) {
        if (bArr == null) {
            logNull("write raw error");
        } else {
            this.length += bArr.length;
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public final void writeDouble(double d) {
        writeInt64(Double.doubleToRawLongBits(d));
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public final void writeFloat(float f) {
        writeInt32(Float.floatToIntBits(f));
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeInt32(int i) {
        this.length += 4;
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeInt64(long j) {
        this.length += 8;
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeString(String str) {
        if (str == null) {
            logNull("write string null");
            str = "";
        }
        addByteArray(str.getBytes(StandardCharsets.UTF_8).length);
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeByte(byte b) {
        this.length++;
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeByteArray(byte[] bArr, int i, int i2) {
        addByteArray(i2);
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeBytes(byte[] bArr, int i, int i2) {
        this.length += i2;
    }
}
