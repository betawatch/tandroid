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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ka7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ka7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01eb A[Catch: Exception -> 0x05c4, TryCatch #6 {Exception -> 0x05c4, blocks: (B:77:0x017d, B:81:0x018b, B:91:0x0199, B:93:0x01b4, B:97:0x01d0, B:98:0x01c7, B:101:0x01e0, B:102:0x01e7, B:104:0x01eb, B:106:0x01f5, B:108:0x0203, B:111:0x0206, B:113:0x0212, B:115:0x0223, B:116:0x0235, B:118:0x023f, B:120:0x024b, B:122:0x025f, B:124:0x0275, B:126:0x027b, B:129:0x0283, B:131:0x0228, B:133:0x022e, B:134:0x0230, B:138:0x0292, B:139:0x029a, B:141:0x02a0, B:147:0x02c6, B:148:0x02cb, B:150:0x02d1, B:152:0x02d8, B:153:0x02e1, B:155:0x02e7, B:157:0x02f1, B:158:0x02f8, B:164:0x030e, B:166:0x031c, B:172:0x0325, B:176:0x0328, B:175:0x032c, B:180:0x02d4, B:181:0x02c9, B:183:0x032f, B:185:0x0335, B:187:0x0341, B:189:0x0346, B:205:0x0385, B:215:0x03ac, B:218:0x03c6, B:285:0x04cb), top: B:76:0x017d }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0206 A[EDGE_INSN: B:110:0x0206->B:111:0x0206 BREAK  A[LOOP:4: B:102:0x01e7->B:108:0x0203], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0212 A[Catch: Exception -> 0x05c4, TryCatch #6 {Exception -> 0x05c4, blocks: (B:77:0x017d, B:81:0x018b, B:91:0x0199, B:93:0x01b4, B:97:0x01d0, B:98:0x01c7, B:101:0x01e0, B:102:0x01e7, B:104:0x01eb, B:106:0x01f5, B:108:0x0203, B:111:0x0206, B:113:0x0212, B:115:0x0223, B:116:0x0235, B:118:0x023f, B:120:0x024b, B:122:0x025f, B:124:0x0275, B:126:0x027b, B:129:0x0283, B:131:0x0228, B:133:0x022e, B:134:0x0230, B:138:0x0292, B:139:0x029a, B:141:0x02a0, B:147:0x02c6, B:148:0x02cb, B:150:0x02d1, B:152:0x02d8, B:153:0x02e1, B:155:0x02e7, B:157:0x02f1, B:158:0x02f8, B:164:0x030e, B:166:0x031c, B:172:0x0325, B:176:0x0328, B:175:0x032c, B:180:0x02d4, B:181:0x02c9, B:183:0x032f, B:185:0x0335, B:187:0x0341, B:189:0x0346, B:205:0x0385, B:215:0x03ac, B:218:0x03c6, B:285:0x04cb), top: B:76:0x017d }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0292 A[Catch: Exception -> 0x05c4, TryCatch #6 {Exception -> 0x05c4, blocks: (B:77:0x017d, B:81:0x018b, B:91:0x0199, B:93:0x01b4, B:97:0x01d0, B:98:0x01c7, B:101:0x01e0, B:102:0x01e7, B:104:0x01eb, B:106:0x01f5, B:108:0x0203, B:111:0x0206, B:113:0x0212, B:115:0x0223, B:116:0x0235, B:118:0x023f, B:120:0x024b, B:122:0x025f, B:124:0x0275, B:126:0x027b, B:129:0x0283, B:131:0x0228, B:133:0x022e, B:134:0x0230, B:138:0x0292, B:139:0x029a, B:141:0x02a0, B:147:0x02c6, B:148:0x02cb, B:150:0x02d1, B:152:0x02d8, B:153:0x02e1, B:155:0x02e7, B:157:0x02f1, B:158:0x02f8, B:164:0x030e, B:166:0x031c, B:172:0x0325, B:176:0x0328, B:175:0x032c, B:180:0x02d4, B:181:0x02c9, B:183:0x032f, B:185:0x0335, B:187:0x0341, B:189:0x0346, B:205:0x0385, B:215:0x03ac, B:218:0x03c6, B:285:0x04cb), top: B:76:0x017d }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0335 A[Catch: Exception -> 0x05c4, TryCatch #6 {Exception -> 0x05c4, blocks: (B:77:0x017d, B:81:0x018b, B:91:0x0199, B:93:0x01b4, B:97:0x01d0, B:98:0x01c7, B:101:0x01e0, B:102:0x01e7, B:104:0x01eb, B:106:0x01f5, B:108:0x0203, B:111:0x0206, B:113:0x0212, B:115:0x0223, B:116:0x0235, B:118:0x023f, B:120:0x024b, B:122:0x025f, B:124:0x0275, B:126:0x027b, B:129:0x0283, B:131:0x0228, B:133:0x022e, B:134:0x0230, B:138:0x0292, B:139:0x029a, B:141:0x02a0, B:147:0x02c6, B:148:0x02cb, B:150:0x02d1, B:152:0x02d8, B:153:0x02e1, B:155:0x02e7, B:157:0x02f1, B:158:0x02f8, B:164:0x030e, B:166:0x031c, B:172:0x0325, B:176:0x0328, B:175:0x032c, B:180:0x02d4, B:181:0x02c9, B:183:0x032f, B:185:0x0335, B:187:0x0341, B:189:0x0346, B:205:0x0385, B:215:0x03ac, B:218:0x03c6, B:285:0x04cb), top: B:76:0x017d }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0341 A[Catch: Exception -> 0x05c4, TryCatch #6 {Exception -> 0x05c4, blocks: (B:77:0x017d, B:81:0x018b, B:91:0x0199, B:93:0x01b4, B:97:0x01d0, B:98:0x01c7, B:101:0x01e0, B:102:0x01e7, B:104:0x01eb, B:106:0x01f5, B:108:0x0203, B:111:0x0206, B:113:0x0212, B:115:0x0223, B:116:0x0235, B:118:0x023f, B:120:0x024b, B:122:0x025f, B:124:0x0275, B:126:0x027b, B:129:0x0283, B:131:0x0228, B:133:0x022e, B:134:0x0230, B:138:0x0292, B:139:0x029a, B:141:0x02a0, B:147:0x02c6, B:148:0x02cb, B:150:0x02d1, B:152:0x02d8, B:153:0x02e1, B:155:0x02e7, B:157:0x02f1, B:158:0x02f8, B:164:0x030e, B:166:0x031c, B:172:0x0325, B:176:0x0328, B:175:0x032c, B:180:0x02d4, B:181:0x02c9, B:183:0x032f, B:185:0x0335, B:187:0x0341, B:189:0x0346, B:205:0x0385, B:215:0x03ac, B:218:0x03c6, B:285:0x04cb), top: B:76:0x017d }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0346 A[Catch: Exception -> 0x05c4, TRY_LEAVE, TryCatch #6 {Exception -> 0x05c4, blocks: (B:77:0x017d, B:81:0x018b, B:91:0x0199, B:93:0x01b4, B:97:0x01d0, B:98:0x01c7, B:101:0x01e0, B:102:0x01e7, B:104:0x01eb, B:106:0x01f5, B:108:0x0203, B:111:0x0206, B:113:0x0212, B:115:0x0223, B:116:0x0235, B:118:0x023f, B:120:0x024b, B:122:0x025f, B:124:0x0275, B:126:0x027b, B:129:0x0283, B:131:0x0228, B:133:0x022e, B:134:0x0230, B:138:0x0292, B:139:0x029a, B:141:0x02a0, B:147:0x02c6, B:148:0x02cb, B:150:0x02d1, B:152:0x02d8, B:153:0x02e1, B:155:0x02e7, B:157:0x02f1, B:158:0x02f8, B:164:0x030e, B:166:0x031c, B:172:0x0325, B:176:0x0328, B:175:0x032c, B:180:0x02d4, B:181:0x02c9, B:183:0x032f, B:185:0x0335, B:187:0x0341, B:189:0x0346, B:205:0x0385, B:215:0x03ac, B:218:0x03c6, B:285:0x04cb), top: B:76:0x017d }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0352  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        boolean z;
        hg7 hg7Var;
        boolean z2;
        hg7 hg7Var2;
        lmd L0;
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
        lrb lrbVar;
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
        hg7 hg7Var3 = (hg7) this.b;
        ArrayList arrayList5 = (ArrayList) this.c;
        Runnable runnable2 = (Runnable) this.d;
        try {
            SparseArray sparseArray2 = new SparseArray();
            int size3 = hg7Var3.L.size();
            for (int i9 = 0; i9 < size3; i9++) {
                xc7 xc7Var = (xc7) hg7Var3.L.get(i9);
                sparseArray2.put(xc7Var.a, xc7Var);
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
                    lrb lrbVar2 = (lrb) arrayList5.get(i10);
                    int i11 = size4;
                    arrayList6.add(Integer.valueOf(lrbVar2.id));
                    if (lrbVar2.contacts) {
                        int i12 = rd7.A5;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (lrbVar2.non_contacts) {
                        int i13 = rd7.A5;
                        i |= 2;
                    }
                    if (lrbVar2.groups) {
                        int i14 = rd7.A5;
                        i |= 4;
                    }
                    if (lrbVar2.broadcasts) {
                        int i15 = rd7.A5;
                        i |= 8;
                    }
                    if (lrbVar2.bots) {
                        int i16 = rd7.A5;
                        i |= 16;
                    }
                    if (lrbVar2.exclude_muted) {
                        int i17 = rd7.A5;
                        i |= 32;
                    }
                    if (lrbVar2.exclude_read) {
                        int i18 = rd7.A5;
                        i2 = i | 64;
                    } else {
                        i2 = i;
                    }
                    ArrayList arrayList12 = arrayList6;
                    if (lrbVar2.exclude_archived) {
                        int i19 = rd7.A5;
                        i2 |= 128;
                    }
                    if (lrbVar2 instanceof orb) {
                        int i20 = rd7.A5;
                        i2 = ((orb) lrbVar2).has_my_invites ? i2 | 1536 : i2 | 512;
                    }
                    int i21 = i10;
                    xc7 xc7Var2 = (xc7) hg7Var3.M.get(lrbVar2.id);
                    if (xc7Var2 != null) {
                        sparseArray2.remove(lrbVar2.id);
                        sparseArray = sparseArray2;
                        if (TextUtils.equals(xc7Var2.b, lrbVar2.title.text) && ut6.N(xc7Var2.c, lrbVar2.title.entities)) {
                            z4 = false;
                        } else {
                            h1d h1dVar = lrbVar2.title;
                            xc7Var2.b = h1dVar.text;
                            xc7Var2.c = h1dVar.entities;
                            z4 = true;
                        }
                        boolean z8 = xc7Var2.n;
                        boolean z9 = z4;
                        boolean z10 = lrbVar2.title_noanimate;
                        if (z8 != z10) {
                            xc7Var2.n = z10;
                            z9 = true;
                        }
                        int i22 = (lrbVar2.flags & TLObject.FLAG_27) != 0 ? lrbVar2.color : -1;
                        if (xc7Var2.m != i22) {
                            xc7Var2.m = i22;
                            z9 = true;
                        }
                        if (xc7Var2.g != i2) {
                            xc7Var2.g = i2;
                            z5 = true;
                            z9 = true;
                        } else {
                            z5 = false;
                        }
                        HashSet hashSet2 = new HashSet(xc7Var2.h);
                        hashSet2.addAll(xc7Var2.i);
                        HashSet hashSet3 = new HashSet();
                        boolean z11 = z5;
                        if (xc7Var2.j.size() != 0) {
                            ArrayList arrayList13 = new ArrayList();
                            runnable = runnable2;
                            int size5 = xc7Var2.j.size();
                            hg7Var = hg7Var3;
                            int i23 = 0;
                            boolean z12 = false;
                            while (i23 < size5) {
                                int i24 = size5;
                                try {
                                    long keyAt = xc7Var2.j.keyAt(i23);
                                    if (pth.B(keyAt)) {
                                        z12 = true;
                                    }
                                    arrayList13.add(Long.valueOf(keyAt));
                                    i23++;
                                    size5 = i24;
                                } catch (Exception e) {
                                    e = e;
                                    hg7Var3 = hg7Var;
                                    z = true;
                                    hg7Var3.p(e, z);
                                    return;
                                }
                            }
                            if (z12) {
                                linkedHashMap = new LinkedHashMap();
                                arrayList3 = arrayList8;
                                hashMap6 = hashMap8;
                                Collections.sort(arrayList13, new if4(xc7Var2.j, (byte) 1));
                                int size6 = arrayList13.size();
                                int i25 = 0;
                                while (i25 < size6) {
                                    Long l = (Long) arrayList13.get(i25);
                                    if (pth.B(l.longValue())) {
                                        arrayList4 = arrayList13;
                                        linkedHashMap.put(Integer.valueOf(i25), l);
                                    } else {
                                        arrayList4 = arrayList13;
                                    }
                                    i25++;
                                    arrayList13 = arrayList4;
                                }
                                size = xc7Var2.j.size();
                                i5 = 0;
                                while (true) {
                                    longSparseIntArray = xc7Var2.j;
                                    if (i5 < size) {
                                        break;
                                    }
                                    long keyAt2 = longSparseIntArray.keyAt(i5);
                                    if (!pth.B(keyAt2)) {
                                        hashSet3.add(Long.valueOf(keyAt2));
                                        hashSet2.remove(Long.valueOf(keyAt2));
                                    }
                                    i5++;
                                }
                                longSparseIntArray.clear();
                                size2 = lrbVar2.pinned_peers.size();
                                i6 = 0;
                                while (i6 < size2) {
                                    r2c r2cVar = lrbVar2.pinned_peers.get(i6);
                                    int i26 = size2;
                                    int i27 = i6;
                                    long j = r2cVar.user_id;
                                    if (j != 0) {
                                        valueOf2 = Long.valueOf(j);
                                    } else {
                                        long j2 = r2cVar.chat_id;
                                        if (j2 == 0) {
                                            j2 = r2cVar.channel_id;
                                        }
                                        valueOf2 = Long.valueOf(-j2);
                                    }
                                    int size7 = xc7Var2.j.size();
                                    if (linkedHashMap != null) {
                                        while (true) {
                                            Long l2 = (Long) linkedHashMap.remove(Integer.valueOf(size7));
                                            if (l2 == null) {
                                                break;
                                            }
                                            xc7Var2.j.put(l2.longValue(), size7);
                                            size7++;
                                            linkedHashMap = linkedHashMap;
                                            hashSet = hashSet;
                                        }
                                    }
                                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                                    HashSet hashSet4 = hashSet;
                                    xc7Var2.j.put(valueOf2.longValue(), size7);
                                    hashSet2.remove(valueOf2);
                                    if (!hashSet3.remove(valueOf2)) {
                                        if (!hashMap9.containsKey(valueOf2)) {
                                            arrayList9.add(valueOf2);
                                            hashMap9.put(valueOf2, r2cVar);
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
                                        xc7Var2.j.put(((Long) ((Map.Entry) it.next()).getValue()).longValue(), xc7Var2.j.size());
                                    }
                                }
                                z6 = z11;
                                z7 = z9;
                                i7 = 0;
                                while (i7 < 2) {
                                    ArrayList S1 = hg7.S1(i7 == 0 ? lrbVar2.include_peers : lrbVar2.exclude_peers);
                                    ArrayList arrayList14 = i7 == 0 ? xc7Var2.h : xc7Var2.i;
                                    if (i7 == 0) {
                                        ArrayList S12 = hg7.S1(lrbVar2.pinned_peers);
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
                                            xc7Var2.h = S1;
                                        } else {
                                            xc7Var2.i = S1;
                                        }
                                        z6 = true;
                                        z7 = true;
                                    }
                                    i7 = i8 + 1;
                                }
                                if (!hashSet3.isEmpty()) {
                                    hashMap10.put(Integer.valueOf(xc7Var2.a), hashSet3);
                                    z7 = true;
                                }
                                if (z7) {
                                    arrayList10.add(xc7Var2);
                                }
                                if (z6) {
                                    hashSet = hashSet5;
                                } else {
                                    hashSet = hashSet5;
                                    hashSet.add(Integer.valueOf(xc7Var2.a));
                                }
                                hashMap = hashMap7;
                                hashMap2 = hashMap10;
                                arrayList = arrayList3;
                                hashMap3 = hashMap6;
                            }
                        } else {
                            hg7Var = hg7Var3;
                            runnable = runnable2;
                        }
                        arrayList3 = arrayList8;
                        hashMap6 = hashMap8;
                        linkedHashMap = null;
                        size = xc7Var2.j.size();
                        i5 = 0;
                        while (true) {
                            longSparseIntArray = xc7Var2.j;
                            if (i5 < size) {
                            }
                            i5++;
                        }
                        longSparseIntArray.clear();
                        size2 = lrbVar2.pinned_peers.size();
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
                        hg7Var = hg7Var3;
                        ArrayList arrayList15 = arrayList8;
                        HashMap hashMap11 = hashMap8;
                        sparseArray = sparseArray2;
                        runnable = runnable2;
                        try {
                            xc7 xc7Var3 = new xc7();
                            xc7Var3.a = lrbVar2.id;
                            xc7Var3.g = i2;
                            h1d h1dVar2 = lrbVar2.title;
                            xc7Var3.b = h1dVar2.text;
                            xc7Var3.c = h1dVar2.entities;
                            xc7Var3.n = lrbVar2.title_noanimate;
                            xc7Var3.m = (lrbVar2.flags & TLObject.FLAG_27) != 0 ? lrbVar2.color : -1;
                            xc7Var3.e = -1;
                            int i31 = 0;
                            while (i31 < 2) {
                                if (i31 == 0) {
                                    int size9 = lrbVar2.pinned_peers.size();
                                    int i32 = 0;
                                    while (i32 < size9) {
                                        r2c r2cVar2 = lrbVar2.pinned_peers.get(i32);
                                        HashMap hashMap12 = hashMap7;
                                        long j3 = r2cVar2.user_id;
                                        if (j3 != 0) {
                                            valueOf = Long.valueOf(j3);
                                        } else {
                                            long j4 = r2cVar2.chat_id;
                                            if (j4 == 0) {
                                                j4 = r2cVar2.channel_id;
                                            }
                                            valueOf = Long.valueOf(-j4);
                                        }
                                        if (!xc7Var3.h.contains(valueOf)) {
                                            xc7Var3.h.add(valueOf);
                                        }
                                        HashMap hashMap13 = hashMap10;
                                        int i33 = i31;
                                        z3 = true;
                                        try {
                                            xc7Var3.j.put(valueOf.longValue(), xc7Var3.j.size() + 1);
                                            if (!hashMap9.containsKey(valueOf)) {
                                                arrayList9.add(valueOf);
                                                hashMap9.put(valueOf, r2cVar2);
                                            }
                                            i32++;
                                            hashMap10 = hashMap13;
                                            hashMap7 = hashMap12;
                                            i31 = i33;
                                        } catch (Exception e2) {
                                            e = e2;
                                            z = z3;
                                            hg7Var3 = hg7Var;
                                            hg7Var3.p(e, z);
                                            return;
                                        }
                                    }
                                }
                                int i34 = i31;
                                HashMap hashMap14 = hashMap7;
                                HashMap hashMap15 = hashMap10;
                                ArrayList<r2c> arrayList16 = i34 == 0 ? lrbVar2.include_peers : lrbVar2.exclude_peers;
                                ArrayList arrayList17 = i34 == 0 ? xc7Var3.h : xc7Var3.i;
                                int size10 = arrayList16.size();
                                int i35 = 0;
                                while (i35 < size10) {
                                    r2c r2cVar3 = arrayList16.get(i35);
                                    long j5 = r2cVar3.user_id;
                                    if (j5 != 0) {
                                        Long valueOf3 = Long.valueOf(j5);
                                        if (!arrayList17.contains(valueOf3)) {
                                            arrayList17.add(valueOf3);
                                        }
                                        hashMap4 = hashMap14;
                                        if (!hashMap4.containsKey(valueOf3)) {
                                            arrayList7.add(valueOf3);
                                            hashMap4.put(valueOf3, r2cVar3);
                                        }
                                        lrbVar = lrbVar2;
                                        i3 = size10;
                                        i4 = i35;
                                        arrayList2 = arrayList15;
                                        hashMap5 = hashMap11;
                                    } else {
                                        i3 = size10;
                                        i4 = i35;
                                        hashMap4 = hashMap14;
                                        long j6 = r2cVar3.chat_id;
                                        if (j6 == 0) {
                                            j6 = r2cVar3.channel_id;
                                        }
                                        lrbVar = lrbVar2;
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
                                            hashMap5.put(valueOf4, r2cVar3);
                                        }
                                    }
                                    hashMap11 = hashMap5;
                                    arrayList15 = arrayList2;
                                    size10 = i3;
                                    i35 = i4 + 1;
                                    lrbVar2 = lrbVar;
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
                            arrayList10.add(xc7Var3);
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
                    hg7Var3 = hg7Var;
                    hashMap8 = hashMap3;
                    hashMap7 = hashMap;
                    i10 = i21 + 1;
                    arrayList5 = arrayList11;
                } catch (Exception e4) {
                    e = e4;
                    z2 = true;
                    z = z2;
                    hg7Var3.p(e, z);
                    return;
                }
            }
            hg7Var = hg7Var3;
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
                hg7Var2 = hg7Var;
                try {
                    L0 = new lmd();
                } catch (Exception e5) {
                    e = e5;
                    hg7Var3 = hg7Var2;
                    z = true;
                    hg7Var3.p(e, z);
                    return;
                }
            } else {
                try {
                    hg7Var2 = hg7Var;
                } catch (Exception e6) {
                    e = e6;
                    hg7Var2 = hg7Var;
                    hg7Var3 = hg7Var2;
                    z = z2;
                    hg7Var3.p(e, z);
                    return;
                }
                try {
                    L0 = hg7Var2.L0(arrayList7, arrayList19, new ArrayList(), TextUtils.join(",", arrayList9));
                    int size11 = L0.dialogs.size();
                    for (int i36 = 0; i36 < size11; i36++) {
                        hashMap9.remove(Long.valueOf(L0.dialogs.get(i36).id));
                    }
                } catch (Exception e7) {
                    e = e7;
                    hg7Var3 = hg7Var2;
                    z = z2;
                    hg7Var3.p(e, z);
                    return;
                }
            }
            final lmd lmdVar = L0;
            final ArrayList arrayList20 = new ArrayList();
            if (!arrayList7.isEmpty()) {
                hg7Var2.o0(arrayList7, arrayList20, false);
                int size12 = arrayList20.size();
                int i37 = 0;
                while (i37 < size12) {
                    String str2 = str;
                    hashMap16.remove(Long.valueOf(((w8d) arrayList20.get(i37)).id));
                    i37++;
                    str = str2;
                }
            }
            String str3 = str;
            final ArrayList arrayList21 = new ArrayList();
            if (!arrayList19.isEmpty()) {
                hg7Var2.T(TextUtils.join(str3, arrayList19), arrayList21);
                int size13 = arrayList21.size();
                for (int i38 = 0; i38 < size13; i38++) {
                    hashMap17.remove(Long.valueOf(((jlb) arrayList21.get(i38)).id));
                }
            }
            if (hashMap16.isEmpty() && hashMap17.isEmpty()) {
                if (hashMap9.isEmpty()) {
                    hg7Var3 = hg7Var2;
                    try {
                        hg7Var3.e1(lmdVar, null, arrayList20, arrayList21, arrayList10, sparseArray3, arrayList18, hashMap18, hashSet, runnable3);
                        return;
                    } catch (Exception e8) {
                        e = e8;
                        z = z2;
                        hg7Var3.p(e, z);
                        return;
                    }
                }
            }
            hg7Var3 = hg7Var2;
            final rd7 messagesController = hg7Var3.getMessagesController();
            final lmd lmdVar2 = new lmd();
            messagesController.getClass();
            Utilities.d.b(new Runnable() { // from class: mb7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:41:0x015f  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    wne wneVar;
                    rd7 rd7Var;
                    lmd lmdVar3;
                    lmd lmdVar4;
                    ArrayList arrayList22;
                    ArrayList arrayList23;
                    ArrayList arrayList24;
                    SparseArray sparseArray4;
                    ArrayList arrayList25;
                    HashMap hashMap19;
                    HashSet hashSet6;
                    Runnable runnable4;
                    w2e w2eVar;
                    lbe lbeVar;
                    rd7 rd7Var2;
                    lmd lmdVar5;
                    lmd lmdVar6;
                    w2e w2eVar2;
                    ArrayList arrayList26;
                    ArrayList arrayList27;
                    ArrayList arrayList28;
                    iyb iybVar;
                    ArrayList arrayList29;
                    ArrayList arrayList30 = new ArrayList();
                    Iterator it2 = hashMap16.entrySet().iterator();
                    loop0: while (true) {
                        wneVar = null;
                        while (true) {
                            boolean hasNext = it2.hasNext();
                            rd7Var = rd7.this;
                            lmdVar3 = lmdVar;
                            lmdVar4 = lmdVar2;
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
                            if (wneVar == null) {
                                wneVar = new wne();
                                arrayList30.add(wneVar);
                            }
                            arrayList29 = arrayList30;
                            wneVar.id.add(rd7Var.t1((r2c) entry.getValue()));
                            if (wneVar.id.size() == 100) {
                                break;
                            } else {
                                arrayList30 = arrayList29;
                            }
                        }
                        arrayList30 = arrayList29;
                        rd7Var.S4(wneVar, arrayList30, lmdVar3, lmdVar4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (wneVar != null) {
                        rd7Var.S4(wneVar, arrayList30, lmdVar3, lmdVar4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    v9e v9eVar = null;
                    loop2: while (true) {
                        w2eVar = null;
                        for (Map.Entry entry2 : hashMap17.entrySet()) {
                            rd7Var2 = rd7Var;
                            r2c r2cVar4 = (r2c) entry2.getValue();
                            lmdVar5 = lmdVar3;
                            lmdVar6 = lmdVar4;
                            if (r2cVar4.chat_id != 0) {
                                if (v9eVar == null) {
                                    v9eVar = new v9e();
                                    arrayList30.add(v9eVar);
                                }
                                v9eVar.id.add((Long) entry2.getKey());
                                if (v9eVar.id.size() == 100) {
                                    lmdVar3 = lmdVar5;
                                    rd7Var = rd7Var2;
                                    lmdVar4 = lmdVar6;
                                    rd7Var.S4(v9eVar, arrayList30, lmdVar3, lmdVar4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                                    v9eVar = null;
                                } else {
                                    lmdVar3 = lmdVar5;
                                    rd7Var = rd7Var2;
                                    lmdVar4 = lmdVar6;
                                }
                            } else if (r2cVar4.channel_id != 0) {
                                if (w2eVar == null) {
                                    w2eVar2 = new w2e();
                                    arrayList30.add(w2eVar2);
                                } else {
                                    w2eVar2 = w2eVar;
                                }
                                ArrayList<hyb> arrayList31 = w2eVar2.id;
                                arrayList26 = arrayList22;
                                if (r2cVar4.access_hash == 0) {
                                    arrayList27 = arrayList23;
                                    jlb O0 = rd7.w1(yhf.w0).O0(Long.valueOf(r2cVar4.channel_id));
                                    if (O0 != null && O0.access_hash == 0 && O0.fromMessageId != 0 && O0.fromMessageDialogId != 0) {
                                        kyb kybVar = new kyb();
                                        arrayList28 = arrayList24;
                                        kybVar.channel_id = r2cVar4.channel_id;
                                        kybVar.peer = rd7.w1(yhf.w0).n1(O0.fromMessageDialogId);
                                        kybVar.msg_id = O0.fromMessageId;
                                        iybVar = kybVar;
                                        arrayList31.add(iybVar);
                                        if (w2eVar2.id.size() != 100) {
                                            break;
                                        }
                                        lmdVar3 = lmdVar5;
                                        rd7Var = rd7Var2;
                                        lmdVar4 = lmdVar6;
                                        arrayList24 = arrayList28;
                                        arrayList22 = arrayList26;
                                        arrayList23 = arrayList27;
                                        w2eVar = w2eVar2;
                                    }
                                } else {
                                    arrayList27 = arrayList23;
                                }
                                arrayList28 = arrayList24;
                                iyb iybVar2 = new iyb();
                                iybVar2.channel_id = r2cVar4.channel_id;
                                iybVar2.access_hash = r2cVar4.access_hash;
                                iybVar = iybVar2;
                                arrayList31.add(iybVar);
                                if (w2eVar2.id.size() != 100) {
                                }
                            } else {
                                lmdVar3 = lmdVar5;
                                rd7Var = rd7Var2;
                                lmdVar4 = lmdVar6;
                            }
                        }
                        lmdVar3 = lmdVar5;
                        rd7Var = rd7Var2;
                        lmdVar4 = lmdVar6;
                        arrayList24 = arrayList28;
                        arrayList22 = arrayList26;
                        arrayList23 = arrayList27;
                        rd7Var.S4(w2eVar2, arrayList30, lmdVar3, lmdVar4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (v9eVar != null) {
                        rd7Var.S4(v9eVar, arrayList30, lmdVar3, lmdVar4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (w2eVar != null) {
                        rd7Var.S4(w2eVar, arrayList30, lmdVar3, lmdVar4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    rd7 rd7Var3 = rd7Var;
                    loop4: while (true) {
                        lbeVar = null;
                        for (Map.Entry entry3 : hashMap9.entrySet()) {
                            if (lbeVar == null) {
                                lbeVar = new lbe();
                                arrayList30.add(lbeVar);
                            }
                            ezb ezbVar = new ezb();
                            ezbVar.peer = (r2c) entry3.getValue();
                            lbeVar.peers.add(ezbVar);
                            if (lbeVar.peers.size() == 100) {
                                break;
                            }
                        }
                        ArrayList arrayList32 = arrayList30;
                        lmd lmdVar7 = lmdVar3;
                        lmd lmdVar8 = lmdVar4;
                        ArrayList arrayList33 = arrayList22;
                        ArrayList arrayList34 = arrayList23;
                        ArrayList arrayList35 = arrayList24;
                        SparseArray sparseArray5 = sparseArray4;
                        ArrayList arrayList36 = arrayList25;
                        HashMap hashMap20 = hashMap19;
                        HashSet hashSet7 = hashSet6;
                        rd7Var3.S4(lbeVar, arrayList32, lmdVar7, lmdVar8, arrayList33, arrayList34, arrayList35, sparseArray5, arrayList36, hashMap20, hashSet7, runnable4);
                        hashSet6 = hashSet7;
                        hashMap19 = hashMap20;
                        arrayList25 = arrayList36;
                        sparseArray4 = sparseArray5;
                        arrayList24 = arrayList35;
                        arrayList23 = arrayList34;
                        arrayList22 = arrayList33;
                        lmdVar4 = lmdVar8;
                        lmdVar3 = lmdVar7;
                        arrayList30 = arrayList32;
                    }
                    if (lbeVar != null) {
                        rd7Var3.S4(lbeVar, arrayList30, lmdVar3, lmdVar4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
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
    /* JADX WARN: Type inference failed for: r12v10, types: [md6] */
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
        jlb jlbVar;
        Object obj;
        ArrayList arrayList;
        ?? r19;
        String S0;
        String str;
        int i2;
        int i3;
        ss7 ss7Var = (ss7) this.b;
        String str2 = (String) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = ss7Var.n;
        String lowerCase = str2.trim().toLowerCase();
        if (lowerCase.length() == 0) {
            pm.h3(new az6(ss7Var, new ArrayList(), new ArrayList(), new ArrayList(), (byte) 15));
            return;
        }
        ?? r5 = 1;
        boolean z = false;
        String S02 = md6.D0().S0(lowerCase, true, false);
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
            vs7 vs7Var = (vs7) arrayList2.get(i5);
            String[] strArr4 = strArr3;
            if (pth.B(vs7Var.d)) {
                strArr = strArr2;
                eub c1 = notificationsCustomSettingsActivity.getMessagesController().c1(Integer.valueOf((int) (vs7Var.d & 4294967295L)));
                if (c1 != null) {
                    i = i5;
                    w8d b2 = notificationsCustomSettingsActivity.getMessagesController().b2(Long.valueOf(c1.user_id));
                    if (b2 != null) {
                        strArr4[z ? 1 : 0] = wu2.m(z ? 1 : 0, b2.first_name, b2.last_name);
                        strArr4[r5 == true ? 1 : 0] = hif.p(b2);
                    }
                } else {
                    i = i5;
                }
            } else {
                strArr = strArr2;
                i = i5;
                if (pth.D(vs7Var.d)) {
                    w8d b22 = notificationsCustomSettingsActivity.getMessagesController().b2(Long.valueOf(vs7Var.d));
                    if (b22 != null && !b22.deleted) {
                        strArr4[z ? 1 : 0] = wu2.m(z ? 1 : 0, b22.first_name, b22.last_name);
                        strArr4[r5 == true ? 1 : 0] = hif.p(b22);
                        jlbVar = b22;
                        obj = jlbVar;
                        String str3 = strArr4[z ? 1 : 0];
                        strArr4[z ? 1 : 0] = str3.toLowerCase();
                        S0 = md6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
                            if ((str5 == null || !(str5.startsWith(str4) || sr2.A(" ", str4, strArr4[r19]))) && (S0 == null || !(S0.startsWith(str4) || sr2.A(" ", str4, S0)))) {
                                String str6 = strArr4[i7];
                                i3 = (str6 == null || !str6.startsWith(str4)) ? i6 : 2;
                            } else {
                                i3 = i7;
                            }
                            r5 = i7;
                            if (i3 != 0) {
                                if (i3 == r5) {
                                    arrayList5.add(pm.s0(str3, null, str4));
                                } else {
                                    arrayList5.add(pm.s0("@" + strArr4[r5 == true ? 1 : 0], null, "@" + str4));
                                }
                                arrayList4.add(vs7Var);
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
                    jlb O0 = notificationsCustomSettingsActivity.getMessagesController().O0(Long.valueOf(-vs7Var.d));
                    if (O0 != null) {
                        if (!O0.left && !O0.kicked && O0.migrated_to == null) {
                            strArr4[z ? 1 : 0] = O0.title;
                            strArr4[r5 == true ? 1 : 0] = lc2.K(z, O0);
                            jlbVar = O0;
                            obj = jlbVar;
                            String str32 = strArr4[z ? 1 : 0];
                            strArr4[z ? 1 : 0] = str32.toLowerCase();
                            S0 = md6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
            S0 = md6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
        pm.h3(new az6(ss7Var, arrayList4, arrayList5, arrayList3, (byte) 15));
    }

    /* JADX WARN: Code restructure failed: missing block: B:270:0x0525, code lost:
    
        if (r3 != 0) goto L220;
     */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0589  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SparseIntArray sparseIntArray;
        SQLiteCursor sQLiteCursor;
        Exception e;
        xj6 xj6Var;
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
        xub Y;
        int i3;
        long j = 0;
        byte b = 6;
        w8d w8dVar = null;
        int i4 = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((rd7) this.b).getConnectionsManager().sendRequest((v8e) this.c, (fi3) this.d);
                return;
            case 1:
                rd7 rd7Var = (rd7) this.b;
                k8d k8dVar = (k8d) this.c;
                Runnable runnable = (Runnable) this.d;
                rd7Var.o4(k8dVar.users, false);
                rd7Var.h4(k8dVar.chats, false);
                runnable.run();
                return;
            case 2:
                ((rd7) this.b).getNotificationsController().P((ArrayList) this.c, !(((ztd) this.d) instanceof cud), false, null);
                return;
            case 3:
                rd7 rd7Var2 = (rd7) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                vtd vtdVar = (vtd) this.d;
                if (!arrayList.isEmpty()) {
                    pm.h3(new g87(rd7Var2, arrayList, b));
                }
                rd7Var2.getMessagesStorage().p1(vtdVar.new_messages, true, false, false, rd7Var2.getDownloadController().l(), false, 0, 0L);
                return;
            case 4:
                rd7 rd7Var3 = (rd7) this.b;
                nlb nlbVar = (nlb) this.c;
                nlbVar.about = (String) this.d;
                rd7Var3.getMessagesStorage().U1(nlbVar, false);
                jq7 notificationCenter = rd7Var3.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, nlbVar, 0, bool, bool);
                return;
            case 5:
                md7 md7Var = (md7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = md7Var.c;
                if (tLObject instanceof nud) {
                    nud nudVar = (nud) tLObject;
                    if (md7Var.d <= 0 && arrayList3.size() == 1) {
                        if (((n57) arrayList3.get(0)).I0() == null || arrayList2.isEmpty() || ((n57) arrayList2.get(0)).I0() == null || ((n57) arrayList3.get(0)).I0().id != ((n57) arrayList2.get(0)).I0().id) {
                            arrayList3.clear();
                        } else {
                            arrayList2.remove(0);
                        }
                    }
                    md7Var.d = nudVar.count;
                    arrayList3.addAll(arrayList2);
                    md7Var.e = arrayList3.size() >= md7Var.d;
                }
                md7Var.f = false;
                jq7.f(md7Var.a).k(jq7.a4, md7Var);
                return;
            case 6:
                hg7 hg7Var = (hg7) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                j87 j87Var = (j87) this.d;
                hg7Var.getClass();
                int size = arrayList4.size();
                while (i4 < size) {
                    Object obj = arrayList4.get(i4);
                    i4++;
                    xub xubVar = (xub) obj;
                    long n = pth.n(xubVar.peer_id);
                    long n2 = pth.n(xubVar.from_id);
                    int i5 = xubVar.anchor_msg_id;
                    o53 o53Var = hg7Var.r0;
                    int i6 = xubVar.id;
                    xj6 xj6Var2 = (xj6) o53Var.b;
                    SparseIntArray sparseIntArray2 = (SparseIntArray) xj6Var2.f(n);
                    long j2 = j;
                    if (sparseIntArray2 == null) {
                        sparseIntArray = new SparseIntArray();
                        xj6Var2.k(n, sparseIntArray);
                    } else {
                        sparseIntArray = sparseIntArray2;
                    }
                    sparseIntArray.put(i5, i6);
                    a9c e0 = hg7Var.e0(n, i5);
                    if (e0 != null) {
                        xubVar.peer_id = e0.peer_id;
                        xubVar.from_id = e0.from_id;
                        xubVar.out = e0.out;
                        if (n2 > j2) {
                            xubVar.via_bot_id = n2;
                        }
                    }
                    j = j2;
                }
                hg7Var.m1(arrayList4, true);
                j87Var.run();
                return;
            case 7:
                hg7 hg7Var2 = (hg7) this.b;
                xj6 xj6Var3 = (xj6) this.c;
                xj6 xj6Var4 = (xj6) this.d;
                if (xj6Var3 != null) {
                    try {
                        int m = xj6Var3.m();
                        for (int i7 = 0; i7 < m; i7++) {
                            SQLiteDatabase sQLiteDatabase = hg7Var2.b;
                            Locale locale = Locale.US;
                            sQLiteDatabase.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) xj6Var3.n(i7)) + ") AND uid = " + xj6Var3.j(i7) + " AND media = 0").stepThis().dispose();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = null;
                        try {
                            hg7Var2.p(e, true);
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
                if (xj6Var4 != null) {
                    int m2 = xj6Var4.m();
                    for (int i8 = 0; i8 < m2; i8++) {
                        SQLiteDatabase sQLiteDatabase2 = hg7Var2.b;
                        Locale locale2 = Locale.US;
                        sQLiteDatabase2.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) xj6Var4.n(i8)) + ") AND uid = " + xj6Var4.j(i8) + " AND media = 1").stepThis().dispose();
                    }
                }
                SQLiteCursor queryFinalized = hg7Var2.b.queryFinalized("SELECT mid, date, media, uid FROM enc_tasks_v4 WHERE date = (SELECT min(date) FROM enc_tasks_v4)", new Object[0]);
                int i9 = 0;
                xj6 xj6Var5 = null;
                xj6 xj6Var6 = null;
                while (queryFinalized.next()) {
                    try {
                        int intValue = queryFinalized.intValue(0);
                        i9 = queryFinalized.intValue(1);
                        int intValue2 = queryFinalized.intValue(2);
                        long longValue = queryFinalized.longValue(3);
                        if (intValue2 == -1) {
                            if (intValue > 0) {
                                if (xj6Var6 == null) {
                                    xj6Var6 = new xj6();
                                }
                                xj6Var = xj6Var6;
                            }
                            if (xj6Var5 == null) {
                                xj6Var5 = new xj6();
                            }
                            xj6Var = xj6Var5;
                        }
                        ArrayList arrayList5 = (ArrayList) xj6Var.f(longValue);
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                            xj6Var.k(longValue, arrayList5);
                        }
                        arrayList5.add(Integer.valueOf(intValue));
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = queryFinalized;
                        hg7Var2.p(e, true);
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
                rd7 messagesController = hg7Var2.getMessagesController();
                messagesController.getClass();
                Utilities.d.b(new g56((Object) messagesController, (Object) xj6Var5, (Object) xj6Var6, i9, (byte) 10));
                return;
            case 8:
                hg7 hg7Var3 = (hg7) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    if (str.length() != 0) {
                        SQLiteDatabase sQLiteDatabase3 = hg7Var3.b;
                        Locale locale3 = Locale.US;
                        sQLiteDatabase3.executeFast("UPDATE user_phones_v7 SET deleted = 0 WHERE sphone IN(" + str + ")").stepThis().dispose();
                    }
                    if (str2.length() != 0) {
                        SQLiteDatabase sQLiteDatabase4 = hg7Var3.b;
                        Locale locale4 = Locale.US;
                        sQLiteDatabase4.executeFast("UPDATE user_phones_v7 SET deleted = 1 WHERE sphone IN(" + str2 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    hg7Var3.p(e4, true);
                    return;
                }
            case 9:
                hg7 hg7Var4 = (hg7) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str3 = (String) this.d;
                try {
                    currentTime = hg7Var4.getConnectionsManager().getCurrentTime();
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLitePreparedStatement = null;
                }
                try {
                    if (!(tLObject2 instanceof nld)) {
                        if (tLObject2 instanceof pld) {
                            i = ((old) tLObject2).cache_time;
                        }
                        executeFast = hg7Var4.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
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
                    i = ((nld) tLObject2).cache_time;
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
                        hg7Var4.p(e, true);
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
                executeFast = hg7Var4.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
            case 10:
                hg7 hg7Var5 = (hg7) this.b;
                rvb rvbVar = (rvb) this.c;
                rvb rvbVar2 = (rvb) this.d;
                try {
                    sQLitePreparedStatement2 = hg7Var5.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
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
                    if (rvbVar == null || rvbVar.peer == null) {
                        sQLitePreparedStatement2.bindNull(2);
                        nativeByteBuffer3 = null;
                    } else {
                        nativeByteBuffer3 = new NativeByteBuffer(rvbVar.getObjectSize());
                        try {
                            rvbVar.serializeToStream(nativeByteBuffer3);
                            sQLitePreparedStatement2.bindByteBuffer(2, nativeByteBuffer3);
                        } catch (Exception e8) {
                            e = e8;
                            nativeByteBuffer = nativeByteBuffer3;
                            nativeByteBuffer2 = null;
                            try {
                                hg7Var5.p(e, true);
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
                    if (rvbVar2 == null || rvbVar2.peer == null) {
                        sQLitePreparedStatement2.bindNull(3);
                        nativeByteBuffer4 = null;
                    } else {
                        NativeByteBuffer nativeByteBuffer6 = new NativeByteBuffer(rvbVar2.getObjectSize());
                        try {
                            rvbVar2.serializeToStream(nativeByteBuffer6);
                            sQLitePreparedStatement2.bindByteBuffer(3, nativeByteBuffer6);
                            nativeByteBuffer4 = nativeByteBuffer6;
                        } catch (Exception e9) {
                            e = e9;
                            nativeByteBuffer2 = nativeByteBuffer6;
                            nativeByteBuffer = nativeByteBuffer3;
                            hg7Var5.p(e, true);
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
                    hg7Var5.p(e, true);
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
                    hg7Var5.p(e, true);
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
                ((hg7) this.b).getNotificationCenter().k(52, Long.valueOf(n57.E0(((n57) this.c).k)), (ArrayList) this.d);
                return;
            case 12:
                hg7 hg7Var6 = (hg7) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                gp1 gp1Var = (gp1) this.d;
                long e12 = hg7Var6.getUserConfig().e();
                int size2 = arrayList6.size();
                while (i2 < size2) {
                    int i10 = i2 + 1;
                    n57 n57Var = (n57) arrayList6.get(i2);
                    if (!n57Var.r1 && !n57.o4(n57Var.k)) {
                        try {
                            sQLiteCursor2 = hg7Var6.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = ? AND mid = ?", Long.valueOf(n57.E0(n57Var.k)), Integer.valueOf(n57Var.j1()));
                            try {
                                try {
                                    if (sQLiteCursor2.next() && (byteBufferValue = sQLiteCursor2.byteBufferValue(0)) != null) {
                                        a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        pvd.b(TLdeserialize, byteBufferValue, e12);
                                        byteBufferValue.reuse();
                                        n57Var.k.attachPath = TLdeserialize.attachPath;
                                        n57Var.L(true);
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
                                xc4.g(e, true);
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
                pm.h3(gp1Var);
                return;
            case 13:
                a();
                return;
            case 14:
                hg7 hg7Var7 = (hg7) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                h87 h87Var = (h87) this.d;
                hg7Var7.getClass();
                int size3 = arrayList7.size();
                while (i4 < size3) {
                    Object obj2 = arrayList7.get(i4);
                    i4++;
                    xub xubVar2 = (xub) obj2;
                    if (xubVar2.top_msg_id == 0 && (Y = hg7Var7.Y(xubVar2.id, pth.n(xubVar2.peer_id))) != null && (i3 = Y.top_msg_id) != 0) {
                        xubVar2.top_msg_id = i3;
                        agc agcVar = xubVar2.reply_to;
                        if (agcVar != null) {
                            agcVar.forum_topic = true;
                        }
                        xubVar2.flags |= 2;
                    }
                }
                hg7Var7.m1(arrayList7, true);
                h87Var.run();
                return;
            case 15:
                pm.h3(new kd7((m55) this.d, hg7.c0(((xm7) this.b).a).k0(((ppb) this.c).user_id), (byte) 20));
                return;
            case 16:
                xm7 xm7Var = (xm7) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                m55 m55Var = (m55) this.d;
                if (tLObject3 instanceof mid) {
                    mid midVar = (mid) tLObject3;
                    rd7.w1(xm7Var.a).o4(midVar.users, false);
                    rd7.w1(xm7Var.a).h4(midVar.chats, false);
                    long n3 = pth.n(midVar.peer);
                    if (n3 >= 0) {
                        w8dVar = rd7.w1(xm7Var.a).b2(Long.valueOf(n3));
                    }
                }
                m55Var.a(w8dVar);
                return;
            case 17:
                ((eo7) this.b).l1((TLObject) this.c, (ao7) this.d);
                return;
            case 18:
                ((eo7) this.b).q1((TLObject) this.c, (o6e) this.d);
                return;
            case 19:
                jo7 jo7Var = (jo7) this.b;
                e eVar = (e) this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) this.d;
                if (jo7Var.isFinishing()) {
                    return;
                }
                jo7Var.finishFragment();
                if (eVar == null || spannableStringBuilder == null) {
                    return;
                }
                pm.i3(new kd7(eVar, spannableStringBuilder, (byte) 27), 60L);
                return;
            case 20:
                m7g m7gVar = (m7g) this.b;
                l.c((String) this.c, ((e) m7gVar.b).getCurrentAccount(), (FrameLayout) this.d, null, (ave) m7gVar.c);
                return;
            case 21:
                pm.h3(new qo7((s75) this.d, ((e) ((m7g) this.b).b).getMessagesStorage().k0(((ppb) this.c).user_id), b2));
                return;
            case 22:
                m7g m7gVar2 = (m7g) this.b;
                fu9 fu9Var = (fu9) this.c;
                w8d w8dVar2 = (w8d) this.d;
                fu9Var.dismiss();
                m7gVar2.V(ProfileActivity.m3(w8dVar2.id));
                return;
            case 23:
                m7g m7gVar3 = (m7g) this.b;
                uv5 uv5Var = (uv5) this.c;
                String str4 = (String) this.d;
                uv5Var.v();
                m7gVar3.n();
                e eVar2 = (e) m7gVar3.b;
                xm7 xm7Var2 = new xm7(eVar2, eVar2.getContext());
                xm7Var2.D0(str4, false);
                xm7Var2.show();
                return;
            case 24:
                m7g m7gVar4 = (m7g) this.b;
                String str5 = (String) this.c;
                wu2 wu2Var = (wu2) this.d;
                e eVar3 = (e) m7gVar4.b;
                if (eVar3.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str5, null));
                        intent.putExtra("sms_body", wu2Var.s(1));
                        eVar3.getParentActivity().startActivityForResult(intent, 500);
                        return;
                    } catch (Exception e15) {
                        xc4.g(e15, true);
                        return;
                    }
                }
                return;
            case 25:
                m7g m7gVar5 = (m7g) this.b;
                n57 n57Var2 = (n57) this.c;
                CharacterStyle characterStyle = (CharacterStyle) this.d;
                m7gVar5.n();
                m7gVar5.H(n57Var2, characterStyle);
                return;
            case 26:
                b();
                return;
            case 27:
                ((NotificationsSettingsActivity) this.b).M0((ArrayList) this.c, (lu2) this.d);
                return;
            case 28:
                du7 du7Var = (du7) this.b;
                n57 n57Var3 = (n57) this.c;
                e eVar4 = (e) this.d;
                aje ajeVar = new aje();
                ajeVar.offer_msg_id = n57Var3.j1();
                ajeVar.decline = true;
                ConnectionsManager.getInstance(du7Var.c).sendRequestTyped(ajeVar, new pa7(du7Var, eVar4, b));
                return;
            default:
                iu7 iu7Var = (iu7) this.b;
                String str6 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                iu7Var.e = str6;
                iu7Var.b.setImageBitmap(bitmap);
                iu7Var.b.setVisibility(0);
                iu7Var.i0();
                return;
        }
    }
}
