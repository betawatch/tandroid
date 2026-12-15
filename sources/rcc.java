// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rcc implements gp3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ xa7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public rcc(Integer num, xa7 xa7Var, int i, long j, long j2) {
        this.a = num;
        this.b = xa7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gp3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = tcc.U;
            Integer num = this.a;
            hashMap.remove(num);
            tcc.T.remove(num);
        }
        xa7 xa7Var = this.b;
        if (str == null) {
            tcc.r(xa7Var);
            return;
        }
        TLRPC.Message message = xa7Var.k;
        if (z) {
            bm.g3(new bf(xa7Var, message, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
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
        tcc.u(xa7Var);
        ov7.f(this.c).k(ov7.C1, xa7Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }

    public final void b(boolean z, String str, long j, long j2) {
        ud1 ud1Var;
        xa7 xa7Var = this.b;
        Integer valueOf = Integer.valueOf(tcc.v(xa7Var));
        if (!z) {
            tcc.q(valueOf);
            return;
        }
        if (tcc.T.containsKey(valueOf)) {
            tcc.V.put(valueOf, xa7Var);
            ud1 ud1Var2 = tcc.W;
            if (ud1Var2 == null) {
                e S = LaunchActivity.S();
                if (S == null || S.getContext() == null) {
                    return;
                }
                ud1 ud1Var3 = new ud1(S, str, new dxa((byte) 11));
                tcc.W = ud1Var3;
                ud1Var = ud1Var3;
            } else {
                ud1Var = ud1Var2;
            }
            ud1Var.i(j, j2, true);
        }
    }
}
