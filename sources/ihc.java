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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ihc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ihc(int i, nvc nvcVar, c cVar) {
        this.a = (byte) 1;
        this.b = i;
        this.c = nvcVar;
        this.d = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        i7d i7dVar;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                khc khcVar = (khc) this.c;
                String str = (String) this.d;
                int i = this.b;
                khcVar.c.remove(str);
                ConnectionsManager.getInstance(khcVar.a).cancelRequest(i, true);
                break;
            case 1:
                int i2 = this.b;
                nvc nvcVar = (nvc) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new pc(objArr == true ? 1 : 0), new p((Object) nvcVar, (Object) cVar, (Object) connectionsManager, (byte) 28));
                break;
            case 2:
                Context context = (Context) this.c;
                int i3 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = yg7.s1(i3).l4.Q1.f;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "https://tonviewer.com/";
                    } else if (!str3.endsWith("/")) {
                        str3 = str3.concat("/");
                    }
                    StringBuilder l = z00.l(str3, "transaction/");
                    l.append(Uri.encode(str2));
                    k11.w(context, l.toString(), false);
                    break;
                }
                break;
            case 3:
                axc axcVar = (axc) this.c;
                int i4 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (axcVar.f0 == i4) {
                    axcVar.i(bitmapArr);
                    axcVar.a.run();
                    break;
                }
                break;
            case 4:
                gzc gzcVar = (gzc) this.c;
                int i5 = this.b;
                k1d k1dVar = (k1d) this.d;
                int i6 = i5 + 1;
                ArrayList arrayList = gzcVar.w;
                if (i6 < arrayList.size()) {
                    ((k1d) arrayList.get(i6)).a.requestFocus();
                    break;
                } else {
                    ol.u1(k1dVar);
                    break;
                }
            case 5:
                e1d e1dVar = (e1d) this.c;
                int i7 = this.b;
                k1d k1dVar2 = (k1d) this.d;
                int i8 = i7 + 1;
                ArrayList arrayList2 = e1dVar.d;
                if (i8 < arrayList2.size()) {
                    ((k1d) arrayList2.get(i8)).a.requestFocus();
                    break;
                } else {
                    ol.u1(k1dVar2);
                    break;
                }
            case 6:
                int i9 = this.b;
                String str4 = (String) this.d;
                pic picVar = (pic) this.c;
                x1d[] x1dVarArr = x1d.f;
                x1d x1dVar = x1dVarArr[i9];
                if (x1dVar == null) {
                    x1dVar = new x1d(i9);
                    x1dVarArr[i9] = x1dVar;
                }
                x1dVar.d(str4, true, null, null, picVar);
                break;
            case 7:
                r2d r2dVar = (r2d) this.c;
                int i10 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap = r2dVar.e;
                WallpapersListActivity wallpapersListActivity = r2dVar.F;
                ArrayList arrayList3 = r2dVar.d;
                if (i10 == r2dVar.w) {
                    r2dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        r2dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i11 = 0; i11 < size2; i11++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i11);
                            if ("photo".equals(botInlineResult.type) && !hashMap.containsKey(botInlineResult.id)) {
                                os6 os6Var = new os6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = pe4.x(photo.sizes, ol.Z0(false), false, null, false);
                                    TLRPC.PhotoSize x2 = pe4.x(botInlineResult.photo.sizes, ds7.q5, false, null, false);
                                    if (x != null) {
                                        os6Var.E = x.w;
                                        os6Var.F = x.h;
                                        os6Var.L = x;
                                        os6Var.K = botInlineResult.photo;
                                        os6Var.G = x.size;
                                        os6Var.M = x2;
                                        os6Var.B = botInlineResult.id;
                                        os6Var.H = false;
                                        arrayList3.add(os6Var);
                                        hashMap.put(os6Var.B, os6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i12);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                os6Var.E = documentAttribute.w;
                                                os6Var.F = documentAttribute.h;
                                            } else {
                                                i12++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        os6Var.D = webDocument.url;
                                    } else {
                                        os6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    os6Var.C = webDocument2.url;
                                    os6Var.G = webDocument2.size;
                                    os6Var.B = botInlineResult.id;
                                    os6Var.H = false;
                                    arrayList3.add(os6Var);
                                    hashMap.put(os6Var.B, os6Var);
                                }
                            }
                        }
                        r2dVar.f = size == arrayList3.size() || r2dVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i13 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i13 != 0) {
                            r2dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
                        }
                        wallpapersListActivity.I.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.O)) - ceil);
                    }
                    wallpapersListActivity.L.c();
                    break;
                }
                break;
            default:
                z zVar = (z) this.c;
                int i14 = this.b;
                String str5 = (String) this.d;
                if (!zVar.A && (i7dVar = zVar.R) != null) {
                    if (i14 != 13) {
                        boolean equals = "1".equals(str5);
                        if (i7dVar.z != equals) {
                            i7dVar.z = equals;
                            qaf qafVar = i7dVar.d;
                            if (qafVar != null) {
                                qafVar.getClass();
                                b7d.F();
                                break;
                            }
                        }
                    } else if (i7dVar.d != null && !TextUtils.isEmpty(str5)) {
                        ol.g(str5);
                        e S = ol.D3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str5.length() > 80) {
                                str5 = str5.substring(0, 80).concat("…");
                            }
                            b41.b0(S).Q(R.raw.copy, 36, of6.a0(null, null, 2131742410, str5)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ihc(int i, String str, pic picVar) {
        this.a = (byte) 6;
        this.b = i;
        this.d = str;
        this.c = picVar;
    }

    public /* synthetic */ ihc(khc khcVar, String str, int i) {
        this.a = (byte) 0;
        this.c = khcVar;
        this.d = str;
        this.b = i;
    }

    public /* synthetic */ ihc(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
