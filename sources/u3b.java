// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u3b implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ stb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ u3b(b61 b61Var, int i, TL_stars.StarsSubscription starsSubscription, ly0[] ly0VarArr, long j, Activity activity, stb stbVar, boolean z, String str) {
        this.f = b61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = ly0VarArr;
        this.e = j;
        this.r = activity;
        this.d = stbVar;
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
                    c3b v = c3b.v(i, false);
                    long j = this.e;
                    vz vzVar = new vz((Object) b61Var, (Object) starsSubscription, i, (Object) ly0VarArr, j, (byte) 12);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        vzVar.run();
                        break;
                    } else {
                        new v4b(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, vzVar, j).show();
                        break;
                    }
                }
                break;
            default:
                w5b w5bVar = (w5b) callback;
                u87 u87Var = (u87) obj3;
                cw1 cw1Var = (cw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!w5bVar.J1) {
                    long value = w5bVar.o1.getValue();
                    if ((w5bVar.H1 != null || (u87Var != null && cw1Var != null)) && w5bVar.N1 == null) {
                        int i2 = this.b;
                        if (!ah7.s1(i2).x2()) {
                            c3b v2 = c3b.v(i2, false);
                            ce7 ce7Var = new ce7((Object) w5bVar, value, (Object) v2, (Object) u87Var, (Object) cw1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                stb stbVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new v4b(context, stbVar, value, 5, chat == null ? "" : chat.title, ce7Var, j2).show();
                                    break;
                                } else {
                                    new v4b(context, stbVar, value, 17, vh3.r(i2, j2), ce7Var, j2).show();
                                    break;
                                }
                            } else {
                                ce7Var.run();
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

    public /* synthetic */ u3b(w5b w5bVar, u87 u87Var, cw1 cw1Var, int i, boolean z, Context context, stb stbVar, long j, TLRPC.Chat chat) {
        this.f = w5bVar;
        this.h = u87Var;
        this.n = cw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = stbVar;
        this.e = j;
        this.s = chat;
    }
}
