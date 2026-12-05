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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kv9 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ kv9(int i, b61 b61Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, ly0[] ly0VarArr) {
        this.e = b61Var;
        this.f = ly0VarArr;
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
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, yv9] */
    /* JADX WARN: Type inference failed for: r5v2, types: [yv9] */
    /* JADX WARN: Type inference failed for: r5v3 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        File file;
        yv9 yv9Var;
        File file2;
        int i;
        switch (this.a) {
            case 0:
                ?? r5 = (yv9) this.e;
                su9 su9Var = (su9) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                ?? r12 = this.c;
                int i2 = this.d;
                uv9 uv9Var = (uv9) this.n;
                r5.getClass();
                long nanoTime = System.nanoTime();
                try {
                    try {
                        su9Var.g();
                        r5.m.b("preview output finalized: size=" + su9Var.a.length() + ", replace=" + z + ", elapsedMs=" + yv9.f(nanoTime));
                        r5.g();
                        try {
                            if (z) {
                                synchronized (su9Var) {
                                    try {
                                        i = su9Var.t;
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
                                yv9Var = r5;
                            } else {
                                r12 = file3;
                                File file4 = su9Var.a;
                                long j = r5.P;
                                if (j <= 0) {
                                    j = r5.J;
                                }
                                ExecutorService executorService = r5.k;
                                try {
                                    nv9 nv9Var = new nv9((yv9) r5, uv9Var, file4, j, true);
                                    yv9Var = r5;
                                    executorService.execute(nv9Var);
                                    file2 = r12;
                                } catch (Exception e) {
                                    e = e;
                                    r5 = r5;
                                    r5.i.post(new lv9(r5, e, (byte) 0));
                                    if (r12 != 0) {
                                        l6f.c(r12);
                                    }
                                    if (z) {
                                        file = su9Var.a;
                                        l6f.c(file);
                                        return;
                                    }
                                    return;
                                }
                            }
                            yv9Var.W = null;
                            if (file2 != null) {
                                l6f.c(file2);
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (r12 != 0) {
                            l6f.c(r12);
                        }
                        if (z) {
                            l6f.c(su9Var.a);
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
                    file = su9Var.a;
                    l6f.c(file);
                    return;
                }
                return;
            case 1:
                kea keaVar = (kea) this.e;
                boolean z2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z3 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i3 = this.d;
                keaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z3 ? 1 : 0, false, 0L, null, 0, !z3 && z2, (!z2 || message == null) ? 0 : message.id);
                keaVar.getMessagesController().A5(z2 ? 1 : 0, message.dialog_id, arrayList2);
                keaVar.getMediaDataController().x0(message.dialog_id);
                keaVar.c0(i3);
                keaVar.h0(i3, z3);
                return;
            default:
                b61 b61Var = (b61) this.e;
                ly0[] ly0VarArr = (ly0[]) this.f;
                int i4 = this.d;
                boolean z4 = this.b;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.h;
                boolean z5 = this.c;
                TLObject tLObject = (TLObject) this.n;
                b61Var.setLoading(false);
                ly0 ly0Var = ly0VarArr[0];
                if (ly0Var != null) {
                    ly0Var.dismiss();
                }
                o4b.v(i4, false).P();
                e S = LaunchActivity.S();
                if (S != null) {
                    c41.b0(S).V(Collections.singletonList(tLObject), ag6.M0(2131744595, null), pl.U2((!z4 || TextUtils.isEmpty(starsSubscription.title)) ? (!z5 || TextUtils.isEmpty(starsSubscription.title)) ? ag6.a0(null, null, 2131744594, ag6.u(starsSubscription.until_date, false)) : ag6.a0(null, null, 2131744597, ag6.u(starsSubscription.until_date, false), starsSubscription.title) : ag6.a0(null, null, 2131744598, ag6.u(starsSubscription.until_date, false), starsSubscription.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ kv9(yv9 yv9Var, su9 su9Var, boolean z, File file, boolean z2, int i, uv9 uv9Var) {
        this.e = yv9Var;
        this.f = su9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = uv9Var;
    }

    public /* synthetic */ kv9(kea keaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = keaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
