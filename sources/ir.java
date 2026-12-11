// default package

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import com.google.android.gms.vision.clearcut.VisionClearcutLogger;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ir implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public ir(rx6 rx6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = rx6Var;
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
                is2 is2Var = (is2) this.d;
                int i2 = this.b;
                Object obj = ((u9) this.c).a;
                String str = (String) is2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    y9 y9Var = (y9) is2Var.e.get(str);
                    if (y9Var == null) {
                        is2Var.g.remove(str);
                        is2Var.f.put(str, obj);
                        return;
                    } else {
                        t9 t9Var = y9Var.a;
                        if (is2Var.d.remove(str)) {
                            t9Var.n(obj);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                ((is2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((lg2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                am.f3(new jn6((Object) this, (Object) arrayList, (byte) 15));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((ca7) arrayList2.get(i)).T0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    gf4.H(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                visionClearcutLogger = ((DynamiteClearcutLogger) this.d).zzc;
                visionClearcutLogger.zza(this.b, (mfe) this.c);
                return;
            default:
                gqd gqdVar = (gqd) this.c;
                j17 j17Var = (j17) this.d;
                int i3 = this.b;
                synchronized (gqdVar.d) {
                    gqdVar.U(j17Var, i3);
                }
                return;
        }
    }

    public /* synthetic */ ir(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public /* synthetic */ ir(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
