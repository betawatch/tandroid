// default package

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class in7 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ in7(int i, e61 e61Var, iyc iycVar, TLObject tLObject, boolean z, boolean z2, ny0[] ny0VarArr) {
        this.e = e61Var;
        this.h = ny0VarArr;
        this.d = i;
        this.b = z;
        this.n = iycVar;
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
        vn9 vn9Var;
        File file2;
        switch (this.a) {
            case 0:
                ((eo7) this.e).n1((TLObject) this.f, (ao7) this.h, this.d, this.b, (String) this.n, this.c);
                return;
            case 1:
                bp9 bp9Var = (bp9) this.e;
                vn9 vn9Var2 = (vn9) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                boolean z2 = this.c;
                int i = this.d;
                yo9 yo9Var = (yo9) this.n;
                bp9Var.getClass();
                long nanoTime = System.nanoTime();
                try {
                    vn9Var2.g();
                    bp9Var.o.b("preview output finalized: size=" + vn9Var2.a.length() + ", replace=" + z + ", elapsedMs=" + bp9.i(nanoTime));
                    bp9Var.k();
                    if (z) {
                        bp9Var.D(file3, vn9Var2, bp9Var.S, bp9Var.T, z2, i);
                        file = file3;
                        vn9Var = vn9Var2;
                    } else {
                        file = file3;
                        vn9Var = vn9Var2;
                        try {
                            try {
                                File file4 = vn9Var.a;
                                long j = bp9Var.W;
                                if (j <= 0) {
                                    j = bp9Var.N;
                                }
                                bp9Var.d(yo9Var, file4, j, true);
                            } catch (Exception e) {
                                e = e;
                                bp9Var.i.post(new no9(bp9Var, e, (byte) 0));
                                if (file != null) {
                                    t8i.c(file);
                                }
                                if (z) {
                                    file2 = vn9Var.a;
                                    t8i.c(file2);
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (file != null) {
                                t8i.c(file);
                            }
                            if (z) {
                                t8i.c(vn9Var.a);
                            }
                            throw th;
                        }
                    }
                    bp9Var.d0 = null;
                    if (file != null) {
                        t8i.c(file);
                    }
                } catch (Exception e2) {
                    e = e2;
                    file = file3;
                    vn9Var = vn9Var2;
                } catch (Throwable th2) {
                    th = th2;
                    file = file3;
                    vn9Var = vn9Var2;
                    if (file != null) {
                    }
                    if (z) {
                    }
                    throw th;
                }
                if (z) {
                    file2 = vn9Var.a;
                    t8i.c(file2);
                    return;
                }
                return;
            case 2:
                u6a u6aVar = (u6a) this.e;
                boolean z3 = this.b;
                a9c a9cVar = (a9c) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z4 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i2 = this.d;
                u6aVar.getMessagesController().Z(arrayList, null, null, a9cVar.dialog_id, false, z4 ? 1 : 0, false, 0L, null, 0, !z4 && z3, (!z3 || a9cVar == null) ? 0 : a9cVar.id);
                u6aVar.getMessagesController().E5(z3 ? 1 : 0, a9cVar.dialog_id, arrayList2);
                u6aVar.getMediaDataController().y0(a9cVar.dialog_id);
                u6aVar.c0(i2);
                u6aVar.h0(i2, z4);
                return;
            default:
                e61 e61Var = (e61) this.e;
                ny0[] ny0VarArr = (ny0[]) this.h;
                int i3 = this.d;
                boolean z5 = this.b;
                iyc iycVar = (iyc) this.n;
                boolean z6 = this.c;
                TLObject tLObject = (TLObject) this.f;
                e61Var.setLoading(false);
                ny0 ny0Var = ny0VarArr[0];
                if (ny0Var != null) {
                    ny0Var.dismiss();
                }
                nva.v(i3, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    d41.b0(T).V(Collections.singletonList(tLObject), md6.M0(2131744411, null), pm.X2((!z5 || TextUtils.isEmpty(iycVar.title)) ? (!z6 || TextUtils.isEmpty(iycVar.title)) ? md6.a0(null, null, 2131744410, md6.u(iycVar.until_date, false)) : md6.a0(null, null, 2131744413, md6.u(iycVar.until_date, false), iycVar.title) : md6.a0(null, null, 2131744414, md6.u(iycVar.until_date, false), iycVar.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ in7(eo7 eo7Var, TLObject tLObject, ao7 ao7Var, int i, boolean z, String str, boolean z2) {
        this.e = eo7Var;
        this.f = tLObject;
        this.h = ao7Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public /* synthetic */ in7(bp9 bp9Var, vn9 vn9Var, boolean z, File file, boolean z2, int i, yo9 yo9Var) {
        this.e = bp9Var;
        this.f = vn9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = yo9Var;
    }

    public /* synthetic */ in7(u6a u6aVar, boolean z, a9c a9cVar, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = u6aVar;
        this.b = z;
        this.f = a9cVar;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
