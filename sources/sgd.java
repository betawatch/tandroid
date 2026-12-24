// default package

import android.app.Activity;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sgd implements we, OnSuccessListener, qod {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sgd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        rq2 rq2Var = (rq2) this.b;
        f81 f81Var = (f81) this.c;
        tk4.b("wear-auth: /token delivered to " + ((String) rq2Var.e));
        f81Var.setLoading(false);
        lkd.d = null;
        i01 i01Var = lkd.c;
        if (i01Var != null) {
            i01Var.dismiss();
            lkd.c = null;
        }
    }

    @Override // qod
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
                ((a9d) obj2).run();
                ((i01) obj).dismiss();
                break;
            case 1:
                c cVar = (c) obj;
                l31 h = efVar.h(i, true, true);
                h.d();
                tgd tgdVar = new tgd((wgd) obj2, h, b2);
                c.V("disableBackupWithoutUpdatingPhrase");
                cVar.H0(new fd1((Object) cVar, (Object) new je5(cVar, tgdVar, (byte) 2), true, false, (byte) 3));
                break;
            default:
                m31.r((Activity) obj2, Uri.parse((String) obj), true, false);
                break;
        }
    }
}
