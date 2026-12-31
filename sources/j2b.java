// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class j2b implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j2b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d5  */
    @Override // rjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        Class cls;
        ArrayList arrayList;
        int i2;
        SpannableStringBuilder spannableStringBuilder;
        float f;
        int M;
        String str;
        kgf kgfVar;
        byte b = this.a;
        byte b2 = 3;
        String str2 = null;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                k2b k2bVar = (k2b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = k2bVar.e;
                int i3 = k2bVar.d;
                long j = k2bVar.f;
                int i4 = k2bVar.c;
                if (j != 0) {
                    qu0 g = qu0.g(i4);
                    ArrayList arrayList3 = g.k(j).a[i3];
                    int size = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList3.get(i5);
                        i5++;
                        int i6 = g2b.b;
                        aff M2 = aff.M(g2b.class);
                        M2.H = (kyc) obj4;
                        M2.r = true;
                        arrayList2.add(M2);
                    }
                    if (!g.k(j).e[i3]) {
                        arrayList2.add(aff.q(arrayList2.size(), 7));
                        arrayList2.add(aff.q(arrayList2.size(), 7));
                        arrayList2.add(aff.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    l0b v = l0b.v(i4, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && q65.c(i4)) {
                        if (k2bVar.n == null) {
                            k2bVar.n = new a9f();
                        }
                        k2bVar.r = c.F(i4).A();
                        ArrayList arrayList4 = arrayListArr[i3];
                        a9f a9fVar = k2bVar.n;
                        p65 p65Var = q65.b[i4];
                        String A = c.F(i4).A();
                        HashSet hashSet = a9fVar.a;
                        HashSet hashSet2 = a9fVar.a;
                        HashMap hashMap = a9fVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (A != null && !A.isEmpty()) {
                            hashSet2.add(A);
                        }
                        hashMap.clear();
                        a9fVar.b(4, new ArrayList(hashSet2));
                        if (p65Var == null || p65Var.g != null) {
                            cls = g2b.class;
                        } else {
                            cls = g2b.class;
                            if (System.currentTimeMillis() - p65Var.e <= 600000 && i3 != 1) {
                                TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                                wallettransaction.id = "earnings:" + p65Var.b;
                                wallettransaction.pending = true;
                                wallettransaction.amount = p65Var.c;
                                wallettransaction.date = p65Var.d;
                                wallettransaction.peer = new x8f(A);
                                arrayList2.add(z8f.i(wallettransaction, a9fVar));
                            }
                        }
                        HashSet e = q65.e(i4);
                        int size2 = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            int i8 = i7 + 1;
                            kyc kycVar = (kyc) arrayList4.get(i7);
                            String str3 = kycVar.id;
                            if (str3 == null || ((!e.contains(str3) && (p65Var == null || !kycVar.id.equals(p65Var.g))) || kycVar.amount == null)) {
                                arrayList = arrayList4;
                                i2 = i3;
                                int i9 = g2b.b;
                                aff M3 = aff.M(cls);
                                M3.H = kycVar;
                                M3.r = false;
                                arrayList2.add(M3);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder("earnings:");
                                sb.append((p65Var == null || !kycVar.id.equals(p65Var.g)) ? kycVar.id : p65Var.b);
                                wallettransaction2.id = sb.toString();
                                wallettransaction2.pending = kycVar.pending && !kycVar.failed;
                                wallettransaction2.failed = kycVar.failed;
                                arrayList = arrayList4;
                                i2 = i3;
                                wallettransaction2.amount = Math.abs(kycVar.amount.amount);
                                wallettransaction2.date = kycVar.date;
                                wallettransaction2.peer = new x8f(A);
                                arrayList2.add(z8f.i(wallettransaction2, a9fVar));
                            }
                            i3 = i2;
                            i7 = i8;
                            arrayList4 = arrayList;
                        }
                        i = i3;
                    } else {
                        i = i3;
                        ArrayList arrayList5 = arrayListArr[i];
                        int size3 = arrayList5.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj5 = arrayList5.get(i10);
                            i10++;
                            int i11 = g2b.b;
                            aff M4 = aff.M(g2b.class);
                            M4.H = (kyc) obj5;
                            M4.r = false;
                            arrayList2.add(M4);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(aff.q(arrayList2.size(), 7));
                        arrayList2.add(aff.q(arrayList2.size(), 7));
                        arrayList2.add(aff.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                l7b l7bVar = (l7b) obj3;
                CharSequence charSequence = (CharSequence) obj;
                l7bVar.p1.setText(charSequence);
                ule uleVar = new ule();
                uleVar.stickerset = cw6.c0(l7bVar.L1.set);
                uleVar.title = charSequence.toString();
                ConnectionsManager.getInstance(zhf.w0).sendRequest(uleVar, new th1((yjf) obj2, b2));
                break;
            case 2:
                qbb qbbVar = (qbb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (qbbVar.b2 || qbbVar.a2 != null) {
                    tcd tcdVar = qbbVar.a2;
                    lbb lbbVar = new lbb(qbbVar, (byte) 0);
                    int i12 = obb.b;
                    aff M5 = aff.M(obb.class);
                    M5.H = tcdVar;
                    M5.E = lbbVar;
                    arrayList6.add(M5);
                }
                arrayList6.add(aff.k(qbbVar.S1));
                arrayList6.add(aff.D(1, null));
                aff i13 = aff.i(2, rf6.M0(2131744051, null));
                i13.N(qbbVar.g2);
                arrayList6.add(i13);
                if (qbbVar.g2) {
                    arrayList6.add(aff.k(qbbVar.T1));
                }
                arrayList6.add(aff.D(3, null));
                arrayList6.add(aff.k(qbbVar.U1));
                break;
            case 3:
                neb nebVar = (neb) obj3;
                Float f2 = (Float) obj2;
                long duration = nebVar.b1.getDuration() < 100 ? nebVar.O1.h0 : nebVar.b1.getDuration();
                float floatValue = ((f2.floatValue() / 0.96f) * 0.04f) + f2.floatValue();
                bbb bbbVar = nebVar.O1;
                float f3 = bbbVar.a0;
                float f4 = bbbVar.Z;
                float f5 = (f3 - f4) * floatValue;
                float f6 = duration;
                long j2 = (long) (f5 * f6);
                deb debVar = nebVar.b1;
                long j3 = (long) ((f4 * f6) + j2);
                nebVar.Q1 = j3;
                debVar.m(j3);
                sdb sdbVar = nebVar.z1;
                if (sdbVar != null) {
                    sdbVar.setCoverTime(nebVar.Q1);
                }
                bbb bbbVar2 = nebVar.O1;
                if (bbbVar2 != null && bbbVar2.g) {
                    bbbVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((cib) obj3).e0((ArrayList) obj, (kgf) obj2);
                break;
            case 5:
                ((zoe) obj3).L0((ArrayList) obj, (kgf) obj2);
                break;
            case 6:
                yoe yoeVar = (yoe) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(aff.k(yoeVar.S1));
                arrayList7.add(aff.k(yoeVar.T1));
                break;
            case 7:
                ((gze) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((xz7) obj3).j0((ArrayList) obj, (kgf) obj2);
                break;
            case 9:
                l0f l0fVar = (l0f) obj3;
                f45 f45Var = l0fVar.I;
                Bitmap bitmap = (Bitmap) obj2;
                l0fVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                l0fVar.w = paint;
                Bitmap bitmap2 = l0fVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                l0fVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                pm.i(colorMatrix, ave.I.o() ? 0.05f : 0.25f);
                pm.h(colorMatrix, ave.I.o() ? -0.02f : -0.04f);
                l0fVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                l0fVar.x = new Matrix();
                f45Var.b(bitmap);
                pm0.d(f45Var, l0fVar.b);
                l0fVar.J.d();
                break;
            case 10:
                paf pafVar = (paf) obj3;
                String str4 = (String) obj;
                Boolean bool = (Boolean) obj2;
                yi8 yi8Var = pafVar.x1;
                oaf oafVar = pafVar.G1;
                if (str4 != null) {
                    pafVar.N1 = false;
                    pafVar.y1.setText(pafVar.M0(str4));
                    pafVar.S0();
                    oafVar.D(yi8Var);
                    break;
                } else if (!pafVar.L) {
                    if (pafVar.N1) {
                        pafVar.dismiss();
                        ws7.e().k(ws7.Y4, 1, rf6.M0(bool.booleanValue() ? 2131743360 : 2131743359, null));
                        break;
                    } else {
                        loa.v(null, bool.booleanValue() ? 2131743360 : 2131743359, new j41((FrameLayout) pafVar.b, pafVar.K0), null);
                        iaf iafVar = pafVar.v1.f;
                        String str5 = pafVar.u1;
                        pafVar.t1 = str5;
                        iafVar.setText(paf.H0(str5, null, null));
                        pafVar.S0();
                        oafVar.D(yi8Var);
                        break;
                    }
                }
                break;
            case 11:
                ((mgf) obj3).e0((ArrayList) obj, (kgf) obj2);
                break;
            case 12:
                ugf ugfVar = (ugf) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                h01 h01Var = ugfVar.U1;
                h01 h01Var2 = ugfVar.T1;
                if (h01Var2 != null) {
                    ArrayList arrayList9 = (ArrayList) h01Var2.e;
                    if (!arrayList9.isEmpty()) {
                        arrayList8.add(aff.u(-2, rf6.M0(2131749257, null)));
                        int size4 = arrayList9.size();
                        int i14 = 0;
                        while (i14 < size4) {
                            Object obj6 = arrayList9.get(i14);
                            i14++;
                            arrayList8.add(w15.j((etc) obj6, false, false));
                        }
                    }
                    if (!h01Var2.c) {
                        for (int i15 = 0; i15 < 3; i15++) {
                            aff q = aff.q(10 + i15, 35);
                            q.v = 1;
                            arrayList8.add(q);
                        }
                        break;
                    } else {
                        ArrayList arrayList10 = (ArrayList) h01Var.e;
                        if (!arrayList10.isEmpty()) {
                            arrayList8.add(aff.u(-3, rf6.M0(2131749258, null)));
                            int size5 = arrayList10.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj7 = arrayList10.get(i16);
                                i16++;
                                arrayList8.add(w15.j((etc) obj7, false, false));
                            }
                        }
                        if (!h01Var.c) {
                            for (int i17 = 0; i17 < 3; i17++) {
                                aff q2 = aff.q(20 + i17, 35);
                                q2.v = 1;
                                arrayList8.add(q2);
                            }
                            break;
                        } else if (arrayList9.isEmpty() && arrayList10.isEmpty()) {
                            arrayList8.add(aff.g(rf6.M0(2131749878, null)));
                            break;
                        }
                    }
                }
                break;
            case 13:
                ajf ajfVar = (ajf) obj3;
                ArrayList arrayList11 = (ArrayList) obj;
                rb9 rb9Var = ajfVar.m1;
                ((kgf) obj2).J = true;
                zif zifVar = ajfVar.R1;
                if (zifVar != null) {
                    arrayList11.add(aff.F(pm.M(8.0f) + a.getCurrentActionBarHeight()));
                    int i18 = zifVar.b;
                    ArrayList arrayList12 = zifVar.i;
                    gjd gjdVar = zifVar.e;
                    s8d f7 = zhf.h(i18).f();
                    String r = iif.r(f7);
                    String M0 = rf6.M0(2131750397, null);
                    long j4 = zifVar.j;
                    ArrayList arrayList13 = arrayList12;
                    arrayList11.add(yif.i(f7, r, M0, j4 == f7.id));
                    s8d s8dVar = zifVar.k;
                    if (s8dVar != null) {
                        arrayList11.add(yif.i(s8dVar, iif.r(s8dVar), null, true));
                    }
                    boolean z2 = gjdVar.is_assigned_to_my_wallet;
                    if (!z2) {
                        String A2 = c.F(i18).A();
                        if (A2 == null) {
                            A2 = gjdVar.owner_address;
                        }
                        if (A2 != null && A2.length() >= 20) {
                            spannableStringBuilder = i15.X0(ave.u0(ave.s6, zifVar.f), A2);
                            arrayList11.add(yif.i(null, rf6.M0(2131750396, null), spannableStringBuilder, z2));
                            bjf.a(zifVar, arrayList11, 2131750723, zifVar.g, "Subscribers");
                            bjf.a(zifVar, arrayList11, 2131750697, zifVar.h, "Members");
                            float f8 = 14.0f;
                            if (!arrayList13.isEmpty()) {
                                arrayList11.add(aff.F(pm.M(14.0f)));
                                arrayList11.add(aff.v(rf6.M0(2131750724, null)));
                                long e2 = cjf.e(i18, zifVar.d);
                                int size6 = arrayList13.size();
                                int i19 = 0;
                                while (i19 < size6) {
                                    ArrayList arrayList14 = arrayList13;
                                    Object obj8 = arrayList14.get(i19);
                                    int i20 = i19 + 1;
                                    s8d s8dVar2 = (s8d) obj8;
                                    float f9 = f8;
                                    arrayList11.add(yif.i(s8dVar2, iif.r(s8dVar2), rf6.M0(s8dVar2.id == e2 ? 2131750423 : 2131750398, str2), j4 == s8dVar2.id));
                                    f8 = f9;
                                    i19 = i20;
                                    arrayList13 = arrayList14;
                                    str2 = null;
                                }
                            }
                            float f10 = f8;
                            arrayList11.add(aff.F(pm.M(f10)));
                            int i21 = 0;
                            for (int i22 = 1; i22 < arrayList11.size(); i22++) {
                                aff affVar = (aff) arrayList11.get(i22);
                                if (affVar.J(yif.class)) {
                                    f = 56.0f;
                                } else if (affVar.a == 28) {
                                    M = pm.M(f10);
                                    i21 += M;
                                } else {
                                    f = 40.0f;
                                }
                                M = pm.M(f);
                                i21 += M;
                            }
                            arrayList11.add(aff.F(Math.max(0, pm.M(2.0f) + (((((rb9Var.getMeasuredHeight() <= 0 ? rb9Var.getMeasuredHeight() : pm.q.y) - rb9Var.getPaddingBottom()) - pm.m) - (pm.M(8.0f) + a.getCurrentActionBarHeight())) - i21))));
                            break;
                        }
                    }
                    spannableStringBuilder = null;
                    arrayList11.add(yif.i(null, rf6.M0(2131750396, null), spannableStringBuilder, z2));
                    bjf.a(zifVar, arrayList11, 2131750723, zifVar.g, "Subscribers");
                    bjf.a(zifVar, arrayList11, 2131750697, zifVar.h, "Members");
                    float f82 = 14.0f;
                    if (!arrayList13.isEmpty()) {
                    }
                    float f102 = f82;
                    arrayList11.add(aff.F(pm.M(f102)));
                    int i212 = 0;
                    while (i22 < arrayList11.size()) {
                    }
                    arrayList11.add(aff.F(Math.max(0, pm.M(2.0f) + (((((rb9Var.getMeasuredHeight() <= 0 ? rb9Var.getMeasuredHeight() : pm.q.y) - rb9Var.getPaddingBottom()) - pm.m) - (pm.M(8.0f) + a.getCurrentActionBarHeight())) - i212))));
                }
                break;
            case 14:
                oyf oyfVar = (oyf) obj3;
                tjc tjcVar = (tjc) obj;
                jxb jxbVar = (jxb) obj2;
                if (tjcVar != null && !TextUtils.isEmpty(tjcVar.url)) {
                    oyfVar.a(null);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        j4h.u(T.getContext(), tjcVar.url);
                        break;
                    }
                } else {
                    if (jxbVar == null || (str = jxbVar.text) == null) {
                        str = "NO_SESSION";
                    }
                    oyfVar.a(str);
                    break;
                }
                break;
            case 15:
                wzf wzfVar = (wzf) obj3;
                led ledVar = (led) obj;
                if (ledVar != null) {
                    wzfVar.d1 = true;
                    wzfVar.e1 = ledVar.has_password;
                    za zaVar = wzfVar.a;
                    if (zaVar != null && (kgfVar = zaVar.j3) != null) {
                        kgfVar.O(true);
                        break;
                    }
                }
                break;
            case 16:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (otd) obj, (jxb) obj2);
                break;
            default:
                ((m3g) obj3).h = false;
                break;
        }
    }
}
