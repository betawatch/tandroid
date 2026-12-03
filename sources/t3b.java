// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t3b implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ rtb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ t3b(a61 a61Var, int i, TL_stars.StarsSubscription starsSubscription, ky0[] ky0VarArr, long j, Activity activity, rtb rtbVar, boolean z, String str) {
        this.f = a61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = ky0VarArr;
        this.e = j;
        this.r = activity;
        this.d = rtbVar;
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
                a61 a61Var = (a61) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                ky0[] ky0VarArr = (ky0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!a61Var.R) {
                    int i = this.b;
                    b3b v = b3b.v(i, false);
                    long j = this.e;
                    uz uzVar = new uz((Object) a61Var, (Object) starsSubscription, i, (Object) ky0VarArr, j, (byte) 12);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        uzVar.run();
                        break;
                    } else {
                        new u4b(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, uzVar, j).show();
                        break;
                    }
                }
                break;
            default:
                v5b v5bVar = (v5b) callback;
                s87 s87Var = (s87) obj3;
                bw1 bw1Var = (bw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!v5bVar.J1) {
                    long value = v5bVar.o1.getValue();
                    if ((v5bVar.H1 != null || (s87Var != null && bw1Var != null)) && v5bVar.N1 == null) {
                        int i2 = this.b;
                        if (!yg7.s1(i2).w2()) {
                            b3b v2 = b3b.v(i2, false);
                            ge7 ge7Var = new ge7((Object) v5bVar, value, (Object) v2, (Object) s87Var, (Object) bw1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                rtb rtbVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new u4b(context, rtbVar, value, 5, chat == null ? "" : chat.title, ge7Var, j2).show();
                                    break;
                                } else {
                                    new u4b(context, rtbVar, value, 17, uh3.r(i2, j2), ge7Var, j2).show();
                                    break;
                                }
                            } else {
                                ge7Var.run();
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

    public /* synthetic */ t3b(v5b v5bVar, s87 s87Var, bw1 bw1Var, int i, boolean z, Context context, rtb rtbVar, long j, TLRPC.Chat chat) {
        this.f = v5bVar;
        this.h = s87Var;
        this.n = bw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = rtbVar;
        this.e = j;
        this.s = chat;
    }
}
