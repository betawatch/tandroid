// default package

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class us7 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ us7(int i, v61 v61Var, qqc qqcVar, TLObject tLObject, boolean z, boolean z2, dz0[] dz0VarArr) {
        this.e = v61Var;
        this.h = dz0VarArr;
        this.d = i;
        this.b = z;
        this.n = qqcVar;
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
        iw9 iw9Var;
        File file2;
        switch (this.a) {
            case 0:
                ((st7) this.e).n1((TLObject) this.f, (ot7) this.h, this.d, this.b, (String) this.n, this.c);
                return;
            case 1:
                ox9 ox9Var = (ox9) this.e;
                iw9 iw9Var2 = (iw9) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                boolean z2 = this.c;
                int i = this.d;
                lx9 lx9Var = (lx9) this.n;
                ox9Var.getClass();
                long nanoTime = System.nanoTime();
                try {
                    iw9Var2.g();
                    ox9Var.o.b("preview output finalized: size=" + iw9Var2.a.length() + ", replace=" + z + ", elapsedMs=" + ox9.i(nanoTime));
                    ox9Var.k();
                    if (z) {
                        ox9Var.D(file3, iw9Var2, ox9Var.S, ox9Var.T, z2, i);
                        file = file3;
                        iw9Var = iw9Var2;
                    } else {
                        file = file3;
                        iw9Var = iw9Var2;
                        try {
                            try {
                                File file4 = iw9Var.a;
                                long j = ox9Var.W;
                                if (j <= 0) {
                                    j = ox9Var.N;
                                }
                                ox9Var.d(lx9Var, file4, j, true);
                            } catch (Exception e) {
                                e = e;
                                ox9Var.i.post(new bx9(ox9Var, e, (byte) 0));
                                if (file != null) {
                                    owh.c(file);
                                }
                                if (z) {
                                    file2 = iw9Var.a;
                                    owh.c(file2);
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (file != null) {
                                owh.c(file);
                            }
                            if (z) {
                                owh.c(iw9Var.a);
                            }
                            throw th;
                        }
                    }
                    ox9Var.d0 = null;
                    if (file != null) {
                        owh.c(file);
                    }
                } catch (Exception e2) {
                    e = e2;
                    file = file3;
                    iw9Var = iw9Var2;
                } catch (Throwable th2) {
                    th = th2;
                    file = file3;
                    iw9Var = iw9Var2;
                    if (file != null) {
                    }
                    if (z) {
                    }
                    throw th;
                }
                if (z) {
                    file2 = iw9Var.a;
                    owh.c(file2);
                    return;
                }
                return;
            case 2:
                vfa vfaVar = (vfa) this.e;
                boolean z3 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z4 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i2 = this.d;
                vfaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z4 ? 1 : 0, false, 0L, null, 0, !z4 && z3, (!z3 || message == null) ? 0 : message.id);
                vfaVar.getMessagesController().G5(z3 ? 1 : 0, message.dialog_id, arrayList2);
                vfaVar.getMediaDataController().y0(message.dialog_id);
                vfaVar.c0(i2);
                vfaVar.h0(i2, z4);
                return;
            default:
                v61 v61Var = (v61) this.e;
                dz0[] dz0VarArr = (dz0[]) this.h;
                int i3 = this.d;
                boolean z5 = this.b;
                qqc qqcVar = (qqc) this.n;
                boolean z6 = this.c;
                TLObject tLObject = (TLObject) this.f;
                v61Var.setLoading(false);
                dz0 dz0Var = dz0VarArr[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                }
                o5b.v(i3, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    u41.b0(T).V(Collections.singletonList(tLObject), ki6.M0(2131744450, null), nm.X2((!z5 || TextUtils.isEmpty(qqcVar.title)) ? (!z6 || TextUtils.isEmpty(qqcVar.title)) ? ki6.a0(null, null, 2131744449, ki6.u(qqcVar.until_date, false)) : ki6.a0(null, null, 2131744452, ki6.u(qqcVar.until_date, false), qqcVar.title) : ki6.a0(null, null, 2131744453, ki6.u(qqcVar.until_date, false), qqcVar.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ us7(st7 st7Var, TLObject tLObject, ot7 ot7Var, int i, boolean z, String str, boolean z2) {
        this.e = st7Var;
        this.f = tLObject;
        this.h = ot7Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public /* synthetic */ us7(ox9 ox9Var, iw9 iw9Var, boolean z, File file, boolean z2, int i, lx9 lx9Var) {
        this.e = ox9Var;
        this.f = iw9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = lx9Var;
    }

    public /* synthetic */ us7(vfa vfaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = vfaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
