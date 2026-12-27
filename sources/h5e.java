// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h5e implements ws3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ hh7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public h5e(Integer num, hh7 hh7Var, int i, long j, long j2) {
        this.a = num;
        this.b = hh7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ws3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = j5e.V;
            Integer num = this.a;
            hashMap.remove(num);
            j5e.U.remove(num);
        }
        hh7 hh7Var = this.b;
        if (str == null) {
            j5e.r(hh7Var);
            return;
        }
        TLRPC.Message message = hh7Var.k;
        if (z) {
            an.i3(new cg(hh7Var, message, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        message.voiceTranscription = str;
        message.voiceTranscriptionWords = iArr;
        message.voiceTranscriptionLocal = true;
        message.voiceTranscriptionFinal = false;
        message.voiceTranscriptionOpen = true;
        j5e.u(hh7Var);
        q28.f(this.c).k(q28.C1, hh7Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }

    public final void b(boolean z, String str, long j, long j2) {
        ef1 ef1Var;
        hh7 hh7Var = this.b;
        Integer valueOf = Integer.valueOf(j5e.v(hh7Var));
        if (!z) {
            j5e.q(valueOf);
            return;
        }
        if (j5e.U.containsKey(valueOf)) {
            j5e.W.put(valueOf, hh7Var);
            ef1 ef1Var2 = j5e.X;
            if (ef1Var2 == null) {
                e T = LaunchActivity.T();
                if (T == null || T.getContext() == null) {
                    return;
                }
                ef1 ef1Var3 = new ef1(T, str, new xab((byte) 9));
                j5e.X = ef1Var3;
                ef1Var = ef1Var3;
            } else {
                ef1Var = ef1Var2;
            }
            ef1Var.h(j, j2, true);
        }
    }
}
