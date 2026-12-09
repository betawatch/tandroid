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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u1c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u1c(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        y9d y9dVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                z1c z1cVar = (z1c) this.c;
                tm1 tm1Var = (tm1) this.d;
                int i = this.b;
                kw1 kw1Var = tm1Var.b;
                int i2 = kw1.Md;
                kw1Var.Ta(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                z1cVar.b(z);
                break;
            case 1:
                pa7 pa7Var = (pa7) this.c;
                pd2 pd2Var = (pd2) this.d;
                int i3 = this.b;
                HashMap hashMap = gbc.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(gbc.v(pa7Var)));
                }
                if (pd2Var != null) {
                    pd2Var.X(3);
                }
                dv7.f(i3).k(dv7.C1, pa7Var);
                dv7.f(i3).k(dv7.G1, new Object[0]);
                break;
            case 2:
                akc akcVar = (akc) this.c;
                String str = (String) this.d;
                int i4 = this.b;
                akcVar.c.remove(str);
                ConnectionsManager.getInstance(akcVar.a).cancelRequest(i4, true);
                break;
            case 3:
                int i5 = this.b;
                eyc eycVar = (eyc) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new tc(objArr == true ? 1 : 0), new p((Object) eycVar, (Object) cVar, (Object) connectionsManager, (byte) 28));
                break;
            case 4:
                Context context = (Context) this.c;
                int i6 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = xi7.s1(i6).n4.R1.f;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "https://tonviewer.com/";
                    } else if (!str3.endsWith("/")) {
                        str3 = str3.concat("/");
                    }
                    StringBuilder l = k10.l(str3, "transaction/");
                    l.append(Uri.encode(str2));
                    v11.w(context, l.toString(), false);
                    break;
                }
                break;
            case 5:
                qzc qzcVar = (qzc) this.c;
                int i7 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (qzcVar.f0 == i7) {
                    qzcVar.i(bitmapArr);
                    qzcVar.a.run();
                    break;
                }
                break;
            case 6:
                w1d w1dVar = (w1d) this.c;
                int i8 = this.b;
                d4d d4dVar = (d4d) this.d;
                int i9 = i8 + 1;
                ArrayList arrayList = w1dVar.w;
                if (i9 < arrayList.size()) {
                    ((d4d) arrayList.get(i9)).a.requestFocus();
                    break;
                } else {
                    bm.w1(d4dVar);
                    break;
                }
            case 7:
                w3d w3dVar = (w3d) this.c;
                int i10 = this.b;
                d4d d4dVar2 = (d4d) this.d;
                int i11 = i10 + 1;
                ArrayList arrayList2 = w3dVar.d;
                if (i11 < arrayList2.size()) {
                    ((d4d) arrayList2.get(i11)).a.requestFocus();
                    break;
                } else {
                    bm.w1(d4dVar2);
                    break;
                }
            case 8:
                int i12 = this.b;
                String str4 = (String) this.c;
                glc glcVar = (glc) this.d;
                q4d[] q4dVarArr = q4d.f;
                q4d q4dVar = q4dVarArr[i12];
                if (q4dVar == null) {
                    q4dVar = new q4d(i12);
                    q4dVarArr[i12] = q4dVar;
                }
                q4dVar.d(str4, true, null, null, glcVar);
                break;
            case 9:
                j5d j5dVar = (j5d) this.c;
                int i13 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = j5dVar.e;
                WallpapersListActivity wallpapersListActivity = j5dVar.F;
                ArrayList arrayList3 = j5dVar.d;
                if (i13 == j5dVar.w) {
                    j5dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        j5dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i14);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                lu6 lu6Var = new lu6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = hf4.x(photo.sizes, bm.a1(false), false, null, false);
                                    TLRPC.PhotoSize x2 = hf4.x(botInlineResult.photo.sizes, dv7.q5, false, null, false);
                                    if (x != null) {
                                        lu6Var.E = x.w;
                                        lu6Var.F = x.h;
                                        lu6Var.L = x;
                                        lu6Var.K = botInlineResult.photo;
                                        lu6Var.G = x.size;
                                        lu6Var.M = x2;
                                        lu6Var.B = botInlineResult.id;
                                        lu6Var.H = false;
                                        arrayList3.add(lu6Var);
                                        hashMap2.put(lu6Var.B, lu6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i15);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                lu6Var.E = documentAttribute.w;
                                                lu6Var.F = documentAttribute.h;
                                            } else {
                                                i15++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        lu6Var.D = webDocument.url;
                                    } else {
                                        lu6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    lu6Var.C = webDocument2.url;
                                    lu6Var.G = webDocument2.size;
                                    lu6Var.B = botInlineResult.id;
                                    lu6Var.H = false;
                                    arrayList3.add(lu6Var);
                                    hashMap2.put(lu6Var.B, lu6Var);
                                }
                            }
                        }
                        j5dVar.f = size == arrayList3.size() || j5dVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i16 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i16 != 0) {
                            j5dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (y9dVar = zVar.R) != null) {
                    if (i17 != 13) {
                        boolean equals = "1".equals(str5);
                        if (y9dVar.z != equals) {
                            y9dVar.z = equals;
                            edf edfVar = y9dVar.d;
                            if (edfVar != null) {
                                edfVar.getClass();
                                s9d.F();
                                break;
                            }
                        }
                    } else if (y9dVar.d != null && !TextUtils.isEmpty(str5)) {
                        bm.g(str5);
                        e S = bm.F3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str5.length() > 80) {
                                str5 = str5.substring(0, 80).concat("…");
                            }
                            m41.b0(S).Q(R.raw.copy, 36, kh6.a0(null, null, 2131742357, str5)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ u1c(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ u1c(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
