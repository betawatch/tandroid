// default package

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tpe implements ve, OnSuccessListener, i6f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tpe(Object obj, Object obj2, byte b) {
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
                kye kyeVar = new kye();
                kyeVar.r = !((Boolean) obj).booleanValue();
                ((rye) obj2).presentFragment(kyeVar);
                break;
            case 2:
                ((pse) obj2).run();
                ((d01) obj).dismiss();
                break;
            case 3:
                c cVar = (c) obj;
                e31 h = dfVar.h(i, true, true);
                h.d();
                oye oyeVar = new oye((rye) obj2, h, b2);
                c.V("disableBackupWithoutUpdatingPhrase");
                cVar.H0(new yc1((Object) cVar, (Object) new de5((Object) cVar, (Object) oyeVar, (byte) 2), true, false, (byte) 3));
                break;
            default:
                f31.r((Activity) obj2, Uri.parse((String) obj), true, false);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        iq2 iq2Var = (iq2) this.b;
        y71 y71Var = (y71) this.c;
        lk4.b("wear-auth: /token delivered to " + ((String) iq2Var.e));
        y71Var.setLoading(false);
        d2f.d = null;
        d01 d01Var = d2f.c;
        if (d01Var != null) {
            d01Var.dismiss();
            d2f.c = null;
        }
    }

    @Override // i6f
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
