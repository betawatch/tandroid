// default package

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ttf implements te, OnSuccessListener, n9g {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ttf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ll2 ll2Var = (ll2) this.b;
        e61 e61Var = (e61) this.c;
        xc4.b("wear-auth: /token delivered to " + ((String) ll2Var.e));
        e61Var.setLoading(false);
        o5g.d = null;
        ny0 ny0Var = o5g.c;
        if (ny0Var != null) {
            ny0Var.dismiss();
            o5g.c = null;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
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
                bfVar.dismiss();
                y1g y1gVar = new y1g();
                y1gVar.r = !((Boolean) obj).booleanValue();
                ((f2g) obj2).presentFragment(y1gVar);
                break;
            case 2:
                ((nsf) obj2).run();
                ((ny0) obj).dismiss();
                break;
            case 3:
                c cVar = (c) obj;
                o11 h = bfVar.h(i, true, true);
                h.d();
                c2g c2gVar = new c2g((f2g) obj2, h, b2);
                c.V("disableBackupWithoutUpdatingPhrase");
                cVar.H0(new xa1((Object) cVar, (Object) new m55(cVar, c2gVar, (byte) 1), true, false, (byte) 3));
                break;
            default:
                i4h.r((Activity) obj2, Uri.parse((String) obj), true, false);
                break;
        }
    }

    @Override // n9g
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
