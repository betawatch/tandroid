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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class fu9 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ fu9(int i, a61 a61Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, ky0[] ky0VarArr) {
        this.e = a61Var;
        this.f = ky0VarArr;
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
    /* JADX WARN: Type inference failed for: r12v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, tu9] */
    /* JADX WARN: Type inference failed for: r5v2, types: [tu9] */
    /* JADX WARN: Type inference failed for: r5v3 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        File file;
        tu9 tu9Var;
        File file2;
        int i;
        switch (this.a) {
            case 0:
                ?? r5 = (tu9) this.e;
                nt9 nt9Var = (nt9) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                ?? r12 = this.c;
                int i2 = this.d;
                pu9 pu9Var = (pu9) this.n;
                r5.getClass();
                long nanoTime = System.nanoTime();
                try {
                    try {
                        nt9Var.g();
                        r5.m.b("preview output finalized: size=" + nt9Var.a.length() + ", replace=" + z + ", elapsedMs=" + tu9.f(nanoTime));
                        r5.g();
                        try {
                            if (z) {
                                synchronized (nt9Var) {
                                    try {
                                        i = nt9Var.t;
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
                                r5.u(file3, i, r5.L, r5.M, r12, i2);
                                file2 = file3;
                                tu9Var = r5;
                            } else {
                                r12 = file3;
                                File file4 = nt9Var.a;
                                long j = r5.P;
                                if (j <= 0) {
                                    j = r5.J;
                                }
                                ExecutorService executorService = r5.k;
                                try {
                                    iu9 iu9Var = new iu9((tu9) r5, pu9Var, file4, j, true);
                                    tu9Var = r5;
                                    executorService.execute(iu9Var);
                                    file2 = r12;
                                } catch (Exception e) {
                                    e = e;
                                    r5 = r5;
                                    r5.i.post(new gu9(r5, e, (byte) 0));
                                    if (r12 != 0) {
                                        s4f.c(r12);
                                    }
                                    if (z) {
                                        file = nt9Var.a;
                                        s4f.c(file);
                                        return;
                                    }
                                    return;
                                }
                            }
                            tu9Var.W = null;
                            if (file2 != null) {
                                s4f.c(file2);
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (r12 != 0) {
                            s4f.c(r12);
                        }
                        if (z) {
                            s4f.c(nt9Var.a);
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    r12 = file3;
                } catch (Throwable th4) {
                    th = th4;
                    r12 = file3;
                    if (r12 != 0) {
                    }
                    if (z) {
                    }
                    throw th;
                }
                if (z) {
                    file = nt9Var.a;
                    s4f.c(file);
                    return;
                }
                return;
            case 1:
                dda ddaVar = (dda) this.e;
                boolean z2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z3 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i3 = this.d;
                ddaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z3 ? 1 : 0, false, 0L, null, 0, !z3 && z2, (!z2 || message == null) ? 0 : message.id);
                ddaVar.getMessagesController().y5(z2 ? 1 : 0, message.dialog_id, arrayList2);
                ddaVar.getMediaDataController().x0(message.dialog_id);
                ddaVar.c0(i3);
                ddaVar.h0(i3, z3);
                return;
            default:
                a61 a61Var = (a61) this.e;
                ky0[] ky0VarArr = (ky0[]) this.f;
                int i4 = this.d;
                boolean z4 = this.b;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.h;
                boolean z5 = this.c;
                TLObject tLObject = (TLObject) this.n;
                a61Var.setLoading(false);
                ky0 ky0Var = ky0VarArr[0];
                if (ky0Var != null) {
                    ky0Var.dismiss();
                }
                c3b.v(i4, false).P();
                e S = LaunchActivity.S();
                if (S != null) {
                    b41.b0(S).V(Collections.singletonList(tLObject), pf6.M0(2131744640, null), ol.T2((!z4 || TextUtils.isEmpty(starsSubscription.title)) ? (!z5 || TextUtils.isEmpty(starsSubscription.title)) ? pf6.a0(null, null, 2131744639, pf6.u(starsSubscription.until_date, false)) : pf6.a0(null, null, 2131744642, pf6.u(starsSubscription.until_date, false), starsSubscription.title) : pf6.a0(null, null, 2131744643, pf6.u(starsSubscription.until_date, false), starsSubscription.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ fu9(tu9 tu9Var, nt9 nt9Var, boolean z, File file, boolean z2, int i, pu9 pu9Var) {
        this.e = tu9Var;
        this.f = nt9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = pu9Var;
    }

    public /* synthetic */ fu9(dda ddaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = ddaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
