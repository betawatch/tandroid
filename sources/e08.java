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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e08 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ e08(int i, f81 f81Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, i01[] i01VarArr) {
        this.e = f81Var;
        this.h = i01VarArr;
        this.d = i;
        this.b = z;
        this.n = starsSubscription;
        this.c = z2;
        this.f = tLObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        File file;
        z5a z5aVar;
        File file2;
        switch (this.a) {
            case 0:
                ((c18) this.e).n1((TLObject) this.f, (y08) this.h, this.d, this.b, (String) this.n, this.c);
                return;
            case 1:
                f7a f7aVar = (f7a) this.e;
                z5a z5aVar2 = (z5a) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                boolean z2 = this.c;
                int i = this.d;
                b7a b7aVar = (b7a) this.n;
                f7aVar.getClass();
                long nanoTime = System.nanoTime();
                try {
                    z5aVar2.g();
                    f7aVar.o.b("preview output finalized: size=" + z5aVar2.a.length() + ", replace=" + z + ", elapsedMs=" + f7a.h(nanoTime));
                    f7aVar.j();
                    if (z) {
                        f7aVar.B(file3, z5aVar2, f7aVar.S, f7aVar.T, z2, i);
                        file = file3;
                        z5aVar = z5aVar2;
                    } else {
                        file = file3;
                        z5aVar = z5aVar2;
                        try {
                            try {
                                File file4 = z5aVar.a;
                                long j = f7aVar.W;
                                if (j <= 0) {
                                    j = f7aVar.N;
                                }
                                f7aVar.d(b7aVar, file4, j, true);
                            } catch (Exception e) {
                                e = e;
                                f7aVar.i.post(new s6a(f7aVar, e, (byte) 0));
                                if (file != null) {
                                    pmf.c(file);
                                }
                                if (z) {
                                    file2 = z5aVar.a;
                                    pmf.c(file2);
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (file != null) {
                                pmf.c(file);
                            }
                            if (z) {
                                pmf.c(z5aVar.a);
                            }
                            throw th;
                        }
                    }
                    f7aVar.d0 = null;
                    if (file != null) {
                        pmf.c(file);
                    }
                } catch (Exception e2) {
                    e = e2;
                    file = file3;
                    z5aVar = z5aVar2;
                } catch (Throwable th2) {
                    th = th2;
                    file = file3;
                    z5aVar = z5aVar2;
                    if (file != null) {
                    }
                    if (z) {
                    }
                    throw th;
                }
                if (z) {
                    file2 = z5aVar.a;
                    pmf.c(file2);
                    return;
                }
                return;
            case 2:
                eqa eqaVar = (eqa) this.e;
                boolean z3 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z4 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i2 = this.d;
                eqaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z4 ? 1 : 0, false, 0L, null, 0, !z4 && z3, (!z3 || message == null) ? 0 : message.id);
                eqaVar.getMessagesController().E5(z3 ? 1 : 0, message.dialog_id, arrayList2);
                eqaVar.getMediaDataController().y0(message.dialog_id);
                eqaVar.c0(i2);
                eqaVar.h0(i2, z4);
                return;
            default:
                f81 f81Var = (f81) this.e;
                i01[] i01VarArr = (i01[]) this.h;
                int i3 = this.d;
                boolean z5 = this.b;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.n;
                boolean z6 = this.c;
                TLObject tLObject = (TLObject) this.f;
                f81Var.setLoading(false);
                i01 i01Var = i01VarArr[0];
                if (i01Var != null) {
                    i01Var.dismiss();
                }
                ygb.v(i3, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    d61.b0(T).V(Collections.singletonList(tLObject), xo6.M0(2131744447, null), cn.W2((!z5 || TextUtils.isEmpty(starsSubscription.title)) ? (!z6 || TextUtils.isEmpty(starsSubscription.title)) ? xo6.a0(null, null, 2131744446, xo6.u(starsSubscription.until_date, false)) : xo6.a0(null, null, 2131744449, xo6.u(starsSubscription.until_date, false), starsSubscription.title) : xo6.a0(null, null, 2131744450, xo6.u(starsSubscription.until_date, false), starsSubscription.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ e08(c18 c18Var, TLObject tLObject, y08 y08Var, int i, boolean z, String str, boolean z2) {
        this.e = c18Var;
        this.f = tLObject;
        this.h = y08Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public /* synthetic */ e08(f7a f7aVar, z5a z5aVar, boolean z, File file, boolean z2, int i, b7a b7aVar) {
        this.e = f7aVar;
        this.f = z5aVar;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = b7aVar;
    }

    public /* synthetic */ e08(eqa eqaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = eqaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
