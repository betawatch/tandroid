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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ame implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ame(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        lyf lyfVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                nm.h3(new yma(this.c, this.d, this.b, (Object) mob.c(nm.p, R.raw.default_pattern, nm.M(120.0f), nm.M(140.0f), -16777216, 1), (byte) 14));
                break;
            case 1:
                ((ine) this.c).b((short[]) this.d, this.b);
                break;
            case 2:
                ooe ooeVar = (ooe) this.c;
                rm1 rm1Var = (rm1) this.d;
                int i = this.b;
                yv1 yv1Var = rm1Var.b;
                int i2 = yv1.Yd;
                yv1Var.eb(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                ooeVar.b(z);
                break;
            case 3:
                xa7 xa7Var = (xa7) this.c;
                hd2 hd2Var = (hd2) this.d;
                int i3 = this.b;
                HashMap hashMap = xxe.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(xxe.v(xa7Var)));
                }
                if (hd2Var != null) {
                    hd2Var.X(3);
                }
                yv7.f(i3).k(yv7.C1, xa7Var);
                yv7.f(i3).k(yv7.G1, new Object[0]);
                break;
            case 4:
                m6f m6fVar = (m6f) this.c;
                String str = (String) this.d;
                int i4 = this.b;
                m6fVar.c.remove(str);
                ConnectionsManager.getInstance(m6fVar.a).cancelRequest(i4, true);
                break;
            case 5:
                int i5 = this.b;
                String str2 = (String) this.c;
                long j2 = ((qzc) this.d).id;
                String d = h7f.d(i5, str2);
                h7f.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i5).getCurrentTime()).putLong(d.concat("_bot"), j2).remove(d.concat("_accepted")).commit();
                break;
            case 6:
                fy1 fy1Var = (fy1) this.c;
                String str3 = (String) this.d;
                int i6 = this.b;
                fy1Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str3);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    tg4.g(e, true);
                    j = 0;
                }
                nm.h3(new xd7(fy1Var, i6, mediaMetadataRetriever, j));
                break;
            case 7:
                int i7 = this.b;
                rmf rmfVar = (rmf) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i7);
                connectionsManager.sendRequestTyped(new p5e(), new lc(objArr == true ? 1 : 0), new oqf(rmfVar, cVar, connectionsManager));
                break;
            case 8:
                Context context = (Context) this.c;
                int i8 = this.b;
                String str4 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str4)) {
                    String str5 = (String) gj7.w1(i8).r4.W1.g;
                    if (TextUtils.isEmpty(str5)) {
                        str5 = "https://tonviewer.com/";
                    } else if (!str5.endsWith("/")) {
                        str5 = str5.concat("/");
                    }
                    StringBuilder l = h50.l(str5, "transaction/");
                    l.append(Uri.encode(str4));
                    e21.w(context, l.toString(), false);
                    break;
                }
                break;
            case 9:
                eof eofVar = (eof) this.c;
                int i9 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (eofVar.f0 == i9) {
                    eofVar.i(bitmapArr);
                    eofVar.a.run();
                    break;
                }
                break;
            case 10:
                lqf lqfVar = (lqf) this.c;
                int i10 = this.b;
                psf psfVar = (psf) this.d;
                int i11 = i10 + 1;
                ArrayList arrayList = lqfVar.w;
                if (i11 < arrayList.size()) {
                    ((psf) arrayList.get(i11)).a.requestFocus();
                    break;
                } else {
                    nm.x1(psfVar);
                    break;
                }
            case 11:
                jsf jsfVar = (jsf) this.c;
                int i12 = this.b;
                psf psfVar2 = (psf) this.d;
                int i13 = i12 + 1;
                ArrayList arrayList2 = jsfVar.d;
                if (i13 < arrayList2.size()) {
                    ((psf) arrayList2.get(i13)).a.requestFocus();
                    break;
                } else {
                    nm.x1(psfVar2);
                    break;
                }
            case 12:
                int i14 = this.b;
                String str6 = (String) this.c;
                d8f d8fVar = (d8f) this.d;
                ctf[] ctfVarArr = ctf.f;
                ctf ctfVar = ctfVarArr[i14];
                if (ctfVar == null) {
                    ctfVar = new ctf(i14);
                    ctfVarArr[i14] = ctfVar;
                }
                ctfVar.d(str6, true, null, null, d8fVar);
                break;
            case 13:
                ttf ttfVar = (ttf) this.c;
                int i15 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = ttfVar.e;
                WallpapersListActivity wallpapersListActivity = ttfVar.I;
                ArrayList arrayList3 = ttfVar.d;
                if (i15 == ttfVar.w) {
                    ttfVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        kad kadVar = (kad) tLObject;
                        ttfVar.r = kadVar.next_offset;
                        int size2 = kadVar.results.size();
                        for (int i16 = 0; i16 < size2; i16++) {
                            frb frbVar = kadVar.results.get(i16);
                            if ("photo".equals(frbVar.type) && !hashMap2.containsKey(frbVar.id)) {
                                yu6 yu6Var = new yu6();
                                TLRPC.Photo photo = frbVar.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = og4.y(photo.sizes, nm.b1(false), false, null, false);
                                    TLRPC.PhotoSize y2 = og4.y(frbVar.photo.sizes, yv7.q5, false, null, false);
                                    if (y != null) {
                                        yu6Var.E = y.w;
                                        yu6Var.F = y.h;
                                        yu6Var.L = y;
                                        yu6Var.K = frbVar.photo;
                                        yu6Var.G = y.size;
                                        yu6Var.M = y2;
                                        yu6Var.B = frbVar.id;
                                        yu6Var.H = false;
                                        arrayList3.add(yu6Var);
                                        hashMap2.put(yu6Var.B, yu6Var);
                                    }
                                } else if (frbVar.content != null) {
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < frbVar.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = frbVar.content.attributes.get(i17);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                yu6Var.E = documentAttribute.w;
                                                yu6Var.F = documentAttribute.h;
                                            } else {
                                                i17++;
                                            }
                                        }
                                    }
                                    f2d f2dVar = frbVar.thumb;
                                    if (f2dVar != null) {
                                        yu6Var.D = f2dVar.url;
                                    } else {
                                        yu6Var.D = null;
                                    }
                                    f2d f2dVar2 = frbVar.content;
                                    yu6Var.C = f2dVar2.url;
                                    yu6Var.G = f2dVar2.size;
                                    yu6Var.B = frbVar.id;
                                    yu6Var.H = false;
                                    arrayList3.add(yu6Var);
                                    hashMap2.put(yu6Var.B, yu6Var);
                                }
                            }
                        }
                        ttfVar.f = size == arrayList3.size() || ttfVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i18 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i18 != 0) {
                            ttfVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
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
                if (!zVar.A && (lyfVar = zVar.R) != null) {
                    if (i19 != 13) {
                        boolean equals = "1".equals(str7);
                        if (lyfVar.z != equals) {
                            lyfVar.z = equals;
                            byf byfVar = lyfVar.d;
                            if (byfVar != null) {
                                byfVar.getClass();
                                fyf.E();
                                break;
                            }
                        }
                    } else if (lyfVar.d != null && !TextUtils.isEmpty(str7)) {
                        nm.g(str7);
                        e T = nm.H3() ? LaunchActivity.T() : null;
                        if (T != null) {
                            if (str7.length() > 80) {
                                str7 = str7.substring(0, 80).concat("…");
                            }
                            u41.b0(T).Q(R.raw.copy, 36, ki6.a0(null, null, 2131742212, str7)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ame(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ame(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
