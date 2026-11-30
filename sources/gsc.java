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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gsc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gsc(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        n3d n3dVar;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                int i = this.b;
                asc ascVar = (asc) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new hc(objArr == true ? 1 : 0), new p((Object) ascVar, (Object) cVar, (Object) connectionsManager, (byte) 28));
                break;
            case 1:
                Context context = (Context) this.c;
                int i2 = this.b;
                String str = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = ce7.s1(i2).l4.O1.f;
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
                qtc qtcVar = (qtc) this.c;
                int i3 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (qtcVar.f0 == i3) {
                    qtcVar.i(bitmapArr);
                    qtcVar.a.run();
                    break;
                }
                break;
            case 3:
                wvc wvcVar = (wvc) this.c;
                int i4 = this.b;
                uxc uxcVar = (uxc) this.d;
                int i5 = i4 + 1;
                ArrayList arrayList = wvcVar.w;
                if (i5 < arrayList.size()) {
                    ((uxc) arrayList.get(i5)).a.requestFocus();
                    break;
                } else {
                    gl.u1(uxcVar);
                    break;
                }
            case 4:
                oxc oxcVar = (oxc) this.c;
                int i6 = this.b;
                uxc uxcVar2 = (uxc) this.d;
                int i7 = i6 + 1;
                ArrayList arrayList2 = oxcVar.d;
                if (i7 < arrayList2.size()) {
                    ((uxc) arrayList2.get(i7)).a.requestFocus();
                    break;
                } else {
                    gl.u1(uxcVar2);
                    break;
                }
            case 5:
                int i8 = this.b;
                String str3 = (String) this.c;
                gfc gfcVar = (gfc) this.d;
                gyc[] gycVarArr = gyc.f;
                gyc gycVar = gycVarArr[i8];
                if (gycVar == null) {
                    gycVar = new gyc(i8);
                    gycVarArr[i8] = gycVar;
                }
                gycVar.d(str3, true, null, null, gfcVar);
                break;
            case 6:
                yyc yycVar = (yyc) this.c;
                int i9 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap = yycVar.e;
                WallpapersListActivity wallpapersListActivity = yycVar.F;
                ArrayList arrayList3 = yycVar.d;
                if (i9 == yycVar.w) {
                    yycVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        yycVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i10);
                            if ("photo".equals(botInlineResult.type) && !hashMap.containsKey(botInlineResult.id)) {
                                vp6 vp6Var = new vp6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = tc4.x(photo.sizes, gl.Z0(false), false, null, false);
                                    TLRPC.PhotoSize x2 = tc4.x(botInlineResult.photo.sizes, ep7.q5, false, null, false);
                                    if (x != null) {
                                        vp6Var.E = x.w;
                                        vp6Var.F = x.h;
                                        vp6Var.L = x;
                                        vp6Var.K = botInlineResult.photo;
                                        vp6Var.G = x.size;
                                        vp6Var.M = x2;
                                        vp6Var.B = botInlineResult.id;
                                        vp6Var.H = false;
                                        arrayList3.add(vp6Var);
                                        hashMap.put(vp6Var.B, vp6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i11);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                vp6Var.E = documentAttribute.w;
                                                vp6Var.F = documentAttribute.h;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        vp6Var.D = webDocument.url;
                                    } else {
                                        vp6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    vp6Var.C = webDocument2.url;
                                    vp6Var.G = webDocument2.size;
                                    vp6Var.B = botInlineResult.id;
                                    vp6Var.H = false;
                                    arrayList3.add(vp6Var);
                                    hashMap.put(vp6Var.B, vp6Var);
                                }
                            }
                        }
                        yycVar.f = size == arrayList3.size() || yycVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i12 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i12 != 0) {
                            yycVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (n3dVar = zVar.R) != null) {
                    if (i13 != 13) {
                        boolean equals = "1".equals(str4);
                        if (n3dVar.z != equals) {
                            n3dVar.z = equals;
                            w6f w6fVar = n3dVar.d;
                            if (w6fVar != null) {
                                w6fVar.getClass();
                                h3d.F();
                                break;
                            }
                        }
                    } else if (n3dVar.d != null && !TextUtils.isEmpty(str4)) {
                        gl.g(str4);
                        e S = gl.D3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str4.length() > 80) {
                                str4 = str4.substring(0, 80).concat("…");
                            }
                            e31.b0(S).Q(R.raw.copy, 36, sc6.a0(null, null, 2131742489, str4)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ gsc(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
