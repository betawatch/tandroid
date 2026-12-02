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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ogc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ogc(int i, tuc tucVar, c cVar) {
        this.a = (byte) 1;
        this.b = i;
        this.c = tucVar;
        this.d = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        k6d k6dVar;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                qgc qgcVar = (qgc) this.c;
                String str = (String) this.d;
                int i = this.b;
                qgcVar.c.remove(str);
                ConnectionsManager.getInstance(qgcVar.a).cancelRequest(i, true);
                break;
            case 1:
                int i2 = this.b;
                tuc tucVar = (tuc) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new hc(objArr == true ? 1 : 0), new p((Object) tucVar, (Object) cVar, (Object) connectionsManager, (byte) 28));
                break;
            case 2:
                Context context = (Context) this.c;
                int i3 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = fg7.s1(i3).l4.P1.f;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "https://tonviewer.com/";
                    } else if (!str3.endsWith("/")) {
                        str3 = str3.concat("/");
                    }
                    StringBuilder l = m00.l(str3, "transaction/");
                    l.append(Uri.encode(str2));
                    y01.w(context, l.toString(), false);
                    break;
                }
                break;
            case 3:
                fwc fwcVar = (fwc) this.c;
                int i4 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (fwcVar.f0 == i4) {
                    fwcVar.i(bitmapArr);
                    fwcVar.a.run();
                    break;
                }
                break;
            case 4:
                myc mycVar = (myc) this.c;
                int i5 = this.b;
                q0d q0dVar = (q0d) this.d;
                int i6 = i5 + 1;
                ArrayList arrayList = mycVar.w;
                if (i6 < arrayList.size()) {
                    ((q0d) arrayList.get(i6)).a.requestFocus();
                    break;
                } else {
                    gl.u1(q0dVar);
                    break;
                }
            case 5:
                k0d k0dVar = (k0d) this.c;
                int i7 = this.b;
                q0d q0dVar2 = (q0d) this.d;
                int i8 = i7 + 1;
                ArrayList arrayList2 = k0dVar.d;
                if (i8 < arrayList2.size()) {
                    ((q0d) arrayList2.get(i8)).a.requestFocus();
                    break;
                } else {
                    gl.u1(q0dVar2);
                    break;
                }
            case 6:
                int i9 = this.b;
                String str4 = (String) this.d;
                vhc vhcVar = (vhc) this.c;
                c1d[] c1dVarArr = c1d.f;
                c1d c1dVar = c1dVarArr[i9];
                if (c1dVar == null) {
                    c1dVar = new c1d(i9);
                    c1dVarArr[i9] = c1dVar;
                }
                c1dVar.d(str4, true, null, null, vhcVar);
                break;
            case 7:
                t1d t1dVar = (t1d) this.c;
                int i10 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap = t1dVar.e;
                WallpapersListActivity wallpapersListActivity = t1dVar.F;
                ArrayList arrayList3 = t1dVar.d;
                if (i10 == t1dVar.w) {
                    t1dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        t1dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i11 = 0; i11 < size2; i11++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i11);
                            if ("photo".equals(botInlineResult.type) && !hashMap.containsKey(botInlineResult.id)) {
                                vr6 vr6Var = new vr6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = ud4.x(photo.sizes, gl.Z0(false), false, null, false);
                                    TLRPC.PhotoSize x2 = ud4.x(botInlineResult.photo.sizes, or7.q5, false, null, false);
                                    if (x != null) {
                                        vr6Var.E = x.w;
                                        vr6Var.F = x.h;
                                        vr6Var.L = x;
                                        vr6Var.K = botInlineResult.photo;
                                        vr6Var.G = x.size;
                                        vr6Var.M = x2;
                                        vr6Var.B = botInlineResult.id;
                                        vr6Var.H = false;
                                        arrayList3.add(vr6Var);
                                        hashMap.put(vr6Var.B, vr6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i12);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                vr6Var.E = documentAttribute.w;
                                                vr6Var.F = documentAttribute.h;
                                            } else {
                                                i12++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        vr6Var.D = webDocument.url;
                                    } else {
                                        vr6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    vr6Var.C = webDocument2.url;
                                    vr6Var.G = webDocument2.size;
                                    vr6Var.B = botInlineResult.id;
                                    vr6Var.H = false;
                                    arrayList3.add(vr6Var);
                                    hashMap.put(vr6Var.B, vr6Var);
                                }
                            }
                        }
                        t1dVar.f = size == arrayList3.size() || t1dVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i13 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i13 != 0) {
                            t1dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (k6dVar = zVar.R) != null) {
                    if (i14 != 13) {
                        boolean equals = "1".equals(str5);
                        if (k6dVar.z != equals) {
                            k6dVar.z = equals;
                            r9f r9fVar = k6dVar.d;
                            if (r9fVar != null) {
                                r9fVar.getClass();
                                e6d.F();
                                break;
                            }
                        }
                    } else if (k6dVar.d != null && !TextUtils.isEmpty(str5)) {
                        gl.g(str5);
                        e S = gl.D3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str5.length() > 80) {
                                str5 = str5.substring(0, 80).concat("…");
                            }
                            p31.b0(S).Q(R.raw.copy, 36, ue6.a0(null, null, 2131742411, str5)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ogc(int i, String str, vhc vhcVar) {
        this.a = (byte) 6;
        this.b = i;
        this.d = str;
        this.c = vhcVar;
    }

    public /* synthetic */ ogc(qgc qgcVar, String str, int i) {
        this.a = (byte) 0;
        this.c = qgcVar;
        this.d = str;
        this.b = i;
    }

    public /* synthetic */ ogc(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
