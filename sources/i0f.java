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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i0f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i0f(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        w9g w9gVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                l0f l0fVar = (l0f) this.c;
                zl1 zl1Var = (zl1) this.d;
                int i = this.b;
                wu1 wu1Var = zl1Var.b;
                int i2 = wu1.Yd;
                wu1Var.eb(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                l0fVar.b(z);
                break;
            case 1:
                z77 z77Var = (z77) this.c;
                ac2 ac2Var = (ac2) this.d;
                int i3 = this.b;
                HashMap hashMap = k9f.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(k9f.v(z77Var)));
                }
                if (ac2Var != null) {
                    ac2Var.W(3);
                }
                ws7.f(i3).k(ws7.C1, z77Var);
                ws7.f(i3).k(ws7.G1, new Object[0]);
                break;
            case 2:
                caf cafVar = (caf) this.c;
                int i4 = this.b;
                CharSequence charSequence = (CharSequence) this.d;
                paf pafVar = cafVar.b;
                int i5 = pafVar.R1;
                aa6 aa6Var = pafVar.y1;
                if (i4 == i5 && pafVar.isShowing()) {
                    aa6Var.setText(charSequence);
                    aa6Var.setMinHeight(pafVar.Q1.getHeight());
                    pafVar.S0();
                    break;
                }
                break;
            case 3:
                yq yqVar = (yq) this.c;
                String str = (String) this.d;
                int i6 = this.b;
                ((HashMap) yqVar.d).remove(str);
                ConnectionsManager.getInstance(yqVar.b).cancelRequest(i6, true);
                break;
            case 4:
                int i7 = this.b;
                String str2 = (String) this.c;
                long j2 = ((s8d) this.d).id;
                String d = cjf.d(i7, str2);
                cjf.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i7).getCurrentTime()).putLong(d.concat("_bot"), j2).remove(d.concat("_accepted")).commit();
                break;
            case 5:
                fx1 fx1Var = (fx1) this.c;
                String str3 = (String) this.d;
                int i8 = this.b;
                fx1Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str3);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    qe4.g(e, true);
                    j = 0;
                }
                pm.h3(new bb7(fx1Var, i8, mediaMetadataRetriever, j));
                break;
            case 6:
                int i9 = this.b;
                oyf oyfVar = (oyf) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i9);
                connectionsManager.sendRequestTyped(new nhe(), new mc(objArr == true ? 1 : 0), new f2g(oyfVar, cVar, connectionsManager));
                break;
            case 7:
                Context context = (Context) this.c;
                int i10 = this.b;
                String str4 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str4)) {
                    String str5 = (String) gg7.w1(i10).r4.Y1.g;
                    if (TextUtils.isEmpty(str5)) {
                        str5 = "https://tonviewer.com/";
                    } else if (!str5.endsWith("/")) {
                        str5 = str5.concat("/");
                    }
                    StringBuilder l = c50.l(str5, "transaction/");
                    l.append(Uri.encode(str4));
                    j4h.w(context, l.toString(), false);
                    break;
                }
                break;
            case 8:
                yzf yzfVar = (yzf) this.c;
                int i11 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (yzfVar.f0 == i11) {
                    yzfVar.i(bitmapArr);
                    yzfVar.a.run();
                    break;
                }
                break;
            case 9:
                c2g c2gVar = (c2g) this.c;
                int i12 = this.b;
                d4g d4gVar = (d4g) this.d;
                int i13 = i12 + 1;
                ArrayList arrayList = c2gVar.w;
                if (i13 < arrayList.size()) {
                    ((d4g) arrayList.get(i13)).a.requestFocus();
                    break;
                } else {
                    pm.x1(d4gVar);
                    break;
                }
            case 10:
                x3g x3gVar = (x3g) this.c;
                int i14 = this.b;
                d4g d4gVar2 = (d4g) this.d;
                int i15 = i14 + 1;
                ArrayList arrayList2 = x3gVar.d;
                if (i15 < arrayList2.size()) {
                    ((d4g) arrayList2.get(i15)).a.requestFocus();
                    break;
                } else {
                    pm.x1(d4gVar2);
                    break;
                }
            case 11:
                int i16 = this.b;
                String str6 = (String) this.c;
                yjf yjfVar = (yjf) this.d;
                q4g[] q4gVarArr = q4g.f;
                q4g q4gVar = q4gVarArr[i16];
                if (q4gVar == null) {
                    q4gVar = new q4g(i16);
                    q4gVarArr[i16] = q4gVar;
                }
                q4gVar.d(str6, true, null, null, yjfVar);
                break;
            case 12:
                i5g i5gVar = (i5g) this.c;
                int i17 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = i5gVar.e;
                WallpapersListActivity wallpapersListActivity = i5gVar.I;
                ArrayList arrayList3 = i5gVar.d;
                if (i17 == i5gVar.w) {
                    i5gVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        kld kldVar = (kld) tLObject;
                        i5gVar.r = kldVar.next_offset;
                        int size2 = kldVar.results.size();
                        for (int i18 = 0; i18 < size2; i18++) {
                            pmb pmbVar = kldVar.results.get(i18);
                            if ("photo".equals(pmbVar.type) && !hashMap2.containsKey(pmbVar.id)) {
                                hs6 hs6Var = new hs6();
                                TLRPC.Photo photo = pmbVar.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = le4.y(photo.sizes, pm.b1(false), false, null, false);
                                    TLRPC.PhotoSize y2 = le4.y(pmbVar.photo.sizes, ws7.q5, false, null, false);
                                    if (y != null) {
                                        hs6Var.E = y.w;
                                        hs6Var.F = y.h;
                                        hs6Var.L = y;
                                        hs6Var.K = pmbVar.photo;
                                        hs6Var.G = y.size;
                                        hs6Var.M = y2;
                                        hs6Var.B = pmbVar.id;
                                        hs6Var.H = false;
                                        arrayList3.add(hs6Var);
                                        hashMap2.put(hs6Var.B, hs6Var);
                                    }
                                } else if (pmbVar.content != null) {
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 < pmbVar.content.attributes.size()) {
                                            jvb jvbVar = pmbVar.content.attributes.get(i19);
                                            if (jvbVar instanceof ovb) {
                                                hs6Var.E = jvbVar.w;
                                                hs6Var.F = jvbVar.h;
                                            } else {
                                                i19++;
                                            }
                                        }
                                    }
                                    ocd ocdVar = pmbVar.thumb;
                                    if (ocdVar != null) {
                                        hs6Var.D = ocdVar.url;
                                    } else {
                                        hs6Var.D = null;
                                    }
                                    ocd ocdVar2 = pmbVar.content;
                                    hs6Var.C = ocdVar2.url;
                                    hs6Var.G = ocdVar2.size;
                                    hs6Var.B = pmbVar.id;
                                    hs6Var.H = false;
                                    arrayList3.add(hs6Var);
                                    hashMap2.put(hs6Var.B, hs6Var);
                                }
                            }
                        }
                        i5gVar.f = size == arrayList3.size() || i5gVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i20 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i20 != 0) {
                            i5gVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
                        }
                        wallpapersListActivity.L.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.R)) - ceil);
                    }
                    wallpapersListActivity.O.c();
                    break;
                }
                break;
            default:
                z zVar = (z) this.c;
                int i21 = this.b;
                String str7 = (String) this.d;
                if (!zVar.A && (w9gVar = zVar.R) != null) {
                    if (i21 != 13) {
                        boolean equals = "1".equals(str7);
                        if (w9gVar.z != equals) {
                            w9gVar.z = equals;
                            rhf rhfVar = w9gVar.d;
                            if (rhfVar != null) {
                                rhfVar.getClass();
                                q9g.E();
                                break;
                            }
                        }
                    } else if (w9gVar.d != null && !TextUtils.isEmpty(str7)) {
                        pm.g(str7);
                        e T = pm.H3() ? LaunchActivity.T() : null;
                        if (T != null) {
                            if (str7.length() > 80) {
                                str7 = str7.substring(0, 80).concat("…");
                            }
                            j41.b0(T).Q(R.raw.copy, 36, rf6.a0(null, null, 2131742175, str7)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ i0f(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ i0f(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
