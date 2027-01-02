package org.telegram.tgnet;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class NativeByteBuffer extends AbstractSerializedData {
    private static final ThreadLocal<LinkedList<NativeByteBuffer>> addressWrappers = new ThreadLocal<LinkedList<NativeByteBuffer>>() { // from class: org.telegram.tgnet.NativeByteBuffer.1
        @Override // java.lang.ThreadLocal
        public LinkedList<NativeByteBuffer> initialValue() {
            return new LinkedList<>();
        }
    };
    protected long address;
    public ByteBuffer buffer;
    public boolean reused = true;

    public NativeByteBuffer(int i) {
        if (i < 0) {
            throw new Exception("invalid NativeByteBuffer size");
        }
        long native_getFreeBuffer = native_getFreeBuffer(i);
        this.address = native_getFreeBuffer;
        if (native_getFreeBuffer != 0) {
            ByteBuffer native_getJavaByteBuffer = native_getJavaByteBuffer(native_getFreeBuffer);
            this.buffer = native_getJavaByteBuffer;
            native_getJavaByteBuffer.position(0);
            this.buffer.limit(i);
            this.buffer.order(ByteOrder.LITTLE_ENDIAN);
        }
    }

    public static native long native_getFreeBuffer(int i);

    public static native ByteBuffer native_getJavaByteBuffer(long j);

    public static native int native_limit(long j);

    public static native int native_position(long j);

    public static native void native_reuse(long j);

    public static NativeByteBuffer wrap(long j) {
        if (j == 0) {
            return null;
        }
        NativeByteBuffer poll = addressWrappers.get().poll();
        if (poll == null) {
            poll = new NativeByteBuffer(0, true);
        }
        poll.address = j;
        poll.reused = false;
        ByteBuffer native_getJavaByteBuffer = native_getJavaByteBuffer(j);
        poll.buffer = native_getJavaByteBuffer;
        native_getJavaByteBuffer.limit(native_limit(j));
        int native_position = native_position(j);
        if (native_position <= poll.buffer.limit()) {
            poll.buffer.position(native_position);
        }
        poll.buffer.order(ByteOrder.LITTLE_ENDIAN);
        return poll;
    }

    public int capacity() {
        return this.buffer.capacity();
    }

    public void compact() {
        this.buffer.compact();
    }

    public void finalize() {
        if (!this.reused) {
            reuse();
        }
        super.finalize();
    }

    public int getIntFromByte(byte b) {
        return b >= 0 ? b : b + ConnectionsManager.USE_IPV4_ONLY;
    }

    @Override // org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.OutputSerializedData
    public int getPosition() {
        return this.buffer.position();
    }

    public boolean hasRemaining() {
        return this.buffer.hasRemaining();
    }

    public String hex() {
        try {
            return Utilities.f(readData(Math.min(limit(), 1024), true));
        } catch (Exception e) {
            xc4.g(e, true);
            return "<err>";
        }
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public int length() {
        return this.buffer.position();
    }

    public int limit() {
        return this.buffer.limit();
    }

    public int position() {
        return this.buffer.position();
    }

    public void put(ByteBuffer byteBuffer) {
        this.buffer.put(byteBuffer);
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
            return this.buffer.get();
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
            int intFromByte = getIntFromByte(this.buffer.get());
            if (intFromByte >= 254) {
                intFromByte = getIntFromByte(this.buffer.get()) | (getIntFromByte(this.buffer.get()) << 8) | (getIntFromByte(this.buffer.get()) << 16);
                i = 4;
            } else {
                i = 1;
            }
            if (intFromByte > remaining() || intFromByte < 0) {
                throw new RuntimeException("byte array size too big");
            }
            byte[] bArr = new byte[intFromByte];
            this.buffer.get(bArr);
            while ((intFromByte + i) % 4 != 0) {
                this.buffer.get();
                i++;
            }
            return bArr;
        } catch (Exception e) {
            if (z) {
                o7f.g("read byte array error", e);
                return null;
            }
            if (i21.a) {
                xc4.d("read byte array error");
                xc4.g(e, true);
            }
            return new byte[0];
        }
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public NativeByteBuffer readByteBuffer(boolean z) {
        int i;
        try {
            int intFromByte = getIntFromByte(this.buffer.get());
            if (intFromByte >= 254) {
                intFromByte = getIntFromByte(this.buffer.get()) | (getIntFromByte(this.buffer.get()) << 8) | (getIntFromByte(this.buffer.get()) << 16);
                i = 4;
            } else {
                i = 1;
            }
            if (intFromByte > remaining() || intFromByte < 0) {
                throw new RuntimeException("byte array size too big");
            }
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(intFromByte);
            int limit = this.buffer.limit();
            ByteBuffer byteBuffer = this.buffer;
            byteBuffer.limit(byteBuffer.position() + intFromByte);
            nativeByteBuffer.buffer.put(this.buffer);
            this.buffer.limit(limit);
            nativeByteBuffer.buffer.position(0);
            while ((intFromByte + i) % 4 != 0) {
                this.buffer.get();
                i++;
            }
            return nativeByteBuffer;
        } catch (Exception e) {
            if (z) {
                o7f.g("read byte array error", e);
                return null;
            }
            if (i21.a) {
                xc4.d("read byte array error");
                xc4.g(e, true);
            }
            return null;
        }
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public void readBytes(byte[] bArr, boolean z) {
        try {
            this.buffer.get(bArr);
        } catch (Exception e) {
            if (z) {
                o7f.g("read raw error", e);
            } else if (i21.a) {
                xc4.d("read raw error");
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
        try {
            return this.buffer.getInt();
        } catch (Exception e) {
            if (z) {
                o7f.g("read int32 error", e);
                return 0;
            }
            if (!i21.a) {
                return 0;
            }
            xc4.d("read int32 error");
            xc4.g(e, true);
            return 0;
        }
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public long readInt64(boolean z) {
        try {
            return this.buffer.getLong();
        } catch (Exception e) {
            if (z) {
                o7f.g("read int64 error", e);
                return 0L;
            }
            if (!i21.a) {
                return 0L;
            }
            xc4.d("read int64 error");
            xc4.g(e, true);
            return 0L;
        }
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public String readString(boolean z) {
        int i;
        int position = getPosition();
        try {
            int intFromByte = getIntFromByte(this.buffer.get());
            if (intFromByte >= 254) {
                intFromByte = getIntFromByte(this.buffer.get()) | (getIntFromByte(this.buffer.get()) << 8) | (getIntFromByte(this.buffer.get()) << 16);
                i = 4;
            } else {
                i = 1;
            }
            if (intFromByte > remaining() || intFromByte < 0) {
                throw new RuntimeException("string size too big");
            }
            byte[] bArr = new byte[intFromByte];
            this.buffer.get(bArr);
            while ((intFromByte + i) % 4 != 0) {
                this.buffer.get();
                i++;
            }
            return new String(bArr, "UTF-8");
        } catch (Exception e) {
            if (z) {
                o7f.g("read string error", e);
                return null;
            }
            if (i21.a) {
                xc4.d("read string error");
                xc4.g(e, true);
            }
            position(position);
            return "";
        }
    }

    @Override // org.telegram.tgnet.InputSerializedData
    public int remaining() {
        return this.buffer.remaining();
    }

    public void reuse() {
        if (this.address != 0) {
            addressWrappers.get().add(this);
            this.reused = true;
            native_reuse(this.address);
        }
    }

    public void rewind() {
        this.buffer.rewind();
    }

    @Override // org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.OutputSerializedData
    public void skip(int i) {
        if (i == 0) {
            return;
        }
        ByteBuffer byteBuffer = this.buffer;
        byteBuffer.position(byteBuffer.position() + i);
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeByte(byte b) {
        try {
            this.buffer.put(b);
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
            ByteBuffer byteBuffer = this.buffer;
            if (length <= 253) {
                byteBuffer.put((byte) bArr.length);
            } else {
                byteBuffer.put((byte) -2);
                this.buffer.put((byte) bArr.length);
                this.buffer.put((byte) (bArr.length >> 8));
                this.buffer.put((byte) (bArr.length >> 16));
            }
            this.buffer.put(bArr);
            for (int i = bArr.length <= 253 ? 1 : 4; (bArr.length + i) % 4 != 0; i++) {
                this.buffer.put((byte) 0);
            }
        } catch (Exception e) {
            if (i21.a) {
                xc4.d("write byte array error");
                xc4.g(e, true);
            }
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeByteBuffer(NativeByteBuffer nativeByteBuffer) {
        try {
            int limit = nativeByteBuffer.limit();
            ByteBuffer byteBuffer = this.buffer;
            if (limit <= 253) {
                byteBuffer.put((byte) limit);
            } else {
                byteBuffer.put((byte) -2);
                this.buffer.put((byte) limit);
                this.buffer.put((byte) (limit >> 8));
                this.buffer.put((byte) (limit >> 16));
            }
            nativeByteBuffer.rewind();
            this.buffer.put(nativeByteBuffer.buffer);
            for (int i = limit <= 253 ? 1 : 4; (limit + i) % 4 != 0; i++) {
                this.buffer.put((byte) 0);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeBytes(byte[] bArr) {
        try {
            this.buffer.put(bArr);
        } catch (Exception e) {
            if (i21.a) {
                xc4.d("write raw error");
                xc4.g(e, true);
            }
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeInt32(int i) {
        try {
            this.buffer.putInt(i);
        } catch (Exception e) {
            if (i21.a) {
                xc4.d("write int32 error");
                xc4.g(e, true);
            }
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeInt64(long j) {
        try {
            this.buffer.putLong(j);
        } catch (Exception e) {
            if (i21.a) {
                xc4.d("write int64 error");
                xc4.g(e, true);
            }
        }
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeString(String str) {
        if (str == null) {
            if (i21.a) {
                xc4.d("write string null");
                xc4.g(new Throwable(), true);
            }
            str = "";
        }
        try {
            writeByteArray(str.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            if (i21.a) {
                xc4.d("write string error");
                xc4.g(e, true);
            }
        }
    }

    public void limit(int i) {
        this.buffer.limit(i);
    }

    public void position(int i) {
        this.buffer.position(i);
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeByte(int i) {
        writeByte((byte) i);
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeBytes(byte[] bArr, int i, int i2) {
        try {
            this.buffer.put(bArr, i, i2);
        } catch (Exception e) {
            if (i21.a) {
                xc4.d("write raw error");
                xc4.g(e, true);
            }
        }
    }

    public void writeBytes(NativeByteBuffer nativeByteBuffer) {
        nativeByteBuffer.rewind();
        this.buffer.put(nativeByteBuffer.buffer);
    }

    public void readBytes(byte[] bArr, int i, int i2, boolean z) {
        try {
            this.buffer.get(bArr, i, i2);
        } catch (Exception e) {
            if (!z) {
                if (i21.a) {
                    xc4.d("read raw error");
                    xc4.g(e, true);
                    return;
                }
                return;
            }
            o7f.g("read raw error", e);
        }
    }

    private NativeByteBuffer(int i, boolean z) {
    }

    @Override // org.telegram.tgnet.OutputSerializedData
    public void writeByteArray(byte[] bArr, int i, int i2) {
        try {
            ByteBuffer byteBuffer = this.buffer;
            if (i2 <= 253) {
                byteBuffer.put((byte) i2);
            } else {
                byteBuffer.put((byte) -2);
                this.buffer.put((byte) i2);
                this.buffer.put((byte) (i2 >> 8));
                this.buffer.put((byte) (i2 >> 16));
            }
            this.buffer.put(bArr, i, i2);
            for (int i3 = i2 <= 253 ? 1 : 4; (i2 + i3) % 4 != 0; i3++) {
                this.buffer.put((byte) 0);
            }
        } catch (Exception e) {
            if (i21.a) {
                xc4.d("write byte array error");
                xc4.g(e, true);
            }
        }
    }
}
