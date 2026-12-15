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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ox9 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ox9(int i, o61 o61Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, vy0[] vy0VarArr) {
        this.e = o61Var;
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
        cy9 cy9Var;
        File file2;
        int i;
        switch (this.a) {
            case 0:
                cy9 cy9Var2 = (cy9) this.e;
                ww9 ww9Var = (ww9) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                File file4 = this.c;
                int i2 = this.d;
                yx9 yx9Var = (yx9) this.n;
                cy9Var2.getClass();
                long nanoTime = System.nanoTime();
                try {
                    try {
                        ww9Var.g();
                        cy9Var2.m.b("preview output finalized: size=" + ww9Var.a.length() + ", replace=" + z + ", elapsedMs=" + cy9.f(nanoTime));
                        cy9Var2.g();
                        try {
                            if (z) {
                                synchronized (ww9Var) {
                                    try {
                                        i = ww9Var.t;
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
                                cy9Var2.u(file3, i, cy9Var2.L, cy9Var2.M, file4, i2);
                                file2 = file3;
                                cy9Var = cy9Var2;
                            } else {
                                file4 = file3;
                                File file5 = ww9Var.a;
                                long j = cy9Var2.P;
                                if (j <= 0) {
                                    j = cy9Var2.J;
                                }
                                ExecutorService executorService = cy9Var2.k;
                                try {
                                    rx9 rx9Var = new rx9(cy9Var2, yx9Var, file5, j, true);
                                    cy9Var = cy9Var2;
                                    executorService.execute(rx9Var);
                                    file2 = file4;
                                } catch (Exception e) {
                                    e = e;
                                    cy9Var2 = cy9Var2;
                                    cy9Var2.i.post(new px9(cy9Var2, e, (byte) 0));
                                    if (file4 != 0) {
                                        x8f.c(file4);
                                    }
                                    if (z) {
                                        file = ww9Var.a;
                                        x8f.c(file);
                                        return;
                                    }
                                    return;
                                }
                            }
                            cy9Var.W = null;
                            if (file2 != null) {
                                x8f.c(file2);
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (file4 != 0) {
                            x8f.c(file4);
                        }
                        if (z) {
                            x8f.c(ww9Var.a);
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
                    file = ww9Var.a;
                    x8f.c(file);
                    return;
                }
                return;
            case 1:
                nga ngaVar = (nga) this.e;
                boolean z2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z3 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i3 = this.d;
                ngaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z3 ? 1 : 0, false, 0L, null, 0, !z3 && z2, (!z2 || message == null) ? 0 : message.id);
                ngaVar.getMessagesController().A5(z2 ? 1 : 0, message.dialog_id, arrayList2);
                ngaVar.getMediaDataController().x0(message.dialog_id);
                ngaVar.c0(i3);
                ngaVar.h0(i3, z3);
                return;
            default:
                o61 o61Var = (o61) this.e;
                vy0[] vy0VarArr = (vy0[]) this.f;
                int i4 = this.d;
                boolean z4 = this.b;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.h;
                boolean z5 = this.c;
                TLObject tLObject = (TLObject) this.n;
                o61Var.setLoading(false);
                vy0 vy0Var = vy0VarArr[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                }
                a7b.v(i4, false).P();
                e S = LaunchActivity.S();
                if (S != null) {
                    m41.b0(S).V(Collections.singletonList(tLObject), fi6.M0(2131744557, null), bm.V2((!z4 || TextUtils.isEmpty(starsSubscription.title)) ? (!z5 || TextUtils.isEmpty(starsSubscription.title)) ? fi6.a0(null, null, 2131744556, fi6.u(starsSubscription.until_date, false)) : fi6.a0(null, null, 2131744559, fi6.u(starsSubscription.until_date, false), starsSubscription.title) : fi6.a0(null, null, 2131744560, fi6.u(starsSubscription.until_date, false), starsSubscription.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ox9(cy9 cy9Var, ww9 ww9Var, boolean z, File file, boolean z2, int i, yx9 yx9Var) {
        this.e = cy9Var;
        this.f = ww9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = yx9Var;
    }

    public /* synthetic */ ox9(nga ngaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = ngaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
