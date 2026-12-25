// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class rgb implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ z6c d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ rgb(d81 d81Var, int i, TL_stars.StarsSubscription starsSubscription, h01[] h01VarArr, long j, Activity activity, z6c z6cVar, boolean z, String str) {
        this.f = d81Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = h01VarArr;
        this.e = j;
        this.r = activity;
        this.d = z6cVar;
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
                d81 d81Var = (d81) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                h01[] h01VarArr = (h01[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!d81Var.U) {
                    int i = this.b;
                    zfb v = zfb.v(i, false);
                    long j = this.e;
                    m10 m10Var = new m10((Object) d81Var, (Object) starsSubscription, i, (Object) h01VarArr, j, (byte) 11);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        m10Var.run();
                        break;
                    } else {
                        new thb(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, m10Var, j).show();
                        break;
                    }
                }
                break;
            default:
                vib vibVar = (vib) callback;
                qh7 qh7Var = (qh7) obj3;
                wx1 wx1Var = (wx1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!vibVar.M1) {
                    long value = vibVar.r1.getValue();
                    if ((vibVar.K1 != null || (qh7Var != null && wx1Var != null)) && vibVar.Q1 == null) {
                        int i2 = this.b;
                        if (!cq7.w1(i2).B2()) {
                            zfb v2 = zfb.v(i2, false);
                            dn7 dn7Var = new dn7((Object) vibVar, value, (Object) v2, (Object) qh7Var, (Object) wx1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                z6c z6cVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new thb(context, z6cVar, value, 5, chat == null ? "" : chat.title, dn7Var, j2).show();
                                    break;
                                } else {
                                    new thb(context, z6cVar, value, 17, im3.r(i2, j2), dn7Var, j2).show();
                                    break;
                                }
                            } else {
                                dn7Var.run();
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

    public /* synthetic */ rgb(vib vibVar, qh7 qh7Var, wx1 wx1Var, int i, boolean z, Context context, z6c z6cVar, long j, TLRPC.Chat chat) {
        this.f = vibVar;
        this.h = qh7Var;
        this.n = wx1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = z6cVar;
        this.e = j;
        this.s = chat;
    }
}
