// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class rfc implements mp3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ fc7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public rfc(Integer num, fc7 fc7Var, int i, long j, long j2) {
        this.a = num;
        this.b = fc7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mp3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = tfc.V;
            Integer num = this.a;
            hashMap.remove(num);
            tfc.U.remove(num);
        }
        fc7 fc7Var = this.b;
        if (str == null) {
            tfc.r(fc7Var);
            return;
        }
        TLRPC.Message message = fc7Var.k;
        if (z) {
            bm.h3(new bf(fc7Var, message, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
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
        tfc.u(fc7Var);
        xw7.f(this.c).k(xw7.C1, fc7Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }

    public final void b(boolean z, String str, long j, long j2) {
        rd1 rd1Var;
        fc7 fc7Var = this.b;
        Integer valueOf = Integer.valueOf(tfc.v(fc7Var));
        if (!z) {
            tfc.q(valueOf);
            return;
        }
        if (tfc.U.containsKey(valueOf)) {
            tfc.W.put(valueOf, fc7Var);
            rd1 rd1Var2 = tfc.X;
            if (rd1Var2 == null) {
                e T = LaunchActivity.T();
                if (T == null || T.getContext() == null) {
                    return;
                }
                rd1 rd1Var3 = new rd1(T, str, new g4b((byte) 10));
                tfc.X = rd1Var3;
                rd1Var = rd1Var3;
            } else {
                rd1Var = rd1Var2;
            }
            rd1Var.h(j, j2, true);
        }
    }
}
