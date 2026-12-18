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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bt7 implements h13, ju2, spe, tlc, v40, p71, nd8, rs5, uc9, k2d, qj4, a63, b50 {
    public static bt7 H;
    public static final /* synthetic */ bt7 a = new bt7();
    public static final /* synthetic */ bt7 b = new bt7();
    public static final bt7 c = new bt7();
    public static final /* synthetic */ bt7 d = new bt7();
    public static final /* synthetic */ bt7 e = new bt7();
    public static final bt7 f = new bt7();
    public static final bt7 h = new bt7();
    public static final bt7 n = new bt7();
    public static final bt7 r = new bt7();
    public static final bt7 s = new bt7();
    public static final bt7 w = new bt7();
    public static final bt7 x = new bt7();
    public static final /* synthetic */ bt7 y = new bt7();

    @Override // tlc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // nd8
    public final Object b1(Uri uri, mb3 mb3Var) {
        return Long.valueOf(ovc.a0(new BufferedReader(new InputStreamReader(mb3Var)).readLine()));
    }

    @Override // qj4
    public final String c() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:10:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(FileOutputStream fileOutputStream, v03 v03Var) {
        fv7 fv7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        fv7 fv7Var2;
        if (v03Var instanceof fv7) {
            fv7Var = (fv7) v03Var;
            int i2 = fv7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fv7Var.e = i2 - TLObject.FLAG_31;
                Object obj = fv7Var.c;
                i = fv7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = fv7Var.b;
                    FileOutputStream fileOutputStream3 = fv7Var.a;
                    wjf.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    fv7Var2 = fv7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || cvb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        fv7Var2.a = fileOutputStream2;
                        fv7Var2.b = j;
                        fv7Var2.e = 1;
                        Object a2 = g4f.a(j, fv7Var2);
                        r13 r13Var = r13.a;
                        if (a2 == r13Var) {
                            return r13Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                wjf.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                fv7Var2 = fv7Var;
                if (j <= 60000) {
                }
            }
        }
        fv7Var = new fv7(this, v03Var);
        Object obj2 = fv7Var.c;
        i = fv7Var.e;
        if (i == 0) {
        }
    }

    @Override // p71
    public final byte[] e(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // rs5
    public final nd8 g(ns5 ns5Var, js5 js5Var) {
        return new qs5(ns5Var, js5Var);
    }

    @Override // uc9
    public final Object get() {
        return new rp5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override // b50
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override // rs5
    public final nd8 m() {
        return new qs5(ns5.o, null);
    }

    @Override // k2d
    public final h2d n(Class cls, b63 b63Var) {
        b63Var.getClass();
        return new gy4(true);
    }

    @Override // b50
    public final int o(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // k2d
    public final /* synthetic */ h2d q(xl2 xl2Var, b63 b63Var) {
        return cyb.a(this, xl2Var, b63Var);
    }

    @Override // ju2
    public final Object x(pp2 pp2Var) {
        return new i7e((mje) pp2Var.b(mje.class), (mb4) pp2Var.b(mb4.class));
    }

    @Override // spe
    public final Object zza() {
        throw new IllegalStateException();
    }

    @Override // qj4
    public final void b() {
    }

    @Override // v40
    public final void a(String str) {
    }

    @Override // v40
    public final void f(String str, Throwable th) {
    }
}
