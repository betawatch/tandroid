// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g6b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ewb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ g6b(l61 l61Var, int i, TL_stars.StarsSubscription starsSubscription, vy0[] vy0VarArr, long j, Activity activity, ewb ewbVar, boolean z, String str) {
        this.f = l61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = vy0VarArr;
        this.e = j;
        this.r = activity;
        this.d = ewbVar;
        this.c = z;
        this.s = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.s;
        boolean z = this.c;
        Object obj2 = this.n;
        Object obj3 = this.h;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                l61 l61Var = (l61) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                vy0[] vy0VarArr = (vy0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!l61Var.R) {
                    int i = this.b;
                    o5b v = o5b.v(i, false);
                    long j = this.e;
                    f00 f00Var = new f00((Object) l61Var, (Object) starsSubscription, i, (Object) vy0VarArr, j, (byte) 12);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        f00Var.run();
                        break;
                    } else {
                        new i7b(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, f00Var, j).show();
                        break;
                    }
                }
                break;
            default:
                k8b k8bVar = (k8b) callback;
                ca7 ca7Var = (ca7) obj3;
                hw1 hw1Var = (hw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!k8bVar.J1) {
                    long value = k8bVar.o1.getValue();
                    if ((k8bVar.H1 != null || (ca7Var != null && hw1Var != null)) && k8bVar.N1 == null) {
                        int i2 = this.b;
                        if (!li7.s1(i2).x2()) {
                            o5b v2 = o5b.v(i2, false);
                            tf7 tf7Var = new tf7((Object) k8bVar, value, (Object) v2, (Object) ca7Var, (Object) hw1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                ewb ewbVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new i7b(context, ewbVar, value, 5, chat == null ? "" : chat.title, tf7Var, j2).show();
                                    break;
                                } else {
                                    new i7b(context, ewbVar, value, 17, fi3.r(i2, j2), tf7Var, j2).show();
                                    break;
                                }
                            } else {
                                tf7Var.run();
                                break;
                            }
                        } else {
                            i5.b(i2);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ g6b(k8b k8bVar, ca7 ca7Var, hw1 hw1Var, int i, boolean z, Context context, ewb ewbVar, long j, TLRPC.Chat chat) {
        this.f = k8bVar;
        this.h = ca7Var;
        this.n = hw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = ewbVar;
        this.e = j;
        this.s = chat;
    }
}
