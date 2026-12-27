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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a08 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ a08(int i, z71 z71Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, d01[] d01VarArr) {
        this.e = z71Var;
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
        q5a q5aVar;
        File file2;
        switch (this.a) {
            case 0:
                ((y08) this.e).n1((TLObject) this.f, (u08) this.h, this.d, this.b, (String) this.n, this.c);
                return;
            case 1:
                y6a y6aVar = (y6a) this.e;
                q5a q5aVar2 = (q5a) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                boolean z2 = this.c;
                int i = this.d;
                u6a u6aVar = (u6a) this.n;
                y6aVar.getClass();
                long nanoTime = System.nanoTime();
                try {
                    q5aVar2.g();
                    y6aVar.o.b("preview output finalized: size=" + q5aVar2.a.length() + ", replace=" + z + ", elapsedMs=" + y6a.i(nanoTime));
                    y6aVar.k();
                    if (z) {
                        y6aVar.D(file3, q5aVar2, y6aVar.S, y6aVar.T, z2, i);
                        file = file3;
                        q5aVar = q5aVar2;
                    } else {
                        file = file3;
                        q5aVar = q5aVar2;
                        try {
                            try {
                                File file4 = q5aVar.a;
                                long j = y6aVar.W;
                                if (j <= 0) {
                                    j = y6aVar.N;
                                }
                                y6aVar.d(u6aVar, file4, j, true);
                            } catch (Exception e) {
                                e = e;
                                y6aVar.i.post(new j6a(y6aVar, e, (byte) 0));
                                if (file != null) {
                                    z5h.c(file);
                                }
                                if (z) {
                                    file2 = q5aVar.a;
                                    z5h.c(file2);
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (file != null) {
                                z5h.c(file);
                            }
                            if (z) {
                                z5h.c(q5aVar.a);
                            }
                            throw th;
                        }
                    }
                    y6aVar.d0 = null;
                    if (file != null) {
                        z5h.c(file);
                    }
                } catch (Exception e2) {
                    e = e2;
                    file = file3;
                    q5aVar = q5aVar2;
                } catch (Throwable th2) {
                    th = th2;
                    file = file3;
                    q5aVar = q5aVar2;
                    if (file != null) {
                    }
                    if (z) {
                    }
                    throw th;
                }
                if (z) {
                    file2 = q5aVar.a;
                    z5h.c(file2);
                    return;
                }
                return;
            case 2:
                wpa wpaVar = (wpa) this.e;
                boolean z3 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z4 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i2 = this.d;
                wpaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z4 ? 1 : 0, false, 0L, null, 0, !z4 && z3, (!z3 || message == null) ? 0 : message.id);
                wpaVar.getMessagesController().G5(z3 ? 1 : 0, message.dialog_id, arrayList2);
                wpaVar.getMediaDataController().y0(message.dialog_id);
                wpaVar.c0(i2);
                wpaVar.h0(i2, z4);
                return;
            default:
                z71 z71Var = (z71) this.e;
                d01[] d01VarArr = (d01[]) this.h;
                int i3 = this.d;
                boolean z5 = this.b;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.n;
                boolean z6 = this.c;
                TLObject tLObject = (TLObject) this.f;
                z71Var.setLoading(false);
                d01 d01Var = d01VarArr[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                }
                sgb.v(i3, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    x51.b0(T).V(Collections.singletonList(tLObject), qo6.M0(2131744450, null), an.X2((!z5 || TextUtils.isEmpty(starsSubscription.title)) ? (!z6 || TextUtils.isEmpty(starsSubscription.title)) ? qo6.a0(null, null, 2131744449, qo6.u(starsSubscription.until_date, false)) : qo6.a0(null, null, 2131744452, qo6.u(starsSubscription.until_date, false), starsSubscription.title) : qo6.a0(null, null, 2131744453, qo6.u(starsSubscription.until_date, false), starsSubscription.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ a08(y08 y08Var, TLObject tLObject, u08 u08Var, int i, boolean z, String str, boolean z2) {
        this.e = y08Var;
        this.f = tLObject;
        this.h = u08Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public /* synthetic */ a08(y6a y6aVar, q5a q5aVar, boolean z, File file, boolean z2, int i, u6a u6aVar) {
        this.e = y6aVar;
        this.f = q5aVar;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = u6aVar;
    }

    public /* synthetic */ a08(wpa wpaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = wpaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
