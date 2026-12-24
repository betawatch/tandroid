// default package

import android.os.SystemClock;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class dy2 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dy2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = str;
    }

    public final void a(jrb jrbVar, boolean z) {
        String str;
        qrb qrbVar = (qrb) this.d;
        String[] strArr = new String[1];
        boolean[] zArr = new boolean[1];
        int i = this.a;
        b73 b73Var = null;
        if (!z && jrbVar != null && jrbVar.a != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                b73Var = DictationAsr.C(jrbVar.a, strArr, zArr);
            } catch (Throwable th) {
                tk4.e("Dictation: captions: can't hear the video", th);
            }
            StringBuilder k = xyb.k(i, "Dictation: captions: chunk ", " heard in ");
            k.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            k.append(" ms (decoded in ");
            k.append(elapsedRealtime - this.b);
            k.append(" ms): ");
            if (b73Var != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(b73Var);
                sb.append(zArr[0] ? "" : ", unsure");
                str = sb.toString();
            } else {
                str = strArr[0];
                if (str == null) {
                    str = "no verdict";
                }
            }
            dg9.s(str, k);
        }
        cn.g3(new ts7(qrbVar, i, z, this.c, b73Var, zArr, jrbVar, strArr));
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$26(this.a, this.b, this.c, (String) this.d, exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$25(this.a, this.b, this.c, (String) this.d, (IntegrityTokenResponse) obj);
    }

    public /* synthetic */ dy2(qrb qrbVar, int i, long j, int i2) {
        this.d = qrbVar;
        this.a = i;
        this.b = j;
        this.c = i2;
    }
}
