// default package

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gj7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01e8 A[Catch: Exception -> 0x05c1, TryCatch #8 {Exception -> 0x05c1, blocks: (B:77:0x017a, B:81:0x0188, B:91:0x0196, B:93:0x01b1, B:97:0x01cd, B:98:0x01c4, B:101:0x01dd, B:102:0x01e4, B:104:0x01e8, B:106:0x01f2, B:108:0x0200, B:111:0x0203, B:113:0x020f, B:115:0x0220, B:116:0x0232, B:118:0x023c, B:120:0x0248, B:122:0x025c, B:124:0x0272, B:126:0x0278, B:129:0x0280, B:131:0x0225, B:133:0x022b, B:134:0x022d, B:138:0x028f, B:139:0x0297, B:141:0x029d, B:147:0x02c3, B:148:0x02c8, B:150:0x02ce, B:152:0x02d5, B:153:0x02de, B:155:0x02e4, B:157:0x02ee, B:158:0x02f5, B:164:0x030b, B:166:0x0319, B:172:0x0322, B:176:0x0325, B:175:0x0329, B:180:0x02d1, B:181:0x02c6, B:183:0x032c, B:185:0x0332, B:187:0x033e, B:189:0x0343, B:205:0x0382, B:215:0x03a9, B:218:0x03c3, B:285:0x04c8), top: B:76:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0203 A[EDGE_INSN: B:110:0x0203->B:111:0x0203 BREAK  A[LOOP:4: B:102:0x01e4->B:108:0x0200], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x020f A[Catch: Exception -> 0x05c1, TryCatch #8 {Exception -> 0x05c1, blocks: (B:77:0x017a, B:81:0x0188, B:91:0x0196, B:93:0x01b1, B:97:0x01cd, B:98:0x01c4, B:101:0x01dd, B:102:0x01e4, B:104:0x01e8, B:106:0x01f2, B:108:0x0200, B:111:0x0203, B:113:0x020f, B:115:0x0220, B:116:0x0232, B:118:0x023c, B:120:0x0248, B:122:0x025c, B:124:0x0272, B:126:0x0278, B:129:0x0280, B:131:0x0225, B:133:0x022b, B:134:0x022d, B:138:0x028f, B:139:0x0297, B:141:0x029d, B:147:0x02c3, B:148:0x02c8, B:150:0x02ce, B:152:0x02d5, B:153:0x02de, B:155:0x02e4, B:157:0x02ee, B:158:0x02f5, B:164:0x030b, B:166:0x0319, B:172:0x0322, B:176:0x0325, B:175:0x0329, B:180:0x02d1, B:181:0x02c6, B:183:0x032c, B:185:0x0332, B:187:0x033e, B:189:0x0343, B:205:0x0382, B:215:0x03a9, B:218:0x03c3, B:285:0x04c8), top: B:76:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x028f A[Catch: Exception -> 0x05c1, TryCatch #8 {Exception -> 0x05c1, blocks: (B:77:0x017a, B:81:0x0188, B:91:0x0196, B:93:0x01b1, B:97:0x01cd, B:98:0x01c4, B:101:0x01dd, B:102:0x01e4, B:104:0x01e8, B:106:0x01f2, B:108:0x0200, B:111:0x0203, B:113:0x020f, B:115:0x0220, B:116:0x0232, B:118:0x023c, B:120:0x0248, B:122:0x025c, B:124:0x0272, B:126:0x0278, B:129:0x0280, B:131:0x0225, B:133:0x022b, B:134:0x022d, B:138:0x028f, B:139:0x0297, B:141:0x029d, B:147:0x02c3, B:148:0x02c8, B:150:0x02ce, B:152:0x02d5, B:153:0x02de, B:155:0x02e4, B:157:0x02ee, B:158:0x02f5, B:164:0x030b, B:166:0x0319, B:172:0x0322, B:176:0x0325, B:175:0x0329, B:180:0x02d1, B:181:0x02c6, B:183:0x032c, B:185:0x0332, B:187:0x033e, B:189:0x0343, B:205:0x0382, B:215:0x03a9, B:218:0x03c3, B:285:0x04c8), top: B:76:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0332 A[Catch: Exception -> 0x05c1, TryCatch #8 {Exception -> 0x05c1, blocks: (B:77:0x017a, B:81:0x0188, B:91:0x0196, B:93:0x01b1, B:97:0x01cd, B:98:0x01c4, B:101:0x01dd, B:102:0x01e4, B:104:0x01e8, B:106:0x01f2, B:108:0x0200, B:111:0x0203, B:113:0x020f, B:115:0x0220, B:116:0x0232, B:118:0x023c, B:120:0x0248, B:122:0x025c, B:124:0x0272, B:126:0x0278, B:129:0x0280, B:131:0x0225, B:133:0x022b, B:134:0x022d, B:138:0x028f, B:139:0x0297, B:141:0x029d, B:147:0x02c3, B:148:0x02c8, B:150:0x02ce, B:152:0x02d5, B:153:0x02de, B:155:0x02e4, B:157:0x02ee, B:158:0x02f5, B:164:0x030b, B:166:0x0319, B:172:0x0322, B:176:0x0325, B:175:0x0329, B:180:0x02d1, B:181:0x02c6, B:183:0x032c, B:185:0x0332, B:187:0x033e, B:189:0x0343, B:205:0x0382, B:215:0x03a9, B:218:0x03c3, B:285:0x04c8), top: B:76:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x033e A[Catch: Exception -> 0x05c1, TryCatch #8 {Exception -> 0x05c1, blocks: (B:77:0x017a, B:81:0x0188, B:91:0x0196, B:93:0x01b1, B:97:0x01cd, B:98:0x01c4, B:101:0x01dd, B:102:0x01e4, B:104:0x01e8, B:106:0x01f2, B:108:0x0200, B:111:0x0203, B:113:0x020f, B:115:0x0220, B:116:0x0232, B:118:0x023c, B:120:0x0248, B:122:0x025c, B:124:0x0272, B:126:0x0278, B:129:0x0280, B:131:0x0225, B:133:0x022b, B:134:0x022d, B:138:0x028f, B:139:0x0297, B:141:0x029d, B:147:0x02c3, B:148:0x02c8, B:150:0x02ce, B:152:0x02d5, B:153:0x02de, B:155:0x02e4, B:157:0x02ee, B:158:0x02f5, B:164:0x030b, B:166:0x0319, B:172:0x0322, B:176:0x0325, B:175:0x0329, B:180:0x02d1, B:181:0x02c6, B:183:0x032c, B:185:0x0332, B:187:0x033e, B:189:0x0343, B:205:0x0382, B:215:0x03a9, B:218:0x03c3, B:285:0x04c8), top: B:76:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0343 A[Catch: Exception -> 0x05c1, TRY_LEAVE, TryCatch #8 {Exception -> 0x05c1, blocks: (B:77:0x017a, B:81:0x0188, B:91:0x0196, B:93:0x01b1, B:97:0x01cd, B:98:0x01c4, B:101:0x01dd, B:102:0x01e4, B:104:0x01e8, B:106:0x01f2, B:108:0x0200, B:111:0x0203, B:113:0x020f, B:115:0x0220, B:116:0x0232, B:118:0x023c, B:120:0x0248, B:122:0x025c, B:124:0x0272, B:126:0x0278, B:129:0x0280, B:131:0x0225, B:133:0x022b, B:134:0x022d, B:138:0x028f, B:139:0x0297, B:141:0x029d, B:147:0x02c3, B:148:0x02c8, B:150:0x02ce, B:152:0x02d5, B:153:0x02de, B:155:0x02e4, B:157:0x02ee, B:158:0x02f5, B:164:0x030b, B:166:0x0319, B:172:0x0322, B:176:0x0325, B:175:0x0329, B:180:0x02d1, B:181:0x02c6, B:183:0x032c, B:185:0x0332, B:187:0x033e, B:189:0x0343, B:205:0x0382, B:215:0x03a9, B:218:0x03c3, B:285:0x04c8), top: B:76:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x034f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        boolean z;
        am7 am7Var;
        boolean z2;
        am7 am7Var2;
        TLRPC.TL_messages_dialogs J0;
        int i;
        int i2;
        SparseArray sparseArray;
        Runnable runnable;
        boolean z3;
        HashMap hashMap;
        HashMap hashMap2;
        ArrayList arrayList;
        HashMap hashMap3;
        int i3;
        int i4;
        HashMap hashMap4;
        TLRPC.DialogFilter dialogFilter;
        HashMap hashMap5;
        ArrayList arrayList2;
        Long valueOf;
        boolean z4;
        boolean z5;
        ArrayList arrayList3;
        HashMap hashMap6;
        LinkedHashMap linkedHashMap;
        int size;
        int i5;
        LongSparseIntArray longSparseIntArray;
        int size2;
        int i6;
        LinkedHashMap linkedHashMap2;
        boolean z6;
        boolean z7;
        int i7;
        int i8;
        Long valueOf2;
        ArrayList arrayList4;
        am7 am7Var3 = (am7) this.c;
        ArrayList arrayList5 = (ArrayList) this.b;
        Runnable runnable2 = (Runnable) this.d;
        try {
            SparseArray sparseArray2 = new SparseArray();
            int size3 = am7Var3.I.size();
            for (int i9 = 0; i9 < size3; i9++) {
                ri7 ri7Var = (ri7) am7Var3.I.get(i9);
                sparseArray2.put(ri7Var.a, ri7Var);
            }
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            HashMap hashMap7 = new HashMap();
            ArrayList arrayList8 = new ArrayList();
            HashMap hashMap8 = new HashMap();
            ArrayList arrayList9 = new ArrayList();
            final HashMap hashMap9 = new HashMap();
            final ArrayList arrayList10 = new ArrayList();
            HashMap hashMap10 = new HashMap();
            final HashSet hashSet = new HashSet();
            int size4 = arrayList5.size();
            int i10 = 0;
            while (i10 < size4) {
                try {
                    ArrayList arrayList11 = arrayList5;
                    TLRPC.DialogFilter dialogFilter2 = (TLRPC.DialogFilter) arrayList5.get(i10);
                    int i11 = size4;
                    arrayList6.add(Integer.valueOf(dialogFilter2.id));
                    if (dialogFilter2.contacts) {
                        int i12 = mj7.w5;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (dialogFilter2.non_contacts) {
                        int i13 = mj7.w5;
                        i |= 2;
                    }
                    if (dialogFilter2.groups) {
                        int i14 = mj7.w5;
                        i |= 4;
                    }
                    if (dialogFilter2.broadcasts) {
                        int i15 = mj7.w5;
                        i |= 8;
                    }
                    if (dialogFilter2.bots) {
                        int i16 = mj7.w5;
                        i |= 16;
                    }
                    if (dialogFilter2.exclude_muted) {
                        int i17 = mj7.w5;
                        i |= 32;
                    }
                    if (dialogFilter2.exclude_read) {
                        int i18 = mj7.w5;
                        i2 = i | 64;
                    } else {
                        i2 = i;
                    }
                    ArrayList arrayList12 = arrayList6;
                    if (dialogFilter2.exclude_archived) {
                        int i19 = mj7.w5;
                        i2 |= 128;
                    }
                    if (dialogFilter2 instanceof TLRPC.TL_dialogFilterChatlist) {
                        int i20 = mj7.w5;
                        i2 = dialogFilter2.has_my_invites ? i2 | 1536 : i2 | 512;
                    }
                    int i21 = i10;
                    ri7 ri7Var2 = (ri7) am7Var3.J.get(dialogFilter2.id);
                    if (ri7Var2 != null) {
                        sparseArray2.remove(dialogFilter2.id);
                        sparseArray = sparseArray2;
                        if (TextUtils.equals(ri7Var2.b, dialogFilter2.title.text) && qy6.M(ri7Var2.c, dialogFilter2.title.entities)) {
                            z4 = false;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = dialogFilter2.title;
                            ri7Var2.b = tL_textWithEntities.text;
                            ri7Var2.c = tL_textWithEntities.entities;
                            z4 = true;
                        }
                        boolean z8 = ri7Var2.n;
                        boolean z9 = z4;
                        boolean z10 = dialogFilter2.title_noanimate;
                        if (z8 != z10) {
                            ri7Var2.n = z10;
                            z9 = true;
                        }
                        int i22 = (dialogFilter2.flags & TLObject.FLAG_27) != 0 ? dialogFilter2.color : -1;
                        if (ri7Var2.m != i22) {
                            ri7Var2.m = i22;
                            z9 = true;
                        }
                        if (ri7Var2.g != i2) {
                            ri7Var2.g = i2;
                            z5 = true;
                            z9 = true;
                        } else {
                            z5 = false;
                        }
                        HashSet hashSet2 = new HashSet(ri7Var2.h);
                        hashSet2.addAll(ri7Var2.i);
                        HashSet hashSet3 = new HashSet();
                        boolean z11 = z5;
                        if (ri7Var2.j.size() != 0) {
                            ArrayList arrayList13 = new ArrayList();
                            runnable = runnable2;
                            int size5 = ri7Var2.j.size();
                            am7Var = am7Var3;
                            int i23 = 0;
                            boolean z12 = false;
                            while (i23 < size5) {
                                int i24 = size5;
                                try {
                                    long keyAt = ri7Var2.j.keyAt(i23);
                                    if (si3.B(keyAt)) {
                                        z12 = true;
                                    }
                                    arrayList13.add(Long.valueOf(keyAt));
                                    i23++;
                                    size5 = i24;
                                } catch (Exception e) {
                                    e = e;
                                    am7Var3 = am7Var;
                                    z = true;
                                    am7Var3.p(e, z);
                                    return;
                                }
                            }
                            if (z12) {
                                linkedHashMap = new LinkedHashMap();
                                arrayList3 = arrayList8;
                                hashMap6 = hashMap8;
                                Collections.sort(arrayList13, new mi4(ri7Var2.j, (byte) 1));
                                int size6 = arrayList13.size();
                                int i25 = 0;
                                while (i25 < size6) {
                                    Long l = (Long) arrayList13.get(i25);
                                    if (si3.B(l.longValue())) {
                                        arrayList4 = arrayList13;
                                        linkedHashMap.put(Integer.valueOf(i25), l);
                                    } else {
                                        arrayList4 = arrayList13;
                                    }
                                    i25++;
                                    arrayList13 = arrayList4;
                                }
                                size = ri7Var2.j.size();
                                i5 = 0;
                                while (true) {
                                    longSparseIntArray = ri7Var2.j;
                                    if (i5 < size) {
                                        break;
                                    }
                                    long keyAt2 = longSparseIntArray.keyAt(i5);
                                    if (!si3.B(keyAt2)) {
                                        hashSet3.add(Long.valueOf(keyAt2));
                                        hashSet2.remove(Long.valueOf(keyAt2));
                                    }
                                    i5++;
                                }
                                longSparseIntArray.clear();
                                size2 = dialogFilter2.pinned_peers.size();
                                i6 = 0;
                                while (i6 < size2) {
                                    TLRPC.InputPeer inputPeer = dialogFilter2.pinned_peers.get(i6);
                                    int i26 = size2;
                                    int i27 = i6;
                                    long j = inputPeer.user_id;
                                    if (j != 0) {
                                        valueOf2 = Long.valueOf(j);
                                    } else {
                                        long j2 = inputPeer.chat_id;
                                        if (j2 == 0) {
                                            j2 = inputPeer.channel_id;
                                        }
                                        valueOf2 = Long.valueOf(-j2);
                                    }
                                    int size7 = ri7Var2.j.size();
                                    if (linkedHashMap != null) {
                                        while (true) {
                                            Long l2 = (Long) linkedHashMap.remove(Integer.valueOf(size7));
                                            if (l2 == null) {
                                                break;
                                            }
                                            ri7Var2.j.put(l2.longValue(), size7);
                                            size7++;
                                            linkedHashMap = linkedHashMap;
                                            hashSet = hashSet;
                                        }
                                    }
                                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                                    HashSet hashSet4 = hashSet;
                                    ri7Var2.j.put(valueOf2.longValue(), size7);
                                    hashSet2.remove(valueOf2);
                                    if (!hashSet3.remove(valueOf2)) {
                                        if (!hashMap9.containsKey(valueOf2)) {
                                            arrayList9.add(valueOf2);
                                            hashMap9.put(valueOf2, inputPeer);
                                        }
                                        z9 = true;
                                    }
                                    i6 = i27 + 1;
                                    size2 = i26;
                                    linkedHashMap = linkedHashMap3;
                                    hashSet = hashSet4;
                                }
                                linkedHashMap2 = linkedHashMap;
                                HashSet hashSet5 = hashSet;
                                if (linkedHashMap2 != null) {
                                    Iterator it = linkedHashMap2.entrySet().iterator();
                                    while (it.hasNext()) {
                                        ri7Var2.j.put(((Long) ((Map.Entry) it.next()).getValue()).longValue(), ri7Var2.j.size());
                                    }
                                }
                                z6 = z11;
                                z7 = z9;
                                i7 = 0;
                                while (i7 < 2) {
                                    ArrayList Q1 = am7.Q1(i7 == 0 ? dialogFilter2.include_peers : dialogFilter2.exclude_peers);
                                    ArrayList arrayList14 = i7 == 0 ? ri7Var2.h : ri7Var2.i;
                                    if (i7 == 0) {
                                        ArrayList Q12 = am7.Q1(dialogFilter2.pinned_peers);
                                        i8 = i7;
                                        for (int i28 = 0; i28 < Q12.size(); i28++) {
                                            Q1.remove(Q12.get(i28));
                                        }
                                        Q1.addAll(0, Q12);
                                    } else {
                                        i8 = i7;
                                    }
                                    int size8 = Q1.size();
                                    boolean z13 = Q1.size() != arrayList14.size();
                                    if (!z13) {
                                        int i29 = 0;
                                        while (true) {
                                            if (i29 >= size8) {
                                                break;
                                            }
                                            int i30 = size8;
                                            if (!arrayList14.contains(Q1.get(i29))) {
                                                z13 = true;
                                                break;
                                            } else {
                                                i29++;
                                                size8 = i30;
                                            }
                                        }
                                    }
                                    if (z13) {
                                        if (i8 == 0) {
                                            ri7Var2.h = Q1;
                                        } else {
                                            ri7Var2.i = Q1;
                                        }
                                        z6 = true;
                                        z7 = true;
                                    }
                                    i7 = i8 + 1;
                                }
                                if (!hashSet3.isEmpty()) {
                                    hashMap10.put(Integer.valueOf(ri7Var2.a), hashSet3);
                                    z7 = true;
                                }
                                if (z7) {
                                    arrayList10.add(ri7Var2);
                                }
                                if (z6) {
                                    hashSet = hashSet5;
                                } else {
                                    hashSet = hashSet5;
                                    hashSet.add(Integer.valueOf(ri7Var2.a));
                                }
                                hashMap = hashMap7;
                                hashMap2 = hashMap10;
                                arrayList = arrayList3;
                                hashMap3 = hashMap6;
                            }
                        } else {
                            am7Var = am7Var3;
                            runnable = runnable2;
                        }
                        arrayList3 = arrayList8;
                        hashMap6 = hashMap8;
                        linkedHashMap = null;
                        size = ri7Var2.j.size();
                        i5 = 0;
                        while (true) {
                            longSparseIntArray = ri7Var2.j;
                            if (i5 < size) {
                            }
                            i5++;
                        }
                        longSparseIntArray.clear();
                        size2 = dialogFilter2.pinned_peers.size();
                        i6 = 0;
                        while (i6 < size2) {
                        }
                        linkedHashMap2 = linkedHashMap;
                        HashSet hashSet52 = hashSet;
                        if (linkedHashMap2 != null) {
                        }
                        z6 = z11;
                        z7 = z9;
                        i7 = 0;
                        while (i7 < 2) {
                        }
                        if (!hashSet3.isEmpty()) {
                        }
                        if (z7) {
                        }
                        if (z6) {
                        }
                        hashMap = hashMap7;
                        hashMap2 = hashMap10;
                        arrayList = arrayList3;
                        hashMap3 = hashMap6;
                    } else {
                        am7Var = am7Var3;
                        ArrayList arrayList15 = arrayList8;
                        HashMap hashMap11 = hashMap8;
                        sparseArray = sparseArray2;
                        runnable = runnable2;
                        try {
                            ri7 ri7Var3 = new ri7();
                            ri7Var3.a = dialogFilter2.id;
                            ri7Var3.g = i2;
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = dialogFilter2.title;
                            ri7Var3.b = tL_textWithEntities2.text;
                            ri7Var3.c = tL_textWithEntities2.entities;
                            ri7Var3.n = dialogFilter2.title_noanimate;
                            ri7Var3.m = (dialogFilter2.flags & TLObject.FLAG_27) != 0 ? dialogFilter2.color : -1;
                            ri7Var3.e = -1;
                            int i31 = 0;
                            while (i31 < 2) {
                                if (i31 == 0) {
                                    int size9 = dialogFilter2.pinned_peers.size();
                                    int i32 = 0;
                                    while (i32 < size9) {
                                        TLRPC.InputPeer inputPeer2 = dialogFilter2.pinned_peers.get(i32);
                                        HashMap hashMap12 = hashMap7;
                                        long j3 = inputPeer2.user_id;
                                        if (j3 != 0) {
                                            valueOf = Long.valueOf(j3);
                                        } else {
                                            long j4 = inputPeer2.chat_id;
                                            if (j4 == 0) {
                                                j4 = inputPeer2.channel_id;
                                            }
                                            valueOf = Long.valueOf(-j4);
                                        }
                                        if (!ri7Var3.h.contains(valueOf)) {
                                            ri7Var3.h.add(valueOf);
                                        }
                                        HashMap hashMap13 = hashMap10;
                                        int i33 = i31;
                                        z3 = true;
                                        try {
                                            ri7Var3.j.put(valueOf.longValue(), ri7Var3.j.size() + 1);
                                            if (!hashMap9.containsKey(valueOf)) {
                                                arrayList9.add(valueOf);
                                                hashMap9.put(valueOf, inputPeer2);
                                            }
                                            i32++;
                                            hashMap10 = hashMap13;
                                            hashMap7 = hashMap12;
                                            i31 = i33;
                                        } catch (Exception e2) {
                                            e = e2;
                                            z = z3;
                                            am7Var3 = am7Var;
                                            am7Var3.p(e, z);
                                            return;
                                        }
                                    }
                                }
                                int i34 = i31;
                                HashMap hashMap14 = hashMap7;
                                HashMap hashMap15 = hashMap10;
                                ArrayList<TLRPC.InputPeer> arrayList16 = i34 == 0 ? dialogFilter2.include_peers : dialogFilter2.exclude_peers;
                                ArrayList arrayList17 = i34 == 0 ? ri7Var3.h : ri7Var3.i;
                                int size10 = arrayList16.size();
                                int i35 = 0;
                                while (i35 < size10) {
                                    TLRPC.InputPeer inputPeer3 = arrayList16.get(i35);
                                    long j5 = inputPeer3.user_id;
                                    if (j5 != 0) {
                                        Long valueOf3 = Long.valueOf(j5);
                                        if (!arrayList17.contains(valueOf3)) {
                                            arrayList17.add(valueOf3);
                                        }
                                        hashMap4 = hashMap14;
                                        if (!hashMap4.containsKey(valueOf3)) {
                                            arrayList7.add(valueOf3);
                                            hashMap4.put(valueOf3, inputPeer3);
                                        }
                                        dialogFilter = dialogFilter2;
                                        i3 = size10;
                                        i4 = i35;
                                        arrayList2 = arrayList15;
                                        hashMap5 = hashMap11;
                                    } else {
                                        i3 = size10;
                                        i4 = i35;
                                        hashMap4 = hashMap14;
                                        long j6 = inputPeer3.chat_id;
                                        if (j6 == 0) {
                                            j6 = inputPeer3.channel_id;
                                        }
                                        dialogFilter = dialogFilter2;
                                        Long valueOf4 = Long.valueOf(j6);
                                        Long valueOf5 = Long.valueOf(-j6);
                                        if (!arrayList17.contains(valueOf5)) {
                                            arrayList17.add(valueOf5);
                                        }
                                        hashMap5 = hashMap11;
                                        if (hashMap5.containsKey(valueOf4)) {
                                            arrayList2 = arrayList15;
                                        } else {
                                            arrayList2 = arrayList15;
                                            arrayList2.add(valueOf4);
                                            hashMap5.put(valueOf4, inputPeer3);
                                        }
                                    }
                                    hashMap11 = hashMap5;
                                    arrayList15 = arrayList2;
                                    size10 = i3;
                                    i35 = i4 + 1;
                                    dialogFilter2 = dialogFilter;
                                    hashMap14 = hashMap4;
                                }
                                i31 = i34 + 1;
                                hashMap7 = hashMap14;
                                hashMap10 = hashMap15;
                            }
                            hashMap = hashMap7;
                            hashMap2 = hashMap10;
                            arrayList = arrayList15;
                            hashMap3 = hashMap11;
                            arrayList10.add(ri7Var3);
                        } catch (Exception e3) {
                            e = e3;
                            z3 = true;
                        }
                    }
                    arrayList8 = arrayList;
                    hashMap10 = hashMap2;
                    size4 = i11;
                    arrayList6 = arrayList12;
                    sparseArray2 = sparseArray;
                    runnable2 = runnable;
                    am7Var3 = am7Var;
                    hashMap8 = hashMap3;
                    hashMap7 = hashMap;
                    i10 = i21 + 1;
                    arrayList5 = arrayList11;
                } catch (Exception e4) {
                    e = e4;
                    z2 = true;
                    z = z2;
                    am7Var3.p(e, z);
                    return;
                }
            }
            am7Var = am7Var3;
            final HashMap hashMap16 = hashMap7;
            final HashMap hashMap17 = hashMap8;
            final SparseArray sparseArray3 = sparseArray2;
            final ArrayList arrayList18 = arrayList6;
            final Runnable runnable3 = runnable2;
            z2 = true;
            ArrayList arrayList19 = arrayList8;
            final HashMap hashMap18 = hashMap10;
            String str = ",";
            if (arrayList9.isEmpty()) {
                am7Var2 = am7Var;
                try {
                    J0 = new TLRPC.TL_messages_dialogs();
                } catch (Exception e5) {
                    e = e5;
                    am7Var3 = am7Var2;
                    z = true;
                    am7Var3.p(e, z);
                    return;
                }
            } else {
                try {
                    am7Var2 = am7Var;
                } catch (Exception e6) {
                    e = e6;
                    am7Var2 = am7Var;
                    am7Var3 = am7Var2;
                    z = z2;
                    am7Var3.p(e, z);
                    return;
                }
                try {
                    J0 = am7Var2.J0(arrayList7, arrayList19, new ArrayList(), TextUtils.join(",", arrayList9));
                    int size11 = J0.dialogs.size();
                    for (int i36 = 0; i36 < size11; i36++) {
                        hashMap9.remove(Long.valueOf(J0.dialogs.get(i36).id));
                    }
                } catch (Exception e7) {
                    e = e7;
                    am7Var3 = am7Var2;
                    z = z2;
                    am7Var3.p(e, z);
                    return;
                }
            }
            final TLRPC.TL_messages_dialogs tL_messages_dialogs = J0;
            final ArrayList arrayList20 = new ArrayList();
            if (!arrayList7.isEmpty()) {
                am7Var2.m0(arrayList7, arrayList20, false);
                int size12 = arrayList20.size();
                int i37 = 0;
                while (i37 < size12) {
                    String str2 = str;
                    hashMap16.remove(Long.valueOf(((TLRPC.User) arrayList20.get(i37)).id));
                    i37++;
                    str = str2;
                }
            }
            String str3 = str;
            final ArrayList arrayList21 = new ArrayList();
            if (!arrayList19.isEmpty()) {
                am7Var2.R(TextUtils.join(str3, arrayList19), arrayList21);
                int size13 = arrayList21.size();
                for (int i38 = 0; i38 < size13; i38++) {
                    hashMap17.remove(Long.valueOf(((TLRPC.Chat) arrayList21.get(i38)).id));
                }
            }
            if (hashMap16.isEmpty() && hashMap17.isEmpty()) {
                if (hashMap9.isEmpty()) {
                    am7Var3 = am7Var2;
                    try {
                        am7Var3.c1(tL_messages_dialogs, null, arrayList20, arrayList21, arrayList10, sparseArray3, arrayList18, hashMap18, hashSet, runnable3);
                        return;
                    } catch (Exception e8) {
                        e = e8;
                        z = z2;
                        am7Var3.p(e, z);
                        return;
                    }
                }
            }
            am7Var3 = am7Var2;
            final mj7 messagesController = am7Var3.getMessagesController();
            final TLRPC.TL_messages_dialogs tL_messages_dialogs2 = new TLRPC.TL_messages_dialogs();
            messagesController.getClass();
            Utilities.d.b(new Runnable() { // from class: nh7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:41:0x015f  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    TLRPC.TL_users_getUsers tL_users_getUsers;
                    mj7 mj7Var;
                    TLRPC.TL_messages_dialogs tL_messages_dialogs3;
                    TLRPC.TL_messages_dialogs tL_messages_dialogs4;
                    ArrayList arrayList22;
                    ArrayList arrayList23;
                    ArrayList arrayList24;
                    SparseArray sparseArray4;
                    ArrayList arrayList25;
                    HashMap hashMap19;
                    HashSet hashSet6;
                    Runnable runnable4;
                    TLRPC.TL_channels_getChannels tL_channels_getChannels;
                    TLRPC.TL_messages_getPeerDialogs tL_messages_getPeerDialogs;
                    mj7 mj7Var2;
                    TLRPC.TL_messages_dialogs tL_messages_dialogs5;
                    TLRPC.TL_messages_dialogs tL_messages_dialogs6;
                    TLRPC.TL_channels_getChannels tL_channels_getChannels2;
                    ArrayList arrayList26;
                    ArrayList arrayList27;
                    ArrayList arrayList28;
                    TLRPC.TL_inputChannel tL_inputChannel;
                    ArrayList arrayList29;
                    ArrayList arrayList30 = new ArrayList();
                    Iterator it2 = hashMap16.entrySet().iterator();
                    loop0: while (true) {
                        tL_users_getUsers = null;
                        while (true) {
                            boolean hasNext = it2.hasNext();
                            mj7Var = mj7.this;
                            tL_messages_dialogs3 = tL_messages_dialogs;
                            tL_messages_dialogs4 = tL_messages_dialogs2;
                            arrayList22 = arrayList20;
                            arrayList23 = arrayList21;
                            arrayList24 = arrayList10;
                            sparseArray4 = sparseArray3;
                            arrayList25 = arrayList18;
                            hashMap19 = hashMap18;
                            hashSet6 = hashSet;
                            runnable4 = runnable3;
                            if (!hasNext) {
                                break loop0;
                            }
                            Map.Entry entry = (Map.Entry) it2.next();
                            if (tL_users_getUsers == null) {
                                tL_users_getUsers = new TLRPC.TL_users_getUsers();
                                arrayList30.add(tL_users_getUsers);
                            }
                            arrayList29 = arrayList30;
                            tL_users_getUsers.id.add(mj7Var.p1((TLRPC.InputPeer) entry.getValue()));
                            if (tL_users_getUsers.id.size() == 100) {
                                break;
                            } else {
                                arrayList30 = arrayList29;
                            }
                        }
                        arrayList30 = arrayList29;
                        mj7Var.O4(tL_users_getUsers, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_users_getUsers != null) {
                        mj7Var.O4(tL_users_getUsers, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    TLRPC.TL_messages_getChats tL_messages_getChats = null;
                    loop2: while (true) {
                        tL_channels_getChannels = null;
                        for (Map.Entry entry2 : hashMap17.entrySet()) {
                            mj7Var2 = mj7Var;
                            TLRPC.InputPeer inputPeer4 = (TLRPC.InputPeer) entry2.getValue();
                            tL_messages_dialogs5 = tL_messages_dialogs3;
                            tL_messages_dialogs6 = tL_messages_dialogs4;
                            if (inputPeer4.chat_id != 0) {
                                if (tL_messages_getChats == null) {
                                    tL_messages_getChats = new TLRPC.TL_messages_getChats();
                                    arrayList30.add(tL_messages_getChats);
                                }
                                tL_messages_getChats.id.add((Long) entry2.getKey());
                                if (tL_messages_getChats.id.size() == 100) {
                                    tL_messages_dialogs3 = tL_messages_dialogs5;
                                    mj7Var = mj7Var2;
                                    tL_messages_dialogs4 = tL_messages_dialogs6;
                                    mj7Var.O4(tL_messages_getChats, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                                    tL_messages_getChats = null;
                                } else {
                                    tL_messages_dialogs3 = tL_messages_dialogs5;
                                    mj7Var = mj7Var2;
                                    tL_messages_dialogs4 = tL_messages_dialogs6;
                                }
                            } else if (inputPeer4.channel_id != 0) {
                                if (tL_channels_getChannels == null) {
                                    tL_channels_getChannels2 = new TLRPC.TL_channels_getChannels();
                                    arrayList30.add(tL_channels_getChannels2);
                                } else {
                                    tL_channels_getChannels2 = tL_channels_getChannels;
                                }
                                ArrayList<TLRPC.InputChannel> arrayList31 = tL_channels_getChannels2.id;
                                arrayList26 = arrayList22;
                                if (inputPeer4.access_hash == 0) {
                                    arrayList27 = arrayList23;
                                    TLRPC.Chat M0 = mj7.s1(glc.t0).M0(Long.valueOf(inputPeer4.channel_id));
                                    if (M0 != null && M0.access_hash == 0 && M0.fromMessageId != 0 && M0.fromMessageDialogId != 0) {
                                        TLRPC.TL_inputChannelFromMessage tL_inputChannelFromMessage = new TLRPC.TL_inputChannelFromMessage();
                                        arrayList28 = arrayList24;
                                        tL_inputChannelFromMessage.channel_id = inputPeer4.channel_id;
                                        tL_inputChannelFromMessage.peer = mj7.s1(glc.t0).j1(M0.fromMessageDialogId);
                                        tL_inputChannelFromMessage.msg_id = M0.fromMessageId;
                                        tL_inputChannel = tL_inputChannelFromMessage;
                                        arrayList31.add(tL_inputChannel);
                                        if (tL_channels_getChannels2.id.size() != 100) {
                                            break;
                                        }
                                        tL_messages_dialogs3 = tL_messages_dialogs5;
                                        mj7Var = mj7Var2;
                                        tL_messages_dialogs4 = tL_messages_dialogs6;
                                        arrayList24 = arrayList28;
                                        arrayList22 = arrayList26;
                                        arrayList23 = arrayList27;
                                        tL_channels_getChannels = tL_channels_getChannels2;
                                    }
                                } else {
                                    arrayList27 = arrayList23;
                                }
                                arrayList28 = arrayList24;
                                TLRPC.TL_inputChannel tL_inputChannel2 = new TLRPC.TL_inputChannel();
                                tL_inputChannel2.channel_id = inputPeer4.channel_id;
                                tL_inputChannel2.access_hash = inputPeer4.access_hash;
                                tL_inputChannel = tL_inputChannel2;
                                arrayList31.add(tL_inputChannel);
                                if (tL_channels_getChannels2.id.size() != 100) {
                                }
                            } else {
                                tL_messages_dialogs3 = tL_messages_dialogs5;
                                mj7Var = mj7Var2;
                                tL_messages_dialogs4 = tL_messages_dialogs6;
                            }
                        }
                        tL_messages_dialogs3 = tL_messages_dialogs5;
                        mj7Var = mj7Var2;
                        tL_messages_dialogs4 = tL_messages_dialogs6;
                        arrayList24 = arrayList28;
                        arrayList22 = arrayList26;
                        arrayList23 = arrayList27;
                        mj7Var.O4(tL_channels_getChannels2, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_messages_getChats != null) {
                        mj7Var.O4(tL_messages_getChats, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_channels_getChannels != null) {
                        mj7Var.O4(tL_channels_getChannels, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    mj7 mj7Var3 = mj7Var;
                    loop4: while (true) {
                        tL_messages_getPeerDialogs = null;
                        for (Map.Entry entry3 : hashMap9.entrySet()) {
                            if (tL_messages_getPeerDialogs == null) {
                                tL_messages_getPeerDialogs = new TLRPC.TL_messages_getPeerDialogs();
                                arrayList30.add(tL_messages_getPeerDialogs);
                            }
                            TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                            tL_inputDialogPeer.peer = (TLRPC.InputPeer) entry3.getValue();
                            tL_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                            if (tL_messages_getPeerDialogs.peers.size() == 100) {
                                break;
                            }
                        }
                        ArrayList arrayList32 = arrayList30;
                        TLRPC.TL_messages_dialogs tL_messages_dialogs7 = tL_messages_dialogs3;
                        TLRPC.TL_messages_dialogs tL_messages_dialogs8 = tL_messages_dialogs4;
                        ArrayList arrayList33 = arrayList22;
                        ArrayList arrayList34 = arrayList23;
                        ArrayList arrayList35 = arrayList24;
                        SparseArray sparseArray5 = sparseArray4;
                        ArrayList arrayList36 = arrayList25;
                        HashMap hashMap20 = hashMap19;
                        HashSet hashSet7 = hashSet6;
                        mj7Var3.O4(tL_messages_getPeerDialogs, arrayList32, tL_messages_dialogs7, tL_messages_dialogs8, arrayList33, arrayList34, arrayList35, sparseArray5, arrayList36, hashMap20, hashSet7, runnable4);
                        hashSet6 = hashSet7;
                        hashMap19 = hashMap20;
                        arrayList25 = arrayList36;
                        sparseArray4 = sparseArray5;
                        arrayList24 = arrayList35;
                        arrayList23 = arrayList34;
                        arrayList22 = arrayList33;
                        tL_messages_dialogs4 = tL_messages_dialogs8;
                        tL_messages_dialogs3 = tL_messages_dialogs7;
                        arrayList30 = arrayList32;
                    }
                    if (tL_messages_getPeerDialogs != null) {
                        mj7Var3.O4(tL_messages_getPeerDialogs, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                }
            });
        } catch (Exception e9) {
            e = e9;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0140  */
    /* JADX WARN: Type inference failed for: r12v10, types: [ii6] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String[] strArr;
        int i;
        TLRPC.Chat chat;
        Object obj;
        ArrayList arrayList;
        ?? r19;
        String S0;
        String str;
        int i2;
        int i3;
        ay7 ay7Var = (ay7) this.c;
        String str2 = (String) this.d;
        ArrayList arrayList2 = (ArrayList) this.b;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = ay7Var.n;
        String lowerCase = str2.trim().toLowerCase();
        if (lowerCase.length() == 0) {
            bm.f3(new y37(ay7Var, new ArrayList(), new ArrayList(), new ArrayList(), (byte) 15));
            return;
        }
        ?? r5 = 1;
        boolean z = false;
        String S02 = ii6.D0().S0(lowerCase, true, false);
        if (lowerCase.equals(S02) || S02.length() == 0) {
            S02 = null;
        }
        int i4 = (S02 != null ? 1 : 0) + 1;
        String[] strArr2 = new String[i4];
        strArr2[0] = lowerCase;
        if (S02 != null) {
            strArr2[1] = S02;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String[] strArr3 = new String[2];
        int i5 = 0;
        while (i5 < arrayList2.size()) {
            dy7 dy7Var = (dy7) arrayList2.get(i5);
            String[] strArr4 = strArr3;
            if (si3.B(dy7Var.d)) {
                strArr = strArr2;
                TLRPC.EncryptedChat a1 = notificationsCustomSettingsActivity.getMessagesController().a1(Integer.valueOf((int) (dy7Var.d & 4294967295L)));
                if (a1 != null) {
                    i = i5;
                    TLRPC.User X1 = notificationsCustomSettingsActivity.getMessagesController().X1(Long.valueOf(a1.user_id));
                    if (X1 != null) {
                        strArr4[z ? 1 : 0] = by2.m(z ? 1 : 0, X1.first_name, X1.last_name);
                        strArr4[r5 == true ? 1 : 0] = tlc.p(X1);
                    }
                } else {
                    i = i5;
                }
            } else {
                strArr = strArr2;
                i = i5;
                if (si3.D(dy7Var.d)) {
                    TLRPC.User X12 = notificationsCustomSettingsActivity.getMessagesController().X1(Long.valueOf(dy7Var.d));
                    if (X12 != null && !X12.deleted) {
                        strArr4[z ? 1 : 0] = by2.m(z ? 1 : 0, X12.first_name, X12.last_name);
                        strArr4[r5 == true ? 1 : 0] = tlc.p(X12);
                        chat = X12;
                        obj = chat;
                        String str3 = strArr4[z ? 1 : 0];
                        strArr4[z ? 1 : 0] = str3.toLowerCase();
                        S0 = ii6.D0().S0(strArr4[z ? 1 : 0], r5, z);
                        str = strArr4[z ? 1 : 0];
                        if (str != null && str.equals(S0)) {
                            S0 = null;
                        }
                        i2 = z ? 1 : 0;
                        int i6 = i2;
                        r5 = r5;
                        while (i2 < i4) {
                            r19 = z ? 1 : 0;
                            String str4 = strArr[i2];
                            int i7 = r5 == true ? 1 : 0;
                            String str5 = strArr4[r19];
                            arrayList = arrayList2;
                            if ((str5 == null || !(str5.startsWith(str4) || qs9.s(" ", str4, strArr4[r19]))) && (S0 == null || !(S0.startsWith(str4) || qs9.s(" ", str4, S0)))) {
                                String str6 = strArr4[i7];
                                i3 = (str6 == null || !str6.startsWith(str4)) ? i6 : 2;
                            } else {
                                i3 = i7;
                            }
                            r5 = i7;
                            if (i3 != 0) {
                                if (i3 == r5) {
                                    arrayList5.add(bm.s0(str3, null, str4));
                                } else {
                                    arrayList5.add(bm.s0("@" + strArr4[r5 == true ? 1 : 0], null, "@" + str4));
                                }
                                arrayList4.add(dy7Var);
                                if (obj != null) {
                                    arrayList3.add(obj);
                                }
                                i5 = i + 1;
                                strArr3 = strArr4;
                                strArr2 = strArr;
                                z = r19;
                                arrayList2 = arrayList;
                                r5 = r5;
                            } else {
                                i2++;
                                i6 = i3;
                                z = r19;
                                arrayList2 = arrayList;
                                r5 = r5;
                            }
                        }
                    }
                } else {
                    TLRPC.Chat M0 = notificationsCustomSettingsActivity.getMessagesController().M0(Long.valueOf(-dy7Var.d));
                    if (M0 != null) {
                        if (!M0.left && !M0.kicked && M0.migrated_to == null) {
                            strArr4[z ? 1 : 0] = M0.title;
                            strArr4[r5 == true ? 1 : 0] = bf2.K(M0, z);
                            chat = M0;
                            obj = chat;
                            String str32 = strArr4[z ? 1 : 0];
                            strArr4[z ? 1 : 0] = str32.toLowerCase();
                            S0 = ii6.D0().S0(strArr4[z ? 1 : 0], r5, z);
                            str = strArr4[z ? 1 : 0];
                            if (str != null) {
                                S0 = null;
                            }
                            i2 = z ? 1 : 0;
                            int i62 = i2;
                            r5 = r5;
                            while (i2 < i4) {
                            }
                        }
                    }
                }
                arrayList = arrayList2;
                r19 = z;
                i5 = i + 1;
                strArr3 = strArr4;
                strArr2 = strArr;
                z = r19;
                arrayList2 = arrayList;
                r5 = r5;
            }
            obj = null;
            String str322 = strArr4[z ? 1 : 0];
            strArr4[z ? 1 : 0] = str322.toLowerCase();
            S0 = ii6.D0().S0(strArr4[z ? 1 : 0], r5, z);
            str = strArr4[z ? 1 : 0];
            if (str != null) {
            }
            i2 = z ? 1 : 0;
            int i622 = i2;
            r5 = r5;
            while (i2 < i4) {
            }
            arrayList = arrayList2;
            r19 = z;
            i5 = i + 1;
            strArr3 = strArr4;
            strArr2 = strArr;
            z = r19;
            arrayList2 = arrayList;
            r5 = r5;
        }
        bm.f3(new y37(ay7Var, arrayList4, arrayList5, arrayList3, (byte) 15));
    }

    private final void c() {
        m1b m1bVar = (m1b) this.c;
        TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
        String str = (String) this.b;
        e S = LaunchActivity.S();
        m41 m41Var = m1bVar != null ? (m41) m1bVar.run() : null;
        if (m41Var == null) {
            m41Var = S != null ? m41.b0(S) : m41.Y();
        }
        TLRPC.Document document = starGift.getDocument();
        e41 q = document != null ? m41Var.q(document, str) : m41Var.Q(R.raw.contact_check, 36, str);
        q.u = true;
        q.j();
    }

    private final void d() {
        ((j28) this.c).i0((TLObject) this.d, (TLRPC.TL_error) this.b);
    }

    private final void e() {
        s98 s98Var = (s98) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
        TLObject tLObject = (TLObject) this.d;
        s98Var.B1();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                s98Var.Q1(ii6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                s98Var.Q1(ii6.M0(R.string.AppName, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ii6.G(intValue, "Seconds", new Object[0]) : ii6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(s98Var.getParentActivity());
        String a0 = ii6.a0("RestoreEmailSent", null, 2131745719, tL_auth_passwordRecovery.email_pattern);
        de deVar = alertDialog$Builder.a;
        deVar.U = a0;
        deVar.S = ii6.M0(2131745717, null);
        alertDialog$Builder.j(ii6.M0(2131747473, null), new ht6(s98Var, tL_auth_passwordRecovery, (byte) 17));
        Dialog showDialog = s98Var.showDialog(deVar);
        if (showDialog != null) {
            showDialog.setCanceledOnTouchOutside(false);
            showDialog.setCancelable(false);
        }
    }

    private final void f() {
        yt4 yt4Var = (yt4) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        yt4Var.S(tL_error.text, (String) this.b);
    }

    private final void g() {
        int i;
        i98 i98Var = (i98) this.c;
        byte[] bArr = (byte[]) this.d;
        String str = (String) this.b;
        SecureRandom secureRandom = Utilities.b;
        s98 s98Var = i98Var.e;
        secureRandom.setSeed(s98Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = s98Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = c1a.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] k1 = s98.k1();
        s98Var.d1 = k1;
        s98Var.c1 = Utilities.g(Utilities.o(32L, k1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = s98Var.K.new_secure_algo;
        byte b = 0;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            s98Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(s98Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = s98Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = s98Var.d1;
            tL_secureSecretSettings.secure_secret_id = s98Var.c1;
            passwordinputsettings.flags |= 4;
        }
        i = ((e) s98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(updatepasswordsettings, new f98(i98Var, b));
    }

    /* JADX WARN: Code restructure failed: missing block: B:319:0x05e5, code lost:
    
        if (r3 != 0) goto L265;
     */
    /* JADX WARN: Removed duplicated region for block: B:205:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:331:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0645  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SparseIntArray sparseIntArray;
        SQLiteCursor sQLiteCursor;
        Exception e;
        uo6 uo6Var;
        SQLitePreparedStatement sQLitePreparedStatement;
        int i;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement2;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        int i2;
        SQLiteCursor sQLiteCursor2;
        NativeByteBuffer byteBufferValue;
        TL_ephemeral.EphemeralMessage W;
        int i3;
        int i4;
        int i5;
        int i6;
        long j = 0;
        byte b = 4;
        TLRPC.User user = null;
        int i7 = 0;
        switch (this.a) {
            case 0:
                hj7 hj7Var = (hj7) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = (ArrayList) this.b;
                ArrayList arrayList2 = hj7Var.c;
                if (tLObject instanceof TLRPC.TL_savedMusic) {
                    TLRPC.TL_savedMusic tL_savedMusic = (TLRPC.TL_savedMusic) tLObject;
                    if (hj7Var.d <= 0 && arrayList2.size() == 1) {
                        if (((bb7) arrayList2.get(0)).F0() == null || arrayList.isEmpty() || ((bb7) arrayList.get(0)).F0() == null || ((bb7) arrayList2.get(0)).F0().id != ((bb7) arrayList.get(0)).F0().id) {
                            arrayList2.clear();
                        } else {
                            arrayList.remove(0);
                        }
                    }
                    hj7Var.d = tL_savedMusic.count;
                    arrayList2.addAll(arrayList);
                    hj7Var.e = arrayList2.size() >= hj7Var.d;
                }
                hj7Var.f = false;
                sv7.f(hj7Var.a).k(sv7.X3, hj7Var);
                return;
            case 1:
                am7 am7Var = (am7) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                ce7 ce7Var = (ce7) this.d;
                am7Var.getClass();
                int size = arrayList3.size();
                while (i7 < size) {
                    Object obj = arrayList3.get(i7);
                    i7++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage = (TL_ephemeral.EphemeralMessage) obj;
                    long n = si3.n(ephemeralMessage.peer_id);
                    long n2 = si3.n(ephemeralMessage.from_id);
                    int i8 = ephemeralMessage.anchor_msg_id;
                    pd3 pd3Var = am7Var.o0;
                    int i9 = ephemeralMessage.id;
                    uo6 uo6Var2 = (uo6) pd3Var.b;
                    SparseIntArray sparseIntArray2 = (SparseIntArray) uo6Var2.f(n);
                    long j2 = j;
                    if (sparseIntArray2 == null) {
                        sparseIntArray = new SparseIntArray();
                        uo6Var2.k(n, sparseIntArray);
                    } else {
                        sparseIntArray = sparseIntArray2;
                    }
                    sparseIntArray.put(i8, i9);
                    TLRPC.Message c0 = am7Var.c0(n, i8);
                    if (c0 != null) {
                        ephemeralMessage.peer_id = c0.peer_id;
                        ephemeralMessage.from_id = c0.from_id;
                        ephemeralMessage.out = c0.out;
                        if (n2 > j2) {
                            ephemeralMessage.via_bot_id = n2;
                        }
                    }
                    j = j2;
                }
                am7Var.k1(arrayList3, true);
                ce7Var.run();
                return;
            case 2:
                am7 am7Var2 = (am7) this.c;
                uo6 uo6Var3 = (uo6) this.d;
                uo6 uo6Var4 = (uo6) this.b;
                if (uo6Var3 != null) {
                    try {
                        int m = uo6Var3.m();
                        for (int i10 = 0; i10 < m; i10++) {
                            SQLiteDatabase sQLiteDatabase = am7Var2.b;
                            Locale locale = Locale.US;
                            sQLiteDatabase.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) uo6Var3.n(i10)) + ") AND uid = " + uo6Var3.j(i10) + " AND media = 0").stepThis().dispose();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = null;
                        try {
                            am7Var2.p(e, true);
                            if (sQLiteCursor == null) {
                                sQLiteCursor.dispose();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor = null;
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                }
                if (uo6Var4 != null) {
                    int m2 = uo6Var4.m();
                    for (int i11 = 0; i11 < m2; i11++) {
                        SQLiteDatabase sQLiteDatabase2 = am7Var2.b;
                        Locale locale2 = Locale.US;
                        sQLiteDatabase2.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) uo6Var4.n(i11)) + ") AND uid = " + uo6Var4.j(i11) + " AND media = 1").stepThis().dispose();
                    }
                }
                SQLiteCursor queryFinalized = am7Var2.b.queryFinalized("SELECT mid, date, media, uid FROM enc_tasks_v4 WHERE date = (SELECT min(date) FROM enc_tasks_v4)", new Object[0]);
                int i12 = 0;
                uo6 uo6Var5 = null;
                uo6 uo6Var6 = null;
                while (queryFinalized.next()) {
                    try {
                        int intValue = queryFinalized.intValue(0);
                        i12 = queryFinalized.intValue(1);
                        int intValue2 = queryFinalized.intValue(2);
                        long longValue = queryFinalized.longValue(3);
                        if (intValue2 == -1) {
                            if (intValue > 0) {
                                if (uo6Var6 == null) {
                                    uo6Var6 = new uo6();
                                }
                                uo6Var = uo6Var6;
                            }
                            if (uo6Var5 == null) {
                                uo6Var5 = new uo6();
                            }
                            uo6Var = uo6Var6;
                            uo6Var6 = uo6Var5;
                        }
                        ArrayList arrayList4 = (ArrayList) uo6Var6.f(longValue);
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            uo6Var6.k(longValue, arrayList4);
                        }
                        arrayList4.add(Integer.valueOf(intValue));
                        uo6Var6 = uo6Var;
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = queryFinalized;
                        am7Var2.p(e, true);
                        if (sQLiteCursor == null) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = queryFinalized;
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                }
                queryFinalized.dispose();
                mj7 messagesController = am7Var2.getMessagesController();
                messagesController.getClass();
                Utilities.d.b(new oa6((Object) messagesController, (Object) uo6Var5, (Object) uo6Var6, i12, (byte) 10));
                return;
            case 3:
                am7 am7Var3 = (am7) this.c;
                String str = (String) this.d;
                String str2 = (String) this.b;
                try {
                    if (str.length() != 0) {
                        SQLiteDatabase sQLiteDatabase3 = am7Var3.b;
                        Locale locale3 = Locale.US;
                        sQLiteDatabase3.executeFast("UPDATE user_phones_v7 SET deleted = 0 WHERE sphone IN(" + str + ")").stepThis().dispose();
                    }
                    if (str2.length() != 0) {
                        SQLiteDatabase sQLiteDatabase4 = am7Var3.b;
                        Locale locale4 = Locale.US;
                        sQLiteDatabase4.executeFast("UPDATE user_phones_v7 SET deleted = 1 WHERE sphone IN(" + str2 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    am7Var3.p(e4, true);
                    return;
                }
            case 4:
                am7 am7Var4 = (am7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str3 = (String) this.b;
                try {
                    int currentTime = am7Var4.getConnectionsManager().getCurrentTime();
                    try {
                        if (!(tLObject2 instanceof TLRPC.TL_messages_botCallbackAnswer)) {
                            if (tLObject2 instanceof TLRPC.TL_messages_botResults) {
                                i = ((TLRPC.TL_messages_botResults) tLObject2).cache_time;
                            }
                            executeFast = am7Var4.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
                            NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(tLObject2.getObjectSize());
                            tLObject2.serializeToStream(nativeByteBuffer3);
                            executeFast.bindString(1, str3);
                            executeFast.bindInteger(2, currentTime);
                            executeFast.bindByteBuffer(3, nativeByteBuffer3);
                            executeFast.step();
                            executeFast.dispose();
                            nativeByteBuffer3.reuse();
                            return;
                        }
                        i = ((TLRPC.TL_messages_botCallbackAnswer) tLObject2).cache_time;
                        NativeByteBuffer nativeByteBuffer32 = new NativeByteBuffer(tLObject2.getObjectSize());
                        tLObject2.serializeToStream(nativeByteBuffer32);
                        executeFast.bindString(1, str3);
                        executeFast.bindInteger(2, currentTime);
                        executeFast.bindByteBuffer(3, nativeByteBuffer32);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer32.reuse();
                        return;
                    } catch (Exception e5) {
                        e = e5;
                        sQLitePreparedStatement = executeFast;
                        try {
                            am7Var4.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                                return;
                            }
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        sQLitePreparedStatement = executeFast;
                        if (sQLitePreparedStatement != null) {
                        }
                        throw th;
                    }
                    currentTime += i;
                    executeFast = am7Var4.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
                } catch (Exception e6) {
                    e = e6;
                    sQLitePreparedStatement = null;
                } catch (Throwable th6) {
                    th = th6;
                    sQLitePreparedStatement = null;
                }
            case 5:
                am7 am7Var5 = (am7) this.c;
                TL_feed.FeedPosition feedPosition = (TL_feed.FeedPosition) this.d;
                TL_feed.FeedPosition feedPosition2 = (TL_feed.FeedPosition) this.b;
                try {
                    sQLitePreparedStatement2 = am7Var5.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
                    try {
                        sQLitePreparedStatement2.requery();
                        sQLitePreparedStatement2.bindInteger(1, 1);
                        if (feedPosition == null || feedPosition.peer == null) {
                            sQLitePreparedStatement2.bindNull(2);
                            nativeByteBuffer = null;
                        } else {
                            nativeByteBuffer = new NativeByteBuffer(feedPosition.getObjectSize());
                            try {
                                feedPosition.serializeToStream(nativeByteBuffer);
                                sQLitePreparedStatement2.bindByteBuffer(2, nativeByteBuffer);
                            } catch (Exception e7) {
                                e = e7;
                                nativeByteBuffer2 = null;
                                am7Var5.p(e, true);
                                if (nativeByteBuffer != null) {
                                }
                                if (nativeByteBuffer2 != null) {
                                }
                                if (sQLitePreparedStatement2 == null) {
                                }
                                sQLitePreparedStatement2.dispose();
                                return;
                            } catch (Throwable th7) {
                                th = th7;
                                nativeByteBuffer2 = null;
                                if (nativeByteBuffer != null) {
                                }
                                if (nativeByteBuffer2 != null) {
                                }
                                if (sQLitePreparedStatement2 != null) {
                                }
                                throw th;
                            }
                        }
                        if (feedPosition2 == null || feedPosition2.peer == null) {
                            sQLitePreparedStatement2.bindNull(3);
                            nativeByteBuffer2 = null;
                        } else {
                            NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(feedPosition2.getObjectSize());
                            try {
                                feedPosition2.serializeToStream(nativeByteBuffer4);
                                sQLitePreparedStatement2.bindByteBuffer(3, nativeByteBuffer4);
                                nativeByteBuffer2 = nativeByteBuffer4;
                            } catch (Exception e8) {
                                e = e8;
                                nativeByteBuffer2 = nativeByteBuffer4;
                                am7Var5.p(e, true);
                                if (nativeByteBuffer != null) {
                                }
                                if (nativeByteBuffer2 != null) {
                                }
                                if (sQLitePreparedStatement2 == null) {
                                }
                                sQLitePreparedStatement2.dispose();
                                return;
                            } catch (Throwable th8) {
                                th = th8;
                                nativeByteBuffer2 = nativeByteBuffer4;
                                if (nativeByteBuffer != null) {
                                }
                                if (nativeByteBuffer2 != null) {
                                }
                                if (sQLitePreparedStatement2 != null) {
                                }
                                throw th;
                            }
                        }
                        try {
                            try {
                                sQLitePreparedStatement2.bindLong(4, System.currentTimeMillis());
                                sQLitePreparedStatement2.step();
                                if (nativeByteBuffer != null) {
                                    nativeByteBuffer.reuse();
                                }
                                if (nativeByteBuffer2 != null) {
                                    nativeByteBuffer2.reuse();
                                }
                            } catch (Exception e9) {
                                e = e9;
                                am7Var5.p(e, true);
                                if (nativeByteBuffer != null) {
                                    nativeByteBuffer.reuse();
                                }
                                if (nativeByteBuffer2 != null) {
                                    nativeByteBuffer2.reuse();
                                }
                                if (sQLitePreparedStatement2 == null) {
                                    return;
                                }
                                sQLitePreparedStatement2.dispose();
                                return;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            if (nativeByteBuffer != null) {
                                nativeByteBuffer.reuse();
                            }
                            if (nativeByteBuffer2 != null) {
                                nativeByteBuffer2.reuse();
                            }
                            if (sQLitePreparedStatement2 != null) {
                                sQLitePreparedStatement2.dispose();
                            }
                            throw th;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        nativeByteBuffer = null;
                        nativeByteBuffer2 = null;
                        am7Var5.p(e, true);
                        if (nativeByteBuffer != null) {
                        }
                        if (nativeByteBuffer2 != null) {
                        }
                        if (sQLitePreparedStatement2 == null) {
                        }
                        sQLitePreparedStatement2.dispose();
                        return;
                    } catch (Throwable th10) {
                        th = th10;
                        nativeByteBuffer = null;
                        nativeByteBuffer2 = null;
                        if (nativeByteBuffer != null) {
                        }
                        if (nativeByteBuffer2 != null) {
                        }
                        if (sQLitePreparedStatement2 != null) {
                        }
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                    sQLitePreparedStatement2 = null;
                } catch (Throwable th11) {
                    th = th11;
                    sQLitePreparedStatement2 = null;
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 6:
                ((am7) this.c).getNotificationCenter().k(52, Long.valueOf(bb7.B0(((bb7) this.d).k)), (ArrayList) this.b);
                return;
            case 7:
                am7 am7Var6 = (am7) this.c;
                ArrayList arrayList5 = (ArrayList) this.b;
                yp1 yp1Var = (yp1) this.d;
                long e12 = am7Var6.getUserConfig().e();
                int size2 = arrayList5.size();
                while (i2 < size2) {
                    int i13 = i2 + 1;
                    bb7 bb7Var = (bb7) arrayList5.get(i2);
                    if (!bb7Var.r1 && !bb7.c4(bb7Var.k)) {
                        try {
                            sQLiteCursor2 = am7Var6.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = ? AND mid = ?", Long.valueOf(bb7.B0(bb7Var.k)), Integer.valueOf(bb7Var.f1()));
                            try {
                                try {
                                    if (sQLiteCursor2.next() && (byteBufferValue = sQLiteCursor2.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        TLdeserialize.readAttachPath(byteBufferValue, e12);
                                        byteBufferValue.reuse();
                                        bb7Var.k.attachPath = TLdeserialize.attachPath;
                                        bb7Var.K(true);
                                    }
                                } catch (Exception e13) {
                                    e = e13;
                                    cg4.g(e, true);
                                    i2 = sQLiteCursor2 == null ? i13 : 0;
                                    sQLiteCursor2.dispose();
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e14) {
                            e = e14;
                            sQLiteCursor2 = null;
                        } catch (Throwable th13) {
                            th = th13;
                            sQLiteCursor2 = null;
                        }
                        sQLiteCursor2.dispose();
                    }
                }
                bm.f3(yp1Var);
                return;
            case 8:
                a();
                return;
            case 9:
                am7 am7Var7 = (am7) this.c;
                ArrayList arrayList6 = (ArrayList) this.b;
                be7 be7Var = (be7) this.d;
                am7Var7.getClass();
                int size3 = arrayList6.size();
                while (i7 < size3) {
                    Object obj2 = arrayList6.get(i7);
                    i7++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage2 = (TL_ephemeral.EphemeralMessage) obj2;
                    if (ephemeralMessage2.top_msg_id == 0 && (W = am7Var7.W(ephemeralMessage2.id, si3.n(ephemeralMessage2.peer_id))) != null && (i3 = W.top_msg_id) != 0) {
                        ephemeralMessage2.top_msg_id = i3;
                        TLRPC.MessageReplyHeader messageReplyHeader = ephemeralMessage2.reply_to;
                        if (messageReplyHeader != null) {
                            messageReplyHeader.forum_topic = true;
                        }
                        ephemeralMessage2.flags |= 2;
                    }
                }
                am7Var7.k1(arrayList6, true);
                be7Var.run();
                return;
            case 10:
                bm.f3(new gl7((m85) this.b, am7.a0(((fs7) this.c).a).i0(((TLRPC.TL_contact) this.d).user_id), (byte) 8));
                return;
            case 11:
                fs7 fs7Var = (fs7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                m85 m85Var = (m85) this.b;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    mj7.s1(fs7Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    mj7.s1(fs7Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    long n3 = si3.n(tL_contacts_resolvedPeer.peer);
                    if (n3 >= 0) {
                        user = mj7.s1(fs7Var.a).X1(Long.valueOf(n3));
                    }
                }
                m85Var.a(user);
                return;
            case 12:
                ((nt7) this.c).l1((TLObject) this.d, (TL_feed.TL_feed_setInterestCategories) this.b);
                return;
            case 13:
                tt7 tt7Var = (tt7) this.c;
                e eVar = (e) this.d;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) this.b;
                if (tt7Var.isFinishing()) {
                    return;
                }
                tt7Var.finishFragment();
                if (eVar == null || spannableStringBuilder == null) {
                    return;
                }
                bm.g3(new gl7(eVar, spannableStringBuilder, (byte) 12), 60L);
                return;
            case 14:
                cu7 cu7Var = (cu7) this.c;
                k3a k3aVar = (k3a) this.d;
                TLRPC.User user2 = (TLRPC.User) this.b;
                k3aVar.dismiss();
                cu7Var.a.presentFragment(ProfileActivity.b3(user2.id));
                return;
            case 15:
                cu7 cu7Var2 = (cu7) this.c;
                t06 t06Var = (t06) this.d;
                String str4 = (String) this.b;
                t06Var.v();
                nt7 nt7Var = cu7Var2.a;
                fs7 fs7Var2 = new fs7(nt7Var, nt7Var.getParentActivity());
                fs7Var2.C0(str4, false);
                fs7Var2.show();
                return;
            case 16:
                cu7 cu7Var3 = (cu7) this.c;
                String str5 = (String) this.d;
                by2 by2Var = (by2) this.b;
                nt7 nt7Var2 = cu7Var3.a;
                if (nt7Var2.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str5, null));
                        intent.putExtra("sms_body", by2Var.s(1));
                        nt7Var2.getParentActivity().startActivityForResult(intent, 500);
                        return;
                    } catch (Exception e15) {
                        cg4.g(e15, true);
                        return;
                    }
                }
                return;
            case 17:
                ((cu7) this.c).c((bb7) this.d, (CharacterStyle) this.b);
                return;
            case 18:
                bm.f3(new gl7((ta5) this.b, ((cu7) this.c).a.getMessagesStorage().i0(((TLRPC.TL_contact) this.d).user_id), (byte) 16));
                return;
            case 19:
                b();
                return;
            case 20:
                ((NotificationsSettingsActivity) this.c).F0((ArrayList) this.b, (sx2) this.d);
                return;
            case 21:
                oz7 oz7Var = (oz7) this.c;
                bb7 bb7Var2 = (bb7) this.d;
                e eVar2 = (e) this.b;
                TL_payments.TL_resolveStarGiftOffer tL_resolveStarGiftOffer = new TL_payments.TL_resolveStarGiftOffer();
                tL_resolveStarGiftOffer.offer_msg_id = bb7Var2.f1();
                tL_resolveStarGiftOffer.decline = true;
                ConnectionsManager.getInstance(oz7Var.c).sendRequestTyped(tL_resolveStarGiftOffer, new ch7(oz7Var, eVar2, b));
                return;
            case 22:
                boolean[] zArr = (boolean[]) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                xy7 xy7Var = (xy7) this.b;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                xy7Var.a(0L);
                return;
            case 23:
                boolean[] zArr2 = (boolean[]) this.c;
                u11 u11Var = (u11) this.d;
                de deVar = (de) this.b;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                u11Var.c(false);
                deVar.dismiss();
                return;
            case 24:
                c();
                return;
            case 25:
                d();
                return;
            case 26:
                e();
                return;
            case 27:
                f();
                return;
            case 28:
                g();
                return;
            default:
                o98 o98Var = (o98) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.b;
                int i14 = o98Var.M;
                s98 s98Var = o98Var.R;
                s98Var.B1();
                o98Var.K = false;
                if (tL_error == null) {
                    o98Var.r();
                    o98Var.q();
                    s98Var.C1.c(s98Var.F, (String) s98Var.t1.get("phone"), null, null, null, null, null, null, null, null, new h88(s98Var, (byte) 6), null);
                    return;
                }
                o98Var.L = tL_error.text;
                if ((i14 == 3 && ((i6 = o98Var.N) == 4 || i6 == 2)) || ((i14 == 2 && ((i4 = o98Var.N) == 4 || i4 == 3)) || (i14 == 4 && o98Var.N == 2))) {
                    o98Var.p();
                }
                if (i14 == 2) {
                    bm.B3(true);
                    sv7.e().a(o98Var, sv7.l4);
                } else if (i14 == 3) {
                    bm.A3(true);
                    sv7.e().a(o98Var, sv7.m4);
                }
                o98Var.J = true;
                if (i14 != 3) {
                    i5 = ((e) s98Var).currentAccount;
                    dk.c0(i5, tL_error, s98Var, verifyphone, new Object[0]);
                }
                s98Var.R1(true, false);
                if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                    if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                        o98Var.c(true);
                        s98Var.O1(null, 0, true);
                        return;
                    }
                    return;
                }
                int i15 = 0;
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = o98Var.d;
                    if (i15 >= editTextBoldCursorArr.length) {
                        editTextBoldCursorArr[0].requestFocus();
                        return;
                    } else {
                        editTextBoldCursorArr[i15].setText("");
                        i15++;
                    }
                }
                break;
        }
    }

    public /* synthetic */ gj7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
