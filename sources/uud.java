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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uud implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uud(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        b8f b8fVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                an.h3(new ixa(this.c, this.d, this.b, (Object) k0c.c(an.p, R.raw.default_pattern, an.M(120.0f), an.M(140.0f), -16777216, 1), (byte) 14));
                break;
            case 1:
                ((gwd) this.c).b((short[]) this.d, this.b);
                break;
            case 2:
                nxd nxdVar = (nxd) this.c;
                co1 co1Var = (co1) this.d;
                int i = this.b;
                rx1 rx1Var = co1Var.b;
                int i2 = rx1.Yd;
                rx1Var.eb(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                nxdVar.b(z);
                break;
            case 3:
                vh7 vh7Var = (vh7) this.c;
                pf2 pf2Var = (pf2) this.d;
                int i3 = this.b;
                HashMap hashMap = v6e.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(v6e.v(vh7Var)));
                }
                if (pf2Var != null) {
                    pf2Var.Z(3);
                }
                e38.f(i3).k(e38.C1, vh7Var);
                e38.f(i3).k(e38.G1, new Object[0]);
                break;
            case 4:
                yfe yfeVar = (yfe) this.c;
                String str = (String) this.d;
                int i4 = this.b;
                yfeVar.c.remove(str);
                ConnectionsManager.getInstance(yfeVar.a).cancelRequest(i4, true);
                break;
            case 5:
                int i5 = this.b;
                String str2 = (String) this.c;
                long j2 = ((TLRPC.User) this.d).id;
                String d = uge.d(i5, str2);
                uge.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i5).getCurrentTime()).putLong(d.concat("_bot"), j2).remove(d.concat("_accepted")).commit();
                break;
            case 6:
                a02 a02Var = (a02) this.c;
                String str3 = (String) this.d;
                int i6 = this.b;
                a02Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str3);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    mk4.g(e, true);
                    j = 0;
                }
                an.h3(new zk7(a02Var, i6, mediaMetadataRetriever, j));
                break;
            case 7:
                int i7 = this.b;
                ewe eweVar = (ewe) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i7);
                connectionsManager.sendRequestTyped(new rdd(), new oc(objArr == true ? 1 : 0), new b0f(eweVar, cVar, connectionsManager));
                break;
            case 8:
                Context context = (Context) this.c;
                int i8 = this.b;
                String str4 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str4)) {
                    String str5 = kq7.w1(i8).r4.X1.f;
                    if (TextUtils.isEmpty(str5)) {
                        str5 = "https://tonviewer.com/";
                    } else if (!str5.endsWith("/")) {
                        str5 = str5.concat("/");
                    }
                    StringBuilder l = w50.l(str5, "transaction/");
                    l.append(Uri.encode(str4));
                    g31.w(context, l.toString(), false);
                    break;
                }
                break;
            case 9:
                rxe rxeVar = (rxe) this.c;
                int i9 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (rxeVar.f0 == i9) {
                    rxeVar.i(bitmapArr);
                    rxeVar.a.run();
                    break;
                }
                break;
            case 10:
                yze yzeVar = (yze) this.c;
                int i10 = this.b;
                e2f e2fVar = (e2f) this.d;
                int i11 = i10 + 1;
                ArrayList arrayList = yzeVar.w;
                if (i11 < arrayList.size()) {
                    ((e2f) arrayList.get(i11)).a.requestFocus();
                    break;
                } else {
                    an.x1(e2fVar);
                    break;
                }
            case 11:
                x1f x1fVar = (x1f) this.c;
                int i12 = this.b;
                e2f e2fVar2 = (e2f) this.d;
                int i13 = i12 + 1;
                ArrayList arrayList2 = x1fVar.d;
                if (i13 < arrayList2.size()) {
                    ((e2f) arrayList2.get(i13)).a.requestFocus();
                    break;
                } else {
                    an.x1(e2fVar2);
                    break;
                }
            case 12:
                int i14 = this.b;
                String str6 = (String) this.c;
                qhe qheVar = (qhe) this.d;
                r2f[] r2fVarArr = r2f.f;
                r2f r2fVar = r2fVarArr[i14];
                if (r2fVar == null) {
                    r2fVar = new r2f(i14);
                    r2fVarArr[i14] = r2fVar;
                }
                r2fVar.d(str6, true, null, null, qheVar);
                break;
            case 13:
                j3f j3fVar = (j3f) this.c;
                int i15 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = j3fVar.e;
                WallpapersListActivity wallpapersListActivity = j3fVar.I;
                ArrayList arrayList3 = j3fVar.d;
                if (i15 == j3fVar.w) {
                    j3fVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        j3fVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i16 = 0; i16 < size2; i16++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i16);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                x17 x17Var = new x17();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = hk4.y(photo.sizes, an.b1(false), false, null, false);
                                    TLRPC.PhotoSize y2 = hk4.y(botInlineResult.photo.sizes, e38.q5, false, null, false);
                                    if (y != null) {
                                        x17Var.E = y.w;
                                        x17Var.F = y.h;
                                        x17Var.L = y;
                                        x17Var.K = botInlineResult.photo;
                                        x17Var.G = y.size;
                                        x17Var.M = y2;
                                        x17Var.B = botInlineResult.id;
                                        x17Var.H = false;
                                        arrayList3.add(x17Var);
                                        hashMap2.put(x17Var.B, x17Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i17);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                x17Var.E = documentAttribute.w;
                                                x17Var.F = documentAttribute.h;
                                            } else {
                                                i17++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        x17Var.D = webDocument.url;
                                    } else {
                                        x17Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    x17Var.C = webDocument2.url;
                                    x17Var.G = webDocument2.size;
                                    x17Var.B = botInlineResult.id;
                                    x17Var.H = false;
                                    arrayList3.add(x17Var);
                                    hashMap2.put(x17Var.B, x17Var);
                                }
                            }
                        }
                        j3fVar.f = size == arrayList3.size() || j3fVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i18 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i18 != 0) {
                            j3fVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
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
                if (!zVar.A && (b8fVar = zVar.R) != null) {
                    if (i19 != 13) {
                        boolean equals = "1".equals(str7);
                        if (b8fVar.z != equals) {
                            b8fVar.z = equals;
                            q7f q7fVar = b8fVar.d;
                            if (q7fVar != null) {
                                q7fVar.getClass();
                                v7f.E();
                                break;
                            }
                        }
                    } else if (b8fVar.d != null && !TextUtils.isEmpty(str7)) {
                        an.g(str7);
                        e T = an.H3() ? LaunchActivity.T() : null;
                        if (T != null) {
                            if (str7.length() > 80) {
                                str7 = str7.substring(0, 80).concat("…");
                            }
                            x51.b0(T).Q(R.raw.copy, 36, qo6.a0(null, null, 2131742212, str7)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ uud(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ uud(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
