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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp7 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jp7(nxc nxcVar, ngc ngcVar, c cVar, l55 l55Var) {
        this.a = (byte) 16;
        this.c = nxcVar;
        this.d = ngcVar;
        this.b = l55Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        m9b m9bVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                np7 np7Var = (np7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (np7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", wv2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = wec.h(np7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                ry2 ry2Var = new ry2();
                                ry2Var.a = split[2];
                                String str3 = split[0];
                                ry2Var.c = str3;
                                ry2Var.d = split[1];
                                List list = (List) hashMap.get(str3);
                                if (list == null) {
                                    String str4 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str4, list);
                                }
                                list.add(ry2Var);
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
                                            String str5 = ((ry2) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = uv6.o("+", str5, str2);
                                            b = 1;
                                        }
                                    }
                                }
                                if (b == 0) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str2.startsWith("0")) {
                                        str2 = str2.substring(1);
                                    }
                                    str2 = uv6.o("+", upperCase, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    np7Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 1:
                lw7.v((TL_stars.TL_starGiftUnique) this.c, xd6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749573 : ((Boolean) this.d).booleanValue() ? 2131749570 : 2131749571, (String) this.b));
                break;
            case 2:
                d98 d98Var = (d98) this.c;
                jgb jgbVar = (jgb) this.d;
                j63 j63Var = (j63) this.b;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                xy3 xy3Var = new xy3(jgbVar.f, d98Var.getContext(), j63Var, arrayList3);
                p98 p98Var = d98Var.z0.G1;
                if (p98Var != null) {
                    ((agb) p98Var).h(xy3Var);
                    break;
                }
                break;
            case 3:
                o98 o98Var = (o98) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                ngc ngcVar = (ngc) obj;
                t98 t98Var = o98Var.x;
                if (!(storyItem instanceof l9b) || (m9bVar = ((l9b) storyItem).a) == null) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    tL_stories_getStoriesByID.peer = ef7.s1(t98Var.s2).j1(storyItem.dialogId);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(t98Var.s2).sendRequest(tL_stories_getStoriesByID, new n85(o98Var, storyItem, ngcVar, (byte) 28));
                    break;
                } else {
                    h98 h98Var = new h98(m9bVar, storyItem2, ngcVar, b);
                    if (m9bVar.F != 0) {
                        ConnectionsManager.getInstance(m9bVar.c).cancelRequest(m9bVar.F, true);
                        m9bVar.F = 0;
                    }
                    m9bVar.C = false;
                    m9bVar.D = false;
                    m9bVar.H(h98Var);
                    break;
                }
                break;
            case 4:
                o98 o98Var2 = (o98) this.c;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.d;
                j63 j63Var2 = (j63) this.b;
                t9b t9bVar = (t9b) obj;
                t98 t98Var2 = o98Var2.x;
                t98Var2.I1.b(t9bVar.a, t98Var2.r1, storyItem3);
                b00.v(xd6.a0(null, null, 2131744380, t9bVar.b), new e31(t98Var2.S0, j63Var2), R.raw.contact_check, 36);
                break;
            case 5:
                zv8 zv8Var = (zv8) this.c;
                HashSet hashSet = (HashSet) this.d;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j = f5a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j == null) {
                        j = f5a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j == null) {
                        String[] strArr = cw8.s;
                        ed4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, j);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    bw8 bw8Var = new bw8(null);
                    zv8Var.e.add(bw8Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    bw8Var.h1 = new aw8(new Runnable[]{new er8(zv8Var, bw8Var, (byte) 20)});
                    bw8Var.d0(mp5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    bw8Var.I();
                    hashMap3.put(num2, bw8Var);
                }
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    Integer num3 = (Integer) arrayList4.get(i2);
                    num3.getClass();
                    zv8Var.d.add((bw8) hashMap3.get(num3));
                }
                zv8Var.g[0] = true;
                zv8Var.a();
                break;
            case 6:
                qx9 qx9Var = (qx9) this.c;
                ef7 ef7Var = (ef7) this.d;
                String str6 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    qx9Var.a(null);
                    break;
                } else {
                    TLObject b2 = ef7Var.b2(l.longValue());
                    if (b2 instanceof TLRPC.User) {
                        qx9Var.a(new rx9(str6, (TLRPC.User) b2));
                        break;
                    } else if (b2 instanceof TLRPC.Chat) {
                        qx9Var.a(new sx9(str6, (TLRPC.Chat) b2));
                        break;
                    }
                }
                break;
            case 7:
                f5a f5aVar = (f5a) this.c;
                String str7 = (String) this.b;
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i3 = f5aVar.W;
                ArrayList t0 = qu6.d0(i3).t0(5);
                HashSet hashSet2 = new HashSet();
                String J3 = hl.J3(str7);
                String concat = " ".concat(J3);
                if (t0 != null) {
                    for (int i4 = 0; i4 < t0.size(); i4++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i4);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String J32 = hl.J3(tL_messages_stickerSet2.set.title);
                            if (J32.startsWith(J3) || J32.contains(concat)) {
                                arrayList5.add(new c5a(J32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = qu6.d0(i3).t0[1];
                if (arrayList6 != null) {
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i5);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String J33 = hl.J3(stickerSetCovered.set.title);
                            if (J33.startsWith(J3) || J33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = qu6.d0(i3).m0(qu6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = m0 != null ? m0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList5.add(new c5a(stickerSetCovered.set.title));
                                    arrayList5.addAll(arrayList);
                                    hashSet2.add(Long.valueOf(stickerSetCovered.set.id));
                                }
                            }
                        }
                    }
                }
                runnable.run();
                break;
            case 8:
                f5a f5aVar2 = (f5a) this.c;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                wl.g(f5aVar2.W).f(arrayList7);
                int size = arrayList7.size();
                while (i < size) {
                    Object obj2 = arrayList7.get(i);
                    i++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 9:
                sya syaVar = (sya) this.c;
                Long l2 = (Long) this.d;
                ty4[] ty4VarArr = (ty4[]) this.b;
                m01 m01Var = (m01) obj;
                m01Var.d();
                syaVar.l1(l2.longValue(), new jp7((Object) syaVar, (Object) m01Var, (Object) ty4VarArr, (byte) 11));
                break;
            case 10:
                sya syaVar2 = (sya) this.c;
                m01 m01Var2 = (m01) this.d;
                ty4 ty4Var = (ty4) this.b;
                String str8 = (String) obj;
                m01Var2.b();
                if (!c.N(str8)) {
                    if (str8 != null) {
                        (ty4Var != null ? new e31(ty4Var.c, syaVar2.J0) : syaVar2.j()).f0(str8, false);
                        break;
                    } else {
                        if (ty4Var != null) {
                            ty4Var.dismiss();
                        }
                        syaVar2.dismiss();
                        e S = LaunchActivity.S();
                        if (S instanceof zuc) {
                            ((zuc) S).V0();
                            break;
                        }
                    }
                }
                break;
            case 11:
                sya syaVar3 = (sya) this.c;
                m01 m01Var3 = (m01) this.d;
                ty4[] ty4VarArr2 = (ty4[]) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                m01Var3.b();
                ty4VarArr2[0].dismiss();
                if (tL_error != null) {
                    hl.d3(new yaa((Object) syaVar3, (Object) tL_error, (byte) 19));
                    break;
                } else {
                    syaVar3.dismiss();
                    break;
                }
            case 12:
                id idVar = (id) this.c;
                id idVar2 = (id) this.d;
                s8b s8bVar = (s8b) this.b;
                idVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    idVar2.dismiss();
                    break;
                } else {
                    s8bVar.setErrorText(".");
                    hl.B3(-6.0f, s8bVar, null);
                    yw0.E.a();
                    hl.F3(s8bVar);
                    break;
                }
            case 13:
                id idVar3 = (id) this.c;
                ngc ngcVar2 = (ngc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                idVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    ngcVar2.a(inputPeer);
                    break;
                }
                break;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ei5 ei5Var = (ei5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    ei5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 15:
                d51 d51Var = (d51) this.c;
                wn7[] wn7VarArr = (wn7[]) this.d;
                trb trbVar = (trb) this.b;
                String str9 = (String) obj;
                d51Var.setLoading(false);
                if (!c.N(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        wn7VarArr[0].dismiss();
                        break;
                    } else {
                        new e31(wn7VarArr[0].F, trbVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 16:
                ((nxc) this.c).e0((ngc) this.d, (l55) this.b, (u45) obj);
                break;
            case 17:
                syc sycVar = (syc) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str10 = (String) obj;
                if (!sycVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(sycVar.f, cVar.y())) {
                        sycVar.h = false;
                        sycVar.a0.setLoading(false);
                        e31.b0(sycVar).f0(TextUtils.isEmpty(str10) ? xd6.M0(2131742662, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        m45 m45Var = new m45(cVar, str10, sycVar.e, null, new nu0(sycVar, cVar, user2, str10));
                        cVar.D0(m45Var);
                        sycVar.n = new qm4(m45Var, (byte) 23);
                        break;
                    }
                }
                break;
            case 18:
                ((qy8) ((View) obj)).z((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                break;
            default:
                d51 d51Var2 = (d51) this.c;
                wn7 wn7Var = (wn7) this.d;
                trb trbVar2 = (trb) this.b;
                String str11 = (String) obj;
                d51Var2.setLoading(false);
                if (str11 == null) {
                    wn7Var.dismiss();
                    break;
                } else {
                    e31.d0(str11, wn7Var.F, trbVar2);
                    break;
                }
        }
    }

    public /* synthetic */ jp7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ jp7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ jp7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
