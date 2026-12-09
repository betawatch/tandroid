// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k6b implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ iwb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ k6b(l61 l61Var, int i, TL_stars.StarsSubscription starsSubscription, vy0[] vy0VarArr, long j, Activity activity, iwb iwbVar, boolean z, String str) {
        this.f = l61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = vy0VarArr;
        this.e = j;
        this.r = activity;
        this.d = iwbVar;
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
                    s5b v = s5b.v(i, false);
                    long j = this.e;
                    g00 g00Var = new g00((Object) l61Var, (Object) starsSubscription, i, (Object) vy0VarArr, j, (byte) 12);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        g00Var.run();
                        break;
                    } else {
                        new m7b(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, g00Var, j).show();
                        break;
                    }
                }
                break;
            default:
                p8b p8bVar = (p8b) callback;
                pa7 pa7Var = (pa7) obj3;
                kw1 kw1Var = (kw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!p8bVar.J1) {
                    long value = p8bVar.o1.getValue();
                    if ((p8bVar.H1 != null || (pa7Var != null && kw1Var != null)) && p8bVar.N1 == null) {
                        int i2 = this.b;
                        if (!xi7.s1(i2).x2()) {
                            s5b v2 = s5b.v(i2, false);
                            gg7 gg7Var = new gg7((Object) p8bVar, value, (Object) v2, (Object) pa7Var, (Object) kw1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                iwb iwbVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new m7b(context, iwbVar, value, 5, chat == null ? "" : chat.title, gg7Var, j2).show();
                                    break;
                                } else {
                                    new m7b(context, iwbVar, value, 17, gi3.r(i2, j2), gg7Var, j2).show();
                                    break;
                                }
                            } else {
                                gg7Var.run();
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

    public /* synthetic */ k6b(p8b p8bVar, pa7 pa7Var, kw1 kw1Var, int i, boolean z, Context context, iwb iwbVar, long j, TLRPC.Chat chat) {
        this.f = p8bVar;
        this.h = pa7Var;
        this.n = kw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = iwbVar;
        this.e = j;
        this.s = chat;
    }
}
