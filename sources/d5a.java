// default package

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d5a implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ d5a(int i, f71 f71Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, jz0[] jz0VarArr) {
        this.e = f71Var;
        this.f = jz0VarArr;
        this.d = i;
        this.b = z;
        this.h = starsSubscription;
        this.c = z2;
        this.n = tLObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        File file;
        k4a k4aVar;
        File file2;
        switch (this.a) {
            case 0:
                r5a r5aVar = (r5a) this.e;
                k4a k4aVar2 = (k4a) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                boolean z2 = this.c;
                int i = this.d;
                n5a n5aVar = (n5a) this.n;
                r5aVar.getClass();
                long nanoTime = System.nanoTime();
                try {
                    k4aVar2.g();
                    r5aVar.o.b("preview output finalized: size=" + k4aVar2.a.length() + ", replace=" + z + ", elapsedMs=" + r5a.h(nanoTime));
                    r5aVar.j();
                    if (z) {
                        r5aVar.B(file3, k4aVar2, r5aVar.S, r5aVar.T, z2, i);
                        file = file3;
                        k4aVar = k4aVar2;
                    } else {
                        file = file3;
                        k4aVar = k4aVar2;
                        try {
                            try {
                                File file4 = k4aVar.a;
                                long j = r5aVar.W;
                                if (j <= 0) {
                                    j = r5aVar.N;
                                }
                                r5aVar.d(n5aVar, file4, j, true);
                            } catch (Exception e) {
                                e = e;
                                r5aVar.i.post(new e5a(r5aVar, e, (byte) 0));
                                if (file != null) {
                                    ckf.c(file);
                                }
                                if (z) {
                                    file2 = k4aVar.a;
                                    ckf.c(file2);
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (file != null) {
                                ckf.c(file);
                            }
                            if (z) {
                                ckf.c(k4aVar.a);
                            }
                            throw th;
                        }
                    }
                    r5aVar.d0 = null;
                    if (file != null) {
                        ckf.c(file);
                    }
                } catch (Exception e2) {
                    e = e2;
                    file = file3;
                    k4aVar = k4aVar2;
                } catch (Throwable th2) {
                    th = th2;
                    file = file3;
                    k4aVar = k4aVar2;
                    if (file != null) {
                    }
                    if (z) {
                    }
                    throw th;
                }
                if (z) {
                    file2 = k4aVar.a;
                    ckf.c(file2);
                    return;
                }
                return;
            case 1:
                noa noaVar = (noa) this.e;
                boolean z3 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z4 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i2 = this.d;
                noaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z4 ? 1 : 0, false, 0L, null, 0, !z4 && z3, (!z3 || message == null) ? 0 : message.id);
                noaVar.getMessagesController().A5(z3 ? 1 : 0, message.dialog_id, arrayList2);
                noaVar.getMediaDataController().x0(message.dialog_id);
                noaVar.c0(i2);
                noaVar.h0(i2, z4);
                return;
            default:
                f71 f71Var = (f71) this.e;
                jz0[] jz0VarArr = (jz0[]) this.f;
                int i3 = this.d;
                boolean z5 = this.b;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.h;
                boolean z6 = this.c;
                TLObject tLObject = (TLObject) this.n;
                f71Var.setLoading(false);
                jz0 jz0Var = jz0VarArr[0];
                if (jz0Var != null) {
                    jz0Var.dismiss();
                }
                afb.v(i3, false).P();
                e S = LaunchActivity.S();
                if (S != null) {
                    d51.b0(S).V(Collections.singletonList(tLObject), on6.M0(2131744521, null), cm.V2((!z5 || TextUtils.isEmpty(starsSubscription.title)) ? (!z6 || TextUtils.isEmpty(starsSubscription.title)) ? on6.a0(null, null, 2131744520, on6.u(starsSubscription.until_date, false)) : on6.a0(null, null, 2131744523, on6.u(starsSubscription.until_date, false), starsSubscription.title) : on6.a0(null, null, 2131744524, on6.u(starsSubscription.until_date, false), starsSubscription.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ d5a(r5a r5aVar, k4a k4aVar, boolean z, File file, boolean z2, int i, n5a n5aVar) {
        this.e = r5aVar;
        this.f = k4aVar;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = n5aVar;
    }

    public /* synthetic */ d5a(noa noaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = noaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
