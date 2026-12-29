// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.widget.FrameLayout;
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
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class kh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kh7(Object obj, Object obj2, Object obj3, byte b) {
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
        cn7 cn7Var;
        boolean z2;
        cn7 cn7Var2;
        zdd L0;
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
        h0c h0cVar;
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
        cn7 cn7Var3 = (cn7) this.b;
        ArrayList arrayList5 = (ArrayList) this.c;
        Runnable runnable2 = (Runnable) this.d;
        try {
            SparseArray sparseArray2 = new SparseArray();
            int size3 = cn7Var3.L.size();
            for (int i9 = 0; i9 < size3; i9++) {
                sj7 sj7Var = (sj7) cn7Var3.L.get(i9);
                sparseArray2.put(sj7Var.a, sj7Var);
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
                    h0c h0cVar2 = (h0c) arrayList5.get(i10);
                    int i11 = size4;
                    arrayList6.add(Integer.valueOf(h0cVar2.id));
                    if (h0cVar2.contacts) {
                        int i12 = mk7.A5;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (h0cVar2.non_contacts) {
                        int i13 = mk7.A5;
                        i |= 2;
                    }
                    if (h0cVar2.groups) {
                        int i14 = mk7.A5;
                        i |= 4;
                    }
                    if (h0cVar2.broadcasts) {
                        int i15 = mk7.A5;
                        i |= 8;
                    }
                    if (h0cVar2.bots) {
                        int i16 = mk7.A5;
                        i |= 16;
                    }
                    if (h0cVar2.exclude_muted) {
                        int i17 = mk7.A5;
                        i |= 32;
                    }
                    if (h0cVar2.exclude_read) {
                        int i18 = mk7.A5;
                        i2 = i | 64;
                    } else {
                        i2 = i;
                    }
                    ArrayList arrayList12 = arrayList6;
                    if (h0cVar2.exclude_archived) {
                        int i19 = mk7.A5;
                        i2 |= 128;
                    }
                    if (h0cVar2 instanceof k0c) {
                        int i20 = mk7.A5;
                        i2 = h0cVar2.has_my_invites ? i2 | 1536 : i2 | 512;
                    }
                    int i21 = i10;
                    sj7 sj7Var2 = (sj7) cn7Var3.M.get(h0cVar2.id);
                    if (sj7Var2 != null) {
                        sparseArray2.remove(h0cVar2.id);
                        sparseArray = sparseArray2;
                        if (TextUtils.equals(sj7Var2.b, h0cVar2.title.text) && zz6.N(sj7Var2.c, h0cVar2.title.entities)) {
                            z4 = false;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = h0cVar2.title;
                            sj7Var2.b = tL_textWithEntities.text;
                            sj7Var2.c = tL_textWithEntities.entities;
                            z4 = true;
                        }
                        boolean z8 = sj7Var2.n;
                        boolean z9 = z4;
                        boolean z10 = h0cVar2.title_noanimate;
                        if (z8 != z10) {
                            sj7Var2.n = z10;
                            z9 = true;
                        }
                        int i22 = (h0cVar2.flags & TLObject.FLAG_27) != 0 ? h0cVar2.color : -1;
                        if (sj7Var2.m != i22) {
                            sj7Var2.m = i22;
                            z9 = true;
                        }
                        if (sj7Var2.g != i2) {
                            sj7Var2.g = i2;
                            z5 = true;
                            z9 = true;
                        } else {
                            z5 = false;
                        }
                        HashSet hashSet2 = new HashSet(sj7Var2.h);
                        hashSet2.addAll(sj7Var2.i);
                        HashSet hashSet3 = new HashSet();
                        boolean z11 = z5;
                        if (sj7Var2.j.size() != 0) {
                            ArrayList arrayList13 = new ArrayList();
                            runnable = runnable2;
                            int size5 = sj7Var2.j.size();
                            cn7Var = cn7Var3;
                            int i23 = 0;
                            boolean z12 = false;
                            while (i23 < size5) {
                                int i24 = size5;
                                try {
                                    long keyAt = sj7Var2.j.keyAt(i23);
                                    if (gj3.B(keyAt)) {
                                        z12 = true;
                                    }
                                    arrayList13.add(Long.valueOf(keyAt));
                                    i23++;
                                    size5 = i24;
                                } catch (Exception e) {
                                    e = e;
                                    cn7Var3 = cn7Var;
                                    z = true;
                                    cn7Var3.p(e, z);
                                    return;
                                }
                            }
                            if (z12) {
                                linkedHashMap = new LinkedHashMap();
                                arrayList3 = arrayList8;
                                hashMap6 = hashMap8;
                                Collections.sort(arrayList13, new hj4(sj7Var2.j, (byte) 1));
                                int size6 = arrayList13.size();
                                int i25 = 0;
                                while (i25 < size6) {
                                    Long l = (Long) arrayList13.get(i25);
                                    if (gj3.B(l.longValue())) {
                                        arrayList4 = arrayList13;
                                        linkedHashMap.put(Integer.valueOf(i25), l);
                                    } else {
                                        arrayList4 = arrayList13;
                                    }
                                    i25++;
                                    arrayList13 = arrayList4;
                                }
                                size = sj7Var2.j.size();
                                i5 = 0;
                                while (true) {
                                    longSparseIntArray = sj7Var2.j;
                                    if (i5 < size) {
                                        break;
                                    }
                                    long keyAt2 = longSparseIntArray.keyAt(i5);
                                    if (!gj3.B(keyAt2)) {
                                        hashSet3.add(Long.valueOf(keyAt2));
                                        hashSet2.remove(Long.valueOf(keyAt2));
                                    }
                                    i5++;
                                }
                                longSparseIntArray.clear();
                                size2 = h0cVar2.pinned_peers.size();
                                i6 = 0;
                                while (i6 < size2) {
                                    g8c g8cVar = h0cVar2.pinned_peers.get(i6);
                                    int i26 = size2;
                                    int i27 = i6;
                                    long j = g8cVar.user_id;
                                    if (j != 0) {
                                        valueOf2 = Long.valueOf(j);
                                    } else {
                                        long j2 = g8cVar.chat_id;
                                        if (j2 == 0) {
                                            j2 = g8cVar.channel_id;
                                        }
                                        valueOf2 = Long.valueOf(-j2);
                                    }
                                    int size7 = sj7Var2.j.size();
                                    if (linkedHashMap != null) {
                                        while (true) {
                                            Long l2 = (Long) linkedHashMap.remove(Integer.valueOf(size7));
                                            if (l2 == null) {
                                                break;
                                            }
                                            sj7Var2.j.put(l2.longValue(), size7);
                                            size7++;
                                            linkedHashMap = linkedHashMap;
                                            hashSet = hashSet;
                                        }
                                    }
                                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                                    HashSet hashSet4 = hashSet;
                                    sj7Var2.j.put(valueOf2.longValue(), size7);
                                    hashSet2.remove(valueOf2);
                                    if (!hashSet3.remove(valueOf2)) {
                                        if (!hashMap9.containsKey(valueOf2)) {
                                            arrayList9.add(valueOf2);
                                            hashMap9.put(valueOf2, g8cVar);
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
                                        sj7Var2.j.put(((Long) ((Map.Entry) it.next()).getValue()).longValue(), sj7Var2.j.size());
                                    }
                                }
                                z6 = z11;
                                z7 = z9;
                                i7 = 0;
                                while (i7 < 2) {
                                    ArrayList S1 = cn7.S1(i7 == 0 ? h0cVar2.include_peers : h0cVar2.exclude_peers);
                                    ArrayList arrayList14 = i7 == 0 ? sj7Var2.h : sj7Var2.i;
                                    if (i7 == 0) {
                                        ArrayList S12 = cn7.S1(h0cVar2.pinned_peers);
                                        i8 = i7;
                                        for (int i28 = 0; i28 < S12.size(); i28++) {
                                            S1.remove(S12.get(i28));
                                        }
                                        S1.addAll(0, S12);
                                    } else {
                                        i8 = i7;
                                    }
                                    int size8 = S1.size();
                                    boolean z13 = S1.size() != arrayList14.size();
                                    if (!z13) {
                                        int i29 = 0;
                                        while (true) {
                                            if (i29 >= size8) {
                                                break;
                                            }
                                            int i30 = size8;
                                            if (!arrayList14.contains(S1.get(i29))) {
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
                                            sj7Var2.h = S1;
                                        } else {
                                            sj7Var2.i = S1;
                                        }
                                        z6 = true;
                                        z7 = true;
                                    }
                                    i7 = i8 + 1;
                                }
                                if (!hashSet3.isEmpty()) {
                                    hashMap10.put(Integer.valueOf(sj7Var2.a), hashSet3);
                                    z7 = true;
                                }
                                if (z7) {
                                    arrayList10.add(sj7Var2);
                                }
                                if (z6) {
                                    hashSet = hashSet5;
                                } else {
                                    hashSet = hashSet5;
                                    hashSet.add(Integer.valueOf(sj7Var2.a));
                                }
                                hashMap = hashMap7;
                                hashMap2 = hashMap10;
                                arrayList = arrayList3;
                                hashMap3 = hashMap6;
                            }
                        } else {
                            cn7Var = cn7Var3;
                            runnable = runnable2;
                        }
                        arrayList3 = arrayList8;
                        hashMap6 = hashMap8;
                        linkedHashMap = null;
                        size = sj7Var2.j.size();
                        i5 = 0;
                        while (true) {
                            longSparseIntArray = sj7Var2.j;
                            if (i5 < size) {
                            }
                            i5++;
                        }
                        longSparseIntArray.clear();
                        size2 = h0cVar2.pinned_peers.size();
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
                        cn7Var = cn7Var3;
                        ArrayList arrayList15 = arrayList8;
                        HashMap hashMap11 = hashMap8;
                        sparseArray = sparseArray2;
                        runnable = runnable2;
                        try {
                            sj7 sj7Var3 = new sj7();
                            sj7Var3.a = h0cVar2.id;
                            sj7Var3.g = i2;
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = h0cVar2.title;
                            sj7Var3.b = tL_textWithEntities2.text;
                            sj7Var3.c = tL_textWithEntities2.entities;
                            sj7Var3.n = h0cVar2.title_noanimate;
                            sj7Var3.m = (h0cVar2.flags & TLObject.FLAG_27) != 0 ? h0cVar2.color : -1;
                            sj7Var3.e = -1;
                            int i31 = 0;
                            while (i31 < 2) {
                                if (i31 == 0) {
                                    int size9 = h0cVar2.pinned_peers.size();
                                    int i32 = 0;
                                    while (i32 < size9) {
                                        g8c g8cVar2 = h0cVar2.pinned_peers.get(i32);
                                        HashMap hashMap12 = hashMap7;
                                        long j3 = g8cVar2.user_id;
                                        if (j3 != 0) {
                                            valueOf = Long.valueOf(j3);
                                        } else {
                                            long j4 = g8cVar2.chat_id;
                                            if (j4 == 0) {
                                                j4 = g8cVar2.channel_id;
                                            }
                                            valueOf = Long.valueOf(-j4);
                                        }
                                        if (!sj7Var3.h.contains(valueOf)) {
                                            sj7Var3.h.add(valueOf);
                                        }
                                        HashMap hashMap13 = hashMap10;
                                        int i33 = i31;
                                        z3 = true;
                                        try {
                                            sj7Var3.j.put(valueOf.longValue(), sj7Var3.j.size() + 1);
                                            if (!hashMap9.containsKey(valueOf)) {
                                                arrayList9.add(valueOf);
                                                hashMap9.put(valueOf, g8cVar2);
                                            }
                                            i32++;
                                            hashMap10 = hashMap13;
                                            hashMap7 = hashMap12;
                                            i31 = i33;
                                        } catch (Exception e2) {
                                            e = e2;
                                            z = z3;
                                            cn7Var3 = cn7Var;
                                            cn7Var3.p(e, z);
                                            return;
                                        }
                                    }
                                }
                                int i34 = i31;
                                HashMap hashMap14 = hashMap7;
                                HashMap hashMap15 = hashMap10;
                                ArrayList<g8c> arrayList16 = i34 == 0 ? h0cVar2.include_peers : h0cVar2.exclude_peers;
                                ArrayList arrayList17 = i34 == 0 ? sj7Var3.h : sj7Var3.i;
                                int size10 = arrayList16.size();
                                int i35 = 0;
                                while (i35 < size10) {
                                    g8c g8cVar3 = arrayList16.get(i35);
                                    long j5 = g8cVar3.user_id;
                                    if (j5 != 0) {
                                        Long valueOf3 = Long.valueOf(j5);
                                        if (!arrayList17.contains(valueOf3)) {
                                            arrayList17.add(valueOf3);
                                        }
                                        hashMap4 = hashMap14;
                                        if (!hashMap4.containsKey(valueOf3)) {
                                            arrayList7.add(valueOf3);
                                            hashMap4.put(valueOf3, g8cVar3);
                                        }
                                        h0cVar = h0cVar2;
                                        i3 = size10;
                                        i4 = i35;
                                        arrayList2 = arrayList15;
                                        hashMap5 = hashMap11;
                                    } else {
                                        i3 = size10;
                                        i4 = i35;
                                        hashMap4 = hashMap14;
                                        long j6 = g8cVar3.chat_id;
                                        if (j6 == 0) {
                                            j6 = g8cVar3.channel_id;
                                        }
                                        h0cVar = h0cVar2;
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
                                            hashMap5.put(valueOf4, g8cVar3);
                                        }
                                    }
                                    hashMap11 = hashMap5;
                                    arrayList15 = arrayList2;
                                    size10 = i3;
                                    i35 = i4 + 1;
                                    h0cVar2 = h0cVar;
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
                            arrayList10.add(sj7Var3);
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
                    cn7Var3 = cn7Var;
                    hashMap8 = hashMap3;
                    hashMap7 = hashMap;
                    i10 = i21 + 1;
                    arrayList5 = arrayList11;
                } catch (Exception e4) {
                    e = e4;
                    z2 = true;
                    z = z2;
                    cn7Var3.p(e, z);
                    return;
                }
            }
            cn7Var = cn7Var3;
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
                cn7Var2 = cn7Var;
                try {
                    L0 = new zdd();
                } catch (Exception e5) {
                    e = e5;
                    cn7Var3 = cn7Var2;
                    z = true;
                    cn7Var3.p(e, z);
                    return;
                }
            } else {
                try {
                    cn7Var2 = cn7Var;
                } catch (Exception e6) {
                    e = e6;
                    cn7Var2 = cn7Var;
                    cn7Var3 = cn7Var2;
                    z = z2;
                    cn7Var3.p(e, z);
                    return;
                }
                try {
                    L0 = cn7Var2.L0(arrayList7, arrayList19, new ArrayList(), TextUtils.join(",", arrayList9));
                    int size11 = L0.dialogs.size();
                    for (int i36 = 0; i36 < size11; i36++) {
                        hashMap9.remove(Long.valueOf(L0.dialogs.get(i36).id));
                    }
                } catch (Exception e7) {
                    e = e7;
                    cn7Var3 = cn7Var2;
                    z = z2;
                    cn7Var3.p(e, z);
                    return;
                }
            }
            final zdd zddVar = L0;
            final ArrayList arrayList20 = new ArrayList();
            if (!arrayList7.isEmpty()) {
                cn7Var2.o0(arrayList7, arrayList20, false);
                int size12 = arrayList20.size();
                int i37 = 0;
                while (i37 < size12) {
                    String str2 = str;
                    hashMap16.remove(Long.valueOf(((k2d) arrayList20.get(i37)).id));
                    i37++;
                    str = str2;
                }
            }
            String str3 = str;
            final ArrayList arrayList21 = new ArrayList();
            if (!arrayList19.isEmpty()) {
                cn7Var2.T(TextUtils.join(str3, arrayList19), arrayList21);
                int size13 = arrayList21.size();
                for (int i38 = 0; i38 < size13; i38++) {
                    hashMap17.remove(Long.valueOf(((bxb) arrayList21.get(i38)).id));
                }
            }
            if (hashMap16.isEmpty() && hashMap17.isEmpty()) {
                if (hashMap9.isEmpty()) {
                    cn7Var3 = cn7Var2;
                    try {
                        cn7Var3.e1(zddVar, null, arrayList20, arrayList21, arrayList10, sparseArray3, arrayList18, hashMap18, hashSet, runnable3);
                        return;
                    } catch (Exception e8) {
                        e = e8;
                        z = z2;
                        cn7Var3.p(e, z);
                        return;
                    }
                }
            }
            cn7Var3 = cn7Var2;
            final mk7 messagesController = cn7Var3.getMessagesController();
            final zdd zddVar2 = new zdd();
            messagesController.getClass();
            Utilities.d.b(new Runnable() { // from class: ii7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:41:0x015f  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    nee neeVar;
                    mk7 mk7Var;
                    zdd zddVar3;
                    zdd zddVar4;
                    ArrayList arrayList22;
                    ArrayList arrayList23;
                    ArrayList arrayList24;
                    SparseArray sparseArray4;
                    ArrayList arrayList25;
                    HashMap hashMap19;
                    HashSet hashSet6;
                    Runnable runnable4;
                    ptd ptdVar;
                    f2e f2eVar;
                    mk7 mk7Var2;
                    zdd zddVar5;
                    zdd zddVar6;
                    ptd ptdVar2;
                    ArrayList arrayList26;
                    ArrayList arrayList27;
                    ArrayList arrayList28;
                    z4c z4cVar;
                    ArrayList arrayList29;
                    ArrayList arrayList30 = new ArrayList();
                    Iterator it2 = hashMap16.entrySet().iterator();
                    loop0: while (true) {
                        neeVar = null;
                        while (true) {
                            boolean hasNext = it2.hasNext();
                            mk7Var = mk7.this;
                            zddVar3 = zddVar;
                            zddVar4 = zddVar2;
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
                            if (neeVar == null) {
                                neeVar = new nee();
                                arrayList30.add(neeVar);
                            }
                            arrayList29 = arrayList30;
                            neeVar.id.add(mk7Var.t1((g8c) entry.getValue()));
                            if (neeVar.id.size() == 100) {
                                break;
                            } else {
                                arrayList30 = arrayList29;
                            }
                        }
                        arrayList30 = arrayList29;
                        mk7Var.S4(neeVar, arrayList30, zddVar3, zddVar4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (neeVar != null) {
                        mk7Var.S4(neeVar, arrayList30, zddVar3, zddVar4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    o0e o0eVar = null;
                    loop2: while (true) {
                        ptdVar = null;
                        for (Map.Entry entry2 : hashMap17.entrySet()) {
                            mk7Var2 = mk7Var;
                            g8c g8cVar4 = (g8c) entry2.getValue();
                            zddVar5 = zddVar3;
                            zddVar6 = zddVar4;
                            if (g8cVar4.chat_id != 0) {
                                if (o0eVar == null) {
                                    o0eVar = new o0e();
                                    arrayList30.add(o0eVar);
                                }
                                o0eVar.id.add((Long) entry2.getKey());
                                if (o0eVar.id.size() == 100) {
                                    zddVar3 = zddVar5;
                                    mk7Var = mk7Var2;
                                    zddVar4 = zddVar6;
                                    mk7Var.S4(o0eVar, arrayList30, zddVar3, zddVar4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                                    o0eVar = null;
                                } else {
                                    zddVar3 = zddVar5;
                                    mk7Var = mk7Var2;
                                    zddVar4 = zddVar6;
                                }
                            } else if (g8cVar4.channel_id != 0) {
                                if (ptdVar == null) {
                                    ptdVar2 = new ptd();
                                    arrayList30.add(ptdVar2);
                                } else {
                                    ptdVar2 = ptdVar;
                                }
                                ArrayList<y4c> arrayList31 = ptdVar2.id;
                                arrayList26 = arrayList22;
                                if (g8cVar4.access_hash == 0) {
                                    arrayList27 = arrayList23;
                                    bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(g8cVar4.channel_id));
                                    if (O0 != null && O0.access_hash == 0 && O0.fromMessageId != 0 && O0.fromMessageDialogId != 0) {
                                        b5c b5cVar = new b5c();
                                        arrayList28 = arrayList24;
                                        b5cVar.channel_id = g8cVar4.channel_id;
                                        b5cVar.peer = mk7.w1(t9f.w0).n1(O0.fromMessageDialogId);
                                        b5cVar.msg_id = O0.fromMessageId;
                                        z4cVar = b5cVar;
                                        arrayList31.add(z4cVar);
                                        if (ptdVar2.id.size() != 100) {
                                            break;
                                        }
                                        zddVar3 = zddVar5;
                                        mk7Var = mk7Var2;
                                        zddVar4 = zddVar6;
                                        arrayList24 = arrayList28;
                                        arrayList22 = arrayList26;
                                        arrayList23 = arrayList27;
                                        ptdVar = ptdVar2;
                                    }
                                } else {
                                    arrayList27 = arrayList23;
                                }
                                arrayList28 = arrayList24;
                                z4c z4cVar2 = new z4c();
                                z4cVar2.channel_id = g8cVar4.channel_id;
                                z4cVar2.access_hash = g8cVar4.access_hash;
                                z4cVar = z4cVar2;
                                arrayList31.add(z4cVar);
                                if (ptdVar2.id.size() != 100) {
                                }
                            } else {
                                zddVar3 = zddVar5;
                                mk7Var = mk7Var2;
                                zddVar4 = zddVar6;
                            }
                        }
                        zddVar3 = zddVar5;
                        mk7Var = mk7Var2;
                        zddVar4 = zddVar6;
                        arrayList24 = arrayList28;
                        arrayList22 = arrayList26;
                        arrayList23 = arrayList27;
                        mk7Var.S4(ptdVar2, arrayList30, zddVar3, zddVar4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (o0eVar != null) {
                        mk7Var.S4(o0eVar, arrayList30, zddVar3, zddVar4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (ptdVar != null) {
                        mk7Var.S4(ptdVar, arrayList30, zddVar3, zddVar4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    mk7 mk7Var3 = mk7Var;
                    loop4: while (true) {
                        f2eVar = null;
                        for (Map.Entry entry3 : hashMap9.entrySet()) {
                            if (f2eVar == null) {
                                f2eVar = new f2e();
                                arrayList30.add(f2eVar);
                            }
                            v5c v5cVar = new v5c();
                            v5cVar.peer = (g8c) entry3.getValue();
                            f2eVar.peers.add(v5cVar);
                            if (f2eVar.peers.size() == 100) {
                                break;
                            }
                        }
                        ArrayList arrayList32 = arrayList30;
                        zdd zddVar7 = zddVar3;
                        zdd zddVar8 = zddVar4;
                        ArrayList arrayList33 = arrayList22;
                        ArrayList arrayList34 = arrayList23;
                        ArrayList arrayList35 = arrayList24;
                        SparseArray sparseArray5 = sparseArray4;
                        ArrayList arrayList36 = arrayList25;
                        HashMap hashMap20 = hashMap19;
                        HashSet hashSet7 = hashSet6;
                        mk7Var3.S4(f2eVar, arrayList32, zddVar7, zddVar8, arrayList33, arrayList34, arrayList35, sparseArray5, arrayList36, hashMap20, hashSet7, runnable4);
                        hashSet6 = hashSet7;
                        hashMap19 = hashMap20;
                        arrayList25 = arrayList36;
                        sparseArray4 = sparseArray5;
                        arrayList24 = arrayList35;
                        arrayList23 = arrayList34;
                        arrayList22 = arrayList33;
                        zddVar4 = zddVar8;
                        zddVar3 = zddVar7;
                        arrayList30 = arrayList32;
                    }
                    if (f2eVar != null) {
                        mk7Var3.S4(f2eVar, arrayList30, zddVar3, zddVar4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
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
    /* JADX WARN: Type inference failed for: r12v10, types: [fj6] */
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
        bxb bxbVar;
        Object obj;
        ArrayList arrayList;
        ?? r19;
        String S0;
        String str;
        int i2;
        int i3;
        nz7 nz7Var = (nz7) this.b;
        String str2 = (String) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = nz7Var.n;
        String lowerCase = str2.trim().toLowerCase();
        if (lowerCase.length() == 0) {
            nm.h3(new f57(nz7Var, new ArrayList(), new ArrayList(), new ArrayList(), (byte) 15));
            return;
        }
        ?? r5 = 1;
        boolean z = false;
        String S02 = fj6.D0().S0(lowerCase, true, false);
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
            qz7 qz7Var = (qz7) arrayList2.get(i5);
            String[] strArr4 = strArr3;
            if (gj3.B(qz7Var.d)) {
                strArr = strArr2;
                TLRPC.EncryptedChat c1 = notificationsCustomSettingsActivity.getMessagesController().c1(Integer.valueOf((int) (qz7Var.d & 4294967295L)));
                if (c1 != null) {
                    i = i5;
                    k2d b2 = notificationsCustomSettingsActivity.getMessagesController().b2(Long.valueOf(c1.user_id));
                    if (b2 != null) {
                        strArr4[z ? 1 : 0] = jx2.m(z ? 1 : 0, b2.first_name, b2.last_name);
                        strArr4[r5 == true ? 1 : 0] = faf.p(b2);
                    }
                } else {
                    i = i5;
                }
            } else {
                strArr = strArr2;
                i = i5;
                if (gj3.D(qz7Var.d)) {
                    k2d b22 = notificationsCustomSettingsActivity.getMessagesController().b2(Long.valueOf(qz7Var.d));
                    if (b22 != null && !b22.deleted) {
                        strArr4[z ? 1 : 0] = jx2.m(z ? 1 : 0, b22.first_name, b22.last_name);
                        strArr4[r5 == true ? 1 : 0] = faf.p(b22);
                        bxbVar = b22;
                        obj = bxbVar;
                        String str3 = strArr4[z ? 1 : 0];
                        strArr4[z ? 1 : 0] = str3.toLowerCase();
                        S0 = fj6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
                            if ((str5 == null || !(str5.startsWith(str4) || y69.s(" ", str4, strArr4[r19]))) && (S0 == null || !(S0.startsWith(str4) || y69.s(" ", str4, S0)))) {
                                String str6 = strArr4[i7];
                                i3 = (str6 == null || !str6.startsWith(str4)) ? i6 : 2;
                            } else {
                                i3 = i7;
                            }
                            r5 = i7;
                            if (i3 != 0) {
                                if (i3 == r5) {
                                    arrayList5.add(nm.s0(str3, null, str4));
                                } else {
                                    arrayList5.add(nm.s0("@" + strArr4[r5 == true ? 1 : 0], null, "@" + str4));
                                }
                                arrayList4.add(qz7Var);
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
                    bxb O0 = notificationsCustomSettingsActivity.getMessagesController().O0(Long.valueOf(-qz7Var.d));
                    if (O0 != null) {
                        if (!O0.left && !O0.kicked && O0.migrated_to == null) {
                            strArr4[z ? 1 : 0] = O0.title;
                            strArr4[r5 == true ? 1 : 0] = qe2.K(O0, z);
                            bxbVar = O0;
                            obj = bxbVar;
                            String str32 = strArr4[z ? 1 : 0];
                            strArr4[z ? 1 : 0] = str32.toLowerCase();
                            S0 = fj6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
            S0 = fj6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
        nm.h3(new f57(nz7Var, arrayList4, arrayList5, arrayList3, (byte) 15));
    }

    /* JADX WARN: Code restructure failed: missing block: B:270:0x051b, code lost:
    
        if (r3 != 0) goto L220;
     */
    /* JADX WARN: Removed duplicated region for block: B:152:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x057f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SparseIntArray sparseIntArray;
        SQLiteCursor sQLiteCursor;
        Exception e;
        sp6 sp6Var;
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
        k2c Y;
        int i3;
        long j = 0;
        byte b = 6;
        k2d k2dVar = null;
        int i4 = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((mk7) this.b).getConnectionsManager().sendRequest((pzd) this.c, (zk3) this.d);
                return;
            case 1:
                mk7 mk7Var = (mk7) this.b;
                y1d y1dVar = (y1d) this.c;
                Runnable runnable = (Runnable) this.d;
                mk7Var.o4(y1dVar.users, false);
                mk7Var.h4(y1dVar.chats, false);
                runnable.run();
                return;
            case 2:
                ((mk7) this.b).getNotificationsController().K((ArrayList) this.c, !(((zkd) this.d) instanceof cld), false, null);
                return;
            case 3:
                mk7 mk7Var2 = (mk7) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                vkd vkdVar = (vkd) this.d;
                if (!arrayList.isEmpty()) {
                    nm.h3(new we7(mk7Var2, arrayList, b));
                }
                mk7Var2.getMessagesStorage().p1(vkdVar.new_messages, true, false, false, mk7Var2.getDownloadController().l(), false, 0, 0L);
                return;
            case 4:
                mk7 mk7Var3 = (mk7) this.b;
                dxb dxbVar = (dxb) this.c;
                dxbVar.about = (String) this.d;
                mk7Var3.getMessagesStorage().U1(dxbVar, false);
                ex7 notificationCenter = mk7Var3.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, dxbVar, 0, bool, bool);
                return;
            case 5:
                hk7 hk7Var = (hk7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = hk7Var.c;
                if (tLObject instanceof nld) {
                    nld nldVar = (nld) tLObject;
                    if (hk7Var.d <= 0 && arrayList3.size() == 1) {
                        if (((dc7) arrayList3.get(0)).I0() == null || arrayList2.isEmpty() || ((dc7) arrayList2.get(0)).I0() == null || ((dc7) arrayList3.get(0)).I0().id != ((dc7) arrayList2.get(0)).I0().id) {
                            arrayList3.clear();
                        } else {
                            arrayList2.remove(0);
                        }
                    }
                    hk7Var.d = nldVar.count;
                    arrayList3.addAll(arrayList2);
                    hk7Var.e = arrayList3.size() >= hk7Var.d;
                }
                hk7Var.f = false;
                ex7.f(hk7Var.a).k(ex7.a4, hk7Var);
                return;
            case 6:
                cn7 cn7Var = (cn7) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ye7 ye7Var = (ye7) this.d;
                cn7Var.getClass();
                int size = arrayList4.size();
                while (i4 < size) {
                    Object obj = arrayList4.get(i4);
                    i4++;
                    k2c k2cVar = (k2c) obj;
                    long n = gj3.n(k2cVar.peer_id);
                    long n2 = gj3.n(k2cVar.from_id);
                    int i5 = k2cVar.anchor_msg_id;
                    be3 be3Var = cn7Var.r0;
                    int i6 = k2cVar.id;
                    sp6 sp6Var2 = (sp6) be3Var.b;
                    SparseIntArray sparseIntArray2 = (SparseIntArray) sp6Var2.f(n);
                    long j2 = j;
                    if (sparseIntArray2 == null) {
                        sparseIntArray = new SparseIntArray();
                        sp6Var2.k(n, sparseIntArray);
                    } else {
                        sparseIntArray = sparseIntArray2;
                    }
                    sparseIntArray.put(i5, i6);
                    TLRPC.Message e0 = cn7Var.e0(n, i5);
                    if (e0 != null) {
                        k2cVar.peer_id = e0.peer_id;
                        k2cVar.from_id = e0.from_id;
                        k2cVar.out = e0.out;
                        if (n2 > j2) {
                            k2cVar.via_bot_id = n2;
                        }
                    }
                    j = j2;
                }
                cn7Var.m1(arrayList4, true);
                ye7Var.run();
                return;
            case 7:
                cn7 cn7Var2 = (cn7) this.b;
                sp6 sp6Var3 = (sp6) this.c;
                sp6 sp6Var4 = (sp6) this.d;
                if (sp6Var3 != null) {
                    try {
                        int m = sp6Var3.m();
                        for (int i7 = 0; i7 < m; i7++) {
                            SQLiteDatabase sQLiteDatabase = cn7Var2.b;
                            Locale locale = Locale.US;
                            sQLiteDatabase.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) sp6Var3.n(i7)) + ") AND uid = " + sp6Var3.j(i7) + " AND media = 0").stepThis().dispose();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = null;
                        try {
                            cn7Var2.p(e, true);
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
                if (sp6Var4 != null) {
                    int m2 = sp6Var4.m();
                    for (int i8 = 0; i8 < m2; i8++) {
                        SQLiteDatabase sQLiteDatabase2 = cn7Var2.b;
                        Locale locale2 = Locale.US;
                        sQLiteDatabase2.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) sp6Var4.n(i8)) + ") AND uid = " + sp6Var4.j(i8) + " AND media = 1").stepThis().dispose();
                    }
                }
                SQLiteCursor queryFinalized = cn7Var2.b.queryFinalized("SELECT mid, date, media, uid FROM enc_tasks_v4 WHERE date = (SELECT min(date) FROM enc_tasks_v4)", new Object[0]);
                int i9 = 0;
                sp6 sp6Var5 = null;
                sp6 sp6Var6 = null;
                while (queryFinalized.next()) {
                    try {
                        int intValue = queryFinalized.intValue(0);
                        i9 = queryFinalized.intValue(1);
                        int intValue2 = queryFinalized.intValue(2);
                        long longValue = queryFinalized.longValue(3);
                        if (intValue2 == -1) {
                            if (intValue > 0) {
                                if (sp6Var6 == null) {
                                    sp6Var6 = new sp6();
                                }
                                sp6Var = sp6Var6;
                            }
                            if (sp6Var5 == null) {
                                sp6Var5 = new sp6();
                            }
                            sp6Var = sp6Var5;
                        }
                        ArrayList arrayList5 = (ArrayList) sp6Var.f(longValue);
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                            sp6Var.k(longValue, arrayList5);
                        }
                        arrayList5.add(Integer.valueOf(intValue));
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = queryFinalized;
                        cn7Var2.p(e, true);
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
                mk7 messagesController = cn7Var2.getMessagesController();
                messagesController.getClass();
                Utilities.d.b(new ya6((Object) messagesController, (Object) sp6Var5, (Object) sp6Var6, i9, (byte) 11));
                return;
            case 8:
                cn7 cn7Var3 = (cn7) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    if (str.length() != 0) {
                        SQLiteDatabase sQLiteDatabase3 = cn7Var3.b;
                        Locale locale3 = Locale.US;
                        sQLiteDatabase3.executeFast("UPDATE user_phones_v7 SET deleted = 0 WHERE sphone IN(" + str + ")").stepThis().dispose();
                    }
                    if (str2.length() != 0) {
                        SQLiteDatabase sQLiteDatabase4 = cn7Var3.b;
                        Locale locale4 = Locale.US;
                        sQLiteDatabase4.executeFast("UPDATE user_phones_v7 SET deleted = 1 WHERE sphone IN(" + str2 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    cn7Var3.p(e4, true);
                    return;
                }
            case 9:
                cn7 cn7Var4 = (cn7) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str3 = (String) this.d;
                try {
                    currentTime = cn7Var4.getConnectionsManager().getCurrentTime();
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLitePreparedStatement = null;
                }
                try {
                    if (!(tLObject2 instanceof ddd)) {
                        if (tLObject2 instanceof fdd) {
                            i = ((edd) tLObject2).cache_time;
                        }
                        executeFast = cn7Var4.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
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
                    i = ((ddd) tLObject2).cache_time;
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
                        cn7Var4.p(e, true);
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
                executeFast = cn7Var4.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
            case 10:
                cn7 cn7Var5 = (cn7) this.b;
                c3c c3cVar = (c3c) this.c;
                c3c c3cVar2 = (c3c) this.d;
                try {
                    sQLitePreparedStatement2 = cn7Var5.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
                } catch (Exception e7) {
                    e = e7;
                    sQLitePreparedStatement2 = null;
                } catch (Throwable th7) {
                    th = th7;
                    sQLitePreparedStatement2 = null;
                }
                try {
                    sQLitePreparedStatement2.requery();
                    sQLitePreparedStatement2.bindInteger(1, 1);
                    if (c3cVar == null || c3cVar.peer == null) {
                        sQLitePreparedStatement2.bindNull(2);
                        nativeByteBuffer3 = null;
                    } else {
                        nativeByteBuffer3 = new NativeByteBuffer(c3cVar.getObjectSize());
                        try {
                            c3cVar.serializeToStream(nativeByteBuffer3);
                            sQLitePreparedStatement2.bindByteBuffer(2, nativeByteBuffer3);
                        } catch (Exception e8) {
                            e = e8;
                            nativeByteBuffer = nativeByteBuffer3;
                            nativeByteBuffer2 = null;
                            try {
                                cn7Var5.p(e, true);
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
                        } catch (Throwable th9) {
                            th = th9;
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
                    if (c3cVar2 == null || c3cVar2.peer == null) {
                        sQLitePreparedStatement2.bindNull(3);
                        nativeByteBuffer4 = null;
                    } else {
                        NativeByteBuffer nativeByteBuffer6 = new NativeByteBuffer(c3cVar2.getObjectSize());
                        try {
                            c3cVar2.serializeToStream(nativeByteBuffer6);
                            sQLitePreparedStatement2.bindByteBuffer(3, nativeByteBuffer6);
                            nativeByteBuffer4 = nativeByteBuffer6;
                        } catch (Exception e9) {
                            e = e9;
                            nativeByteBuffer2 = nativeByteBuffer6;
                            nativeByteBuffer = nativeByteBuffer3;
                            cn7Var5.p(e, true);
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
                        } catch (Throwable th10) {
                            th = th10;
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
                } catch (Exception e10) {
                    e = e10;
                    nativeByteBuffer = null;
                    nativeByteBuffer2 = null;
                    cn7Var5.p(e, true);
                    if (nativeByteBuffer != null) {
                    }
                    if (nativeByteBuffer2 != null) {
                    }
                    if (sQLitePreparedStatement2 == null) {
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                } catch (Throwable th11) {
                    th = th11;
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
                    cn7Var5.p(e, true);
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
            case 11:
                ((cn7) this.b).getNotificationCenter().k(52, Long.valueOf(dc7.E0(((dc7) this.c).k)), (ArrayList) this.d);
                return;
            case 12:
                cn7 cn7Var6 = (cn7) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                dq1 dq1Var = (dq1) this.d;
                long e12 = cn7Var6.getUserConfig().e();
                int size2 = arrayList6.size();
                while (i2 < size2) {
                    int i10 = i2 + 1;
                    dc7 dc7Var = (dc7) arrayList6.get(i2);
                    if (!dc7Var.r1 && !dc7.o4(dc7Var.k)) {
                        try {
                            sQLiteCursor2 = cn7Var6.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = ? AND mid = ?", Long.valueOf(dc7.E0(dc7Var.k)), Integer.valueOf(dc7Var.j1()));
                            try {
                                try {
                                    if (sQLiteCursor2.next() && (byteBufferValue = sQLiteCursor2.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        TLdeserialize.readAttachPath(byteBufferValue, e12);
                                        byteBufferValue.reuse();
                                        dc7Var.k.attachPath = TLdeserialize.attachPath;
                                        dc7Var.L(true);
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
                                ug4.g(e, true);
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
                nm.h3(dq1Var);
                return;
            case 13:
                a();
                return;
            case 14:
                cn7 cn7Var7 = (cn7) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                xe7 xe7Var = (xe7) this.d;
                cn7Var7.getClass();
                int size3 = arrayList7.size();
                while (i4 < size3) {
                    Object obj2 = arrayList7.get(i4);
                    i4++;
                    k2c k2cVar2 = (k2c) obj2;
                    if (k2cVar2.top_msg_id == 0 && (Y = cn7Var7.Y(k2cVar2.id, gj3.n(k2cVar2.peer_id))) != null && (i3 = Y.top_msg_id) != 0) {
                        k2cVar2.top_msg_id = i3;
                        TLRPC.MessageReplyHeader messageReplyHeader = k2cVar2.reply_to;
                        if (messageReplyHeader != null) {
                            messageReplyHeader.forum_topic = true;
                        }
                        k2cVar2.flags |= 2;
                    }
                }
                cn7Var7.m1(arrayList7, true);
                xe7Var.run();
                return;
            case 15:
                nm.h3(new fk7((ca5) this.d, cn7.c0(((qt7) this.b).a).k0(((zzb) this.c).user_id), (byte) 20));
                return;
            case 16:
                qt7 qt7Var = (qt7) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ca5 ca5Var = (ca5) this.d;
                if (tLObject3 instanceof fad) {
                    fad fadVar = (fad) tLObject3;
                    mk7.w1(qt7Var.a).o4(fadVar.users, false);
                    mk7.w1(qt7Var.a).h4(fadVar.chats, false);
                    long n3 = gj3.n(fadVar.peer);
                    if (n3 >= 0) {
                        k2dVar = mk7.w1(qt7Var.a).b2(Long.valueOf(n3));
                    }
                }
                ca5Var.a(k2dVar);
                return;
            case 17:
                ((xu7) this.b).l1((TLObject) this.c, (tu7) this.d);
                return;
            case 18:
                ((xu7) this.b).q1((TLObject) this.c, (hxd) this.d);
                return;
            case 19:
                dv7 dv7Var = (dv7) this.b;
                e eVar = (e) this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) this.d;
                if (dv7Var.isFinishing()) {
                    return;
                }
                dv7Var.finishFragment();
                if (eVar == null || spannableStringBuilder == null) {
                    return;
                }
                nm.i3(new fk7(eVar, spannableStringBuilder, (byte) 27), 60L);
                return;
            case 20:
                ov7 ov7Var = (ov7) this.b;
                l.c((String) this.c, ov7Var.a.getCurrentAccount(), (FrameLayout) this.d, null, ov7Var.b);
                return;
            case 21:
                nm.h3(new lv7((ic5) this.d, ((ov7) this.b).a.getMessagesStorage().k0(((zzb) this.c).user_id), b2));
                return;
            case 22:
                ov7 ov7Var2 = (ov7) this.b;
                l4a l4aVar = (l4a) this.c;
                k2d k2dVar2 = (k2d) this.d;
                l4aVar.dismiss();
                ov7Var2.k(ProfileActivity.m3(k2dVar2.id));
                return;
            case 23:
                ov7 ov7Var3 = (ov7) this.b;
                h16 h16Var = (h16) this.c;
                String str4 = (String) this.d;
                h16Var.v();
                ov7Var3.a();
                e eVar2 = ov7Var3.a;
                qt7 qt7Var2 = new qt7(eVar2, eVar2.getContext());
                qt7Var2.D0(str4, false);
                qt7Var2.show();
                return;
            case 24:
                ov7 ov7Var4 = (ov7) this.b;
                String str5 = (String) this.c;
                jx2 jx2Var = (jx2) this.d;
                e eVar3 = ov7Var4.a;
                if (eVar3.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str5, null));
                        intent.putExtra("sms_body", jx2Var.s(1));
                        eVar3.getParentActivity().startActivityForResult(intent, 500);
                        return;
                    } catch (Exception e15) {
                        ug4.g(e15, true);
                        return;
                    }
                }
                return;
            case 25:
                ov7 ov7Var5 = (ov7) this.b;
                dc7 dc7Var2 = (dc7) this.c;
                CharacterStyle characterStyle = (CharacterStyle) this.d;
                ov7Var5.a();
                ov7Var5.f(dc7Var2, characterStyle);
                return;
            case 26:
                b();
                return;
            case 27:
                ((NotificationsSettingsActivity) this.b).M0((ArrayList) this.c, (yw2) this.d);
                return;
            case 28:
                a18 a18Var = (a18) this.b;
                dc7 dc7Var3 = (dc7) this.c;
                e eVar4 = (e) this.d;
                r9e r9eVar = new r9e();
                r9eVar.offer_msg_id = dc7Var3.j1();
                r9eVar.decline = true;
                ConnectionsManager.getInstance(a18Var.c).sendRequestTyped(r9eVar, new fh7(a18Var, eVar4, b));
                return;
            default:
                g18 g18Var = (g18) this.b;
                String str6 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                g18Var.e = str6;
                g18Var.b.setImageBitmap(bitmap);
                g18Var.b.setVisibility(0);
                g18Var.k0();
                return;
        }
    }
}
