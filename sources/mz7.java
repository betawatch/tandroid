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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz7 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ mz7(int i, y71 y71Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, d01[] d01VarArr) {
        this.e = y71Var;
        this.h = d01VarArr;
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
        r4a r4aVar;
        File file2;
        switch (this.a) {
            case 0:
                ((k08) this.e).n1((TLObject) this.f, (g08) this.h, this.d, this.b, (String) this.n, this.c);
                return;
            case 1:
                y5a y5aVar = (y5a) this.e;
                r4a r4aVar2 = (r4a) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                boolean z2 = this.c;
                int i = this.d;
                u5a u5aVar = (u5a) this.n;
                y5aVar.getClass();
                long nanoTime = System.nanoTime();
                try {
                    r4aVar2.g();
                    y5aVar.o.b("preview output finalized: size=" + r4aVar2.a.length() + ", replace=" + z + ", elapsedMs=" + y5a.i(nanoTime));
                    y5aVar.k();
                    if (z) {
                        y5aVar.D(file3, r4aVar2, y5aVar.S, y5aVar.T, z2, i);
                        file = file3;
                        r4aVar = r4aVar2;
                    } else {
                        file = file3;
                        r4aVar = r4aVar2;
                        try {
                            try {
                                File file4 = r4aVar.a;
                                long j = y5aVar.W;
                                if (j <= 0) {
                                    j = y5aVar.N;
                                }
                                y5aVar.d(u5aVar, file4, j, true);
                            } catch (Exception e) {
                                e = e;
                                y5aVar.i.post(new k5a(y5aVar, e, (byte) 0));
                                if (file != null) {
                                    l4h.c(file);
                                }
                                if (z) {
                                    file2 = r4aVar.a;
                                    l4h.c(file2);
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (file != null) {
                                l4h.c(file);
                            }
                            if (z) {
                                l4h.c(r4aVar.a);
                            }
                            throw th;
                        }
                    }
                    y5aVar.d0 = null;
                    if (file != null) {
                        l4h.c(file);
                    }
                } catch (Exception e2) {
                    e = e2;
                    file = file3;
                    r4aVar = r4aVar2;
                } catch (Throwable th2) {
                    th = th2;
                    file = file3;
                    r4aVar = r4aVar2;
                    if (file != null) {
                    }
                    if (z) {
                    }
                    throw th;
                }
                if (z) {
                    file2 = r4aVar.a;
                    l4h.c(file2);
                    return;
                }
                return;
            case 2:
                xoa xoaVar = (xoa) this.e;
                boolean z3 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z4 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i2 = this.d;
                xoaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z4 ? 1 : 0, false, 0L, null, 0, !z4 && z3, (!z3 || message == null) ? 0 : message.id);
                xoaVar.getMessagesController().G5(z3 ? 1 : 0, message.dialog_id, arrayList2);
                xoaVar.getMediaDataController().y0(message.dialog_id);
                xoaVar.c0(i2);
                xoaVar.h0(i2, z4);
                return;
            default:
                y71 y71Var = (y71) this.e;
                d01[] d01VarArr = (d01[]) this.h;
                int i3 = this.d;
                boolean z5 = this.b;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.n;
                boolean z6 = this.c;
                TLObject tLObject = (TLObject) this.f;
                y71Var.setLoading(false);
                d01 d01Var = d01VarArr[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                }
                tfb.v(i3, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    w51.b0(T).V(Collections.singletonList(tLObject), oo6.M0(2131744450, null), an.X2((!z5 || TextUtils.isEmpty(starsSubscription.title)) ? (!z6 || TextUtils.isEmpty(starsSubscription.title)) ? oo6.a0(null, null, 2131744449, oo6.u(starsSubscription.until_date, false)) : oo6.a0(null, null, 2131744452, oo6.u(starsSubscription.until_date, false), starsSubscription.title) : oo6.a0(null, null, 2131744453, oo6.u(starsSubscription.until_date, false), starsSubscription.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ mz7(k08 k08Var, TLObject tLObject, g08 g08Var, int i, boolean z, String str, boolean z2) {
        this.e = k08Var;
        this.f = tLObject;
        this.h = g08Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public /* synthetic */ mz7(y5a y5aVar, r4a r4aVar, boolean z, File file, boolean z2, int i, u5a u5aVar) {
        this.e = y5aVar;
        this.f = r4aVar;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = u5aVar;
    }

    public /* synthetic */ mz7(xoa xoaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = xoaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
