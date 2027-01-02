// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ v0b(gre greVar, int i, ArrayList arrayList, xj6 xj6Var, xj6 xj6Var2) {
        this.a = (byte) 2;
        this.c = greVar;
        this.b = i;
        this.e = arrayList;
        this.d = xj6Var;
        this.f = xj6Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                e1b e1bVar = (e1b) this.c;
                int i = this.b;
                List list = (List) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                rc8 rc8Var = (rc8) this.f;
                if (e1bVar.M != null && !e1bVar.H) {
                    Matrix matrix = new Matrix();
                    matrix.postScale(1.0f / e1bVar.M.getWidth(), 1.0f / e1bVar.M.getHeight());
                    matrix.postTranslate(-0.5f, -0.5f);
                    matrix.postRotate(i);
                    matrix.postTranslate(0.5f, 0.5f);
                    int i2 = (i / 90) % 2;
                    Bitmap bitmap = e1bVar.M;
                    if (i2 != 0) {
                        matrix.postScale(bitmap.getHeight(), e1bVar.M.getWidth());
                    } else {
                        matrix.postScale(bitmap.getWidth(), e1bVar.M.getHeight());
                    }
                    if (list.isEmpty()) {
                        b1b b1bVar = new b1b(e1bVar);
                        b1bVar.h.set(0.0f, 0.0f, e1bVar.M.getWidth(), e1bVar.M.getHeight());
                        b1bVar.i.set(b1bVar.h);
                        matrix.mapRect(b1bVar.i);
                        b1bVar.c = i;
                        Bitmap e = e1bVar.e(0, 0, e1bVar.M, false);
                        b1bVar.d = e;
                        if (e == null) {
                            xc4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                            break;
                        } else {
                            b1bVar.f = b1bVar.g();
                            e1b.d(b1bVar, e1bVar.a0, e1bVar.b0);
                            e1bVar.S = b1bVar.j;
                            e1bVar.T = b1bVar.k;
                            arrayList.add(b1bVar);
                            pm.h3(new fqa((Object) e1bVar, (Object) arrayList, (Object) rc8Var, (Object) b1bVar, (byte) 8));
                            e1bVar.I = b1bVar;
                            e1bVar.H = true;
                            e1bVar.y = false;
                            break;
                        }
                    } else {
                        for (int i3 = 0; i3 < list.size(); i3++) {
                            d1b d1bVar = (d1b) list.get(i3);
                            b1b b1bVar2 = new b1b(e1bVar);
                            b1bVar2.h.set(d1bVar.b, d1bVar.c, r10 + d1bVar.d, r12 + d1bVar.e);
                            b1bVar2.i.set(b1bVar2.h);
                            matrix.mapRect(b1bVar2.i);
                            b1bVar2.c = i;
                            Bitmap e2 = e1bVar.e(d1bVar.b, d1bVar.c, d1bVar.a, false);
                            b1bVar2.d = e2;
                            if (e2 != null) {
                                b1bVar2.f = b1bVar2.g();
                                e1b.d(b1bVar2, e1bVar.a0, e1bVar.b0);
                                e1bVar.S = b1bVar2.j;
                                e1bVar.T = b1bVar2.k;
                                arrayList.add(b1bVar2);
                            }
                        }
                        e1bVar.I = null;
                        e1bVar.H = true;
                        e1bVar.y = false;
                        pm.h3(new npa((Object) e1bVar, (Object) arrayList, (byte) 21));
                        break;
                    }
                }
                break;
            case 1:
                ((j5b) this.c).m(this.b, (b5b) this.d, (qg2) this.e, ((String[]) this.f)[0]);
                break;
            case 2:
                gre greVar = (gre) this.c;
                int i4 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                xj6 xj6Var = (xj6) this.d;
                xj6 xj6Var2 = (xj6) this.f;
                ArrayList arrayList3 = greVar.o;
                xj6 xj6Var3 = greVar.i;
                xj6 xj6Var4 = greVar.h;
                ArrayList arrayList4 = greVar.g;
                if (i4 == greVar.c) {
                    arrayList4.clear();
                    arrayList4.addAll(arrayList2);
                    xj6Var4.b();
                    for (int i5 = 0; i5 < xj6Var.m(); i5++) {
                        xj6Var4.k(xj6Var.j(i5), (w8d) xj6Var.n(i5));
                    }
                    xj6Var3.b();
                    for (int i6 = 0; i6 < xj6Var2.m(); i6++) {
                        xj6Var3.k(xj6Var2.j(i6), (jlb) xj6Var2.n(i6));
                    }
                    greVar.e = true;
                    greVar.f = false;
                    if (greVar.d == 0 && !arrayList4.isEmpty()) {
                        greVar.d = ((Long) arrayList4.get(0)).longValue();
                    }
                    ArrayList arrayList5 = new ArrayList(arrayList3);
                    arrayList3.clear();
                    for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                        fre freVar = (fre) arrayList5.get(i7);
                        greVar.c(freVar.a, freVar.b);
                    }
                    break;
                }
                break;
            case 3:
                c cVar = (c) this.c;
                pr4 pr4Var = (pr4) this.d;
                int i8 = this.b;
                String str = (String) this.e;
                rl0 rl0Var = (rl0) this.f;
                if (cVar.R() && !pr4Var.L) {
                    ajf.c(i8, str, pr4Var, rl0Var);
                    break;
                }
                break;
            case 4:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$36((TLObject) this.d, this.b, (String) this.e, (bvb) this.f);
                break;
            default:
                int[] iArr = (int[]) this.c;
                int i9 = this.b;
                md0 md0Var = (md0) this.d;
                w8d w8dVar = (w8d) this.e;
                vf0 vf0Var = (vf0) this.f;
                iArr[0] = i9;
                md0Var.p(w8dVar);
                vf0Var.h(w8dVar, md0Var);
                break;
        }
    }

    public /* synthetic */ v0b(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = str;
        this.f = obj3;
    }

    public /* synthetic */ v0b(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
