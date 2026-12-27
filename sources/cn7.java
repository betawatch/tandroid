// default package

import android.content.Intent;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.SparseArray;
import android.util.SparseIntArray;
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
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class cn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cn7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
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
        ms7 ms7Var;
        boolean z2;
        ms7 ms7Var2;
        TLRPC.TL_messages_dialogs K0;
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
        ms7 ms7Var3 = (ms7) this.b;
        ArrayList arrayList5 = (ArrayList) this.c;
        Runnable runnable2 = (Runnable) this.d;
        try {
            SparseArray sparseArray2 = new SparseArray();
            int size3 = ms7Var3.L.size();
            for (int i9 = 0; i9 < size3; i9++) {
                cp7 cp7Var = (cp7) ms7Var3.L.get(i9);
                sparseArray2.put(cp7Var.a, cp7Var);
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
                        int i12 = wp7.A5;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (dialogFilter2.non_contacts) {
                        int i13 = wp7.A5;
                        i |= 2;
                    }
                    if (dialogFilter2.groups) {
                        int i14 = wp7.A5;
                        i |= 4;
                    }
                    if (dialogFilter2.broadcasts) {
                        int i15 = wp7.A5;
                        i |= 8;
                    }
                    if (dialogFilter2.bots) {
                        int i16 = wp7.A5;
                        i |= 16;
                    }
                    if (dialogFilter2.exclude_muted) {
                        int i17 = wp7.A5;
                        i |= 32;
                    }
                    if (dialogFilter2.exclude_read) {
                        int i18 = wp7.A5;
                        i2 = i | 64;
                    } else {
                        i2 = i;
                    }
                    ArrayList arrayList12 = arrayList6;
                    if (dialogFilter2.exclude_archived) {
                        int i19 = wp7.A5;
                        i2 |= 128;
                    }
                    if (dialogFilter2 instanceof TLRPC.TL_dialogFilterChatlist) {
                        int i20 = wp7.A5;
                        i2 = dialogFilter2.has_my_invites ? i2 | 1536 : i2 | 512;
                    }
                    int i21 = i10;
                    cp7 cp7Var2 = (cp7) ms7Var3.M.get(dialogFilter2.id);
                    if (cp7Var2 != null) {
                        sparseArray2.remove(dialogFilter2.id);
                        sparseArray = sparseArray2;
                        if (TextUtils.equals(cp7Var2.b, dialogFilter2.title.text) && c57.N(cp7Var2.c, dialogFilter2.title.entities)) {
                            z4 = false;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = dialogFilter2.title;
                            cp7Var2.b = tL_textWithEntities.text;
                            cp7Var2.c = tL_textWithEntities.entities;
                            z4 = true;
                        }
                        boolean z8 = cp7Var2.n;
                        boolean z9 = z4;
                        boolean z10 = dialogFilter2.title_noanimate;
                        if (z8 != z10) {
                            cp7Var2.n = z10;
                            z9 = true;
                        }
                        int i22 = (dialogFilter2.flags & TLObject.FLAG_27) != 0 ? dialogFilter2.color : -1;
                        if (cp7Var2.m != i22) {
                            cp7Var2.m = i22;
                            z9 = true;
                        }
                        if (cp7Var2.g != i2) {
                            cp7Var2.g = i2;
                            z5 = true;
                            z9 = true;
                        } else {
                            z5 = false;
                        }
                        HashSet hashSet2 = new HashSet(cp7Var2.h);
                        hashSet2.addAll(cp7Var2.i);
                        HashSet hashSet3 = new HashSet();
                        boolean z11 = z5;
                        if (cp7Var2.j.size() != 0) {
                            ArrayList arrayList13 = new ArrayList();
                            runnable = runnable2;
                            int size5 = cp7Var2.j.size();
                            ms7Var = ms7Var3;
                            int i23 = 0;
                            boolean z12 = false;
                            while (i23 < size5) {
                                int i24 = size5;
                                try {
                                    long keyAt = cp7Var2.j.keyAt(i23);
                                    if (cm3.B(keyAt)) {
                                        z12 = true;
                                    }
                                    arrayList13.add(Long.valueOf(keyAt));
                                    i23++;
                                    size5 = i24;
                                } catch (Exception e) {
                                    e = e;
                                    ms7Var3 = ms7Var;
                                    z = true;
                                    ms7Var3.p(e, z);
                                    return;
                                }
                            }
                            if (z12) {
                                linkedHashMap = new LinkedHashMap();
                                arrayList3 = arrayList8;
                                hashMap6 = hashMap8;
                                Collections.sort(arrayList13, new xm4(cp7Var2.j, (byte) 1));
                                int size6 = arrayList13.size();
                                int i25 = 0;
                                while (i25 < size6) {
                                    Long l = (Long) arrayList13.get(i25);
                                    if (cm3.B(l.longValue())) {
                                        arrayList4 = arrayList13;
                                        linkedHashMap.put(Integer.valueOf(i25), l);
                                    } else {
                                        arrayList4 = arrayList13;
                                    }
                                    i25++;
                                    arrayList13 = arrayList4;
                                }
                                size = cp7Var2.j.size();
                                i5 = 0;
                                while (true) {
                                    longSparseIntArray = cp7Var2.j;
                                    if (i5 < size) {
                                        break;
                                    }
                                    long keyAt2 = longSparseIntArray.keyAt(i5);
                                    if (!cm3.B(keyAt2)) {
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
                                    int size7 = cp7Var2.j.size();
                                    if (linkedHashMap != null) {
                                        while (true) {
                                            Long l2 = (Long) linkedHashMap.remove(Integer.valueOf(size7));
                                            if (l2 == null) {
                                                break;
                                            }
                                            cp7Var2.j.put(l2.longValue(), size7);
                                            size7++;
                                            linkedHashMap = linkedHashMap;
                                            hashSet = hashSet;
                                        }
                                    }
                                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                                    HashSet hashSet4 = hashSet;
                                    cp7Var2.j.put(valueOf2.longValue(), size7);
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
                                        cp7Var2.j.put(((Long) ((Map.Entry) it.next()).getValue()).longValue(), cp7Var2.j.size());
                                    }
                                }
                                z6 = z11;
                                z7 = z9;
                                i7 = 0;
                                while (i7 < 2) {
                                    ArrayList R1 = ms7.R1(i7 == 0 ? dialogFilter2.include_peers : dialogFilter2.exclude_peers);
                                    ArrayList arrayList14 = i7 == 0 ? cp7Var2.h : cp7Var2.i;
                                    if (i7 == 0) {
                                        ArrayList R12 = ms7.R1(dialogFilter2.pinned_peers);
                                        i8 = i7;
                                        for (int i28 = 0; i28 < R12.size(); i28++) {
                                            R1.remove(R12.get(i28));
                                        }
                                        R1.addAll(0, R12);
                                    } else {
                                        i8 = i7;
                                    }
                                    int size8 = R1.size();
                                    boolean z13 = R1.size() != arrayList14.size();
                                    if (!z13) {
                                        int i29 = 0;
                                        while (true) {
                                            if (i29 >= size8) {
                                                break;
                                            }
                                            int i30 = size8;
                                            if (!arrayList14.contains(R1.get(i29))) {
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
                                            cp7Var2.h = R1;
                                        } else {
                                            cp7Var2.i = R1;
                                        }
                                        z6 = true;
                                        z7 = true;
                                    }
                                    i7 = i8 + 1;
                                }
                                if (!hashSet3.isEmpty()) {
                                    hashMap10.put(Integer.valueOf(cp7Var2.a), hashSet3);
                                    z7 = true;
                                }
                                if (z7) {
                                    arrayList10.add(cp7Var2);
                                }
                                if (z6) {
                                    hashSet = hashSet5;
                                } else {
                                    hashSet = hashSet5;
                                    hashSet.add(Integer.valueOf(cp7Var2.a));
                                }
                                hashMap = hashMap7;
                                hashMap2 = hashMap10;
                                arrayList = arrayList3;
                                hashMap3 = hashMap6;
                            }
                        } else {
                            ms7Var = ms7Var3;
                            runnable = runnable2;
                        }
                        arrayList3 = arrayList8;
                        hashMap6 = hashMap8;
                        linkedHashMap = null;
                        size = cp7Var2.j.size();
                        i5 = 0;
                        while (true) {
                            longSparseIntArray = cp7Var2.j;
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
                        ms7Var = ms7Var3;
                        ArrayList arrayList15 = arrayList8;
                        HashMap hashMap11 = hashMap8;
                        sparseArray = sparseArray2;
                        runnable = runnable2;
                        try {
                            cp7 cp7Var3 = new cp7();
                            cp7Var3.a = dialogFilter2.id;
                            cp7Var3.g = i2;
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = dialogFilter2.title;
                            cp7Var3.b = tL_textWithEntities2.text;
                            cp7Var3.c = tL_textWithEntities2.entities;
                            cp7Var3.n = dialogFilter2.title_noanimate;
                            cp7Var3.m = (dialogFilter2.flags & TLObject.FLAG_27) != 0 ? dialogFilter2.color : -1;
                            cp7Var3.e = -1;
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
                                        if (!cp7Var3.h.contains(valueOf)) {
                                            cp7Var3.h.add(valueOf);
                                        }
                                        HashMap hashMap13 = hashMap10;
                                        int i33 = i31;
                                        z3 = true;
                                        try {
                                            cp7Var3.j.put(valueOf.longValue(), cp7Var3.j.size() + 1);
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
                                            ms7Var3 = ms7Var;
                                            ms7Var3.p(e, z);
                                            return;
                                        }
                                    }
                                }
                                int i34 = i31;
                                HashMap hashMap14 = hashMap7;
                                HashMap hashMap15 = hashMap10;
                                ArrayList<TLRPC.InputPeer> arrayList16 = i34 == 0 ? dialogFilter2.include_peers : dialogFilter2.exclude_peers;
                                ArrayList arrayList17 = i34 == 0 ? cp7Var3.h : cp7Var3.i;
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
                            arrayList10.add(cp7Var3);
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
                    ms7Var3 = ms7Var;
                    hashMap8 = hashMap3;
                    hashMap7 = hashMap;
                    i10 = i21 + 1;
                    arrayList5 = arrayList11;
                } catch (Exception e4) {
                    e = e4;
                    z2 = true;
                    z = z2;
                    ms7Var3.p(e, z);
                    return;
                }
            }
            ms7Var = ms7Var3;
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
                ms7Var2 = ms7Var;
                try {
                    K0 = new TLRPC.TL_messages_dialogs();
                } catch (Exception e5) {
                    e = e5;
                    ms7Var3 = ms7Var2;
                    z = true;
                    ms7Var3.p(e, z);
                    return;
                }
            } else {
                try {
                    ms7Var2 = ms7Var;
                } catch (Exception e6) {
                    e = e6;
                    ms7Var2 = ms7Var;
                    ms7Var3 = ms7Var2;
                    z = z2;
                    ms7Var3.p(e, z);
                    return;
                }
                try {
                    K0 = ms7Var2.K0(arrayList7, arrayList19, new ArrayList(), TextUtils.join(",", arrayList9));
                    int size11 = K0.dialogs.size();
                    for (int i36 = 0; i36 < size11; i36++) {
                        hashMap9.remove(Long.valueOf(K0.dialogs.get(i36).id));
                    }
                } catch (Exception e7) {
                    e = e7;
                    ms7Var3 = ms7Var2;
                    z = z2;
                    ms7Var3.p(e, z);
                    return;
                }
            }
            final TLRPC.TL_messages_dialogs tL_messages_dialogs = K0;
            final ArrayList arrayList20 = new ArrayList();
            if (!arrayList7.isEmpty()) {
                ms7Var2.n0(arrayList7, arrayList20, false);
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
                ms7Var2.S(TextUtils.join(str3, arrayList19), arrayList21);
                int size13 = arrayList21.size();
                for (int i38 = 0; i38 < size13; i38++) {
                    hashMap17.remove(Long.valueOf(((TLRPC.Chat) arrayList21.get(i38)).id));
                }
            }
            if (hashMap16.isEmpty() && hashMap17.isEmpty()) {
                if (hashMap9.isEmpty()) {
                    ms7Var3 = ms7Var2;
                    try {
                        ms7Var3.d1(tL_messages_dialogs, null, arrayList20, arrayList21, arrayList10, sparseArray3, arrayList18, hashMap18, hashSet, runnable3);
                        return;
                    } catch (Exception e8) {
                        e = e8;
                        z = z2;
                        ms7Var3.p(e, z);
                        return;
                    }
                }
            }
            ms7Var3 = ms7Var2;
            final wp7 messagesController = ms7Var3.getMessagesController();
            final TLRPC.TL_messages_dialogs tL_messages_dialogs2 = new TLRPC.TL_messages_dialogs();
            messagesController.getClass();
            Utilities.d.b(new Runnable() { // from class: xn7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:41:0x015f  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    kid kidVar;
                    wp7 wp7Var;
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
                    jxc jxcVar;
                    a6d a6dVar;
                    wp7 wp7Var2;
                    TLRPC.TL_messages_dialogs tL_messages_dialogs5;
                    TLRPC.TL_messages_dialogs tL_messages_dialogs6;
                    jxc jxcVar2;
                    ArrayList arrayList26;
                    ArrayList arrayList27;
                    ArrayList arrayList28;
                    TLRPC.TL_inputChannel tL_inputChannel;
                    ArrayList arrayList29;
                    ArrayList arrayList30 = new ArrayList();
                    Iterator it2 = hashMap16.entrySet().iterator();
                    loop0: while (true) {
                        kidVar = null;
                        while (true) {
                            boolean hasNext = it2.hasNext();
                            wp7Var = wp7.this;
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
                            if (kidVar == null) {
                                kidVar = new kid();
                                arrayList30.add(kidVar);
                            }
                            arrayList29 = arrayList30;
                            kidVar.id.add(wp7Var.t1((TLRPC.InputPeer) entry.getValue()));
                            if (kidVar.id.size() == 100) {
                                break;
                            } else {
                                arrayList30 = arrayList29;
                            }
                        }
                        arrayList30 = arrayList29;
                        wp7Var.U4(kidVar, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (kidVar != null) {
                        wp7Var.U4(kidVar, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    k4d k4dVar = null;
                    loop2: while (true) {
                        jxcVar = null;
                        for (Map.Entry entry2 : hashMap17.entrySet()) {
                            wp7Var2 = wp7Var;
                            TLRPC.InputPeer inputPeer4 = (TLRPC.InputPeer) entry2.getValue();
                            tL_messages_dialogs5 = tL_messages_dialogs3;
                            tL_messages_dialogs6 = tL_messages_dialogs4;
                            if (inputPeer4.chat_id != 0) {
                                if (k4dVar == null) {
                                    k4dVar = new k4d();
                                    arrayList30.add(k4dVar);
                                }
                                k4dVar.id.add((Long) entry2.getKey());
                                if (k4dVar.id.size() == 100) {
                                    tL_messages_dialogs3 = tL_messages_dialogs5;
                                    wp7Var = wp7Var2;
                                    tL_messages_dialogs4 = tL_messages_dialogs6;
                                    wp7Var.U4(k4dVar, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                                    k4dVar = null;
                                } else {
                                    tL_messages_dialogs3 = tL_messages_dialogs5;
                                    wp7Var = wp7Var2;
                                    tL_messages_dialogs4 = tL_messages_dialogs6;
                                }
                            } else if (inputPeer4.channel_id != 0) {
                                if (jxcVar == null) {
                                    jxcVar2 = new jxc();
                                    arrayList30.add(jxcVar2);
                                } else {
                                    jxcVar2 = jxcVar;
                                }
                                ArrayList<TLRPC.InputChannel> arrayList31 = jxcVar2.id;
                                arrayList26 = arrayList22;
                                if (inputPeer4.access_hash == 0) {
                                    arrayList27 = arrayList23;
                                    TLRPC.Chat O0 = wp7.w1(aee.w0).O0(Long.valueOf(inputPeer4.channel_id));
                                    if (O0 != null && O0.access_hash == 0 && O0.fromMessageId != 0 && O0.fromMessageDialogId != 0) {
                                        TLRPC.TL_inputChannelFromMessage tL_inputChannelFromMessage = new TLRPC.TL_inputChannelFromMessage();
                                        arrayList28 = arrayList24;
                                        tL_inputChannelFromMessage.channel_id = inputPeer4.channel_id;
                                        tL_inputChannelFromMessage.peer = wp7.w1(aee.w0).n1(O0.fromMessageDialogId);
                                        tL_inputChannelFromMessage.msg_id = O0.fromMessageId;
                                        tL_inputChannel = tL_inputChannelFromMessage;
                                        arrayList31.add(tL_inputChannel);
                                        if (jxcVar2.id.size() != 100) {
                                            break;
                                        }
                                        tL_messages_dialogs3 = tL_messages_dialogs5;
                                        wp7Var = wp7Var2;
                                        tL_messages_dialogs4 = tL_messages_dialogs6;
                                        arrayList24 = arrayList28;
                                        arrayList22 = arrayList26;
                                        arrayList23 = arrayList27;
                                        jxcVar = jxcVar2;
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
                                if (jxcVar2.id.size() != 100) {
                                }
                            } else {
                                tL_messages_dialogs3 = tL_messages_dialogs5;
                                wp7Var = wp7Var2;
                                tL_messages_dialogs4 = tL_messages_dialogs6;
                            }
                        }
                        tL_messages_dialogs3 = tL_messages_dialogs5;
                        wp7Var = wp7Var2;
                        tL_messages_dialogs4 = tL_messages_dialogs6;
                        arrayList24 = arrayList28;
                        arrayList22 = arrayList26;
                        arrayList23 = arrayList27;
                        wp7Var.U4(jxcVar2, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (k4dVar != null) {
                        wp7Var.U4(k4dVar, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (jxcVar != null) {
                        wp7Var.U4(jxcVar, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    wp7 wp7Var3 = wp7Var;
                    loop4: while (true) {
                        a6dVar = null;
                        for (Map.Entry entry3 : hashMap9.entrySet()) {
                            if (a6dVar == null) {
                                a6dVar = new a6d();
                                arrayList30.add(a6dVar);
                            }
                            b3c b3cVar = new b3c();
                            b3cVar.peer = (TLRPC.InputPeer) entry3.getValue();
                            a6dVar.peers.add(b3cVar);
                            if (a6dVar.peers.size() == 100) {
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
                        wp7Var3.U4(a6dVar, arrayList32, tL_messages_dialogs7, tL_messages_dialogs8, arrayList33, arrayList34, arrayList35, sparseArray5, arrayList36, hashMap20, hashSet7, runnable4);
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
                    if (a6dVar != null) {
                        wp7Var3.U4(a6dVar, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                }
            });
        } catch (Exception e9) {
            e = e9;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013d  */
    /* JADX WARN: Type inference failed for: r12v10, types: [oo6] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v7 */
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
        z48 z48Var = (z48) this.b;
        String str2 = (String) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = z48Var.n;
        String lowerCase = str2.trim().toLowerCase();
        if (lowerCase.length() == 0) {
            an.h3(new cb7(z48Var, new ArrayList(), new ArrayList(), new ArrayList()));
            return;
        }
        ?? r5 = 1;
        boolean z = false;
        String S02 = oo6.D0().S0(lowerCase, true, false);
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
            c58 c58Var = (c58) arrayList2.get(i5);
            String[] strArr4 = strArr3;
            if (cm3.B(c58Var.d)) {
                strArr = strArr2;
                TLRPC.EncryptedChat c1 = notificationsCustomSettingsActivity.getMessagesController().c1(Integer.valueOf((int) (c58Var.d & 4294967295L)));
                if (c1 != null) {
                    i = i5;
                    TLRPC.User b2 = notificationsCustomSettingsActivity.getMessagesController().b2(Long.valueOf(c1.user_id));
                    if (b2 != null) {
                        strArr4[z ? 1 : 0] = a03.m(z ? 1 : 0, b2.first_name, b2.last_name);
                        strArr4[r5 == true ? 1 : 0] = nee.p(b2);
                    }
                } else {
                    i = i5;
                }
            } else {
                strArr = strArr2;
                i = i5;
                if (cm3.D(c58Var.d)) {
                    TLRPC.User b22 = notificationsCustomSettingsActivity.getMessagesController().b2(Long.valueOf(c58Var.d));
                    if (b22 != null && !b22.deleted) {
                        strArr4[z ? 1 : 0] = a03.m(z ? 1 : 0, b22.first_name, b22.last_name);
                        strArr4[r5 == true ? 1 : 0] = nee.p(b22);
                        chat = b22;
                        obj = chat;
                        String str3 = strArr4[z ? 1 : 0];
                        strArr4[z ? 1 : 0] = str3.toLowerCase();
                        S0 = oo6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
                            if ((str5 == null || !(str5.startsWith(str4) || dd9.s(" ", str4, strArr4[r19]))) && (S0 == null || !(S0.startsWith(str4) || dd9.s(" ", str4, S0)))) {
                                String str6 = strArr4[i7];
                                i3 = (str6 == null || !str6.startsWith(str4)) ? i6 : 2;
                            } else {
                                i3 = i7;
                            }
                            r5 = i7;
                            if (i3 != 0) {
                                if (i3 == r5) {
                                    arrayList5.add(an.s0(str3, null, str4));
                                } else {
                                    arrayList5.add(an.s0("@" + strArr4[r5 == true ? 1 : 0], null, "@" + str4));
                                }
                                arrayList4.add(c58Var);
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
                    TLRPC.Chat O0 = notificationsCustomSettingsActivity.getMessagesController().O0(Long.valueOf(-c58Var.d));
                    if (O0 != null) {
                        if (!O0.left && !O0.kicked && O0.migrated_to == null) {
                            strArr4[z ? 1 : 0] = O0.title;
                            strArr4[r5 == true ? 1 : 0] = xg2.K(O0, z);
                            chat = O0;
                            obj = chat;
                            String str32 = strArr4[z ? 1 : 0];
                            strArr4[z ? 1 : 0] = str32.toLowerCase();
                            S0 = oo6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
            S0 = oo6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
        an.h3(new cb7(z48Var, arrayList4, arrayList5, arrayList3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:292:0x055f, code lost:
    
        if (r3 != 0) goto L240;
     */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:304:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x05c3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SparseIntArray sparseIntArray;
        SQLiteCursor sQLiteCursor;
        Exception e;
        dv6 dv6Var;
        SQLitePreparedStatement sQLitePreparedStatement;
        int currentTime;
        int i;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement2;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        NativeByteBuffer nativeByteBuffer3;
        NativeByteBuffer nativeByteBuffer4;
        int i2;
        SQLiteCursor sQLiteCursor2;
        NativeByteBuffer byteBufferValue;
        TL_ephemeral.EphemeralMessage X;
        int i3;
        byte b = 6;
        long j = 0;
        TLRPC.User user = null;
        user = null;
        int i4 = 0;
        switch (this.a) {
            case 0:
                wp7 wp7Var = (wp7) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                Runnable runnable = (Runnable) this.d;
                wp7Var.q4(updates.users, false);
                wp7Var.j4(updates.chats, false);
                runnable.run();
                return;
            case 1:
                ((wp7) this.b).getNotificationsController().K((ArrayList) this.c, !(((woc) this.d) instanceof zoc), false, null);
                return;
            case 2:
                wp7 wp7Var2 = (wp7) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.d;
                if (!arrayList.isEmpty()) {
                    an.h3(new dk7(wp7Var2, arrayList, b));
                }
                wp7Var2.getMessagesStorage().o1(updates_channeldifference.new_messages, true, false, false, wp7Var2.getDownloadController().l(), false, 0, 0L);
                return;
            case 3:
                wp7 wp7Var3 = (wp7) this.b;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.c;
                chatFull.about = (String) this.d;
                wp7Var3.getMessagesStorage().T1(chatFull, false);
                q28 notificationCenter = wp7Var3.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, chatFull, 0, bool, bool);
                return;
            case 4:
                rp7 rp7Var = (rp7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = rp7Var.c;
                if (tLObject instanceof cpc) {
                    cpc cpcVar = (cpc) tLObject;
                    if (rp7Var.d <= 0 && arrayList3.size() == 1) {
                        if (((hh7) arrayList3.get(0)).I0() == null || arrayList2.isEmpty() || ((hh7) arrayList2.get(0)).I0() == null || ((hh7) arrayList3.get(0)).I0().id != ((hh7) arrayList2.get(0)).I0().id) {
                            arrayList3.clear();
                        } else {
                            arrayList2.remove(0);
                        }
                    }
                    rp7Var.d = cpcVar.count;
                    arrayList3.addAll(arrayList2);
                    rp7Var.e = arrayList3.size() >= rp7Var.d;
                }
                rp7Var.f = false;
                q28.f(rp7Var.a).k(q28.a4, rp7Var);
                return;
            case 5:
                ms7 ms7Var = (ms7) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                fk7 fk7Var = (fk7) this.d;
                ms7Var.getClass();
                int size = arrayList4.size();
                while (i4 < size) {
                    Object obj = arrayList4.get(i4);
                    i4++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage = (TL_ephemeral.EphemeralMessage) obj;
                    long n = cm3.n(ephemeralMessage.peer_id);
                    long n2 = cm3.n(ephemeralMessage.from_id);
                    int i5 = ephemeralMessage.anchor_msg_id;
                    vv6 vv6Var = ms7Var.r0;
                    int i6 = ephemeralMessage.id;
                    dv6 dv6Var2 = (dv6) vv6Var.a;
                    SparseIntArray sparseIntArray2 = (SparseIntArray) dv6Var2.f(n);
                    long j2 = j;
                    if (sparseIntArray2 == null) {
                        sparseIntArray = new SparseIntArray();
                        dv6Var2.k(n, sparseIntArray);
                    } else {
                        sparseIntArray = sparseIntArray2;
                    }
                    sparseIntArray.put(i5, i6);
                    TLRPC.Message d0 = ms7Var.d0(n, i5);
                    if (d0 != null) {
                        ephemeralMessage.peer_id = d0.peer_id;
                        ephemeralMessage.from_id = d0.from_id;
                        ephemeralMessage.out = d0.out;
                        if (n2 > j2) {
                            ephemeralMessage.via_bot_id = n2;
                        }
                    }
                    j = j2;
                }
                ms7Var.l1(arrayList4, true);
                fk7Var.run();
                return;
            case 6:
                ms7 ms7Var2 = (ms7) this.b;
                dv6 dv6Var3 = (dv6) this.c;
                dv6 dv6Var4 = (dv6) this.d;
                if (dv6Var3 != null) {
                    try {
                        int m = dv6Var3.m();
                        for (int i7 = 0; i7 < m; i7++) {
                            SQLiteDatabase sQLiteDatabase = ms7Var2.b;
                            Locale locale = Locale.US;
                            sQLiteDatabase.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) dv6Var3.n(i7)) + ") AND uid = " + dv6Var3.j(i7) + " AND media = 0").stepThis().dispose();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = null;
                        try {
                            ms7Var2.p(e, true);
                            if (sQLiteCursor == null) {
                            }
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
                if (dv6Var4 != null) {
                    int m2 = dv6Var4.m();
                    for (int i8 = 0; i8 < m2; i8++) {
                        SQLiteDatabase sQLiteDatabase2 = ms7Var2.b;
                        Locale locale2 = Locale.US;
                        sQLiteDatabase2.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) dv6Var4.n(i8)) + ") AND uid = " + dv6Var4.j(i8) + " AND media = 1").stepThis().dispose();
                    }
                }
                SQLiteCursor queryFinalized = ms7Var2.b.queryFinalized("SELECT mid, date, media, uid FROM enc_tasks_v4 WHERE date = (SELECT min(date) FROM enc_tasks_v4)", new Object[0]);
                int i9 = 0;
                dv6 dv6Var5 = null;
                dv6 dv6Var6 = null;
                while (queryFinalized.next()) {
                    try {
                        int intValue = queryFinalized.intValue(0);
                        i9 = queryFinalized.intValue(1);
                        int intValue2 = queryFinalized.intValue(2);
                        long longValue = queryFinalized.longValue(3);
                        if (intValue2 == -1) {
                            if (intValue > 0) {
                                if (dv6Var6 == null) {
                                    dv6Var6 = new dv6();
                                }
                                dv6Var = dv6Var6;
                            }
                            if (dv6Var5 == null) {
                                dv6Var5 = new dv6();
                            }
                            dv6Var = dv6Var5;
                        }
                        ArrayList arrayList5 = (ArrayList) dv6Var.f(longValue);
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                            dv6Var.k(longValue, arrayList5);
                        }
                        arrayList5.add(Integer.valueOf(intValue));
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = queryFinalized;
                        ms7Var2.p(e, true);
                        if (sQLiteCursor == null) {
                            sQLiteCursor.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = queryFinalized;
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                }
                queryFinalized.dispose();
                wp7 messagesController = ms7Var2.getMessagesController();
                messagesController.getClass();
                Utilities.d.b(new ug6((Object) messagesController, (Object) dv6Var5, (Object) dv6Var6, i9, (byte) 11));
                return;
            case 7:
                ms7 ms7Var3 = (ms7) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    if (str.length() != 0) {
                        SQLiteDatabase sQLiteDatabase3 = ms7Var3.b;
                        Locale locale3 = Locale.US;
                        sQLiteDatabase3.executeFast("UPDATE user_phones_v7 SET deleted = 0 WHERE sphone IN(" + str + ")").stepThis().dispose();
                    }
                    if (str2.length() != 0) {
                        SQLiteDatabase sQLiteDatabase4 = ms7Var3.b;
                        Locale locale4 = Locale.US;
                        sQLiteDatabase4.executeFast("UPDATE user_phones_v7 SET deleted = 1 WHERE sphone IN(" + str2 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    ms7Var3.p(e4, true);
                    return;
                }
            case 8:
                ms7 ms7Var4 = (ms7) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str3 = (String) this.d;
                try {
                    currentTime = ms7Var4.getConnectionsManager().getCurrentTime();
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLitePreparedStatement = null;
                }
                try {
                    if (!(tLObject2 instanceof TLRPC.TL_messages_botCallbackAnswer)) {
                        if (tLObject2 instanceof TLRPC.TL_messages_botResults) {
                            i = ((TLRPC.TL_messages_botResults) tLObject2).cache_time;
                        }
                        executeFast = ms7Var4.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
                        NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(tLObject2.getObjectSize());
                        tLObject2.serializeToStream(nativeByteBuffer5);
                        executeFast.bindString(1, str3);
                        executeFast.bindInteger(2, currentTime);
                        executeFast.bindByteBuffer(3, nativeByteBuffer5);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer5.reuse();
                        return;
                    }
                    i = ((TLRPC.TL_messages_botCallbackAnswer) tLObject2).cache_time;
                    NativeByteBuffer nativeByteBuffer52 = new NativeByteBuffer(tLObject2.getObjectSize());
                    tLObject2.serializeToStream(nativeByteBuffer52);
                    executeFast.bindString(1, str3);
                    executeFast.bindInteger(2, currentTime);
                    executeFast.bindByteBuffer(3, nativeByteBuffer52);
                    executeFast.step();
                    executeFast.dispose();
                    nativeByteBuffer52.reuse();
                    return;
                } catch (Exception e6) {
                    e = e6;
                    sQLitePreparedStatement = executeFast;
                    try {
                        ms7Var4.p(e, true);
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th5) {
                        th = th5;
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    sQLitePreparedStatement = executeFast;
                    if (sQLitePreparedStatement != null) {
                    }
                    throw th;
                }
                currentTime += i;
                executeFast = ms7Var4.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
            case 9:
                ms7 ms7Var5 = (ms7) this.b;
                a2c a2cVar = (a2c) this.c;
                a2c a2cVar2 = (a2c) this.d;
                try {
                    sQLitePreparedStatement2 = ms7Var5.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
                    try {
                        sQLitePreparedStatement2.requery();
                        sQLitePreparedStatement2.bindInteger(1, 1);
                        if (a2cVar == null || a2cVar.peer == null) {
                            sQLitePreparedStatement2.bindNull(2);
                            nativeByteBuffer3 = null;
                        } else {
                            nativeByteBuffer3 = new NativeByteBuffer(a2cVar.getObjectSize());
                            try {
                                a2cVar.serializeToStream(nativeByteBuffer3);
                                sQLitePreparedStatement2.bindByteBuffer(2, nativeByteBuffer3);
                            } catch (Exception e7) {
                                e = e7;
                                nativeByteBuffer = nativeByteBuffer3;
                                nativeByteBuffer2 = null;
                                try {
                                    ms7Var5.p(e, true);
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
                            } catch (Throwable th8) {
                                th = th8;
                                nativeByteBuffer = nativeByteBuffer3;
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
                        if (a2cVar2 == null || a2cVar2.peer == null) {
                            sQLitePreparedStatement2.bindNull(3);
                            nativeByteBuffer4 = null;
                        } else {
                            NativeByteBuffer nativeByteBuffer6 = new NativeByteBuffer(a2cVar2.getObjectSize());
                            try {
                                a2cVar2.serializeToStream(nativeByteBuffer6);
                                sQLitePreparedStatement2.bindByteBuffer(3, nativeByteBuffer6);
                                nativeByteBuffer4 = nativeByteBuffer6;
                            } catch (Exception e8) {
                                e = e8;
                                nativeByteBuffer2 = nativeByteBuffer6;
                                nativeByteBuffer = nativeByteBuffer3;
                                ms7Var5.p(e, true);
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
                            } catch (Throwable th9) {
                                th = th9;
                                nativeByteBuffer2 = nativeByteBuffer6;
                                nativeByteBuffer = nativeByteBuffer3;
                                if (nativeByteBuffer != null) {
                                }
                                if (nativeByteBuffer2 != null) {
                                }
                                if (sQLitePreparedStatement2 != null) {
                                }
                                throw th;
                            }
                        }
                    } catch (Exception e9) {
                        e = e9;
                        nativeByteBuffer = null;
                        nativeByteBuffer2 = null;
                        ms7Var5.p(e, true);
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
                } catch (Exception e10) {
                    e = e10;
                    sQLitePreparedStatement2 = null;
                } catch (Throwable th11) {
                    th = th11;
                    sQLitePreparedStatement2 = null;
                }
                try {
                    sQLitePreparedStatement2.bindLong(4, System.currentTimeMillis());
                    sQLitePreparedStatement2.step();
                    if (nativeByteBuffer3 != null) {
                        nativeByteBuffer3.reuse();
                    }
                    if (nativeByteBuffer4 != null) {
                        nativeByteBuffer4.reuse();
                    }
                } catch (Exception e11) {
                    e = e11;
                    nativeByteBuffer2 = nativeByteBuffer4;
                    nativeByteBuffer = nativeByteBuffer3;
                    ms7Var5.p(e, true);
                    if (nativeByteBuffer != null) {
                    }
                    if (nativeByteBuffer2 != null) {
                    }
                    if (sQLitePreparedStatement2 == null) {
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                } catch (Throwable th12) {
                    th = th12;
                    nativeByteBuffer2 = nativeByteBuffer4;
                    nativeByteBuffer = nativeByteBuffer3;
                    if (nativeByteBuffer != null) {
                    }
                    if (nativeByteBuffer2 != null) {
                    }
                    if (sQLitePreparedStatement2 != null) {
                    }
                    throw th;
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 10:
                ((ms7) this.b).getNotificationCenter().k(52, Long.valueOf(hh7.E0(((hh7) this.c).k)), (ArrayList) this.d);
                return;
            case 11:
                ms7 ms7Var6 = (ms7) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                nr1 nr1Var = (nr1) this.d;
                long e12 = ms7Var6.getUserConfig().e();
                int size2 = arrayList6.size();
                while (i2 < size2) {
                    int i10 = i2 + 1;
                    hh7 hh7Var = (hh7) arrayList6.get(i2);
                    if (!hh7Var.r1 && !hh7.m4(hh7Var.k)) {
                        try {
                            sQLiteCursor2 = ms7Var6.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = ? AND mid = ?", Long.valueOf(hh7.E0(hh7Var.k)), Integer.valueOf(hh7Var.i1()));
                            try {
                                try {
                                    if (sQLiteCursor2.next() && (byteBufferValue = sQLiteCursor2.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        TLdeserialize.readAttachPath(byteBufferValue, e12);
                                        byteBufferValue.reuse();
                                        hh7Var.k.attachPath = TLdeserialize.attachPath;
                                        hh7Var.L(true);
                                    }
                                } catch (Throwable th13) {
                                    th = th13;
                                    if (sQLiteCursor2 != null) {
                                        sQLiteCursor2.dispose();
                                    }
                                    throw th;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                lk4.g(e, true);
                                i2 = sQLiteCursor2 == null ? i10 : 0;
                                sQLiteCursor2.dispose();
                            }
                        } catch (Exception e14) {
                            e = e14;
                            sQLiteCursor2 = null;
                        } catch (Throwable th14) {
                            th = th14;
                            sQLiteCursor2 = null;
                        }
                        sQLiteCursor2.dispose();
                    }
                }
                an.h3(nr1Var);
                return;
            case 12:
                a();
                return;
            case 13:
                ms7 ms7Var7 = (ms7) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ek7 ek7Var = (ek7) this.d;
                ms7Var7.getClass();
                int size3 = arrayList7.size();
                while (i4 < size3) {
                    Object obj2 = arrayList7.get(i4);
                    i4++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage2 = (TL_ephemeral.EphemeralMessage) obj2;
                    if (ephemeralMessage2.top_msg_id == 0 && (X = ms7Var7.X(ephemeralMessage2.id, cm3.n(ephemeralMessage2.peer_id))) != null && (i3 = X.top_msg_id) != 0) {
                        ephemeralMessage2.top_msg_id = i3;
                        TLRPC.MessageReplyHeader messageReplyHeader = ephemeralMessage2.reply_to;
                        if (messageReplyHeader != null) {
                            messageReplyHeader.forum_topic = true;
                        }
                        ephemeralMessage2.flags |= 2;
                    }
                }
                ms7Var7.l1(arrayList7, true);
                ek7Var.run();
                return;
            case 14:
                an.h3(new qq7((de5) this.d, ms7.b0(((dz7) this.b).a).j0(((TLRPC.TL_contact) this.c).user_id), (byte) 19));
                return;
            case 15:
                dz7 dz7Var = (dz7) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                de5 de5Var = (de5) this.d;
                if (tLObject3 instanceof aic) {
                    aic aicVar = (aic) tLObject3;
                    wp7.w1(dz7Var.a).q4(aicVar.users, false);
                    wp7.w1(dz7Var.a).j4(aicVar.chats, false);
                    long n3 = cm3.n(aicVar.peer);
                    if (n3 >= 0) {
                        user = wp7.w1(dz7Var.a).b2(Long.valueOf(n3));
                    }
                }
                de5Var.a(user);
                return;
            case 16:
                ((k08) this.b).l1((TLObject) this.c, (g08) this.d);
                return;
            case 17:
                ((k08) this.b).q1((TLObject) this.c, (b1d) this.d);
                return;
            case 18:
                q08 q08Var = (q08) this.b;
                e eVar = (e) this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) this.d;
                if (q08Var.isFinishing()) {
                    return;
                }
                q08Var.finishFragment();
                if (eVar == null || spannableStringBuilder == null) {
                    return;
                }
                an.i3(new qq7(eVar, spannableStringBuilder, (byte) 24), 60L);
                return;
            case 19:
                y08 y08Var = (y08) this.b;
                jba jbaVar = (jba) this.c;
                TLRPC.User user2 = (TLRPC.User) this.d;
                jbaVar.dismiss();
                y08Var.a.presentFragment(ProfileActivity.m3(user2.id));
                return;
            case 20:
                y08 y08Var2 = (y08) this.b;
                w66 w66Var = (w66) this.c;
                String str4 = (String) this.d;
                w66Var.v();
                k08 k08Var = y08Var2.a;
                dz7 dz7Var2 = new dz7(k08Var, k08Var.getParentActivity());
                dz7Var2.D0(str4, false);
                dz7Var2.show();
                return;
            case 21:
                y08 y08Var3 = (y08) this.b;
                String str5 = (String) this.c;
                a03 a03Var = (a03) this.d;
                k08 k08Var2 = y08Var3.a;
                if (k08Var2.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str5, null));
                        intent.putExtra("sms_body", a03Var.s(1));
                        k08Var2.getParentActivity().startActivityForResult(intent, 500);
                        return;
                    } catch (Exception e15) {
                        lk4.g(e15, true);
                        return;
                    }
                }
                return;
            case 22:
                ((y08) this.b).c((hh7) this.c, (CharacterStyle) this.d);
                return;
            case 23:
                an.h3(new qq7((jg5) this.d, ((y08) this.b).a.getMessagesStorage().j0(((TLRPC.TL_contact) this.c).user_id), (byte) 28));
                return;
            case 24:
                b();
                return;
            case 25:
                ((NotificationsSettingsActivity) this.b).M0((ArrayList) this.c, (qz2) this.d);
                return;
            case 26:
                n68 n68Var = (n68) this.b;
                hh7 hh7Var2 = (hh7) this.c;
                e eVar2 = (e) this.d;
                mdd mddVar = new mdd();
                mddVar.offer_msg_id = hh7Var2.i1();
                mddVar.decline = true;
                ConnectionsManager.getInstance(n68Var.c).sendRequestTyped(mddVar, new pm7(n68Var, eVar2, b));
                return;
            case 27:
                boolean[] zArr = (boolean[]) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                w58 w58Var = (w58) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                Runnable runnable2 = runnableArr[0];
                if (runnable2 != null) {
                    runnable2.run();
                }
                w58Var.a(0L);
                return;
            case 28:
                boolean[] zArr2 = (boolean[]) this.b;
                e31 e31Var = (e31) this.c;
                df dfVar = (df) this.d;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                e31Var.c(false);
                dfVar.dismiss();
                return;
            default:
                v9b v9bVar = (v9b) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                String str6 = (String) this.d;
                e T = LaunchActivity.T();
                w51 w51Var = v9bVar != null ? (w51) v9bVar.run() : null;
                if (w51Var == null) {
                    w51Var = T != null ? w51.b0(T) : w51.Y();
                }
                TLRPC.Document document = starGift.getDocument();
                p51 q = document != null ? w51Var.q(document, str6) : w51Var.Q(R.raw.contact_check, 36, str6);
                q.u = true;
                q.j();
                return;
        }
    }
}
