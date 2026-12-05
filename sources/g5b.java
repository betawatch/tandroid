// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g5b implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ hvb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ g5b(b61 b61Var, int i, TL_stars.StarsSubscription starsSubscription, ly0[] ly0VarArr, long j, Activity activity, hvb hvbVar, boolean z, String str) {
        this.f = b61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = ly0VarArr;
        this.e = j;
        this.r = activity;
        this.d = hvbVar;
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
                b61 b61Var = (b61) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                ly0[] ly0VarArr = (ly0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!b61Var.R) {
                    int i = this.b;
                    o4b v = o4b.v(i, false);
                    long j = this.e;
                    vz vzVar = new vz((Object) b61Var, (Object) starsSubscription, i, (Object) ly0VarArr, j, (byte) 12);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        vzVar.run();
                        break;
                    } else {
                        new h6b(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, vzVar, j).show();
                        break;
                    }
                }
                break;
            default:
                k7b k7bVar = (k7b) callback;
                e97 e97Var = (e97) obj3;
                bw1 bw1Var = (bw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!k7bVar.J1) {
                    long value = k7bVar.o1.getValue();
                    if ((k7bVar.H1 != null || (e97Var != null && bw1Var != null)) && k7bVar.N1 == null) {
                        int i2 = this.b;
                        if (!kh7.s1(i2).x2()) {
                            o4b v2 = o4b.v(i2, false);
                            me7 me7Var = new me7((Object) k7bVar, value, (Object) v2, (Object) e97Var, (Object) bw1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                hvb hvbVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new h6b(context, hvbVar, value, 5, chat == null ? "" : chat.title, me7Var, j2).show();
                                    break;
                                } else {
                                    new h6b(context, hvbVar, value, 17, uh3.r(i2, j2), me7Var, j2).show();
                                    break;
                                }
                            } else {
                                me7Var.run();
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

    public /* synthetic */ g5b(k7b k7bVar, e97 e97Var, bw1 bw1Var, int i, boolean z, Context context, hvb hvbVar, long j, TLRPC.Chat chat) {
        this.f = k7bVar;
        this.h = e97Var;
        this.n = bw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = hvbVar;
        this.e = j;
        this.s = chat;
    }
}
