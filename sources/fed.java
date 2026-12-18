// default package

import android.app.Activity;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fed implements wd, OnSuccessListener, cmd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fed(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        pp2 pp2Var = (pp2) this.b;
        f71 f71Var = (f71) this.c;
        pj4.b("wear-auth: /token delivered to " + ((String) pp2Var.e));
        f71Var.setLoading(false);
        xhd.d = null;
        jz0 jz0Var = xhd.c;
        if (jz0Var != null) {
            jz0Var.dismiss();
            xhd.c = null;
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((mad) obj2).run();
                ((jz0) obj).dismiss();
                break;
            case 1:
                c cVar = (c) obj;
                k21 h = eeVar.h(i, true, true);
                h.d();
                ged gedVar = new ged((jed) obj2, h, b2);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.E0(new gc1((Object) cVar, (Object) new cd5(cVar, gedVar, (byte) 0), true, false, (byte) 3));
                break;
            default:
                l21.r((Activity) obj2, Uri.parse((String) obj), true, false);
                break;
        }
    }

    @Override // cmd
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
