// default package

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import com.google.android.gms.vision.clearcut.VisionClearcutLogger;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class is implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public is(c57 c57Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = c57Var;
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
                tu2 tu2Var = (tu2) this.d;
                int i2 = this.b;
                Object obj = ((v9) this.c).a;
                String str = (String) tu2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    z9 z9Var = (z9) tu2Var.e.get(str);
                    if (z9Var == null) {
                        tu2Var.g.remove(str);
                        tu2Var.f.put(str, obj);
                        return;
                    } else {
                        u9 u9Var = z9Var.a;
                        if (tu2Var.d.remove(str)) {
                            u9Var.j(obj);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                ((tu2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((ri2) arrayList.get(i)).a.n(this.b);
                    i++;
                }
                an.h3(new bt6((Object) this, (Object) arrayList, (byte) 24));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((hh7) arrayList2.get(i)).W0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    gk4.I(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                visionClearcutLogger = ((DynamiteClearcutLogger) this.d).zzc;
                visionClearcutLogger.zza(this.b, (ecg) this.c);
                return;
            default:
                zmf zmfVar = (zmf) this.c;
                r87 r87Var = (r87) this.d;
                int i3 = this.b;
                synchronized (zmfVar.d) {
                    zmfVar.U(r87Var, i3);
                }
                return;
        }
    }

    public /* synthetic */ is(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public /* synthetic */ is(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
