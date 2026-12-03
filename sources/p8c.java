// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class p8c implements ko3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ s87 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public p8c(Integer num, s87 s87Var, int i, long j, long j2) {
        this.a = num;
        this.b = s87Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ko3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = r8c.U;
            Integer num = this.a;
            hashMap.remove(num);
            r8c.T.remove(num);
        }
        s87 s87Var = this.b;
        if (str == null) {
            r8c.r(s87Var);
            return;
        }
        TLRPC.Message message = s87Var.k;
        if (z) {
            ol.e3(new oe(s87Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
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
        r8c.u(s87Var);
        ds7.f(this.c).k(ds7.A1, s87Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }

    public final void b(boolean z, String str, long j, long j2) {
        gd1 gd1Var;
        s87 s87Var = this.b;
        Integer valueOf = Integer.valueOf(r8c.v(s87Var));
        if (!z) {
            r8c.q(valueOf);
            return;
        }
        if (r8c.T.containsKey(valueOf)) {
            r8c.V.put(valueOf, s87Var);
            gd1 gd1Var2 = r8c.W;
            if (gd1Var2 == null) {
                e S = LaunchActivity.S();
                if (S == null || S.getContext() == null) {
                    return;
                }
                gd1 gd1Var3 = new gd1(S, str, new gya((byte) 9));
                r8c.W = gd1Var3;
                gd1Var = gd1Var3;
            } else {
                gd1Var = gd1Var2;
            }
            gd1Var.h(j, j2, true);
        }
    }
}
