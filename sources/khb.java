// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class khb implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ krd d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ khb(z71 z71Var, int i, TL_stars.StarsSubscription starsSubscription, d01[] d01VarArr, long j, Activity activity, krd krdVar, boolean z, String str) {
        this.f = z71Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = d01VarArr;
        this.e = j;
        this.r = activity;
        this.d = krdVar;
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
                z71 z71Var = (z71) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                d01[] d01VarArr = (d01[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!z71Var.U) {
                    int i = this.b;
                    sgb v = sgb.v(i, false);
                    long j = this.e;
                    k10 k10Var = new k10((Object) z71Var, (Object) starsSubscription, i, (Object) d01VarArr, j, (byte) 11);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        k10Var.run();
                        break;
                    } else {
                        new lib(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, k10Var, j).show();
                        break;
                    }
                }
                break;
            default:
                njb njbVar = (njb) callback;
                vh7 vh7Var = (vh7) obj3;
                rx1 rx1Var = (rx1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!njbVar.M1) {
                    long value = njbVar.r1.getValue();
                    if ((njbVar.K1 != null || (vh7Var != null && rx1Var != null)) && njbVar.Q1 == null) {
                        int i2 = this.b;
                        if (!kq7.w1(i2).B2()) {
                            sgb v2 = sgb.v(i2, false);
                            un7 un7Var = new un7((Object) njbVar, value, (Object) v2, (Object) vh7Var, (Object) rx1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                krd krdVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new lib(context, krdVar, value, 5, chat == null ? "" : chat.title, un7Var, j2).show();
                                    break;
                                } else {
                                    new lib(context, krdVar, value, 17, dm3.r(i2, j2), un7Var, j2).show();
                                    break;
                                }
                            } else {
                                un7Var.run();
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

    public /* synthetic */ khb(njb njbVar, vh7 vh7Var, rx1 rx1Var, int i, boolean z, Context context, krd krdVar, long j, TLRPC.Chat chat) {
        this.f = njbVar;
        this.h = vh7Var;
        this.n = rx1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = krdVar;
        this.e = j;
        this.s = chat;
    }
}
