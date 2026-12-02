// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b3b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ atb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ b3b(o51 o51Var, int i, TL_stars.StarsSubscription starsSubscription, yx0[] yx0VarArr, long j, Activity activity, atb atbVar, boolean z, String str) {
        this.f = o51Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = yx0VarArr;
        this.e = j;
        this.r = activity;
        this.d = atbVar;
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
                o51 o51Var = (o51) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                yx0[] yx0VarArr = (yx0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!o51Var.R) {
                    int i = this.b;
                    j2b v = j2b.v(i, false);
                    long j = this.e;
                    hz hzVar = new hz((Object) o51Var, (Object) starsSubscription, i, (Object) yx0VarArr, j, (byte) 12);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        hzVar.run();
                        break;
                    } else {
                        new c4b(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, hzVar, j).show();
                        break;
                    }
                }
                break;
            default:
                d5b d5bVar = (d5b) callback;
                z77 z77Var = (z77) obj3;
                ov1 ov1Var = (ov1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!d5bVar.J1) {
                    long value = d5bVar.o1.getValue();
                    if ((d5bVar.H1 != null || (z77Var != null && ov1Var != null)) && d5bVar.N1 == null) {
                        int i2 = this.b;
                        if (!fg7.s1(i2).x2()) {
                            j2b v2 = j2b.v(i2, false);
                            od7 od7Var = new od7((Object) d5bVar, value, (Object) v2, (Object) z77Var, (Object) ov1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                atb atbVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new c4b(context, atbVar, value, 5, chat == null ? "" : chat.title, od7Var, j2).show();
                                    break;
                                } else {
                                    new c4b(context, atbVar, value, 17, bh3.r(i2, j2), od7Var, j2).show();
                                    break;
                                }
                            } else {
                                od7Var.run();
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

    public /* synthetic */ b3b(d5b d5bVar, z77 z77Var, ov1 ov1Var, int i, boolean z, Context context, atb atbVar, long j, TLRPC.Chat chat) {
        this.f = d5bVar;
        this.h = z77Var;
        this.n = ov1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = atbVar;
        this.e = j;
        this.s = chat;
    }
}
