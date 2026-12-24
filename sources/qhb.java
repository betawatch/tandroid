// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qhb implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ h8c d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ qhb(f81 f81Var, int i, TL_stars.StarsSubscription starsSubscription, i01[] i01VarArr, long j, Activity activity, h8c h8cVar, boolean z, String str) {
        this.f = f81Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = i01VarArr;
        this.e = j;
        this.r = activity;
        this.d = h8cVar;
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
                f81 f81Var = (f81) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                i01[] i01VarArr = (i01[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!f81Var.U) {
                    int i = this.b;
                    ygb v = ygb.v(i, false);
                    long j = this.e;
                    m10 m10Var = new m10((Object) f81Var, (Object) starsSubscription, i, (Object) i01VarArr, j, (byte) 11);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        m10Var.run();
                        break;
                    } else {
                        new sib(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, m10Var, j).show();
                        break;
                    }
                }
                break;
            default:
                ujb ujbVar = (ujb) callback;
                fi7 fi7Var = (fi7) obj3;
                yx1 yx1Var = (yx1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!ujbVar.M1) {
                    long value = ujbVar.r1.getValue();
                    if ((ujbVar.K1 != null || (fi7Var != null && yx1Var != null)) && ujbVar.Q1 == null) {
                        int i2 = this.b;
                        if (!pq7.v1(i2).A2()) {
                            ygb v2 = ygb.v(i2, false);
                            sn7 sn7Var = new sn7((Object) ujbVar, value, (Object) v2, (Object) fi7Var, (Object) yx1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                h8c h8cVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new sib(context, h8cVar, value, 5, chat == null ? "" : chat.title, sn7Var, j2).show();
                                    break;
                                } else {
                                    new sib(context, h8cVar, value, 17, km3.r(i2, j2), sn7Var, j2).show();
                                    break;
                                }
                            } else {
                                sn7Var.run();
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

    public /* synthetic */ qhb(ujb ujbVar, fi7 fi7Var, yx1 yx1Var, int i, boolean z, Context context, h8c h8cVar, long j, TLRPC.Chat chat) {
        this.f = ujbVar;
        this.h = fi7Var;
        this.n = yx1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = h8cVar;
        this.e = j;
        this.s = chat;
    }
}
