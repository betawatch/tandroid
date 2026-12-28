// default package

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mo7 implements pq7 {
    public static final oh9 h;
    public static final oh9 n;
    public final vg4 a;
    public final ewf b;
    public final po7 c;
    public final ArrayList d;
    public final ArrayList e;
    public int f;

    static {
        xr4 xr4Var = dv5.b;
        Object[] objArr = {"video/av01", "video/3gpp", "video/avc", "video/hevc", "video/mp4v-es", "video/x-vnd.on2.vp9", "video/apv", "video/dolby-vision"};
        oth.a(8, objArr);
        h = dv5.o(8, objArr);
        Object[] objArr2 = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb", "audio/opus", "audio/vorbis", "audio/raw", "audio/iamf"};
        oth.a(7, objArr2);
        n = dv5.o(7, objArr2);
    }

    public mo7(vg4 vg4Var) {
        this.a = vg4Var;
        ewf ewfVar = new ewf((byte) 10);
        this.b = ewfVar;
        this.c = new po7(vg4Var, ewfVar);
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        qq7 qq7Var;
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
            evh.f(bArr.length == 8);
            this.c.b();
            qq7Var = null;
        } catch (IOException e) {
            qq7Var = new qq7("Failed to finish writing data", e);
        }
        try {
            this.a.close();
        } catch (IOException e2) {
            if (qq7Var == null) {
                qq7Var = new qq7("Failed to close output stream", e2);
            } else {
                cdg.e("Mp4Muxer", "Failed to close output stream", e2);
            }
        }
        if (qq7Var != null) {
            throw qq7Var;
        }
    }

    @Override // pq7
    public final void g(hm7 hm7Var) {
        evh.e("Unsupported metadata", ysh.a(hm7Var));
        this.b.d(hm7Var);
    }

    @Override // pq7
    public final void h(int i, ByteBuffer byteBuffer, p21 p21Var) {
        ArrayList arrayList = this.d;
        evh.e("Track id is invalid", i < arrayList.size());
        byteBuffer.getClass();
        int i2 = p21Var.b;
        evh.f(byteBuffer.remaining() == i2);
        rwe rweVar = (rwe) arrayList.get(i);
        try {
            if (this.e.contains(rweVar)) {
                throw null;
            }
            this.c.h(rweVar, byteBuffer, p21Var);
        } catch (IOException e) {
            throw new qq7("Failed to write sample for presentationTimeUs=" + p21Var.a + ", size=" + i2, e);
        }
    }

    @Override // pq7
    public final int k(dt4 dt4Var) {
        int i = this.f;
        this.f = i + 1;
        rwe rweVar = new rwe(i, dt4Var);
        ArrayList arrayList = this.c.c;
        arrayList.add(rweVar);
        Collections.sort(arrayList, new yk7((byte) 1));
        this.d.add(rweVar);
        return i;
    }
}
