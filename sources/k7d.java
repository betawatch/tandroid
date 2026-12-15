// default package

import android.app.Activity;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k7d implements OnSuccessListener, vd, pbd {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k7d(Object obj, Object obj2) {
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
        bg4.b("wear-auth: /token delivered to " + ((String) mo2Var.e));
        o61Var.setLoading(false);
        m7d.d = null;
        vy0 vy0Var = m7d.c;
        if (vy0Var != null) {
            vy0Var.dismiss();
            m7d.c = null;
        }
    }

    @Override // pbd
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
