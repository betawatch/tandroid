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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class un8 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ un8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        ny9 ny9Var = (ny9) this.b;
        ny9Var.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        ny9Var.e = paint;
        Bitmap bitmap = ny9Var.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        ny9Var.d = bitmapShader;
        paint.setShader(bitmapShader);
        ny9Var.f = new Matrix();
        f45 f45Var = ny9Var.h;
        f45Var.b((Bitmap) obj2);
        pm0.d(f45Var, ny9Var.s);
        ViewGroup viewGroup = ny9Var.H;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        y5a y5aVar = (y5a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        x5a x5aVar = y5aVar.a2;
        x5a x5aVar2 = y5aVar.Z1;
        s8d s8dVar = y5aVar.S1;
        x5a x5aVar3 = y5aVar.Y1;
        if (x5aVar3 != null) {
            ArrayList arrayList2 = x5aVar3.d;
            if (x5aVar2 != null) {
                ArrayList arrayList3 = x5aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(zhf.h(y5aVar.a).e()));
                arrayList.add(aff.G(3, pm.M(64.0f)));
                int i = 29;
                if (x5aVar != null && !TextUtils.isEmpty(x5aVar.c.q)) {
                    ArrayList arrayList4 = x5aVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(nth.d(tLObject)))) {
                            hashSet.add(Long.valueOf(nth.d(tLObject)));
                            aff x = aff.x(tLObject);
                            x.N(nth.d(tLObject) == nth.d(y5aVar.U1));
                            arrayList.add(x);
                        }
                    }
                    if (x5aVar.f) {
                        arrayList.add(aff.p(29));
                        arrayList.add(aff.p(29));
                        arrayList.add(aff.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(aff.k(y5aVar.X1));
                        return;
                    }
                    return;
                }
                if (s8dVar != null) {
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (nth.d((TLObject) obj4) == nth.d(s8dVar)) {
                            if (!hashSet.contains(Long.valueOf(nth.d(s8dVar)))) {
                                arrayList.add(aff.s(rf6.M0(gd2.V(y5aVar.R1) ? 2131752453 : 2131749141, null)));
                                hashSet.add(Long.valueOf(nth.d(s8dVar)));
                                aff x2 = aff.x(s8dVar);
                                x2.N(nth.d(s8dVar) == nth.d(y5aVar.U1));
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
                    if (!hashSet.contains(Long.valueOf(nth.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(aff.s(rf6.M0(gd2.V(y5aVar.R1) ? 2131752453 : 2131749141, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(nth.d(tLObject2)));
                        aff x3 = aff.x(tLObject2);
                        x3.N(nth.d(tLObject2) == nth.d(y5aVar.U1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (x5aVar3.f) {
                    arrayList.add(aff.p(i6));
                    arrayList.add(aff.p(i6));
                    arrayList.add(aff.p(i6));
                }
                if (s8dVar == null || hashSet.contains(Long.valueOf(nth.d(s8dVar)))) {
                    z2 = true;
                } else {
                    arrayList.add(aff.s(rf6.M0(gd2.V(y5aVar.R1) ? 2131752213 : 2131749070, null)));
                    hashSet.add(Long.valueOf(nth.d(s8dVar)));
                    aff x4 = aff.x(s8dVar);
                    x4.N(nth.d(s8dVar) == nth.d(y5aVar.U1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(nth.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(aff.s(rf6.M0(gd2.V(y5aVar.R1) ? 2131752213 : 2131749070, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(nth.d(tLObject3)));
                        aff x5 = aff.x(tLObject3);
                        x5.N(nth.d(tLObject3) == nth.d(y5aVar.U1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !x5aVar2.f) {
                    return;
                }
                arrayList.add(aff.p(i6));
                arrayList.add(aff.p(i6));
                arrayList.add(aff.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        x5a x5aVar = (x5a) this.b;
        ArrayList arrayList = x5aVar.e;
        hhd hhdVar = (hhd) obj;
        jxb jxbVar = (jxb) obj2;
        int i = x5aVar.a;
        ArrayList arrayList2 = x5aVar.d;
        int i2 = 0;
        if (jxbVar != null) {
            if (x5aVar.r) {
                arrayList2.clear();
                x5aVar.r = false;
            }
            x5aVar.h = true;
            x5aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        gg7.w1(i).o4(hhdVar.users, false);
        gg7.w1(i).h4(hhdVar.chats, false);
        if (x5aVar.r) {
            arrayList2.clear();
            x5aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = hhdVar.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject f2 = gg7.w1(i).f2(nth.n(channelParticipant.peer));
            if (f2 != null) {
                arrayList2.add(f2);
            }
        }
        if (hhdVar.participants.size() < 30) {
            x5aVar.h = true;
        }
        x5aVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        d6a d6aVar = (d6a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        c0b c0bVar = d6aVar.S1;
        if (c0bVar == null) {
            return;
        }
        ArrayList arrayList2 = c0bVar.l;
        arrayList.add(aff.F(pm.M(16.0f)));
        if (c0bVar.i && arrayList2.isEmpty()) {
            aff q = aff.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            aff q2 = aff.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            aff q3 = aff.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            aff q4 = aff.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            aff q5 = aff.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            aff q6 = aff.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            aff q7 = aff.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            aff q8 = aff.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            aff q9 = aff.q(9, 34);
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
                etc etcVar = (etc) obj3;
                if (!etcVar.collection_id.contains(Integer.valueOf(d6aVar.R1))) {
                    aff j = w15.j(etcVar, true, false);
                    HashSet hashSet = d6aVar.T1;
                    int i4 = etcVar.msg_id;
                    j.N(hashSet.contains(Long.valueOf(i4 == 0 ? etcVar.saved_id : i4)));
                    j.v = 1;
                    arrayList.add(j);
                    i2--;
                    if (i2 == 0) {
                        i2 = 3;
                    }
                }
            }
            if (c0bVar.i || !c0bVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    aff q10 = aff.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(aff.F(pm.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        e0d e0dVar;
        g6a g6aVar = (g6a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = g6aVar.V1;
        l8b l8bVar = g6aVar.T1;
        if (l8bVar == null) {
            return;
        }
        arrayList.add(aff.F(pm.M(16.0f)));
        ArrayList arrayList2 = l8bVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            z77 z77Var = (z77) obj3;
            int i5 = rab.c;
            aff M = aff.M(rab.class);
            M.v = 1;
            M.A = 0;
            M.H = z77Var;
            M.C = (z77Var == null || (e0dVar = z77Var.l) == null) ? -1L : e0dVar.id;
            M.f = true;
            M.w = i;
            M.N(g6aVar.U1.containsKey(Integer.valueOf(z77Var.j1())));
            M.v = 1;
            arrayList.add(M);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (l8bVar.k() || !l8bVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                aff q = aff.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(aff.F(pm.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        hba hbaVar = (hba) this.b;
        g8d g8dVar = (g8d) obj;
        if (g8dVar != null) {
            hbaVar.getMessagesController().d4(g8dVar, false);
        }
    }

    private final void h(Object obj, Object obj2) {
        vta vtaVar = (vta) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LinearLayout linearLayout = vtaVar.S1;
        if (linearLayout != null) {
            arrayList.add(aff.k(linearLayout));
        }
        LinearLayout linearLayout2 = vtaVar.T1;
        if (linearLayout2 != null) {
            arrayList.add(aff.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        iua iuaVar = (iua) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = iuaVar.X1;
        boolean z = iuaVar.o2;
        zf0 zf0Var = iuaVar.a2;
        ArrayList arrayList3 = iuaVar.V1;
        ArrayList arrayList4 = iuaVar.U1;
        zf0 zf0Var2 = iuaVar.Z1;
        zf0 zf0Var3 = iuaVar.Y1;
        ArrayList arrayList5 = iuaVar.W1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(aff.F(pm.M(315.0f)));
        int i = 0;
        zf0Var3.a = 0;
        zf0Var3.e();
        zf0Var2.a = 0;
        zf0Var2.e();
        zf0Var.a = 0;
        zf0Var.e();
        int i2 = iuaVar.d2.s;
        if (i2 == 0) {
            arrayList.add(aff.g(pm.X2(rf6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(fua.i(i2, new eua((twc) zf0Var3.e(), (zwc) zf0Var2.e(), (vwc) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(aff.g(pm.X2(rf6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(fua.i(i2, new eua((twc) zf0Var3.e(), (zwc) zf0Var2.e(), (vwc) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(aff.g(pm.X2(rf6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(fua.i(i2, new eua((twc) obj5, (zwc) zf0Var2.e(), (vwc) zf0Var.e())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(aff.g(pm.X2(rf6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(fua.i(i2, new eua((twc) zf0Var3.e(), (zwc) obj6, (vwc) zf0Var.e())));
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((n2b) this.b).N0((ArrayList) obj, (kgf) obj2);
    }

    private final void k(Object obj, Object obj2) {
        y1b y1bVar = (y1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(aff.k(y1bVar.R1));
        arrayList.add(aff.v(rf6.M0(2131743627, null)));
        ArrayList r = l0b.v(y1bVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(aff.p(31));
            arrayList.add(aff.p(31));
            arrayList.add(aff.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                ayc aycVar = (ayc) r.get(i3);
                if (y1bVar.W1 || !aycVar.extended) {
                    int i4 = i2 + 1;
                    int i5 = z1b.b;
                    aff M = aff.M(z1b.class);
                    M.d = i3;
                    M.A = i2;
                    long j = aycVar.stars;
                    M.C = j;
                    M.m = rf6.H(' ', "StarsCount", (int) j);
                    M.n = aycVar.loadingStorePrice ? null : wj0.h().e(aycVar.amount, aycVar.currency);
                    M.H = aycVar;
                    arrayList.add(M);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = y1bVar.W1;
            if (!z && i > 0) {
                String M0 = rf6.M0(z ? 2131747377 : 2131747368, null);
                boolean z2 = !y1bVar.W1;
                int i6 = v1b.b;
                aff M2 = aff.M(v1b.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = z2;
                M2.r = true;
                arrayList.add(M2);
            }
        }
        arrayList.add(aff.k(y1bVar.S1));
    }

    private final void l(Object obj, Object obj2) {
        c2b c2bVar = (c2b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = c2bVar.R1;
        os0 os0Var = c2bVar.S1;
        arrayList.add(aff.m(os0Var));
        boolean z = c2bVar.X1;
        if (z) {
            arrayList.add(aff.v(rf6.M0(2131743627, null)));
        }
        ArrayList w = l0b.v(c2bVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(aff.p(31));
                arrayList.add(aff.p(31));
                arrayList.add(aff.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    jyc jycVar = (jyc) w.get(i4);
                    if (jycVar.stars >= j) {
                        if (jycVar.extended && !c2bVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(z1b.i(i4, i3, jycVar));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(aff.k(os0Var));
                    arrayList.add(aff.v(rf6.M0(2131743627, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        jyc jycVar2 = (jyc) w.get(i6);
                        if (jycVar2.stars >= j) {
                            arrayList.add(z1b.i(i6, i3, jycVar2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(z1b.i(i7, i3, (jyc) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = c2bVar.Z1;
                        if (!z3 && i2 > 0) {
                            String M0 = rf6.M0(z3 ? 2131747377 : 2131747368, null);
                            boolean z4 = !c2bVar.Z1;
                            int i8 = v1b.b;
                            aff M = aff.M(v1b.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = z4;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        c2bVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = c2bVar.Z1;
                    if (!z5 && i2 > 0) {
                        String M02 = rf6.M0(z5 ? 2131747377 : 2131747368, null);
                        boolean z6 = !c2bVar.Z1;
                        int i9 = v1b.b;
                        aff M2 = aff.M(v1b.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = z6;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(z1b.i(i10, i3, (jyc) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(aff.k(c2bVar.T1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02ac  */
    @Override // rjf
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
        dl9 dl9Var;
        int i4 = -1;
        int i5 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList3 = (ArrayList) obj;
                g4b g4bVar = ((vn8) this.b).S1;
                if (g4bVar != null) {
                    arrayList3.add(aff.F(pm.M(12.0f)));
                    arrayList3.add(aff.h(0, 0, g4bVar));
                    break;
                }
                break;
            case 1:
                ((x0) this.b).a((tsd) obj);
                break;
            case 2:
                qo8 qo8Var = (qo8) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                String M0 = rf6.M0(2131754229, null);
                aff affVar = new aff(2);
                affVar.m = M0;
                affVar.k = R.raw.bubble;
                arrayList4.add(affVar);
                aff i6 = aff.i(1, rf6.M0(2131754230, null));
                i6.N(qo8Var.n);
                arrayList4.add(i6);
                arrayList4.add(aff.D(2, null));
                if (qo8Var.n) {
                    arrayList4.add(aff.v(rf6.M0(2131746408, null)));
                    int[] a = hqa.a(new int[]{0, 10, 50, 100, ws7.d3, ws7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) qo8Var.getMessagesController().r4.Z1.f());
                    h58 h58Var = new h58((byte) 13);
                    gqa gqaVar = new gqa();
                    gqaVar.c = a;
                    gqaVar.d = (byte) 20;
                    gqaVar.e = h58Var;
                    qo8Var.b.d((int) Utilities.k(qo8Var.r, 10000L, 0L), gqaVar, new i87(qo8Var, (byte) 18));
                    arrayList4.add(aff.j(3, qo8Var.b));
                    arrayList4.add(aff.D(4, qo8Var.r > 0 ? qo8Var.f0() : null));
                    iqb O0 = qo8Var.getMessagesController().O0(Long.valueOf(qo8Var.a));
                    if (O0 != null && !TextUtils.isEmpty(gd2.K(false, O0))) {
                        qo8Var.c.setLink(qo8Var.getMessagesController().S2 + "/" + gd2.K(false, O0) + "?direct");
                        arrayList4.add(aff.v(rf6.M0(2131752318, null)));
                        arrayList4.add(aff.j(5, qo8Var.c));
                        break;
                    }
                }
                break;
            case 3:
                uo8 uo8Var = (uo8) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = uo8Var.e;
                ArrayList arrayList7 = uo8Var.n;
                if (uo8Var.d == null) {
                    arrayList5.add(aff.q(-1, 7));
                    arrayList5.add(aff.q(-2, 7));
                    arrayList5.add(aff.q(-3, 7));
                    uo8Var.U = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(uo8Var.x);
                    if (isEmpty) {
                        if (!arrayList6.isEmpty()) {
                            arrayList5.add(aff.s(rf6.M0(2131745251, null)));
                        }
                        int size = arrayList6.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj3 = arrayList6.get(i7);
                            i7++;
                            aff affVar2 = new aff(33);
                            affVar2.H = (z77) obj3;
                            arrayList5.add(affVar2);
                        }
                    } else {
                        if (!arrayList7.isEmpty()) {
                            arrayList5.add(aff.s(rf6.M0(2131745252, null)));
                        }
                        int size2 = arrayList7.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj4 = arrayList7.get(i8);
                            i8++;
                            aff affVar3 = new aff(33);
                            affVar3.H = (z77) obj4;
                            arrayList5.add(affVar3);
                        }
                    }
                    if (uo8Var.w || ((uo8Var.Q && !uo8Var.R) || (!isEmpty && !arrayList7.isEmpty() && !uo8Var.s))) {
                        arrayList5.add(aff.q(uo8Var.P * 3, 7));
                        arrayList5.add(aff.q((uo8Var.P * 3) + 1, 7));
                        arrayList5.add(aff.q((uo8Var.P * 3) + 2, 7));
                    }
                    uo8Var.U = arrayList5.isEmpty();
                    break;
                }
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                ked kedVar = (ked) obj;
                if (kedVar != null) {
                    privacySettingsActivity.e = kedVar.passkeys;
                    privacySettingsActivity.N0(true);
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                RectF rectF = ProfileActivity.o7;
                f45 f45Var = profileActivity.f7;
                f45Var.b((Bitmap) obj2);
                pm0.d(f45Var, profileActivity.fragmentView);
                profileActivity.g7.d();
                break;
            case 6:
                cz8 cz8Var = (cz8) this.b;
                ArrayList arrayList8 = (ArrayList) obj;
                wue wueVar = cz8Var.c;
                sja sjaVar = cz8Var.a;
                c0b c0bVar = cz8Var.e;
                if (c0bVar != null) {
                    if ((!c0bVar.e || c0bVar.g != 783) && c0bVar.l.size() <= 0) {
                        c0b c0bVar2 = cz8Var.e;
                        if (c0bVar2.j && !c0bVar2.i) {
                        }
                    }
                    c0b c0bVar3 = cz8Var.e;
                    int max = Math.max(1, (c0bVar3 == null || (i = c0bVar3.n) == 0) ? 3 : Math.min(3, i));
                    c0b c0bVar4 = cz8Var.e;
                    if (c0bVar4 != null) {
                        ArrayList arrayList9 = c0bVar4.l;
                        int size3 = arrayList9.size();
                        int i9 = 3;
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj5 = arrayList9.get(i10);
                            i10++;
                            etc etcVar = (etc) obj5;
                            aff j = w15.j(etcVar, false, cz8Var.d);
                            j.h = cz8Var.h && (cz8Var.e != sjaVar.d || etcVar.pinned_to_top);
                            arrayList8.add(j);
                            i9--;
                            if (i9 == 0) {
                                i9 = 3;
                            }
                        }
                        f = 12.0f;
                        c0b c0bVar5 = cz8Var.e;
                        if (c0bVar5.i || !c0bVar5.j) {
                            int i11 = 0;
                            while (true) {
                                if (i11 < (i9 <= 0 ? 3 : i9)) {
                                    i11++;
                                    aff q = aff.q(i11, 34);
                                    q.v = 1;
                                    arrayList8.add(q);
                                }
                            }
                        }
                    } else {
                        f = 12.0f;
                    }
                    if (sjaVar.d == cz8Var.e) {
                        arrayList8.add(aff.F(pm.M(20.0f)));
                        if (sjaVar.c == zhf.h(cz8Var.b).e()) {
                            int i12 = ave.t6;
                            int u0 = ave.u0(i12, wueVar);
                            String M02 = rf6.M0(2131746202, null);
                            int M = pm.M(24.0f);
                            int i13 = dz8.b;
                            aff M2 = aff.M(dz8.class);
                            M2.m = M02;
                            M2.A = 17;
                            M2.C = u0;
                            M2.B = 14.0f;
                            M2.i = M;
                            M2.k = 0;
                            M2.r = false;
                            M2.H = wueVar;
                            M2.I = Integer.valueOf(i12);
                            arrayList8.add(M2);
                        }
                        arrayList8.add(aff.F(pm.M(82.0f)));
                    } else if (!arrayList8.isEmpty()) {
                        arrayList8.add(aff.F(pm.M(82.0f)));
                    }
                    if (!arrayList8.isEmpty()) {
                        arrayList8.add(0, aff.F(pm.M(cz8Var.M ? 42.0f : f)));
                    }
                    if (cz8Var.f.getSpanCount() != max) {
                        pm.h3(new py8(cz8Var, max, (byte) 1));
                    }
                    sjaVar.s();
                    sjaVar.post(new jy8(sjaVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                u09 u09Var = (u09) this.b;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!u09Var.W && !u09Var.V) {
                    u09Var.K = bitmap;
                    u09Var.n.invalidate();
                    u09Var.d();
                    u09Var.I.b(bitmap2);
                    u09Var.h.post(new q09(u09Var, (byte) 0));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                p39 p39Var = (p39) this.b;
                svc svcVar = (svc) obj;
                ArrayList arrayList10 = (ArrayList) p39Var.e;
                p39Var.a = false;
                if (svcVar instanceof tvc) {
                    tvc tvcVar = (tvc) svcVar;
                    p39Var.d = tvcVar;
                    try {
                        SerializedData serializedData = new SerializedData(tvcVar.getObjectSize());
                        ((tvc) p39Var.d).serializeToStream(serializedData);
                        gg7.w1(p39Var.c).d4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                p39Var.b = svcVar != null;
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
                ag9 ag9Var = (ag9) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                pgf pgfVar = ag9Var.f;
                bg9 bg9Var = ag9Var.w;
                ArrayList arrayList13 = bg9Var.q1;
                xp0 xp0Var = ag9Var.h;
                if (xp0Var.getMeasuredHeight() <= 0) {
                    xp0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(120.0f), TLObject.FLAG_31));
                }
                aff F = aff.F(xp0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList12.add(F);
                int measuredHeight = (int) ((xp0Var.getMeasuredHeight() / pm.p) + 0.0f);
                nhd nhdVar = ag9Var.b;
                if (nhdVar != null || ag9Var.c != null || ag9Var.d != null) {
                    if (nhdVar != null || ag9Var.c != null) {
                        Context context = ag9Var.getContext();
                        int i15 = ave.F6;
                        int i16 = bg9.u1;
                        xi5 xi5Var = new xi5(context, i15, 21, 0, 0, false, false, bg9Var.K0);
                        nhd nhdVar2 = ag9Var.b;
                        if (nhdVar2 != null) {
                            xi5Var.setText(nhdVar2.title);
                        } else {
                            lrc lrcVar = ag9Var.c;
                            if (lrcVar != null) {
                                xi5Var.setText(lrcVar.title);
                            }
                        }
                        bwe.h(ave.b5, bg9Var.K0, xi5Var);
                        aff k = aff.k(xi5Var);
                        k.d = -2;
                        arrayList12.add(k);
                        measuredHeight += 40;
                    }
                    if (ag9Var.b != null) {
                        for (int i17 = 0; i17 < ag9Var.b.options.size(); i17++) {
                            aff affVar4 = new aff(30);
                            affVar4.m = ag9Var.b.options.get(i17).text;
                            affVar4.k = R.drawable.msg_arrowright;
                            affVar4.d = i17;
                            arrayList12.add(affVar4);
                            measuredHeight += 50;
                        }
                    } else if (ag9Var.c != null) {
                        for (int i18 = 0; i18 < ag9Var.c.options.size(); i18++) {
                            aff affVar5 = new aff(30);
                            affVar5.m = ag9Var.c.options.get(i18).text;
                            affVar5.k = R.drawable.msg_arrowright;
                            affVar5.d = i18;
                            arrayList12.add(affVar5);
                            measuredHeight += 50;
                        }
                    } else if (ag9Var.d != null) {
                        if (ag9Var.n == null) {
                            Context context2 = ag9Var.getContext();
                            int i19 = bg9.u1;
                            kf1 kf1Var = new kf1(ag9Var, context2, bg9Var.K0);
                            ag9Var.n = kf1Var;
                            kf1Var.setShowLimitWhenNear(100);
                        }
                        ag9Var.n.d.setHint(rf6.M0(ag9Var.d.optional ? 2131745765 : 2131745771, null));
                        aff k2 = aff.k(ag9Var.n);
                        k2.d = -3;
                        arrayList12.add(k2);
                        long j2 = bg9Var.s1;
                        if (arrayList13 != null && !arrayList13.isEmpty()) {
                            arrayList12.add(aff.E(rf6.M0(arrayList13.size() > 1 ? 2131745767 : 2131745770, null)));
                        } else if (nth.D(j2)) {
                            arrayList12.add(aff.E(rf6.M0(2131745766, null)));
                        } else if (gd2.V(gg7.w1(bg9Var.a).O0(Long.valueOf(-j2)))) {
                            arrayList12.add(aff.E(rf6.M0(2131745769, null)));
                        } else {
                            arrayList12.add(aff.E(rf6.M0(2131745768, null)));
                        }
                        if (ag9Var.r == null) {
                            k61 k61Var = new k61(bg9Var.K0, ag9Var.getContext(), true);
                            ag9Var.s = k61Var;
                            k61Var.i(rf6.M0(2131745764, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(ag9Var.getContext());
                            ag9Var.r = frameLayout;
                            bwe.h(ave.b5, bg9Var.K0, frameLayout);
                            ag9Var.r.addView(ag9Var.s, g2i.d(-1, 48.0f, ws7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(ag9Var.getContext());
                            bwe.h(ave.X6, bg9Var.K0, view);
                            ag9Var.r.addView(view, g2i.a(-1.0f, 1.0f / pm.p, 48));
                        }
                        ag9Var.s.setEnabled(ag9Var.d.optional || !TextUtils.isEmpty(ag9Var.n.getText()));
                        ag9Var.s.setOnClickListener(new bo8(ag9Var, (byte) 13));
                        aff k3 = aff.k(ag9Var.r);
                        k3.d = -4;
                        arrayList12.add(k3);
                        measuredHeight += ws7.w1;
                    }
                    ((aff) c50.g(1, arrayList12)).j = true;
                    if (bg9Var.n1 && ag9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(ag9Var.getContext());
                        Drawable mutate = ag9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        bwe.x(frameLayout2, mutate, ave.V6, bg9Var.K0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        bwe.x(frameLayout2, colorDrawable, ave.U6, bg9Var.K0, PorterDuff.Mode.SRC_IN);
                        in2 in2Var = new in2(colorDrawable, mutate, 0, 0);
                        in2Var.x = true;
                        frameLayout2.setBackground(in2Var);
                        aa6 aa6Var = new aa6(ag9Var.getContext(), null);
                        aa6Var.setTextSize(1, 14.0f);
                        aa6Var.setText(pm.M2(rf6.M0(2131745762, null), bg9Var.K0, null));
                        bwe.X(aa6Var, ave.u6, bg9Var.K0);
                        aa6Var.setGravity(17);
                        frameLayout2.addView(aa6Var, g2i.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        aff k4 = aff.k(frameLayout2);
                        k4.d = -3;
                        arrayList12.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (pgfVar != null) {
                    int i20 = bg9.u1;
                    if (bg9Var.b.getMeasuredHeight() - pm.m < pm.M(measuredHeight)) {
                        pgfVar.i3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList12);
                        pgfVar.i3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                ((uh9) this.b).j0((ArrayList) obj);
                break;
            case 11:
                th9 th9Var = (th9) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                HashSet hashSet = th9Var.e2;
                sh9 sh9Var = th9Var.S1;
                if (sh9Var != null) {
                    kh9 kh9Var = sh9Var.d;
                    c0b c0bVar6 = sh9Var.c;
                    if (c0bVar6 != null) {
                        ArrayList arrayList15 = c0bVar6.l;
                        if (kh9Var != null) {
                            int currentTime = ConnectionsManager.getInstance(th9Var.a).getCurrentTime();
                            arrayList14.add(aff.u(-1, rf6.M0(2131749633, null)));
                            ArrayList arrayList16 = new ArrayList();
                            q75 q75Var = sh9Var.e;
                            if (q75Var != null) {
                                ArrayList arrayList17 = q75Var.a;
                                int size5 = arrayList17.size();
                                int i21 = 0;
                                while (i21 < size5) {
                                    Object obj7 = arrayList17.get(i21);
                                    i21++;
                                    wud wudVar = (wud) obj7;
                                    c[] cVarArr = c.U;
                                    if (wudVar != null) {
                                        fwc fwcVar = wudVar.gift;
                                        i2 = i5;
                                        if ((fwcVar instanceof nxc) && !fwcVar.crafted && TLObject.hasFlag(fwcVar.flags, 65536)) {
                                            nxc nxcVar = (nxc) wudVar.gift;
                                            arrayList = arrayList17;
                                            ArrayList arrayList18 = arrayList15;
                                            if (nxcVar.gift_id != sh9Var.b || mz7.p(nxcVar) || sh9Var.e.e(wudVar.address)) {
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
                                                        fwc fwcVar2 = ((etc) obj8).gift;
                                                        if (fwcVar2 == null || !TextUtils.equals(fwcVar2.slug, nxcVar.slug)) {
                                                            arrayList18 = arrayList2;
                                                        }
                                                    } else {
                                                        arrayList16.add(nxcVar);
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
                                nxc nxcVar2 = (nxc) obj9;
                                if (!hashSet.contains(Long.valueOf(nxcVar2.id))) {
                                    arrayList14.add(w15.i(0, nxcVar2, false, true, false, false, true));
                                    i25++;
                                    i24 = 0;
                                }
                            }
                            int size8 = arrayList19.size();
                            int i27 = 0;
                            while (i27 < size8) {
                                Object obj10 = arrayList19.get(i27);
                                i27++;
                                etc etcVar2 = (etc) obj10;
                                if (!hashSet.contains(Long.valueOf(etcVar2.gift.id)) && !mz7.p(etcVar2.gift)) {
                                    boolean z2 = etcVar2.can_craft_at <= currentTime ? i23 : 0;
                                    aff i28 = w15.i(0, etcVar2.gift, false, true, false, false, true);
                                    i28.g = z2;
                                    arrayList14.add(i28);
                                    i25++;
                                    i24 = 0;
                                }
                            }
                            if (c0bVar6.i || !c0bVar6.j) {
                                int i29 = i25 % 3;
                                int i30 = 6 - i29;
                                int i31 = 0;
                                while (i31 < i30) {
                                    aff q2 = aff.q((i31 - i29) + 1, 35);
                                    q2.v = i23;
                                    arrayList14.add(q2);
                                    i31++;
                                    i23 = 1;
                                }
                            } else if (i24 != 0) {
                                arrayList14.add(aff.g(rf6.M0(2131749632, null)));
                            }
                            if (kh9Var.f > 0 || th9Var.h2) {
                                th9Var.h2 = true;
                                String M03 = rf6.M0(2131749635, null);
                                aff affVar6 = new aff(42);
                                affVar6.d = -2;
                                affVar6.p = M03;
                                arrayList14.add(affVar6);
                                HorizontalScrollView horizontalScrollView = th9Var.T1;
                                if (horizontalScrollView != null) {
                                    arrayList14.add(aff.j(-3, horizontalScrollView));
                                }
                                ArrayList arrayList20 = kh9Var.e;
                                int size9 = arrayList20.size();
                                int i32 = 0;
                                while (i32 < size9) {
                                    Object obj11 = arrayList20.get(i32);
                                    i32++;
                                    nxc nxcVar3 = (nxc) obj11;
                                    if (!nxcVar3.my_sale) {
                                        arrayList14.add(w15.i(0, nxcVar3, false, true, false, true, true));
                                    }
                                }
                                if (kh9Var.A || !kh9Var.B) {
                                    aff q3 = aff.q(10, 35);
                                    q3.v = 1;
                                    arrayList14.add(q3);
                                    aff q4 = aff.q(11, 35);
                                    q4.v = 1;
                                    arrayList14.add(q4);
                                    aff q5 = aff.q(12, 35);
                                    q5.v = 1;
                                    arrayList14.add(q5);
                                    aff q6 = aff.q(13, 35);
                                    q6.v = 1;
                                    arrayList14.add(q6);
                                    aff q7 = aff.q(14, 35);
                                    q7.v = 1;
                                    arrayList14.add(q7);
                                    aff q8 = aff.q(15, 35);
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
                ((ArrayList) obj).add(aff.k(((lh5) this.b).S1));
                break;
            case 13:
                dj9 dj9Var = (dj9) this.b;
                ArrayList arrayList21 = (ArrayList) obj;
                arrayList21.add(aff.j(1, dj9Var.U1));
                arrayList21.add(aff.j(3, dj9Var.X1));
                if (dj9Var.c2 != null) {
                    arrayList21.add(aff.j(2, dj9Var.V1));
                    break;
                }
                break;
            case 14:
                om9.T3((om9[]) this.b, (ArrayList) obj, (kgf) obj2);
                break;
            case 15:
                om9 om9Var = (om9) this.b;
                ((Integer) obj).getClass();
                ArrayList arrayList22 = (ArrayList) obj2;
                ArrayList arrayList23 = om9Var.w3;
                ArrayList arrayList24 = new ArrayList(arrayList22.size());
                int size10 = arrayList22.size();
                int i33 = 0;
                while (i33 < size10) {
                    Object obj12 = arrayList22.get(i33);
                    i33++;
                    Object obj13 = ((aff) obj12).H;
                    if (obj13 instanceof hm0) {
                        arrayList24.add((hm0) obj13);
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
                        hm0 hm0Var = (hm0) obj14;
                        int indexOf = arrayList23.indexOf(hm0Var);
                        if (indexOf < 0) {
                            break;
                        } else {
                            int i37 = indexOf + 1;
                            if (om9.C3(hm0Var) && !((mkc) hm0Var.b).open) {
                                int V3 = om9Var.V3(indexOf);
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
                                dl9 dl9Var2 = om9Var.U3;
                                if (dl9Var2 != null) {
                                    dl9Var2.d();
                                }
                                for (int i40 = 0; i40 < arrayList26.size(); i40++) {
                                    arrayList23.set(i34 + i40, (hm0) arrayList26.get(i40));
                                }
                                hm0 hm0Var2 = om9Var.d4;
                                ArrayList arrayList27 = om9.D4;
                                if (hm0Var2 != null) {
                                    ArrayList arrayList28 = hm0Var2.k;
                                    int indexOf2 = arrayList23.indexOf(hm0Var2);
                                    if (indexOf2 >= 0) {
                                        ArrayList arrayList29 = indexOf2 > 0 ? ((hm0) arrayList23.get(indexOf2 - 1)).k : arrayList27;
                                        int i41 = indexOf2 + 1;
                                        if (i41 < arrayList23.size()) {
                                            arrayList27 = ((hm0) arrayList23.get(i41)).k;
                                        }
                                        if (arrayList29.size() < arrayList27.size()) {
                                            arrayList29 = arrayList27;
                                        }
                                        if (!arrayList28.equals(arrayList29)) {
                                            arrayList28.clear();
                                            arrayList28.addAll(arrayList29);
                                            z = true;
                                            boolean C2 = om9Var.C2();
                                            i3 = 0;
                                            while (i3 < arrayList23.size()) {
                                                hm0 hm0Var3 = (hm0) arrayList23.get(i3);
                                                if (!hm0Var3.i && !om9.C3(hm0Var3)) {
                                                    hm0 hm0Var4 = i3 > 0 ? (hm0) arrayList23.get(i3 - 1) : null;
                                                    int max2 = hm0Var4 != null ? Math.max(0, hm0Var4.c) : 0;
                                                    if (om9.J3(hm0Var3.b)) {
                                                        hm0Var3.c = max2;
                                                        if (max2 > 0) {
                                                            hm0Var3.d = hm0Var4.d > 0 ? 1 : 0;
                                                            hm0Var3.e = false;
                                                            hm0Var3.f = false;
                                                        }
                                                    } else {
                                                        int i42 = hm0Var3.c;
                                                        max2++;
                                                        if (i42 > max2) {
                                                            hm0Var3.c = max2;
                                                        } else {
                                                            max2 = i42;
                                                        }
                                                    }
                                                    if (max2 <= 0) {
                                                        hm0Var3.c = 0;
                                                        hm0Var3.d = 0;
                                                        hm0Var3.e = false;
                                                        hm0Var3.f = false;
                                                    }
                                                }
                                                i3++;
                                            }
                                            om9Var.C4();
                                            om9Var.e2();
                                            if (!z || C2) {
                                                om9Var.j3.O(true);
                                                om9Var.I4();
                                            } else {
                                                om9Var.I4();
                                            }
                                            dl9Var = om9Var.U3;
                                            if (dl9Var == null) {
                                                dl9Var.h();
                                                break;
                                            }
                                        }
                                    }
                                }
                                z = false;
                                boolean C22 = om9Var.C2();
                                i3 = 0;
                                while (i3 < arrayList23.size()) {
                                }
                                om9Var.C4();
                                om9Var.e2();
                                if (z) {
                                }
                                om9Var.j3.O(true);
                                om9Var.I4();
                                dl9Var = om9Var.U3;
                                if (dl9Var == null) {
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
                ((ArrayList) obj).add(aff.k(((lh5) this.b).S1));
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
                ((jfa) this.b).i0((ArrayList) obj);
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
                d2b d2bVar = (d2b) this.b;
                ArrayList arrayList30 = (ArrayList) obj;
                arrayList30.add(aff.v(rf6.M0(2131743627, null)));
                ArrayList w = l0b.v(d2bVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList30.add(aff.p(31));
                    arrayList30.add(aff.p(31));
                    arrayList30.add(aff.p(31));
                    arrayList30.add(aff.p(31));
                    arrayList30.add(aff.p(31));
                } else {
                    int i43 = 0;
                    int i44 = 1;
                    for (int i45 = 0; i45 < w.size(); i45++) {
                        jyc jycVar = (jyc) w.get(i45);
                        if (!jycVar.extended || d2bVar.T1) {
                            arrayList30.add(z1b.i(i45, i44, jycVar));
                            i44++;
                        } else {
                            i43++;
                        }
                    }
                    boolean z3 = d2bVar.T1;
                    if (!z3 && i43 > 0) {
                        String M04 = rf6.M0(z3 ? 2131747377 : 2131747368, null);
                        boolean z4 = !d2bVar.T1;
                        int i46 = v1b.b;
                        aff M3 = aff.M(v1b.class);
                        M3.d = -1;
                        M3.m = M04;
                        M3.f = z4;
                        M3.r = true;
                        arrayList30.add(M3);
                    }
                }
                arrayList30.add(aff.k(d2bVar.R1));
                break;
        }
    }
}
