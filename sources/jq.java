// default package

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import com.google.android.gms.vision.clearcut.VisionClearcutLogger;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jq implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public jq(ot6 ot6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = ot6Var;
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
                sq2 sq2Var = (sq2) this.d;
                int i2 = this.b;
                Object obj = ((wj6) this.c).b;
                String str = (String) sq2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    v9 v9Var = (v9) sq2Var.e.get(str);
                    if (v9Var == null) {
                        sq2Var.g.remove(str);
                        sq2Var.f.put(str, obj);
                        return;
                    } else {
                        r9 r9Var = v9Var.a;
                        if (sq2Var.d.remove(str)) {
                            r9Var.k(obj);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                ((sq2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((we2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                gl.d3(new ro6((Object) this, (Object) arrayList, (byte) 10));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((y57) arrayList2.get(i)).S0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    tc4.H(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                visionClearcutLogger = ((DynamiteClearcutLogger) this.d).zzc;
                visionClearcutLogger.zza(this.b, (k9e) this.c);
                return;
            default:
                ekd ekdVar = (ekd) this.c;
                hx6 hx6Var = (hx6) this.d;
                int i3 = this.b;
                synchronized (ekdVar.d) {
                    ekdVar.U(hx6Var, i3);
                }
                return;
        }
    }

    public /* synthetic */ jq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public /* synthetic */ jq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
