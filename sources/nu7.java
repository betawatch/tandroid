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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nu7 implements j23, mv2, hse, xnc, v50, p81, cf8, yt5, me9, u4d, uk4, e73, b60 {
    public static nu7 H;
    public static final /* synthetic */ nu7 a = new nu7();
    public static final /* synthetic */ nu7 b = new nu7();
    public static final nu7 c = new nu7();
    public static final /* synthetic */ nu7 d = new nu7();
    public static final /* synthetic */ nu7 e = new nu7();
    public static final nu7 f = new nu7();
    public static final nu7 h = new nu7();
    public static final nu7 n = new nu7();
    public static final nu7 r = new nu7();
    public static final nu7 s = new nu7();
    public static final nu7 w = new nu7();
    public static final nu7 x = new nu7();
    public static final /* synthetic */ nu7 y = new nu7();

    @Override // xnc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // cf8
    public final Object b1(Uri uri, qc3 qc3Var) {
        return Long.valueOf(ayc.a0(new BufferedReader(new InputStreamReader(qc3Var)).readLine()));
    }

    @Override // uk4
    public final String c() {
        return null;
    }

    @Override // yt5
    public final cf8 d(ut5 ut5Var, qt5 qt5Var) {
        return new xt5(ut5Var, qt5Var);
    }

    @Override // p81
    public final byte[] e(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // yt5
    public final cf8 g() {
        return new xt5(ut5.o, null);
    }

    @Override // me9
    public final Object get() {
        return new yq5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override // u4d
    public final r4d h(Class cls, f73 f73Var) {
        f73Var.getClass();
        return new kz4(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:10:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(FileOutputStream fileOutputStream, x13 x13Var) {
        qw7 qw7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        qw7 qw7Var2;
        if (x13Var instanceof qw7) {
            qw7Var = (qw7) x13Var;
            int i2 = qw7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                qw7Var.e = i2 - TLObject.FLAG_31;
                Object obj = qw7Var.c;
                i = qw7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = qw7Var.b;
                    FileOutputStream fileOutputStream3 = qw7Var.a;
                    jmf.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    qw7Var2 = qw7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || dxb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        qw7Var2.a = fileOutputStream2;
                        qw7Var2.b = j;
                        qw7Var2.e = 1;
                        Object a2 = t6f.a(j, qw7Var2);
                        t23 t23Var = t23.a;
                        if (a2 == t23Var) {
                            return t23Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                jmf.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                qw7Var2 = qw7Var;
                if (j <= 60000) {
                }
            }
        }
        qw7Var = new qw7(this, x13Var);
        Object obj2 = qw7Var.c;
        i = qw7Var.e;
        if (i == 0) {
        }
    }

    @Override // b60
    public final void m(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override // b60
    public final int n(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // u4d
    public final /* synthetic */ r4d t(an2 an2Var, f73 f73Var) {
        return xyb.a(this, an2Var, f73Var);
    }

    @Override // mv2
    public final Object w(rq2 rq2Var) {
        return new x9e((cme) rq2Var.a(cme.class), (sc4) rq2Var.a(sc4.class));
    }

    @Override // hse
    public final Object zza() {
        throw new IllegalStateException();
    }

    @Override // uk4
    public final void b() {
    }

    @Override // v50
    public final void a(String str) {
    }

    @Override // v50
    public final void f(String str, Throwable th) {
    }
}
