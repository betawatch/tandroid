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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ m0f(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        r9g r9gVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                p0f p0fVar = (p0f) this.c;
                sl1 sl1Var = (sl1) this.d;
                int i = this.b;
                ku1 ku1Var = sl1Var.b;
                int i2 = ku1.Yd;
                ku1Var.eb(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                p0fVar.b(z);
                break;
            case 1:
                n57 n57Var = (n57) this.c;
                gb2 gb2Var = (gb2) this.d;
                int i3 = this.b;
                HashMap hashMap = l9f.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(l9f.v(n57Var)));
                }
                if (gb2Var != null) {
                    gb2Var.u0(3);
                }
                jq7.f(i3).k(jq7.C1, n57Var);
                jq7.f(i3).k(jq7.G1, new Object[0]);
                break;
            case 2:
                pe peVar = (pe) this.c;
                int i4 = this.b;
                CharSequence charSequence = (CharSequence) this.d;
                qaf qafVar = (qaf) peVar.c;
                int i5 = qafVar.R1;
                x76 x76Var = qafVar.y1;
                if (i4 == i5 && qafVar.isShowing()) {
                    x76Var.setText(charSequence);
                    x76Var.setMinHeight(qafVar.Q1.getHeight());
                    qafVar.S0();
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
                long j2 = ((w8d) this.d).id;
                String d = bjf.d(i7, str2);
                bjf.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i7).getCurrentTime()).putLong(d.concat("_bot"), j2).remove(d.concat("_accepted")).commit();
                break;
            case 5:
                tw1 tw1Var = (tw1) this.c;
                String str3 = (String) this.d;
                int i8 = this.b;
                tw1Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str3);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    xc4.g(e, true);
                    j = 0;
                }
                pm.h3(new o87(tw1Var, i8, mediaMetadataRetriever, j));
                break;
            case 6:
                int i9 = this.b;
                lyf lyfVar = (lyf) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i9);
                connectionsManager.sendRequestTyped(new vhe(), new mc(objArr == true ? 1 : 0), new b2g(lyfVar, cVar, connectionsManager));
                break;
            case 7:
                Context context = (Context) this.c;
                int i10 = this.b;
                String str4 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str4)) {
                    String str5 = (String) rd7.w1(i10).r4.Y1.g;
                    if (TextUtils.isEmpty(str5)) {
                        str5 = "https://tonviewer.com/";
                    } else if (!str5.endsWith("/")) {
                        str5 = str5.concat("/");
                    }
                    StringBuilder l = b50.l(str5, "transaction/");
                    l.append(Uri.encode(str4));
                    i4h.w(context, l.toString(), false);
                    break;
                }
                break;
            case 8:
                uzf uzfVar = (uzf) this.c;
                int i11 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (uzfVar.f0 == i11) {
                    uzfVar.i(bitmapArr);
                    uzfVar.a.run();
                    break;
                }
                break;
            case 9:
                y1g y1gVar = (y1g) this.c;
                int i12 = this.b;
                a4g a4gVar = (a4g) this.d;
                int i13 = i12 + 1;
                ArrayList arrayList = y1gVar.w;
                if (i13 < arrayList.size()) {
                    ((a4g) arrayList.get(i13)).a.requestFocus();
                    break;
                } else {
                    pm.x1(a4gVar);
                    break;
                }
            case 10:
                u3g u3gVar = (u3g) this.c;
                int i14 = this.b;
                a4g a4gVar2 = (a4g) this.d;
                int i15 = i14 + 1;
                ArrayList arrayList2 = u3gVar.d;
                if (i15 < arrayList2.size()) {
                    ((a4g) arrayList2.get(i15)).a.requestFocus();
                    break;
                } else {
                    pm.x1(a4gVar2);
                    break;
                }
            case 11:
                int i16 = this.b;
                String str6 = (String) this.c;
                xjf xjfVar = (xjf) this.d;
                n4g[] n4gVarArr = n4g.f;
                n4g n4gVar = n4gVarArr[i16];
                if (n4gVar == null) {
                    n4gVar = new n4g(i16);
                    n4gVarArr[i16] = n4gVar;
                }
                n4gVar.d(str6, true, null, null, xjfVar);
                break;
            case 12:
                d5g d5gVar = (d5g) this.c;
                int i17 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = d5gVar.e;
                WallpapersListActivity wallpapersListActivity = d5gVar.I;
                ArrayList arrayList3 = d5gVar.d;
                if (i17 == d5gVar.w) {
                    d5gVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        old oldVar = (old) tLObject;
                        d5gVar.r = oldVar.next_offset;
                        int size2 = oldVar.results.size();
                        for (int i18 = 0; i18 < size2; i18++) {
                            ghb ghbVar = oldVar.results.get(i18);
                            if ("photo".equals(ghbVar.type) && !hashMap2.containsKey(ghbVar.id)) {
                                zp6 zp6Var = new zp6();
                                TLRPC.Photo photo = ghbVar.photo;
                                if (photo != null) {
                                    qnc y = sc4.y(photo.sizes, pm.b1(false), false, null, false);
                                    qnc y2 = sc4.y(ghbVar.photo.sizes, jq7.q5, false, null, false);
                                    if (y != null) {
                                        zp6Var.E = y.w;
                                        zp6Var.F = y.h;
                                        zp6Var.L = y;
                                        zp6Var.K = ghbVar.photo;
                                        zp6Var.G = y.size;
                                        zp6Var.M = y2;
                                        zp6Var.B = ghbVar.id;
                                        zp6Var.H = false;
                                        arrayList3.add(zp6Var);
                                        hashMap2.put(zp6Var.B, zp6Var);
                                    }
                                } else if (ghbVar.content != null) {
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 < ghbVar.content.attributes.size()) {
                                            esb esbVar = ghbVar.content.attributes.get(i19);
                                            if (esbVar instanceof lsb) {
                                                zp6Var.E = esbVar.w;
                                                zp6Var.F = esbVar.h;
                                            } else {
                                                i19++;
                                            }
                                        }
                                    }
                                    scd scdVar = ghbVar.thumb;
                                    if (scdVar != null) {
                                        zp6Var.D = scdVar.url;
                                    } else {
                                        zp6Var.D = null;
                                    }
                                    scd scdVar2 = ghbVar.content;
                                    zp6Var.C = scdVar2.url;
                                    zp6Var.G = scdVar2.size;
                                    zp6Var.B = ghbVar.id;
                                    zp6Var.H = false;
                                    arrayList3.add(zp6Var);
                                    hashMap2.put(zp6Var.B, zp6Var);
                                }
                            }
                        }
                        d5gVar.f = size == arrayList3.size() || d5gVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i20 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i20 != 0) {
                            d5gVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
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
                if (!zVar.A && (r9gVar = zVar.R) != null) {
                    if (i21 != 13) {
                        boolean equals = "1".equals(str7);
                        if (r9gVar.z != equals) {
                            r9gVar.z = equals;
                            qhf qhfVar = r9gVar.d;
                            if (qhfVar != null) {
                                qhfVar.getClass();
                                l9g.E();
                                break;
                            }
                        }
                    } else if (r9gVar.d != null && !TextUtils.isEmpty(str7)) {
                        pm.g(str7);
                        e T = pm.H3() ? LaunchActivity.T() : null;
                        if (T != null) {
                            if (str7.length() > 80) {
                                str7 = str7.substring(0, 80).concat("…");
                            }
                            d41.b0(T).Q(R.raw.copy, 36, md6.a0(null, null, 2131742113, str7)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ m0f(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ m0f(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
