// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s7b implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ rxb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ s7b(o61 o61Var, int i, TL_stars.StarsSubscription starsSubscription, vy0[] vy0VarArr, long j, Activity activity, rxb rxbVar, boolean z, String str) {
        this.f = o61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = vy0VarArr;
        this.e = j;
        this.r = activity;
        this.d = rxbVar;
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
                o61 o61Var = (o61) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                vy0[] vy0VarArr = (vy0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!o61Var.R) {
                    int i = this.b;
                    a7b v = a7b.v(i, false);
                    long j = this.e;
                    g00 g00Var = new g00((Object) o61Var, (Object) starsSubscription, i, (Object) vy0VarArr, j, (byte) 11);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        g00Var.run();
                        break;
                    } else {
                        new v8b(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, g00Var, j).show();
                        break;
                    }
                }
                break;
            default:
                x9b x9bVar = (x9b) callback;
                xa7 xa7Var = (xa7) obj3;
                gw1 gw1Var = (gw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!x9bVar.J1) {
                    long value = x9bVar.o1.getValue();
                    if ((x9bVar.H1 != null || (xa7Var != null && gw1Var != null)) && x9bVar.N1 == null) {
                        int i2 = this.b;
                        if (!ij7.s1(i2).x2()) {
                            a7b v2 = a7b.v(i2, false);
                            qg7 qg7Var = new qg7((Object) x9bVar, value, (Object) v2, (Object) xa7Var, (Object) gw1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                rxb rxbVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new v8b(context, rxbVar, value, 5, chat == null ? "" : chat.title, qg7Var, j2).show();
                                    break;
                                } else {
                                    new v8b(context, rxbVar, value, 17, ri3.r(i2, j2), qg7Var, j2).show();
                                    break;
                                }
                            } else {
                                qg7Var.run();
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

    public /* synthetic */ s7b(x9b x9bVar, xa7 xa7Var, gw1 gw1Var, int i, boolean z, Context context, rxb rxbVar, long j, TLRPC.Chat chat) {
        this.f = x9bVar;
        this.h = xa7Var;
        this.n = gw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = rxbVar;
        this.e = j;
        this.s = chat;
    }
}
