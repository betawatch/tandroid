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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mre implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mre(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        f2g f2gVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                pre preVar = (pre) this.c;
                sm1 sm1Var = (sm1) this.d;
                int i = this.b;
                yv1 yv1Var = sm1Var.b;
                int i2 = yv1.Yd;
                yv1Var.eb(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                preVar.b(z);
                break;
            case 1:
                dc7 dc7Var = (dc7) this.c;
                id2 id2Var = (id2) this.d;
                int i3 = this.b;
                HashMap hashMap = a1f.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(a1f.v(dc7Var)));
                }
                if (id2Var != null) {
                    id2Var.W(3);
                }
                ex7.f(i3).k(ex7.C1, dc7Var);
                ex7.f(i3).k(ex7.G1, new Object[0]);
                break;
            case 2:
                s1f s1fVar = (s1f) this.c;
                int i4 = this.b;
                CharSequence charSequence = (CharSequence) this.d;
                h2f h2fVar = s1fVar.b;
                int i5 = h2fVar.R1;
                od6 od6Var = h2fVar.y1;
                if (i4 == i5 && h2fVar.isShowing()) {
                    od6Var.setText(charSequence);
                    od6Var.setMinHeight(h2fVar.Q1.getHeight());
                    h2fVar.S0();
                    break;
                }
                break;
            case 3:
                eaf eafVar = (eaf) this.c;
                String str = (String) this.d;
                int i6 = this.b;
                eafVar.c.remove(str);
                ConnectionsManager.getInstance(eafVar.a).cancelRequest(i6, true);
                break;
            case 4:
                int i7 = this.b;
                String str2 = (String) this.c;
                long j2 = ((k2d) this.d).id;
                String d = zaf.d(i7, str2);
                zaf.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i7).getCurrentTime()).putLong(d.concat("_bot"), j2).remove(d.concat("_accepted")).commit();
                break;
            case 5:
                gy1 gy1Var = (gy1) this.c;
                String str3 = (String) this.d;
                int i8 = this.b;
                gy1Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str3);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    ug4.g(e, true);
                    j = 0;
                }
                nm.h3(new ef7(gy1Var, i8, mediaMetadataRetriever, j));
                break;
            case 6:
                int i9 = this.b;
                lqf lqfVar = (lqf) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i9);
                connectionsManager.sendRequestTyped(new m8e(), new lc(objArr == true ? 1 : 0), new huf(lqfVar, cVar, connectionsManager));
                break;
            case 7:
                Context context = (Context) this.c;
                int i10 = this.b;
                String str4 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str4)) {
                    String str5 = (String) mk7.w1(i10).r4.Y1.g;
                    if (TextUtils.isEmpty(str5)) {
                        str5 = "https://tonviewer.com/";
                    } else if (!str5.endsWith("/")) {
                        str5 = str5.concat("/");
                    }
                    StringBuilder l = h50.l(str5, "transaction/");
                    l.append(Uri.encode(str4));
                    f21.w(context, l.toString(), false);
                    break;
                }
                break;
            case 8:
                yrf yrfVar = (yrf) this.c;
                int i11 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (yrfVar.f0 == i11) {
                    yrfVar.i(bitmapArr);
                    yrfVar.a.run();
                    break;
                }
                break;
            case 9:
                euf eufVar = (euf) this.c;
                int i12 = this.b;
                jwf jwfVar = (jwf) this.d;
                int i13 = i12 + 1;
                ArrayList arrayList = eufVar.w;
                if (i13 < arrayList.size()) {
                    ((jwf) arrayList.get(i13)).a.requestFocus();
                    break;
                } else {
                    nm.x1(jwfVar);
                    break;
                }
            case 10:
                dwf dwfVar = (dwf) this.c;
                int i14 = this.b;
                jwf jwfVar2 = (jwf) this.d;
                int i15 = i14 + 1;
                ArrayList arrayList2 = dwfVar.d;
                if (i15 < arrayList2.size()) {
                    ((jwf) arrayList2.get(i15)).a.requestFocus();
                    break;
                } else {
                    nm.x1(jwfVar2);
                    break;
                }
            case 11:
                int i16 = this.b;
                String str6 = (String) this.c;
                ubf ubfVar = (ubf) this.d;
                wwf[] wwfVarArr = wwf.f;
                wwf wwfVar = wwfVarArr[i16];
                if (wwfVar == null) {
                    wwfVar = new wwf(i16);
                    wwfVarArr[i16] = wwfVar;
                }
                wwfVar.d(str6, true, null, null, ubfVar);
                break;
            case 12:
                pxf pxfVar = (pxf) this.c;
                int i17 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = pxfVar.e;
                WallpapersListActivity wallpapersListActivity = pxfVar.I;
                ArrayList arrayList3 = pxfVar.d;
                if (i17 == pxfVar.w) {
                    pxfVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        edd eddVar = (edd) tLObject;
                        pxfVar.r = eddVar.next_offset;
                        int size2 = eddVar.results.size();
                        for (int i18 = 0; i18 < size2; i18++) {
                            ntb ntbVar = eddVar.results.get(i18);
                            if ("photo".equals(ntbVar.type) && !hashMap2.containsKey(ntbVar.id)) {
                                fw6 fw6Var = new fw6();
                                TLRPC.Photo photo = ntbVar.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = pg4.y(photo.sizes, nm.b1(false), false, null, false);
                                    TLRPC.PhotoSize y2 = pg4.y(ntbVar.photo.sizes, ex7.q5, false, null, false);
                                    if (y != null) {
                                        fw6Var.E = y.w;
                                        fw6Var.F = y.h;
                                        fw6Var.L = y;
                                        fw6Var.K = ntbVar.photo;
                                        fw6Var.G = y.size;
                                        fw6Var.M = y2;
                                        fw6Var.B = ntbVar.id;
                                        fw6Var.H = false;
                                        arrayList3.add(fw6Var);
                                        hashMap2.put(fw6Var.B, fw6Var);
                                    }
                                } else if (ntbVar.content != null) {
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 < ntbVar.content.attributes.size()) {
                                            u0c u0cVar = ntbVar.content.attributes.get(i19);
                                            if (u0cVar instanceof z0c) {
                                                fw6Var.E = u0cVar.w;
                                                fw6Var.F = u0cVar.h;
                                            } else {
                                                i19++;
                                            }
                                        }
                                    }
                                    z4d z4dVar = ntbVar.thumb;
                                    if (z4dVar != null) {
                                        fw6Var.D = z4dVar.url;
                                    } else {
                                        fw6Var.D = null;
                                    }
                                    z4d z4dVar2 = ntbVar.content;
                                    fw6Var.C = z4dVar2.url;
                                    fw6Var.G = z4dVar2.size;
                                    fw6Var.B = ntbVar.id;
                                    fw6Var.H = false;
                                    arrayList3.add(fw6Var);
                                    hashMap2.put(fw6Var.B, fw6Var);
                                }
                            }
                        }
                        pxfVar.f = size == arrayList3.size() || pxfVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i20 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i20 != 0) {
                            pxfVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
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
                if (!zVar.A && (f2gVar = zVar.R) != null) {
                    if (i21 != 13) {
                        boolean equals = "1".equals(str7);
                        if (f2gVar.z != equals) {
                            f2gVar.z = equals;
                            v1g v1gVar = f2gVar.d;
                            if (v1gVar != null) {
                                v1gVar.getClass();
                                z1g.E();
                                break;
                            }
                        }
                    } else if (f2gVar.d != null && !TextUtils.isEmpty(str7)) {
                        nm.g(str7);
                        e T = nm.H3() ? LaunchActivity.T() : null;
                        if (T != null) {
                            if (str7.length() > 80) {
                                str7 = str7.substring(0, 80).concat("…");
                            }
                            v41.b0(T).Q(R.raw.copy, 36, fj6.a0(null, null, 2131742177, str7)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ mre(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ mre(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
