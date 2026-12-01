// default package

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import com.google.android.gms.vision.clearcut.VisionClearcutLogger;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class iq implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public iq(nv6 nv6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = nv6Var;
        this.c = arrayList;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VisionClearcutLogger visionClearcutLogger;
        int i = 0;
        switch (this.a) {
            case 0:
                ((TextView) this.c).setTypeface((Typeface) this.d, this.b);
                return;
            case 1:
                mr2 mr2Var = (mr2) this.d;
                int i2 = this.b;
                Object obj = ((xl6) this.c).b;
                String str = (String) mr2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    v9 v9Var = (v9) mr2Var.e.get(str);
                    if (v9Var == null) {
                        mr2Var.g.remove(str);
                        mr2Var.f.put(str, obj);
                        return;
                    } else {
                        r9 r9Var = v9Var.a;
                        if (mr2Var.d.remove(str)) {
                            r9Var.k(obj);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                ((mr2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((qf2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                gl.d3(new sq6((Object) this, (Object) arrayList, (byte) 10));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((z77) arrayList2.get(i)).S0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    ud4.H(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                visionClearcutLogger = ((DynamiteClearcutLogger) this.d).zzc;
                visionClearcutLogger.zza(this.b, (hce) this.c);
                return;
            default:
                bnd bndVar = (bnd) this.c;
                gz6 gz6Var = (gz6) this.d;
                int i3 = this.b;
                synchronized (bndVar.d) {
                    bndVar.U(gz6Var, i3);
                }
                return;
        }
    }

    public /* synthetic */ iq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public /* synthetic */ iq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
