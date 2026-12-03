// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

    public /* synthetic */ u3b(a61 a61Var, int i, TL_stars.StarsSubscription starsSubscription, ky0[] ky0VarArr, long j, Activity activity, stb stbVar, boolean z, String str) {
        this.f = a61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = ky0VarArr;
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
                a61 a61Var = (a61) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                ky0[] ky0VarArr = (ky0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!a61Var.R) {
                    int i = this.b;
                    c3b v = c3b.v(i, false);
                    long j = this.e;
                    uz uzVar = new uz((Object) a61Var, (Object) starsSubscription, i, (Object) ky0VarArr, j, (byte) 12);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        uzVar.run();
                        break;
                    } else {
                        new v4b(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, uzVar, j).show();
                        break;
                    }
                }
                break;
            default:
                w5b w5bVar = (w5b) callback;
                t87 t87Var = (t87) obj3;
                bw1 bw1Var = (bw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!w5bVar.J1) {
                    long value = w5bVar.o1.getValue();
                    if ((w5bVar.H1 != null || (t87Var != null && bw1Var != null)) && w5bVar.N1 == null) {
                        int i2 = this.b;
                        if (!zg7.s1(i2).w2()) {
                            c3b v2 = c3b.v(i2, false);
                            he7 he7Var = new he7((Object) w5bVar, value, (Object) v2, (Object) t87Var, (Object) bw1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                stb stbVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new v4b(context, stbVar, value, 5, chat == null ? "" : chat.title, he7Var, j2).show();
                                    break;
                                } else {
                                    new v4b(context, stbVar, value, 17, uh3.r(i2, j2), he7Var, j2).show();
                                    break;
                                }
                            } else {
                                he7Var.run();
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

    public /* synthetic */ u3b(w5b w5bVar, t87 t87Var, bw1 bw1Var, int i, boolean z, Context context, stb stbVar, long j, TLRPC.Chat chat) {
        this.f = w5bVar;
        this.h = t87Var;
        this.n = bw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = stbVar;
        this.e = j;
        this.s = chat;
    }
}
