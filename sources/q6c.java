// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q6c implements zm3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ a77 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public q6c(Integer num, a77 a77Var, int i, long j, long j2) {
        this.a = num;
        this.b = a77Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zm3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = s6c.U;
            Integer num = this.a;
            hashMap.remove(num);
            s6c.T.remove(num);
        }
        a77 a77Var = this.b;
        if (str == null) {
            s6c.r(a77Var);
            return;
        }
        TLRPC.Message message = a77Var.k;
        if (z) {
            hl.e3(new he(a77Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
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
        s6c.u(a77Var);
        lq7.f(this.c).k(lq7.A1, a77Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }

    public final void b(boolean z, String str, long j, long j2) {
        jc1 jc1Var;
        a77 a77Var = this.b;
        Integer valueOf = Integer.valueOf(s6c.v(a77Var));
        if (!z) {
            s6c.q(valueOf);
            return;
        }
        if (s6c.T.containsKey(valueOf)) {
            s6c.V.put(valueOf, a77Var);
            jc1 jc1Var2 = s6c.W;
            if (jc1Var2 == null) {
                e S = LaunchActivity.S();
                if (S == null || S.getContext() == null) {
                    return;
                }
                jc1 jc1Var3 = new jc1(S, str, new jwa((byte) 9));
                s6c.W = jc1Var3;
                jc1Var = jc1Var3;
            } else {
                jc1Var = jc1Var2;
            }
            jc1Var.h(j, j2, true);
        }
    }
}
