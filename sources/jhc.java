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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jhc(int i, ovc ovcVar, c cVar) {
        this.a = (byte) 1;
        this.b = i;
        this.c = ovcVar;
        this.d = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        j7d j7dVar;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                lhc lhcVar = (lhc) this.c;
                String str = (String) this.d;
                int i = this.b;
                lhcVar.c.remove(str);
                ConnectionsManager.getInstance(lhcVar.a).cancelRequest(i, true);
                break;
            case 1:
                int i2 = this.b;
                ovc ovcVar = (ovc) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new pc(objArr == true ? 1 : 0), new p((Object) ovcVar, (Object) cVar, (Object) connectionsManager, (byte) 28));
                break;
            case 2:
                Context context = (Context) this.c;
                int i3 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = zg7.s1(i3).l4.P1.f;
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
                bxc bxcVar = (bxc) this.c;
                int i4 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (bxcVar.f0 == i4) {
                    bxcVar.i(bitmapArr);
                    bxcVar.a.run();
                    break;
                }
                break;
            case 4:
                hzc hzcVar = (hzc) this.c;
                int i5 = this.b;
                l1d l1dVar = (l1d) this.d;
                int i6 = i5 + 1;
                ArrayList arrayList = hzcVar.w;
                if (i6 < arrayList.size()) {
                    ((l1d) arrayList.get(i6)).a.requestFocus();
                    break;
                } else {
                    ol.u1(l1dVar);
                    break;
                }
            case 5:
                f1d f1dVar = (f1d) this.c;
                int i7 = this.b;
                l1d l1dVar2 = (l1d) this.d;
                int i8 = i7 + 1;
                ArrayList arrayList2 = f1dVar.d;
                if (i8 < arrayList2.size()) {
                    ((l1d) arrayList2.get(i8)).a.requestFocus();
                    break;
                } else {
                    ol.u1(l1dVar2);
                    break;
                }
            case 6:
                int i9 = this.b;
                String str4 = (String) this.d;
                qic qicVar = (qic) this.c;
                y1d[] y1dVarArr = y1d.f;
                y1d y1dVar = y1dVarArr[i9];
                if (y1dVar == null) {
                    y1dVar = new y1d(i9);
                    y1dVarArr[i9] = y1dVar;
                }
                y1dVar.d(str4, true, null, null, qicVar);
                break;
            case 7:
                s2d s2dVar = (s2d) this.c;
                int i10 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap = s2dVar.e;
                WallpapersListActivity wallpapersListActivity = s2dVar.F;
                ArrayList arrayList3 = s2dVar.d;
                if (i10 == s2dVar.w) {
                    s2dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        s2dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i11 = 0; i11 < size2; i11++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i11);
                            if ("photo".equals(botInlineResult.type) && !hashMap.containsKey(botInlineResult.id)) {
                                ps6 ps6Var = new ps6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = qe4.x(photo.sizes, ol.Z0(false), false, null, false);
                                    TLRPC.PhotoSize x2 = qe4.x(botInlineResult.photo.sizes, es7.q5, false, null, false);
                                    if (x != null) {
                                        ps6Var.E = x.w;
                                        ps6Var.F = x.h;
                                        ps6Var.L = x;
                                        ps6Var.K = botInlineResult.photo;
                                        ps6Var.G = x.size;
                                        ps6Var.M = x2;
                                        ps6Var.B = botInlineResult.id;
                                        ps6Var.H = false;
                                        arrayList3.add(ps6Var);
                                        hashMap.put(ps6Var.B, ps6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i12);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                ps6Var.E = documentAttribute.w;
                                                ps6Var.F = documentAttribute.h;
                                            } else {
                                                i12++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        ps6Var.D = webDocument.url;
                                    } else {
                                        ps6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    ps6Var.C = webDocument2.url;
                                    ps6Var.G = webDocument2.size;
                                    ps6Var.B = botInlineResult.id;
                                    ps6Var.H = false;
                                    arrayList3.add(ps6Var);
                                    hashMap.put(ps6Var.B, ps6Var);
                                }
                            }
                        }
                        s2dVar.f = size == arrayList3.size() || s2dVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i13 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i13 != 0) {
                            s2dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (j7dVar = zVar.R) != null) {
                    if (i14 != 13) {
                        boolean equals = "1".equals(str5);
                        if (j7dVar.z != equals) {
                            j7dVar.z = equals;
                            raf rafVar = j7dVar.d;
                            if (rafVar != null) {
                                rafVar.getClass();
                                c7d.F();
                                break;
                            }
                        }
                    } else if (j7dVar.d != null && !TextUtils.isEmpty(str5)) {
                        ol.g(str5);
                        e S = ol.D3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str5.length() > 80) {
                                str5 = str5.substring(0, 80).concat("…");
                            }
                            b41.b0(S).Q(R.raw.copy, 36, pf6.a0(null, null, 2131742410, str5)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ jhc(int i, String str, qic qicVar) {
        this.a = (byte) 6;
        this.b = i;
        this.d = str;
        this.c = qicVar;
    }

    public /* synthetic */ jhc(lhc lhcVar, String str, int i) {
        this.a = (byte) 0;
        this.c = lhcVar;
        this.d = str;
        this.b = i;
    }

    public /* synthetic */ jhc(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
