// default package

import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class op3 implements as7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ long[] b;
    public final /* synthetic */ pp3 c;
    public final /* synthetic */ File[] d;
    public final /* synthetic */ File e;
    public final /* synthetic */ CountDownLatch f;

    public op3(String str, long[] jArr, pp3 pp3Var, File[] fileArr, File file, CountDownLatch countDownLatch) {
        this.a = str;
        this.b = jArr;
        this.c = pp3Var;
        this.d = fileArr;
        this.e = file;
        this.f = countDownLatch;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        File file;
        if (objArr.length != 0) {
            Object obj = objArr[0];
            String str = this.a;
            if (str.equals(obj)) {
                this.b[0] = SystemClock.elapsedRealtime();
                if (i == es7.X1) {
                    this.c.a(((Long) objArr[1]).longValue(), ((Long) objArr[2]).longValue());
                    return;
                }
                if (i == es7.Y1) {
                    if (objArr.length > 1) {
                        Object obj2 = objArr[1];
                        if (obj2 instanceof File) {
                            file = (File) obj2;
                            this.d[0] = file;
                        }
                    }
                    file = this.e;
                    this.d[0] = file;
                } else {
                    if (i != es7.Z1) {
                        return;
                    }
                    StringBuilder p = op8.p("Dictation: speech models: ", str, " download failed (");
                    p.append(objArr.length > 1 ? objArr[1] : "");
                    p.append(")");
                    ve4.b(p.toString());
                    zg7.e1().edit().remove("speech_models_checked").apply();
                }
                this.f.countDown();
            }
        }
    }
}
