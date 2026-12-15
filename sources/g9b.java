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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g9b implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g9b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        ArrayList arrayList;
        int i2;
        String str2;
        tjc tjcVar;
        String str3;
        byte b = this.a;
        byte b2 = 3;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                h9b h9bVar = (h9b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = h9bVar.e;
                int i4 = h9bVar.d;
                long j = h9bVar.f;
                int i5 = h9bVar.c;
                if (j == 0) {
                    e7b v = e7b.v(i5, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && v75.c(i5)) {
                        if (h9bVar.n == null) {
                            h9bVar.n = new scc();
                        }
                        h9bVar.r = c.D(i5).y();
                        ArrayList arrayList3 = arrayListArr[i4];
                        scc sccVar = h9bVar.n;
                        u75 u75Var = v75.b[i5];
                        String y = c.D(i5).y();
                        HashSet hashSet = sccVar.a;
                        HashSet hashSet2 = sccVar.a;
                        HashMap hashMap = sccVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (y != null && !y.isEmpty()) {
                            hashSet2.add(y);
                        }
                        hashMap.clear();
                        sccVar.b(4, new ArrayList(hashSet2));
                        if (u75Var == null || u75Var.g != null) {
                            str = "earnings:";
                        } else if (System.currentTimeMillis() - u75Var.e > 600000 || i4 == 1) {
                            str = "earnings:";
                        } else {
                            TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                            str = "earnings:";
                            wallettransaction.id = str + u75Var.b;
                            wallettransaction.pending = true;
                            wallettransaction.amount = u75Var.c;
                            wallettransaction.date = u75Var.d;
                            wallettransaction.peer = new pcc(y);
                            arrayList2.add(rcc.i(wallettransaction, sccVar));
                        }
                        HashSet e = v75.e(i5);
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj4 = arrayList3.get(i6);
                            i6++;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj4;
                            String str4 = starsTransaction.id;
                            if (str4 == null || ((!e.contains(str4) && (u75Var == null || !starsTransaction.id.equals(u75Var.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList3;
                                i2 = i4;
                                int i7 = d9b.b;
                                iic M = iic.M(d9b.class);
                                M.H = starsTransaction;
                                M.r = false;
                                arrayList2.add(M);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder(str);
                                if (u75Var != null) {
                                    arrayList = arrayList3;
                                    if (starsTransaction.id.equals(u75Var.g)) {
                                        str2 = u75Var.b;
                                        sb.append(str2);
                                        wallettransaction2.id = sb.toString();
                                        wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                        wallettransaction2.failed = starsTransaction.failed;
                                        i2 = i4;
                                        wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                        wallettransaction2.date = starsTransaction.date;
                                        wallettransaction2.peer = new pcc(y);
                                        arrayList2.add(rcc.i(wallettransaction2, sccVar));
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
                                wallettransaction2.peer = new pcc(y);
                                arrayList2.add(rcc.i(wallettransaction2, sccVar));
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
                            int i9 = d9b.b;
                            iic M2 = iic.M(d9b.class);
                            M2.H = (TL_stars.StarsTransaction) obj5;
                            M2.r = false;
                            arrayList2.add(M2);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(iic.q(arrayList2.size(), 7));
                        arrayList2.add(iic.q(arrayList2.size(), 7));
                        arrayList2.add(iic.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    tu0 g = tu0.g(i5);
                    ArrayList arrayList5 = g.k(j).a[i4];
                    int size3 = arrayList5.size();
                    while (i3 < size3) {
                        Object obj6 = arrayList5.get(i3);
                        i3++;
                        int i10 = d9b.b;
                        iic M3 = iic.M(d9b.class);
                        M3.H = (TL_stars.StarsTransaction) obj6;
                        M3.r = true;
                        arrayList2.add(M3);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(iic.q(arrayList2.size(), 7));
                        arrayList2.add(iic.q(arrayList2.size(), 7));
                        arrayList2.add(iic.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                qeb qebVar = (qeb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                qebVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = qy6.b0(qebVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(glc.t0).sendRequest(tL_stickers_renameStickerSet, new gi1((zmc) obj2, b2));
                break;
            case 2:
                vib vibVar = (vib) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (vibVar.Y1 || vibVar.X1 != null) {
                    TLRPC.WebPage webPage = vibVar.X1;
                    qib qibVar = new qib(vibVar, (byte) 0);
                    int i11 = tib.b;
                    iic M4 = iic.M(tib.class);
                    M4.H = webPage;
                    M4.E = qibVar;
                    arrayList6.add(M4);
                }
                arrayList6.add(iic.k(vibVar.P1));
                arrayList6.add(iic.D(1, null));
                iic i12 = iic.i(2, ii6.M0(2131744194, null));
                i12.N(vibVar.d2);
                arrayList6.add(i12);
                if (vibVar.d2) {
                    arrayList6.add(iic.k(vibVar.Q1));
                }
                arrayList6.add(iic.D(3, null));
                arrayList6.add(iic.k(vibVar.R1));
                break;
            case 3:
                xlb xlbVar = (xlb) obj3;
                Float f = (Float) obj2;
                long duration = xlbVar.Y0.getDuration() < 100 ? xlbVar.L1.h0 : xlbVar.Y0.getDuration();
                float floatValue = ((f.floatValue() / 0.96f) * 0.04f) + f.floatValue();
                gib gibVar = xlbVar.L1;
                float f2 = gibVar.a0;
                float f3 = gibVar.Z;
                float f4 = (f2 - f3) * floatValue;
                float f5 = duration;
                long j2 = (long) (f4 * f5);
                mlb mlbVar = xlbVar.Y0;
                long j3 = (long) ((f3 * f5) + j2);
                xlbVar.N1 = j3;
                mlbVar.m(j3);
                blb blbVar = xlbVar.w1;
                if (blbVar != null) {
                    blbVar.setCoverTime(xlbVar.N1);
                }
                gib gibVar2 = xlbVar.L1;
                if (gibVar2 != null && gibVar2.g) {
                    gibVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((gpb) obj3).a0((ArrayList) obj, (tjc) obj2);
                break;
            case 5:
                ((yrb) obj3).E0((ArrayList) obj, (tjc) obj2);
                break;
            case 6:
                xrb xrbVar = (xrb) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(iic.k(xrbVar.P1));
                arrayList7.add(iic.k(xrbVar.Q1));
                break;
            case 7:
                ((n2c) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((g3c) obj3).a0((ArrayList) obj, (tjc) obj2);
                break;
            case 9:
                u3c u3cVar = (u3c) obj3;
                i55 i55Var = u3cVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                u3cVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                u3cVar.w = paint;
                Bitmap bitmap2 = u3cVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                u3cVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, eyb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, eyb.I.o() ? -0.02f : -0.04f);
                u3cVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                u3cVar.x = new Matrix();
                i55Var.c(bitmap);
                em0.d(i55Var, u3cVar.b);
                u3cVar.G.d();
                break;
            case 10:
                zdc zdcVar = (zdc) obj3;
                String str5 = (String) obj;
                Boolean bool = (Boolean) obj2;
                jdc jdcVar = zdcVar.u1;
                ydc ydcVar = zdcVar.D1;
                if (str5 == null) {
                    if (!zdcVar.I) {
                        if (!zdcVar.K1) {
                            l4c.x(null, bool.booleanValue() ? 2131743505 : 2131743504, new m41((FrameLayout) zdcVar.b, zdcVar.H0), null);
                            udc udcVar = zdcVar.s1.e;
                            String str6 = zdcVar.r1;
                            zdcVar.q1 = str6;
                            udcVar.setText(zdc.F0(str6, null, null, false));
                            ydcVar.D(jdcVar);
                            break;
                        } else {
                            zdcVar.dismiss();
                            sv7.e().k(sv7.U4, 1, ii6.M0(bool.booleanValue() ? 2131743505 : 2131743504, null));
                            break;
                        }
                    }
                } else {
                    zdcVar.K1 = false;
                    zdcVar.v1.setText(zdcVar.I0(str5));
                    ydcVar.D(jdcVar);
                    break;
                }
                break;
            case 11:
                ((vjc) obj3).a0((ArrayList) obj, (tjc) obj2);
                break;
            case 12:
                k1d k1dVar = (k1d) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    k1dVar.a1 = true;
                    k1dVar.b1 = password.has_password;
                    za zaVar = k1dVar.a;
                    if (zaVar != null && (tjcVar = zaVar.h3) != null) {
                        tjcVar.O(true);
                        break;
                    }
                }
                break;
            case 13:
                zzc zzcVar = (zzc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    zzcVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        v11.u(S.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str3 = tL_error.text) == null) {
                        str3 = "NO_SESSION";
                    }
                    zzcVar.a(str3);
                    break;
                }
                break;
            case 14:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            case 15:
                ((d5d) obj3).h = false;
                break;
            default:
                ((so3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
