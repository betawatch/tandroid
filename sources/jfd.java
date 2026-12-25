// default package

import android.app.Activity;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class jfd implements we, OnSuccessListener, ind {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jfd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        pq2 pq2Var = (pq2) this.b;
        d81 d81Var = (d81) this.c;
        rk4.b("wear-auth: /token delivered to " + ((String) pq2Var.e));
        d81Var.setLoading(false);
        cjd.d = null;
        h01 h01Var = cjd.c;
        if (h01Var != null) {
            h01Var.dismiss();
            cjd.c = null;
        }
    }

    @Override // ind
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

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                efVar.dismiss();
                hfd hfdVar = new hfd();
                hfdVar.r = !((Boolean) obj).booleanValue();
                ((pfd) obj2).presentFragment(hfdVar);
                break;
            case 1:
                ((l9d) obj2).run();
                ((h01) obj).dismiss();
                break;
            case 2:
                c cVar = (c) obj;
                j31 h = efVar.h(i, true, true);
                h.d();
                mfd mfdVar = new mfd((pfd) obj2, h, b2);
                c.V("disableBackupWithoutUpdatingPhrase");
                cVar.H0(new dd1((Object) cVar, (Object) new fe5(cVar, mfdVar, (byte) 2), true, false, (byte) 3));
                break;
            default:
                k31.r((Activity) obj2, Uri.parse((String) obj), true, false);
                break;
        }
    }
}
