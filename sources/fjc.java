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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class fjc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fjc(int i, lxc lxcVar, c cVar) {
        this.a = (byte) 1;
        this.b = i;
        this.c = lxcVar;
        this.d = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        f9d f9dVar;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                hjc hjcVar = (hjc) this.c;
                String str = (String) this.d;
                int i = this.b;
                hjcVar.c.remove(str);
                ConnectionsManager.getInstance(hjcVar.a).cancelRequest(i, true);
                break;
            case 1:
                int i2 = this.b;
                lxc lxcVar = (lxc) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new sc(objArr == true ? 1 : 0), new p((Object) lxcVar, (Object) cVar, (Object) connectionsManager, (byte) 28));
                break;
            case 2:
                Context context = (Context) this.c;
                int i3 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = qh7.s1(i3).n4.R1.f;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "https://tonviewer.com/";
                    } else if (!str3.endsWith("/")) {
                        str3 = str3.concat("/");
                    }
                    StringBuilder l = f10.l(str3, "transaction/");
                    l.append(Uri.encode(str2));
                    q11.w(context, l.toString(), false);
                    break;
                }
                break;
            case 3:
                yyc yycVar = (yyc) this.c;
                int i4 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (yycVar.f0 == i4) {
                    yycVar.i(bitmapArr);
                    yycVar.a.run();
                    break;
                }
                break;
            case 4:
                d1d d1dVar = (d1d) this.c;
                int i5 = this.b;
                i3d i3dVar = (i3d) this.d;
                int i6 = i5 + 1;
                ArrayList arrayList = d1dVar.w;
                if (i6 < arrayList.size()) {
                    ((i3d) arrayList.get(i6)).a.requestFocus();
                    break;
                } else {
                    ul.v1(i3dVar);
                    break;
                }
            case 5:
                b3d b3dVar = (b3d) this.c;
                int i7 = this.b;
                i3d i3dVar2 = (i3d) this.d;
                int i8 = i7 + 1;
                ArrayList arrayList2 = b3dVar.d;
                if (i8 < arrayList2.size()) {
                    ((i3d) arrayList2.get(i8)).a.requestFocus();
                    break;
                } else {
                    ul.v1(i3dVar2);
                    break;
                }
            case 6:
                int i9 = this.b;
                String str4 = (String) this.d;
                mkc mkcVar = (mkc) this.c;
                v3d[] v3dVarArr = v3d.f;
                v3d v3dVar = v3dVarArr[i9];
                if (v3dVar == null) {
                    v3dVar = new v3d(i9);
                    v3dVarArr[i9] = v3dVar;
                }
                v3dVar.d(str4, true, null, null, mkcVar);
                break;
            case 7:
                o4d o4dVar = (o4d) this.c;
                int i10 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap = o4dVar.e;
                WallpapersListActivity wallpapersListActivity = o4dVar.F;
                ArrayList arrayList3 = o4dVar.d;
                if (i10 == o4dVar.w) {
                    o4dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        o4dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i11 = 0; i11 < size2; i11++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i11);
                            if ("photo".equals(botInlineResult.type) && !hashMap.containsKey(botInlineResult.id)) {
                                gt6 gt6Var = new gt6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = df4.x(photo.sizes, ul.Z0(false), false, null, false);
                                    TLRPC.PhotoSize x2 = df4.x(botInlineResult.photo.sizes, yt7.q5, false, null, false);
                                    if (x != null) {
                                        gt6Var.E = x.w;
                                        gt6Var.F = x.h;
                                        gt6Var.L = x;
                                        gt6Var.K = botInlineResult.photo;
                                        gt6Var.G = x.size;
                                        gt6Var.M = x2;
                                        gt6Var.B = botInlineResult.id;
                                        gt6Var.H = false;
                                        arrayList3.add(gt6Var);
                                        hashMap.put(gt6Var.B, gt6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i12);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                gt6Var.E = documentAttribute.w;
                                                gt6Var.F = documentAttribute.h;
                                            } else {
                                                i12++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        gt6Var.D = webDocument.url;
                                    } else {
                                        gt6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    gt6Var.C = webDocument2.url;
                                    gt6Var.G = webDocument2.size;
                                    gt6Var.B = botInlineResult.id;
                                    gt6Var.H = false;
                                    arrayList3.add(gt6Var);
                                    hashMap.put(gt6Var.B, gt6Var);
                                }
                            }
                        }
                        o4dVar.f = size == arrayList3.size() || o4dVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i13 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i13 != 0) {
                            o4dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (f9dVar = zVar.R) != null) {
                    if (i14 != 13) {
                        boolean equals = "1".equals(str5);
                        if (f9dVar.z != equals) {
                            f9dVar.z = equals;
                            lcf lcfVar = f9dVar.d;
                            if (lcfVar != null) {
                                lcfVar.getClass();
                                z8d.F();
                                break;
                            }
                        }
                    } else if (f9dVar.d != null && !TextUtils.isEmpty(str5)) {
                        ul.g(str5);
                        e S = ul.E3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str5.length() > 80) {
                                str5 = str5.substring(0, 80).concat("…");
                            }
                            h41.b0(S).Q(R.raw.copy, 36, fg6.a0(null, null, 2131742366, str5)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ fjc(int i, String str, mkc mkcVar) {
        this.a = (byte) 6;
        this.b = i;
        this.d = str;
        this.c = mkcVar;
    }

    public /* synthetic */ fjc(hjc hjcVar, String str, int i) {
        this.a = (byte) 0;
        this.c = hjcVar;
        this.d = str;
        this.b = i;
    }

    public /* synthetic */ fjc(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
