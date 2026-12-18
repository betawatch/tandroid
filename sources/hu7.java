// default package

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hu7 implements mw7 {
    public static final hp9 h;
    public static final hp9 n;
    public final rj4 a;
    public final zjd b;
    public final lu7 c;
    public final ArrayList d;
    public final ArrayList e;
    public int f;

    static {
        xu4 xu4Var = uz5.b;
        Object[] objArr = {"video/av01", "video/3gpp", "video/avc", "video/hevc", "video/mp4v-es", "video/x-vnd.on2.vp9", "video/apv", "video/dolby-vision"};
        ygf.a(8, objArr);
        h = uz5.o(8, objArr);
        Object[] objArr2 = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb", "audio/opus", "audio/vorbis", "audio/raw", "audio/iamf"};
        ygf.a(7, objArr2);
        n = uz5.o(7, objArr2);
    }

    public hu7(rj4 rj4Var) {
        this.a = rj4Var;
        zjd zjdVar = new zjd((byte) 9);
        this.b = zjdVar;
        this.c = new lu7(rj4Var, zjdVar);
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        nw7 nw7Var;
        try {
            byte[] bArr = new byte[8];
            int i = 7;
            while (true) {
                if (i < 0) {
                    break;
                }
                bArr[i] = 0;
                i--;
            }
            nif.f(bArr.length == 8);
            this.c.b();
            nw7Var = null;
        } catch (IOException e) {
            nw7Var = new nw7("Failed to finish writing data", e);
        }
        try {
            this.a.close();
        } catch (IOException e2) {
            if (nw7Var == null) {
                nw7Var = new nw7("Failed to close output stream", e2);
            } else {
                v0e.e("Mp4Muxer", "Failed to close output stream", e2);
            }
        }
        if (nw7Var != null) {
            throw nw7Var;
        }
    }

    @Override // mw7
    public final void f(cs7 cs7Var) {
        nif.e("Unsupported metadata", jgf.a(cs7Var));
        this.b.c(cs7Var);
    }

    @Override // mw7
    public final void g(int i, ByteBuffer byteBuffer, x21 x21Var) {
        ArrayList arrayList = this.d;
        nif.e("Track id is invalid", i < arrayList.size());
        byteBuffer.getClass();
        int i2 = x21Var.b;
        nif.f(byteBuffer.remaining() == i2);
        ikc ikcVar = (ikc) arrayList.get(i);
        try {
            if (this.e.contains(ikcVar)) {
                throw null;
            }
            this.c.h(ikcVar, byteBuffer, x21Var);
        } catch (IOException e) {
            throw new nw7("Failed to write sample for presentationTimeUs=" + x21Var.a + ", size=" + i2, e);
        }
    }

    @Override // mw7
    public final int j(ew4 ew4Var) {
        int i = this.f;
        this.f = i + 1;
        ikc ikcVar = new ikc(i, ew4Var);
        ArrayList arrayList = this.c.c;
        arrayList.add(ikcVar);
        Collections.sort(arrayList, new ku7((byte) 0));
        this.d.add(ikcVar);
        return i;
    }
}
