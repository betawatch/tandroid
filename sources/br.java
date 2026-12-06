// default package

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import com.google.android.gms.vision.clearcut.VisionClearcutLogger;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class br implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public br(yw6 yw6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = yw6Var;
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
                es2 es2Var = (es2) this.d;
                int i2 = this.b;
                Object obj = ((u9) this.c).a;
                String str = (String) es2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    y9 y9Var = (y9) es2Var.e.get(str);
                    if (y9Var == null) {
                        es2Var.g.remove(str);
                        es2Var.f.put(str, obj);
                        return;
                    } else {
                        t9 t9Var = y9Var.a;
                        if (es2Var.d.remove(str)) {
                            t9Var.j(obj);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                ((es2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((ig2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                ul.e3(new qq6((Object) this, (Object) arrayList, (byte) 12));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((k97) arrayList2.get(i)).T0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    df4.H(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                visionClearcutLogger = ((DynamiteClearcutLogger) this.d).zzc;
                visionClearcutLogger.zza(this.b, (afe) this.c);
                return;
            default:
                upd updVar = (upd) this.c;
                r07 r07Var = (r07) this.d;
                int i3 = this.b;
                synchronized (updVar.d) {
                    updVar.U(r07Var, i3);
                }
                return;
        }
    }

    public /* synthetic */ br(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public /* synthetic */ br(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
