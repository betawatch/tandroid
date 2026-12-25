// default package

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import com.google.android.gms.vision.clearcut.VisionClearcutLogger;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ks implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public ks(i57 i57Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = i57Var;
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
                av2 av2Var = (av2) this.d;
                int i2 = this.b;
                Object obj = ((v9) this.c).a;
                String str = (String) av2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    z9 z9Var = (z9) av2Var.e.get(str);
                    if (z9Var == null) {
                        av2Var.g.remove(str);
                        av2Var.f.put(str, obj);
                        return;
                    } else {
                        u9 u9Var = z9Var.a;
                        if (av2Var.d.remove(str)) {
                            u9Var.q(obj);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                ((av2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((zi2) arrayList.get(i)).a.n(this.b);
                    i++;
                }
                cn.g3(new ht6((Object) this, (Object) arrayList, (byte) 24));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((qh7) arrayList2.get(i)).W0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    mk4.I(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                visionClearcutLogger = ((DynamiteClearcutLogger) this.d).zzc;
                visionClearcutLogger.zza(this.b, (ete) this.c);
                return;
            default:
                y3e y3eVar = (y3e) this.c;
                y87 y87Var = (y87) this.d;
                int i3 = this.b;
                synchronized (y3eVar.d) {
                    y3eVar.U(y87Var, i3);
                }
                return;
        }
    }

    public /* synthetic */ ks(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public /* synthetic */ ks(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
