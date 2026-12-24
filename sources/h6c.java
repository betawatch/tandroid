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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_payments_getOnrampProviders;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h6c(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ffd ffdVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                m6c m6cVar = (m6c) this.c;
                lm1 lm1Var = (lm1) this.d;
                int i = this.b;
                zv1 zv1Var = lm1Var.b;
                int i2 = zv1.Sd;
                zv1Var.Sa(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                m6cVar.b(z);
                break;
            case 1:
                fc7 fc7Var = (fc7) this.c;
                rd2 rd2Var = (rd2) this.d;
                int i3 = this.b;
                HashMap hashMap = tfc.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(tfc.v(fc7Var)));
                }
                if (rd2Var != null) {
                    rd2Var.d0(3);
                }
                xw7.f(i3).k(xw7.C1, fc7Var);
                xw7.f(i3).k(xw7.G1, new Object[0]);
                break;
            case 2:
                loc locVar = (loc) this.c;
                String str = (String) this.d;
                int i4 = this.b;
                locVar.c.remove(str);
                ConnectionsManager.getInstance(locVar.a).cancelRequest(i4, true);
                break;
            case 3:
                int i5 = this.b;
                String str2 = (String) this.c;
                long j = ((TLRPC.User) this.d).id;
                String d = fpc.d(i5, str2);
                fpc.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i5).getCurrentTime()).putLong(d.concat("_bot"), j).remove(d.concat("_accepted")).commit();
                break;
            case 4:
                int i6 = this.b;
                h3d h3dVar = (h3d) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                connectionsManager.sendRequestTyped(new TLMethod_payments_getOnrampProviders(), new tc(objArr == true ? 1 : 0), new n3d(h3dVar, cVar, connectionsManager));
                break;
            case 5:
                Context context = (Context) this.c;
                int i7 = this.b;
                String str3 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str3)) {
                    String str4 = pk7.u1(i7).n4.V1.f;
                    if (TextUtils.isEmpty(str4)) {
                        str4 = "https://tonviewer.com/";
                    } else if (!str4.endsWith("/")) {
                        str4 = str4.concat("/");
                    }
                    StringBuilder m = o40.m(str4, "transaction/");
                    m.append(Uri.encode(str3));
                    s11.w(context, m.toString(), false);
                    break;
                }
                break;
            case 6:
                u4d u4dVar = (u4d) this.c;
                int i8 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (u4dVar.f0 == i8) {
                    u4dVar.i(bitmapArr);
                    u4dVar.a.run();
                    break;
                }
                break;
            case 7:
                b7d b7dVar = (b7d) this.c;
                int i9 = this.b;
                h9d h9dVar = (h9d) this.d;
                int i10 = i9 + 1;
                ArrayList arrayList = b7dVar.w;
                if (i10 < arrayList.size()) {
                    ((h9d) arrayList.get(i10)).a.requestFocus();
                    break;
                } else {
                    bm.x1(h9dVar);
                    break;
                }
            case 8:
                a9d a9dVar = (a9d) this.c;
                int i11 = this.b;
                h9d h9dVar2 = (h9d) this.d;
                int i12 = i11 + 1;
                ArrayList arrayList2 = a9dVar.d;
                if (i12 < arrayList2.size()) {
                    ((h9d) arrayList2.get(i12)).a.requestFocus();
                    break;
                } else {
                    bm.x1(h9dVar2);
                    break;
                }
            case 9:
                int i13 = this.b;
                String str5 = (String) this.c;
                cqc cqcVar = (cqc) this.d;
                u9d[] u9dVarArr = u9d.f;
                u9d u9dVar = u9dVarArr[i13];
                if (u9dVar == null) {
                    u9dVar = new u9d(i13);
                    u9dVarArr[i13] = u9dVar;
                }
                u9dVar.d(str5, true, null, null, cqcVar);
                break;
            case 10:
                nad nadVar = (nad) this.c;
                int i14 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = nadVar.e;
                WallpapersListActivity wallpapersListActivity = nadVar.F;
                ArrayList arrayList3 = nadVar.d;
                if (i14 == nadVar.w) {
                    nadVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        nadVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i15 = 0; i15 < size2; i15++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i15);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                bw6 bw6Var = new bw6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = uf4.y(photo.sizes, bm.b1(false), false, null, false);
                                    TLRPC.PhotoSize y2 = uf4.y(botInlineResult.photo.sizes, xw7.q5, false, null, false);
                                    if (y != null) {
                                        bw6Var.E = y.w;
                                        bw6Var.F = y.h;
                                        bw6Var.L = y;
                                        bw6Var.K = botInlineResult.photo;
                                        bw6Var.G = y.size;
                                        bw6Var.M = y2;
                                        bw6Var.B = botInlineResult.id;
                                        bw6Var.H = false;
                                        arrayList3.add(bw6Var);
                                        hashMap2.put(bw6Var.B, bw6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i16 = 0;
                                    while (true) {
                                        if (i16 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i16);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                bw6Var.E = documentAttribute.w;
                                                bw6Var.F = documentAttribute.h;
                                            } else {
                                                i16++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        bw6Var.D = webDocument.url;
                                    } else {
                                        bw6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    bw6Var.C = webDocument2.url;
                                    bw6Var.G = webDocument2.size;
                                    bw6Var.B = botInlineResult.id;
                                    bw6Var.H = false;
                                    arrayList3.add(bw6Var);
                                    hashMap2.put(bw6Var.B, bw6Var);
                                }
                            }
                        }
                        nadVar.f = size == arrayList3.size() || nadVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i17 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i17 != 0) {
                            nadVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
                        }
                        wallpapersListActivity.I.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.O)) - ceil);
                    }
                    wallpapersListActivity.L.c();
                    break;
                }
                break;
            default:
                z zVar = (z) this.c;
                int i18 = this.b;
                String str6 = (String) this.d;
                if (!zVar.A && (ffdVar = zVar.R) != null) {
                    if (i18 != 13) {
                        boolean equals = "1".equals(str6);
                        if (ffdVar.z != equals) {
                            ffdVar.z = equals;
                            kif kifVar = ffdVar.d;
                            if (kifVar != null) {
                                kifVar.getClass();
                                zed.E();
                                break;
                            }
                        }
                    } else if (ffdVar.d != null && !TextUtils.isEmpty(str6)) {
                        bm.g(str6);
                        e T = bm.G3() ? LaunchActivity.T() : null;
                        if (T != null) {
                            if (str6.length() > 80) {
                                str6 = str6.substring(0, 80).concat("…");
                            }
                            j41.b0(T).Q(R.raw.copy, 36, wi6.a0(null, null, 2131742240, str6)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ h6c(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ h6c(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
