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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m2c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ m2c(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        vbd vbdVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                ((n2c) this.c).b((short[]) this.d, this.b);
                break;
            case 1:
                u3c u3cVar = (u3c) this.c;
                pm1 pm1Var = (pm1) this.d;
                int i = this.b;
                gw1 gw1Var = pm1Var.b;
                int i2 = gw1.Pd;
                gw1Var.Qa(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                u3cVar.b(z);
                break;
            case 2:
                bb7 bb7Var = (bb7) this.c;
                sd2 sd2Var = (sd2) this.d;
                int i3 = this.b;
                HashMap hashMap = cdc.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(cdc.v(bb7Var)));
                }
                if (sd2Var != null) {
                    sd2Var.e0(3);
                }
                sv7.f(i3).k(sv7.C1, bb7Var);
                sv7.f(i3).k(sv7.G1, new Object[0]);
                break;
            case 3:
                slc slcVar = (slc) this.c;
                String str = (String) this.d;
                int i4 = this.b;
                slcVar.c.remove(str);
                ConnectionsManager.getInstance(slcVar.a).cancelRequest(i4, true);
                break;
            case 4:
                int i5 = this.b;
                zzc zzcVar = (zzc) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new tc(objArr == true ? 1 : 0), new p((Object) zzcVar, (Object) cVar, (Object) connectionsManager, (byte) 28));
                break;
            case 5:
                Context context = (Context) this.c;
                int i6 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = mj7.s1(i6).n4.P1.f;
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
                m1d m1dVar = (m1d) this.c;
                int i7 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (m1dVar.f0 == i7) {
                    m1dVar.i(bitmapArr);
                    m1dVar.a.run();
                    break;
                }
                break;
            case 7:
                t3d t3dVar = (t3d) this.c;
                int i8 = this.b;
                y5d y5dVar = (y5d) this.d;
                int i9 = i8 + 1;
                ArrayList arrayList = t3dVar.w;
                if (i9 < arrayList.size()) {
                    ((y5d) arrayList.get(i9)).a.requestFocus();
                    break;
                } else {
                    bm.w1(y5dVar);
                    break;
                }
            case 8:
                r5d r5dVar = (r5d) this.c;
                int i10 = this.b;
                y5d y5dVar2 = (y5d) this.d;
                int i11 = i10 + 1;
                ArrayList arrayList2 = r5dVar.d;
                if (i11 < arrayList2.size()) {
                    ((y5d) arrayList2.get(i11)).a.requestFocus();
                    break;
                } else {
                    bm.w1(y5dVar2);
                    break;
                }
            case 9:
                int i12 = this.b;
                String str4 = (String) this.c;
                zmc zmcVar = (zmc) this.d;
                l6d[] l6dVarArr = l6d.f;
                l6d l6dVar = l6dVarArr[i12];
                if (l6dVar == null) {
                    l6dVar = new l6d(i12);
                    l6dVarArr[i12] = l6dVar;
                }
                l6dVar.d(str4, true, null, null, zmcVar);
                break;
            case 10:
                e7d e7dVar = (e7d) this.c;
                int i13 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = e7dVar.e;
                WallpapersListActivity wallpapersListActivity = e7dVar.F;
                ArrayList arrayList3 = e7dVar.d;
                if (i13 == e7dVar.w) {
                    e7dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        e7dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i14);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                yu6 yu6Var = new yu6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = xf4.x(photo.sizes, bm.a1(false), false, null, false);
                                    TLRPC.PhotoSize x2 = xf4.x(botInlineResult.photo.sizes, sv7.q5, false, null, false);
                                    if (x != null) {
                                        yu6Var.E = x.w;
                                        yu6Var.F = x.h;
                                        yu6Var.L = x;
                                        yu6Var.K = botInlineResult.photo;
                                        yu6Var.G = x.size;
                                        yu6Var.M = x2;
                                        yu6Var.B = botInlineResult.id;
                                        yu6Var.H = false;
                                        arrayList3.add(yu6Var);
                                        hashMap2.put(yu6Var.B, yu6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i15);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                yu6Var.E = documentAttribute.w;
                                                yu6Var.F = documentAttribute.h;
                                            } else {
                                                i15++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        yu6Var.D = webDocument.url;
                                    } else {
                                        yu6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    yu6Var.C = webDocument2.url;
                                    yu6Var.G = webDocument2.size;
                                    yu6Var.B = botInlineResult.id;
                                    yu6Var.H = false;
                                    arrayList3.add(yu6Var);
                                    hashMap2.put(yu6Var.B, yu6Var);
                                }
                            }
                        }
                        e7dVar.f = size == arrayList3.size() || e7dVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i16 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i16 != 0) {
                            e7dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (vbdVar = zVar.R) != null) {
                    if (i17 != 13) {
                        boolean equals = "1".equals(str5);
                        if (vbdVar.z != equals) {
                            vbdVar.z = equals;
                            aff affVar = vbdVar.d;
                            if (affVar != null) {
                                affVar.getClass();
                                pbd.F();
                                break;
                            }
                        }
                    } else if (vbdVar.d != null && !TextUtils.isEmpty(str5)) {
                        bm.g(str5);
                        e S = bm.F3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str5.length() > 80) {
                                str5 = str5.substring(0, 80).concat("…");
                            }
                            m41.b0(S).Q(R.raw.copy, 36, ii6.a0(null, null, 2131742323, str5)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ m2c(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ m2c(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
