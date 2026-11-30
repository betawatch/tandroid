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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ms9 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ms9(int i, d51 d51Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, nx0[] nx0VarArr) {
        this.e = d51Var;
        this.f = nx0VarArr;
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
    /* JADX WARN: Type inference failed for: r5v1, types: [at9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [at9] */
    /* JADX WARN: Type inference failed for: r5v3 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        File file;
        at9 at9Var;
        File file2;
        int i;
        switch (this.a) {
            case 0:
                ?? r5 = (at9) this.e;
                tr9 tr9Var = (tr9) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                ?? r12 = this.c;
                int i2 = this.d;
                ws9 ws9Var = (ws9) this.n;
                r5.getClass();
                long nanoTime = System.nanoTime();
                try {
                    try {
                        tr9Var.g();
                        r5.m.b("preview output finalized: size=" + tr9Var.a.length() + ", replace=" + z + ", elapsedMs=" + at9.f(nanoTime));
                        r5.g();
                        try {
                            if (z) {
                                synchronized (tr9Var) {
                                    try {
                                        i = tr9Var.t;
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
                                at9Var = r5;
                            } else {
                                r12 = file3;
                                File file4 = tr9Var.a;
                                long j = r5.P;
                                if (j <= 0) {
                                    j = r5.J;
                                }
                                ExecutorService executorService = r5.k;
                                try {
                                    ps9 ps9Var = new ps9((at9) r5, ws9Var, file4, j, true);
                                    at9Var = r5;
                                    executorService.execute(ps9Var);
                                    file2 = r12;
                                } catch (Exception e) {
                                    e = e;
                                    r5 = r5;
                                    r5.i.post(new ns9(r5, e, (byte) 0));
                                    if (r12 != 0) {
                                        q2f.c(r12);
                                    }
                                    if (z) {
                                        file = tr9Var.a;
                                        q2f.c(file);
                                        return;
                                    }
                                    return;
                                }
                            }
                            at9Var.W = null;
                            if (file2 != null) {
                                q2f.c(file2);
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (r12 != 0) {
                            q2f.c(r12);
                        }
                        if (z) {
                            q2f.c(tr9Var.a);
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
                    file = tr9Var.a;
                    q2f.c(file);
                    return;
                }
                return;
            case 1:
                kba kbaVar = (kba) this.e;
                boolean z2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z3 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i3 = this.d;
                kbaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z3 ? 1 : 0, false, 0L, null, 0, !z3 && z2, (!z2 || message == null) ? 0 : message.id);
                kbaVar.getMessagesController().z5(z2 ? 1 : 0, message.dialog_id, arrayList2);
                kbaVar.getMediaDataController().x0(message.dialog_id);
                kbaVar.c0(i3);
                kbaVar.h0(i3, z3);
                return;
            default:
                d51 d51Var = (d51) this.e;
                nx0[] nx0VarArr = (nx0[]) this.f;
                int i4 = this.d;
                boolean z4 = this.b;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.h;
                boolean z5 = this.c;
                TLObject tLObject = (TLObject) this.n;
                d51Var.setLoading(false);
                nx0 nx0Var = nx0VarArr[0];
                if (nx0Var != null) {
                    nx0Var.dismiss();
                }
                e1b.v(i4, false).P();
                e S = LaunchActivity.S();
                if (S != null) {
                    e31.b0(S).V(Collections.singletonList(tLObject), xd6.M0(2131744646, null), hl.T2((!z4 || TextUtils.isEmpty(starsSubscription.title)) ? (!z5 || TextUtils.isEmpty(starsSubscription.title)) ? xd6.a0(null, null, 2131744645, xd6.u(starsSubscription.until_date, false)) : xd6.a0(null, null, 2131744648, xd6.u(starsSubscription.until_date, false), starsSubscription.title) : xd6.a0(null, null, 2131744649, xd6.u(starsSubscription.until_date, false), starsSubscription.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ms9(at9 at9Var, tr9 tr9Var, boolean z, File file, boolean z2, int i, ws9 ws9Var) {
        this.e = at9Var;
        this.f = tr9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = ws9Var;
    }

    public /* synthetic */ ms9(kba kbaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = kbaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
