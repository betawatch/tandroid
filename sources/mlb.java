// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mlb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mlb(hmd hmdVar, int i, ArrayList arrayList, dv6 dv6Var, dv6 dv6Var2) {
        this.a = (byte) 2;
        this.c = hmdVar;
        this.b = i;
        this.e = arrayList;
        this.d = dv6Var;
        this.f = dv6Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                vlb vlbVar = (vlb) this.c;
                int i = this.b;
                List list = (List) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                wp8 wp8Var = (wp8) this.f;
                if (vlbVar.M != null && !vlbVar.H) {
                    Matrix matrix = new Matrix();
                    matrix.postScale(1.0f / vlbVar.M.getWidth(), 1.0f / vlbVar.M.getHeight());
                    matrix.postTranslate(-0.5f, -0.5f);
                    matrix.postRotate(i);
                    matrix.postTranslate(0.5f, 0.5f);
                    int i2 = (i / 90) % 2;
                    Bitmap bitmap = vlbVar.M;
                    if (i2 != 0) {
                        matrix.postScale(bitmap.getHeight(), vlbVar.M.getWidth());
                    } else {
                        matrix.postScale(bitmap.getWidth(), vlbVar.M.getHeight());
                    }
                    if (list.isEmpty()) {
                        slb slbVar = new slb(vlbVar);
                        slbVar.h.set(0.0f, 0.0f, vlbVar.M.getWidth(), vlbVar.M.getHeight());
                        slbVar.i.set(slbVar.h);
                        matrix.mapRect(slbVar.i);
                        slbVar.c = i;
                        Bitmap e = vlbVar.e(0, 0, vlbVar.M, false);
                        slbVar.d = e;
                        if (e == null) {
                            lk4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                            break;
                        } else {
                            slbVar.f = slbVar.g();
                            vlb.d(slbVar, vlbVar.a0, vlbVar.b0);
                            vlbVar.S = slbVar.j;
                            vlbVar.T = slbVar.k;
                            arrayList.add(slbVar);
                            an.h3(new nab((Object) vlbVar, (Object) arrayList, (Object) wp8Var, (Object) slbVar, (byte) 7));
                            vlbVar.I = slbVar;
                            vlbVar.H = true;
                            vlbVar.y = false;
                            break;
                        }
                    } else {
                        for (int i3 = 0; i3 < list.size(); i3++) {
                            ulb ulbVar = (ulb) list.get(i3);
                            slb slbVar2 = new slb(vlbVar);
                            slbVar2.h.set(ulbVar.b, ulbVar.c, r10 + ulbVar.d, r12 + ulbVar.e);
                            slbVar2.i.set(slbVar2.h);
                            matrix.mapRect(slbVar2.i);
                            slbVar2.c = i;
                            Bitmap e2 = vlbVar.e(ulbVar.b, ulbVar.c, ulbVar.a, false);
                            slbVar2.d = e2;
                            if (e2 != null) {
                                slbVar2.f = slbVar2.g();
                                vlb.d(slbVar2, vlbVar.a0, vlbVar.b0);
                                vlbVar.S = slbVar2.j;
                                vlbVar.T = slbVar2.k;
                                arrayList.add(slbVar2);
                            }
                        }
                        vlbVar.I = null;
                        vlbVar.H = true;
                        vlbVar.y = false;
                        an.h3(new uab((Object) vlbVar, (Object) arrayList, (byte) 16));
                        break;
                    }
                }
                break;
            case 1:
                ((kqb) this.c).k(this.b, (dqb) this.d, (s63) this.e, ((String[]) this.f)[0]);
                break;
            case 2:
                hmd hmdVar = (hmd) this.c;
                int i4 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                dv6 dv6Var = (dv6) this.d;
                dv6 dv6Var2 = (dv6) this.f;
                ArrayList arrayList3 = hmdVar.o;
                dv6 dv6Var3 = hmdVar.i;
                dv6 dv6Var4 = hmdVar.h;
                ArrayList arrayList4 = hmdVar.g;
                if (i4 == hmdVar.c) {
                    arrayList4.clear();
                    arrayList4.addAll(arrayList2);
                    dv6Var4.b();
                    for (int i5 = 0; i5 < dv6Var.m(); i5++) {
                        dv6Var4.k(dv6Var.j(i5), (TLRPC.User) dv6Var.n(i5));
                    }
                    dv6Var3.b();
                    for (int i6 = 0; i6 < dv6Var2.m(); i6++) {
                        dv6Var3.k(dv6Var2.j(i6), (TLRPC.Chat) dv6Var2.n(i6));
                    }
                    hmdVar.e = true;
                    hmdVar.f = false;
                    if (hmdVar.d == 0 && !arrayList4.isEmpty()) {
                        hmdVar.d = ((Long) arrayList4.get(0)).longValue();
                    }
                    ArrayList arrayList5 = new ArrayList(arrayList3);
                    arrayList3.clear();
                    for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                        fmd fmdVar = (fmd) arrayList5.get(i7);
                        hmdVar.c(fmdVar.a, fmdVar.b);
                    }
                    break;
                }
                break;
            case 3:
                c cVar = (c) this.c;
                vz4 vz4Var = (vz4) this.d;
                int i8 = this.b;
                String str = (String) this.e;
                wm0 wm0Var = (wm0) this.f;
                if (cVar.R() && !vz4Var.L) {
                    gfe.c(i8, str, vz4Var, wm0Var);
                    break;
                }
                break;
            case 4:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$36((TLObject) this.d, this.b, (String) this.e, (TLRPC.TL_error) this.f);
                break;
            default:
                int[] iArr = (int[]) this.c;
                int i9 = this.b;
                je0 je0Var = (je0) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                vg0 vg0Var = (vg0) this.f;
                iArr[0] = i9;
                je0Var.q(user);
                vg0Var.g(user, je0Var);
                break;
        }
    }

    public /* synthetic */ mlb(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = str;
        this.f = obj3;
    }

    public /* synthetic */ mlb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
