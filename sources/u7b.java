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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u7b implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u7b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        ArrayList arrayList;
        int i2;
        String str2;
        bic bicVar;
        String str3;
        byte b = this.a;
        byte b2 = 3;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                v7b v7bVar = (v7b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = v7bVar.e;
                int i4 = v7bVar.d;
                long j = v7bVar.f;
                int i5 = v7bVar.c;
                if (j == 0) {
                    s5b v = s5b.v(i5, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && c75.c(i5)) {
                        if (v7bVar.n == null) {
                            v7bVar.n = new wac();
                        }
                        v7bVar.r = c.D(i5).y();
                        ArrayList arrayList3 = arrayListArr[i4];
                        wac wacVar = v7bVar.n;
                        b75 b75Var = c75.b[i5];
                        String y = c.D(i5).y();
                        HashSet hashSet = wacVar.a;
                        HashSet hashSet2 = wacVar.a;
                        HashMap hashMap = wacVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (y != null && !y.isEmpty()) {
                            hashSet2.add(y);
                        }
                        hashMap.clear();
                        wacVar.b(4, new ArrayList(hashSet2));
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
                            wallettransaction.peer = new tac(y);
                            arrayList2.add(vac.i(wallettransaction, wacVar));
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
                                int i7 = r7b.b;
                                sgc L = sgc.L(r7b.class);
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
                                        wallettransaction2.peer = new tac(y);
                                        arrayList2.add(vac.i(wallettransaction2, wacVar));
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
                                wallettransaction2.peer = new tac(y);
                                arrayList2.add(vac.i(wallettransaction2, wacVar));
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
                            int i9 = r7b.b;
                            sgc L2 = sgc.L(r7b.class);
                            L2.H = (TL_stars.StarsTransaction) obj5;
                            L2.r = false;
                            arrayList2.add(L2);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(sgc.q(arrayList2.size(), 7));
                        arrayList2.add(sgc.q(arrayList2.size(), 7));
                        arrayList2.add(sgc.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    tu0 g = tu0.g(i5);
                    ArrayList arrayList5 = g.k(j).a[i4];
                    int size3 = arrayList5.size();
                    while (i3 < size3) {
                        Object obj6 = arrayList5.get(i3);
                        i3++;
                        int i10 = r7b.b;
                        sgc L3 = sgc.L(r7b.class);
                        L3.H = (TL_stars.StarsTransaction) obj6;
                        L3.r = true;
                        arrayList2.add(L3);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(sgc.q(arrayList2.size(), 7));
                        arrayList2.add(sgc.q(arrayList2.size(), 7));
                        arrayList2.add(sgc.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                fdb fdbVar = (fdb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                fdbVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = dy6.b0(fdbVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(njc.t0).sendRequest(tL_stickers_renameStickerSet, new fi1((glc) obj2, b2));
                break;
            case 2:
                ehb ehbVar = (ehb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (ehbVar.Y1 || ehbVar.X1 != null) {
                    TLRPC.WebPage webPage = ehbVar.X1;
                    ygb ygbVar = new ygb(ehbVar, (byte) 0);
                    int i11 = chb.b;
                    sgc L4 = sgc.L(chb.class);
                    L4.H = webPage;
                    L4.E = ygbVar;
                    arrayList6.add(L4);
                }
                arrayList6.add(sgc.k(ehbVar.P1));
                arrayList6.add(sgc.C(1, null));
                sgc i12 = sgc.i(2, kh6.M0(2131744224, null));
                i12.M(ehbVar.d2);
                arrayList6.add(i12);
                if (ehbVar.d2) {
                    arrayList6.add(sgc.k(ehbVar.Q1));
                }
                arrayList6.add(sgc.C(3, null));
                arrayList6.add(sgc.k(ehbVar.R1));
                break;
            case 3:
                gkb gkbVar = (gkb) obj3;
                Float f = (Float) obj2;
                long duration = gkbVar.Y0.getDuration() < 100 ? gkbVar.L1.h0 : gkbVar.Y0.getDuration();
                float floatValue = ((f.floatValue() / 0.96f) * 0.04f) + f.floatValue();
                pgb pgbVar = gkbVar.L1;
                float f2 = pgbVar.a0;
                float f3 = pgbVar.Z;
                float f4 = (f2 - f3) * floatValue;
                float f5 = duration;
                long j2 = (long) (f4 * f5);
                vjb vjbVar = gkbVar.Y0;
                long j3 = (long) ((f3 * f5) + j2);
                gkbVar.N1 = j3;
                vjbVar.m(j3);
                kjb kjbVar = gkbVar.w1;
                if (kjbVar != null) {
                    kjbVar.setCoverTime(gkbVar.N1);
                }
                pgb pgbVar2 = gkbVar.L1;
                if (pgbVar2 != null && pgbVar2.g) {
                    pgbVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((onb) obj3).Z((ArrayList) obj, (bic) obj2);
                break;
            case 5:
                ((gqb) obj3).D0((ArrayList) obj, (bic) obj2);
                break;
            case 6:
                fqb fqbVar = (fqb) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(sgc.k(fqbVar.P1));
                arrayList7.add(sgc.k(fqbVar.Q1));
                break;
            case 7:
                ((r0c) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((k1c) obj3).Z((ArrayList) obj, (bic) obj2);
                break;
            case 9:
                z1c z1cVar = (z1c) obj3;
                r45 r45Var = z1cVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                z1cVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                z1cVar.w = paint;
                Bitmap bitmap2 = z1cVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                z1cVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, nwb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, nwb.I.o() ? -0.02f : -0.04f);
                z1cVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                z1cVar.x = new Matrix();
                r45Var.b(bitmap);
                dm0.d(r45Var, z1cVar.b);
                z1cVar.G.d();
                break;
            case 10:
                dcc dccVar = (dcc) obj3;
                String str5 = (String) obj;
                Boolean bool = (Boolean) obj2;
                nbc nbcVar = dccVar.u1;
                ccc cccVar = dccVar.D1;
                if (str5 == null) {
                    if (!dccVar.I) {
                        if (!dccVar.K1) {
                            kwb.x(null, bool.booleanValue() ? 2131743535 : 2131743534, new m41((FrameLayout) dccVar.b, dccVar.H0), null);
                            ybc ybcVar = dccVar.s1.e;
                            String str6 = dccVar.r1;
                            dccVar.q1 = str6;
                            ybcVar.setText(dcc.F0(str6, null, null, false));
                            cccVar.D(nbcVar);
                            break;
                        } else {
                            dccVar.dismiss();
                            dv7.e().k(dv7.U4, 1, kh6.M0(bool.booleanValue() ? 2131743535 : 2131743534, null));
                            break;
                        }
                    }
                } else {
                    dccVar.K1 = false;
                    dccVar.v1.setText(dccVar.I0(str5));
                    cccVar.D(nbcVar);
                    break;
                }
                break;
            case 11:
                ((dic) obj3).Z((ArrayList) obj, (bic) obj2);
                break;
            case 12:
                ozc ozcVar = (ozc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    ozcVar.a1 = true;
                    ozcVar.b1 = password.has_password;
                    za zaVar = ozcVar.a;
                    if (zaVar != null && (bicVar = zaVar.h3) != null) {
                        bicVar.O(true);
                        break;
                    }
                }
                break;
            case 13:
                eyc eycVar = (eyc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    eycVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        v11.u(S.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str3 = tL_error.text) == null) {
                        str3 = "NO_SESSION";
                    }
                    eycVar.a(str3);
                    break;
                }
                break;
            case 14:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            case 15:
                ((i3d) obj3).h = false;
                break;
            default:
                ((go3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
