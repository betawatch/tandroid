// default package

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import com.google.android.gms.vision.clearcut.VisionClearcutLogger;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class jr implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public jr(uz6 uz6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = uz6Var;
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
                ss2 ss2Var = (ss2) this.d;
                int i2 = this.b;
                Object obj = ((v9) this.c).a;
                String str = (String) ss2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    z9 z9Var = (z9) ss2Var.e.get(str);
                    if (z9Var == null) {
                        ss2Var.g.remove(str);
                        ss2Var.f.put(str, obj);
                        return;
                    } else {
                        u9 u9Var = z9Var.a;
                        if (ss2Var.d.remove(str)) {
                            u9Var.i(obj);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                ((ss2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((ug2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                bm.g3(new xo6((Object) this, (Object) arrayList, (byte) 16));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((fc7) arrayList2.get(i)).W0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    uf4.I(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                visionClearcutLogger = ((DynamiteClearcutLogger) this.d).zzc;
                visionClearcutLogger.zza(this.b, (ble) this.c);
                return;
            default:
                vvd vvdVar = (vvd) this.c;
                m37 m37Var = (m37) this.d;
                int i3 = this.b;
                synchronized (vvdVar.d) {
                    vvdVar.U(m37Var, i3);
                }
                return;
        }
    }

    public /* synthetic */ jr(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public /* synthetic */ jr(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
