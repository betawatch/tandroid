// default package

import android.net.Uri;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.nio.channels.FileLock;
import java.util.concurrent.Executors;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ju7 implements b23, ev2, nbg, b7e, t50, j81, xe8, pt5, je9, aoe, nk4, w63, z50 {
    public static ju7 H;
    public static final /* synthetic */ ju7 a = new ju7();
    public static final /* synthetic */ ju7 b = new ju7();
    public static final ju7 c = new ju7();
    public static final /* synthetic */ ju7 d = new ju7();
    public static final /* synthetic */ ju7 e = new ju7();
    public static final ju7 f = new ju7();
    public static final ju7 h = new ju7();
    public static final ju7 n = new ju7();
    public static final ju7 r = new ju7();
    public static final ju7 s = new ju7();
    public static final ju7 w = new ju7();
    public static final ju7 x = new ju7();
    public static final /* synthetic */ ju7 y = new ju7();

    @Override // xe8
    public final Object Y0(Uri uri, ic3 ic3Var) {
        return Long.valueOf(ghe.a0(new BufferedReader(new InputStreamReader(ic3Var)).readLine()));
    }

    @Override // b7e
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // nk4
    public final String c() {
        return null;
    }

    @Override // pt5
    public final xe8 d(lt5 lt5Var, ht5 ht5Var) {
        return new ot5(lt5Var, ht5Var);
    }

    @Override // j81
    public final byte[] e(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // pt5
    public final xe8 g() {
        return new ot5(lt5.o, null);
    }

    @Override // je9
    public final Object get() {
        return new pq5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override // z50
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:10:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(FileOutputStream fileOutputStream, p13 p13Var) {
        mw7 mw7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        mw7 mw7Var2;
        if (p13Var instanceof mw7) {
            mw7Var = (mw7) p13Var;
            int i2 = mw7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mw7Var.e = i2 - TLObject.FLAG_31;
                Object obj = mw7Var.c;
                i = mw7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = mw7Var.b;
                    FileOutputStream fileOutputStream3 = mw7Var.a;
                    q5h.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    mw7Var2 = mw7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || wwb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        mw7Var2.a = fileOutputStream2;
                        mw7Var2.b = j;
                        mw7Var2.e = 1;
                        Object a2 = eqg.a(j, mw7Var2);
                        l23 l23Var = l23.a;
                        if (a2 == l23Var) {
                            return l23Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                q5h.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                mw7Var2 = mw7Var;
                if (j <= 60000) {
                }
            }
        }
        mw7Var = new mw7(this, p13Var);
        Object obj2 = mw7Var.c;
        i = mw7Var.e;
        if (i == 0) {
        }
    }

    @Override // z50
    public final int k(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // aoe
    public final xne o(Class cls, x63 x63Var) {
        x63Var.getClass();
        return new ez4(true);
    }

    @Override // aoe
    public final /* synthetic */ xne s(sm2 sm2Var, x63 x63Var) {
        return ayb.a(this, sm2Var, x63Var);
    }

    @Override // ev2
    public final Object x(jq2 jq2Var) {
        return new etf((i5g) jq2Var.a(i5g.class), (lc4) jq2Var.a(lc4.class));
    }

    @Override // nbg
    public final Object zza() {
        throw new IllegalStateException();
    }

    @Override // nk4
    public final void b() {
    }

    @Override // t50
    public final void a(String str) {
    }

    @Override // t50
    public final void f(String str, Throwable th) {
    }
}
