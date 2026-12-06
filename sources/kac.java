// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kac implements ro3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ k97 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public kac(Integer num, k97 k97Var, int i, long j, long j2) {
        this.a = num;
        this.b = k97Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ro3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = mac.U;
            Integer num = this.a;
            hashMap.remove(num);
            mac.T.remove(num);
        }
        k97 k97Var = this.b;
        if (str == null) {
            mac.r(k97Var);
            return;
        }
        TLRPC.Message message = k97Var.k;
        if (z) {
            ul.f3(new ve(k97Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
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
        mac.u(k97Var);
        yt7.f(this.c).k(yt7.C1, k97Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }

    public final void b(boolean z, String str, long j, long j2) {
        md1 md1Var;
        k97 k97Var = this.b;
        Integer valueOf = Integer.valueOf(mac.v(k97Var));
        if (!z) {
            mac.q(valueOf);
            return;
        }
        if (mac.T.containsKey(valueOf)) {
            mac.V.put(valueOf, k97Var);
            md1 md1Var2 = mac.W;
            if (md1Var2 == null) {
                e S = LaunchActivity.S();
                if (S == null || S.getContext() == null) {
                    return;
                }
                md1 md1Var3 = new md1(S, str, new eva((byte) 11));
                mac.W = md1Var3;
                md1Var = md1Var3;
            } else {
                md1Var = md1Var2;
            }
            md1Var.h(j, j2, true);
        }
    }
}
