// default package

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bv7 implements fx7 {
    public static final up9 h;
    public static final up9 n;
    public final nk4 a;
    public final jqa b;
    public final fv7 c;
    public final ArrayList d;
    public final ArrayList e;
    public int f;

    static {
        uv4 uv4Var = r06.b;
        Object[] objArr = {"video/av01", "video/3gpp", "video/avc", "video/hevc", "video/mp4v-es", "video/x-vnd.on2.vp9", "video/apv", "video/dolby-vision"};
        g1h.a(8, objArr);
        h = r06.o(8, objArr);
        Object[] objArr2 = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb", "audio/opus", "audio/vorbis", "audio/raw", "audio/iamf"};
        g1h.a(7, objArr2);
        n = r06.o(7, objArr2);
    }

    public bv7(nk4 nk4Var) {
        this.a = nk4Var;
        jqa jqaVar = new jqa((byte) 10);
        this.b = jqaVar;
        this.c = new fv7(nk4Var, jqaVar);
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        gx7 gx7Var;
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
            v2h.f(bArr.length == 8);
            this.c.b();
            gx7Var = null;
        } catch (IOException e) {
            gx7Var = new gx7("Failed to finish writing data", e);
        }
        try {
            this.a.close();
        } catch (IOException e2) {
            if (gx7Var == null) {
                gx7Var = new gx7("Failed to close output stream", e2);
            } else {
                flf.e("Mp4Muxer", "Failed to close output stream", e2);
            }
        }
        if (gx7Var != null) {
            throw gx7Var;
        }
    }

    @Override // fx7
    public final void g(ws7 ws7Var) {
        v2h.e("Unsupported metadata", r0h.a(ws7Var));
        this.b.c(ws7Var);
    }

    @Override // fx7
    public final void h(int i, ByteBuffer byteBuffer, q31 q31Var) {
        ArrayList arrayList = this.d;
        v2h.e("Track id is invalid", i < arrayList.size());
        byteBuffer.getClass();
        int i2 = q31Var.b;
        v2h.f(byteBuffer.remaining() == i2);
        d4e d4eVar = (d4e) arrayList.get(i);
        try {
            if (this.e.contains(d4eVar)) {
                throw null;
            }
            this.c.h(d4eVar, byteBuffer, q31Var);
        } catch (IOException e) {
            throw new gx7("Failed to write sample for presentationTimeUs=" + q31Var.a + ", size=" + i2, e);
        }
    }

    @Override // fx7
    public final int k(bx4 bx4Var) {
        int i = this.f;
        this.f = i + 1;
        d4e d4eVar = new d4e(i, bx4Var);
        ArrayList arrayList = this.c.c;
        arrayList.add(d4eVar);
        Collections.sort(arrayList, new ev7((byte) 0));
        this.d.add(d4eVar);
        return i;
    }
}
