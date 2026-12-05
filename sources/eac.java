// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class eac implements lo3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ e97 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public eac(Integer num, e97 e97Var, int i, long j, long j2) {
        this.a = num;
        this.b = e97Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lo3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = gac.U;
            Integer num = this.a;
            hashMap.remove(num);
            gac.T.remove(num);
        }
        e97 e97Var = this.b;
        if (str == null) {
            gac.r(e97Var);
            return;
        }
        TLRPC.Message message = e97Var.k;
        if (z) {
            pl.f3(new pe(e97Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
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
        gac.u(e97Var);
        rt7.f(this.c).k(rt7.C1, e97Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }

    public final void b(boolean z, String str, long j, long j2) {
        hd1 hd1Var;
        e97 e97Var = this.b;
        Integer valueOf = Integer.valueOf(gac.v(e97Var));
        if (!z) {
            gac.q(valueOf);
            return;
        }
        if (gac.T.containsKey(valueOf)) {
            gac.V.put(valueOf, e97Var);
            hd1 hd1Var2 = gac.W;
            if (hd1Var2 == null) {
                e S = LaunchActivity.S();
                if (S == null || S.getContext() == null) {
                    return;
                }
                hd1 hd1Var3 = new hd1(S, str, new wua((byte) 11));
                gac.W = hd1Var3;
                hd1Var = hd1Var3;
            } else {
                hd1Var = hd1Var2;
            }
            hd1Var.h(j, j2, true);
        }
    }
}
