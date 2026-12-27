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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class thb implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ thb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d5  */
    @Override // xfe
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
        kce kceVar;
        byte b = this.a;
        byte b2 = 3;
        String str2 = null;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                uhb uhbVar = (uhb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = uhbVar.e;
                int i3 = uhbVar.d;
                long j = uhbVar.f;
                int i4 = uhbVar.c;
                if (j != 0) {
                    bw0 g = bw0.g(i4);
                    ArrayList arrayList3 = g.k(j).a[i3];
                    int size = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList3.get(i5);
                        i5++;
                        int i6 = qhb.b;
                        zae M2 = zae.M(qhb.class);
                        M2.H = (TL_stars.StarsTransaction) obj4;
                        M2.r = true;
                        arrayList2.add(M2);
                    }
                    if (!g.k(j).e[i3]) {
                        arrayList2.add(zae.q(arrayList2.size(), 7));
                        arrayList2.add(zae.q(arrayList2.size(), 7));
                        arrayList2.add(zae.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    tfb v = tfb.v(i4, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && md5.c(i4)) {
                        if (uhbVar.n == null) {
                            uhbVar.n = new z4e();
                        }
                        uhbVar.r = c.F(i4).A();
                        ArrayList arrayList4 = arrayListArr[i3];
                        z4e z4eVar = uhbVar.n;
                        ld5 ld5Var = md5.b[i4];
                        String A = c.F(i4).A();
                        HashSet hashSet = z4eVar.a;
                        HashSet hashSet2 = z4eVar.a;
                        HashMap hashMap = z4eVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (A != null && !A.isEmpty()) {
                            hashSet2.add(A);
                        }
                        hashMap.clear();
                        z4eVar.b(4, new ArrayList(hashSet2));
                        if (ld5Var == null || ld5Var.g != null) {
                            cls = qhb.class;
                        } else {
                            cls = qhb.class;
                            if (System.currentTimeMillis() - ld5Var.e <= 600000 && i3 != 1) {
                                TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                                wallettransaction.id = "earnings:" + ld5Var.b;
                                wallettransaction.pending = true;
                                wallettransaction.amount = ld5Var.c;
                                wallettransaction.date = ld5Var.d;
                                wallettransaction.peer = new w4e(A);
                                arrayList2.add(y4e.i(wallettransaction, z4eVar));
                            }
                        }
                        HashSet e = md5.e(i4);
                        int size2 = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            int i8 = i7 + 1;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) arrayList4.get(i7);
                            String str3 = starsTransaction.id;
                            if (str3 == null || ((!e.contains(str3) && (ld5Var == null || !starsTransaction.id.equals(ld5Var.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList4;
                                i2 = i3;
                                int i9 = qhb.b;
                                zae M3 = zae.M(cls);
                                M3.H = starsTransaction;
                                M3.r = false;
                                arrayList2.add(M3);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder("earnings:");
                                sb.append((ld5Var == null || !starsTransaction.id.equals(ld5Var.g)) ? starsTransaction.id : ld5Var.b);
                                wallettransaction2.id = sb.toString();
                                wallettransaction2.pending = starsTransaction.pending && !starsTransaction.failed;
                                wallettransaction2.failed = starsTransaction.failed;
                                arrayList = arrayList4;
                                i2 = i3;
                                wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                wallettransaction2.date = starsTransaction.date;
                                wallettransaction2.peer = new w4e(A);
                                arrayList2.add(y4e.i(wallettransaction2, z4eVar));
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
                            int i11 = qhb.b;
                            zae M4 = zae.M(qhb.class);
                            M4.H = (TL_stars.StarsTransaction) obj5;
                            M4.r = false;
                            arrayList2.add(M4);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(zae.q(arrayList2.size(), 7));
                        arrayList2.add(zae.q(arrayList2.size(), 7));
                        arrayList2.add(zae.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                cnb cnbVar = (cnb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                cnbVar.p1.setText(charSequence);
                ogd ogdVar = new ogd();
                ogdVar.stickerset = c57.c0(cnbVar.L1.set);
                ogdVar.title = charSequence.toString();
                ConnectionsManager.getInstance(aee.w0).sendRequest(ogdVar, new rj1((ege) obj2, b2));
                break;
            case 2:
                lrb lrbVar = (lrb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (lrbVar.b2 || lrbVar.a2 != null) {
                    TLRPC.WebPage webPage = lrbVar.a2;
                    grb grbVar = new grb(lrbVar, (byte) 0);
                    int i12 = jrb.b;
                    zae M5 = zae.M(jrb.class);
                    M5.H = webPage;
                    M5.E = grbVar;
                    arrayList6.add(M5);
                }
                arrayList6.add(zae.k(lrbVar.S1));
                arrayList6.add(zae.D(1, null));
                zae i13 = zae.i(2, oo6.M0(2131744087, null));
                i13.N(lrbVar.g2);
                arrayList6.add(i13);
                if (lrbVar.g2) {
                    arrayList6.add(zae.k(lrbVar.T1));
                }
                arrayList6.add(zae.D(3, null));
                arrayList6.add(zae.k(lrbVar.U1));
                break;
            case 3:
                nub nubVar = (nub) obj3;
                Float f2 = (Float) obj2;
                long duration = nubVar.b1.getDuration() < 100 ? nubVar.O1.h0 : nubVar.b1.getDuration();
                float floatValue = ((f2.floatValue() / 0.96f) * 0.04f) + f2.floatValue();
                vqb vqbVar = nubVar.O1;
                float f3 = vqbVar.a0;
                float f4 = vqbVar.Z;
                float f5 = (f3 - f4) * floatValue;
                float f6 = duration;
                long j2 = (long) (f5 * f6);
                cub cubVar = nubVar.b1;
                long j3 = (long) ((f4 * f6) + j2);
                nubVar.Q1 = j3;
                cubVar.m(j3);
                rtb rtbVar = nubVar.z1;
                if (rtbVar != null) {
                    rtbVar.setCoverTime(nubVar.Q1);
                }
                vqb vqbVar2 = nubVar.O1;
                if (vqbVar2 != null && vqbVar2.g) {
                    vqbVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((wxb) obj3).h0((ArrayList) obj, (kce) obj2);
                break;
            case 5:
                ((zjd) obj3).L0((ArrayList) obj, (kce) obj2);
                break;
            case 6:
                yjd yjdVar = (yjd) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(zae.k(yjdVar.S1));
                arrayList7.add(zae.k(yjdVar.T1));
                break;
            case 7:
                ((tud) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((nvd) obj3).h0((ArrayList) obj, (kce) obj2);
                break;
            case 9:
                bwd bwdVar = (bwd) obj3;
                za5 za5Var = bwdVar.I;
                Bitmap bitmap = (Bitmap) obj2;
                bwdVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                bwdVar.w = paint;
                Bitmap bitmap2 = bwdVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                bwdVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                an.i(colorMatrix, fqd.I.o() ? 0.05f : 0.25f);
                an.h(colorMatrix, fqd.I.o() ? -0.02f : -0.04f);
                bwdVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                bwdVar.x = new Matrix();
                za5Var.b(bitmap);
                rn0.d(za5Var, bwdVar.b);
                bwdVar.J.d();
                break;
            case 10:
                o6e o6eVar = (o6e) obj3;
                String str4 = (String) obj;
                Boolean bool = (Boolean) obj2;
                y5e y5eVar = o6eVar.x1;
                n6e n6eVar = o6eVar.G1;
                if (str4 != null) {
                    o6eVar.N1 = false;
                    o6eVar.y1.setText(o6eVar.J0(str4));
                    n6eVar.D(y5eVar);
                    break;
                } else if (!o6eVar.L) {
                    if (o6eVar.N1) {
                        o6eVar.dismiss();
                        q28.e().k(q28.Y4, 1, oo6.M0(bool.booleanValue() ? 2131743396 : 2131743395, null));
                        break;
                    } else {
                        uwb.v(null, bool.booleanValue() ? 2131743396 : 2131743395, new w51((FrameLayout) o6eVar.b, o6eVar.K0), null);
                        j6e j6eVar = o6eVar.v1.e;
                        String str5 = o6eVar.u1;
                        o6eVar.t1 = str5;
                        j6eVar.setText(o6e.G0(str5, null, null));
                        n6eVar.D(y5eVar);
                        break;
                    }
                }
                break;
            case 11:
                ((mce) obj3).h0((ArrayList) obj, (kce) obj2);
                break;
            case 12:
                wce wceVar = (wce) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                vce vceVar = wceVar.U1;
                vce vceVar2 = wceVar.T1;
                if (vceVar2 != null) {
                    ArrayList arrayList9 = vceVar2.b;
                    if (!arrayList9.isEmpty()) {
                        arrayList8.add(zae.u(-2, oo6.M0(2131749257, null)));
                        int size4 = arrayList9.size();
                        int i14 = 0;
                        while (i14 < size4) {
                            Object obj6 = arrayList9.get(i14);
                            i14++;
                            arrayList8.add(p85.j((TL_stars.SavedStarGift) obj6, false, false));
                        }
                    }
                    if (!vceVar2.e) {
                        for (int i15 = 0; i15 < 3; i15++) {
                            zae q = zae.q(10 + i15, 35);
                            q.v = 1;
                            arrayList8.add(q);
                        }
                        break;
                    } else {
                        ArrayList arrayList10 = vceVar.b;
                        if (!arrayList10.isEmpty()) {
                            arrayList8.add(zae.u(-3, oo6.M0(2131749258, null)));
                            int size5 = arrayList10.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj7 = arrayList10.get(i16);
                                i16++;
                                arrayList8.add(p85.j((TL_stars.SavedStarGift) obj7, false, false));
                            }
                        }
                        if (!vceVar.e) {
                            for (int i17 = 0; i17 < 3; i17++) {
                                zae q2 = zae.q(20 + i17, 35);
                                q2.v = 1;
                                arrayList8.add(q2);
                            }
                            break;
                        } else if (arrayList9.isEmpty() && arrayList10.isEmpty()) {
                            arrayList8.add(zae.g(oo6.M0(2131749878, null)));
                            break;
                        }
                    }
                }
                break;
            case 13:
                ffe ffeVar = (ffe) obj3;
                ArrayList arrayList11 = (ArrayList) obj;
                pn9 pn9Var = ffeVar.m1;
                ((kce) obj2).J = true;
                efe efeVar = ffeVar.R1;
                if (efeVar != null) {
                    arrayList11.add(zae.F(an.M(8.0f) + a.getCurrentActionBarHeight()));
                    int i18 = efeVar.b;
                    ArrayList arrayList12 = efeVar.i;
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = efeVar.e;
                    TLRPC.User f7 = aee.h(i18).f();
                    String r = nee.r(f7);
                    String M0 = oo6.M0(2131750397, null);
                    long j4 = efeVar.j;
                    ArrayList arrayList13 = arrayList12;
                    arrayList11.add(dfe.i(f7, r, M0, j4 == f7.id));
                    TLRPC.User user = efeVar.k;
                    if (user != null) {
                        arrayList11.add(dfe.i(user, nee.r(user), null, true));
                    }
                    boolean z2 = tL_collectibleInfo.is_assigned_to_my_wallet;
                    if (!z2) {
                        String A2 = c.F(i18).A();
                        if (A2 == null) {
                            A2 = tL_collectibleInfo.owner_address;
                        }
                        if (A2 != null && A2.length() >= 20) {
                            spannableStringBuilder = a85.X0(fqd.u0(fqd.s6, efeVar.f), A2);
                            arrayList11.add(dfe.i(null, oo6.M0(2131750396, null), spannableStringBuilder, z2));
                            gfe.a(efeVar, arrayList11, 2131750723, efeVar.g, "Subscribers");
                            gfe.a(efeVar, arrayList11, 2131750697, efeVar.h, "Members");
                            float f8 = 14.0f;
                            if (!arrayList13.isEmpty()) {
                                arrayList11.add(zae.F(an.M(14.0f)));
                                arrayList11.add(zae.v(oo6.M0(2131750724, null)));
                                long e2 = ife.e(i18, efeVar.d);
                                int size6 = arrayList13.size();
                                int i19 = 0;
                                while (i19 < size6) {
                                    ArrayList arrayList14 = arrayList13;
                                    Object obj8 = arrayList14.get(i19);
                                    int i20 = i19 + 1;
                                    TLRPC.User user2 = (TLRPC.User) obj8;
                                    float f9 = f8;
                                    arrayList11.add(dfe.i(user2, nee.r(user2), oo6.M0(user2.id == e2 ? 2131750423 : 2131750398, str2), j4 == user2.id));
                                    f8 = f9;
                                    i19 = i20;
                                    arrayList13 = arrayList14;
                                    str2 = null;
                                }
                            }
                            float f10 = f8;
                            arrayList11.add(zae.F(an.M(f10)));
                            int i21 = 0;
                            for (int i22 = 1; i22 < arrayList11.size(); i22++) {
                                zae zaeVar = (zae) arrayList11.get(i22);
                                if (zaeVar.J(dfe.class)) {
                                    f = 56.0f;
                                } else if (zaeVar.a == 28) {
                                    M = an.M(f10);
                                    i21 += M;
                                } else {
                                    f = 40.0f;
                                }
                                M = an.M(f);
                                i21 += M;
                            }
                            arrayList11.add(zae.F(Math.max(0, an.M(2.0f) + (((((pn9Var.getMeasuredHeight() <= 0 ? pn9Var.getMeasuredHeight() : an.q.y) - pn9Var.getPaddingBottom()) - an.m) - (an.M(8.0f) + a.getCurrentActionBarHeight())) - i21))));
                            break;
                        }
                    }
                    spannableStringBuilder = null;
                    arrayList11.add(dfe.i(null, oo6.M0(2131750396, null), spannableStringBuilder, z2));
                    gfe.a(efeVar, arrayList11, 2131750723, efeVar.g, "Subscribers");
                    gfe.a(efeVar, arrayList11, 2131750697, efeVar.h, "Members");
                    float f82 = 14.0f;
                    if (!arrayList13.isEmpty()) {
                    }
                    float f102 = f82;
                    arrayList11.add(zae.F(an.M(f102)));
                    int i212 = 0;
                    while (i22 < arrayList11.size()) {
                    }
                    arrayList11.add(zae.F(Math.max(0, an.M(2.0f) + (((((pn9Var.getMeasuredHeight() <= 0 ? pn9Var.getMeasuredHeight() : an.q.y) - pn9Var.getPaddingBottom()) - an.m) - (an.M(8.0f) + a.getCurrentActionBarHeight())) - i212))));
                }
                break;
            case 14:
                que queVar = (que) obj3;
                a5c a5cVar = (a5c) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (a5cVar != null && !TextUtils.isEmpty(a5cVar.url)) {
                    queVar.a(null);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        f31.u(T.getContext(), a5cVar.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str = tL_error.text) == null) {
                        str = "NO_SESSION";
                    }
                    queVar.a(str);
                    break;
                }
                break;
            case 15:
                bwe bweVar = (bwe) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    bweVar.d1 = true;
                    bweVar.e1 = password.has_password;
                    za zaVar = bweVar.a;
                    if (zaVar != null && (kceVar = zaVar.j3) != null) {
                        kceVar.O(true);
                        break;
                    }
                }
                break;
            case 16:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (uoc) obj, (TLRPC.TL_error) obj2);
                break;
            default:
                ((vze) obj3).h = false;
                break;
        }
    }
}
