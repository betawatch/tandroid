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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt9 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ pt9(int i, o51 o51Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, yx0[] yx0VarArr) {
        this.e = o51Var;
        this.f = yx0VarArr;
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
    /* JADX WARN: Type inference failed for: r5v1, types: [du9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [du9] */
    /* JADX WARN: Type inference failed for: r5v3 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        File file;
        du9 du9Var;
        File file2;
        int i;
        switch (this.a) {
            case 0:
                ?? r5 = (du9) this.e;
                xs9 xs9Var = (xs9) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                ?? r12 = this.c;
                int i2 = this.d;
                zt9 zt9Var = (zt9) this.n;
                r5.getClass();
                long nanoTime = System.nanoTime();
                try {
                    try {
                        xs9Var.g();
                        r5.m.b("preview output finalized: size=" + xs9Var.a.length() + ", replace=" + z + ", elapsedMs=" + du9.f(nanoTime));
                        r5.g();
                        try {
                            if (z) {
                                synchronized (xs9Var) {
                                    try {
                                        i = xs9Var.t;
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
                                du9Var = r5;
                            } else {
                                r12 = file3;
                                File file4 = xs9Var.a;
                                long j = r5.P;
                                if (j <= 0) {
                                    j = r5.J;
                                }
                                ExecutorService executorService = r5.k;
                                try {
                                    st9 st9Var = new st9((du9) r5, zt9Var, file4, j, true);
                                    du9Var = r5;
                                    executorService.execute(st9Var);
                                    file2 = r12;
                                } catch (Exception e) {
                                    e = e;
                                    r5 = r5;
                                    r5.i.post(new qt9(r5, e, (byte) 0));
                                    if (r12 != 0) {
                                        u3f.c(r12);
                                    }
                                    if (z) {
                                        file = xs9Var.a;
                                        u3f.c(file);
                                        return;
                                    }
                                    return;
                                }
                            }
                            du9Var.W = null;
                            if (file2 != null) {
                                u3f.c(file2);
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (r12 != 0) {
                            u3f.c(r12);
                        }
                        if (z) {
                            u3f.c(xs9Var.a);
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
                    file = xs9Var.a;
                    u3f.c(file);
                    return;
                }
                return;
            case 1:
                oca ocaVar = (oca) this.e;
                boolean z2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z3 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i3 = this.d;
                ocaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z3 ? 1 : 0, false, 0L, null, 0, !z3 && z2, (!z2 || message == null) ? 0 : message.id);
                ocaVar.getMessagesController().z5(z2 ? 1 : 0, message.dialog_id, arrayList2);
                ocaVar.getMediaDataController().x0(message.dialog_id);
                ocaVar.c0(i3);
                ocaVar.h0(i3, z3);
                return;
            default:
                o51 o51Var = (o51) this.e;
                yx0[] yx0VarArr = (yx0[]) this.f;
                int i4 = this.d;
                boolean z4 = this.b;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.h;
                boolean z5 = this.c;
                TLObject tLObject = (TLObject) this.n;
                o51Var.setLoading(false);
                yx0 yx0Var = yx0VarArr[0];
                if (yx0Var != null) {
                    yx0Var.dismiss();
                }
                j2b.v(i4, false).P();
                e S = LaunchActivity.S();
                if (S != null) {
                    p31.b0(S).V(Collections.singletonList(tLObject), ue6.M0(2131744641, null), gl.T2((!z4 || TextUtils.isEmpty(starsSubscription.title)) ? (!z5 || TextUtils.isEmpty(starsSubscription.title)) ? ue6.a0(null, null, 2131744640, ue6.u(starsSubscription.until_date, false)) : ue6.a0(null, null, 2131744643, ue6.u(starsSubscription.until_date, false), starsSubscription.title) : ue6.a0(null, null, 2131744644, ue6.u(starsSubscription.until_date, false), starsSubscription.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ pt9(du9 du9Var, xs9 xs9Var, boolean z, File file, boolean z2, int i, zt9 zt9Var) {
        this.e = du9Var;
        this.f = xs9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = zt9Var;
    }

    public /* synthetic */ pt9(oca ocaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = ocaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
