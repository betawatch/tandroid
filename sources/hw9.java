// default package

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hw9 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ hw9(int i, l61 l61Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, vy0[] vy0VarArr) {
        this.e = l61Var;
        this.f = vy0VarArr;
        this.d = i;
        this.b = z;
        this.h = starsSubscription;
        this.c = z2;
        this.n = tLObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b9  */
    /* JADX WARN: Type inference failed for: r12v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v5 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        File file;
        ww9 ww9Var;
        File file2;
        int i;
        switch (this.a) {
            case 0:
                ww9 ww9Var2 = (ww9) this.e;
                pv9 pv9Var = (pv9) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                File file4 = this.c;
                int i2 = this.d;
                sw9 sw9Var = (sw9) this.n;
                ww9Var2.getClass();
                long nanoTime = System.nanoTime();
                try {
                    try {
                        pv9Var.g();
                        ww9Var2.m.b("preview output finalized: size=" + pv9Var.a.length() + ", replace=" + z + ", elapsedMs=" + ww9.f(nanoTime));
                        ww9Var2.g();
                        try {
                            if (z) {
                                synchronized (pv9Var) {
                                    try {
                                        i = pv9Var.t;
                                    } catch (Throwable th) {
                                        th = th;
                                        while (true) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        }
                                    }
                                }
                                ww9Var2.u(file3, i, ww9Var2.L, ww9Var2.M, file4, i2);
                                file2 = file3;
                                ww9Var = ww9Var2;
                            } else {
                                file4 = file3;
                                File file5 = pv9Var.a;
                                long j = ww9Var2.P;
                                if (j <= 0) {
                                    j = ww9Var2.J;
                                }
                                ExecutorService executorService = ww9Var2.k;
                                try {
                                    kw9 kw9Var = new kw9(ww9Var2, sw9Var, file5, j, true);
                                    ww9Var = ww9Var2;
                                    executorService.execute(kw9Var);
                                    file2 = file4;
                                } catch (Exception e) {
                                    e = e;
                                    ww9Var2 = ww9Var2;
                                    ww9Var2.i.post(new iw9(ww9Var2, e, (byte) 0));
                                    if (file4 != 0) {
                                        b7f.c(file4);
                                    }
                                    if (z) {
                                        file = pv9Var.a;
                                        b7f.c(file);
                                        return;
                                    }
                                    return;
                                }
                            }
                            ww9Var.W = null;
                            if (file2 != null) {
                                b7f.c(file2);
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (file4 != 0) {
                            b7f.c(file4);
                        }
                        if (z) {
                            b7f.c(pv9Var.a);
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    file4 = file3;
                } catch (Throwable th4) {
                    th = th4;
                    file4 = file3;
                    if (file4 != 0) {
                    }
                    if (z) {
                    }
                    throw th;
                }
                if (z) {
                    file = pv9Var.a;
                    b7f.c(file);
                    return;
                }
                return;
            case 1:
                ifa ifaVar = (ifa) this.e;
                boolean z2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z3 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i3 = this.d;
                ifaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z3 ? 1 : 0, false, 0L, null, 0, !z3 && z2, (!z2 || message == null) ? 0 : message.id);
                ifaVar.getMessagesController().A5(z2 ? 1 : 0, message.dialog_id, arrayList2);
                ifaVar.getMediaDataController().x0(message.dialog_id);
                ifaVar.c0(i3);
                ifaVar.h0(i3, z3);
                return;
            default:
                l61 l61Var = (l61) this.e;
                vy0[] vy0VarArr = (vy0[]) this.f;
                int i4 = this.d;
                boolean z4 = this.b;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.h;
                boolean z5 = this.c;
                TLObject tLObject = (TLObject) this.n;
                l61Var.setLoading(false);
                vy0 vy0Var = vy0VarArr[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                }
                o5b.v(i4, false).P();
                e S = LaunchActivity.S();
                if (S != null) {
                    m41.b0(S).V(Collections.singletonList(tLObject), jh6.M0(2131744573, null), am.V2((!z4 || TextUtils.isEmpty(starsSubscription.title)) ? (!z5 || TextUtils.isEmpty(starsSubscription.title)) ? jh6.a0(null, null, 2131744572, jh6.u(starsSubscription.until_date, false)) : jh6.a0(null, null, 2131744575, jh6.u(starsSubscription.until_date, false), starsSubscription.title) : jh6.a0(null, null, 2131744576, jh6.u(starsSubscription.until_date, false), starsSubscription.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ hw9(ww9 ww9Var, pv9 pv9Var, boolean z, File file, boolean z2, int i, sw9 sw9Var) {
        this.e = ww9Var;
        this.f = pv9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = sw9Var;
    }

    public /* synthetic */ hw9(ifa ifaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = ifaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
