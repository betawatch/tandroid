// default package

import android.app.Activity;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o7d implements OnSuccessListener, vd, tbd {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o7d(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        v11.r((Activity) this.a, Uri.parse((String) this.b), true, false);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        mo2 mo2Var = (mo2) this.a;
        o61 o61Var = (o61) this.b;
        cg4.b("wear-auth: /token delivered to " + ((String) mo2Var.e));
        o61Var.setLoading(false);
        q7d.d = null;
        vy0 vy0Var = q7d.c;
        if (vy0Var != null) {
            vy0Var.dismiss();
            q7d.c = null;
        }
    }

    @Override // tbd
    public final Object run() {
        w wVar = (w) this.a;
        byte[] bArr = (byte[]) this.b;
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
