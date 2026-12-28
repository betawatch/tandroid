// default package

import android.os.Bundle;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class me5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ me5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        byte b = this.a;
        dm1 dm1Var = null;
        byte b2 = 6;
        int i2 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                nm.h3(new ke5((Object) tLObject, obj3, obj2, obj, (byte) 1));
                break;
            case 1:
                bk5 bk5Var = (bk5) obj3;
                String str = (String) obj;
                ck5 ck5Var = bk5Var.r;
                if (Objects.equals(bk5Var.h, (String) obj2) && (tLObject instanceof ccd)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList<rrc> arrayList2 = ((ccd) tLObject).sets;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        rrc rrcVar = arrayList2.get(i3);
                        i3++;
                        rrc rrcVar2 = rrcVar;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = new TLRPC.TL_messages_stickerSet();
                        TLRPC.StickerSet stickerSet = rrcVar2.set;
                        tL_messages_stickerSet.set = stickerSet;
                        tL_messages_stickerSet.documents = rrcVar2.covers;
                        if (!ck5Var.R || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    i = ((e) ck5Var).currentAccount;
                    ArrayList u0 = sy6.e0(i).u0(ck5Var.m0());
                    int size2 = u0.size();
                    while (i2 < size2) {
                        Object obj4 = u0.get(i2);
                        i2++;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj4;
                        String str2 = tL_messages_stickerSet2.set.short_name;
                        Locale locale = Locale.ROOT;
                        if (str2.toLowerCase(locale).contains(trim) || tL_messages_stickerSet2.set.title.toLowerCase(locale).contains(trim)) {
                            arrayList3.add(tL_messages_stickerSet2);
                        }
                    }
                    nm.h3(new ke5((Object) bk5Var, (Object) arrayList, (Object) arrayList3, (Object) str, (byte) 4));
                    break;
                }
                break;
            case 2:
                String str3 = LaunchActivity.I1;
                nm.h3(new i35(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 13));
                break;
            case 3:
                String str4 = LaunchActivity.I1;
                nm.h3(new i35(obj3, obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 11));
                break;
            case 4:
                String str5 = LaunchActivity.I1;
                nm.h3(new i35(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 14));
                break;
            case 5:
                nm.h3(new i35(obj3, tL_error, (Object) tLObject, obj2, obj, (byte) 15));
                break;
            case 6:
                nm.h3(new oz5(obj3, obj2, obj, (byte) 23));
                break;
            case 7:
                nm.h3(new i35((fva) obj3, tLObject, (Bundle) obj2, tL_error, (TLMethod) obj, (byte) 17));
                break;
            case 8:
                nm.h3(new i35((fva) obj3, tLObject, (Bundle) obj2, tL_error, (TLMethod) obj, (byte) 18));
                break;
            case 9:
                nm.h3(new i35((fva) obj3, tLObject, (Bundle) obj2, tL_error, (TLMethod) obj, (byte) 19));
                break;
            case 10:
                nm.h3(new i35(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 21));
                break;
            case 11:
                sy6 sy6Var = (sy6) obj3;
                fxd fxdVar = (fxd) obj;
                if (tL_error != null && qh4.r(tL_error.text) && obj2 != null) {
                    sy6Var.getFileRefController().u(new Object[]{fxdVar}, obj2);
                    break;
                } else {
                    nm.h3(new fy6(sy6Var, b2));
                    break;
                }
                break;
            case 12:
                sy6 sy6Var2 = (sy6) obj3;
                m2e m2eVar = (m2e) obj;
                if (tL_error != null && qh4.r(tL_error.text) && obj2 != null) {
                    sy6Var2.getFileRefController().u(new Object[]{m2eVar}, obj2);
                    break;
                }
                break;
            case 13:
                nm.h3(new t47(tL_error, (v61) obj3, (i81) obj2, (Runnable) obj, (byte) 4));
                break;
            case 14:
                dd7 dd7Var = (dd7) obj3;
                String str6 = (String) obj2;
                p9e p9eVar = (p9e) obj;
                dd7Var.getClass();
                if (tLObject instanceof hrc) {
                    try {
                        dm1Var = z9b.n0(new JSONObject(((hrc) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof jrc) {
                    nm.h3(new d77(dd7Var, (jrc) tLObject, (byte) 2));
                }
                nm.h3(new i35((Object) dd7Var, tL_error, (Object) dm1Var, (Object) str6, (Object) p9eVar, (byte) 22));
                break;
            case 15:
                ad7 ad7Var = (ad7) obj3;
                String str7 = (String) obj2;
                uy uyVar = (uy) obj;
                if (tLObject instanceof hrc) {
                    try {
                        dm1Var = z9b.n0(new JSONObject(((hrc) tLObject).json.data), ad7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof jrc) {
                    Toast.makeText(ad7Var.getContext(), ((jrc) tLObject).error, 1).show();
                }
                nm.h3(new t47(ad7Var, dm1Var, str7, uyVar, (byte) 5));
                break;
            case 16:
                gj7 gj7Var = (gj7) obj3;
                e eVar = (e) obj2;
                zvd zvdVar = (zvd) obj;
                if (tL_error == null) {
                    if (tLObject instanceof kcd) {
                        kcd kcdVar = (kcd) tLObject;
                        gj7Var.f4(kcdVar.updates, false);
                        nm.h3(new og2(gj7Var, kcdVar, (byte) 8));
                        break;
                    }
                } else {
                    nm.h3(new cf7(gj7Var, tL_error, eVar, zvdVar, (byte) 2));
                    break;
                }
                break;
            case 17:
                gj7 gj7Var2 = (gj7) obj3;
                e eVar2 = (e) obj2;
                dqd dqdVar = (dqd) obj;
                if (tL_error == null) {
                    ezc ezcVar = (ezc) tLObject;
                    gj7Var2.f4(ezcVar, false);
                    nm.h3(new d77(gj7Var2, ezcVar, (byte) 18));
                    break;
                } else {
                    nm.h3(new cf7(gj7Var2, tL_error, eVar2, dqdVar, (byte) 1));
                    break;
                }
            case 18:
                gj7 gj7Var3 = (gj7) obj3;
                l2e l2eVar = (l2e) obj;
                if (tL_error != null && qh4.r(tL_error.text)) {
                    gj7Var3.getFileRefController().u(new Object[]{l2eVar}, obj2);
                    break;
                }
                break;
            case 19:
                nm.h3(new i35(obj3, tL_error, (Object) tLObject, obj2, obj, (byte) 25));
                break;
            case 20:
                gj7 gj7Var4 = (gj7) obj3;
                vub vubVar = (vub) obj2;
                String str8 = (String) obj;
                if (emb.d(hqb.b, tLObject) && vubVar != null) {
                    nm.h3(new jg7(gj7Var4, vubVar, str8, (byte) 3));
                    break;
                }
                break;
            case 21:
                gj7 gj7Var5 = (gj7) obj3;
                tub tubVar = (tub) obj2;
                qzc qzcVar = (qzc) obj;
                if (tLObject != null) {
                    w9d w9dVar = (w9d) tLObject;
                    boolean T = pe2.T(tubVar);
                    int i4 = w9dVar.pts;
                    int i5 = w9dVar.pts_count;
                    if (T) {
                        gj7Var5.c4(i4, i5, tubVar.id);
                    } else {
                        gj7Var5.d4(i4, -1, i5);
                    }
                    gj7Var5.getMessagesStorage().j2(tubVar != null ? -tubVar.id : qzcVar.id, null, false, 0, 0, false, null);
                    break;
                }
                break;
            case 22:
                gj7 gj7Var6 = (gj7) obj3;
                eg7 eg7Var = (eg7) obj2;
                zb2 zb2Var = (zb2) obj;
                gj7Var6.getClass();
                if (tLObject == null) {
                    if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                        if (zb2Var != null) {
                            zb2Var.run();
                            break;
                        }
                    } else if (eg7Var != null) {
                        eg7Var.run();
                        break;
                    }
                } else {
                    gj7Var6.f4((ezc) tLObject, false);
                    nm.h3(new yg7(gj7Var6, (byte) 11));
                    if (eg7Var != null) {
                        eg7Var.run();
                        break;
                    }
                }
                break;
            case 23:
                nm.h3(new ml7((ls7) obj3, (k7d) tLObject, (c3c) obj2, tL_error, (ltd) obj, (byte) 1));
                break;
            case 24:
                nm.h3(new t47((gu7) obj3, (bu1) obj2, tLObject, (gc5) obj, (byte) 13));
                break;
            case 25:
                nm.h3(new ml7((q98) obj3, tL_error, (Bundle) obj2, tLObject, (wod) obj, (byte) 4));
                break;
            case 26:
                m mVar = (m) obj3;
                wu7 wu7Var = (wu7) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                mVar.getClass();
                if (!(tLObject instanceof mgd)) {
                    nm.h3(new o28(mVar, tL_error, tLMethod, b2));
                    break;
                } else {
                    nm.h3(new o28((Object) mVar, tLObject, (Object) wu7Var, (byte) 5));
                    break;
                }
            case 27:
                m mVar2 = (m) obj3;
                mVar2.getClass();
                nm.h3(new ml7(mVar2, tL_error, tLObject, (String) obj2, (wkd) obj, (byte) 5));
                break;
            case 28:
                nm.h3(new t47((we8) obj3, tLObject, (TL_stories.StoryItem) obj2, (d8f) obj, (byte) 19));
                break;
            default:
                nm.h3(new t47((pj8) obj3, tLObject, (b6f) obj2, (TLRPC.Photo) obj, (byte) 23));
                break;
        }
    }
}
