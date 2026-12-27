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
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oi5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        byte b = this.a;
        nn1 nn1Var = null;
        byte b2 = 6;
        int i2 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                an.h3(new mi5((Object) tLObject, obj3, obj2, obj, (byte) 1));
                break;
            case 1:
                mp5 mp5Var = (mp5) obj3;
                String str = (String) obj;
                np5 np5Var = mp5Var.r;
                if (Objects.equals(mp5Var.h, (String) obj2) && (tLObject instanceof ukc)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList<TLRPC.StickerSetCovered> arrayList2 = ((ukc) tLObject).sets;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TLRPC.StickerSetCovered stickerSetCovered = arrayList2.get(i3);
                        i3++;
                        TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = new TLRPC.TL_messages_stickerSet();
                        TLRPC.StickerSet stickerSet = stickerSetCovered2.set;
                        tL_messages_stickerSet.set = stickerSet;
                        tL_messages_stickerSet.documents = stickerSetCovered2.covers;
                        if (!np5Var.R || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    i = ((e) np5Var).currentAccount;
                    ArrayList u0 = c57.e0(i).u0(np5Var.m0());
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
                    an.h3(new mi5((Object) mp5Var, (Object) arrayList, (Object) arrayList3, (Object) str, (byte) 4));
                    break;
                }
                break;
            case 2:
                String str3 = LaunchActivity.I1;
                an.h3(new i75(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 13));
                break;
            case 3:
                String str4 = LaunchActivity.I1;
                an.h3(new i75(obj3, obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 11));
                break;
            case 4:
                String str5 = LaunchActivity.I1;
                an.h3(new i75(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 14));
                break;
            case 5:
                an.h3(new i75(obj3, tL_error, (Object) tLObject, obj2, obj, (byte) 15));
                break;
            case 6:
                an.h3(new a56(obj3, obj2, obj, (byte) 23));
                break;
            case 7:
                an.h3(new i75((i5b) obj3, tLObject, (Bundle) obj2, tL_error, (TLMethod) obj, (byte) 17));
                break;
            case 8:
                an.h3(new i75((i5b) obj3, tLObject, (Bundle) obj2, tL_error, (TLMethod) obj, (byte) 18));
                break;
            case 9:
                an.h3(new i75((i5b) obj3, tLObject, (Bundle) obj2, tL_error, (TLMethod) obj, (byte) 19));
                break;
            case 10:
                an.h3(new i75(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 21));
                break;
            case 11:
                c57 c57Var = (c57) obj3;
                v3d v3dVar = (v3d) obj;
                if (tL_error != null && il4.r(tL_error.text) && obj2 != null) {
                    c57Var.getFileRefController().u(new Object[]{v3dVar}, obj2);
                    break;
                } else {
                    an.h3(new b27(c57Var, b2));
                    break;
                }
            case 12:
                c57 c57Var2 = (c57) obj3;
                e9d e9dVar = (e9d) obj;
                if (tL_error != null && il4.r(tL_error.text) && obj2 != null) {
                    c57Var2.getFileRefController().u(new Object[]{e9dVar}, obj2);
                    break;
                }
                break;
            case 13:
                an.h3(new cb7(tL_error, (y71) obj3, (m91) obj2, (Runnable) obj, (byte) 4));
                break;
            case 14:
                sj7 sj7Var = (sj7) obj3;
                String str6 = (String) obj2;
                hgd hgdVar = (hgd) obj;
                sj7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        nn1Var = fkb.n0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    an.h3(new md7(sj7Var, (TL_stats.TL_statsGraphError) tLObject, (byte) 2));
                }
                an.h3(new i75((Object) sj7Var, tL_error, (Object) nn1Var, (Object) str6, (Object) hgdVar, (byte) 22));
                break;
            case 15:
                pj7 pj7Var = (pj7) obj3;
                String str7 = (String) obj2;
                jz jzVar = (jz) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        nn1Var = fkb.n0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), pj7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(pj7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                an.h3(new cb7(pj7Var, nn1Var, str7, jzVar, (byte) 5));
                break;
            case 16:
                wp7 wp7Var = (wp7) obj3;
                e eVar = (e) obj2;
                p2d p2dVar = (p2d) obj;
                if (tL_error == null) {
                    if (tLObject instanceof clc) {
                        clc clcVar = (clc) tLObject;
                        wp7Var.f4(clcVar.updates, false);
                        an.h3(new zi2(wp7Var, clcVar, (byte) 9));
                        break;
                    }
                } else {
                    an.h3(new ol7(wp7Var, tL_error, eVar, p2dVar, (byte) 2));
                    break;
                }
                break;
            case 17:
                wp7 wp7Var2 = (wp7) obj3;
                e eVar2 = (e) obj2;
                swc swcVar = (swc) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    wp7Var2.f4(updates, false);
                    an.h3(new md7(wp7Var2, updates, (byte) 17));
                    break;
                } else {
                    an.h3(new ol7(wp7Var2, tL_error, eVar2, swcVar, (byte) 1));
                    break;
                }
            case 18:
                wp7 wp7Var3 = (wp7) obj3;
                d9d d9dVar = (d9d) obj;
                if (tL_error != null && il4.r(tL_error.text)) {
                    wp7Var3.getFileRefController().u(new Object[]{d9dVar}, obj2);
                    break;
                }
                break;
            case 19:
                an.h3(new i75(obj3, tL_error, (Object) tLObject, obj2, obj, (byte) 25));
                break;
            case 20:
                wp7 wp7Var4 = (wp7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    an.h3(new cn7(wp7Var4, chatFull, str8, (byte) 3));
                    break;
                }
                break;
            case 21:
                wp7 wp7Var5 = (wp7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = xg2.T(chat);
                    int i4 = tL_messages_affectedHistory.pts;
                    int i5 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        wp7Var5.c4(i4, i5, chat.id);
                    } else {
                        wp7Var5.d4(i4, -1, i5);
                    }
                    wp7Var5.getMessagesStorage().j2(chat != null ? -chat.id : user.id, null, false, 0, 0, false, null);
                    break;
                }
                break;
            case 22:
                wp7 wp7Var6 = (wp7) obj3;
                an7 an7Var = (an7) obj2;
                be2 be2Var = (be2) obj;
                wp7Var6.getClass();
                if (tLObject == null) {
                    if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                        if (be2Var != null) {
                            be2Var.run();
                            break;
                        }
                    } else if (an7Var != null) {
                        an7Var.run();
                        break;
                    }
                } else {
                    wp7Var6.f4((TLRPC.Updates) tLObject, false);
                    an.h3(new in7(wp7Var6, (byte) 13));
                    if (an7Var != null) {
                        an7Var.run();
                        break;
                    }
                }
                break;
            case 23:
                an.h3(new cs7((dz7) obj3, (TLRPC.TL_contacts_importedContacts) tLObject, (TLRPC.TL_inputPhoneContact) obj2, tL_error, (a0d) obj, (byte) 1));
                break;
            case 24:
                an.h3(new cb7((y08) obj3, (pv1) obj2, tLObject, (jg5) obj, (byte) 13));
                break;
            case 25:
                an.h3(new cs7((ng8) obj3, tL_error, (Bundle) obj2, tLObject, (lvc) obj, (byte) 4));
                break;
            case 26:
                p pVar = (p) obj3;
                n18 n18Var = (n18) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    an.h3(new h98(pVar, tL_error, tLMethod, b2));
                    break;
                } else {
                    an.h3(new h98((Object) pVar, tLObject, (Object) n18Var, (byte) 5));
                    break;
                }
            case 27:
                p pVar2 = (p) obj3;
                pVar2.getClass();
                an.h3(new cs7(pVar2, tL_error, tLObject, (String) obj2, (hrc) obj, (byte) 5));
                break;
            case 28:
                an.h3(new cb7((am8) obj3, tLObject, (TL_stories.StoryItem) obj2, (ege) obj, (byte) 19));
                break;
            default:
                an.h3(new cb7((yq8) obj3, tLObject, (aee) obj2, (TLRPC.Photo) obj, (byte) 23));
                break;
        }
    }
}
