// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_payments_getOnrampProviders;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fec(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        wod wodVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                kec kecVar = (kec) this.c;
                io1 io1Var = (io1) this.d;
                int i = this.b;
                yx1 yx1Var = io1Var.b;
                int i2 = yx1.Xd;
                yx1Var.ab(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                kecVar.b(z);
                break;
            case 1:
                fi7 fi7Var = (fi7) this.c;
                xf2 xf2Var = (xf2) this.d;
                int i3 = this.b;
                HashMap hashMap = rnc.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(rnc.v(fi7Var)));
                }
                if (xf2Var != null) {
                    xf2Var.W(3);
                }
                j38.f(i3).k(j38.C1, fi7Var);
                j38.f(i3).k(j38.G1, new Object[0]);
                break;
            case 2:
                twc twcVar = (twc) this.c;
                String str = (String) this.d;
                int i4 = this.b;
                twcVar.c.remove(str);
                ConnectionsManager.getInstance(twcVar.a).cancelRequest(i4, true);
                break;
            case 3:
                int i5 = this.b;
                String str2 = (String) this.c;
                long j2 = ((TLRPC.User) this.d).id;
                String d = oxc.d(i5, str2);
                oxc.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i5).getCurrentTime()).putLong(d.concat("_bot"), j2).remove(d.concat("_accepted")).commit();
                break;
            case 4:
                h02 h02Var = (h02) this.c;
                String str3 = (String) this.d;
                int i6 = this.b;
                h02Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str3);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    tk4.g(e, true);
                    j = 0;
                }
                cn.g3(new ll7(h02Var, i6, mediaMetadataRetriever, j));
                break;
            case 5:
                int i7 = this.b;
                xcd xcdVar = (xcd) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i7);
                connectionsManager.sendRequestTyped(new TLMethod_payments_getOnrampProviders(), new oc(objArr == true ? 1 : 0), new ddd(xcdVar, cVar, connectionsManager));
                break;
            case 6:
                Context context = (Context) this.c;
                int i8 = this.b;
                String str4 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str4)) {
                    String str5 = pq7.v1(i8).r4.V1.f;
                    if (TextUtils.isEmpty(str5)) {
                        str5 = "https://tonviewer.com/";
                    } else if (!str5.endsWith("/")) {
                        str5 = str5.concat("/");
                    }
                    StringBuilder l = y50.l(str5, "transaction/");
                    l.append(Uri.encode(str4));
                    m31.w(context, l.toString(), false);
                    break;
                }
                break;
            case 7:
                ked kedVar = (ked) this.c;
                int i9 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (kedVar.f0 == i9) {
                    kedVar.i(bitmapArr);
                    kedVar.a.run();
                    break;
                }
                break;
            case 8:
                pgd pgdVar = (pgd) this.c;
                int i10 = this.b;
                wid widVar = (wid) this.d;
                int i11 = i10 + 1;
                ArrayList arrayList = pgdVar.w;
                if (i11 < arrayList.size()) {
                    ((wid) arrayList.get(i11)).a.requestFocus();
                    break;
                } else {
                    cn.x1(widVar);
                    break;
                }
            case 9:
                pid pidVar = (pid) this.c;
                int i12 = this.b;
                wid widVar2 = (wid) this.d;
                int i13 = i12 + 1;
                ArrayList arrayList2 = pidVar.d;
                if (i13 < arrayList2.size()) {
                    ((wid) arrayList2.get(i13)).a.requestFocus();
                    break;
                } else {
                    cn.x1(widVar2);
                    break;
                }
            case 10:
                int i14 = this.b;
                String str6 = (String) this.c;
                kyc kycVar = (kyc) this.d;
                kjd[] kjdVarArr = kjd.f;
                kjd kjdVar = kjdVarArr[i14];
                if (kjdVar == null) {
                    kjdVar = new kjd(i14);
                    kjdVarArr[i14] = kjdVar;
                }
                kjdVar.d(str6, true, null, null, kycVar);
                break;
            case 11:
                ckd ckdVar = (ckd) this.c;
                int i15 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = ckdVar.e;
                WallpapersListActivity wallpapersListActivity = ckdVar.I;
                ArrayList arrayList3 = ckdVar.d;
                if (i15 == ckdVar.w) {
                    ckdVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        ckdVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i16 = 0; i16 < size2; i16++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i16);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                e27 e27Var = new e27();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = ok4.y(photo.sizes, cn.b1(false), false, null, false);
                                    TLRPC.PhotoSize y2 = ok4.y(botInlineResult.photo.sizes, j38.q5, false, null, false);
                                    if (y != null) {
                                        e27Var.E = y.w;
                                        e27Var.F = y.h;
                                        e27Var.L = y;
                                        e27Var.K = botInlineResult.photo;
                                        e27Var.G = y.size;
                                        e27Var.M = y2;
                                        e27Var.B = botInlineResult.id;
                                        e27Var.H = false;
                                        arrayList3.add(e27Var);
                                        hashMap2.put(e27Var.B, e27Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i17);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                e27Var.E = documentAttribute.w;
                                                e27Var.F = documentAttribute.h;
                                            } else {
                                                i17++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        e27Var.D = webDocument.url;
                                    } else {
                                        e27Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    e27Var.C = webDocument2.url;
                                    e27Var.G = webDocument2.size;
                                    e27Var.B = botInlineResult.id;
                                    e27Var.H = false;
                                    arrayList3.add(e27Var);
                                    hashMap2.put(e27Var.B, e27Var);
                                }
                            }
                        }
                        ckdVar.f = size == arrayList3.size() || ckdVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i18 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i18 != 0) {
                            ckdVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
                        }
                        wallpapersListActivity.L.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.R)) - ceil);
                    }
                    wallpapersListActivity.O.c();
                    break;
                }
                break;
            default:
                z zVar = (z) this.c;
                int i19 = this.b;
                String str7 = (String) this.d;
                if (!zVar.A && (wodVar = zVar.R) != null) {
                    if (i19 != 13) {
                        boolean equals = "1".equals(str7);
                        if (wodVar.z != equals) {
                            wodVar.z = equals;
                            kod kodVar = wodVar.d;
                            if (kodVar != null) {
                                kodVar.getClass();
                                ood.E();
                                break;
                            }
                        }
                    } else if (wodVar.d != null && !TextUtils.isEmpty(str7)) {
                        cn.g(str7);
                        e T = cn.G3() ? LaunchActivity.T() : null;
                        if (T != null) {
                            if (str7.length() > 80) {
                                str7 = str7.substring(0, 80).concat("…");
                            }
                            d61.b0(T).Q(R.raw.copy, 36, xo6.a0(null, null, 2131742209, str7)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ fec(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ fec(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
