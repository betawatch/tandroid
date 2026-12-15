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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g3c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ g3c(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        kbd kbdVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                l3c l3cVar = (l3c) this.c;
                pm1 pm1Var = (pm1) this.d;
                int i = this.b;
                gw1 gw1Var = pm1Var.b;
                int i2 = gw1.Pd;
                gw1Var.Qa(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                l3cVar.b(z);
                break;
            case 1:
                xa7 xa7Var = (xa7) this.c;
                sd2 sd2Var = (sd2) this.d;
                int i3 = this.b;
                HashMap hashMap = tcc.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(tcc.v(xa7Var)));
                }
                if (sd2Var != null) {
                    sd2Var.e0(3);
                }
                ov7.f(i3).k(ov7.C1, xa7Var);
                ov7.f(i3).k(ov7.G1, new Object[0]);
                break;
            case 2:
                jlc jlcVar = (jlc) this.c;
                String str = (String) this.d;
                int i4 = this.b;
                jlcVar.c.remove(str);
                ConnectionsManager.getInstance(jlcVar.a).cancelRequest(i4, true);
                break;
            case 3:
                int i5 = this.b;
                ozc ozcVar = (ozc) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new tc(objArr == true ? 1 : 0), new p((Object) ozcVar, (Object) cVar, (Object) connectionsManager, (byte) 28));
                break;
            case 4:
                Context context = (Context) this.c;
                int i6 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = ij7.s1(i6).n4.P1.f;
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
            case 5:
                b1d b1dVar = (b1d) this.c;
                int i7 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (b1dVar.f0 == i7) {
                    b1dVar.i(bitmapArr);
                    b1dVar.a.run();
                    break;
                }
                break;
            case 6:
                h3d h3dVar = (h3d) this.c;
                int i8 = this.b;
                m5d m5dVar = (m5d) this.d;
                int i9 = i8 + 1;
                ArrayList arrayList = h3dVar.w;
                if (i9 < arrayList.size()) {
                    ((m5d) arrayList.get(i9)).a.requestFocus();
                    break;
                } else {
                    bm.w1(m5dVar);
                    break;
                }
            case 7:
                f5d f5dVar = (f5d) this.c;
                int i10 = this.b;
                m5d m5dVar2 = (m5d) this.d;
                int i11 = i10 + 1;
                ArrayList arrayList2 = f5dVar.d;
                if (i11 < arrayList2.size()) {
                    ((m5d) arrayList2.get(i11)).a.requestFocus();
                    break;
                } else {
                    bm.w1(m5dVar2);
                    break;
                }
            case 8:
                int i12 = this.b;
                String str4 = (String) this.c;
                qmc qmcVar = (qmc) this.d;
                z5d[] z5dVarArr = z5d.f;
                z5d z5dVar = z5dVarArr[i12];
                if (z5dVar == null) {
                    z5dVar = new z5d(i12);
                    z5dVarArr[i12] = z5dVar;
                }
                z5dVar.d(str4, true, null, null, qmcVar);
                break;
            case 9:
                s6d s6dVar = (s6d) this.c;
                int i13 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = s6dVar.e;
                WallpapersListActivity wallpapersListActivity = s6dVar.F;
                ArrayList arrayList3 = s6dVar.d;
                if (i13 == s6dVar.w) {
                    s6dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        s6dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i14);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                uu6 uu6Var = new uu6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = uf4.x(photo.sizes, bm.a1(false), false, null, false);
                                    TLRPC.PhotoSize x2 = uf4.x(botInlineResult.photo.sizes, ov7.q5, false, null, false);
                                    if (x != null) {
                                        uu6Var.E = x.w;
                                        uu6Var.F = x.h;
                                        uu6Var.L = x;
                                        uu6Var.K = botInlineResult.photo;
                                        uu6Var.G = x.size;
                                        uu6Var.M = x2;
                                        uu6Var.B = botInlineResult.id;
                                        uu6Var.H = false;
                                        arrayList3.add(uu6Var);
                                        hashMap2.put(uu6Var.B, uu6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i15);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                uu6Var.E = documentAttribute.w;
                                                uu6Var.F = documentAttribute.h;
                                            } else {
                                                i15++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        uu6Var.D = webDocument.url;
                                    } else {
                                        uu6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    uu6Var.C = webDocument2.url;
                                    uu6Var.G = webDocument2.size;
                                    uu6Var.B = botInlineResult.id;
                                    uu6Var.H = false;
                                    arrayList3.add(uu6Var);
                                    hashMap2.put(uu6Var.B, uu6Var);
                                }
                            }
                        }
                        s6dVar.f = size == arrayList3.size() || s6dVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i16 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i16 != 0) {
                            s6dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (kbdVar = zVar.R) != null) {
                    if (i17 != 13) {
                        boolean equals = "1".equals(str5);
                        if (kbdVar.z != equals) {
                            kbdVar.z = equals;
                            oef oefVar = kbdVar.d;
                            if (oefVar != null) {
                                oefVar.getClass();
                                ebd.F();
                                break;
                            }
                        }
                    } else if (kbdVar.d != null && !TextUtils.isEmpty(str5)) {
                        bm.g(str5);
                        e S = bm.F3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str5.length() > 80) {
                                str5 = str5.substring(0, 80).concat("…");
                            }
                            m41.b0(S).Q(R.raw.copy, 36, fi6.a0(null, null, 2131742323, str5)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ g3c(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ g3c(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
