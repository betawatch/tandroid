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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class o1c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o1c(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        q9d q9dVar;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                t1c t1cVar = (t1c) this.c;
                qm1 qm1Var = (qm1) this.d;
                int i = this.b;
                hw1 hw1Var = qm1Var.b;
                int i2 = hw1.Qd;
                hw1Var.Ua(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                t1cVar.b(z);
                break;
            case 1:
                ca7 ca7Var = (ca7) this.c;
                nd2 nd2Var = (nd2) this.d;
                int i3 = this.b;
                HashMap hashMap = abc.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(abc.v(ca7Var)));
                }
                if (nd2Var != null) {
                    nd2Var.X(3);
                }
                ru7.f(i3).k(ru7.C1, ca7Var);
                ru7.f(i3).k(ru7.G1, new Object[0]);
                break;
            case 2:
                qjc qjcVar = (qjc) this.c;
                String str = (String) this.d;
                int i4 = this.b;
                qjcVar.c.remove(str);
                ConnectionsManager.getInstance(qjcVar.a).cancelRequest(i4, true);
                break;
            case 3:
                int i5 = this.b;
                wxc wxcVar = (wxc) this.c;
                c cVar = (c) this.d;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new sc(objArr == true ? 1 : 0), new p((Object) wxcVar, (Object) cVar, (Object) connectionsManager, (byte) 28));
                break;
            case 4:
                Context context = (Context) this.c;
                int i6 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = li7.s1(i6).n4.Q1.f;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "https://tonviewer.com/";
                    } else if (!str3.endsWith("/")) {
                        str3 = str3.concat("/");
                    }
                    StringBuilder l = j10.l(str3, "transaction/");
                    l.append(Uri.encode(str2));
                    v11.w(context, l.toString(), false);
                    break;
                }
                break;
            case 5:
                jzc jzcVar = (jzc) this.c;
                int i7 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (jzcVar.f0 == i7) {
                    jzcVar.i(bitmapArr);
                    jzcVar.a.run();
                    break;
                }
                break;
            case 6:
                n1d n1dVar = (n1d) this.c;
                int i8 = this.b;
                t3d t3dVar = (t3d) this.d;
                int i9 = i8 + 1;
                ArrayList arrayList = n1dVar.w;
                if (i9 < arrayList.size()) {
                    ((t3d) arrayList.get(i9)).a.requestFocus();
                    break;
                } else {
                    am.w1(t3dVar);
                    break;
                }
            case 7:
                m3d m3dVar = (m3d) this.c;
                int i10 = this.b;
                t3d t3dVar2 = (t3d) this.d;
                int i11 = i10 + 1;
                ArrayList arrayList2 = m3dVar.d;
                if (i11 < arrayList2.size()) {
                    ((t3d) arrayList2.get(i11)).a.requestFocus();
                    break;
                } else {
                    am.w1(t3dVar2);
                    break;
                }
            case 8:
                int i12 = this.b;
                String str4 = (String) this.c;
                xkc xkcVar = (xkc) this.d;
                g4d[] g4dVarArr = g4d.f;
                g4d g4dVar = g4dVarArr[i12];
                if (g4dVar == null) {
                    g4dVar = new g4d(i12);
                    g4dVarArr[i12] = g4dVar;
                }
                g4dVar.d(str4, true, null, null, xkcVar);
                break;
            case 9:
                z4d z4dVar = (z4d) this.c;
                int i13 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = z4dVar.e;
                WallpapersListActivity wallpapersListActivity = z4dVar.F;
                ArrayList arrayList3 = z4dVar.d;
                if (i13 == z4dVar.w) {
                    z4dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        z4dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i14);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                zt6 zt6Var = new zt6();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = gf4.x(photo.sizes, am.a1(false), false, null, false);
                                    TLRPC.PhotoSize x2 = gf4.x(botInlineResult.photo.sizes, ru7.q5, false, null, false);
                                    if (x != null) {
                                        zt6Var.E = x.w;
                                        zt6Var.F = x.h;
                                        zt6Var.L = x;
                                        zt6Var.K = botInlineResult.photo;
                                        zt6Var.G = x.size;
                                        zt6Var.M = x2;
                                        zt6Var.B = botInlineResult.id;
                                        zt6Var.H = false;
                                        arrayList3.add(zt6Var);
                                        hashMap2.put(zt6Var.B, zt6Var);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i15);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                zt6Var.E = documentAttribute.w;
                                                zt6Var.F = documentAttribute.h;
                                            } else {
                                                i15++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        zt6Var.D = webDocument.url;
                                    } else {
                                        zt6Var.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    zt6Var.C = webDocument2.url;
                                    zt6Var.G = webDocument2.size;
                                    zt6Var.B = botInlineResult.id;
                                    zt6Var.H = false;
                                    arrayList3.add(zt6Var);
                                    hashMap2.put(zt6Var.B, zt6Var);
                                }
                            }
                        }
                        z4dVar.f = size == arrayList3.size() || z4dVar.r == null;
                    }
                    if (size != arrayList3.size()) {
                        int i16 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / r15);
                        if (i16 != 0) {
                            z4dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (q9dVar = zVar.R) != null) {
                    if (i17 != 13) {
                        boolean equals = "1".equals(str5);
                        if (q9dVar.z != equals) {
                            q9dVar.z = equals;
                            wcf wcfVar = q9dVar.d;
                            if (wcfVar != null) {
                                wcfVar.getClass();
                                j9d.F();
                                break;
                            }
                        }
                    } else if (q9dVar.d != null && !TextUtils.isEmpty(str5)) {
                        am.g(str5);
                        e S = am.F3() ? LaunchActivity.S() : null;
                        if (S != null) {
                            if (str5.length() > 80) {
                                str5 = str5.substring(0, 80).concat("…");
                            }
                            m41.b0(S).Q(R.raw.copy, 36, jh6.a0(null, null, 2131742343, str5)).j();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ o1c(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ o1c(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
