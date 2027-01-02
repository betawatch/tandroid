package org.telegram.tgnet;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class SerializedData extends AbstractSerializedData {
    private DataInputStream in;
    private ByteArrayInputStream inbuf;
    protected boolean isOut;
    private int len;
    private DataOutputStream out;
    private ByteArrayOutputStream outbuf;

    public SerializedData(File file) {
        this.isOut = true;
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[(int) file.length()];
        new DataInputStream(fileInputStream).readFully(bArr);
        fileInputStream.close();
        this.isOut = false;
        this.inbuf = new ByteArrayInputStream(bArr);
        this.in = new DataInputStream(this.inbuf);
    }

    public void cleanup() {
        try {
            ByteArrayInputStream byteArrayInputStream = this.inbuf;
            if (byteArrayInputStream != null) {
                byteArrayInputStream.close();
                this.inbuf = null;
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        try {
            DataInputStream dataInputStream = this.in;
            if (dataInputStream != null) {
                dataInputStream.close();
                this.in = null;
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = this.outbuf;
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
                this.outbuf = null;
            }
        } catch (Exception e3) {
            xc4.g(e3, true);
        }
        try {
            DataOutputStream dataOutputStream = this.out;
            if (dataOutputStream != null) {
                dataOutputStream.close();
                this.out = null;
            }
        } catch (Exception e4) {
            xc4.g(e4, true);
        }
    }

    @Override // org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.OutputSerializedData
    public int getPosition() {
        return this.len;
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public int length() {
        return this.isOut ? this.outbuf.size() : this.inbuf.available();
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public boolean readBool(boolean z) {
        int readInt32 = readInt32(z);
        if (readInt32 == xfb.b.constructor) {
            return true;
        }
        if (readInt32 != xfb.a.constructor) {
            if (z) {
                zi4.h("Not bool value!");
                return false;
            }
            if (i21.a) {
                xc4.d("Not bool value!");
            }
        }
        return false;
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public byte readByte(boolean z) {
        try {
            byte readByte = this.in.readByte();
            this.len++;
            return readByte;
        } catch (Exception e) {
            if (z) {
                o7f.g("read byte error", e);
                return (byte) 0;
            }
            if (!i21.a) {
                return (byte) 0;
            }
            xc4.d("read byte error");
            xc4.g(e, true);
            return (byte) 0;
        }
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public byte[] readByteArray(boolean z) {
        int i;
        try {
            int read = this.in.read();
            this.len++;
            if (read >= 254) {
                read = this.in.read() | (this.in.read() << 8) | (this.in.read() << 16);
                this.len += 3;
                i = 4;
            } else {
                i = 1;
            }
            if (read > remaining() || read < 0) {
                throw new RuntimeException("byte array size too big");
            }
            byte[] bArr = new byte[read];
            this.in.read(bArr);
            this.len++;
            while ((read + i) % 4 != 0) {
                this.in.read();
                this.len++;
                i++;
            }
            return bArr;
        } catch (Exception e) {
            if (z) {
                o7f.g("read byte array error", e);
                return null;
            }
            if (!i21.a) {
                return null;
            }
            xc4.d("read byte array error");
            xc4.g(e, true);
            return null;
        }
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public NativeByteBuffer readByteBuffer(boolean z) {
        return null;
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public void readBytes(byte[] bArr, boolean z) {
        try {
            this.in.read(bArr);
            this.len += bArr.length;
        } catch (Exception e) {
            if (z) {
                o7f.g("read bytes error", e);
            } else if (i21.a) {
                xc4.d("read bytes error");
                xc4.g(e, true);
            }
        }
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public byte[] readData(int i, boolean z) {
        byte[] bArr = new byte[i];
        readBytes(bArr, z);
        return bArr;
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public int readInt32(boolean z) {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            try {
                i |= this.in.read() << (i2 << 3);
                this.len++;
            } catch (Exception e) {
                if (z) {
                    o7f.g("read int32 error", e);
                    return 0;
                }
                if (i21.a) {
                    xc4.d("read int32 error");
                    xc4.g(e, true);
                }
                return 0;
            }
        }
        return i;
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public long readInt64(boolean z) {
        long j = 0;
        for (int i = 0; i < 8; i++) {
            try {
                j |= this.in.read() << (i << 3);
                this.len++;
            } catch (Exception e) {
                if (z) {
                    o7f.g("read int64 error", e);
                    return 0L;
                }
                if (i21.a) {
                    xc4.d("read int64 error");
                    xc4.g(e, true);
                }
                return 0L;
            }
        }
        return j;
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public String readString(boolean z) {
        int i;
        try {
            int read = this.in.read();
            this.len++;
            if (read >= 254) {
                read = this.in.read() | (this.in.read() << 8) | (this.in.read() << 16);
                this.len += 3;
                i = 4;
            } else {
                i = 1;
            }
            if (read > remaining() || read < 0) {
                throw new RuntimeException("string size too big");
            }
            byte[] bArr = new byte[read];
            this.in.read(bArr);
            this.len++;
            while ((read + i) % 4 != 0) {
                this.in.read();
                this.len++;
                i++;
            }
            return new String(bArr, "UTF-8");
        } catch (Exception e) {
            if (z) {
                o7f.g("read string error", e);
                return null;
            }
            if (!i21.a) {
                return null;
            }
            xc4.d("read string error");
            xc4.g(e, true);
            return null;
        }
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public int remaining() {
        try {
            return this.in.available();
        } catch (Exception unused) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
    }

    public void set(byte[] bArr) {
        this.isOut = false;
        this.inbuf = new ByteArrayInputStream(bArr);
        this.in = new DataInputStream(this.inbuf);
    }

    @Override // org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.OutputSerializedData
    public void skip(int i) {
        DataInputStream dataInputStream;
        if (i == 0 || (dataInputStream = this.in) == null) {
            return;
        }
        try {
            dataInputStream.skipBytes(i);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public byte[] toByteArray() {
        return this.outbuf.toByteArray();
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeByte(int i) {
        try {
            this.out.writeByte((byte) i);
        } catch (Exception e) {
            if (i21.a) {
                xc4.d("write byte error");
                xc4.g(e, true);
            }
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeByteArray(byte[] bArr) {
        try {
            int length = bArr.length;
            DataOutputStream dataOutputStream = this.out;
            if (length <= 253) {
                dataOutputStream.write(bArr.length);
            } else {
                dataOutputStream.write(jq7.c4);
                this.out.write(bArr.length);
                this.out.write(bArr.length >> 8);
                this.out.write(bArr.length >> 16);
            }
            this.out.write(bArr);
            for (int i = bArr.length <= 253 ? 1 : 4; (bArr.length + i) % 4 != 0; i++) {
                this.out.write(0);
            }
        } catch (Exception e) {
            if (i21.a) {
                xc4.d("write byte array error");
                xc4.g(e, true);
            }
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeBytes(byte[] bArr) {
        try {
            this.out.write(bArr);
        } catch (Exception e) {
            if (i21.a) {
                xc4.d("write raw error");
                xc4.g(e, true);
            }
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeInt32(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            try {
                this.out.write(i >> (i2 << 3));
            } catch (Exception e) {
                if (i21.a) {
                    xc4.d("write int32 error");
                    xc4.g(e, true);
                    return;
                }
                return;
            }
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeInt64(long j) {
        for (int i = 0; i < 8; i++) {
            try {
                this.out.write((int) (j >> (i << 3)));
            } catch (Exception e) {
                if (i21.a) {
                    xc4.d("write int64 error");
                    xc4.g(e, true);
                    return;
                }
                return;
            }
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeString(String str) {
        try {
            writeByteArray(str.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            if (i21.a) {
                xc4.d("write string error");
                xc4.g(e, true);
            }
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeBytes(byte[] bArr, int i, int i2) {
        try {
            this.out.write(bArr, i, i2);
        } catch (Exception e) {
            if (i21.a) {
                xc4.d("write bytes error");
                xc4.g(e, true);
            }
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeByte(byte b) {
        try {
            this.out.writeByte(b);
        } catch (Exception e) {
            if (i21.a) {
                xc4.d("write byte error");
                xc4.g(e, true);
            }
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeByteBuffer(NativeByteBuffer nativeByteBuffer) {
    }

    public SerializedData(int i) {
        this.isOut = true;
        this.outbuf = new ByteArrayOutputStream(i);
        this.out = new DataOutputStream(this.outbuf);
    }

    public SerializedData(byte[] bArr) {
        this.isOut = false;
        this.inbuf = new ByteArrayInputStream(bArr);
        this.in = new DataInputStream(this.inbuf);
        this.len = 0;
    }

    public SerializedData(InputStream inputStream) {
        this.isOut = true;
        byte[] bArr = new byte[inputStream.available()];
        new DataInputStream(inputStream).readFully(bArr);
        this.isOut = false;
        this.inbuf = new ByteArrayInputStream(bArr);
        this.in = new DataInputStream(this.inbuf);
    }

    public SerializedData() {
        this.isOut = true;
        this.outbuf = new ByteArrayOutputStream();
        this.out = new DataOutputStream(this.outbuf);
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeByteArray(byte[] bArr, int i, int i2) {
        try {
            DataOutputStream dataOutputStream = this.out;
            if (i2 <= 253) {
                dataOutputStream.write(i2);
            } else {
                dataOutputStream.write(jq7.c4);
                this.out.write(i2);
                this.out.write(i2 >> 8);
                this.out.write(i2 >> 16);
            }
            this.out.write(bArr, i, i2);
            for (int i3 = i2 <= 253 ? 1 : 4; (i2 + i3) % 4 != 0; i3++) {
                this.out.write(0);
            }
        } catch (Exception e) {
            if (i21.a) {
                xc4.d("write byte array error");
                xc4.g(e, true);
            }
        }
    }
}
