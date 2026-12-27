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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mn7 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mn7(f0f f0fVar, qhe qheVar, c cVar, hf5 hf5Var) {
        this.a = (byte) 20;
        this.b = f0fVar;
        this.c = qheVar;
        this.d = hf5Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        zob zobVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = 5;
        byte b2 = 1;
        int i = 0;
        switch (this.a) {
            case 0:
                boolean[] zArr = (boolean[]) this.b;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                lm7 lm7Var = (lm7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!zArr[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    an.h3(lm7Var);
                    break;
                }
                break;
            case 1:
                m18 m18Var = (m18) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str2 = (String) this.d;
                Boolean bool = (Boolean) obj;
                if (m18Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", b03.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = mfe.h(m18Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                w23 w23Var = new w23();
                                w23Var.a = split[2];
                                String str3 = split[0];
                                w23Var.c = str3;
                                w23Var.d = split[1];
                                List list = (List) hashMap.get(str3);
                                if (list == null) {
                                    String str4 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str4, list);
                                }
                                list.add(w23Var);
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
                                            String str5 = ((w23) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = qz6.n("+", str5, str2);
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
                                    str2 = qz6.n("+", upperCase, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    m18Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 2:
                u98.x((TL_stars.TL_starGiftUnique) this.b, qo6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749484 : ((Boolean) this.c).booleanValue() ? 2131749481 : 2131749482, (String) this.d), null);
                break;
            case 3:
                qm8 qm8Var = (qm8) this.b;
                ewb ewbVar = (ewb) this.c;
                ua3 ua3Var = (ua3) this.d;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                i54 i54Var = new i54(ewbVar.f, qm8Var.getContext(), ua3Var, arrayList3);
                bn8 bn8Var = qm8Var.C0.u1;
                if (bn8Var != null) {
                    ((vvb) bn8Var).h(i54Var);
                    break;
                }
                break;
            case 4:
                an8 an8Var = (an8) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                qhe qheVar = (qhe) obj;
                fn8 fn8Var = an8Var.x;
                if (!(storyItem instanceof xob) || (zobVar = ((xob) storyItem).a) == null) {
                    qid qidVar = new qid();
                    qidVar.peer = kq7.w1(fn8Var.g2).n1(storyItem.dialogId);
                    qidVar.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(fn8Var.g2).sendRequest(qidVar, new ui8(an8Var, storyItem, qheVar, b2));
                    break;
                } else {
                    m98 m98Var = new m98((Object) zobVar, (Object) storyItem2, (Object) qheVar, (byte) 11);
                    if (zobVar.F != 0) {
                        ConnectionsManager.getInstance(zobVar.c).cancelRequest(zobVar.F, true);
                        zobVar.F = 0;
                    }
                    zobVar.C = false;
                    zobVar.D = false;
                    zobVar.H(m98Var);
                    break;
                }
                break;
            case 5:
                an8 an8Var2 = (an8) this.b;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.c;
                ua3 ua3Var2 = (ua3) this.d;
                gpb gpbVar = (gpb) obj;
                fn8 fn8Var2 = an8Var2.x;
                fn8Var2.w1.b(gpbVar.a, fn8Var2.f1, storyItem3);
                w50.w(qo6.a0(null, null, 2131744184, gpbVar.b), new x51(fn8Var2.G0, ua3Var2), R.raw.contact_check, 36);
                break;
            case 6:
                r99 r99Var = (r99) this.b;
                HashSet hashSet = (HashSet) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document i2 = pja.i(tL_messages_stickerSet, num + "️⃣");
                    if (i2 == null) {
                        i2 = pja.i(tL_messages_stickerSet, num + "⃣");
                    }
                    if (i2 == null) {
                        String[] strArr = u99.s;
                        mk4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, i2);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    t99 t99Var = new t99(null);
                    r99Var.e.add(t99Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    t99Var.k1 = new s99(new Runnable[]{new g49(r99Var, t99Var, (byte) 22)});
                    t99Var.c0(oz5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    t99Var.H();
                    hashMap3.put(num2, t99Var);
                }
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    Integer num3 = (Integer) arrayList4.get(i3);
                    num3.getClass();
                    r99Var.d.add((t99) hashMap3.get(num3));
                }
                r99Var.g[0] = true;
                r99Var.a();
                break;
            case 7:
                vba vbaVar = (vba) this.b;
                kq7 kq7Var = (kq7) this.c;
                String str6 = (String) this.d;
                Long l = (Long) obj;
                if (l == null) {
                    vbaVar.a(null);
                    break;
                } else {
                    TLObject f2 = kq7Var.f2(l.longValue());
                    if (f2 instanceof TLRPC.User) {
                        vbaVar.a(new wba(str6, (TLRPC.User) f2));
                        break;
                    } else if (f2 instanceof TLRPC.Chat) {
                        vbaVar.a(new xba(str6, (TLRPC.Chat) f2));
                        break;
                    }
                }
                break;
            case 8:
                pja pjaVar = (pja) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i4 = pjaVar.c0;
                ArrayList u0 = q57.e0(i4).u0(5);
                HashSet hashSet2 = new HashSet();
                String N3 = an.N3(str7);
                String concat = " ".concat(N3);
                if (u0 != null) {
                    for (int i5 = 0; i5 < u0.size(); i5++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i5);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String N32 = an.N3(tL_messages_stickerSet2.set.title);
                            if (N32.startsWith(N3) || N32.contains(concat)) {
                                arrayList5.add(new mja(N32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = q57.e0(i4).w0[1];
                if (arrayList6 != null) {
                    while (i < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String N33 = an.N3(stickerSetCovered.set.title);
                            if (N33.startsWith(N3) || N33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet n0 = q57.e0(i4).n0(q57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = n0 != null ? n0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList5.add(new mja(stickerSetCovered.set.title));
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
            case 9:
                pja pjaVar2 = (pja) this.b;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                pn.g(pjaVar2.c0).f(arrayList7);
                int size = arrayList7.size();
                while (i < size) {
                    Object obj2 = arrayList7.get(i);
                    i++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 10:
                geb gebVar = (geb) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                pu9 pu9Var = (pu9) this.d;
                Boolean bool2 = (Boolean) obj;
                if (bool2.booleanValue()) {
                    gebVar.W2.add(starGift.slug);
                }
                pu9Var.a(bool2);
                break;
            case 11:
                boolean[] zArr2 = (boolean[]) this.b;
                bx0 bx0Var = (bx0) this.c;
                int[] iArr = (int[]) this.d;
                Boolean bool3 = (Boolean) obj;
                if (!zArr2[0]) {
                    if (bool3.booleanValue()) {
                        int i6 = iArr[0] - 1;
                        iArr[0] = i6;
                        if (i6 == 0) {
                            bx0Var.a(Boolean.TRUE);
                            break;
                        }
                    } else {
                        zArr2[0] = true;
                        bx0Var.a(Boolean.FALSE);
                        break;
                    }
                }
                break;
            case 12:
                geb gebVar2 = (geb) this.b;
                Long l2 = (Long) this.c;
                b85[] b85VarArr = (b85[]) this.d;
                f31 f31Var = (f31) obj;
                f31Var.d();
                gebVar2.j1(l2.longValue(), new mn7((Object) gebVar2, (Object) f31Var, (Object) b85VarArr, (byte) 15));
                break;
            case 13:
                geb gebVar3 = (geb) this.b;
                f31 f31Var2 = (f31) this.c;
                b85 b85Var = (b85) this.d;
                String str8 = (String) obj;
                f31Var2.b();
                if (!c.P(str8)) {
                    if (str8 != null) {
                        (b85Var != null ? new x51(b85Var.c, gebVar3.K0) : gebVar3.j()).f0(str8, false);
                        break;
                    } else {
                        if (b85Var != null) {
                            b85Var.dismiss();
                        }
                        gebVar3.dismiss();
                        e T = LaunchActivity.T();
                        if (T instanceof pxe) {
                            ((pxe) T).h1();
                            break;
                        }
                    }
                }
                break;
            case 14:
                geb gebVar4 = (geb) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                mn7 mn7Var = (mn7) this.d;
                Boolean bool4 = (Boolean) obj;
                if (bool4.booleanValue()) {
                    gebVar4.V2.add(tL_starGiftUnique.slug);
                }
                mn7Var.a(bool4);
                break;
            case 15:
                geb gebVar5 = (geb) this.b;
                f31 f31Var3 = (f31) this.c;
                b85[] b85VarArr2 = (b85[]) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                f31Var3.b();
                b85VarArr2[0].dismiss();
                if (tL_error != null) {
                    an.h3(new jbb(gebVar5, tL_error, b));
                    break;
                } else {
                    gebVar5.dismiss();
                    break;
                }
            case 16:
                df dfVar = (df) this.b;
                df dfVar2 = (df) this.c;
                eob eobVar = (eob) this.d;
                dfVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    dfVar2.dismiss();
                    break;
                } else {
                    eobVar.setErrorText(".");
                    an.F3(-6.0f, eobVar, null);
                    oz0.H.a();
                    an.J3(eobVar);
                    break;
                }
            case 17:
                df dfVar3 = (df) this.b;
                qhe qheVar2 = (qhe) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                dfVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    qheVar2.a(inputPeer);
                    break;
                }
                break;
            case 18:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.b;
                es5 es5Var = (es5) this.c;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.d;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    es5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 19:
                z71 z71Var = (z71) this.b;
                lz7[] lz7VarArr = (lz7[]) this.c;
                krd krdVar = (krd) this.d;
                String str9 = (String) obj;
                z71Var.setLoading(false);
                if (!c.P(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        lz7VarArr[0].dismiss();
                        break;
                    } else {
                        new x51(lz7VarArr[0].H, krdVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 20:
                ((f0f) this.b).n0((qhe) this.c, (hf5) this.d, (re5) obj);
                break;
            case 21:
                k1f k1fVar = (k1f) this.b;
                c cVar = (c) this.c;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str10 = (String) obj;
                if (!k1fVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(k1fVar.f, cVar.A())) {
                        k1fVar.h = false;
                        k1fVar.d0.setLoading(false);
                        x51.b0(k1fVar).f0(TextUtils.isEmpty(str10) ? qo6.M0(2131742461, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        je5 je5Var = new je5(cVar, str10, k1fVar.e, null, new ex0(k1fVar, cVar, user2, str10));
                        cVar.H0(je5Var);
                        k1fVar.n = new lb5(je5Var, (byte) 3);
                        break;
                    }
                }
                break;
            case 22:
                ((pc9) ((View) obj)).t((TLRPC.User) this.b, null, (CharSequence) this.c, (CharSequence) this.d, false, false);
                break;
            default:
                z71 z71Var2 = (z71) this.b;
                lz7 lz7Var = (lz7) this.c;
                krd krdVar2 = (krd) this.d;
                String str11 = (String) obj;
                z71Var2.setLoading(false);
                if (str11 == null) {
                    lz7Var.dismiss();
                    break;
                } else {
                    x51.d0(str11, lz7Var.H, krdVar2);
                    break;
                }
        }
    }

    public /* synthetic */ mn7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
