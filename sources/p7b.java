// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p7b implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p7b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        ArrayList arrayList;
        int i2;
        String str2;
        rhc rhcVar;
        String str3;
        byte b = this.a;
        byte b2 = 3;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                q7b q7bVar = (q7b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = q7bVar.e;
                int i4 = q7bVar.d;
                long j = q7bVar.f;
                int i5 = q7bVar.c;
                if (j == 0) {
                    o5b v = o5b.v(i5, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && c75.c(i5)) {
                        if (q7bVar.n == null) {
                            q7bVar.n = new qac();
                        }
                        q7bVar.r = c.D(i5).y();
                        ArrayList arrayList3 = arrayListArr[i4];
                        qac qacVar = q7bVar.n;
                        b75 b75Var = c75.b[i5];
                        String y = c.D(i5).y();
                        HashSet hashSet = qacVar.a;
                        HashSet hashSet2 = qacVar.a;
                        HashMap hashMap = qacVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (y != null && !y.isEmpty()) {
                            hashSet2.add(y);
                        }
                        hashMap.clear();
                        qacVar.b(4, new ArrayList(hashSet2));
                        if (b75Var == null || b75Var.g != null) {
                            str = "earnings:";
                        } else if (System.currentTimeMillis() - b75Var.e > 600000 || i4 == 1) {
                            str = "earnings:";
                        } else {
                            TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                            str = "earnings:";
                            wallettransaction.id = str + b75Var.b;
                            wallettransaction.pending = true;
                            wallettransaction.amount = b75Var.c;
                            wallettransaction.date = b75Var.d;
                            wallettransaction.peer = new nac(y);
                            arrayList2.add(pac.i(wallettransaction, qacVar));
                        }
                        HashSet e = c75.e(i5);
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj4 = arrayList3.get(i6);
                            i6++;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj4;
                            String str4 = starsTransaction.id;
                            if (str4 == null || ((!e.contains(str4) && (b75Var == null || !starsTransaction.id.equals(b75Var.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList3;
                                i2 = i4;
                                int i7 = m7b.b;
                                ggc L = ggc.L(m7b.class);
                                L.H = starsTransaction;
                                L.r = false;
                                arrayList2.add(L);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder(str);
                                if (b75Var != null) {
                                    arrayList = arrayList3;
                                    if (starsTransaction.id.equals(b75Var.g)) {
                                        str2 = b75Var.b;
                                        sb.append(str2);
                                        wallettransaction2.id = sb.toString();
                                        wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                        wallettransaction2.failed = starsTransaction.failed;
                                        i2 = i4;
                                        wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                        wallettransaction2.date = starsTransaction.date;
                                        wallettransaction2.peer = new nac(y);
                                        arrayList2.add(pac.i(wallettransaction2, qacVar));
                                    }
                                } else {
                                    arrayList = arrayList3;
                                }
                                str2 = starsTransaction.id;
                                sb.append(str2);
                                wallettransaction2.id = sb.toString();
                                wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                wallettransaction2.failed = starsTransaction.failed;
                                i2 = i4;
                                wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                wallettransaction2.date = starsTransaction.date;
                                wallettransaction2.peer = new nac(y);
                                arrayList2.add(pac.i(wallettransaction2, qacVar));
                            }
                            arrayList3 = arrayList;
                            i4 = i2;
                        }
                        i = i4;
                    } else {
                        i = i4;
                        ArrayList arrayList4 = arrayListArr[i];
                        int size2 = arrayList4.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj5 = arrayList4.get(i8);
                            i8++;
                            int i9 = m7b.b;
                            ggc L2 = ggc.L(m7b.class);
                            L2.H = (TL_stars.StarsTransaction) obj5;
                            L2.r = false;
                            arrayList2.add(L2);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(ggc.q(arrayList2.size(), 7));
                        arrayList2.add(ggc.q(arrayList2.size(), 7));
                        arrayList2.add(ggc.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    tu0 g = tu0.g(i5);
                    ArrayList arrayList5 = g.k(j).a[i4];
                    int size3 = arrayList5.size();
                    while (i3 < size3) {
                        Object obj6 = arrayList5.get(i3);
                        i3++;
                        int i10 = m7b.b;
                        ggc L3 = ggc.L(m7b.class);
                        L3.H = (TL_stars.StarsTransaction) obj6;
                        L3.r = true;
                        arrayList2.add(L3);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(ggc.q(arrayList2.size(), 7));
                        arrayList2.add(ggc.q(arrayList2.size(), 7));
                        arrayList2.add(ggc.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                adb adbVar = (adb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                adbVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = rx6.b0(adbVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(djc.t0).sendRequest(tL_stickers_renameStickerSet, new di1((xkc) obj2, b2));
                break;
            case 2:
                zgb zgbVar = (zgb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (zgbVar.Y1 || zgbVar.X1 != null) {
                    TLRPC.WebPage webPage = zgbVar.X1;
                    ugb ugbVar = new ugb(zgbVar, (byte) 0);
                    int i11 = xgb.b;
                    ggc L4 = ggc.L(xgb.class);
                    L4.H = webPage;
                    L4.E = ugbVar;
                    arrayList6.add(L4);
                }
                arrayList6.add(ggc.k(zgbVar.P1));
                arrayList6.add(ggc.C(1, null));
                ggc i12 = ggc.i(2, jh6.M0(2131744210, null));
                i12.M(zgbVar.d2);
                arrayList6.add(i12);
                if (zgbVar.d2) {
                    arrayList6.add(ggc.k(zgbVar.Q1));
                }
                arrayList6.add(ggc.C(3, null));
                arrayList6.add(ggc.k(zgbVar.R1));
                break;
            case 3:
                bkb bkbVar = (bkb) obj3;
                Float f = (Float) obj2;
                long duration = bkbVar.Y0.getDuration() < 100 ? bkbVar.L1.h0 : bkbVar.Y0.getDuration();
                float floatValue = ((f.floatValue() / 0.96f) * 0.04f) + f.floatValue();
                kgb kgbVar = bkbVar.L1;
                float f2 = kgbVar.a0;
                float f3 = kgbVar.Z;
                float f4 = (f2 - f3) * floatValue;
                float f5 = duration;
                long j2 = (long) (f4 * f5);
                qjb qjbVar = bkbVar.Y0;
                long j3 = (long) ((f3 * f5) + j2);
                bkbVar.N1 = j3;
                qjbVar.m(j3);
                fjb fjbVar = bkbVar.w1;
                if (fjbVar != null) {
                    fjbVar.setCoverTime(bkbVar.N1);
                }
                kgb kgbVar2 = bkbVar.L1;
                if (kgbVar2 != null && kgbVar2.g) {
                    kgbVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((knb) obj3).a0((ArrayList) obj, (rhc) obj2);
                break;
            case 5:
                ((cqb) obj3).E0((ArrayList) obj, (rhc) obj2);
                break;
            case 6:
                bqb bqbVar = (bqb) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(ggc.k(bqbVar.P1));
                arrayList7.add(ggc.k(bqbVar.Q1));
                break;
            case 7:
                ((m0c) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((e1c) obj3).a0((ArrayList) obj, (rhc) obj2);
                break;
            case 9:
                t1c t1cVar = (t1c) obj3;
                r45 r45Var = t1cVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                t1cVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                t1cVar.w = paint;
                Bitmap bitmap2 = t1cVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                t1cVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                am.i(colorMatrix, jwb.I.o() ? 0.05f : 0.25f);
                am.h(colorMatrix, jwb.I.o() ? -0.02f : -0.04f);
                t1cVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                t1cVar.x = new Matrix();
                r45Var.b(bitmap);
                em0.d(r45Var, t1cVar.b);
                t1cVar.G.d();
                break;
            case 10:
                xbc xbcVar = (xbc) obj3;
                String str5 = (String) obj;
                Boolean bool = (Boolean) obj2;
                hbc hbcVar = xbcVar.u1;
                wbc wbcVar = xbcVar.D1;
                if (str5 == null) {
                    if (!xbcVar.I) {
                        if (!xbcVar.K1) {
                            gwb.x(null, bool.booleanValue() ? 2131743521 : 2131743520, new m41((FrameLayout) xbcVar.b, xbcVar.H0), null);
                            sbc sbcVar = xbcVar.s1.e;
                            String str6 = xbcVar.r1;
                            xbcVar.q1 = str6;
                            sbcVar.setText(xbc.F0(str6, null, null, false));
                            wbcVar.D(hbcVar);
                            break;
                        } else {
                            xbcVar.dismiss();
                            ru7.e().k(ru7.U4, 1, jh6.M0(bool.booleanValue() ? 2131743521 : 2131743520, null));
                            break;
                        }
                    }
                } else {
                    xbcVar.K1 = false;
                    xbcVar.v1.setText(xbcVar.I0(str5));
                    wbcVar.D(hbcVar);
                    break;
                }
                break;
            case 11:
                ((thc) obj3).a0((ArrayList) obj, (rhc) obj2);
                break;
            case 12:
                hzc hzcVar = (hzc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    hzcVar.a1 = true;
                    hzcVar.b1 = password.has_password;
                    ya yaVar = hzcVar.a;
                    if (yaVar != null && (rhcVar = yaVar.h3) != null) {
                        rhcVar.O(true);
                        break;
                    }
                }
                break;
            case 13:
                wxc wxcVar = (wxc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    wxcVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        v11.u(S.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str3 = tL_error.text) == null) {
                        str3 = "NO_SESSION";
                    }
                    wxcVar.a(str3);
                    break;
                }
                break;
            case 14:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            case 15:
                ((x2d) obj3).h = false;
                break;
            default:
                ((fo3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
