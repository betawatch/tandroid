// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cdc implements ip3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ db7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public cdc(Integer num, db7 db7Var, int i, long j, long j2) {
        this.a = num;
        this.b = db7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ip3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = edc.U;
            Integer num = this.a;
            hashMap.remove(num);
            edc.T.remove(num);
        }
        db7 db7Var = this.b;
        if (str == null) {
            edc.r(db7Var);
            return;
        }
        TLRPC.Message message = db7Var.k;
        if (z) {
            bm.g3(new bf(db7Var, message, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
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
        edc.u(db7Var);
        uv7.f(this.c).k(uv7.C1, db7Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }

    public final void b(boolean z, String str, long j, long j2) {
        ud1 ud1Var;
        db7 db7Var = this.b;
        Integer valueOf = Integer.valueOf(edc.v(db7Var));
        if (!z) {
            edc.q(valueOf);
            return;
        }
        if (edc.T.containsKey(valueOf)) {
            edc.V.put(valueOf, db7Var);
            ud1 ud1Var2 = edc.W;
            if (ud1Var2 == null) {
                e S = LaunchActivity.S();
                if (S == null || S.getContext() == null) {
                    return;
                }
                ud1 ud1Var3 = new ud1(S, str, new jxa((byte) 11));
                edc.W = ud1Var3;
                ud1Var = ud1Var3;
            } else {
                ud1Var = ud1Var2;
            }
            ud1Var.i(j, j2, true);
        }
    }
}
