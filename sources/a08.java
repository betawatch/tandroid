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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a08 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a08(jed jedVar, yvc yvcVar, c cVar, ge5 ge5Var) {
        this.a = (byte) 16;
        this.c = jedVar;
        this.d = yvcVar;
        this.b = ge5Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        inb inbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = 28;
        byte b2 = 1;
        int i = 0;
        switch (this.a) {
            case 0:
                e08 e08Var = (e08) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (e08Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", gz2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = ztc.h(e08Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                c23 c23Var = new c23();
                                c23Var.a = split[2];
                                String str3 = split[0];
                                c23Var.c = str3;
                                c23Var.d = split[1];
                                List list = (List) hashMap.get(str3);
                                if (list == null) {
                                    String str4 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str4, list);
                                }
                                list.add(c23Var);
                            } else {
                                bufferedReader.close();
                                if (f == null || (str = f.phone) == null) {
                                    str = "";
                                }
                                int min = Math.min(4, str.length());
                                while (true) {
                                    if (min >= 1) {
                                        List list2 = (List) hashMap.get(str.substring(0, min));
                                        if (list2 == null || list2.size() <= 0) {
                                            min--;
                                        } else {
                                            String str5 = ((c23) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = ny6.m("+", str5, str2);
                                            i = 1;
                                        }
                                    }
                                }
                                if (i == 0) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str2.startsWith("0")) {
                                        str2 = str2.substring(1);
                                    }
                                    str2 = ny6.m("+", upperCase, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    e08Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 1:
                j88.x((TL_stars.TL_starGiftUnique) this.c, on6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749527 : ((Boolean) this.d).booleanValue() ? 2131749524 : 2131749525, (String) this.b), null);
                break;
            case 2:
                il8 il8Var = (il8) this.c;
                kub kubVar = (kub) this.d;
                y93 y93Var = (y93) this.b;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                h44 h44Var = new h44(kubVar.f, il8Var.getContext(), y93Var, arrayList3);
                tl8 tl8Var = il8Var.C0.u1;
                if (tl8Var != null) {
                    ((bub) tl8Var).h(h44Var);
                    break;
                }
                break;
            case 3:
                sl8 sl8Var = (sl8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                yvc yvcVar = (yvc) obj;
                xl8 xl8Var = sl8Var.x;
                if (!(storyItem instanceof hnb) || (inbVar = ((hnb) storyItem).a) == null) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    tL_stories_getStoriesByID.peer = ep7.s1(xl8Var.g2).j1(storyItem.dialogId);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(xl8Var.g2).sendRequest(tL_stories_getStoriesByID, new nh8(sl8Var, storyItem, yvcVar, b2));
                    break;
                } else {
                    yf8 yf8Var = new yf8((Object) inbVar, (Object) storyItem2, (Object) yvcVar, (byte) 6);
                    if (inbVar.F != 0) {
                        ConnectionsManager.getInstance(inbVar.c).cancelRequest(inbVar.F, true);
                        inbVar.F = 0;
                    }
                    inbVar.C = false;
                    inbVar.D = false;
                    inbVar.H(yf8Var);
                    break;
                }
                break;
            case 4:
                sl8 sl8Var2 = (sl8) this.c;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.d;
                y93 y93Var2 = (y93) this.b;
                pnb pnbVar = (pnb) obj;
                xl8 xl8Var2 = sl8Var2.x;
                xl8Var2.w1.b(pnbVar.a, xl8Var2.f1, storyItem3);
                y40.w(on6.a0(null, null, 2131744255, pnbVar.b), new d51(xl8Var2.G0, y93Var2), R.raw.contact_check, 36);
                break;
            case 5:
                k89 k89Var = (k89) this.c;
                HashSet hashSet = (HashSet) this.d;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document i2 = iia.i(tL_messages_stickerSet, num + "️⃣");
                    if (i2 == null) {
                        i2 = iia.i(tL_messages_stickerSet, num + "⃣");
                    }
                    if (i2 == null) {
                        String[] strArr = n89.s;
                        pj4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, i2);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    m89 m89Var = new m89(null);
                    k89Var.e.add(m89Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    m89Var.k1 = new l89(new Runnable[]{new k39(k89Var, m89Var, (byte) 18)});
                    m89Var.c0(qy5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    m89Var.H();
                    hashMap3.put(num2, m89Var);
                }
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    Integer num3 = (Integer) arrayList4.get(i3);
                    num3.getClass();
                    k89Var.d.add((m89) hashMap3.get(num3));
                }
                k89Var.g[0] = true;
                k89Var.a();
                break;
            case 6:
                paa paaVar = (paa) this.c;
                ep7 ep7Var = (ep7) this.d;
                String str6 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    paaVar.a(null);
                    break;
                } else {
                    TLObject b22 = ep7Var.b2(l.longValue());
                    if (b22 instanceof TLRPC.User) {
                        paaVar.a(new qaa(str6, (TLRPC.User) b22));
                        break;
                    } else if (b22 instanceof TLRPC.Chat) {
                        paaVar.a(new raa(str6, (TLRPC.Chat) b22));
                        break;
                    }
                }
                break;
            case 7:
                iia iiaVar = (iia) this.c;
                String str7 = (String) this.b;
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i4 = iiaVar.c0;
                ArrayList t0 = l47.d0(i4).t0(5);
                HashSet hashSet2 = new HashSet();
                String L3 = cm.L3(str7);
                String concat = " ".concat(L3);
                if (t0 != null) {
                    for (int i5 = 0; i5 < t0.size(); i5++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i5);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String L32 = cm.L3(tL_messages_stickerSet2.set.title);
                            if (L32.startsWith(L3) || L32.contains(concat)) {
                                arrayList5.add(new fia(L32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = l47.d0(i4).w0[1];
                if (arrayList6 != null) {
                    while (i < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String L33 = cm.L3(stickerSetCovered.set.title);
                            if (L33.startsWith(L3) || L33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = l47.d0(i4).m0(l47.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = m0 != null ? m0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList5.add(new fia(stickerSetCovered.set.title));
                                    arrayList5.addAll(arrayList);
                                    hashSet2.add(Long.valueOf(stickerSetCovered.set.id));
                                }
                            }
                        }
                        i++;
                    }
                }
                runnable.run();
                break;
            case 8:
                iia iiaVar2 = (iia) this.c;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                rm.g(iiaVar2.c0).f(arrayList7);
                int size = arrayList7.size();
                while (i < size) {
                    Object obj2 = arrayList7.get(i);
                    i++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 9:
                pcb pcbVar = (pcb) this.c;
                Long l2 = (Long) this.d;
                y65[] y65VarArr = (y65[]) this.b;
                k21 k21Var = (k21) obj;
                k21Var.d();
                pcbVar.h1(l2.longValue(), new a08((Object) pcbVar, (Object) k21Var, (Object) y65VarArr, (byte) 10));
                break;
            case 10:
                pcb pcbVar2 = (pcb) this.c;
                k21 k21Var2 = (k21) this.d;
                y65[] y65VarArr2 = (y65[]) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                k21Var2.b();
                y65VarArr2[0].dismiss();
                if (tL_error != null) {
                    cm.f3(new gka(pcbVar2, tL_error, b));
                    break;
                } else {
                    pcbVar2.dismiss();
                    break;
                }
            case 11:
                pcb pcbVar3 = (pcb) this.c;
                k21 k21Var3 = (k21) this.d;
                y65 y65Var = (y65) this.b;
                String str8 = (String) obj;
                k21Var3.b();
                if (!c.N(str8)) {
                    if (str8 != null) {
                        (y65Var != null ? new d51(y65Var.c, pcbVar3.K0) : pcbVar3.j()).f0(str8, false);
                        break;
                    } else {
                        if (y65Var != null) {
                            y65Var.dismiss();
                        }
                        pcbVar3.dismiss();
                        e S = LaunchActivity.S();
                        if (S instanceof vbd) {
                            ((vbd) S).e1();
                            break;
                        }
                    }
                }
                break;
            case 12:
                ee eeVar = (ee) this.c;
                ee eeVar2 = (ee) this.d;
                omb ombVar = (omb) this.b;
                eeVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    eeVar2.dismiss();
                    break;
                } else {
                    ombVar.setErrorText(".");
                    cm.D3(-6.0f, ombVar, null);
                    uy0.H.a();
                    cm.H3(ombVar);
                    break;
                }
            case 13:
                ee eeVar3 = (ee) this.c;
                yvc yvcVar2 = (yvc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                eeVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    yvcVar2.a(inputPeer);
                    break;
                }
                break;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                gr5 gr5Var = (gr5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    gr5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 15:
                f71 f71Var = (f71) this.c;
                dy7[] dy7VarArr = (dy7[]) this.d;
                f6c f6cVar = (f6c) this.b;
                String str9 = (String) obj;
                f71Var.setLoading(false);
                if (!c.N(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        dy7VarArr[0].dismiss();
                        break;
                    } else {
                        new d51(dy7VarArr[0].H, f6cVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 16:
                ((jed) this.c).m0((yvc) this.d, (ge5) this.b, (pd5) obj);
                break;
            case 17:
                nfd nfdVar = (nfd) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str10 = (String) obj;
                if (!nfdVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(nfdVar.f, cVar.y())) {
                        nfdVar.h = false;
                        nfdVar.d0.setLoading(false);
                        d51.b0(nfdVar).f0(TextUtils.isEmpty(str10) ? on6.M0(2131742534, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        hd5 hd5Var = new hd5(cVar, str10, nfdVar.e, null, new kw0(nfdVar, cVar, user2, str10));
                        cVar.E0(hd5Var);
                        nfdVar.n = new cp4(hd5Var, b);
                        break;
                    }
                }
                break;
            case 18:
                ((cb9) ((View) obj)).x((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                break;
            default:
                f71 f71Var2 = (f71) this.c;
                dy7 dy7Var = (dy7) this.d;
                f6c f6cVar2 = (f6c) this.b;
                String str11 = (String) obj;
                f71Var2.setLoading(false);
                if (str11 == null) {
                    dy7Var.dismiss();
                    break;
                } else {
                    d51.d0(str11, dy7Var.H, f6cVar2);
                    break;
                }
        }
    }

    public /* synthetic */ a08(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ a08(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ a08(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
