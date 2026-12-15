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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o2c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o2c(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        xbd xbdVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                ((p2c) this.c).b((short[]) this.d, this.b);
                break;
            case 1:
                w3c w3cVar = (w3c) this.c;
                pm1 pm1Var = (pm1) this.d;
                int i = this.b;
                gw1 gw1Var = pm1Var.b;
                int i2 = gw1.Pd;
                gw1Var.Qa(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                w3cVar.b(z);
                break;
            case 2:
                db7 db7Var = (db7) this.c;
                sd2 sd2Var = (sd2) this.d;
                int i3 = this.b;
                HashMap hashMap = edc.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(edc.v(db7Var)));
                }
                if (sd2Var != null) {
                    sd2Var.e0(3);
                }
                uv7.f(i3).k(uv7.C1, db7Var);
                uv7.f(i3).k(uv7.G1, new Object[0]);
                break;
            case 3:
                vlc vlcVar = (vlc) this.c;
                String str = (String) this.d;
                int i4 = this.b;
                vlcVar.c.remove(str);
                ConnectionsManager.getInstance(vlcVar.a).cancelRequest(i4, true);
                break;
            case 4:
                int i5 = this.b;
                b0d b0dVar = (b0d) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new tc(objArr == true ? 1 : 0), new p((Object) b0dVar, (Object) cVar, (Object) connectionsManager, (byte) 28));
                break;
            case 5:
                Context context = (Context) this.c;
                int i6 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = oj7.s1(i6).n4.P1.f;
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
                o1d o1dVar = (o1d) this.c;
                int i7 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (o1dVar.f0 == i7) {
                    o1dVar.i(bitmapArr);
                    o1dVar.a.run();
                    break;
                }
                break;
            case 7:
                v3d v3dVar = (v3d) this.c;
                int i8 = this.b;
                a6d a6dVar = (a6d) this.d;
                int i9 = i8 + 1;
                ArrayList arrayList = v3dVar.w;
                if (i9 < arrayList.size()) {
                    ((a6d) arrayList.get(i9)).a.requestFocus();
                    break;
                } else {
                    bm.w1(a6dVar);
                    break;
                }
            case 8:
                t5d t5dVar = (t5d) this.c;
                int i10 = this.b;
                a6d a6dVar2 = (a6d) this.d;
                int i11 = i10 + 1;
                ArrayList arrayList2 = t5dVar.d;
                if (i11 < arrayList2.size()) {
                    ((a6d) arrayList2.get(i11)).a.requestFocus();
                    break;
                } else {
                    bm.w1(a6dVar2);
                    break;
                }
            case 9:
                int i12 = this.b;
                String str4 = (String) this.c;
                cnc cncVar = (cnc) this.d;
                n6d[] n6dVarArr = n6d.f;
                n6d n6dVar = n6dVarArr[i12];
                if (n6dVar == null) {
                    n6dVar = new n6d(i12);
                    n6dVarArr[i12] = n6dVar;
                }
                n6dVar.d(str4, true, null, null, cncVar);
                break;
            case 10:
                g7d g7dVar = (g7d) this.c;
                int i13 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = g7dVar.e;
                WallpapersListActivity wallpapersListActivity = g7dVar.F;
                ArrayList arrayList3 = g7dVar.d;
                if (i13 == g7dVar.w) {
                    g7dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        g7dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i14);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                av6 av6Var = new av6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = xf4.x(photo.sizes, bm.a1(false), false, null, false);
                                    TLRPC.PhotoSize x2 = xf4.x(botInlineResult.photo.sizes, uv7.q5, false, null, false);
                                    if (x != null) {
                                        av6Var.E = x.w;
                                        av6Var.F = x.h;
                                        av6Var.L = x;
                                        av6Var.K = botInlineResult.photo;
                                        av6Var.G = x.size;
                                        av6Var.M = x2;
                                        av6Var.B = botInlineResult.id;
                                        av6Var.H = false;
                                        arrayList3.add(av6Var);
                                        hashMap2.put(av6Var.B, av6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i15);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                av6Var.E = documentAttribute.w;
                                                av6Var.F = documentAttribute.h;
                                            } else {
                                                i15++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        av6Var.D = webDocument.url;
                                    } else {
                                        av6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    av6Var.C = webDocument2.url;
                                    av6Var.G = webDocument2.size;
                                    av6Var.B = botInlineResult.id;
                                    av6Var.H = false;
                                    arrayList3.add(av6Var);
                                    hashMap2.put(av6Var.B, av6Var);
                                }
                            }
                        }
                        g7dVar.f = size == arrayList3.size() || g7dVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i16 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i16 != 0) {
                            g7dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (xbdVar = zVar.R) != null) {
                    if (i17 != 13) {
                        boolean equals = "1".equals(str5);
                        if (xbdVar.z != equals) {
                            xbdVar.z = equals;
                            cff cffVar = xbdVar.d;
                            if (cffVar != null) {
                                cffVar.getClass();
                                rbd.F();
                                break;
                            }
                        }
                    } else if (xbdVar.d != null && !TextUtils.isEmpty(str5)) {
                        bm.g(str5);
                        e S = bm.F3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str5.length() > 80) {
                                str5 = str5.substring(0, 80).concat("…");
                            }
                            m41.b0(S).Q(R.raw.copy, 36, ki6.a0(null, null, 2131742323, str5)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ o2c(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ o2c(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
