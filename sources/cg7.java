// default package

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg7 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cg7(c2d c2dVar, glc glcVar, c cVar, x85 x85Var) {
        this.a = (byte) 17;
        this.b = c2dVar;
        this.c = glcVar;
        this.d = x85Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0687 A[SYNTHETIC] */
    @Override // glc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        Intent intent;
        int i;
        String str;
        int min;
        BufferedReader bufferedReader;
        eeb eebVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = 4;
        byte b2 = 11;
        byte b3 = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                boolean[] zArr = (boolean[]) this.b;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                ze7 ze7Var = (ze7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!zArr[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    bm.f3(ze7Var);
                    break;
                }
                break;
            case 1:
                nt7 nt7Var = (nt7) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str2 = (String) this.d;
                Boolean bool = (Boolean) obj;
                if (nt7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", sx2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    int i3 = 2;
                    if (str2.startsWith("+")) {
                        i = 2;
                    } else {
                        TLRPC.User f = njc.h(nt7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            e = e;
                            i = i3;
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                n03 n03Var = new n03();
                                n03Var.a = split[i3];
                                String str3 = split[0];
                                n03Var.c = str3;
                                i = i3;
                                try {
                                    n03Var.d = split[1];
                                    List list = (List) hashMap.get(str3);
                                    if (list == null) {
                                        String str4 = split[0];
                                        ArrayList arrayList3 = new ArrayList();
                                        hashMap.put(str4, arrayList3);
                                        list = arrayList3;
                                    }
                                    list.add(n03Var);
                                    i3 = i;
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } else {
                                i = i3;
                                bufferedReader.close();
                                if (f != null || (str = f.phone) == null) {
                                    str = "";
                                }
                                min = Math.min(4, str.length());
                                while (true) {
                                    if (min >= 1) {
                                        List list2 = (List) hashMap.get(str.substring(0, min));
                                        if (list2 == null || list2.size() <= 0) {
                                            min--;
                                        } else {
                                            String str5 = ((n03) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = bh4.y("+", str5, str2);
                                            b3 = 1;
                                        }
                                    }
                                }
                                if (b3 == 0) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str2.startsWith("0")) {
                                        str2 = str2.substring(1);
                                    }
                                    str2 = bh4.y("+", upperCase, str2);
                                }
                            }
                            e = e2;
                            mf4.g(e, true);
                            if (f != null) {
                            }
                            str = "";
                            min = Math.min(4, str.length());
                            while (true) {
                                if (min >= 1) {
                                }
                                min--;
                            }
                            if (b3 == 0) {
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", Integer.valueOf(i));
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    nt7Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 2:
                b18.w((TL_stars.TL_starGiftUnique) this.b, kh6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749565 : ((Boolean) this.c).booleanValue() ? 2131749562 : 2131749563, (String) this.d));
                break;
            case 3:
                sd8 sd8Var = (sd8) this.b;
                zkb zkbVar = (zkb) this.c;
                g83 g83Var = (g83) this.d;
                ArrayList arrayList4 = new ArrayList(1);
                arrayList4.add((TLRPC.InputStickerSet) obj);
                y04 y04Var = new y04(zkbVar.f, sd8Var.getContext(), g83Var, arrayList4);
                ee8 ee8Var = sd8Var.z0.q1;
                if (ee8Var != null) {
                    ((qkb) ee8Var).h(y04Var);
                    break;
                }
                break;
            case 4:
                de8 de8Var = (de8) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                glc glcVar = (glc) obj;
                ie8 ie8Var = de8Var.x;
                if (!(storyItem instanceof deb) || (eebVar = ((deb) storyItem).a) == null) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    tL_stories_getStoriesByID.peer = xi7.s1(ie8Var.c2).j1(storyItem.dialogId);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(ie8Var.c2).sendRequest(tL_stories_getStoriesByID, new zb5(de8Var, storyItem, glcVar, (byte) 28));
                    break;
                } else {
                    wd8 wd8Var = new wd8(eebVar, storyItem2, glcVar, b3);
                    if (eebVar.F != 0) {
                        ConnectionsManager.getInstance(eebVar.c).cancelRequest(eebVar.F, true);
                        eebVar.F = 0;
                    }
                    eebVar.C = false;
                    eebVar.D = false;
                    eebVar.H(wd8Var);
                    break;
                }
            case 5:
                de8 de8Var2 = (de8) this.b;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.c;
                g83 g83Var2 = (g83) this.d;
                leb lebVar = (leb) obj;
                ie8 ie8Var2 = de8Var2.x;
                ie8Var2.s1.b(lebVar.a, ie8Var2.b1, storyItem3);
                k10.v(kh6.a0(null, null, 2131744321, lebVar.b), new m41(ie8Var2.C0, g83Var2), R.raw.contact_check, 36);
                break;
            case 6:
                u09 u09Var = (u09) this.b;
                HashSet hashSet = (HashSet) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j = m9a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j == null) {
                        j = m9a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j == null) {
                        String[] strArr = x09.s;
                        mf4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, j);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    w09 w09Var = new w09(null);
                    u09Var.e.add(w09Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    w09Var.h1 = new v09(new Runnable[]{new rz8(u09Var, w09Var, b)});
                    w09Var.d0(ws5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    w09Var.I();
                    hashMap3.put(num2, w09Var);
                }
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    Integer num3 = (Integer) arrayList5.get(i4);
                    num3.getClass();
                    u09Var.d.add((w09) hashMap3.get(num3));
                }
                u09Var.g[0] = true;
                u09Var.a();
                break;
            case 7:
                w1a w1aVar = (w1a) this.b;
                xi7 xi7Var = (xi7) this.c;
                String str6 = (String) this.d;
                Long l = (Long) obj;
                if (l == null) {
                    w1aVar.a(null);
                    break;
                } else {
                    TLObject b22 = xi7Var.b2(l.longValue());
                    if (b22 instanceof TLRPC.User) {
                        w1aVar.a(new x1a(str6, (TLRPC.User) b22));
                        break;
                    } else if (b22 instanceof TLRPC.Chat) {
                        w1aVar.a(new y1a(str6, (TLRPC.Chat) b22));
                        break;
                    }
                }
                break;
            case 8:
                m9a m9aVar = (m9a) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i5 = m9aVar.W;
                ArrayList t0 = dy6.d0(i5).t0(5);
                HashSet hashSet2 = new HashSet();
                String L3 = bm.L3(str7);
                String concat = " ".concat(L3);
                if (t0 != null) {
                    for (int i6 = 0; i6 < t0.size(); i6++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String L32 = bm.L3(tL_messages_stickerSet2.set.title);
                            if (L32.startsWith(L3) || L32.contains(concat)) {
                                arrayList6.add(new j9a(L32));
                                arrayList6.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList7 = dy6.d0(i5).t0[1];
                if (arrayList7 != null) {
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList7.get(i7);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String L33 = bm.L3(stickerSetCovered.set.title);
                            if (L33.startsWith(L3) || L33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = dy6.d0(i5).m0(dy6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = m0 != null ? m0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList6.add(new j9a(stickerSetCovered.set.title));
                                    arrayList6.addAll(arrayList);
                                    hashSet2.add(Long.valueOf(stickerSetCovered.set.id));
                                }
                            }
                        }
                    }
                }
                runnable.run();
                break;
            case 9:
                m9a m9aVar2 = (m9a) this.b;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList8 = (ArrayList) obj;
                qm.g(m9aVar2.W).f(arrayList8);
                int size = arrayList8.size();
                while (i2 < size) {
                    Object obj2 = arrayList8.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 10:
                h3b h3bVar = (h3b) this.b;
                Long l2 = (Long) this.c;
                d25[] d25VarArr = (d25[]) this.d;
                u11 u11Var = (u11) obj;
                u11Var.d();
                h3bVar.f1(l2.longValue(), new cg7(h3bVar, u11Var, d25VarArr, b2));
                break;
            case 11:
                h3b h3bVar2 = (h3b) this.b;
                u11 u11Var2 = (u11) this.c;
                d25[] d25VarArr2 = (d25[]) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                u11Var2.b();
                d25VarArr2[0].dismiss();
                if (tL_error != null) {
                    bm.f3(new fqa(h3bVar2, tL_error, b2));
                    break;
                } else {
                    h3bVar2.dismiss();
                    break;
                }
            case 12:
                h3b h3bVar3 = (h3b) this.b;
                u11 u11Var3 = (u11) this.c;
                d25 d25Var = (d25) this.d;
                String str8 = (String) obj;
                u11Var3.b();
                if (!c.N(str8)) {
                    if (str8 != null) {
                        (d25Var != null ? new m41(d25Var.c, h3bVar3.H0) : h3bVar3.j()).f0(str8, false);
                        break;
                    } else {
                        if (d25Var != null) {
                            d25Var.dismiss();
                        }
                        h3bVar3.dismiss();
                        e S = LaunchActivity.S();
                        if (S instanceof ozc) {
                            ((ozc) S).W0();
                            break;
                        }
                    }
                }
                break;
            case 13:
                de deVar = (de) this.b;
                de deVar2 = (de) this.c;
                idb idbVar = (idb) this.d;
                deVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    deVar2.dismiss();
                    break;
                } else {
                    idbVar.setErrorText(".");
                    bm.D3(-6.0f, idbVar, null);
                    gy0.E.a();
                    bm.H3(idbVar);
                    break;
                }
            case 14:
                de deVar3 = (de) this.b;
                glc glcVar2 = (glc) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                deVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    glcVar2.a(inputPeer);
                    break;
                }
                break;
            case 15:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.b;
                pl5 pl5Var = (pl5) this.c;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.d;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    pl5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 16:
                l61 l61Var = (l61) this.b;
                lr7[] lr7VarArr = (lr7[]) this.c;
                iwb iwbVar = (iwb) this.d;
                String str9 = (String) obj;
                l61Var.setLoading(false);
                if (!c.N(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        lr7VarArr[0].dismiss();
                        break;
                    } else {
                        new m41(lr7VarArr[0].E, iwbVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 17:
                ((c2d) this.b).f0((glc) this.c, (x85) this.d, (h85) obj);
                break;
            case 18:
                i3d i3dVar = (i3d) this.b;
                c cVar = (c) this.c;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str10 = (String) obj;
                if (!i3dVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(i3dVar.f, cVar.y())) {
                        i3dVar.h = false;
                        i3dVar.a0.setLoading(false);
                        m41.b0(i3dVar).f0(TextUtils.isEmpty(str10) ? kh6.M0(2131742603, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        z75 z75Var = new z75(cVar, str10, i3dVar.e, null, new wv0(i3dVar, cVar, user2, str10));
                        cVar.D0(z75Var);
                        i3dVar.n = new k75(z75Var, b3);
                        break;
                    }
                }
                break;
            case 19:
                ((m39) ((View) obj)).x((TLRPC.User) this.b, null, (CharSequence) this.c, (CharSequence) this.d, false, false);
                break;
            default:
                l61 l61Var2 = (l61) this.b;
                lr7 lr7Var = (lr7) this.c;
                iwb iwbVar2 = (iwb) this.d;
                String str11 = (String) obj;
                l61Var2.setLoading(false);
                if (str11 == null) {
                    lr7Var.dismiss();
                    break;
                } else {
                    m41.d0(str11, lr7Var.E, iwbVar2);
                    break;
                }
        }
    }

    public /* synthetic */ cg7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
