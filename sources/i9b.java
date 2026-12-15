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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i9b implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i9b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        ArrayList arrayList;
        int i2;
        String str2;
        vjc vjcVar;
        String str3;
        byte b = this.a;
        byte b2 = 3;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                j9b j9bVar = (j9b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = j9bVar.e;
                int i4 = j9bVar.d;
                long j = j9bVar.f;
                int i5 = j9bVar.c;
                if (j == 0) {
                    g7b v = g7b.v(i5, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && x75.c(i5)) {
                        if (j9bVar.n == null) {
                            j9bVar.n = new ucc();
                        }
                        j9bVar.r = c.D(i5).y();
                        ArrayList arrayList3 = arrayListArr[i4];
                        ucc uccVar = j9bVar.n;
                        w75 w75Var = x75.b[i5];
                        String y = c.D(i5).y();
                        HashSet hashSet = uccVar.a;
                        HashSet hashSet2 = uccVar.a;
                        HashMap hashMap = uccVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (y != null && !y.isEmpty()) {
                            hashSet2.add(y);
                        }
                        hashMap.clear();
                        uccVar.b(4, new ArrayList(hashSet2));
                        if (w75Var == null || w75Var.g != null) {
                            str = "earnings:";
                        } else if (System.currentTimeMillis() - w75Var.e > 600000 || i4 == 1) {
                            str = "earnings:";
                        } else {
                            TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                            str = "earnings:";
                            wallettransaction.id = str + w75Var.b;
                            wallettransaction.pending = true;
                            wallettransaction.amount = w75Var.c;
                            wallettransaction.date = w75Var.d;
                            wallettransaction.peer = new rcc(y);
                            arrayList2.add(tcc.i(wallettransaction, uccVar));
                        }
                        HashSet e = x75.e(i5);
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj4 = arrayList3.get(i6);
                            i6++;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj4;
                            String str4 = starsTransaction.id;
                            if (str4 == null || ((!e.contains(str4) && (w75Var == null || !starsTransaction.id.equals(w75Var.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList3;
                                i2 = i4;
                                int i7 = f9b.b;
                                kic M = kic.M(f9b.class);
                                M.H = starsTransaction;
                                M.r = false;
                                arrayList2.add(M);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder(str);
                                if (w75Var != null) {
                                    arrayList = arrayList3;
                                    if (starsTransaction.id.equals(w75Var.g)) {
                                        str2 = w75Var.b;
                                        sb.append(str2);
                                        wallettransaction2.id = sb.toString();
                                        wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                        wallettransaction2.failed = starsTransaction.failed;
                                        i2 = i4;
                                        wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                        wallettransaction2.date = starsTransaction.date;
                                        wallettransaction2.peer = new rcc(y);
                                        arrayList2.add(tcc.i(wallettransaction2, uccVar));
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
                                wallettransaction2.peer = new rcc(y);
                                arrayList2.add(tcc.i(wallettransaction2, uccVar));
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
                            int i9 = f9b.b;
                            kic M2 = kic.M(f9b.class);
                            M2.H = (TL_stars.StarsTransaction) obj5;
                            M2.r = false;
                            arrayList2.add(M2);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(kic.q(arrayList2.size(), 7));
                        arrayList2.add(kic.q(arrayList2.size(), 7));
                        arrayList2.add(kic.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    tu0 g = tu0.g(i5);
                    ArrayList arrayList5 = g.k(j).a[i4];
                    int size3 = arrayList5.size();
                    while (i3 < size3) {
                        Object obj6 = arrayList5.get(i3);
                        i3++;
                        int i10 = f9b.b;
                        kic M3 = kic.M(f9b.class);
                        M3.H = (TL_stars.StarsTransaction) obj6;
                        M3.r = true;
                        arrayList2.add(M3);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(kic.q(arrayList2.size(), 7));
                        arrayList2.add(kic.q(arrayList2.size(), 7));
                        arrayList2.add(kic.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                seb sebVar = (seb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                sebVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = sy6.b0(sebVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(ilc.t0).sendRequest(tL_stickers_renameStickerSet, new gi1((cnc) obj2, b2));
                break;
            case 2:
                xib xibVar = (xib) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (xibVar.Y1 || xibVar.X1 != null) {
                    TLRPC.WebPage webPage = xibVar.X1;
                    sib sibVar = new sib(xibVar, (byte) 0);
                    int i11 = vib.b;
                    kic M4 = kic.M(vib.class);
                    M4.H = webPage;
                    M4.E = sibVar;
                    arrayList6.add(M4);
                }
                arrayList6.add(kic.k(xibVar.P1));
                arrayList6.add(kic.D(1, null));
                kic i12 = kic.i(2, ki6.M0(2131744194, null));
                i12.N(xibVar.d2);
                arrayList6.add(i12);
                if (xibVar.d2) {
                    arrayList6.add(kic.k(xibVar.Q1));
                }
                arrayList6.add(kic.D(3, null));
                arrayList6.add(kic.k(xibVar.R1));
                break;
            case 3:
                zlb zlbVar = (zlb) obj3;
                Float f = (Float) obj2;
                long duration = zlbVar.Y0.getDuration() < 100 ? zlbVar.L1.h0 : zlbVar.Y0.getDuration();
                float floatValue = ((f.floatValue() / 0.96f) * 0.04f) + f.floatValue();
                iib iibVar = zlbVar.L1;
                float f2 = iibVar.a0;
                float f3 = iibVar.Z;
                float f4 = (f2 - f3) * floatValue;
                float f5 = duration;
                long j2 = (long) (f4 * f5);
                olb olbVar = zlbVar.Y0;
                long j3 = (long) ((f3 * f5) + j2);
                zlbVar.N1 = j3;
                olbVar.m(j3);
                dlb dlbVar = zlbVar.w1;
                if (dlbVar != null) {
                    dlbVar.setCoverTime(zlbVar.N1);
                }
                iib iibVar2 = zlbVar.L1;
                if (iibVar2 != null && iibVar2.g) {
                    iibVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((ipb) obj3).a0((ArrayList) obj, (vjc) obj2);
                break;
            case 5:
                ((bsb) obj3).E0((ArrayList) obj, (vjc) obj2);
                break;
            case 6:
                asb asbVar = (asb) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(kic.k(asbVar.P1));
                arrayList7.add(kic.k(asbVar.Q1));
                break;
            case 7:
                ((p2c) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((i3c) obj3).a0((ArrayList) obj, (vjc) obj2);
                break;
            case 9:
                w3c w3cVar = (w3c) obj3;
                k55 k55Var = w3cVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                w3cVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                w3cVar.w = paint;
                Bitmap bitmap2 = w3cVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                w3cVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, gyb.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, gyb.I.o() ? -0.02f : -0.04f);
                w3cVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                w3cVar.x = new Matrix();
                k55Var.c(bitmap);
                em0.d(k55Var, w3cVar.b);
                w3cVar.G.d();
                break;
            case 10:
                bec becVar = (bec) obj3;
                String str5 = (String) obj;
                Boolean bool = (Boolean) obj2;
                ldc ldcVar = becVar.u1;
                aec aecVar = becVar.D1;
                if (str5 == null) {
                    if (!becVar.I) {
                        if (!becVar.K1) {
                            n4c.x(null, bool.booleanValue() ? 2131743505 : 2131743504, new m41((FrameLayout) becVar.b, becVar.H0), null);
                            wdc wdcVar = becVar.s1.e;
                            String str6 = becVar.r1;
                            becVar.q1 = str6;
                            wdcVar.setText(bec.F0(str6, null, null, false));
                            aecVar.D(ldcVar);
                            break;
                        } else {
                            becVar.dismiss();
                            uv7.e().k(uv7.U4, 1, ki6.M0(bool.booleanValue() ? 2131743505 : 2131743504, null));
                            break;
                        }
                    }
                } else {
                    becVar.K1 = false;
                    becVar.v1.setText(becVar.I0(str5));
                    aecVar.D(ldcVar);
                    break;
                }
                break;
            case 11:
                ((xjc) obj3).a0((ArrayList) obj, (vjc) obj2);
                break;
            case 12:
                m1d m1dVar = (m1d) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    m1dVar.a1 = true;
                    m1dVar.b1 = password.has_password;
                    za zaVar = m1dVar.a;
                    if (zaVar != null && (vjcVar = zaVar.h3) != null) {
                        vjcVar.O(true);
                        break;
                    }
                }
                break;
            case 13:
                b0d b0dVar = (b0d) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    b0dVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        v11.u(S.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str3 = tL_error.text) == null) {
                        str3 = "NO_SESSION";
                    }
                    b0dVar.a(str3);
                    break;
                }
                break;
            case 14:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            case 15:
                ((f5d) obj3).h = false;
                break;
            default:
                ((so3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
