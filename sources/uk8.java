// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uk8 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uk8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        fu9 fu9Var = (fu9) this.b;
        fu9Var.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        fu9Var.e = paint;
        Bitmap bitmap = fu9Var.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        fu9Var.d = bitmapShader;
        paint.setShader(bitmapShader);
        fu9Var.f = new Matrix();
        j25 j25Var = fu9Var.h;
        j25Var.b((Bitmap) obj2);
        mm0.d(j25Var, fu9Var.s);
        ViewGroup viewGroup = fu9Var.H;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        m1a m1aVar = (m1a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        l1a l1aVar = m1aVar.a2;
        l1a l1aVar2 = m1aVar.Z1;
        w8d w8dVar = m1aVar.S1;
        l1a l1aVar3 = m1aVar.Y1;
        if (l1aVar3 != null) {
            ArrayList arrayList2 = l1aVar3.d;
            if (l1aVar2 != null) {
                ArrayList arrayList3 = l1aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(yhf.h(m1aVar.a).e()));
                arrayList.add(zef.G(3, pm.M(64.0f)));
                int i = 29;
                if (l1aVar != null && !TextUtils.isEmpty(l1aVar.c.q)) {
                    ArrayList arrayList4 = l1aVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(pth.d(tLObject)))) {
                            hashSet.add(Long.valueOf(pth.d(tLObject)));
                            zef x = zef.x(tLObject);
                            x.N(pth.d(tLObject) == pth.d(m1aVar.U1));
                            arrayList.add(x);
                        }
                    }
                    if (l1aVar.f) {
                        arrayList.add(zef.p(29));
                        arrayList.add(zef.p(29));
                        arrayList.add(zef.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(zef.k(m1aVar.X1));
                        return;
                    }
                    return;
                }
                if (w8dVar != null) {
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (pth.d((TLObject) obj4) == pth.d(w8dVar)) {
                            if (!hashSet.contains(Long.valueOf(pth.d(w8dVar)))) {
                                arrayList.add(zef.s(md6.M0(lc2.V(m1aVar.R1) ? 2131752453 : 2131749141, null)));
                                hashSet.add(Long.valueOf(pth.d(w8dVar)));
                                zef x2 = zef.x(w8dVar);
                                x2.N(pth.d(w8dVar) == pth.d(m1aVar.U1));
                                arrayList.add(x2);
                                z = false;
                            }
                        }
                    }
                }
                z = true;
                int size3 = arrayList2.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj5 = arrayList2.get(i4);
                    i4++;
                    TLObject tLObject2 = (TLObject) obj5;
                    int i5 = i;
                    if (!hashSet.contains(Long.valueOf(pth.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(zef.s(md6.M0(lc2.V(m1aVar.R1) ? 2131752453 : 2131749141, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(pth.d(tLObject2)));
                        zef x3 = zef.x(tLObject2);
                        x3.N(pth.d(tLObject2) == pth.d(m1aVar.U1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (l1aVar3.f) {
                    arrayList.add(zef.p(i6));
                    arrayList.add(zef.p(i6));
                    arrayList.add(zef.p(i6));
                }
                if (w8dVar == null || hashSet.contains(Long.valueOf(pth.d(w8dVar)))) {
                    z2 = true;
                } else {
                    arrayList.add(zef.s(md6.M0(lc2.V(m1aVar.R1) ? 2131752213 : 2131749070, null)));
                    hashSet.add(Long.valueOf(pth.d(w8dVar)));
                    zef x4 = zef.x(w8dVar);
                    x4.N(pth.d(w8dVar) == pth.d(m1aVar.U1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(pth.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(zef.s(md6.M0(lc2.V(m1aVar.R1) ? 2131752213 : 2131749070, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(pth.d(tLObject3)));
                        zef x5 = zef.x(tLObject3);
                        x5.N(pth.d(tLObject3) == pth.d(m1aVar.U1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !l1aVar2.f) {
                    return;
                }
                arrayList.add(zef.p(i6));
                arrayList.add(zef.p(i6));
                arrayList.add(zef.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        l1a l1aVar = (l1a) this.b;
        ArrayList arrayList = l1aVar.e;
        khd khdVar = (khd) obj;
        bvb bvbVar = (bvb) obj2;
        int i = l1aVar.a;
        ArrayList arrayList2 = l1aVar.d;
        int i2 = 0;
        if (bvbVar != null) {
            if (l1aVar.r) {
                arrayList2.clear();
                l1aVar.r = false;
            }
            l1aVar.h = true;
            l1aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        rd7.w1(i).o4(khdVar.users, false);
        rd7.w1(i).h4(khdVar.chats, false);
        if (l1aVar.r) {
            arrayList2.clear();
            l1aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = khdVar.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject f2 = rd7.w1(i).f2(pth.n(channelParticipant.peer));
            if (f2 != null) {
                arrayList2.add(f2);
            }
        }
        if (khdVar.participants.size() < 30) {
            l1aVar.h = true;
        }
        l1aVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        s1a s1aVar = (s1a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        eva evaVar = s1aVar.S1;
        if (evaVar == null) {
            return;
        }
        ArrayList arrayList2 = evaVar.l;
        arrayList.add(zef.F(pm.M(16.0f)));
        if (evaVar.i && arrayList2.isEmpty()) {
            zef q = zef.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            zef q2 = zef.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            zef q3 = zef.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            zef q4 = zef.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            zef q5 = zef.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            zef q6 = zef.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            zef q7 = zef.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            zef q8 = zef.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            zef q9 = zef.q(9, 34);
            q9.v = 1;
            arrayList.add(q9);
        } else {
            int size = arrayList2.size();
            int i = 0;
            int i2 = 3;
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                btc btcVar = (btc) obj3;
                if (!btcVar.collection_id.contains(Integer.valueOf(s1aVar.R1))) {
                    zef j = a05.j(btcVar, true, false);
                    HashSet hashSet = s1aVar.T1;
                    int i4 = btcVar.msg_id;
                    j.N(hashSet.contains(Long.valueOf(i4 == 0 ? btcVar.saved_id : i4)));
                    j.v = 1;
                    arrayList.add(j);
                    i2--;
                    if (i2 == 0) {
                        i2 = 3;
                    }
                }
            }
            if (evaVar.i || !evaVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    zef q10 = zef.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(zef.F(pm.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        i0d i0dVar;
        v1a v1aVar = (v1a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = v1aVar.V1;
        g3b g3bVar = v1aVar.T1;
        if (g3bVar == null) {
            return;
        }
        arrayList.add(zef.F(pm.M(16.0f)));
        ArrayList arrayList2 = g3bVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            n57 n57Var = (n57) obj3;
            int i5 = k5b.c;
            zef M = zef.M(k5b.class);
            M.v = 1;
            M.A = 0;
            M.H = n57Var;
            M.C = (n57Var == null || (i0dVar = n57Var.l) == null) ? -1L : i0dVar.id;
            M.f = true;
            M.w = i;
            M.N(v1aVar.U1.containsKey(Integer.valueOf(n57Var.j1())));
            M.v = 1;
            arrayList.add(M);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (g3bVar.k() || !g3bVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                zef q = zef.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(zef.F(pm.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        u6a u6aVar = (u6a) this.b;
        k8d k8dVar = (k8d) obj;
        if (k8dVar != null) {
            u6aVar.getMessagesController().d4(k8dVar, false);
        }
    }

    private final void h(Object obj, Object obj2) {
        zoa zoaVar = (zoa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LinearLayout linearLayout = zoaVar.S1;
        if (linearLayout != null) {
            arrayList.add(zef.k(linearLayout));
        }
        LinearLayout linearLayout2 = zoaVar.T1;
        if (linearLayout2 != null) {
            arrayList.add(zef.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        mpa mpaVar = (mpa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = mpaVar.X1;
        boolean z = mpaVar.o2;
        yf0 yf0Var = mpaVar.a2;
        ArrayList arrayList3 = mpaVar.V1;
        ArrayList arrayList4 = mpaVar.U1;
        yf0 yf0Var2 = mpaVar.Z1;
        yf0 yf0Var3 = mpaVar.Y1;
        ArrayList arrayList5 = mpaVar.W1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(zef.F(pm.M(315.0f)));
        int i = 0;
        yf0Var3.a = 0;
        yf0Var3.e();
        yf0Var2.a = 0;
        yf0Var2.e();
        yf0Var.a = 0;
        yf0Var.e();
        int i2 = mpaVar.d2.s;
        if (i2 == 0) {
            arrayList.add(zef.g(pm.X2(md6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(jpa.i(i2, new ipa((qwc) yf0Var3.e(), (wwc) yf0Var2.e(), (swc) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(zef.g(pm.X2(md6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(jpa.i(i2, new ipa((qwc) yf0Var3.e(), (wwc) yf0Var2.e(), (swc) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(zef.g(pm.X2(md6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(jpa.i(i2, new ipa((qwc) obj5, (wwc) yf0Var2.e(), (swc) yf0Var.e())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(zef.g(pm.X2(md6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(jpa.i(i2, new ipa((qwc) yf0Var3.e(), (wwc) obj6, (swc) yf0Var.e())));
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((oxa) this.b).N0((ArrayList) obj, (jgf) obj2);
    }

    private final void k(Object obj, Object obj2) {
        zwa zwaVar = (zwa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(zef.k(zwaVar.R1));
        arrayList.add(zef.v(md6.M0(2131743565, null)));
        ArrayList r = nva.v(zwaVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(zef.p(31));
            arrayList.add(zef.p(31));
            arrayList.add(zef.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                dyc dycVar = (dyc) r.get(i3);
                if (zwaVar.W1 || !dycVar.extended) {
                    int i4 = i2 + 1;
                    int i5 = axa.b;
                    zef M = zef.M(axa.class);
                    M.d = i3;
                    M.A = i2;
                    long j = dycVar.stars;
                    M.C = j;
                    M.m = md6.H(' ', "StarsCount", (int) j);
                    M.n = dycVar.loadingStorePrice ? null : vj0.h().e(dycVar.amount, dycVar.currency);
                    M.H = dycVar;
                    arrayList.add(M);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = zwaVar.W1;
            if (!z && i > 0) {
                String M0 = md6.M0(z ? 2131747377 : 2131747368, null);
                boolean z2 = !zwaVar.W1;
                int i6 = wwa.b;
                zef M2 = zef.M(wwa.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = z2;
                M2.r = true;
                arrayList.add(M2);
            }
        }
        arrayList.add(zef.k(zwaVar.S1));
    }

    private final void l(Object obj, Object obj2) {
        dxa dxaVar = (dxa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = dxaVar.R1;
        ls0 ls0Var = dxaVar.S1;
        arrayList.add(zef.m(ls0Var));
        boolean z = dxaVar.X1;
        if (z) {
            arrayList.add(zef.v(md6.M0(2131743565, null)));
        }
        ArrayList w = nva.v(dxaVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(zef.p(31));
                arrayList.add(zef.p(31));
                arrayList.add(zef.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    myc mycVar = (myc) w.get(i4);
                    if (mycVar.stars >= j) {
                        if (mycVar.extended && !dxaVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(axa.i(i4, i3, mycVar));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(zef.k(ls0Var));
                    arrayList.add(zef.v(md6.M0(2131743565, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        myc mycVar2 = (myc) w.get(i6);
                        if (mycVar2.stars >= j) {
                            arrayList.add(axa.i(i6, i3, mycVar2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(axa.i(i7, i3, (myc) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = dxaVar.Z1;
                        if (!z3 && i2 > 0) {
                            String M0 = md6.M0(z3 ? 2131747377 : 2131747368, null);
                            boolean z4 = !dxaVar.Z1;
                            int i8 = wwa.b;
                            zef M = zef.M(wwa.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = z4;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        dxaVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = dxaVar.Z1;
                    if (!z5 && i2 > 0) {
                        String M02 = md6.M0(z5 ? 2131747377 : 2131747368, null);
                        boolean z6 = !dxaVar.Z1;
                        int i9 = wwa.b;
                        zef M2 = zef.M(wwa.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = z6;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(axa.i(i10, i3, (myc) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(zef.k(dxaVar.T1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02ac  */
    @Override // qjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        float f;
        int i;
        ArrayList arrayList;
        int i2;
        ArrayList arrayList2;
        boolean z;
        int i3;
        gh9 gh9Var;
        int i4 = -1;
        int i5 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList3 = (ArrayList) obj;
                hza hzaVar = ((vk8) this.b).S1;
                if (hzaVar != null) {
                    arrayList3.add(zef.F(pm.M(12.0f)));
                    arrayList3.add(zef.h(0, 0, hzaVar));
                    break;
                }
                break;
            case 1:
                ((x0) this.b).a((zsd) obj);
                break;
            case 2:
                ql8 ql8Var = (ql8) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                String M0 = md6.M0(2131754229, null);
                zef zefVar = new zef(2);
                zefVar.m = M0;
                zefVar.k = R.raw.bubble;
                arrayList4.add(zefVar);
                zef i6 = zef.i(1, md6.M0(2131754230, null));
                i6.N(ql8Var.n);
                arrayList4.add(i6);
                arrayList4.add(zef.D(2, null));
                if (ql8Var.n) {
                    arrayList4.add(zef.v(md6.M0(2131746408, null)));
                    int[] a = lla.a(new int[]{0, 10, 50, 100, jq7.d3, jq7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) ql8Var.getMessagesController().r4.Z1.f());
                    r28 r28Var = new r28((byte) 13);
                    kla klaVar = new kla();
                    klaVar.c = a;
                    klaVar.d = (byte) 20;
                    klaVar.e = r28Var;
                    ql8Var.b.d((int) Utilities.k(ql8Var.r, 10000L, 0L), klaVar, new w57(ql8Var, (byte) 18));
                    arrayList4.add(zef.j(3, ql8Var.b));
                    arrayList4.add(zef.D(4, ql8Var.r > 0 ? ql8Var.g0() : null));
                    jlb O0 = ql8Var.getMessagesController().O0(Long.valueOf(ql8Var.a));
                    if (O0 != null && !TextUtils.isEmpty(lc2.K(false, O0))) {
                        ql8Var.c.setLink(ql8Var.getMessagesController().S2 + "/" + lc2.K(false, O0) + "?direct");
                        arrayList4.add(zef.v(md6.M0(2131752318, null)));
                        arrayList4.add(zef.j(5, ql8Var.c));
                        break;
                    }
                }
                break;
            case 3:
                ul8 ul8Var = (ul8) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = ul8Var.e;
                ArrayList arrayList7 = ul8Var.n;
                if (ul8Var.d == null) {
                    arrayList5.add(zef.q(-1, 7));
                    arrayList5.add(zef.q(-2, 7));
                    arrayList5.add(zef.q(-3, 7));
                    ul8Var.U = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(ul8Var.x);
                    if (isEmpty) {
                        if (!arrayList6.isEmpty()) {
                            arrayList5.add(zef.s(md6.M0(2131745251, null)));
                        }
                        int size = arrayList6.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj3 = arrayList6.get(i7);
                            i7++;
                            zef zefVar2 = new zef(33);
                            zefVar2.H = (n57) obj3;
                            arrayList5.add(zefVar2);
                        }
                    } else {
                        if (!arrayList7.isEmpty()) {
                            arrayList5.add(zef.s(md6.M0(2131745252, null)));
                        }
                        int size2 = arrayList7.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj4 = arrayList7.get(i8);
                            i8++;
                            zef zefVar3 = new zef(33);
                            zefVar3.H = (n57) obj4;
                            arrayList5.add(zefVar3);
                        }
                    }
                    if (ul8Var.w || ((ul8Var.Q && !ul8Var.R) || (!isEmpty && !arrayList7.isEmpty() && !ul8Var.s))) {
                        arrayList5.add(zef.q(ul8Var.P * 3, 7));
                        arrayList5.add(zef.q((ul8Var.P * 3) + 1, 7));
                        arrayList5.add(zef.q((ul8Var.P * 3) + 2, 7));
                    }
                    ul8Var.U = arrayList5.isEmpty();
                    break;
                }
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                ned nedVar = (ned) obj;
                if (nedVar != null) {
                    privacySettingsActivity.e = nedVar.passkeys;
                    privacySettingsActivity.N0(true);
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                RectF rectF = ProfileActivity.o7;
                j25 j25Var = profileActivity.f7;
                j25Var.b((Bitmap) obj2);
                mm0.d(j25Var, profileActivity.fragmentView);
                profileActivity.g7.d();
                break;
            case 6:
                uv8 uv8Var = (uv8) this.b;
                ArrayList arrayList8 = (ArrayList) obj;
                ave aveVar = uv8Var.c;
                cfa cfaVar = uv8Var.a;
                eva evaVar = uv8Var.e;
                if (evaVar != null) {
                    if ((!evaVar.e || evaVar.g != 783) && evaVar.l.size() <= 0) {
                        eva evaVar2 = uv8Var.e;
                        if (evaVar2.j && !evaVar2.i) {
                        }
                    }
                    eva evaVar3 = uv8Var.e;
                    int max = Math.max(1, (evaVar3 == null || (i = evaVar3.n) == 0) ? 3 : Math.min(3, i));
                    eva evaVar4 = uv8Var.e;
                    if (evaVar4 != null) {
                        ArrayList arrayList9 = evaVar4.l;
                        int size3 = arrayList9.size();
                        int i9 = 3;
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj5 = arrayList9.get(i10);
                            i10++;
                            btc btcVar = (btc) obj5;
                            zef j = a05.j(btcVar, false, uv8Var.d);
                            j.h = uv8Var.h && (uv8Var.e != cfaVar.d || btcVar.pinned_to_top);
                            arrayList8.add(j);
                            i9--;
                            if (i9 == 0) {
                                i9 = 3;
                            }
                        }
                        f = 12.0f;
                        eva evaVar5 = uv8Var.e;
                        if (evaVar5.i || !evaVar5.j) {
                            int i11 = 0;
                            while (true) {
                                if (i11 < (i9 <= 0 ? 3 : i9)) {
                                    i11++;
                                    zef q = zef.q(i11, 34);
                                    q.v = 1;
                                    arrayList8.add(q);
                                }
                            }
                        }
                    } else {
                        f = 12.0f;
                    }
                    if (cfaVar.d == uv8Var.e) {
                        arrayList8.add(zef.F(pm.M(20.0f)));
                        if (cfaVar.c == yhf.h(uv8Var.b).e()) {
                            int i12 = eve.t6;
                            int u0 = eve.u0(i12, aveVar);
                            String M02 = md6.M0(2131746202, null);
                            int M = pm.M(24.0f);
                            int i13 = vv8.b;
                            zef M2 = zef.M(vv8.class);
                            M2.m = M02;
                            M2.A = 17;
                            M2.C = u0;
                            M2.B = 14.0f;
                            M2.i = M;
                            M2.k = 0;
                            M2.r = false;
                            M2.H = aveVar;
                            M2.I = Integer.valueOf(i12);
                            arrayList8.add(M2);
                        }
                        arrayList8.add(zef.F(pm.M(82.0f)));
                    } else if (!arrayList8.isEmpty()) {
                        arrayList8.add(zef.F(pm.M(82.0f)));
                    }
                    if (!arrayList8.isEmpty()) {
                        arrayList8.add(0, zef.F(pm.M(uv8Var.M ? 42.0f : f)));
                    }
                    if (uv8Var.f.getSpanCount() != max) {
                        pm.h3(new hv8(uv8Var, max, (byte) 1));
                    }
                    cfaVar.s();
                    cfaVar.post(new bv8(cfaVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                lx8 lx8Var = (lx8) this.b;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!lx8Var.W && !lx8Var.V) {
                    lx8Var.K = bitmap;
                    lx8Var.n.invalidate();
                    lx8Var.d();
                    lx8Var.I.b(bitmap2);
                    lx8Var.h.post(new hx8(lx8Var, (byte) 0));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                g09 g09Var = (g09) this.b;
                pvc pvcVar = (pvc) obj;
                ArrayList arrayList10 = (ArrayList) g09Var.e;
                g09Var.a = false;
                if (pvcVar instanceof qvc) {
                    qvc qvcVar = (qvc) pvcVar;
                    g09Var.d = qvcVar;
                    try {
                        SerializedData serializedData = new SerializedData(qvcVar.getObjectSize());
                        ((qvc) g09Var.d).serializeToStream(serializedData);
                        rd7.w1(g09Var.c).d4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
                g09Var.b = pvcVar != null;
                ArrayList arrayList11 = new ArrayList(arrayList10);
                arrayList10.clear();
                int size4 = arrayList11.size();
                int i14 = 0;
                while (i14 < size4) {
                    Object obj6 = arrayList11.get(i14);
                    i14++;
                    ((Runnable) obj6).run();
                }
                break;
            case 9:
                hc9 hc9Var = (hc9) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                ogf ogfVar = hc9Var.f;
                ic9 ic9Var = hc9Var.w;
                ArrayList arrayList13 = ic9Var.q1;
                up0 up0Var = hc9Var.h;
                if (up0Var.getMeasuredHeight() <= 0) {
                    up0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(120.0f), TLObject.FLAG_31));
                }
                zef F = zef.F(up0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList12.add(F);
                int measuredHeight = (int) ((up0Var.getMeasuredHeight() / pm.p) + 0.0f);
                rhd rhdVar = hc9Var.b;
                if (rhdVar != null || hc9Var.c != null || hc9Var.d != null) {
                    if (rhdVar != null || hc9Var.c != null) {
                        Context context = hc9Var.getContext();
                        int i15 = eve.F6;
                        int i16 = ic9.u1;
                        bh5 bh5Var = new bh5(context, i15, 21, 0, 0, false, false, ic9Var.K0);
                        rhd rhdVar2 = hc9Var.b;
                        if (rhdVar2 != null) {
                            bh5Var.setText(rhdVar2.title);
                        } else {
                            crc crcVar = hc9Var.c;
                            if (crcVar != null) {
                                bh5Var.setText(crcVar.title);
                            }
                        }
                        fwe.h(eve.b5, ic9Var.K0, bh5Var);
                        zef k = zef.k(bh5Var);
                        k.d = -2;
                        arrayList12.add(k);
                        measuredHeight += 40;
                    }
                    if (hc9Var.b != null) {
                        for (int i17 = 0; i17 < hc9Var.b.options.size(); i17++) {
                            zef zefVar4 = new zef(30);
                            zefVar4.m = hc9Var.b.options.get(i17).text;
                            zefVar4.k = R.drawable.msg_arrowright;
                            zefVar4.d = i17;
                            arrayList12.add(zefVar4);
                            measuredHeight += 50;
                        }
                    } else if (hc9Var.c != null) {
                        for (int i18 = 0; i18 < hc9Var.c.options.size(); i18++) {
                            zef zefVar5 = new zef(30);
                            zefVar5.m = hc9Var.c.options.get(i18).text;
                            zefVar5.k = R.drawable.msg_arrowright;
                            zefVar5.d = i18;
                            arrayList12.add(zefVar5);
                            measuredHeight += 50;
                        }
                    } else if (hc9Var.d != null) {
                        if (hc9Var.n == null) {
                            Context context2 = hc9Var.getContext();
                            int i19 = ic9.u1;
                            ef1 ef1Var = new ef1(hc9Var, context2, ic9Var.K0);
                            hc9Var.n = ef1Var;
                            ef1Var.setShowLimitWhenNear(100);
                        }
                        hc9Var.n.d.setHint(md6.M0(hc9Var.d.optional ? 2131745765 : 2131745771, null));
                        zef k2 = zef.k(hc9Var.n);
                        k2.d = -3;
                        arrayList12.add(k2);
                        long j2 = ic9Var.s1;
                        if (arrayList13 != null && !arrayList13.isEmpty()) {
                            arrayList12.add(zef.E(md6.M0(arrayList13.size() > 1 ? 2131745767 : 2131745770, null)));
                        } else if (pth.D(j2)) {
                            arrayList12.add(zef.E(md6.M0(2131745766, null)));
                        } else if (lc2.V(rd7.w1(ic9Var.a).O0(Long.valueOf(-j2)))) {
                            arrayList12.add(zef.E(md6.M0(2131745769, null)));
                        } else {
                            arrayList12.add(zef.E(md6.M0(2131745768, null)));
                        }
                        if (hc9Var.r == null) {
                            e61 e61Var = new e61(ic9Var.K0, hc9Var.getContext(), true);
                            hc9Var.s = e61Var;
                            e61Var.i(md6.M0(2131745764, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(hc9Var.getContext());
                            hc9Var.r = frameLayout;
                            fwe.h(eve.b5, ic9Var.K0, frameLayout);
                            hc9Var.r.addView(hc9Var.s, f2i.d(-1, 48.0f, jq7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(hc9Var.getContext());
                            fwe.h(eve.X6, ic9Var.K0, view);
                            hc9Var.r.addView(view, f2i.a(-1.0f, 1.0f / pm.p, 48));
                        }
                        hc9Var.s.setEnabled(hc9Var.d.optional || !TextUtils.isEmpty(hc9Var.n.getText()));
                        hc9Var.s.setOnClickListener(new cl8(hc9Var, (byte) 13));
                        zef k3 = zef.k(hc9Var.r);
                        k3.d = -4;
                        arrayList12.add(k3);
                        measuredHeight += jq7.w1;
                    }
                    ((zef) b50.g(1, arrayList12)).j = true;
                    if (ic9Var.n1 && hc9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(hc9Var.getContext());
                        Drawable mutate = hc9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        fwe.x(frameLayout2, mutate, eve.V6, ic9Var.K0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        fwe.x(frameLayout2, colorDrawable, eve.U6, ic9Var.K0, PorterDuff.Mode.SRC_IN);
                        mm2 mm2Var = new mm2(colorDrawable, mutate, 0, 0);
                        mm2Var.x = true;
                        frameLayout2.setBackground(mm2Var);
                        x76 x76Var = new x76(hc9Var.getContext(), null);
                        x76Var.setTextSize(1, 14.0f);
                        x76Var.setText(pm.M2(md6.M0(2131745762, null), ic9Var.K0, null));
                        fwe.X(x76Var, eve.u6, ic9Var.K0);
                        x76Var.setGravity(17);
                        frameLayout2.addView(x76Var, f2i.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        zef k4 = zef.k(frameLayout2);
                        k4.d = -3;
                        arrayList12.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (ogfVar != null) {
                    int i20 = ic9.u1;
                    if (ic9Var.b.getMeasuredHeight() - pm.m < pm.M(measuredHeight)) {
                        ogfVar.i3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList12);
                        ogfVar.i3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                ((zd9) this.b).i0((ArrayList) obj);
                break;
            case 11:
                yd9 yd9Var = (yd9) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                HashSet hashSet = yd9Var.e2;
                xd9 xd9Var = yd9Var.S1;
                if (xd9Var != null) {
                    pd9 pd9Var = xd9Var.d;
                    eva evaVar6 = xd9Var.c;
                    if (evaVar6 != null) {
                        ArrayList arrayList15 = evaVar6.l;
                        if (pd9Var != null) {
                            int currentTime = ConnectionsManager.getInstance(yd9Var.a).getCurrentTime();
                            arrayList14.add(zef.u(-1, md6.M0(2131749633, null)));
                            ArrayList arrayList16 = new ArrayList();
                            u55 u55Var = xd9Var.e;
                            if (u55Var != null) {
                                ArrayList arrayList17 = u55Var.a;
                                int size5 = arrayList17.size();
                                int i21 = 0;
                                while (i21 < size5) {
                                    Object obj7 = arrayList17.get(i21);
                                    i21++;
                                    bvd bvdVar = (bvd) obj7;
                                    c[] cVarArr = c.U;
                                    if (bvdVar != null) {
                                        cwc cwcVar = bvdVar.gift;
                                        i2 = i5;
                                        if ((cwcVar instanceof kxc) && !cwcVar.crafted && TLObject.hasFlag(cwcVar.flags, 65536)) {
                                            kxc kxcVar = (kxc) bvdVar.gift;
                                            arrayList = arrayList17;
                                            ArrayList arrayList18 = arrayList15;
                                            if (kxcVar.gift_id != xd9Var.b || ww7.p(kxcVar) || xd9Var.e.e(bvdVar.address)) {
                                                arrayList17 = arrayList;
                                                arrayList15 = arrayList18;
                                                i5 = i2;
                                            } else {
                                                int size6 = arrayList18.size();
                                                int i22 = 0;
                                                while (true) {
                                                    arrayList2 = arrayList18;
                                                    if (i22 < size6) {
                                                        Object obj8 = arrayList2.get(i22);
                                                        i22++;
                                                        cwc cwcVar2 = ((btc) obj8).gift;
                                                        if (cwcVar2 == null || !TextUtils.equals(cwcVar2.slug, kxcVar.slug)) {
                                                            arrayList18 = arrayList2;
                                                        }
                                                    } else {
                                                        arrayList16.add(kxcVar);
                                                    }
                                                }
                                                arrayList15 = arrayList2;
                                                i5 = i2;
                                                arrayList17 = arrayList;
                                            }
                                        } else {
                                            arrayList = arrayList17;
                                        }
                                    } else {
                                        arrayList = arrayList17;
                                        i2 = i5;
                                    }
                                    arrayList2 = arrayList15;
                                    arrayList15 = arrayList2;
                                    i5 = i2;
                                    arrayList17 = arrayList;
                                }
                            }
                            int i23 = i5;
                            ArrayList arrayList19 = arrayList15;
                            int size7 = arrayList16.size();
                            int i24 = i23;
                            int i25 = 0;
                            int i26 = 0;
                            while (i26 < size7) {
                                Object obj9 = arrayList16.get(i26);
                                i26++;
                                kxc kxcVar2 = (kxc) obj9;
                                if (!hashSet.contains(Long.valueOf(kxcVar2.id))) {
                                    arrayList14.add(a05.i(0, kxcVar2, false, true, false, false, true));
                                    i25++;
                                    i24 = 0;
                                }
                            }
                            int size8 = arrayList19.size();
                            int i27 = 0;
                            while (i27 < size8) {
                                Object obj10 = arrayList19.get(i27);
                                i27++;
                                btc btcVar2 = (btc) obj10;
                                if (!hashSet.contains(Long.valueOf(btcVar2.gift.id)) && !ww7.p(btcVar2.gift)) {
                                    boolean z2 = btcVar2.can_craft_at <= currentTime ? i23 : 0;
                                    zef i28 = a05.i(0, btcVar2.gift, false, true, false, false, true);
                                    i28.g = z2;
                                    arrayList14.add(i28);
                                    i25++;
                                    i24 = 0;
                                }
                            }
                            if (evaVar6.i || !evaVar6.j) {
                                int i29 = i25 % 3;
                                int i30 = 6 - i29;
                                int i31 = 0;
                                while (i31 < i30) {
                                    zef q2 = zef.q((i31 - i29) + 1, 35);
                                    q2.v = i23;
                                    arrayList14.add(q2);
                                    i31++;
                                    i23 = 1;
                                }
                            } else if (i24 != 0) {
                                arrayList14.add(zef.g(md6.M0(2131749632, null)));
                            }
                            if (pd9Var.f > 0 || yd9Var.h2) {
                                yd9Var.h2 = true;
                                String M03 = md6.M0(2131749635, null);
                                zef zefVar6 = new zef(42);
                                zefVar6.d = -2;
                                zefVar6.p = M03;
                                arrayList14.add(zefVar6);
                                HorizontalScrollView horizontalScrollView = yd9Var.T1;
                                if (horizontalScrollView != null) {
                                    arrayList14.add(zef.j(-3, horizontalScrollView));
                                }
                                ArrayList arrayList20 = pd9Var.e;
                                int size9 = arrayList20.size();
                                int i32 = 0;
                                while (i32 < size9) {
                                    Object obj11 = arrayList20.get(i32);
                                    i32++;
                                    kxc kxcVar3 = (kxc) obj11;
                                    if (!kxcVar3.my_sale) {
                                        arrayList14.add(a05.i(0, kxcVar3, false, true, false, true, true));
                                    }
                                }
                                if (pd9Var.A || !pd9Var.B) {
                                    zef q3 = zef.q(10, 35);
                                    q3.v = 1;
                                    arrayList14.add(q3);
                                    zef q4 = zef.q(11, 35);
                                    q4.v = 1;
                                    arrayList14.add(q4);
                                    zef q5 = zef.q(12, 35);
                                    q5.v = 1;
                                    arrayList14.add(q5);
                                    zef q6 = zef.q(13, 35);
                                    q6.v = 1;
                                    arrayList14.add(q6);
                                    zef q7 = zef.q(14, 35);
                                    q7.v = 1;
                                    arrayList14.add(q7);
                                    zef q8 = zef.q(15, 35);
                                    q8.v = 1;
                                    arrayList14.add(q8);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 12:
                ((ArrayList) obj).add(zef.k(((pf5) this.b).S1));
                break;
            case 13:
                if9 if9Var = (if9) this.b;
                ArrayList arrayList21 = (ArrayList) obj;
                arrayList21.add(zef.j(1, if9Var.U1));
                arrayList21.add(zef.j(3, if9Var.X1));
                if (if9Var.c2 != null) {
                    arrayList21.add(zef.j(2, if9Var.V1));
                    break;
                }
                break;
            case 14:
                ni9.T3((ni9[]) this.b, (ArrayList) obj, (jgf) obj2);
                break;
            case 15:
                ni9 ni9Var = (ni9) this.b;
                ((Integer) obj).getClass();
                ArrayList arrayList22 = (ArrayList) obj2;
                ArrayList arrayList23 = ni9Var.w3;
                ArrayList arrayList24 = new ArrayList(arrayList22.size());
                int size10 = arrayList22.size();
                int i33 = 0;
                while (i33 < size10) {
                    Object obj12 = arrayList22.get(i33);
                    i33++;
                    Object obj13 = ((zef) obj12).H;
                    if (obj13 instanceof em0) {
                        arrayList24.add((em0) obj13);
                    }
                }
                if (arrayList24.size() >= 2) {
                    ArrayList arrayList25 = new ArrayList();
                    int size11 = arrayList24.size();
                    int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i35 = 0;
                    int i36 = 0;
                    while (i36 < size11) {
                        Object obj14 = arrayList24.get(i36);
                        i36++;
                        em0 em0Var = (em0) obj14;
                        int indexOf = arrayList23.indexOf(em0Var);
                        if (indexOf < 0) {
                            break;
                        } else {
                            int i37 = indexOf + 1;
                            if (ni9.C3(em0Var) && !((ejc) em0Var.b).open) {
                                int V3 = ni9Var.V3(indexOf);
                                i37 = V3 >= arrayList23.size() ? arrayList23.size() : V3 + 1;
                            }
                            arrayList25.add(new ArrayList(arrayList23.subList(indexOf, i37)));
                            i34 = Math.min(i34, indexOf);
                            i4 = Math.max(i4, i37);
                            i35 += i37 - indexOf;
                        }
                    }
                    if (i35 == i4 - i34) {
                        ArrayList arrayList26 = new ArrayList(i35);
                        int size12 = arrayList25.size();
                        int i38 = 0;
                        while (i38 < size12) {
                            Object obj15 = arrayList25.get(i38);
                            i38++;
                            arrayList26.addAll((ArrayList) obj15);
                        }
                        for (int i39 = 0; i39 < arrayList26.size(); i39++) {
                            if (arrayList23.get(i34 + i39) != arrayList26.get(i39)) {
                                gh9 gh9Var2 = ni9Var.U3;
                                if (gh9Var2 != null) {
                                    gh9Var2.d();
                                }
                                for (int i40 = 0; i40 < arrayList26.size(); i40++) {
                                    arrayList23.set(i34 + i40, (em0) arrayList26.get(i40));
                                }
                                em0 em0Var2 = ni9Var.d4;
                                ArrayList arrayList27 = ni9.D4;
                                if (em0Var2 != null) {
                                    ArrayList arrayList28 = em0Var2.k;
                                    int indexOf2 = arrayList23.indexOf(em0Var2);
                                    if (indexOf2 >= 0) {
                                        ArrayList arrayList29 = indexOf2 > 0 ? ((em0) arrayList23.get(indexOf2 - 1)).k : arrayList27;
                                        int i41 = indexOf2 + 1;
                                        if (i41 < arrayList23.size()) {
                                            arrayList27 = ((em0) arrayList23.get(i41)).k;
                                        }
                                        if (arrayList29.size() < arrayList27.size()) {
                                            arrayList29 = arrayList27;
                                        }
                                        if (!arrayList28.equals(arrayList29)) {
                                            arrayList28.clear();
                                            arrayList28.addAll(arrayList29);
                                            z = true;
                                            boolean C2 = ni9Var.C2();
                                            i3 = 0;
                                            while (i3 < arrayList23.size()) {
                                                em0 em0Var3 = (em0) arrayList23.get(i3);
                                                if (!em0Var3.i && !ni9.C3(em0Var3)) {
                                                    em0 em0Var4 = i3 > 0 ? (em0) arrayList23.get(i3 - 1) : null;
                                                    int max2 = em0Var4 != null ? Math.max(0, em0Var4.c) : 0;
                                                    if (ni9.J3(em0Var3.b)) {
                                                        em0Var3.c = max2;
                                                        if (max2 > 0) {
                                                            em0Var3.d = em0Var4.d > 0 ? 1 : 0;
                                                            em0Var3.e = false;
                                                            em0Var3.f = false;
                                                        }
                                                    } else {
                                                        int i42 = em0Var3.c;
                                                        max2++;
                                                        if (i42 > max2) {
                                                            em0Var3.c = max2;
                                                        } else {
                                                            max2 = i42;
                                                        }
                                                    }
                                                    if (max2 <= 0) {
                                                        em0Var3.c = 0;
                                                        em0Var3.d = 0;
                                                        em0Var3.e = false;
                                                        em0Var3.f = false;
                                                    }
                                                }
                                                i3++;
                                            }
                                            ni9Var.C4();
                                            ni9Var.e2();
                                            if (!z || C2) {
                                                ni9Var.j3.O(true);
                                                ni9Var.I4();
                                            } else {
                                                ni9Var.I4();
                                            }
                                            gh9Var = ni9Var.U3;
                                            if (gh9Var == null) {
                                                gh9Var.h();
                                                break;
                                            }
                                        }
                                    }
                                }
                                z = false;
                                boolean C22 = ni9Var.C2();
                                i3 = 0;
                                while (i3 < arrayList23.size()) {
                                }
                                ni9Var.C4();
                                ni9Var.e2();
                                if (z) {
                                }
                                ni9Var.j3.O(true);
                                ni9Var.I4();
                                gh9Var = ni9Var.U3;
                                if (gh9Var == null) {
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 16:
                b(obj, obj2);
                break;
            case 17:
                ((ArrayList) obj).add(zef.k(((pf5) this.b).S1));
                break;
            case 18:
                c(obj, obj2);
                break;
            case 19:
                d(obj, obj2);
                break;
            case 20:
                e(obj, obj2);
                break;
            case 21:
                f(obj, obj2);
                break;
            case 22:
                g(obj, obj2);
                break;
            case 23:
                ((xaa) this.b).h0((ArrayList) obj);
                break;
            case 24:
                h(obj, obj2);
                break;
            case 25:
                i(obj, obj2);
                break;
            case 26:
                j(obj, obj2);
                break;
            case 27:
                k(obj, obj2);
                break;
            case 28:
                l(obj, obj2);
                break;
            default:
                exa exaVar = (exa) this.b;
                ArrayList arrayList30 = (ArrayList) obj;
                arrayList30.add(zef.v(md6.M0(2131743565, null)));
                ArrayList w = nva.v(exaVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList30.add(zef.p(31));
                    arrayList30.add(zef.p(31));
                    arrayList30.add(zef.p(31));
                    arrayList30.add(zef.p(31));
                    arrayList30.add(zef.p(31));
                } else {
                    int i43 = 0;
                    int i44 = 1;
                    for (int i45 = 0; i45 < w.size(); i45++) {
                        myc mycVar = (myc) w.get(i45);
                        if (!mycVar.extended || exaVar.T1) {
                            arrayList30.add(axa.i(i45, i44, mycVar));
                            i44++;
                        } else {
                            i43++;
                        }
                    }
                    boolean z3 = exaVar.T1;
                    if (!z3 && i43 > 0) {
                        String M04 = md6.M0(z3 ? 2131747377 : 2131747368, null);
                        boolean z4 = !exaVar.T1;
                        int i46 = wwa.b;
                        zef M3 = zef.M(wwa.class);
                        M3.d = -1;
                        M3.m = M04;
                        M3.f = z4;
                        M3.r = true;
                        arrayList30.add(M3);
                    }
                }
                arrayList30.add(zef.k(exaVar.R1));
                break;
        }
    }
}
