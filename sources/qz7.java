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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz7 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ qz7(int i, d81 d81Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, h01[] h01VarArr) {
        this.e = d81Var;
        this.h = h01VarArr;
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
        y4a y4aVar;
        File file2;
        switch (this.a) {
            case 0:
                ((o08) this.e).n1((TLObject) this.f, (k08) this.h, this.d, this.b, (String) this.n, this.c);
                return;
            case 1:
                f6a f6aVar = (f6a) this.e;
                y4a y4aVar2 = (y4a) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                boolean z2 = this.c;
                int i = this.d;
                b6a b6aVar = (b6a) this.n;
                f6aVar.getClass();
                long nanoTime = System.nanoTime();
                try {
                    y4aVar2.g();
                    f6aVar.o.b("preview output finalized: size=" + y4aVar2.a.length() + ", replace=" + z + ", elapsedMs=" + f6a.i(nanoTime));
                    f6aVar.k();
                    if (z) {
                        f6aVar.D(file3, y4aVar2, f6aVar.S, f6aVar.T, z2, i);
                        file = file3;
                        y4aVar = y4aVar2;
                    } else {
                        file = file3;
                        y4aVar = y4aVar2;
                        try {
                            try {
                                File file4 = y4aVar.a;
                                long j = f6aVar.W;
                                if (j <= 0) {
                                    j = f6aVar.N;
                                }
                                f6aVar.d(b6aVar, file4, j, true);
                            } catch (Exception e) {
                                e = e;
                                f6aVar.i.post(new r5a(f6aVar, e, (byte) 0));
                                if (file != null) {
                                    hlf.c(file);
                                }
                                if (z) {
                                    file2 = y4aVar.a;
                                    hlf.c(file2);
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (file != null) {
                                hlf.c(file);
                            }
                            if (z) {
                                hlf.c(y4aVar.a);
                            }
                            throw th;
                        }
                    }
                    f6aVar.d0 = null;
                    if (file != null) {
                        hlf.c(file);
                    }
                } catch (Exception e2) {
                    e = e2;
                    file = file3;
                    y4aVar = y4aVar2;
                } catch (Throwable th2) {
                    th = th2;
                    file = file3;
                    y4aVar = y4aVar2;
                    if (file != null) {
                    }
                    if (z) {
                    }
                    throw th;
                }
                if (z) {
                    file2 = y4aVar.a;
                    hlf.c(file2);
                    return;
                }
                return;
            case 2:
                epa epaVar = (epa) this.e;
                boolean z3 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z4 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i2 = this.d;
                epaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z4 ? 1 : 0, false, 0L, null, 0, !z4 && z3, (!z3 || message == null) ? 0 : message.id);
                epaVar.getMessagesController().F5(z3 ? 1 : 0, message.dialog_id, arrayList2);
                epaVar.getMediaDataController().y0(message.dialog_id);
                epaVar.c0(i2);
                epaVar.h0(i2, z4);
                return;
            default:
                d81 d81Var = (d81) this.e;
                h01[] h01VarArr = (h01[]) this.h;
                int i3 = this.d;
                boolean z5 = this.b;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.n;
                boolean z6 = this.c;
                TLObject tLObject = (TLObject) this.f;
                d81Var.setLoading(false);
                h01 h01Var = h01VarArr[0];
                if (h01Var != null) {
                    h01Var.dismiss();
                }
                zfb.v(i3, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    b61.b0(T).V(Collections.singletonList(tLObject), uo6.M0(2131744450, null), cn.W2((!z5 || TextUtils.isEmpty(starsSubscription.title)) ? (!z6 || TextUtils.isEmpty(starsSubscription.title)) ? uo6.a0(null, null, 2131744449, uo6.u(starsSubscription.until_date, false)) : uo6.a0(null, null, 2131744452, uo6.u(starsSubscription.until_date, false), starsSubscription.title) : uo6.a0(null, null, 2131744453, uo6.u(starsSubscription.until_date, false), starsSubscription.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ qz7(o08 o08Var, TLObject tLObject, k08 k08Var, int i, boolean z, String str, boolean z2) {
        this.e = o08Var;
        this.f = tLObject;
        this.h = k08Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public /* synthetic */ qz7(f6a f6aVar, y4a y4aVar, boolean z, File file, boolean z2, int i, b6a b6aVar) {
        this.e = f6aVar;
        this.f = y4aVar;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = b6aVar;
    }

    public /* synthetic */ qz7(epa epaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = epaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
