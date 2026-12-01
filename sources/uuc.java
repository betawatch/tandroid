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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uuc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uuc(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        j6d j6dVar;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                int i = this.b;
                ruc rucVar = (ruc) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new hc(objArr == true ? 1 : 0), new p((Object) rucVar, (Object) cVar, (Object) connectionsManager, (byte) 28));
                break;
            case 1:
                Context context = (Context) this.c;
                int i2 = this.b;
                String str = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = fg7.s1(i2).l4.P1.f;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "https://tonviewer.com/";
                    } else if (!str2.endsWith("/")) {
                        str2 = str2.concat("/");
                    }
                    StringBuilder l = m00.l(str2, "transaction/");
                    l.append(Uri.encode(str));
                    y01.w(context, l.toString(), false);
                    break;
                }
                break;
            case 2:
                ewc ewcVar = (ewc) this.c;
                int i3 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (ewcVar.f0 == i3) {
                    ewcVar.i(bitmapArr);
                    ewcVar.a.run();
                    break;
                }
                break;
            case 3:
                lyc lycVar = (lyc) this.c;
                int i4 = this.b;
                p0d p0dVar = (p0d) this.d;
                int i5 = i4 + 1;
                ArrayList arrayList = lycVar.w;
                if (i5 < arrayList.size()) {
                    ((p0d) arrayList.get(i5)).a.requestFocus();
                    break;
                } else {
                    gl.u1(p0dVar);
                    break;
                }
            case 4:
                j0d j0dVar = (j0d) this.c;
                int i6 = this.b;
                p0d p0dVar2 = (p0d) this.d;
                int i7 = i6 + 1;
                ArrayList arrayList2 = j0dVar.d;
                if (i7 < arrayList2.size()) {
                    ((p0d) arrayList2.get(i7)).a.requestFocus();
                    break;
                } else {
                    gl.u1(p0dVar2);
                    break;
                }
            case 5:
                int i8 = this.b;
                String str3 = (String) this.c;
                shc shcVar = (shc) this.d;
                b1d[] b1dVarArr = b1d.f;
                b1d b1dVar = b1dVarArr[i8];
                if (b1dVar == null) {
                    b1dVar = new b1d(i8);
                    b1dVarArr[i8] = b1dVar;
                }
                b1dVar.d(str3, true, null, null, shcVar);
                break;
            case 6:
                s1d s1dVar = (s1d) this.c;
                int i9 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap = s1dVar.e;
                WallpapersListActivity wallpapersListActivity = s1dVar.F;
                ArrayList arrayList3 = s1dVar.d;
                if (i9 == s1dVar.w) {
                    s1dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        s1dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i10);
                            if ("photo".equals(botInlineResult.type) && !hashMap.containsKey(botInlineResult.id)) {
                                wr6 wr6Var = new wr6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = vd4.x(photo.sizes, gl.Z0(false), false, null, false);
                                    TLRPC.PhotoSize x2 = vd4.x(botInlineResult.photo.sizes, nr7.q5, false, null, false);
                                    if (x != null) {
                                        wr6Var.E = x.w;
                                        wr6Var.F = x.h;
                                        wr6Var.L = x;
                                        wr6Var.K = botInlineResult.photo;
                                        wr6Var.G = x.size;
                                        wr6Var.M = x2;
                                        wr6Var.B = botInlineResult.id;
                                        wr6Var.H = false;
                                        arrayList3.add(wr6Var);
                                        hashMap.put(wr6Var.B, wr6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i11);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                wr6Var.E = documentAttribute.w;
                                                wr6Var.F = documentAttribute.h;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        wr6Var.D = webDocument.url;
                                    } else {
                                        wr6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    wr6Var.C = webDocument2.url;
                                    wr6Var.G = webDocument2.size;
                                    wr6Var.B = botInlineResult.id;
                                    wr6Var.H = false;
                                    arrayList3.add(wr6Var);
                                    hashMap.put(wr6Var.B, wr6Var);
                                }
                            }
                        }
                        s1dVar.f = size == arrayList3.size() || s1dVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i12 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i12 != 0) {
                            s1dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (j6dVar = zVar.R) != null) {
                    if (i13 != 13) {
                        boolean equals = "1".equals(str4);
                        if (j6dVar.z != equals) {
                            j6dVar.z = equals;
                            q9f q9fVar = j6dVar.d;
                            if (q9fVar != null) {
                                q9fVar.getClass();
                                d6d.F();
                                break;
                            }
                        }
                    } else if (j6dVar.d != null && !TextUtils.isEmpty(str4)) {
                        gl.g(str4);
                        e S = gl.D3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str4.length() > 80) {
                                str4 = str4.substring(0, 80).concat("…");
                            }
                            p31.b0(S).Q(R.raw.copy, 36, ve6.a0(null, null, 2131742416, str4)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ uuc(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
