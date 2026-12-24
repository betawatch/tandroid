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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st7 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ st7(int i, l61 l61Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, ry0[] ry0VarArr) {
        this.e = l61Var;
        this.h = ry0VarArr;
        this.d = i;
        this.b = z;
        this.n = starsSubscription;
        this.c = z2;
        this.f = tLObject;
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
        c0a c0aVar;
        File file2;
        int i;
        switch (this.a) {
            case 0:
                ((su7) this.e).g1((TLObject) this.f, (ou7) this.h, this.d, this.b, (String) this.n, this.c);
                return;
            case 1:
                c0a c0aVar2 = (c0a) this.e;
                xy9 xy9Var = (xy9) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                File file4 = this.c;
                int i2 = this.d;
                yz9 yz9Var = (yz9) this.n;
                c0aVar2.getClass();
                long nanoTime = System.nanoTime();
                try {
                    try {
                        xy9Var.g();
                        c0aVar2.m.b("preview output finalized: size=" + xy9Var.a.length() + ", replace=" + z + ", elapsedMs=" + c0a.f(nanoTime));
                        c0aVar2.g();
                        try {
                            if (z) {
                                synchronized (xy9Var) {
                                    try {
                                        i = xy9Var.t;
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
                                c0aVar2.u(file3, i, c0aVar2.L, c0aVar2.M, file4, i2);
                                file2 = file3;
                                c0aVar = c0aVar2;
                            } else {
                                file4 = file3;
                                File file5 = xy9Var.a;
                                long j = c0aVar2.P;
                                if (j <= 0) {
                                    j = c0aVar2.J;
                                }
                                ExecutorService executorService = c0aVar2.k;
                                try {
                                    rz9 rz9Var = new rz9(c0aVar2, yz9Var, file5, j, true);
                                    c0aVar = c0aVar2;
                                    executorService.execute(rz9Var);
                                    file2 = file4;
                                } catch (Exception e) {
                                    e = e;
                                    c0aVar2 = c0aVar2;
                                    c0aVar2.i.post(new pz9(c0aVar2, e, (byte) 0));
                                    if (file4 != 0) {
                                        qcf.c(file4);
                                    }
                                    if (z) {
                                        file = xy9Var.a;
                                        qcf.c(file);
                                        return;
                                    }
                                    return;
                                }
                            }
                            c0aVar.W = null;
                            if (file2 != null) {
                                qcf.c(file2);
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (file4 != 0) {
                            qcf.c(file4);
                        }
                        if (z) {
                            qcf.c(xy9Var.a);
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
                    file = xy9Var.a;
                    qcf.c(file);
                    return;
                }
                return;
            case 2:
                pia piaVar = (pia) this.e;
                boolean z2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z3 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i3 = this.d;
                piaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z3 ? 1 : 0, false, 0L, null, 0, !z3 && z2, (!z2 || message == null) ? 0 : message.id);
                piaVar.getMessagesController().C5(z2 ? 1 : 0, message.dialog_id, arrayList2);
                piaVar.getMediaDataController().y0(message.dialog_id);
                piaVar.c0(i3);
                piaVar.h0(i3, z3);
                return;
            default:
                l61 l61Var = (l61) this.e;
                ry0[] ry0VarArr = (ry0[]) this.h;
                int i4 = this.d;
                boolean z4 = this.b;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.n;
                boolean z5 = this.c;
                TLObject tLObject = (TLObject) this.f;
                l61Var.setLoading(false);
                ry0 ry0Var = ry0VarArr[0];
                if (ry0Var != null) {
                    ry0Var.dismiss();
                }
                a9b.v(i4, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    j41.b0(T).V(Collections.singletonList(tLObject), wi6.M0(2131744478, null), bm.W2((!z4 || TextUtils.isEmpty(starsSubscription.title)) ? (!z5 || TextUtils.isEmpty(starsSubscription.title)) ? wi6.a0(null, null, 2131744477, wi6.u(starsSubscription.until_date, false)) : wi6.a0(null, null, 2131744480, wi6.u(starsSubscription.until_date, false), starsSubscription.title) : wi6.a0(null, null, 2131744481, wi6.u(starsSubscription.until_date, false), starsSubscription.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ st7(su7 su7Var, TLObject tLObject, ou7 ou7Var, int i, boolean z, String str, boolean z2) {
        this.e = su7Var;
        this.f = tLObject;
        this.h = ou7Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public /* synthetic */ st7(c0a c0aVar, xy9 xy9Var, boolean z, File file, boolean z2, int i, yz9 yz9Var) {
        this.e = c0aVar;
        this.f = xy9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = yz9Var;
    }

    public /* synthetic */ st7(pia piaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = piaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
