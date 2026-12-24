// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s9b implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ k0c d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ s9b(l61 l61Var, int i, TL_stars.StarsSubscription starsSubscription, ry0[] ry0VarArr, long j, Activity activity, k0c k0cVar, boolean z, String str) {
        this.f = l61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = ry0VarArr;
        this.e = j;
        this.r = activity;
        this.d = k0cVar;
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
                ry0[] ry0VarArr = (ry0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!l61Var.R) {
                    int i = this.b;
                    a9b v = a9b.v(i, false);
                    long j = this.e;
                    h00 h00Var = new h00((Object) l61Var, (Object) starsSubscription, i, (Object) ry0VarArr, j, (byte) 11);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        h00Var.run();
                        break;
                    } else {
                        new uab(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, h00Var, j).show();
                        break;
                    }
                }
                break;
            default:
                wbb wbbVar = (wbb) callback;
                fc7 fc7Var = (fc7) obj3;
                zv1 zv1Var = (zv1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!wbbVar.J1) {
                    long value = wbbVar.o1.getValue();
                    if ((wbbVar.H1 != null || (fc7Var != null && zv1Var != null)) && wbbVar.N1 == null) {
                        int i2 = this.b;
                        if (!pk7.u1(i2).y2()) {
                            a9b v2 = a9b.v(i2, false);
                            rh7 rh7Var = new rh7((Object) wbbVar, value, (Object) v2, (Object) fc7Var, (Object) zv1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                k0c k0cVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new uab(context, k0cVar, value, 5, chat == null ? "" : chat.title, rh7Var, j2).show();
                                    break;
                                } else {
                                    new uab(context, k0cVar, value, 17, qi3.r(i2, j2), rh7Var, j2).show();
                                    break;
                                }
                            } else {
                                rh7Var.run();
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

    public /* synthetic */ s9b(wbb wbbVar, fc7 fc7Var, zv1 zv1Var, int i, boolean z, Context context, k0c k0cVar, long j, TLRPC.Chat chat) {
        this.f = wbbVar;
        this.h = fc7Var;
        this.n = zv1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = k0cVar;
        this.e = j;
        this.s = chat;
    }
}
