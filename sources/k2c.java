// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k2c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k2c(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        tbd tbdVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                ((l2c) this.c).b((short[]) this.d, this.b);
                break;
            case 1:
                s3c s3cVar = (s3c) this.c;
                pm1 pm1Var = (pm1) this.d;
                int i = this.b;
                gw1 gw1Var = pm1Var.b;
                int i2 = gw1.Pd;
                gw1Var.Qa(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                s3cVar.b(z);
                break;
            case 2:
                ab7 ab7Var = (ab7) this.c;
                sd2 sd2Var = (sd2) this.d;
                int i3 = this.b;
                HashMap hashMap = adc.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(adc.v(ab7Var)));
                }
                if (sd2Var != null) {
                    sd2Var.e0(3);
                }
                rv7.f(i3).k(rv7.C1, ab7Var);
                rv7.f(i3).k(rv7.G1, new Object[0]);
                break;
            case 3:
                qlc qlcVar = (qlc) this.c;
                String str = (String) this.d;
                int i4 = this.b;
                qlcVar.c.remove(str);
                ConnectionsManager.getInstance(qlcVar.a).cancelRequest(i4, true);
                break;
            case 4:
                int i5 = this.b;
                xzc xzcVar = (xzc) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new tc(objArr == true ? 1 : 0), new p((Object) xzcVar, (Object) cVar, (Object) connectionsManager, (byte) 28));
                break;
            case 5:
                Context context = (Context) this.c;
                int i6 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = lj7.s1(i6).n4.P1.f;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "https://tonviewer.com/";
                    } else if (!str3.endsWith("/")) {
                        str3 = str3.concat("/");
                    }
                    StringBuilder m = o40.m(str3, "transaction/");
                    m.append(Uri.encode(str2));
                    v11.w(context, m.toString(), false);
                    break;
                }
                break;
            case 6:
                k1d k1dVar = (k1d) this.c;
                int i7 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (k1dVar.f0 == i7) {
                    k1dVar.i(bitmapArr);
                    k1dVar.a.run();
                    break;
                }
                break;
            case 7:
                r3d r3dVar = (r3d) this.c;
                int i8 = this.b;
                w5d w5dVar = (w5d) this.d;
                int i9 = i8 + 1;
                ArrayList arrayList = r3dVar.w;
                if (i9 < arrayList.size()) {
                    ((w5d) arrayList.get(i9)).a.requestFocus();
                    break;
                } else {
                    bm.w1(w5dVar);
                    break;
                }
            case 8:
                p5d p5dVar = (p5d) this.c;
                int i10 = this.b;
                w5d w5dVar2 = (w5d) this.d;
                int i11 = i10 + 1;
                ArrayList arrayList2 = p5dVar.d;
                if (i11 < arrayList2.size()) {
                    ((w5d) arrayList2.get(i11)).a.requestFocus();
                    break;
                } else {
                    bm.w1(w5dVar2);
                    break;
                }
            case 9:
                int i12 = this.b;
                String str4 = (String) this.c;
                xmc xmcVar = (xmc) this.d;
                j6d[] j6dVarArr = j6d.f;
                j6d j6dVar = j6dVarArr[i12];
                if (j6dVar == null) {
                    j6dVar = new j6d(i12);
                    j6dVarArr[i12] = j6dVar;
                }
                j6dVar.d(str4, true, null, null, xmcVar);
                break;
            case 10:
                c7d c7dVar = (c7d) this.c;
                int i13 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = c7dVar.e;
                WallpapersListActivity wallpapersListActivity = c7dVar.F;
                ArrayList arrayList3 = c7dVar.d;
                if (i13 == c7dVar.w) {
                    c7dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        c7dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i14);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                xu6 xu6Var = new xu6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = wf4.x(photo.sizes, bm.a1(false), false, null, false);
                                    TLRPC.PhotoSize x2 = wf4.x(botInlineResult.photo.sizes, rv7.q5, false, null, false);
                                    if (x != null) {
                                        xu6Var.E = x.w;
                                        xu6Var.F = x.h;
                                        xu6Var.L = x;
                                        xu6Var.K = botInlineResult.photo;
                                        xu6Var.G = x.size;
                                        xu6Var.M = x2;
                                        xu6Var.B = botInlineResult.id;
                                        xu6Var.H = false;
                                        arrayList3.add(xu6Var);
                                        hashMap2.put(xu6Var.B, xu6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i15);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                xu6Var.E = documentAttribute.w;
                                                xu6Var.F = documentAttribute.h;
                                            } else {
                                                i15++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        xu6Var.D = webDocument.url;
                                    } else {
                                        xu6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    xu6Var.C = webDocument2.url;
                                    xu6Var.G = webDocument2.size;
                                    xu6Var.B = botInlineResult.id;
                                    xu6Var.H = false;
                                    arrayList3.add(xu6Var);
                                    hashMap2.put(xu6Var.B, xu6Var);
                                }
                            }
                        }
                        c7dVar.f = size == arrayList3.size() || c7dVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i16 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i16 != 0) {
                            c7dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
                        }
                        wallpapersListActivity.I.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.O)) - ceil);
                    }
                    wallpapersListActivity.L.c();
                    break;
                }
                break;
            default:
                z zVar = (z) this.c;
                int i17 = this.b;
                String str5 = (String) this.d;
                if (!zVar.A && (tbdVar = zVar.R) != null) {
                    if (i17 != 13) {
                        boolean equals = "1".equals(str5);
                        if (tbdVar.z != equals) {
                            tbdVar.z = equals;
                            yef yefVar = tbdVar.d;
                            if (yefVar != null) {
                                yefVar.getClass();
                                nbd.F();
                                break;
                            }
                        }
                    } else if (tbdVar.d != null && !TextUtils.isEmpty(str5)) {
                        bm.g(str5);
                        e S = bm.F3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str5.length() > 80) {
                                str5 = str5.substring(0, 80).concat("…");
                            }
                            m41.b0(S).Q(R.raw.copy, 36, hi6.a0(null, null, 2131742323, str5)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ k2c(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ k2c(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
