// default package

import android.os.SystemClock;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class sv2 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sv2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = str;
    }

    public final void a(pjb pjbVar, boolean z) {
        String str;
        wjb wjbVar = (wjb) this.d;
        String[] strArr = new String[1];
        boolean[] zArr = new boolean[1];
        int i = this.a;
        ue3 ue3Var = null;
        if (!z && pjbVar != null && pjbVar.a != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                ue3Var = DictationAsr.C(pjbVar.a, strArr, zArr);
            } catch (Throwable th) {
                zf4.e("Dictation: captions: can't hear the video", th);
            }
            StringBuilder m = nu9.m(i, "Dictation: captions: chunk ", " heard in ");
            m.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            m.append(" ms (decoded in ");
            m.append(elapsedRealtime - this.b);
            m.append(" ms): ");
            if (ue3Var != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(ue3Var);
                sb.append(zArr[0] ? "" : ", unsure");
                str = sb.toString();
            } else {
                str = strArr[0];
                if (str == null) {
                    str = "no verdict";
                }
            }
            nu9.s(str, m);
        }
        bm.g3(new tm7(wjbVar, i, z, this.c, ue3Var, zArr, pjbVar, strArr));
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$26(this.a, this.b, this.c, (String) this.d, exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$25(this.a, this.b, this.c, (String) this.d, (IntegrityTokenResponse) obj);
    }

    public /* synthetic */ sv2(wjb wjbVar, int i, long j, int i2) {
        this.d = wjbVar;
        this.a = i;
        this.b = j;
        this.c = i2;
    }
}
