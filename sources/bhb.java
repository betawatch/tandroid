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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bhb implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bhb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        ArrayList arrayList;
        int i2;
        String str2;
        ksc kscVar;
        String str3;
        byte b = this.a;
        byte b2 = 3;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                chb chbVar = (chb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = chbVar.e;
                int i4 = chbVar.d;
                long j = chbVar.f;
                int i5 = chbVar.c;
                if (j == 0) {
                    afb v = afb.v(i5, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && lc5.c(i5)) {
                        if (chbVar.n == null) {
                            chbVar.n = new dlc();
                        }
                        chbVar.r = c.D(i5).y();
                        ArrayList arrayList3 = arrayListArr[i4];
                        dlc dlcVar = chbVar.n;
                        kc5 kc5Var = lc5.b[i5];
                        String y = c.D(i5).y();
                        HashSet hashSet = dlcVar.a;
                        HashSet hashSet2 = dlcVar.a;
                        HashMap hashMap = dlcVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (y != null && !y.isEmpty()) {
                            hashSet2.add(y);
                        }
                        hashMap.clear();
                        dlcVar.b(4, new ArrayList(hashSet2));
                        if (kc5Var == null || kc5Var.g != null) {
                            str = "earnings:";
                        } else if (System.currentTimeMillis() - kc5Var.e > 600000 || i4 == 1) {
                            str = "earnings:";
                        } else {
                            TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                            str = "earnings:";
                            wallettransaction.id = str + kc5Var.b;
                            wallettransaction.pending = true;
                            wallettransaction.amount = kc5Var.c;
                            wallettransaction.date = kc5Var.d;
                            wallettransaction.peer = new alc(y);
                            arrayList2.add(clc.i(wallettransaction, dlcVar));
                        }
                        HashSet e = lc5.e(i5);
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj4 = arrayList3.get(i6);
                            i6++;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj4;
                            String str4 = starsTransaction.id;
                            if (str4 == null || ((!e.contains(str4) && (kc5Var == null || !starsTransaction.id.equals(kc5Var.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList3;
                                i2 = i4;
                                int i7 = ygb.b;
                                zqc M = zqc.M(ygb.class);
                                M.H = starsTransaction;
                                M.r = false;
                                arrayList2.add(M);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder(str);
                                if (kc5Var != null) {
                                    arrayList = arrayList3;
                                    if (starsTransaction.id.equals(kc5Var.g)) {
                                        str2 = kc5Var.b;
                                        sb.append(str2);
                                        wallettransaction2.id = sb.toString();
                                        wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                        wallettransaction2.failed = starsTransaction.failed;
                                        i2 = i4;
                                        wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                        wallettransaction2.date = starsTransaction.date;
                                        wallettransaction2.peer = new alc(y);
                                        arrayList2.add(clc.i(wallettransaction2, dlcVar));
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
                                wallettransaction2.peer = new alc(y);
                                arrayList2.add(clc.i(wallettransaction2, dlcVar));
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
                            int i9 = ygb.b;
                            zqc M2 = zqc.M(ygb.class);
                            M2.H = (TL_stars.StarsTransaction) obj5;
                            M2.r = false;
                            arrayList2.add(M2);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(zqc.q(arrayList2.size(), 7));
                        arrayList2.add(zqc.q(arrayList2.size(), 7));
                        arrayList2.add(zqc.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    hv0 g = hv0.g(i5);
                    ArrayList arrayList5 = g.k(j).a[i4];
                    int size3 = arrayList5.size();
                    while (i3 < size3) {
                        Object obj6 = arrayList5.get(i3);
                        i3++;
                        int i10 = ygb.b;
                        zqc M3 = zqc.M(ygb.class);
                        M3.H = (TL_stars.StarsTransaction) obj6;
                        M3.r = true;
                        arrayList2.add(M3);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(zqc.q(arrayList2.size(), 7));
                        arrayList2.add(zqc.q(arrayList2.size(), 7));
                        arrayList2.add(zqc.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                lmb lmbVar = (lmb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                lmbVar.p1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = l47.b0(lmbVar.L1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(ztc.w0).sendRequest(tL_stickers_renameStickerSet, new aj1((yvc) obj2, b2));
                break;
            case 2:
                oqb oqbVar = (oqb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (oqbVar.b2 || oqbVar.a2 != null) {
                    TLRPC.WebPage webPage = oqbVar.a2;
                    jqb jqbVar = new jqb(oqbVar, (byte) 0);
                    int i11 = mqb.b;
                    zqc M4 = zqc.M(mqb.class);
                    M4.H = webPage;
                    M4.E = jqbVar;
                    arrayList6.add(M4);
                }
                arrayList6.add(zqc.k(oqbVar.S1));
                arrayList6.add(zqc.D(1, null));
                zqc i12 = zqc.i(2, on6.M0(2131744158, null));
                i12.N(oqbVar.g2);
                arrayList6.add(i12);
                if (oqbVar.g2) {
                    arrayList6.add(zqc.k(oqbVar.T1));
                }
                arrayList6.add(zqc.D(3, null));
                arrayList6.add(zqc.k(oqbVar.U1));
                break;
            case 3:
                qtb qtbVar = (qtb) obj3;
                Float f = (Float) obj2;
                long duration = qtbVar.b1.getDuration() < 100 ? qtbVar.O1.h0 : qtbVar.b1.getDuration();
                float floatValue = ((f.floatValue() / 0.96f) * 0.04f) + f.floatValue();
                aqb aqbVar = qtbVar.O1;
                float f2 = aqbVar.a0;
                float f3 = aqbVar.Z;
                float f4 = (f2 - f3) * floatValue;
                float f5 = duration;
                long j2 = (long) (f4 * f5);
                gtb gtbVar = qtbVar.b1;
                long j3 = (long) ((f3 * f5) + j2);
                qtbVar.Q1 = j3;
                gtbVar.m(j3);
                vsb vsbVar = qtbVar.z1;
                if (vsbVar != null) {
                    vsbVar.setCoverTime(qtbVar.Q1);
                }
                aqb aqbVar2 = qtbVar.O1;
                if (aqbVar2 != null && aqbVar2.g) {
                    aqbVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((hxb) obj3).g0((ArrayList) obj, (ksc) obj2);
                break;
            case 5:
                ((c0c) obj3).L0((ArrayList) obj, (ksc) obj2);
                break;
            case 6:
                b0c b0cVar = (b0c) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(zqc.k(b0cVar.S1));
                arrayList7.add(zqc.k(b0cVar.T1));
                break;
            case 7:
                ((yac) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((qbc) obj3).g0((ArrayList) obj, (ksc) obj2);
                break;
            case 9:
                ecc eccVar = (ecc) obj3;
                x95 x95Var = eccVar.I;
                Bitmap bitmap = (Bitmap) obj2;
                eccVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                eccVar.w = paint;
                Bitmap bitmap2 = eccVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                eccVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                cm.i(colorMatrix, j6c.I.o() ? 0.05f : 0.25f);
                cm.h(colorMatrix, j6c.I.o() ? -0.02f : -0.04f);
                eccVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                eccVar.x = new Matrix();
                x95Var.c(bitmap);
                um0.d(x95Var, eccVar.b);
                eccVar.J.d();
                break;
            case 10:
                rmc rmcVar = (rmc) obj3;
                String str5 = (String) obj;
                Boolean bool = (Boolean) obj2;
                bmc bmcVar = rmcVar.x1;
                qmc qmcVar = rmcVar.G1;
                if (str5 == null) {
                    if (!rmcVar.L) {
                        if (!rmcVar.N1) {
                            cyb.v(null, bool.booleanValue() ? 2131743469 : 2131743468, new d51((FrameLayout) rmcVar.b, rmcVar.K0), null);
                            mmc mmcVar = rmcVar.v1.e;
                            String str6 = rmcVar.u1;
                            rmcVar.t1 = str6;
                            mmcVar.setText(rmc.F0(str6, null, null, false));
                            qmcVar.D(bmcVar);
                            break;
                        } else {
                            rmcVar.dismiss();
                            v18.e().k(v18.U4, 1, on6.M0(bool.booleanValue() ? 2131743469 : 2131743468, null));
                            break;
                        }
                    }
                } else {
                    rmcVar.N1 = false;
                    rmcVar.y1.setText(rmcVar.I0(str5));
                    qmcVar.D(bmcVar);
                    break;
                }
                break;
            case 11:
                ((msc) obj3).g0((ArrayList) obj, (ksc) obj2);
                break;
            case 12:
                wsc wscVar = (wsc) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                vsc vscVar = wscVar.U1;
                vsc vscVar2 = wscVar.T1;
                if (vscVar2 != null) {
                    ArrayList arrayList9 = vscVar2.b;
                    if (!arrayList9.isEmpty()) {
                        arrayList8.add(zqc.u(-2, on6.M0(2131749300, null)));
                        int size4 = arrayList9.size();
                        int i13 = 0;
                        while (i13 < size4) {
                            Object obj7 = arrayList9.get(i13);
                            i13++;
                            arrayList8.add(n75.j((TL_stars.SavedStarGift) obj7, false, false));
                        }
                    }
                    if (!vscVar2.e) {
                        while (i3 < 3) {
                            zqc q = zqc.q(10 + i3, 35);
                            q.v = 1;
                            arrayList8.add(q);
                            i3++;
                        }
                        break;
                    } else {
                        ArrayList arrayList10 = vscVar.b;
                        if (!arrayList10.isEmpty()) {
                            arrayList8.add(zqc.u(-3, on6.M0(2131749301, null)));
                            int size5 = arrayList10.size();
                            int i14 = 0;
                            while (i14 < size5) {
                                Object obj8 = arrayList10.get(i14);
                                i14++;
                                arrayList8.add(n75.j((TL_stars.SavedStarGift) obj8, false, false));
                            }
                        }
                        if (!vscVar.e) {
                            while (i3 < 3) {
                                zqc q2 = zqc.q(20 + i3, 35);
                                q2.v = 1;
                                arrayList8.add(q2);
                                i3++;
                            }
                            break;
                        } else if (arrayList9.isEmpty() && arrayList10.isEmpty()) {
                            arrayList8.add(zqc.g(on6.M0(2131749925, null)));
                            break;
                        }
                    }
                }
                break;
            case 13:
                ArrayList arrayList11 = (ArrayList) obj;
                yuc yucVar = (yuc) ((pd4) obj3).S1;
                if (yucVar != null) {
                    arrayList11.add(zqc.F(cm.M(14.0f)));
                    bvc.d(yucVar, arrayList11);
                    break;
                }
                break;
            case 14:
                vbd vbdVar = (vbd) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    vbdVar.d1 = true;
                    vbdVar.e1 = password.has_password;
                    za zaVar = vbdVar.a;
                    if (zaVar != null && (kscVar = zaVar.k3) != null) {
                        kscVar.O(true);
                        break;
                    }
                }
                break;
            case 15:
                kad kadVar = (kad) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    kadVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        l21.u(S.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str3 = tL_error.text) == null) {
                        str3 = "NO_SESSION";
                    }
                    kadVar.a(str3);
                    break;
                }
                break;
            case 16:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            case 17:
                ((nfd) obj3).h = false;
                break;
            default:
                ((hr3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
