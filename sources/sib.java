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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sib implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sib(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d5  */
    @Override // jhe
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
        wde wdeVar;
        byte b = this.a;
        byte b2 = 3;
        String str2 = null;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                tib tibVar = (tib) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = tibVar.e;
                int i3 = tibVar.d;
                long j = tibVar.f;
                int i4 = tibVar.c;
                if (j != 0) {
                    bw0 g = bw0.g(i4);
                    ArrayList arrayList3 = g.k(j).a[i3];
                    int size = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList3.get(i5);
                        i5++;
                        int i6 = pib.b;
                        lce M2 = lce.M(pib.class);
                        M2.H = (TL_stars.StarsTransaction) obj4;
                        M2.r = true;
                        arrayList2.add(M2);
                    }
                    if (!g.k(j).e[i3]) {
                        arrayList2.add(lce.q(arrayList2.size(), 7));
                        arrayList2.add(lce.q(arrayList2.size(), 7));
                        arrayList2.add(lce.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    sgb v = sgb.v(i4, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && nd5.c(i4)) {
                        if (tibVar.n == null) {
                            tibVar.n = new l6e();
                        }
                        tibVar.r = c.F(i4).A();
                        ArrayList arrayList4 = arrayListArr[i3];
                        l6e l6eVar = tibVar.n;
                        md5 md5Var = nd5.b[i4];
                        String A = c.F(i4).A();
                        HashSet hashSet = l6eVar.a;
                        HashSet hashSet2 = l6eVar.a;
                        HashMap hashMap = l6eVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (A != null && !A.isEmpty()) {
                            hashSet2.add(A);
                        }
                        hashMap.clear();
                        l6eVar.b(4, new ArrayList(hashSet2));
                        if (md5Var == null || md5Var.g != null) {
                            cls = pib.class;
                        } else {
                            cls = pib.class;
                            if (System.currentTimeMillis() - md5Var.e <= 600000 && i3 != 1) {
                                TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                                wallettransaction.id = "earnings:" + md5Var.b;
                                wallettransaction.pending = true;
                                wallettransaction.amount = md5Var.c;
                                wallettransaction.date = md5Var.d;
                                wallettransaction.peer = new i6e(A);
                                arrayList2.add(k6e.i(wallettransaction, l6eVar));
                            }
                        }
                        HashSet e = nd5.e(i4);
                        int size2 = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            int i8 = i7 + 1;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) arrayList4.get(i7);
                            String str3 = starsTransaction.id;
                            if (str3 == null || ((!e.contains(str3) && (md5Var == null || !starsTransaction.id.equals(md5Var.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList4;
                                i2 = i3;
                                int i9 = pib.b;
                                lce M3 = lce.M(cls);
                                M3.H = starsTransaction;
                                M3.r = false;
                                arrayList2.add(M3);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder("earnings:");
                                sb.append((md5Var == null || !starsTransaction.id.equals(md5Var.g)) ? starsTransaction.id : md5Var.b);
                                wallettransaction2.id = sb.toString();
                                wallettransaction2.pending = starsTransaction.pending && !starsTransaction.failed;
                                wallettransaction2.failed = starsTransaction.failed;
                                arrayList = arrayList4;
                                i2 = i3;
                                wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                wallettransaction2.date = starsTransaction.date;
                                wallettransaction2.peer = new i6e(A);
                                arrayList2.add(k6e.i(wallettransaction2, l6eVar));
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
                            int i11 = pib.b;
                            lce M4 = lce.M(pib.class);
                            M4.H = (TL_stars.StarsTransaction) obj5;
                            M4.r = false;
                            arrayList2.add(M4);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(lce.q(arrayList2.size(), 7));
                        arrayList2.add(lce.q(arrayList2.size(), 7));
                        arrayList2.add(lce.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                bob bobVar = (bob) obj3;
                CharSequence charSequence = (CharSequence) obj;
                bobVar.p1.setText(charSequence);
                yhd yhdVar = new yhd();
                yhdVar.stickerset = q57.c0(bobVar.L1.set);
                yhdVar.title = charSequence.toString();
                ConnectionsManager.getInstance(mfe.w0).sendRequest(yhdVar, new sj1((qhe) obj2, b2));
                break;
            case 2:
                ksb ksbVar = (ksb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (ksbVar.b2 || ksbVar.a2 != null) {
                    TLRPC.WebPage webPage = ksbVar.a2;
                    fsb fsbVar = new fsb(ksbVar, (byte) 0);
                    int i12 = isb.b;
                    lce M5 = lce.M(isb.class);
                    M5.H = webPage;
                    M5.E = fsbVar;
                    arrayList6.add(M5);
                }
                arrayList6.add(lce.k(ksbVar.S1));
                arrayList6.add(lce.D(1, null));
                lce i13 = lce.i(2, qo6.M0(2131744087, null));
                i13.N(ksbVar.g2);
                arrayList6.add(i13);
                if (ksbVar.g2) {
                    arrayList6.add(lce.k(ksbVar.T1));
                }
                arrayList6.add(lce.D(3, null));
                arrayList6.add(lce.k(ksbVar.U1));
                break;
            case 3:
                lvb lvbVar = (lvb) obj3;
                Float f2 = (Float) obj2;
                long duration = lvbVar.b1.getDuration() < 100 ? lvbVar.O1.h0 : lvbVar.b1.getDuration();
                float floatValue = ((f2.floatValue() / 0.96f) * 0.04f) + f2.floatValue();
                urb urbVar = lvbVar.O1;
                float f3 = urbVar.a0;
                float f4 = urbVar.Z;
                float f5 = (f3 - f4) * floatValue;
                float f6 = duration;
                long j2 = (long) (f5 * f6);
                bvb bvbVar = lvbVar.b1;
                long j3 = (long) ((f4 * f6) + j2);
                lvbVar.Q1 = j3;
                bvbVar.m(j3);
                qub qubVar = lvbVar.z1;
                if (qubVar != null) {
                    qubVar.setCoverTime(lvbVar.Q1);
                }
                urb urbVar2 = lvbVar.O1;
                if (urbVar2 != null && urbVar2.g) {
                    urbVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((dzb) obj3).h0((ArrayList) obj, (wde) obj2);
                break;
            case 5:
                ((ild) obj3).L0((ArrayList) obj, (wde) obj2);
                break;
            case 6:
                hld hldVar = (hld) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(lce.k(hldVar.S1));
                arrayList7.add(lce.k(hldVar.T1));
                break;
            case 7:
                ((gwd) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((axd) obj3).h0((ArrayList) obj, (wde) obj2);
                break;
            case 9:
                nxd nxdVar = (nxd) obj3;
                ab5 ab5Var = nxdVar.I;
                Bitmap bitmap = (Bitmap) obj2;
                nxdVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                nxdVar.w = paint;
                Bitmap bitmap2 = nxdVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                nxdVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                an.i(colorMatrix, ord.I.o() ? 0.05f : 0.25f);
                an.h(colorMatrix, ord.I.o() ? -0.02f : -0.04f);
                nxdVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                nxdVar.x = new Matrix();
                ab5Var.b(bitmap);
                rn0.d(ab5Var, nxdVar.b);
                nxdVar.J.d();
                break;
            case 10:
                a8e a8eVar = (a8e) obj3;
                String str4 = (String) obj;
                Boolean bool = (Boolean) obj2;
                k7e k7eVar = a8eVar.x1;
                z7e z7eVar = a8eVar.G1;
                if (str4 != null) {
                    a8eVar.N1 = false;
                    a8eVar.y1.setText(a8eVar.J0(str4));
                    z7eVar.D(k7eVar);
                    break;
                } else if (!a8eVar.L) {
                    if (a8eVar.N1) {
                        a8eVar.dismiss();
                        e38.e().k(e38.Y4, 1, qo6.M0(bool.booleanValue() ? 2131743396 : 2131743395, null));
                        break;
                    } else {
                        ayb.v(null, bool.booleanValue() ? 2131743396 : 2131743395, new x51((FrameLayout) a8eVar.b, a8eVar.K0), null);
                        v7e v7eVar = a8eVar.v1.e;
                        String str5 = a8eVar.u1;
                        a8eVar.t1 = str5;
                        v7eVar.setText(a8e.G0(str5, null, null));
                        z7eVar.D(k7eVar);
                        break;
                    }
                }
                break;
            case 11:
                ((yde) obj3).h0((ArrayList) obj, (wde) obj2);
                break;
            case 12:
                iee ieeVar = (iee) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                hee heeVar = ieeVar.U1;
                hee heeVar2 = ieeVar.T1;
                if (heeVar2 != null) {
                    ArrayList arrayList9 = heeVar2.b;
                    if (!arrayList9.isEmpty()) {
                        arrayList8.add(lce.u(-2, qo6.M0(2131749257, null)));
                        int size4 = arrayList9.size();
                        int i14 = 0;
                        while (i14 < size4) {
                            Object obj6 = arrayList9.get(i14);
                            i14++;
                            arrayList8.add(q85.j((TL_stars.SavedStarGift) obj6, false, false));
                        }
                    }
                    if (!heeVar2.e) {
                        for (int i15 = 0; i15 < 3; i15++) {
                            lce q = lce.q(10 + i15, 35);
                            q.v = 1;
                            arrayList8.add(q);
                        }
                        break;
                    } else {
                        ArrayList arrayList10 = heeVar.b;
                        if (!arrayList10.isEmpty()) {
                            arrayList8.add(lce.u(-3, qo6.M0(2131749258, null)));
                            int size5 = arrayList10.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj7 = arrayList10.get(i16);
                                i16++;
                                arrayList8.add(q85.j((TL_stars.SavedStarGift) obj7, false, false));
                            }
                        }
                        if (!heeVar.e) {
                            for (int i17 = 0; i17 < 3; i17++) {
                                lce q2 = lce.q(20 + i17, 35);
                                q2.v = 1;
                                arrayList8.add(q2);
                            }
                            break;
                        } else if (arrayList9.isEmpty() && arrayList10.isEmpty()) {
                            arrayList8.add(lce.g(qo6.M0(2131749878, null)));
                            break;
                        }
                    }
                }
                break;
            case 13:
                sge sgeVar = (sge) obj3;
                ArrayList arrayList11 = (ArrayList) obj;
                oo9 oo9Var = sgeVar.m1;
                ((wde) obj2).J = true;
                rge rgeVar = sgeVar.R1;
                if (rgeVar != null) {
                    arrayList11.add(lce.F(an.M(8.0f) + a.getCurrentActionBarHeight()));
                    int i18 = rgeVar.b;
                    ArrayList arrayList12 = rgeVar.i;
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = rgeVar.e;
                    TLRPC.User f7 = mfe.h(i18).f();
                    String r = zfe.r(f7);
                    String M0 = qo6.M0(2131750397, null);
                    long j4 = rgeVar.j;
                    ArrayList arrayList13 = arrayList12;
                    arrayList11.add(qge.i(f7, r, M0, j4 == f7.id));
                    TLRPC.User user = rgeVar.k;
                    if (user != null) {
                        arrayList11.add(qge.i(user, zfe.r(user), null, true));
                    }
                    boolean z2 = tL_collectibleInfo.is_assigned_to_my_wallet;
                    if (!z2) {
                        String A2 = c.F(i18).A();
                        if (A2 == null) {
                            A2 = tL_collectibleInfo.owner_address;
                        }
                        if (A2 != null && A2.length() >= 20) {
                            spannableStringBuilder = b85.X0(ord.u0(ord.s6, rgeVar.f), A2);
                            arrayList11.add(qge.i(null, qo6.M0(2131750396, null), spannableStringBuilder, z2));
                            tge.a(rgeVar, arrayList11, 2131750723, rgeVar.g, "Subscribers");
                            tge.a(rgeVar, arrayList11, 2131750697, rgeVar.h, "Members");
                            float f8 = 14.0f;
                            if (!arrayList13.isEmpty()) {
                                arrayList11.add(lce.F(an.M(14.0f)));
                                arrayList11.add(lce.v(qo6.M0(2131750724, null)));
                                long e2 = uge.e(i18, rgeVar.d);
                                int size6 = arrayList13.size();
                                int i19 = 0;
                                while (i19 < size6) {
                                    ArrayList arrayList14 = arrayList13;
                                    Object obj8 = arrayList14.get(i19);
                                    int i20 = i19 + 1;
                                    TLRPC.User user2 = (TLRPC.User) obj8;
                                    float f9 = f8;
                                    arrayList11.add(qge.i(user2, zfe.r(user2), qo6.M0(user2.id == e2 ? 2131750423 : 2131750398, str2), j4 == user2.id));
                                    f8 = f9;
                                    i19 = i20;
                                    arrayList13 = arrayList14;
                                    str2 = null;
                                }
                            }
                            float f10 = f8;
                            arrayList11.add(lce.F(an.M(f10)));
                            int i21 = 0;
                            for (int i22 = 1; i22 < arrayList11.size(); i22++) {
                                lce lceVar = (lce) arrayList11.get(i22);
                                if (lceVar.J(qge.class)) {
                                    f = 56.0f;
                                } else if (lceVar.a == 28) {
                                    M = an.M(f10);
                                    i21 += M;
                                } else {
                                    f = 40.0f;
                                }
                                M = an.M(f);
                                i21 += M;
                            }
                            arrayList11.add(lce.F(Math.max(0, an.M(2.0f) + (((((oo9Var.getMeasuredHeight() <= 0 ? oo9Var.getMeasuredHeight() : an.q.y) - oo9Var.getPaddingBottom()) - an.m) - (an.M(8.0f) + a.getCurrentActionBarHeight())) - i21))));
                            break;
                        }
                    }
                    spannableStringBuilder = null;
                    arrayList11.add(qge.i(null, qo6.M0(2131750396, null), spannableStringBuilder, z2));
                    tge.a(rgeVar, arrayList11, 2131750723, rgeVar.g, "Subscribers");
                    tge.a(rgeVar, arrayList11, 2131750697, rgeVar.h, "Members");
                    float f82 = 14.0f;
                    if (!arrayList13.isEmpty()) {
                    }
                    float f102 = f82;
                    arrayList11.add(lce.F(an.M(f102)));
                    int i212 = 0;
                    while (i22 < arrayList11.size()) {
                    }
                    arrayList11.add(lce.F(Math.max(0, an.M(2.0f) + (((((oo9Var.getMeasuredHeight() <= 0 ? oo9Var.getMeasuredHeight() : an.q.y) - oo9Var.getPaddingBottom()) - an.m) - (an.M(8.0f) + a.getCurrentActionBarHeight())) - i212))));
                }
                break;
            case 14:
                ewe eweVar = (ewe) obj3;
                i6c i6cVar = (i6c) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (i6cVar != null && !TextUtils.isEmpty(i6cVar.url)) {
                    eweVar.a(null);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        g31.u(T.getContext(), i6cVar.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str = tL_error.text) == null) {
                        str = "NO_SESSION";
                    }
                    eweVar.a(str);
                    break;
                }
                break;
            case 15:
                pxe pxeVar = (pxe) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    pxeVar.d1 = true;
                    pxeVar.e1 = password.has_password;
                    za zaVar = pxeVar.a;
                    if (zaVar != null && (wdeVar = zaVar.j3) != null) {
                        wdeVar.O(true);
                        break;
                    }
                }
                break;
            case 16:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (cqc) obj, (TLRPC.TL_error) obj2);
                break;
            default:
                ((k1f) obj3).h = false;
                break;
        }
    }
}
