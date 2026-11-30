// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j5c implements wm3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ y57 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public j5c(Integer num, y57 y57Var, int i, long j, long j2) {
        this.a = num;
        this.b = y57Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wm3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = l5c.T;
            Integer num = this.a;
            hashMap.remove(num);
            l5c.S.remove(num);
        }
        y57 y57Var = this.b;
        if (str == null) {
            l5c.o(y57Var);
            return;
        }
        TLRPC.Message message = y57Var.k;
        if (z) {
            gl.e3(new ge(y57Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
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
        l5c.r(y57Var);
        ep7.f(this.c).k(ep7.A1, y57Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }
}
