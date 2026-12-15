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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c9b implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c9b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        ArrayList arrayList;
        int i2;
        String str2;
        kjc kjcVar;
        String str3;
        byte b = this.a;
        byte b2 = 3;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                d9b d9bVar = (d9b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = d9bVar.e;
                int i4 = d9bVar.d;
                long j = d9bVar.f;
                int i5 = d9bVar.c;
                if (j == 0) {
                    a7b v = a7b.v(i5, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && s75.c(i5)) {
                        if (d9bVar.n == null) {
                            d9bVar.n = new jcc();
                        }
                        d9bVar.r = c.D(i5).y();
                        ArrayList arrayList3 = arrayListArr[i4];
                        jcc jccVar = d9bVar.n;
                        r75 r75Var = s75.b[i5];
                        String y = c.D(i5).y();
                        HashSet hashSet = jccVar.a;
                        HashSet hashSet2 = jccVar.a;
                        HashMap hashMap = jccVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (y != null && !y.isEmpty()) {
                            hashSet2.add(y);
                        }
                        hashMap.clear();
                        jccVar.b(4, new ArrayList(hashSet2));
                        if (r75Var == null || r75Var.g != null) {
                            str = "earnings:";
                        } else if (System.currentTimeMillis() - r75Var.e > 600000 || i4 == 1) {
                            str = "earnings:";
                        } else {
                            TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                            str = "earnings:";
                            wallettransaction.id = str + r75Var.b;
                            wallettransaction.pending = true;
                            wallettransaction.amount = r75Var.c;
                            wallettransaction.date = r75Var.d;
                            wallettransaction.peer = new gcc(y);
                            arrayList2.add(icc.i(wallettransaction, jccVar));
                        }
                        HashSet e = s75.e(i5);
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj4 = arrayList3.get(i6);
                            i6++;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj4;
                            String str4 = starsTransaction.id;
                            if (str4 == null || ((!e.contains(str4) && (r75Var == null || !starsTransaction.id.equals(r75Var.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList3;
                                i2 = i4;
                                int i7 = z8b.b;
                                zhc M = zhc.M(z8b.class);
                                M.H = starsTransaction;
                                M.r = false;
                                arrayList2.add(M);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder(str);
                                if (r75Var != null) {
                                    arrayList = arrayList3;
                                    if (starsTransaction.id.equals(r75Var.g)) {
                                        str2 = r75Var.b;
                                        sb.append(str2);
                                        wallettransaction2.id = sb.toString();
                                        wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                        wallettransaction2.failed = starsTransaction.failed;
                                        i2 = i4;
                                        wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                        wallettransaction2.date = starsTransaction.date;
                                        wallettransaction2.peer = new gcc(y);
                                        arrayList2.add(icc.i(wallettransaction2, jccVar));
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
                                wallettransaction2.peer = new gcc(y);
                                arrayList2.add(icc.i(wallettransaction2, jccVar));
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
                            int i9 = z8b.b;
                            zhc M2 = zhc.M(z8b.class);
                            M2.H = (TL_stars.StarsTransaction) obj5;
                            M2.r = false;
                            arrayList2.add(M2);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(zhc.q(arrayList2.size(), 7));
                        arrayList2.add(zhc.q(arrayList2.size(), 7));
                        arrayList2.add(zhc.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    tu0 g = tu0.g(i5);
                    ArrayList arrayList5 = g.k(j).a[i4];
                    int size3 = arrayList5.size();
                    while (i3 < size3) {
                        Object obj6 = arrayList5.get(i3);
                        i3++;
                        int i10 = z8b.b;
                        zhc M3 = zhc.M(z8b.class);
                        M3.H = (TL_stars.StarsTransaction) obj6;
                        M3.r = true;
                        arrayList2.add(M3);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(zhc.q(arrayList2.size(), 7));
                        arrayList2.add(zhc.q(arrayList2.size(), 7));
                        arrayList2.add(zhc.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                meb mebVar = (meb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                mebVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = my6.b0(mebVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(wkc.t0).sendRequest(tL_stickers_renameStickerSet, new gi1((qmc) obj2, b2));
                break;
            case 2:
                lib libVar = (lib) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (libVar.Y1 || libVar.X1 != null) {
                    TLRPC.WebPage webPage = libVar.X1;
                    gib gibVar = new gib(libVar, (byte) 0);
                    int i11 = jib.b;
                    zhc M4 = zhc.M(jib.class);
                    M4.H = webPage;
                    M4.E = gibVar;
                    arrayList6.add(M4);
                }
                arrayList6.add(zhc.k(libVar.P1));
                arrayList6.add(zhc.D(1, null));
                zhc i12 = zhc.i(2, fi6.M0(2131744194, null));
                i12.N(libVar.d2);
                arrayList6.add(i12);
                if (libVar.d2) {
                    arrayList6.add(zhc.k(libVar.Q1));
                }
                arrayList6.add(zhc.D(3, null));
                arrayList6.add(zhc.k(libVar.R1));
                break;
            case 3:
                nlb nlbVar = (nlb) obj3;
                Float f = (Float) obj2;
                long duration = nlbVar.Y0.getDuration() < 100 ? nlbVar.L1.h0 : nlbVar.Y0.getDuration();
                float floatValue = ((f.floatValue() / 0.96f) * 0.04f) + f.floatValue();
                whb whbVar = nlbVar.L1;
                float f2 = whbVar.a0;
                float f3 = whbVar.Z;
                float f4 = (f2 - f3) * floatValue;
                float f5 = duration;
                long j2 = (long) (f4 * f5);
                clb clbVar = nlbVar.Y0;
                long j3 = (long) ((f3 * f5) + j2);
                nlbVar.N1 = j3;
                clbVar.m(j3);
                rkb rkbVar = nlbVar.w1;
                if (rkbVar != null) {
                    rkbVar.setCoverTime(nlbVar.N1);
                }
                whb whbVar2 = nlbVar.L1;
                if (whbVar2 != null && whbVar2.g) {
                    whbVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((vob) obj3).a0((ArrayList) obj, (kjc) obj2);
                break;
            case 5:
                ((nrb) obj3).E0((ArrayList) obj, (kjc) obj2);
                break;
            case 6:
                mrb mrbVar = (mrb) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(zhc.k(mrbVar.P1));
                arrayList7.add(zhc.k(mrbVar.Q1));
                break;
            case 7:
                ((d2c) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((w2c) obj3).a0((ArrayList) obj, (kjc) obj2);
                break;
            case 9:
                l3c l3cVar = (l3c) obj3;
                f55 f55Var = l3cVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                l3cVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                l3cVar.w = paint;
                Bitmap bitmap2 = l3cVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                l3cVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, vxb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, vxb.I.o() ? -0.02f : -0.04f);
                l3cVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                l3cVar.x = new Matrix();
                f55Var.c(bitmap);
                em0.d(f55Var, l3cVar.b);
                l3cVar.G.d();
                break;
            case 10:
                qdc qdcVar = (qdc) obj3;
                String str5 = (String) obj;
                Boolean bool = (Boolean) obj2;
                adc adcVar = qdcVar.u1;
                pdc pdcVar = qdcVar.D1;
                if (str5 == null) {
                    if (!qdcVar.I) {
                        if (!qdcVar.K1) {
                            c4c.x(null, bool.booleanValue() ? 2131743505 : 2131743504, new m41((FrameLayout) qdcVar.b, qdcVar.H0), null);
                            ldc ldcVar = qdcVar.s1.e;
                            String str6 = qdcVar.r1;
                            qdcVar.q1 = str6;
                            ldcVar.setText(qdc.F0(str6, null, null, false));
                            pdcVar.D(adcVar);
                            break;
                        } else {
                            qdcVar.dismiss();
                            ov7.e().k(ov7.U4, 1, fi6.M0(bool.booleanValue() ? 2131743505 : 2131743504, null));
                            break;
                        }
                    }
                } else {
                    qdcVar.K1 = false;
                    qdcVar.v1.setText(qdcVar.I0(str5));
                    pdcVar.D(adcVar);
                    break;
                }
                break;
            case 11:
                ((mjc) obj3).a0((ArrayList) obj, (kjc) obj2);
                break;
            case 12:
                z0d z0dVar = (z0d) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    z0dVar.a1 = true;
                    z0dVar.b1 = password.has_password;
                    za zaVar = z0dVar.a;
                    if (zaVar != null && (kjcVar = zaVar.h3) != null) {
                        kjcVar.O(true);
                        break;
                    }
                }
                break;
            case 13:
                ozc ozcVar = (ozc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    ozcVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        v11.u(S.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str3 = tL_error.text) == null) {
                        str3 = "NO_SESSION";
                    }
                    ozcVar.a(str3);
                    break;
                }
                break;
            case 14:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            case 15:
                ((r4d) obj3).h = false;
                break;
            default:
                ((so3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
