// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hmc implements ct3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public hmc(Integer num, qh7 qh7Var, int i, long j, long j2) {
        this.a = num;
        this.b = qh7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ct3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = jmc.V;
            Integer num = this.a;
            hashMap.remove(num);
            jmc.U.remove(num);
        }
        qh7 qh7Var = this.b;
        if (str == null) {
            jmc.r(qh7Var);
            return;
        }
        TLRPC.Message message = qh7Var.k;
        if (z) {
            cn.h3(new dg(qh7Var, message, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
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
        jmc.u(qh7Var);
        v28.f(this.c).k(v28.C1, qh7Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }

    public final void b(boolean z, String str, long j, long j2) {
        jf1 jf1Var;
        qh7 qh7Var = this.b;
        Integer valueOf = Integer.valueOf(jmc.v(qh7Var));
        if (!z) {
            jmc.q(valueOf);
            return;
        }
        if (jmc.U.containsKey(valueOf)) {
            jmc.W.put(valueOf, qh7Var);
            jf1 jf1Var2 = jmc.X;
            if (jf1Var2 == null) {
                e T = LaunchActivity.T();
                if (T == null || T.getContext() == null) {
                    return;
                }
                jf1 jf1Var3 = new jf1(T, str, new ebb((byte) 10));
                jmc.X = jf1Var3;
                jf1Var = jf1Var3;
            } else {
                jf1Var = jf1Var2;
            }
            jf1Var.h(j, j2, true);
        }
    }
}
