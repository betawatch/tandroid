// default package

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pv7 implements tx7 {
    public static final tq9 h;
    public static final tq9 n;
    public final ok4 a;
    public final ira b;
    public final tv7 c;
    public final ArrayList d;
    public final ArrayList e;
    public int f;

    static {
        vv4 vv4Var = t06.b;
        Object[] objArr = {"video/av01", "video/3gpp", "video/avc", "video/hevc", "video/mp4v-es", "video/x-vnd.on2.vp9", "video/apv", "video/dolby-vision"};
        u2h.a(8, objArr);
        h = t06.o(8, objArr);
        Object[] objArr2 = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb", "audio/opus", "audio/vorbis", "audio/raw", "audio/iamf"};
        u2h.a(7, objArr2);
        n = t06.o(7, objArr2);
    }

    public pv7(ok4 ok4Var) {
        this.a = ok4Var;
        ira iraVar = new ira((byte) 10);
        this.b = iraVar;
        this.c = new tv7(ok4Var, iraVar);
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ux7 ux7Var;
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
            i4h.f(bArr.length == 8);
            this.c.b();
            ux7Var = null;
        } catch (IOException e) {
            ux7Var = new ux7("Failed to finish writing data", e);
        }
        try {
            this.a.close();
        } catch (IOException e2) {
            if (ux7Var == null) {
                ux7Var = new ux7("Failed to close output stream", e2);
            } else {
                rmf.e("Mp4Muxer", "Failed to close output stream", e2);
            }
        }
        if (ux7Var != null) {
            throw ux7Var;
        }
    }

    @Override // tx7
    public final void g(kt7 kt7Var) {
        i4h.e("Unsupported metadata", f2h.a(kt7Var));
        this.b.c(kt7Var);
    }

    @Override // tx7
    public final void h(int i, ByteBuffer byteBuffer, r31 r31Var) {
        ArrayList arrayList = this.d;
        i4h.e("Track id is invalid", i < arrayList.size());
        byteBuffer.getClass();
        int i2 = r31Var.b;
        i4h.f(byteBuffer.remaining() == i2);
        q5e q5eVar = (q5e) arrayList.get(i);
        try {
            if (this.e.contains(q5eVar)) {
                throw null;
            }
            this.c.h(q5eVar, byteBuffer, r31Var);
        } catch (IOException e) {
            throw new ux7("Failed to write sample for presentationTimeUs=" + r31Var.a + ", size=" + i2, e);
        }
    }

    @Override // tx7
    public final int k(cx4 cx4Var) {
        int i = this.f;
        this.f = i + 1;
        q5e q5eVar = new q5e(i, cx4Var);
        ArrayList arrayList = this.c.c;
        arrayList.add(q5eVar);
        Collections.sort(arrayList, new sv7((byte) 0));
        this.d.add(q5eVar);
        return i;
    }
}
