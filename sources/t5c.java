// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class t5c implements tn3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ s67 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public t5c(Integer num, s67 s67Var, int i, long j, long j2) {
        this.a = num;
        this.b = s67Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tn3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = v5c.T;
            Integer num = this.a;
            hashMap.remove(num);
            v5c.S.remove(num);
        }
        s67 s67Var = this.b;
        if (str == null) {
            v5c.o(s67Var);
            return;
        }
        TLRPC.Message message = s67Var.k;
        if (z) {
            hm.d3(new hf(s67Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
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
        v5c.r(s67Var);
        op7.f(this.c).k(op7.A1, s67Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }
}
