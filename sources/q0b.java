// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q0b implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kqb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ q0b(d51 d51Var, int i, TL_stars.StarsSubscription starsSubscription, nx0[] nx0VarArr, long j, Activity activity, kqb kqbVar, boolean z, String str) {
        this.f = d51Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = nx0VarArr;
        this.e = j;
        this.r = activity;
        this.d = kqbVar;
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
                d51 d51Var = (d51) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                nx0[] nx0VarArr = (nx0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!d51Var.R) {
                    int i = this.b;
                    wza v = wza.v(i, false);
                    long j = this.e;
                    vy vyVar = new vy((Object) d51Var, (Object) starsSubscription, i, (Object) nx0VarArr, j, (byte) 12);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        vyVar.run();
                        break;
                    } else {
                        new r1b(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, vyVar, j).show();
                        break;
                    }
                }
                break;
            default:
                s2b s2bVar = (s2b) callback;
                y57 y57Var = (y57) obj3;
                cv1 cv1Var = (cv1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!s2bVar.N1) {
                    long value = s2bVar.s1.getValue();
                    if ((s2bVar.L1 != null || (y57Var != null && cv1Var != null)) && s2bVar.R1 == null) {
                        int i2 = this.b;
                        if (!ce7.s1(i2).x2()) {
                            wza v2 = wza.v(i2, false);
                            lb7 lb7Var = new lb7((Object) s2bVar, value, (Object) v2, (Object) y57Var, (Object) cv1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                kqb kqbVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new r1b(context, kqbVar, value, 5, chat == null ? "" : chat.title, lb7Var, j2).show();
                                    break;
                                } else {
                                    new r1b(context, kqbVar, value, 17, fg3.r(i2, j2), lb7Var, j2).show();
                                    break;
                                }
                            } else {
                                lb7Var.run();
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

    public /* synthetic */ q0b(s2b s2bVar, y57 y57Var, cv1 cv1Var, int i, boolean z, Context context, kqb kqbVar, long j, TLRPC.Chat chat) {
        this.f = s2bVar;
        this.h = y57Var;
        this.n = cv1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = kqbVar;
        this.e = j;
        this.s = chat;
    }
}
