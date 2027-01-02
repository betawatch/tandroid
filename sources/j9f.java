// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j9f implements xm3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ n57 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public j9f(Integer num, n57 n57Var, int i, long j, long j2) {
        this.a = num;
        this.b = n57Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xm3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = l9f.V;
            Integer num = this.a;
            hashMap.remove(num);
            l9f.U.remove(num);
        }
        n57 n57Var = this.b;
        if (str == null) {
            l9f.r(n57Var);
            return;
        }
        a9c a9cVar = n57Var.k;
        if (z) {
            pm.i3(new xi(n57Var, a9cVar, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a9cVar.voiceTranscription = str;
        a9cVar.voiceTranscriptionWords = iArr;
        a9cVar.voiceTranscriptionLocal = true;
        a9cVar.voiceTranscriptionFinal = false;
        a9cVar.voiceTranscriptionOpen = true;
        l9f.u(n57Var);
        jq7.f(this.c).k(jq7.C1, n57Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }

    public final void b(boolean z, String str, long j, long j2) {
        cd1 cd1Var;
        n57 n57Var = this.b;
        Integer valueOf = Integer.valueOf(l9f.v(n57Var));
        if (!z) {
            l9f.q(valueOf);
            return;
        }
        if (l9f.U.containsKey(valueOf)) {
            l9f.W.put(valueOf, n57Var);
            cd1 cd1Var2 = l9f.X;
            if (cd1Var2 == null) {
                e T = LaunchActivity.T();
                if (T == null || T.getContext() == null) {
                    return;
                }
                cd1 cd1Var3 = new cd1(T, str, new hja((byte) 13));
                l9f.X = cd1Var3;
                cd1Var = cd1Var3;
            } else {
                cd1Var = cd1Var2;
            }
            cd1Var.f(j, j2, true);
        }
    }
}
