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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ktd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ktd(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        m6f m6fVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                an.h3(new iwa(this.c, this.d, this.b, (Object) dzb.c(an.p, R.raw.default_pattern, an.M(120.0f), an.M(140.0f), -16777216, 1), (byte) 14));
                break;
            case 1:
                ((tud) this.c).b((short[]) this.d, this.b);
                break;
            case 2:
                bwd bwdVar = (bwd) this.c;
                bo1 bo1Var = (bo1) this.d;
                int i = this.b;
                qx1 qx1Var = bo1Var.b;
                int i2 = qx1.Yd;
                qx1Var.eb(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                bwdVar.b(z);
                break;
            case 3:
                hh7 hh7Var = (hh7) this.c;
                of2 of2Var = (of2) this.d;
                int i3 = this.b;
                HashMap hashMap = j5e.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(j5e.v(hh7Var)));
                }
                if (of2Var != null) {
                    of2Var.Y(3);
                }
                q28.f(i3).k(q28.C1, hh7Var);
                q28.f(i3).k(q28.G1, new Object[0]);
                break;
            case 4:
                mee meeVar = (mee) this.c;
                String str = (String) this.d;
                int i4 = this.b;
                meeVar.c.remove(str);
                ConnectionsManager.getInstance(meeVar.a).cancelRequest(i4, true);
                break;
            case 5:
                int i5 = this.b;
                String str2 = (String) this.c;
                long j2 = ((TLRPC.User) this.d).id;
                String d = ife.d(i5, str2);
                ife.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i5).getCurrentTime()).putLong(d.concat("_bot"), j2).remove(d.concat("_accepted")).commit();
                break;
            case 6:
                zz1 zz1Var = (zz1) this.c;
                String str3 = (String) this.d;
                int i6 = this.b;
                zz1Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str3);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    lk4.g(e, true);
                    j = 0;
                }
                an.h3(new kk7(zz1Var, i6, mediaMetadataRetriever, j));
                break;
            case 7:
                int i7 = this.b;
                que queVar = (que) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i7);
                connectionsManager.sendRequestTyped(new hcd(), new oc(objArr == true ? 1 : 0), new nye(queVar, cVar, connectionsManager));
                break;
            case 8:
                Context context = (Context) this.c;
                int i8 = this.b;
                String str4 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str4)) {
                    String str5 = wp7.w1(i8).r4.W1.f;
                    if (TextUtils.isEmpty(str5)) {
                        str5 = "https://tonviewer.com/";
                    } else if (!str5.endsWith("/")) {
                        str5 = str5.concat("/");
                    }
                    StringBuilder l = w50.l(str5, "transaction/");
                    l.append(Uri.encode(str4));
                    f31.w(context, l.toString(), false);
                    break;
                }
                break;
            case 9:
                dwe dweVar = (dwe) this.c;
                int i9 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (dweVar.f0 == i9) {
                    dweVar.i(bitmapArr);
                    dweVar.a.run();
                    break;
                }
                break;
            case 10:
                kye kyeVar = (kye) this.c;
                int i10 = this.b;
                p0f p0fVar = (p0f) this.d;
                int i11 = i10 + 1;
                ArrayList arrayList = kyeVar.w;
                if (i11 < arrayList.size()) {
                    ((p0f) arrayList.get(i11)).a.requestFocus();
                    break;
                } else {
                    an.x1(p0fVar);
                    break;
                }
            case 11:
                i0f i0fVar = (i0f) this.c;
                int i12 = this.b;
                p0f p0fVar2 = (p0f) this.d;
                int i13 = i12 + 1;
                ArrayList arrayList2 = i0fVar.d;
                if (i13 < arrayList2.size()) {
                    ((p0f) arrayList2.get(i13)).a.requestFocus();
                    break;
                } else {
                    an.x1(p0fVar2);
                    break;
                }
            case 12:
                int i14 = this.b;
                String str6 = (String) this.c;
                ege egeVar = (ege) this.d;
                c1f[] c1fVarArr = c1f.f;
                c1f c1fVar = c1fVarArr[i14];
                if (c1fVar == null) {
                    c1fVar = new c1f(i14);
                    c1fVarArr[i14] = c1fVar;
                }
                c1fVar.d(str6, true, null, null, egeVar);
                break;
            case 13:
                u1f u1fVar = (u1f) this.c;
                int i15 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = u1fVar.e;
                WallpapersListActivity wallpapersListActivity = u1fVar.I;
                ArrayList arrayList3 = u1fVar.d;
                if (i15 == u1fVar.w) {
                    u1fVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        u1fVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i16 = 0; i16 < size2; i16++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i16);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                j17 j17Var = new j17();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = gk4.y(photo.sizes, an.b1(false), false, null, false);
                                    TLRPC.PhotoSize y2 = gk4.y(botInlineResult.photo.sizes, q28.q5, false, null, false);
                                    if (y != null) {
                                        j17Var.E = y.w;
                                        j17Var.F = y.h;
                                        j17Var.L = y;
                                        j17Var.K = botInlineResult.photo;
                                        j17Var.G = y.size;
                                        j17Var.M = y2;
                                        j17Var.B = botInlineResult.id;
                                        j17Var.H = false;
                                        arrayList3.add(j17Var);
                                        hashMap2.put(j17Var.B, j17Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i17);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                j17Var.E = documentAttribute.w;
                                                j17Var.F = documentAttribute.h;
                                            } else {
                                                i17++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        j17Var.D = webDocument.url;
                                    } else {
                                        j17Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    j17Var.C = webDocument2.url;
                                    j17Var.G = webDocument2.size;
                                    j17Var.B = botInlineResult.id;
                                    j17Var.H = false;
                                    arrayList3.add(j17Var);
                                    hashMap2.put(j17Var.B, j17Var);
                                }
                            }
                        }
                        u1fVar.f = size == arrayList3.size() || u1fVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i18 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i18 != 0) {
                            u1fVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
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
                if (!zVar.A && (m6fVar = zVar.R) != null) {
                    if (i19 != 13) {
                        boolean equals = "1".equals(str7);
                        if (m6fVar.z != equals) {
                            m6fVar.z = equals;
                            b6f b6fVar = m6fVar.d;
                            if (b6fVar != null) {
                                b6fVar.getClass();
                                g6f.E();
                                break;
                            }
                        }
                    } else if (m6fVar.d != null && !TextUtils.isEmpty(str7)) {
                        an.g(str7);
                        e T = an.H3() ? LaunchActivity.T() : null;
                        if (T != null) {
                            if (str7.length() > 80) {
                                str7 = str7.substring(0, 80).concat("…");
                            }
                            w51.b0(T).Q(R.raw.copy, 36, oo6.a0(null, null, 2131742212, str7)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ktd(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ktd(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
