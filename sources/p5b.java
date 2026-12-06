// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class p5b implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ nvb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ p5b(g61 g61Var, int i, TL_stars.StarsSubscription starsSubscription, qy0[] qy0VarArr, long j, Activity activity, nvb nvbVar, boolean z, String str) {
        this.f = g61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = qy0VarArr;
        this.e = j;
        this.r = activity;
        this.d = nvbVar;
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
                g61 g61Var = (g61) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                qy0[] qy0VarArr = (qy0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!g61Var.R) {
                    int i = this.b;
                    x4b v = x4b.v(i, false);
                    long j = this.e;
                    a00 a00Var = new a00((Object) g61Var, (Object) starsSubscription, i, (Object) qy0VarArr, j, (byte) 12);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        a00Var.run();
                        break;
                    } else {
                        new q6b(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, a00Var, j).show();
                        break;
                    }
                }
                break;
            default:
                t7b t7bVar = (t7b) callback;
                k97 k97Var = (k97) obj3;
                gw1 gw1Var = (gw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!t7bVar.J1) {
                    long value = t7bVar.o1.getValue();
                    if ((t7bVar.H1 != null || (k97Var != null && gw1Var != null)) && t7bVar.N1 == null) {
                        int i2 = this.b;
                        if (!qh7.s1(i2).x2()) {
                            x4b v2 = x4b.v(i2, false);
                            af7 af7Var = new af7((Object) t7bVar, value, (Object) v2, (Object) k97Var, (Object) gw1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                nvb nvbVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new q6b(context, nvbVar, value, 5, chat == null ? "" : chat.title, af7Var, j2).show();
                                    break;
                                } else {
                                    new q6b(context, nvbVar, value, 17, ai3.r(i2, j2), af7Var, j2).show();
                                    break;
                                }
                            } else {
                                af7Var.run();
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

    public /* synthetic */ p5b(t7b t7bVar, k97 k97Var, gw1 gw1Var, int i, boolean z, Context context, nvb nvbVar, long j, TLRPC.Chat chat) {
        this.f = t7bVar;
        this.h = k97Var;
        this.n = gw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = nvbVar;
        this.e = j;
        this.s = chat;
    }
}
