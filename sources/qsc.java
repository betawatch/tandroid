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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qsc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qsc(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        y3d y3dVar;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                int i = this.b;
                ksc kscVar = (ksc) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new lc(objArr == true ? 1 : 0), new p((Object) kscVar, (Object) cVar, (Object) connectionsManager, (byte) 27));
                break;
            case 1:
                Context context = (Context) this.c;
                int i2 = this.b;
                String str = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = ye7.t1(i2).m4.O1.f;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "https://tonviewer.com/";
                    } else if (!str2.endsWith("/")) {
                        str2 = str2.concat("/");
                    }
                    StringBuilder l = b10.l(str2, "transaction/");
                    l.append(Uri.encode(str));
                    m11.w(context, l.toString(), false);
                    break;
                }
                break;
            case 2:
                auc aucVar = (auc) this.c;
                int i3 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (aucVar.f0 == i3) {
                    aucVar.i(bitmapArr);
                    aucVar.a.run();
                    break;
                }
                break;
            case 3:
                gwc gwcVar = (gwc) this.c;
                int i4 = this.b;
                eyc eycVar = (eyc) this.d;
                int i5 = i4 + 1;
                ArrayList arrayList = gwcVar.w;
                if (i5 < arrayList.size()) {
                    ((eyc) arrayList.get(i5)).a.requestFocus();
                    break;
                } else {
                    hm.t1(eycVar);
                    break;
                }
            case 4:
                yxc yxcVar = (yxc) this.c;
                int i6 = this.b;
                eyc eycVar2 = (eyc) this.d;
                int i7 = i6 + 1;
                ArrayList arrayList2 = yxcVar.d;
                if (i7 < arrayList2.size()) {
                    ((eyc) arrayList2.get(i7)).a.requestFocus();
                    break;
                } else {
                    hm.t1(eycVar2);
                    break;
                }
            case 5:
                int i8 = this.b;
                String str3 = (String) this.c;
                rfc rfcVar = (rfc) this.d;
                qyc[] qycVarArr = qyc.f;
                qyc qycVar = qycVarArr[i8];
                if (qycVar == null) {
                    qycVar = new qyc(i8);
                    qycVarArr[i8] = qycVar;
                }
                qycVar.d(str3, true, null, null, rfcVar);
                break;
            case 6:
                izc izcVar = (izc) this.c;
                int i9 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap = izcVar.e;
                WallpapersListActivity wallpapersListActivity = izcVar.F;
                ArrayList arrayList3 = izcVar.d;
                if (i9 == izcVar.w) {
                    izcVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        izcVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i10);
                            if ("photo".equals(botInlineResult.type) && !hashMap.containsKey(botInlineResult.id)) {
                                pq6 pq6Var = new pq6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize w = ad4.w(photo.sizes, hm.Y0(false), false, null, false);
                                    TLRPC.PhotoSize w2 = ad4.w(botInlineResult.photo.sizes, op7.q5, false, null, false);
                                    if (w != null) {
                                        pq6Var.E = w.w;
                                        pq6Var.F = w.h;
                                        pq6Var.L = w;
                                        pq6Var.K = botInlineResult.photo;
                                        pq6Var.G = w.size;
                                        pq6Var.M = w2;
                                        pq6Var.B = botInlineResult.id;
                                        pq6Var.H = false;
                                        arrayList3.add(pq6Var);
                                        hashMap.put(pq6Var.B, pq6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i11);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                pq6Var.E = documentAttribute.w;
                                                pq6Var.F = documentAttribute.h;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        pq6Var.D = webDocument.url;
                                    } else {
                                        pq6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    pq6Var.C = webDocument2.url;
                                    pq6Var.G = webDocument2.size;
                                    pq6Var.B = botInlineResult.id;
                                    pq6Var.H = false;
                                    arrayList3.add(pq6Var);
                                    hashMap.put(pq6Var.B, pq6Var);
                                }
                            }
                        }
                        izcVar.f = size == arrayList3.size() || izcVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i12 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i12 != 0) {
                            izcVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
                        }
                        wallpapersListActivity.I.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.O)) - ceil);
                    }
                    wallpapersListActivity.L.c();
                    break;
                }
                break;
            default:
                z zVar = (z) this.c;
                int i13 = this.b;
                String str4 = (String) this.d;
                if (!zVar.A && (y3dVar = zVar.R) != null) {
                    if (i13 != 13) {
                        boolean equals = "1".equals(str4);
                        if (y3dVar.z != equals) {
                            y3dVar.z = equals;
                            i7f i7fVar = y3dVar.d;
                            if (i7fVar != null) {
                                i7fVar.getClass();
                                r3d.F();
                                break;
                            }
                        }
                    } else if (y3dVar.d != null && !TextUtils.isEmpty(str4)) {
                        hm.g(str4);
                        e S = hm.C3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str4.length() > 80) {
                                str4 = str4.substring(0, 80).concat("…");
                            }
                            d41.b0(S).Q(R.raw.copy, 36, nd6.a0(null, null, 2131742465, str4)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ qsc(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
