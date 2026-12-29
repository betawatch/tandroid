// default package

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rp7 implements ur7 {
    public static final gj9 h;
    public static final gj9 n;
    public final wg4 a;
    public final zzf b;
    public final up7 c;
    public final ArrayList d;
    public final ArrayList e;
    public int f;

    static {
        yr4 yr4Var = fv5.b;
        Object[] objArr = {"video/av01", "video/3gpp", "video/avc", "video/hevc", "video/mp4v-es", "video/x-vnd.on2.vp9", "video/apv", "video/dolby-vision"};
        fxh.a(8, objArr);
        h = fv5.o(8, objArr);
        Object[] objArr2 = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb", "audio/opus", "audio/vorbis", "audio/raw", "audio/iamf"};
        fxh.a(7, objArr2);
        n = fv5.o(7, objArr2);
    }

    public rp7(wg4 wg4Var) {
        this.a = wg4Var;
        zzf zzfVar = new zzf((byte) 10);
        this.b = zzfVar;
        this.c = new up7(wg4Var, zzfVar);
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        vr7 vr7Var;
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
            wyh.f(bArr.length == 8);
            this.c.b();
            vr7Var = null;
        } catch (IOException e) {
            vr7Var = new vr7("Failed to finish writing data", e);
        }
        try {
            this.a.close();
        } catch (IOException e2) {
            if (vr7Var == null) {
                vr7Var = new vr7("Failed to close output stream", e2);
            } else {
                tgg.e("Mp4Muxer", "Failed to close output stream", e2);
            }
        }
        if (vr7Var != null) {
            throw vr7Var;
        }
    }

    @Override // ur7
    public final void g(mn7 mn7Var) {
        wyh.e("Unsupported metadata", rwh.a(mn7Var));
        this.b.d(mn7Var);
    }

    @Override // ur7
    public final void h(int i, ByteBuffer byteBuffer, q21 q21Var) {
        ArrayList arrayList = this.d;
        wyh.e("Track id is invalid", i < arrayList.size());
        byteBuffer.getClass();
        int i2 = q21Var.b;
        wyh.f(byteBuffer.remaining() == i2);
        vze vzeVar = (vze) arrayList.get(i);
        try {
            if (this.e.contains(vzeVar)) {
                throw null;
            }
            this.c.h(vzeVar, byteBuffer, q21Var);
        } catch (IOException e) {
            throw new vr7("Failed to write sample for presentationTimeUs=" + q21Var.a + ", size=" + i2, e);
        }
    }

    @Override // ur7
    public final int k(et4 et4Var) {
        int i = this.f;
        this.f = i + 1;
        vze vzeVar = new vze(i, et4Var);
        ArrayList arrayList = this.c.c;
        arrayList.add(vzeVar);
        Collections.sort(arrayList, new il7((byte) 4));
        this.d.add(vzeVar);
        return i;
    }
}
