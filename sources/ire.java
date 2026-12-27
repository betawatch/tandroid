// default package

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ire implements ve, OnSuccessListener, x7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ire(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Activity activity = (Activity) obj2;
                Intent intent = new Intent(activity, (Class<?>) LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent);
                break;
            case 1:
                dfVar.dismiss();
                yze yzeVar = new yze();
                yzeVar.r = !((Boolean) obj).booleanValue();
                ((f0f) obj2).presentFragment(yzeVar);
                break;
            case 2:
                ((lse) obj2).run();
                ((d01) obj).dismiss();
                break;
            case 3:
                c cVar = (c) obj;
                f31 h = dfVar.h(i, true, true);
                h.d();
                c0f c0fVar = new c0f((f0f) obj2, h, b2);
                c.V("disableBackupWithoutUpdatingPhrase");
                cVar.H0(new zc1((Object) cVar, (Object) new ee5((Object) cVar, (Object) c0fVar, (byte) 2), true, false, (byte) 3));
                break;
            default:
                g31.r((Activity) obj2, Uri.parse((String) obj), true, false);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        jq2 jq2Var = (jq2) this.b;
        z71 z71Var = (z71) this.c;
        mk4.b("wear-auth: /token delivered to " + ((String) jq2Var.e));
        z71Var.setLoading(false);
        s3f.d = null;
        d01 d01Var = s3f.c;
        if (d01Var != null) {
            d01Var.dismiss();
            s3f.c = null;
        }
    }

    @Override // x7f
    public final Object run() {
        w wVar = (w) this.b;
        byte[] bArr = (byte[]) this.c;
        synchronized (wVar) {
            if (bArr != null) {
                if (wVar.d.size() + bArr.length <= 16777216) {
                    wVar.d.write(bArr, 0, bArr.length);
                }
            }
            wVar.d.reset();
            throw new IllegalStateException("Widget engine: argument too large");
        }
        return null;
    }
}
