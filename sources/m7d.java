// default package

import android.app.Activity;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m7d implements OnSuccessListener, vd, rbd {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m7d(Object obj, Object obj2) {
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
        o7d.d = null;
        vy0 vy0Var = o7d.c;
        if (vy0Var != null) {
            vy0Var.dismiss();
            o7d.c = null;
        }
    }

    @Override // rbd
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
