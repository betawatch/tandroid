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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class kxa implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kxa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d5  */
    @Override // qjf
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
        jgf jgfVar;
        byte b = this.a;
        byte b2 = 3;
        String str2 = null;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                lxa lxaVar = (lxa) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = lxaVar.e;
                int i3 = lxaVar.d;
                long j = lxaVar.f;
                int i4 = lxaVar.c;
                if (j != 0) {
                    nu0 g = nu0.g(i4);
                    ArrayList arrayList3 = g.k(j).a[i3];
                    int size = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList3.get(i5);
                        i5++;
                        int i6 = hxa.b;
                        zef M2 = zef.M(hxa.class);
                        M2.H = (nyc) obj4;
                        M2.r = true;
                        arrayList2.add(M2);
                    }
                    if (!g.k(j).e[i3]) {
                        arrayList2.add(zef.q(arrayList2.size(), 7));
                        arrayList2.add(zef.q(arrayList2.size(), 7));
                        arrayList2.add(zef.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    nva v = nva.v(i4, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && u45.c(i4)) {
                        if (lxaVar.n == null) {
                            lxaVar.n = new b9f();
                        }
                        lxaVar.r = c.F(i4).A();
                        ArrayList arrayList4 = arrayListArr[i3];
                        b9f b9fVar = lxaVar.n;
                        t45 t45Var = u45.b[i4];
                        String A = c.F(i4).A();
                        HashSet hashSet = b9fVar.a;
                        HashSet hashSet2 = b9fVar.a;
                        HashMap hashMap = b9fVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (A != null && !A.isEmpty()) {
                            hashSet2.add(A);
                        }
                        hashMap.clear();
                        b9fVar.b(4, new ArrayList(hashSet2));
                        if (t45Var == null || t45Var.g != null) {
                            cls = hxa.class;
                        } else {
                            cls = hxa.class;
                            if (System.currentTimeMillis() - t45Var.e <= 600000 && i3 != 1) {
                                TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                                wallettransaction.id = "earnings:" + t45Var.b;
                                wallettransaction.pending = true;
                                wallettransaction.amount = t45Var.c;
                                wallettransaction.date = t45Var.d;
                                wallettransaction.peer = new y8f(A);
                                arrayList2.add(a9f.i(wallettransaction, b9fVar));
                            }
                        }
                        HashSet e = u45.e(i4);
                        int size2 = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            int i8 = i7 + 1;
                            nyc nycVar = (nyc) arrayList4.get(i7);
                            String str3 = nycVar.id;
                            if (str3 == null || ((!e.contains(str3) && (t45Var == null || !nycVar.id.equals(t45Var.g))) || nycVar.amount == null)) {
                                arrayList = arrayList4;
                                i2 = i3;
                                int i9 = hxa.b;
                                zef M3 = zef.M(cls);
                                M3.H = nycVar;
                                M3.r = false;
                                arrayList2.add(M3);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder("earnings:");
                                sb.append((t45Var == null || !nycVar.id.equals(t45Var.g)) ? nycVar.id : t45Var.b);
                                wallettransaction2.id = sb.toString();
                                wallettransaction2.pending = nycVar.pending && !nycVar.failed;
                                wallettransaction2.failed = nycVar.failed;
                                arrayList = arrayList4;
                                i2 = i3;
                                wallettransaction2.amount = Math.abs(nycVar.amount.amount);
                                wallettransaction2.date = nycVar.date;
                                wallettransaction2.peer = new y8f(A);
                                arrayList2.add(a9f.i(wallettransaction2, b9fVar));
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
                            int i11 = hxa.b;
                            zef M4 = zef.M(hxa.class);
                            M4.H = (nyc) obj5;
                            M4.r = false;
                            arrayList2.add(M4);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(zef.q(arrayList2.size(), 7));
                        arrayList2.add(zef.q(arrayList2.size(), 7));
                        arrayList2.add(zef.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                i2b i2bVar = (i2b) obj3;
                CharSequence charSequence = (CharSequence) obj;
                i2bVar.p1.setText(charSequence);
                cme cmeVar = new cme();
                cmeVar.stickerset = ut6.c0(i2bVar.L1.set);
                cmeVar.title = charSequence.toString();
                ConnectionsManager.getInstance(yhf.w0).sendRequest(cmeVar, new nh1((xjf) obj2, b2));
                break;
            case 2:
                h6b h6bVar = (h6b) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (h6bVar.b2 || h6bVar.a2 != null) {
                    xcd xcdVar = h6bVar.a2;
                    c6b c6bVar = new c6b(h6bVar, (byte) 0);
                    int i12 = f6b.b;
                    zef M5 = zef.M(f6b.class);
                    M5.H = xcdVar;
                    M5.E = c6bVar;
                    arrayList6.add(M5);
                }
                arrayList6.add(zef.k(h6bVar.S1));
                arrayList6.add(zef.D(1, null));
                zef i13 = zef.i(2, md6.M0(2131744016, null));
                i13.N(h6bVar.g2);
                arrayList6.add(i13);
                if (h6bVar.g2) {
                    arrayList6.add(zef.k(h6bVar.T1));
                }
                arrayList6.add(zef.D(3, null));
                arrayList6.add(zef.k(h6bVar.U1));
                break;
            case 3:
                e9b e9bVar = (e9b) obj3;
                Float f2 = (Float) obj2;
                long duration = e9bVar.b1.getDuration() < 100 ? e9bVar.O1.h0 : e9bVar.b1.getDuration();
                float floatValue = ((f2.floatValue() / 0.96f) * 0.04f) + f2.floatValue();
                s5b s5bVar = e9bVar.O1;
                float f3 = s5bVar.a0;
                float f4 = s5bVar.Z;
                float f5 = (f3 - f4) * floatValue;
                float f6 = duration;
                long j2 = (long) (f5 * f6);
                u8b u8bVar = e9bVar.b1;
                long j3 = (long) ((f4 * f6) + j2);
                e9bVar.Q1 = j3;
                u8bVar.m(j3);
                j8b j8bVar = e9bVar.z1;
                if (j8bVar != null) {
                    j8bVar.setCoverTime(e9bVar.Q1);
                }
                s5b s5bVar2 = e9bVar.O1;
                if (s5bVar2 != null && s5bVar2.g) {
                    s5bVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((ucb) obj3).e0((ArrayList) obj, (jgf) obj2);
                break;
            case 5:
                ((epe) obj3).L0((ArrayList) obj, (jgf) obj2);
                break;
            case 6:
                dpe dpeVar = (dpe) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(zef.k(dpeVar.S1));
                arrayList7.add(zef.k(dpeVar.T1));
                break;
            case 7:
                ((kze) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((hx7) obj3).i0((ArrayList) obj, (jgf) obj2);
                break;
            case 9:
                p0f p0fVar = (p0f) obj3;
                j25 j25Var = p0fVar.I;
                Bitmap bitmap = (Bitmap) obj2;
                p0fVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                p0fVar.w = paint;
                Bitmap bitmap2 = p0fVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                p0fVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                pm.i(colorMatrix, eve.I.o() ? 0.05f : 0.25f);
                pm.h(colorMatrix, eve.I.o() ? -0.02f : -0.04f);
                p0fVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                p0fVar.x = new Matrix();
                j25Var.b(bitmap);
                mm0.d(j25Var, p0fVar.b);
                p0fVar.J.d();
                break;
            case 10:
                qaf qafVar = (qaf) obj3;
                String str4 = (String) obj;
                Boolean bool = (Boolean) obj2;
                eg8 eg8Var = qafVar.x1;
                paf pafVar = qafVar.G1;
                if (str4 != null) {
                    qafVar.N1 = false;
                    qafVar.y1.setText(qafVar.M0(str4));
                    qafVar.S0();
                    pafVar.D(eg8Var);
                    break;
                } else if (!qafVar.L) {
                    if (qafVar.N1) {
                        qafVar.dismiss();
                        jq7.e().k(jq7.Y4, 1, md6.M0(bool.booleanValue() ? 2131743298 : 2131743297, null));
                        break;
                    } else {
                        dja.u(null, bool.booleanValue() ? 2131743298 : 2131743297, new d41((FrameLayout) qafVar.b, qafVar.K0), null);
                        jaf jafVar = qafVar.v1.f;
                        String str5 = qafVar.u1;
                        qafVar.t1 = str5;
                        jafVar.setText(qaf.H0(str5, null, null));
                        qafVar.S0();
                        pafVar.D(eg8Var);
                        break;
                    }
                }
                break;
            case 11:
                ((lgf) obj3).e0((ArrayList) obj, (jgf) obj2);
                break;
            case 12:
                tgf tgfVar = (tgf) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                c01 c01Var = tgfVar.U1;
                c01 c01Var2 = tgfVar.T1;
                if (c01Var2 != null) {
                    ArrayList arrayList9 = (ArrayList) c01Var2.e;
                    if (!arrayList9.isEmpty()) {
                        arrayList8.add(zef.u(-2, md6.M0(2131749257, null)));
                        int size4 = arrayList9.size();
                        int i14 = 0;
                        while (i14 < size4) {
                            Object obj6 = arrayList9.get(i14);
                            i14++;
                            arrayList8.add(a05.j((btc) obj6, false, false));
                        }
                    }
                    if (!c01Var2.c) {
                        for (int i15 = 0; i15 < 3; i15++) {
                            zef q = zef.q(10 + i15, 35);
                            q.v = 1;
                            arrayList8.add(q);
                        }
                        break;
                    } else {
                        ArrayList arrayList10 = (ArrayList) c01Var.e;
                        if (!arrayList10.isEmpty()) {
                            arrayList8.add(zef.u(-3, md6.M0(2131749258, null)));
                            int size5 = arrayList10.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj7 = arrayList10.get(i16);
                                i16++;
                                arrayList8.add(a05.j((btc) obj7, false, false));
                            }
                        }
                        if (!c01Var.c) {
                            for (int i17 = 0; i17 < 3; i17++) {
                                zef q2 = zef.q(20 + i17, 35);
                                q2.v = 1;
                                arrayList8.add(q2);
                            }
                            break;
                        } else if (arrayList9.isEmpty() && arrayList10.isEmpty()) {
                            arrayList8.add(zef.g(md6.M0(2131749878, null)));
                            break;
                        }
                    }
                }
                break;
            case 13:
                zif zifVar = (zif) obj3;
                ArrayList arrayList11 = (ArrayList) obj;
                a89 a89Var = zifVar.m1;
                ((jgf) obj2).J = true;
                yif yifVar = zifVar.R1;
                if (yifVar != null) {
                    arrayList11.add(zef.F(pm.M(8.0f) + a.getCurrentActionBarHeight()));
                    int i18 = yifVar.b;
                    ArrayList arrayList12 = yifVar.i;
                    kjd kjdVar = yifVar.e;
                    w8d f7 = yhf.h(i18).f();
                    String r = hif.r(f7);
                    String M0 = md6.M0(2131750397, null);
                    long j4 = yifVar.j;
                    ArrayList arrayList13 = arrayList12;
                    arrayList11.add(xif.i(f7, r, M0, j4 == f7.id));
                    w8d w8dVar = yifVar.k;
                    if (w8dVar != null) {
                        arrayList11.add(xif.i(w8dVar, hif.r(w8dVar), null, true));
                    }
                    boolean z2 = kjdVar.is_assigned_to_my_wallet;
                    if (!z2) {
                        String A2 = c.F(i18).A();
                        if (A2 == null) {
                            A2 = kjdVar.owner_address;
                        }
                        if (A2 != null && A2.length() >= 20) {
                            spannableStringBuilder = mz4.X0(eve.u0(eve.s6, yifVar.f), A2);
                            arrayList11.add(xif.i(null, md6.M0(2131750396, null), spannableStringBuilder, z2));
                            ajf.a(yifVar, arrayList11, 2131750723, yifVar.g, "Subscribers");
                            ajf.a(yifVar, arrayList11, 2131750697, yifVar.h, "Members");
                            float f8 = 14.0f;
                            if (!arrayList13.isEmpty()) {
                                arrayList11.add(zef.F(pm.M(14.0f)));
                                arrayList11.add(zef.v(md6.M0(2131750724, null)));
                                long e2 = bjf.e(i18, yifVar.d);
                                int size6 = arrayList13.size();
                                int i19 = 0;
                                while (i19 < size6) {
                                    ArrayList arrayList14 = arrayList13;
                                    Object obj8 = arrayList14.get(i19);
                                    int i20 = i19 + 1;
                                    w8d w8dVar2 = (w8d) obj8;
                                    float f9 = f8;
                                    arrayList11.add(xif.i(w8dVar2, hif.r(w8dVar2), md6.M0(w8dVar2.id == e2 ? 2131750423 : 2131750398, str2), j4 == w8dVar2.id));
                                    f8 = f9;
                                    i19 = i20;
                                    arrayList13 = arrayList14;
                                    str2 = null;
                                }
                            }
                            float f10 = f8;
                            arrayList11.add(zef.F(pm.M(f10)));
                            int i21 = 0;
                            for (int i22 = 1; i22 < arrayList11.size(); i22++) {
                                zef zefVar = (zef) arrayList11.get(i22);
                                if (zefVar.J(xif.class)) {
                                    f = 56.0f;
                                } else if (zefVar.a == 28) {
                                    M = pm.M(f10);
                                    i21 += M;
                                } else {
                                    f = 40.0f;
                                }
                                M = pm.M(f);
                                i21 += M;
                            }
                            arrayList11.add(zef.F(Math.max(0, pm.M(2.0f) + (((((a89Var.getMeasuredHeight() <= 0 ? a89Var.getMeasuredHeight() : pm.q.y) - a89Var.getPaddingBottom()) - pm.m) - (pm.M(8.0f) + a.getCurrentActionBarHeight())) - i21))));
                            break;
                        }
                    }
                    spannableStringBuilder = null;
                    arrayList11.add(xif.i(null, md6.M0(2131750396, null), spannableStringBuilder, z2));
                    ajf.a(yifVar, arrayList11, 2131750723, yifVar.g, "Subscribers");
                    ajf.a(yifVar, arrayList11, 2131750697, yifVar.h, "Members");
                    float f82 = 14.0f;
                    if (!arrayList13.isEmpty()) {
                    }
                    float f102 = f82;
                    arrayList11.add(zef.F(pm.M(f102)));
                    int i212 = 0;
                    while (i22 < arrayList11.size()) {
                    }
                    arrayList11.add(zef.F(Math.max(0, pm.M(2.0f) + (((((a89Var.getMeasuredHeight() <= 0 ? a89Var.getMeasuredHeight() : pm.q.y) - a89Var.getPaddingBottom()) - pm.m) - (pm.M(8.0f) + a.getCurrentActionBarHeight())) - i212))));
                }
                break;
            case 14:
                lyf lyfVar = (lyf) obj3;
                lic licVar = (lic) obj;
                bvb bvbVar = (bvb) obj2;
                if (licVar != null && !TextUtils.isEmpty(licVar.url)) {
                    lyfVar.a(null);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        i4h.u(T.getContext(), licVar.url);
                        break;
                    }
                } else {
                    if (bvbVar == null || (str = bvbVar.text) == null) {
                        str = "NO_SESSION";
                    }
                    lyfVar.a(str);
                    break;
                }
                break;
            case 15:
                szf szfVar = (szf) obj3;
                oed oedVar = (oed) obj;
                if (oedVar != null) {
                    szfVar.d1 = true;
                    szfVar.e1 = oedVar.has_password;
                    za zaVar = szfVar.a;
                    if (zaVar != null && (jgfVar = zaVar.j3) != null) {
                        jgfVar.O(true);
                        break;
                    }
                }
                break;
            case 16:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (ttd) obj, (bvb) obj2);
                break;
            default:
                ((j3g) obj3).h = false;
                break;
        }
    }
}
