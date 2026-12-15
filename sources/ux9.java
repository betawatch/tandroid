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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ux9 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ux9(int i, o61 o61Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, vy0[] vy0VarArr) {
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
        iy9 iy9Var;
        File file2;
        int i;
        switch (this.a) {
            case 0:
                iy9 iy9Var2 = (iy9) this.e;
                cx9 cx9Var = (cx9) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                File file4 = this.c;
                int i2 = this.d;
                ey9 ey9Var = (ey9) this.n;
                iy9Var2.getClass();
                long nanoTime = System.nanoTime();
                try {
                    try {
                        cx9Var.g();
                        iy9Var2.m.b("preview output finalized: size=" + cx9Var.a.length() + ", replace=" + z + ", elapsedMs=" + iy9.f(nanoTime));
                        iy9Var2.g();
                        try {
                            if (z) {
                                synchronized (cx9Var) {
                                    try {
                                        i = cx9Var.t;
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
                                iy9Var2.u(file3, i, iy9Var2.L, iy9Var2.M, file4, i2);
                                file2 = file3;
                                iy9Var = iy9Var2;
                            } else {
                                file4 = file3;
                                File file5 = cx9Var.a;
                                long j = iy9Var2.P;
                                if (j <= 0) {
                                    j = iy9Var2.J;
                                }
                                ExecutorService executorService = iy9Var2.k;
                                try {
                                    xx9 xx9Var = new xx9(iy9Var2, ey9Var, file5, j, true);
                                    iy9Var = iy9Var2;
                                    executorService.execute(xx9Var);
                                    file2 = file4;
                                } catch (Exception e) {
                                    e = e;
                                    iy9Var2 = iy9Var2;
                                    iy9Var2.i.post(new vx9(iy9Var2, e, (byte) 0));
                                    if (file4 != 0) {
                                        l9f.c(file4);
                                    }
                                    if (z) {
                                        file = cx9Var.a;
                                        l9f.c(file);
                                        return;
                                    }
                                    return;
                                }
                            }
                            iy9Var.W = null;
                            if (file2 != null) {
                                l9f.c(file2);
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (file4 != 0) {
                            l9f.c(file4);
                        }
                        if (z) {
                            l9f.c(cx9Var.a);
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
                    file = cx9Var.a;
                    l9f.c(file);
                    return;
                }
                return;
            case 1:
                tga tgaVar = (tga) this.e;
                boolean z2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z3 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i3 = this.d;
                tgaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z3 ? 1 : 0, false, 0L, null, 0, !z3 && z2, (!z2 || message == null) ? 0 : message.id);
                tgaVar.getMessagesController().A5(z2 ? 1 : 0, message.dialog_id, arrayList2);
                tgaVar.getMediaDataController().x0(message.dialog_id);
                tgaVar.c0(i3);
                tgaVar.h0(i3, z3);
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
                g7b.v(i4, false).P();
                e S = LaunchActivity.S();
                if (S != null) {
                    m41.b0(S).V(Collections.singletonList(tLObject), ki6.M0(2131744557, null), bm.V2((!z4 || TextUtils.isEmpty(starsSubscription.title)) ? (!z5 || TextUtils.isEmpty(starsSubscription.title)) ? ki6.a0(null, null, 2131744556, ki6.u(starsSubscription.until_date, false)) : ki6.a0(null, null, 2131744559, ki6.u(starsSubscription.until_date, false), starsSubscription.title) : ki6.a0(null, null, 2131744560, ki6.u(starsSubscription.until_date, false), starsSubscription.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ux9(iy9 iy9Var, cx9 cx9Var, boolean z, File file, boolean z2, int i, ey9 ey9Var) {
        this.e = iy9Var;
        this.f = cx9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = ey9Var;
    }

    public /* synthetic */ ux9(tga tgaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = tgaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
