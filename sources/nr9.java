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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nr9 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ nr9(int i, c61 c61Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, my0[] my0VarArr) {
        this.e = c61Var;
        this.f = my0VarArr;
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
    /* JADX WARN: Type inference failed for: r5v1, types: [bs9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [bs9] */
    /* JADX WARN: Type inference failed for: r5v3 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        File file;
        bs9 bs9Var;
        File file2;
        int i;
        switch (this.a) {
            case 0:
                ?? r5 = (bs9) this.e;
                vq9 vq9Var = (vq9) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                ?? r12 = this.c;
                int i2 = this.d;
                xr9 xr9Var = (xr9) this.n;
                r5.getClass();
                long nanoTime = System.nanoTime();
                try {
                    try {
                        vq9Var.g();
                        r5.m.b("preview output finalized: size=" + vq9Var.a.length() + ", replace=" + z + ", elapsedMs=" + bs9.f(nanoTime));
                        r5.g();
                        try {
                            if (z) {
                                synchronized (vq9Var) {
                                    try {
                                        i = vq9Var.t;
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
                                bs9Var = r5;
                            } else {
                                r12 = file3;
                                File file4 = vq9Var.a;
                                long j = r5.P;
                                if (j <= 0) {
                                    j = r5.J;
                                }
                                ExecutorService executorService = r5.k;
                                try {
                                    qr9 qr9Var = new qr9((bs9) r5, xr9Var, file4, j, true);
                                    bs9Var = r5;
                                    executorService.execute(qr9Var);
                                    file2 = r12;
                                } catch (Exception e) {
                                    e = e;
                                    r5 = r5;
                                    r5.i.post(new or9(r5, e, (byte) 0));
                                    if (r12 != 0) {
                                        g1f.c(r12);
                                    }
                                    if (z) {
                                        file = vq9Var.a;
                                        g1f.c(file);
                                        return;
                                    }
                                    return;
                                }
                            }
                            bs9Var.W = null;
                            if (file2 != null) {
                                g1f.c(file2);
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (r12 != 0) {
                            g1f.c(r12);
                        }
                        if (z) {
                            g1f.c(vq9Var.a);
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
                    file = vq9Var.a;
                    g1f.c(file);
                    return;
                }
                return;
            case 1:
                jaa jaaVar = (jaa) this.e;
                boolean z2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z3 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i3 = this.d;
                jaaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z3 ? 1 : 0, false, 0L, null, 0, !z3 && z2, (!z2 || message == null) ? 0 : message.id);
                jaaVar.getMessagesController().A5(z2 ? 1 : 0, message.dialog_id, arrayList2);
                jaaVar.getMediaDataController().x0(message.dialog_id);
                jaaVar.c0(i3);
                jaaVar.h0(i3, z3);
                return;
            default:
                c61 c61Var = (c61) this.e;
                my0[] my0VarArr = (my0[]) this.f;
                int i4 = this.d;
                boolean z4 = this.b;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.h;
                boolean z5 = this.c;
                TLObject tLObject = (TLObject) this.n;
                c61Var.setLoading(false);
                my0 my0Var = my0VarArr[0];
                if (my0Var != null) {
                    my0Var.dismiss();
                }
                e0b.v(i4, false).P();
                e S = LaunchActivity.S();
                if (S != null) {
                    d41.b0(S).V(Collections.singletonList(tLObject), nd6.M0(2131744622, null), hm.S2((!z4 || TextUtils.isEmpty(starsSubscription.title)) ? (!z5 || TextUtils.isEmpty(starsSubscription.title)) ? nd6.a0(null, null, 2131744621, nd6.u(starsSubscription.until_date, false)) : nd6.a0(null, null, 2131744624, nd6.u(starsSubscription.until_date, false), starsSubscription.title) : nd6.a0(null, null, 2131744625, nd6.u(starsSubscription.until_date, false), starsSubscription.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ nr9(bs9 bs9Var, vq9 vq9Var, boolean z, File file, boolean z2, int i, xr9 xr9Var) {
        this.e = bs9Var;
        this.f = vq9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = xr9Var;
    }

    public /* synthetic */ nr9(jaa jaaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = jaaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
