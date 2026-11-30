// default package

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import com.google.android.gms.vision.clearcut.VisionClearcutLogger;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jq implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public jq(qu6 qu6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = qu6Var;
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
                tq2 tq2Var = (tq2) this.d;
                int i2 = this.b;
                Object obj = ((s9) this.c).a;
                String str = (String) tq2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    w9 w9Var = (w9) tq2Var.e.get(str);
                    if (w9Var == null) {
                        tq2Var.g.remove(str);
                        tq2Var.f.put(str, obj);
                        return;
                    } else {
                        r9 r9Var = w9Var.a;
                        if (tq2Var.d.remove(str)) {
                            r9Var.k(obj);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                ((tq2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((xe2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                hl.d3(new vp6((Object) this, (Object) arrayList, (byte) 11));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((a77) arrayList2.get(i)).S0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    zc4.H(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                visionClearcutLogger = ((DynamiteClearcutLogger) this.d).zzc;
                visionClearcutLogger.zza(this.b, (ebe) this.c);
                return;
            default:
                wld wldVar = (wld) this.c;
                iy6 iy6Var = (iy6) this.d;
                int i3 = this.b;
                synchronized (wldVar.d) {
                    wldVar.U(iy6Var, i3);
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
