// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lgb implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ bqd d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ lgb(y71 y71Var, int i, TL_stars.StarsSubscription starsSubscription, d01[] d01VarArr, long j, Activity activity, bqd bqdVar, boolean z, String str) {
        this.f = y71Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = d01VarArr;
        this.e = j;
        this.r = activity;
        this.d = bqdVar;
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
                y71 y71Var = (y71) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                d01[] d01VarArr = (d01[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!y71Var.U) {
                    int i = this.b;
                    tfb v = tfb.v(i, false);
                    long j = this.e;
                    k10 k10Var = new k10((Object) y71Var, (Object) starsSubscription, i, (Object) d01VarArr, j, (byte) 11);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        k10Var.run();
                        break;
                    } else {
                        new mhb(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, k10Var, j).show();
                        break;
                    }
                }
                break;
            default:
                oib oibVar = (oib) callback;
                hh7 hh7Var = (hh7) obj3;
                qx1 qx1Var = (qx1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!oibVar.M1) {
                    long value = oibVar.r1.getValue();
                    if ((oibVar.K1 != null || (hh7Var != null && qx1Var != null)) && oibVar.Q1 == null) {
                        int i2 = this.b;
                        if (!wp7.w1(i2).B2()) {
                            tfb v2 = tfb.v(i2, false);
                            fn7 fn7Var = new fn7((Object) oibVar, value, (Object) v2, (Object) hh7Var, (Object) qx1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                bqd bqdVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new mhb(context, bqdVar, value, 5, chat == null ? "" : chat.title, fn7Var, j2).show();
                                    break;
                                } else {
                                    new mhb(context, bqdVar, value, 17, cm3.r(i2, j2), fn7Var, j2).show();
                                    break;
                                }
                            } else {
                                fn7Var.run();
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

    public /* synthetic */ lgb(oib oibVar, hh7 hh7Var, qx1 qx1Var, int i, boolean z, Context context, bqd bqdVar, long j, TLRPC.Chat chat) {
        this.f = oibVar;
        this.h = hh7Var;
        this.n = qx1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = bqdVar;
        this.e = j;
        this.s = chat;
    }
}
