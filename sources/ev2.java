// default package

import android.os.SystemClock;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ev2 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ev2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = str;
    }

    public final void a(sfb sfbVar, boolean z) {
        String str;
        zfb zfbVar = (zfb) this.d;
        String[] strArr = new String[1];
        boolean[] zArr = new boolean[1];
        int i = this.a;
        bl2 bl2Var = null;
        if (!z && sfbVar != null && sfbVar.a != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                bl2Var = DictationAsr.C(sfbVar.a, strArr, zArr);
            } catch (Throwable th) {
                tg4.e("Dictation: captions: can't hear the video", th);
            }
            StringBuilder m = emb.m(i, "Dictation: captions: chunk ", " heard in ");
            m.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            m.append(" ms (decoded in ");
            m.append(elapsedRealtime - this.b);
            m.append(" ms): ");
            if (bl2Var != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(bl2Var);
                sb.append(zArr[0] ? "" : ", unsure");
                str = sb.toString();
            } else {
                str = strArr[0];
                if (str == null) {
                    str = "no verdict";
                }
            }
            g59.r(str, m);
        }
        nm.h3(new kl7(zfbVar, i, z, this.c, bl2Var, zArr, sfbVar, strArr));
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$23(this.a, this.b, this.c, (String) this.d, exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$22(this.a, this.b, this.c, (String) this.d, (IntegrityTokenResponse) obj);
    }

    public /* synthetic */ ev2(zfb zfbVar, int i, long j, int i2) {
        this.d = zfbVar;
        this.a = i;
        this.b = j;
        this.c = i2;
    }
}
