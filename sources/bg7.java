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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg7 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bg7(sqf sqfVar, d8f d8fVar, c cVar, db5 db5Var) {
        this.a = (byte) 20;
        this.b = sqfVar;
        this.c = d8fVar;
        this.d = db5Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        qdb qdbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = 5;
        byte b2 = 1;
        int i = 0;
        switch (this.a) {
            case 0:
                boolean[] zArr = (boolean[]) this.b;
                oqb[] oqbVarArr = (oqb[]) this.c;
                ve7 ve7Var = (ve7) this.d;
                rzc rzcVar = (rzc) obj;
                if (!zArr[0]) {
                    if (rzcVar != null) {
                        oqbVarArr[0] = rzcVar.bot_info;
                    }
                    nm.h3(ve7Var);
                    break;
                }
                break;
            case 1:
                gu7 gu7Var = (gu7) this.b;
                qzc qzcVar = (qzc) this.c;
                String str2 = (String) this.d;
                Boolean bool = (Boolean) obj;
                if (gu7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (qzcVar != null) {
                        intent2.putExtra("name", hx2.m(0, qzcVar.first_name, qzcVar.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        qzc f = b6f.h(gu7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                b03 b03Var = new b03();
                                b03Var.a = split[2];
                                String str3 = split[0];
                                b03Var.c = str3;
                                b03Var.d = split[1];
                                List list = (List) hashMap.get(str3);
                                if (list == null) {
                                    String str4 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str4, list);
                                }
                                list.add(b03Var);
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
                                            String str5 = ((b03) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = ss6.o("+", str5, str2);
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
                                    str2 = ss6.o("+", upperCase, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    gu7Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 2:
                d28.x((TL_stars.TL_starGiftUnique) this.b, ki6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749484 : ((Boolean) this.c).booleanValue() ? 2131749481 : 2131749482, (String) this.d), null);
                break;
            case 3:
                me8 me8Var = (me8) this.b;
                qkb qkbVar = (qkb) this.c;
                x73 x73Var = (x73) this.d;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((x7c) obj);
                e24 e24Var = new e24(qkbVar.f, me8Var.getContext(), x73Var, arrayList3);
                xe8 xe8Var = me8Var.C0.u1;
                if (xe8Var != null) {
                    ((hkb) xe8Var).h(e24Var);
                    break;
                }
                break;
            case 4:
                we8 we8Var = (we8) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                d8f d8fVar = (d8f) obj;
                bf8 bf8Var = we8Var.x;
                if (!(storyItem instanceof odb) || (qdbVar = ((odb) storyItem).a) == null) {
                    nae naeVar = new nae();
                    naeVar.peer = gj7.w1(bf8Var.g2).n1(storyItem.dialogId);
                    naeVar.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(bf8Var.g2).sendRequest(naeVar, new me5(we8Var, storyItem, d8fVar, (byte) 28));
                    break;
                } else {
                    o28 o28Var = new o28((Object) qdbVar, (Object) storyItem2, (Object) d8fVar, (byte) 10);
                    if (qdbVar.F != 0) {
                        ConnectionsManager.getInstance(qdbVar.c).cancelRequest(qdbVar.F, true);
                        qdbVar.F = 0;
                    }
                    qdbVar.C = false;
                    qdbVar.D = false;
                    qdbVar.H(o28Var);
                    break;
                }
                break;
            case 5:
                we8 we8Var2 = (we8) this.b;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.c;
                x73 x73Var2 = (x73) this.d;
                xdb xdbVar = (xdb) obj;
                bf8 bf8Var2 = we8Var2.x;
                bf8Var2.w1.b(xdbVar.a, bf8Var2.f1, storyItem3);
                h50.w(ki6.a0(null, null, 2131744184, xdbVar.b), new u41(bf8Var2.G0, x73Var2), R.raw.contact_check, 36);
                break;
            case 6:
                x09 x09Var = (x09) this.b;
                HashSet hashSet = (HashSet) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document i2 = v9a.i(tL_messages_stickerSet, num + "️⃣");
                    if (i2 == null) {
                        i2 = v9a.i(tL_messages_stickerSet, num + "⃣");
                    }
                    if (i2 == null) {
                        String[] strArr = a19.s;
                        tg4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, i2);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    z09 z09Var = new z09(null);
                    x09Var.e.add(z09Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    z09Var.k1 = new y09(new Runnable[]{new fw8(x09Var, z09Var, (byte) 19)});
                    z09Var.b0(yt5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    z09Var.H();
                    hashMap3.put(num2, z09Var);
                }
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    Integer num3 = (Integer) arrayList4.get(i3);
                    num3.getClass();
                    x09Var.d.add((z09) hashMap3.get(num3));
                }
                x09Var.g[0] = true;
                x09Var.a();
                break;
            case 7:
                f2a f2aVar = (f2a) this.b;
                gj7 gj7Var = (gj7) this.c;
                String str6 = (String) this.d;
                Long l = (Long) obj;
                if (l == null) {
                    f2aVar.a(null);
                    break;
                } else {
                    TLObject f2 = gj7Var.f2(l.longValue());
                    if (f2 instanceof qzc) {
                        f2aVar.a(new g2a(str6, (qzc) f2, (byte) 0));
                        break;
                    } else if (f2 instanceof tub) {
                        f2aVar.a(new g2a(str6, (tub) f2, (byte) 1));
                        break;
                    }
                }
                break;
            case 8:
                v9a v9aVar = (v9a) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i4 = v9aVar.c0;
                ArrayList u0 = sy6.e0(i4).u0(5);
                HashSet hashSet2 = new HashSet();
                String N3 = nm.N3(str7);
                String concat = " ".concat(N3);
                if (u0 != null) {
                    for (int i5 = 0; i5 < u0.size(); i5++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i5);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String N32 = nm.N3(tL_messages_stickerSet2.set.title);
                            if (N32.startsWith(N3) || N32.contains(concat)) {
                                arrayList5.add(new s9a(N32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = sy6.e0(i4).w0[1];
                if (arrayList6 != null) {
                    while (i < arrayList6.size()) {
                        rrc rrcVar = (rrc) arrayList6.get(i);
                        if (rrcVar != null && (stickerSet = rrcVar.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String N33 = nm.N3(rrcVar.set.title);
                            if (N33.startsWith(N3) || N33.contains(concat)) {
                                if (rrcVar instanceof vrc) {
                                    TLRPC.TL_messages_stickerSet n0 = sy6.e0(i4).n0(sy6.c0(rrcVar.set), Integer.valueOf(rrcVar.set.hash), true, false, null);
                                    arrayList = n0 != null ? n0.documents : null;
                                } else {
                                    arrayList = rrcVar instanceof trc ? ((trc) rrcVar).documents : rrcVar.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList5.add(new s9a(rrcVar.set.title));
                                    arrayList5.addAll(arrayList);
                                    hashSet2.add(Long.valueOf(rrcVar.set.id));
                                }
                            }
                        }
                        i++;
                    }
                }
                runnable.run();
                break;
            case 9:
                v9a v9aVar2 = (v9a) this.b;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                cn.g(v9aVar2.c0).f(arrayList7);
                int size = arrayList7.size();
                while (i < size) {
                    Object obj2 = arrayList7.get(i);
                    i++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 10:
                c3b c3bVar = (c3b) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                jl9 jl9Var = (jl9) this.d;
                Boolean bool2 = (Boolean) obj;
                if (bool2.booleanValue()) {
                    c3bVar.W2.add(starGift.slug);
                }
                jl9Var.a(bool2);
                break;
            case 11:
                boolean[] zArr2 = (boolean[]) this.b;
                bw0 bw0Var = (bw0) this.c;
                int[] iArr = (int[]) this.d;
                Boolean bool3 = (Boolean) obj;
                if (!zArr2[0]) {
                    if (bool3.booleanValue()) {
                        int i6 = iArr[0] - 1;
                        iArr[0] = i6;
                        if (i6 == 0) {
                            bw0Var.a(Boolean.TRUE);
                            break;
                        }
                    } else {
                        zArr2[0] = true;
                        bw0Var.a(Boolean.FALSE);
                        break;
                    }
                }
                break;
            case 12:
                c3b c3bVar2 = (c3b) this.b;
                Long l2 = (Long) this.c;
                z35[] z35VarArr = (z35[]) this.d;
                d21 d21Var = (d21) obj;
                d21Var.d();
                c3bVar2.j1(l2.longValue(), new bg7((Object) c3bVar2, (Object) d21Var, (Object) z35VarArr, (byte) 15));
                break;
            case 13:
                c3b c3bVar3 = (c3b) this.b;
                d21 d21Var2 = (d21) this.c;
                z35 z35Var = (z35) this.d;
                String str8 = (String) obj;
                d21Var2.b();
                if (!c.P(str8)) {
                    if (str8 != null) {
                        (z35Var != null ? new u41(z35Var.c, c3bVar3.K0) : c3bVar3.i()).f0(str8, false);
                        break;
                    } else {
                        if (z35Var != null) {
                            z35Var.dismiss();
                        }
                        c3bVar3.dismiss();
                        e T = LaunchActivity.T();
                        if (T instanceof cof) {
                            ((cof) T).h1();
                            break;
                        }
                    }
                }
                break;
            case 14:
                c3b c3bVar4 = (c3b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                bg7 bg7Var = (bg7) this.d;
                Boolean bool4 = (Boolean) obj;
                if (bool4.booleanValue()) {
                    c3bVar4.V2.add(tL_starGiftUnique.slug);
                }
                bg7Var.a(bool4);
                break;
            case 15:
                c3b c3bVar5 = (c3b) this.b;
                d21 d21Var3 = (d21) this.c;
                z35[] z35VarArr2 = (z35[]) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                d21Var3.b();
                z35VarArr2[0].dismiss();
                if (tL_error != null) {
                    nm.h3(new r0b(c3bVar5, tL_error, b2));
                    break;
                } else {
                    c3bVar5.dismiss();
                    break;
                }
            case 16:
                ze zeVar = (ze) this.b;
                ze zeVar2 = (ze) this.c;
                vcb vcbVar = (vcb) this.d;
                zeVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    zeVar2.dismiss();
                    break;
                } else {
                    vcbVar.setErrorText(".");
                    nm.F3(-6.0f, vcbVar, null);
                    oy0.H.a();
                    nm.J3(vcbVar);
                    break;
                }
            case 17:
                ze zeVar3 = (ze) this.b;
                d8f d8fVar2 = (d8f) this.c;
                p5c p5cVar = (p5c) this.d;
                zeVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    d8fVar2.a(p5cVar);
                    break;
                }
                break;
            case 18:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.b;
                pm5 pm5Var = (pm5) this.c;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.d;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    pm5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 19:
                v61 v61Var = (v61) this.b;
                fs7[] fs7VarArr = (fs7[]) this.c;
                wie wieVar = (wie) this.d;
                String str9 = (String) obj;
                v61Var.setLoading(false);
                if (!c.P(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        fs7VarArr[0].dismiss();
                        break;
                    } else {
                        new u41(fs7VarArr[0].H, wieVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 20:
                ((sqf) this.b).n0((d8f) this.c, (db5) this.d, (oa5) obj);
                break;
            case 21:
                ((t39) ((View) obj)).w((qzc) this.b, null, (CharSequence) this.c, (CharSequence) this.d, false, false);
                break;
            case 22:
                wrf wrfVar = (wrf) this.b;
                c cVar = (c) this.c;
                qzc qzcVar2 = (qzc) this.d;
                String str10 = (String) obj;
                if (!wrfVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(wrfVar.f, cVar.A())) {
                        wrfVar.h = false;
                        wrfVar.d0.setLoading(false);
                        u41.b0(wrfVar).f0(TextUtils.isEmpty(str10) ? ki6.M0(2131742461, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        ga5 ga5Var = new ga5(cVar, str10, wrfVar.e, null, new ew0(wrfVar, cVar, qzcVar2, str10));
                        cVar.H0(ga5Var);
                        wrfVar.n = new r45(ga5Var, b);
                        break;
                    }
                }
                break;
            default:
                v61 v61Var2 = (v61) this.b;
                fs7 fs7Var = (fs7) this.c;
                wie wieVar2 = (wie) this.d;
                String str11 = (String) obj;
                v61Var2.setLoading(false);
                if (str11 == null) {
                    fs7Var.dismiss();
                    break;
                } else {
                    u41.d0(str11, fs7Var.H, wieVar2);
                    break;
                }
        }
    }

    public /* synthetic */ bg7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
