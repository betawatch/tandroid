// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sfb implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ f6c d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ sfb(f71 f71Var, int i, TL_stars.StarsSubscription starsSubscription, jz0[] jz0VarArr, long j, Activity activity, f6c f6cVar, boolean z, String str) {
        this.f = f71Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = jz0VarArr;
        this.e = j;
        this.r = activity;
        this.d = f6cVar;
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
                f71 f71Var = (f71) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                jz0[] jz0VarArr = (jz0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!f71Var.U) {
                    int i = this.b;
                    afb v = afb.v(i, false);
                    long j = this.e;
                    m00 m00Var = new m00((Object) f71Var, (Object) starsSubscription, i, (Object) jz0VarArr, j, (byte) 11);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        m00Var.run();
                        break;
                    } else {
                        new ugb(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, m00Var, j).show();
                        break;
                    }
                }
                break;
            default:
                whb whbVar = (whb) callback;
                ug7 ug7Var = (ug7) obj3;
                zw1 zw1Var = (zw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!whbVar.M1) {
                    long value = whbVar.r1.getValue();
                    if ((whbVar.K1 != null || (ug7Var != null && zw1Var != null)) && whbVar.Q1 == null) {
                        int i2 = this.b;
                        if (!ep7.s1(i2).x2()) {
                            afb v2 = afb.v(i2, false);
                            lm7 lm7Var = new lm7((Object) whbVar, value, (Object) v2, (Object) ug7Var, (Object) zw1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                f6c f6cVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new ugb(context, f6cVar, value, 5, chat == null ? "" : chat.title, lm7Var, j2).show();
                                    break;
                                } else {
                                    new ugb(context, f6cVar, value, 17, gl3.r(i2, j2), lm7Var, j2).show();
                                    break;
                                }
                            } else {
                                lm7Var.run();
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

    public /* synthetic */ sfb(whb whbVar, ug7 ug7Var, zw1 zw1Var, int i, boolean z, Context context, f6c f6cVar, long j, TLRPC.Chat chat) {
        this.f = whbVar;
        this.h = ug7Var;
        this.n = zw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = f6cVar;
        this.e = j;
        this.s = chat;
    }
}
