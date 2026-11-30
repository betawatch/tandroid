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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rtc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rtc(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        f5d f5dVar;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                int i = this.b;
                otc otcVar = (otc) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new ic(objArr == true ? 1 : 0), new p((Object) otcVar, (Object) cVar, (Object) connectionsManager, (byte) 28));
                break;
            case 1:
                Context context = (Context) this.c;
                int i2 = this.b;
                String str = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = ef7.s1(i2).l4.P1.f;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "https://tonviewer.com/";
                    } else if (!str2.endsWith("/")) {
                        str2 = str2.concat("/");
                    }
                    StringBuilder l = b00.l(str2, "transaction/");
                    l.append(Uri.encode(str));
                    n01.w(context, l.toString(), false);
                    break;
                }
                break;
            case 2:
                bvc bvcVar = (bvc) this.c;
                int i3 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (bvcVar.f0 == i3) {
                    bvcVar.i(bitmapArr);
                    bvcVar.a.run();
                    break;
                }
                break;
            case 3:
                hxc hxcVar = (hxc) this.c;
                int i4 = this.b;
                mzc mzcVar = (mzc) this.d;
                int i5 = i4 + 1;
                ArrayList arrayList = hxcVar.w;
                if (i5 < arrayList.size()) {
                    ((mzc) arrayList.get(i5)).a.requestFocus();
                    break;
                } else {
                    hl.u1(mzcVar);
                    break;
                }
            case 4:
                gzc gzcVar = (gzc) this.c;
                int i6 = this.b;
                mzc mzcVar2 = (mzc) this.d;
                int i7 = i6 + 1;
                ArrayList arrayList2 = gzcVar.d;
                if (i7 < arrayList2.size()) {
                    ((mzc) arrayList2.get(i7)).a.requestFocus();
                    break;
                } else {
                    hl.u1(mzcVar2);
                    break;
                }
            case 5:
                int i8 = this.b;
                String str3 = (String) this.c;
                ngc ngcVar = (ngc) this.d;
                yzc[] yzcVarArr = yzc.f;
                yzc yzcVar = yzcVarArr[i8];
                if (yzcVar == null) {
                    yzcVar = new yzc(i8);
                    yzcVarArr[i8] = yzcVar;
                }
                yzcVar.d(str3, true, null, null, ngcVar);
                break;
            case 6:
                p0d p0dVar = (p0d) this.c;
                int i9 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap = p0dVar.e;
                WallpapersListActivity wallpapersListActivity = p0dVar.F;
                ArrayList arrayList3 = p0dVar.d;
                if (i9 == p0dVar.w) {
                    p0dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        p0dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i10);
                            if ("photo".equals(botInlineResult.type) && !hashMap.containsKey(botInlineResult.id)) {
                                yq6 yq6Var = new yq6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = zc4.x(photo.sizes, hl.Z0(false), false, null, false);
                                    TLRPC.PhotoSize x2 = zc4.x(botInlineResult.photo.sizes, lq7.q5, false, null, false);
                                    if (x != null) {
                                        yq6Var.E = x.w;
                                        yq6Var.F = x.h;
                                        yq6Var.L = x;
                                        yq6Var.K = botInlineResult.photo;
                                        yq6Var.G = x.size;
                                        yq6Var.M = x2;
                                        yq6Var.B = botInlineResult.id;
                                        yq6Var.H = false;
                                        arrayList3.add(yq6Var);
                                        hashMap.put(yq6Var.B, yq6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i11);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                yq6Var.E = documentAttribute.w;
                                                yq6Var.F = documentAttribute.h;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        yq6Var.D = webDocument.url;
                                    } else {
                                        yq6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    yq6Var.C = webDocument2.url;
                                    yq6Var.G = webDocument2.size;
                                    yq6Var.B = botInlineResult.id;
                                    yq6Var.H = false;
                                    arrayList3.add(yq6Var);
                                    hashMap.put(yq6Var.B, yq6Var);
                                }
                            }
                        }
                        p0dVar.f = size == arrayList3.size() || p0dVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i12 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i12 != 0) {
                            p0dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (f5dVar = zVar.R) != null) {
                    if (i13 != 13) {
                        boolean equals = "1".equals(str4);
                        if (f5dVar.z != equals) {
                            f5dVar.z = equals;
                            o8f o8fVar = f5dVar.d;
                            if (o8fVar != null) {
                                o8fVar.getClass();
                                z4d.F();
                                break;
                            }
                        }
                    } else if (f5dVar.d != null && !TextUtils.isEmpty(str4)) {
                        hl.g(str4);
                        e S = hl.D3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str4.length() > 80) {
                                str4 = str4.substring(0, 80).concat("…");
                            }
                            e31.b0(S).Q(R.raw.copy, 36, xd6.a0(null, null, 2131742416, str4)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ rtc(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
