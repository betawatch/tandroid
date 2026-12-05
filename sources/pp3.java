// default package

import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pp3 implements nt7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ long[] b;
    public final /* synthetic */ qp3 c;
    public final /* synthetic */ File[] d;
    public final /* synthetic */ File e;
    public final /* synthetic */ CountDownLatch f;

    public pp3(String str, long[] jArr, qp3 qp3Var, File[] fileArr, File file, CountDownLatch countDownLatch) {
        this.a = str;
        this.b = jArr;
        this.c = qp3Var;
        this.d = fileArr;
        this.e = file;
        this.f = countDownLatch;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        File file;
        if (objArr.length != 0) {
            Object obj = objArr[0];
            String str = this.a;
            if (str.equals(obj)) {
                this.b[0] = SystemClock.elapsedRealtime();
                if (i == rt7.Z1) {
                    qp3 qp3Var = this.c;
                    if (qp3Var != null) {
                        qp3Var.a(((Long) objArr[1]).longValue(), ((Long) objArr[2]).longValue());
                        return;
                    }
                    return;
                }
                if (i == rt7.a2) {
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
                    if (i != rt7.b2) {
                        return;
                    }
                    StringBuilder p = xq8.p("Dictation: speech models: ", str, " download failed (");
                    p.append(objArr.length > 1 ? objArr[1] : "");
                    p.append(")");
                    ef4.b(p.toString());
                    kh7.e1().edit().remove("speech_models_checked").apply();
                }
                this.f.countDown();
            }
        }
    }
}
