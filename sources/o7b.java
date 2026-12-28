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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o7b implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o7b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d5  */
    @Override // w7f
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
        o4f o4fVar;
        byte b = this.a;
        byte b2 = 3;
        String str2 = null;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                p7b p7bVar = (p7b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = p7bVar.e;
                int i3 = p7bVar.d;
                long j = p7bVar.f;
                int i4 = p7bVar.c;
                if (j != 0) {
                    bv0 g = bv0.g(i4);
                    ArrayList arrayList3 = g.k(j).a[i3];
                    int size = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList3.get(i5);
                        i5++;
                        int i6 = l7b.b;
                        d3f M2 = d3f.M(l7b.class);
                        M2.H = (TL_stars.StarsTransaction) obj4;
                        M2.r = true;
                        arrayList2.add(M2);
                    }
                    if (!g.k(j).e[i3]) {
                        arrayList2.add(d3f.q(arrayList2.size(), 7));
                        arrayList2.add(d3f.q(arrayList2.size(), 7));
                        arrayList2.add(d3f.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    o5b v = o5b.v(i4, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && k95.c(i4)) {
                        if (p7bVar.n == null) {
                            p7bVar.n = new nxe();
                        }
                        p7bVar.r = c.F(i4).A();
                        ArrayList arrayList4 = arrayListArr[i3];
                        nxe nxeVar = p7bVar.n;
                        j95 j95Var = k95.b[i4];
                        String A = c.F(i4).A();
                        HashSet hashSet = nxeVar.a;
                        HashSet hashSet2 = nxeVar.a;
                        HashMap hashMap = nxeVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (A != null && !A.isEmpty()) {
                            hashSet2.add(A);
                        }
                        hashMap.clear();
                        nxeVar.b(4, new ArrayList(hashSet2));
                        if (j95Var == null || j95Var.g != null) {
                            cls = l7b.class;
                        } else {
                            cls = l7b.class;
                            if (System.currentTimeMillis() - j95Var.e <= 600000 && i3 != 1) {
                                TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                                wallettransaction.id = "earnings:" + j95Var.b;
                                wallettransaction.pending = true;
                                wallettransaction.amount = j95Var.c;
                                wallettransaction.date = j95Var.d;
                                wallettransaction.peer = new kxe(A);
                                arrayList2.add(mxe.i(wallettransaction, nxeVar));
                            }
                        }
                        HashSet e = k95.e(i4);
                        int size2 = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            int i8 = i7 + 1;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) arrayList4.get(i7);
                            String str3 = starsTransaction.id;
                            if (str3 == null || ((!e.contains(str3) && (j95Var == null || !starsTransaction.id.equals(j95Var.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList4;
                                i2 = i3;
                                int i9 = l7b.b;
                                d3f M3 = d3f.M(cls);
                                M3.H = starsTransaction;
                                M3.r = false;
                                arrayList2.add(M3);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder("earnings:");
                                sb.append((j95Var == null || !starsTransaction.id.equals(j95Var.g)) ? starsTransaction.id : j95Var.b);
                                wallettransaction2.id = sb.toString();
                                wallettransaction2.pending = starsTransaction.pending && !starsTransaction.failed;
                                wallettransaction2.failed = starsTransaction.failed;
                                arrayList = arrayList4;
                                i2 = i3;
                                wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                wallettransaction2.date = starsTransaction.date;
                                wallettransaction2.peer = new kxe(A);
                                arrayList2.add(mxe.i(wallettransaction2, nxeVar));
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
                            int i11 = l7b.b;
                            d3f M4 = d3f.M(l7b.class);
                            M4.H = (TL_stars.StarsTransaction) obj5;
                            M4.r = false;
                            arrayList2.add(M4);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(d3f.q(arrayList2.size(), 7));
                        arrayList2.add(d3f.q(arrayList2.size(), 7));
                        arrayList2.add(d3f.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                tcb tcbVar = (tcb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                tcbVar.p1.setText(charSequence);
                w9e w9eVar = new w9e();
                w9eVar.stickerset = sy6.c0(tcbVar.L1.set);
                w9eVar.title = charSequence.toString();
                ConnectionsManager.getInstance(b6f.w0).sendRequest(w9eVar, new hi1((d8f) obj2, b2));
                break;
            case 2:
                zgb zgbVar = (zgb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (zgbVar.b2 || zgbVar.a2 != null) {
                    j2d j2dVar = zgbVar.a2;
                    ugb ugbVar = new ugb(zgbVar, (byte) 0);
                    int i12 = xgb.b;
                    d3f M5 = d3f.M(xgb.class);
                    M5.H = j2dVar;
                    M5.E = ugbVar;
                    arrayList6.add(M5);
                }
                arrayList6.add(d3f.k(zgbVar.S1));
                arrayList6.add(d3f.D(1, null));
                d3f i13 = d3f.i(2, ki6.M0(2131744087, null));
                i13.N(zgbVar.g2);
                arrayList6.add(i13);
                if (zgbVar.g2) {
                    arrayList6.add(d3f.k(zgbVar.T1));
                }
                arrayList6.add(d3f.D(3, null));
                arrayList6.add(d3f.k(zgbVar.U1));
                break;
            case 3:
                xjb xjbVar = (xjb) obj3;
                Float f2 = (Float) obj2;
                long duration = xjbVar.b1.getDuration() < 100 ? xjbVar.O1.h0 : xjbVar.b1.getDuration();
                float floatValue = ((f2.floatValue() / 0.96f) * 0.04f) + f2.floatValue();
                kgb kgbVar = xjbVar.O1;
                float f3 = kgbVar.a0;
                float f4 = kgbVar.Z;
                float f5 = (f3 - f4) * floatValue;
                float f6 = duration;
                long j2 = (long) (f5 * f6);
                mjb mjbVar = xjbVar.b1;
                long j3 = (long) ((f4 * f6) + j2);
                xjbVar.Q1 = j3;
                mjbVar.m(j3);
                bjb bjbVar = xjbVar.z1;
                if (bjbVar != null) {
                    bjbVar.setCoverTime(xjbVar.Q1);
                }
                kgb kgbVar2 = xjbVar.O1;
                if (kgbVar2 != null && kgbVar2.g) {
                    kgbVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((fnb) obj3).h0((ArrayList) obj, (o4f) obj2);
                break;
            case 5:
                ((ade) obj3).L0((ArrayList) obj, (o4f) obj2);
                break;
            case 6:
                zce zceVar = (zce) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(d3f.k(zceVar.S1));
                arrayList7.add(d3f.k(zceVar.T1));
                break;
            case 7:
                ((ine) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((boe) obj3).h0((ArrayList) obj, (o4f) obj2);
                break;
            case 9:
                ooe ooeVar = (ooe) obj3;
                y65 y65Var = ooeVar.I;
                Bitmap bitmap = (Bitmap) obj2;
                ooeVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                ooeVar.w = paint;
                Bitmap bitmap2 = ooeVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                ooeVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                nm.i(colorMatrix, aje.I.o() ? 0.05f : 0.25f);
                nm.h(colorMatrix, aje.I.o() ? -0.02f : -0.04f);
                ooeVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                ooeVar.x = new Matrix();
                y65Var.b(bitmap);
                vm0.d(y65Var, ooeVar.b);
                ooeVar.J.d();
                break;
            case 10:
                yye yyeVar = (yye) obj3;
                String str4 = (String) obj;
                Boolean bool = (Boolean) obj2;
                am8 am8Var = yyeVar.x1;
                xye xyeVar = yyeVar.G1;
                if (str4 != null) {
                    yyeVar.N1 = false;
                    yyeVar.y1.setText(yyeVar.J0(str4));
                    xyeVar.D(am8Var);
                    break;
                } else if (!yyeVar.L) {
                    if (yyeVar.N1) {
                        yyeVar.dismiss();
                        yv7.e().k(yv7.Y4, 1, ki6.M0(bool.booleanValue() ? 2131743396 : 2131743395, null));
                        break;
                    } else {
                        emb.w(null, bool.booleanValue() ? 2131743396 : 2131743395, new u41((FrameLayout) yyeVar.b, yyeVar.K0), null);
                        uye uyeVar = yyeVar.v1.e;
                        String str5 = yyeVar.u1;
                        yyeVar.t1 = str5;
                        uyeVar.setText(yye.G0(str5, null, null));
                        xyeVar.D(am8Var);
                        break;
                    }
                }
                break;
            case 11:
                ((q4f) obj3).h0((ArrayList) obj, (o4f) obj2);
                break;
            case 12:
                a5f a5fVar = (a5f) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                z4f z4fVar = a5fVar.U1;
                z4f z4fVar2 = a5fVar.T1;
                if (z4fVar2 != null) {
                    ArrayList arrayList9 = z4fVar2.b;
                    if (!arrayList9.isEmpty()) {
                        arrayList8.add(d3f.u(-2, ki6.M0(2131749257, null)));
                        int size4 = arrayList9.size();
                        int i14 = 0;
                        while (i14 < size4) {
                            Object obj6 = arrayList9.get(i14);
                            i14++;
                            arrayList8.add(o45.j((dmc) obj6, false, false));
                        }
                    }
                    if (!z4fVar2.e) {
                        for (int i15 = 0; i15 < 3; i15++) {
                            d3f q = d3f.q(10 + i15, 35);
                            q.v = 1;
                            arrayList8.add(q);
                        }
                        break;
                    } else {
                        ArrayList arrayList10 = z4fVar.b;
                        if (!arrayList10.isEmpty()) {
                            arrayList8.add(d3f.u(-3, ki6.M0(2131749258, null)));
                            int size5 = arrayList10.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj7 = arrayList10.get(i16);
                                i16++;
                                arrayList8.add(o45.j((dmc) obj7, false, false));
                            }
                        }
                        if (!z4fVar.e) {
                            for (int i17 = 0; i17 < 3; i17++) {
                                d3f q2 = d3f.q(20 + i17, 35);
                                q2.v = 1;
                                arrayList8.add(q2);
                            }
                            break;
                        } else if (arrayList9.isEmpty() && arrayList10.isEmpty()) {
                            arrayList8.add(d3f.g(ki6.M0(2131749878, null)));
                            break;
                        }
                    }
                }
                break;
            case 13:
                e7f e7fVar = (e7f) obj3;
                ArrayList arrayList11 = (ArrayList) obj;
                kf9 kf9Var = e7fVar.m1;
                ((o4f) obj2).J = true;
                d7f d7fVar = e7fVar.R1;
                if (d7fVar != null) {
                    arrayList11.add(d3f.F(nm.M(8.0f) + a.getCurrentActionBarHeight()));
                    int i18 = d7fVar.b;
                    ArrayList arrayList12 = d7fVar.i;
                    j8d j8dVar = d7fVar.e;
                    qzc f7 = b6f.h(i18).f();
                    String r = n6f.r(f7);
                    String M0 = ki6.M0(2131750397, null);
                    long j4 = d7fVar.j;
                    ArrayList arrayList13 = arrayList12;
                    arrayList11.add(c7f.i(f7, r, M0, j4 == f7.id));
                    qzc qzcVar = d7fVar.k;
                    if (qzcVar != null) {
                        arrayList11.add(c7f.i(qzcVar, n6f.r(qzcVar), null, true));
                    }
                    boolean z2 = j8dVar.is_assigned_to_my_wallet;
                    if (!z2) {
                        String A2 = c.F(i18).A();
                        if (A2 == null) {
                            A2 = j8dVar.owner_address;
                        }
                        if (A2 != null && A2.length() >= 20) {
                            spannableStringBuilder = z35.X0(aje.u0(aje.s6, d7fVar.f), A2);
                            arrayList11.add(c7f.i(null, ki6.M0(2131750396, null), spannableStringBuilder, z2));
                            f7f.a(d7fVar, arrayList11, 2131750723, d7fVar.g, "Subscribers");
                            f7f.a(d7fVar, arrayList11, 2131750697, d7fVar.h, "Members");
                            float f8 = 14.0f;
                            if (!arrayList13.isEmpty()) {
                                arrayList11.add(d3f.F(nm.M(14.0f)));
                                arrayList11.add(d3f.v(ki6.M0(2131750724, null)));
                                long e2 = h7f.e(i18, d7fVar.d);
                                int size6 = arrayList13.size();
                                int i19 = 0;
                                while (i19 < size6) {
                                    ArrayList arrayList14 = arrayList13;
                                    Object obj8 = arrayList14.get(i19);
                                    int i20 = i19 + 1;
                                    qzc qzcVar2 = (qzc) obj8;
                                    float f9 = f8;
                                    arrayList11.add(c7f.i(qzcVar2, n6f.r(qzcVar2), ki6.M0(qzcVar2.id == e2 ? 2131750423 : 2131750398, str2), j4 == qzcVar2.id));
                                    f8 = f9;
                                    i19 = i20;
                                    arrayList13 = arrayList14;
                                    str2 = null;
                                }
                            }
                            float f10 = f8;
                            arrayList11.add(d3f.F(nm.M(f10)));
                            int i21 = 0;
                            for (int i22 = 1; i22 < arrayList11.size(); i22++) {
                                d3f d3fVar = (d3f) arrayList11.get(i22);
                                if (d3fVar.J(c7f.class)) {
                                    f = 56.0f;
                                } else if (d3fVar.a == 28) {
                                    M = nm.M(f10);
                                    i21 += M;
                                } else {
                                    f = 40.0f;
                                }
                                M = nm.M(f);
                                i21 += M;
                            }
                            arrayList11.add(d3f.F(Math.max(0, nm.M(2.0f) + (((((kf9Var.getMeasuredHeight() <= 0 ? kf9Var.getMeasuredHeight() : nm.q.y) - kf9Var.getPaddingBottom()) - nm.m) - (nm.M(8.0f) + a.getCurrentActionBarHeight())) - i21))));
                            break;
                        }
                    }
                    spannableStringBuilder = null;
                    arrayList11.add(c7f.i(null, ki6.M0(2131750396, null), spannableStringBuilder, z2));
                    f7f.a(d7fVar, arrayList11, 2131750723, d7fVar.g, "Subscribers");
                    f7f.a(d7fVar, arrayList11, 2131750697, d7fVar.h, "Members");
                    float f82 = 14.0f;
                    if (!arrayList13.isEmpty()) {
                    }
                    float f102 = f82;
                    arrayList11.add(d3f.F(nm.M(f102)));
                    int i212 = 0;
                    while (i22 < arrayList11.size()) {
                    }
                    arrayList11.add(d3f.F(Math.max(0, nm.M(2.0f) + (((((kf9Var.getMeasuredHeight() <= 0 ? kf9Var.getMeasuredHeight() : nm.q.y) - kf9Var.getPaddingBottom()) - nm.m) - (nm.M(8.0f) + a.getCurrentActionBarHeight())) - i212))));
                }
                break;
            case 14:
                rmf rmfVar = (rmf) obj3;
                dhc dhcVar = (dhc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (dhcVar != null && !TextUtils.isEmpty(dhcVar.url)) {
                    rmfVar.a(null);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        e21.u(T.getContext(), dhcVar.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str = tL_error.text) == null) {
                        str = "NO_SESSION";
                    }
                    rmfVar.a(str);
                    break;
                }
                break;
            case 15:
                cof cofVar = (cof) obj3;
                p3d p3dVar = (p3d) obj;
                if (p3dVar != null) {
                    cofVar.d1 = true;
                    cofVar.e1 = p3dVar.has_password;
                    xa xaVar = cofVar.a;
                    if (xaVar != null && (o4fVar = xaVar.j3) != null) {
                        o4fVar.O(true);
                        break;
                    }
                }
                break;
            case 16:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (zhd) obj, (TLRPC.TL_error) obj2);
                break;
            default:
                ((wrf) obj3).h = false;
                break;
        }
    }
}
