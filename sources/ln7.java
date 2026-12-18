// default package

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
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
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ln7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ln7(Object obj, Object obj2, Object obj3, byte b) {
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
        sr7 sr7Var;
        boolean z2;
        sr7 sr7Var2;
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
        sr7 sr7Var3 = (sr7) this.b;
        ArrayList arrayList5 = (ArrayList) this.c;
        Runnable runnable2 = (Runnable) this.d;
        try {
            SparseArray sparseArray2 = new SparseArray();
            int size3 = sr7Var3.L.size();
            for (int i9 = 0; i9 < size3; i9++) {
                ko7 ko7Var = (ko7) sr7Var3.L.get(i9);
                sparseArray2.put(ko7Var.a, ko7Var);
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
                        int i12 = ep7.z5;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (dialogFilter2.non_contacts) {
                        int i13 = ep7.z5;
                        i |= 2;
                    }
                    if (dialogFilter2.groups) {
                        int i14 = ep7.z5;
                        i |= 4;
                    }
                    if (dialogFilter2.broadcasts) {
                        int i15 = ep7.z5;
                        i |= 8;
                    }
                    if (dialogFilter2.bots) {
                        int i16 = ep7.z5;
                        i |= 16;
                    }
                    if (dialogFilter2.exclude_muted) {
                        int i17 = ep7.z5;
                        i |= 32;
                    }
                    if (dialogFilter2.exclude_read) {
                        int i18 = ep7.z5;
                        i2 = i | 64;
                    } else {
                        i2 = i;
                    }
                    ArrayList arrayList12 = arrayList6;
                    if (dialogFilter2.exclude_archived) {
                        int i19 = ep7.z5;
                        i2 |= 128;
                    }
                    if (dialogFilter2 instanceof TLRPC.TL_dialogFilterChatlist) {
                        int i20 = ep7.z5;
                        i2 = dialogFilter2.has_my_invites ? i2 | 1536 : i2 | 512;
                    }
                    int i21 = i10;
                    ko7 ko7Var2 = (ko7) sr7Var3.M.get(dialogFilter2.id);
                    if (ko7Var2 != null) {
                        sparseArray2.remove(dialogFilter2.id);
                        sparseArray = sparseArray2;
                        if (TextUtils.equals(ko7Var2.b, dialogFilter2.title.text) && l47.M(ko7Var2.c, dialogFilter2.title.entities)) {
                            z4 = false;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = dialogFilter2.title;
                            ko7Var2.b = tL_textWithEntities.text;
                            ko7Var2.c = tL_textWithEntities.entities;
                            z4 = true;
                        }
                        boolean z8 = ko7Var2.n;
                        boolean z9 = z4;
                        boolean z10 = dialogFilter2.title_noanimate;
                        if (z8 != z10) {
                            ko7Var2.n = z10;
                            z9 = true;
                        }
                        int i22 = (dialogFilter2.flags & TLObject.FLAG_27) != 0 ? dialogFilter2.color : -1;
                        if (ko7Var2.m != i22) {
                            ko7Var2.m = i22;
                            z9 = true;
                        }
                        if (ko7Var2.g != i2) {
                            ko7Var2.g = i2;
                            z5 = true;
                            z9 = true;
                        } else {
                            z5 = false;
                        }
                        HashSet hashSet2 = new HashSet(ko7Var2.h);
                        hashSet2.addAll(ko7Var2.i);
                        HashSet hashSet3 = new HashSet();
                        boolean z11 = z5;
                        if (ko7Var2.j.size() != 0) {
                            ArrayList arrayList13 = new ArrayList();
                            runnable = runnable2;
                            int size5 = ko7Var2.j.size();
                            sr7Var = sr7Var3;
                            int i23 = 0;
                            boolean z12 = false;
                            while (i23 < size5) {
                                int i24 = size5;
                                try {
                                    long keyAt = ko7Var2.j.keyAt(i23);
                                    if (gl3.B(keyAt)) {
                                        z12 = true;
                                    }
                                    arrayList13.add(Long.valueOf(keyAt));
                                    i23++;
                                    size5 = i24;
                                } catch (Exception e) {
                                    e = e;
                                    sr7Var3 = sr7Var;
                                    z = true;
                                    sr7Var3.p(e, z);
                                    return;
                                }
                            }
                            if (z12) {
                                linkedHashMap = new LinkedHashMap();
                                arrayList3 = arrayList8;
                                hashMap6 = hashMap8;
                                Collections.sort(arrayList13, new bm4(ko7Var2.j, (byte) 1));
                                int size6 = arrayList13.size();
                                int i25 = 0;
                                while (i25 < size6) {
                                    Long l = (Long) arrayList13.get(i25);
                                    if (gl3.B(l.longValue())) {
                                        arrayList4 = arrayList13;
                                        linkedHashMap.put(Integer.valueOf(i25), l);
                                    } else {
                                        arrayList4 = arrayList13;
                                    }
                                    i25++;
                                    arrayList13 = arrayList4;
                                }
                                size = ko7Var2.j.size();
                                i5 = 0;
                                while (true) {
                                    longSparseIntArray = ko7Var2.j;
                                    if (i5 < size) {
                                        break;
                                    }
                                    long keyAt2 = longSparseIntArray.keyAt(i5);
                                    if (!gl3.B(keyAt2)) {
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
                                    int size7 = ko7Var2.j.size();
                                    if (linkedHashMap != null) {
                                        while (true) {
                                            Long l2 = (Long) linkedHashMap.remove(Integer.valueOf(size7));
                                            if (l2 == null) {
                                                break;
                                            }
                                            ko7Var2.j.put(l2.longValue(), size7);
                                            size7++;
                                            linkedHashMap = linkedHashMap;
                                            hashSet = hashSet;
                                        }
                                    }
                                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                                    HashSet hashSet4 = hashSet;
                                    ko7Var2.j.put(valueOf2.longValue(), size7);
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
                                        ko7Var2.j.put(((Long) ((Map.Entry) it.next()).getValue()).longValue(), ko7Var2.j.size());
                                    }
                                }
                                z6 = z11;
                                z7 = z9;
                                i7 = 0;
                                while (i7 < 2) {
                                    ArrayList Q1 = sr7.Q1(i7 == 0 ? dialogFilter2.include_peers : dialogFilter2.exclude_peers);
                                    ArrayList arrayList14 = i7 == 0 ? ko7Var2.h : ko7Var2.i;
                                    if (i7 == 0) {
                                        ArrayList Q12 = sr7.Q1(dialogFilter2.pinned_peers);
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
                                            ko7Var2.h = Q1;
                                        } else {
                                            ko7Var2.i = Q1;
                                        }
                                        z6 = true;
                                        z7 = true;
                                    }
                                    i7 = i8 + 1;
                                }
                                if (!hashSet3.isEmpty()) {
                                    hashMap10.put(Integer.valueOf(ko7Var2.a), hashSet3);
                                    z7 = true;
                                }
                                if (z7) {
                                    arrayList10.add(ko7Var2);
                                }
                                if (z6) {
                                    hashSet = hashSet5;
                                } else {
                                    hashSet = hashSet5;
                                    hashSet.add(Integer.valueOf(ko7Var2.a));
                                }
                                hashMap = hashMap7;
                                hashMap2 = hashMap10;
                                arrayList = arrayList3;
                                hashMap3 = hashMap6;
                            }
                        } else {
                            sr7Var = sr7Var3;
                            runnable = runnable2;
                        }
                        arrayList3 = arrayList8;
                        hashMap6 = hashMap8;
                        linkedHashMap = null;
                        size = ko7Var2.j.size();
                        i5 = 0;
                        while (true) {
                            longSparseIntArray = ko7Var2.j;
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
                        sr7Var = sr7Var3;
                        ArrayList arrayList15 = arrayList8;
                        HashMap hashMap11 = hashMap8;
                        sparseArray = sparseArray2;
                        runnable = runnable2;
                        try {
                            ko7 ko7Var3 = new ko7();
                            ko7Var3.a = dialogFilter2.id;
                            ko7Var3.g = i2;
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = dialogFilter2.title;
                            ko7Var3.b = tL_textWithEntities2.text;
                            ko7Var3.c = tL_textWithEntities2.entities;
                            ko7Var3.n = dialogFilter2.title_noanimate;
                            ko7Var3.m = (dialogFilter2.flags & TLObject.FLAG_27) != 0 ? dialogFilter2.color : -1;
                            ko7Var3.e = -1;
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
                                        if (!ko7Var3.h.contains(valueOf)) {
                                            ko7Var3.h.add(valueOf);
                                        }
                                        HashMap hashMap13 = hashMap10;
                                        int i33 = i31;
                                        z3 = true;
                                        try {
                                            ko7Var3.j.put(valueOf.longValue(), ko7Var3.j.size() + 1);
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
                                            sr7Var3 = sr7Var;
                                            sr7Var3.p(e, z);
                                            return;
                                        }
                                    }
                                }
                                int i34 = i31;
                                HashMap hashMap14 = hashMap7;
                                HashMap hashMap15 = hashMap10;
                                ArrayList<TLRPC.InputPeer> arrayList16 = i34 == 0 ? dialogFilter2.include_peers : dialogFilter2.exclude_peers;
                                ArrayList arrayList17 = i34 == 0 ? ko7Var3.h : ko7Var3.i;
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
                            arrayList10.add(ko7Var3);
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
                    sr7Var3 = sr7Var;
                    hashMap8 = hashMap3;
                    hashMap7 = hashMap;
                    i10 = i21 + 1;
                    arrayList5 = arrayList11;
                } catch (Exception e4) {
                    e = e4;
                    z2 = true;
                    z = z2;
                    sr7Var3.p(e, z);
                    return;
                }
            }
            sr7Var = sr7Var3;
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
                sr7Var2 = sr7Var;
                try {
                    J0 = new TLRPC.TL_messages_dialogs();
                } catch (Exception e5) {
                    e = e5;
                    sr7Var3 = sr7Var2;
                    z = true;
                    sr7Var3.p(e, z);
                    return;
                }
            } else {
                try {
                    sr7Var2 = sr7Var;
                } catch (Exception e6) {
                    e = e6;
                    sr7Var2 = sr7Var;
                    sr7Var3 = sr7Var2;
                    z = z2;
                    sr7Var3.p(e, z);
                    return;
                }
                try {
                    J0 = sr7Var2.J0(arrayList7, arrayList19, new ArrayList(), TextUtils.join(",", arrayList9));
                    int size11 = J0.dialogs.size();
                    for (int i36 = 0; i36 < size11; i36++) {
                        hashMap9.remove(Long.valueOf(J0.dialogs.get(i36).id));
                    }
                } catch (Exception e7) {
                    e = e7;
                    sr7Var3 = sr7Var2;
                    z = z2;
                    sr7Var3.p(e, z);
                    return;
                }
            }
            final TLRPC.TL_messages_dialogs tL_messages_dialogs = J0;
            final ArrayList arrayList20 = new ArrayList();
            if (!arrayList7.isEmpty()) {
                sr7Var2.m0(arrayList7, arrayList20, false);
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
                sr7Var2.R(TextUtils.join(str3, arrayList19), arrayList21);
                int size13 = arrayList21.size();
                for (int i38 = 0; i38 < size13; i38++) {
                    hashMap17.remove(Long.valueOf(((TLRPC.Chat) arrayList21.get(i38)).id));
                }
            }
            if (hashMap16.isEmpty() && hashMap17.isEmpty()) {
                if (hashMap9.isEmpty()) {
                    sr7Var3 = sr7Var2;
                    try {
                        sr7Var3.c1(tL_messages_dialogs, null, arrayList20, arrayList21, arrayList10, sparseArray3, arrayList18, hashMap18, hashSet, runnable3);
                        return;
                    } catch (Exception e8) {
                        e = e8;
                        z = z2;
                        sr7Var3.p(e, z);
                        return;
                    }
                }
            }
            sr7Var3 = sr7Var2;
            final ep7 messagesController = sr7Var3.getMessagesController();
            final TLRPC.TL_messages_dialogs tL_messages_dialogs2 = new TLRPC.TL_messages_dialogs();
            messagesController.getClass();
            Utilities.d.b(new Runnable() { // from class: fn7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:41:0x015f  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    TLRPC.TL_users_getUsers tL_users_getUsers;
                    ep7 ep7Var;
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
                    ep7 ep7Var2;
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
                            ep7Var = ep7.this;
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
                            tL_users_getUsers.id.add(ep7Var.p1((TLRPC.InputPeer) entry.getValue()));
                            if (tL_users_getUsers.id.size() == 100) {
                                break;
                            } else {
                                arrayList30 = arrayList29;
                            }
                        }
                        arrayList30 = arrayList29;
                        ep7Var.O4(tL_users_getUsers, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_users_getUsers != null) {
                        ep7Var.O4(tL_users_getUsers, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    TLRPC.TL_messages_getChats tL_messages_getChats = null;
                    loop2: while (true) {
                        tL_channels_getChannels = null;
                        for (Map.Entry entry2 : hashMap17.entrySet()) {
                            ep7Var2 = ep7Var;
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
                                    ep7Var = ep7Var2;
                                    tL_messages_dialogs4 = tL_messages_dialogs6;
                                    ep7Var.O4(tL_messages_getChats, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                                    tL_messages_getChats = null;
                                } else {
                                    tL_messages_dialogs3 = tL_messages_dialogs5;
                                    ep7Var = ep7Var2;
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
                                    TLRPC.Chat M0 = ep7.s1(ztc.w0).M0(Long.valueOf(inputPeer4.channel_id));
                                    if (M0 != null && M0.access_hash == 0 && M0.fromMessageId != 0 && M0.fromMessageDialogId != 0) {
                                        TLRPC.TL_inputChannelFromMessage tL_inputChannelFromMessage = new TLRPC.TL_inputChannelFromMessage();
                                        arrayList28 = arrayList24;
                                        tL_inputChannelFromMessage.channel_id = inputPeer4.channel_id;
                                        tL_inputChannelFromMessage.peer = ep7.s1(ztc.w0).j1(M0.fromMessageDialogId);
                                        tL_inputChannelFromMessage.msg_id = M0.fromMessageId;
                                        tL_inputChannel = tL_inputChannelFromMessage;
                                        arrayList31.add(tL_inputChannel);
                                        if (tL_channels_getChannels2.id.size() != 100) {
                                            break;
                                        }
                                        tL_messages_dialogs3 = tL_messages_dialogs5;
                                        ep7Var = ep7Var2;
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
                                ep7Var = ep7Var2;
                                tL_messages_dialogs4 = tL_messages_dialogs6;
                            }
                        }
                        tL_messages_dialogs3 = tL_messages_dialogs5;
                        ep7Var = ep7Var2;
                        tL_messages_dialogs4 = tL_messages_dialogs6;
                        arrayList24 = arrayList28;
                        arrayList22 = arrayList26;
                        arrayList23 = arrayList27;
                        ep7Var.O4(tL_channels_getChannels2, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_messages_getChats != null) {
                        ep7Var.O4(tL_messages_getChats, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_channels_getChannels != null) {
                        ep7Var.O4(tL_channels_getChannels, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    ep7 ep7Var3 = ep7Var;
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
                        ep7Var3.O4(tL_messages_getPeerDialogs, arrayList32, tL_messages_dialogs7, tL_messages_dialogs8, arrayList33, arrayList34, arrayList35, sparseArray5, arrayList36, hashMap20, hashSet7, runnable4);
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
                        ep7Var3.O4(tL_messages_getPeerDialogs, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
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
    /* JADX WARN: Type inference failed for: r12v10, types: [on6] */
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
        d48 d48Var = (d48) this.b;
        String str2 = (String) this.d;
        ArrayList arrayList2 = (ArrayList) this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = d48Var.n;
        String lowerCase = str2.trim().toLowerCase();
        if (lowerCase.length() == 0) {
            cm.f3(new j37((Object) d48Var, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 16));
            return;
        }
        ?? r5 = 1;
        boolean z = false;
        String S02 = on6.D0().S0(lowerCase, true, false);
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
            g48 g48Var = (g48) arrayList2.get(i5);
            String[] strArr4 = strArr3;
            if (gl3.B(g48Var.d)) {
                strArr = strArr2;
                TLRPC.EncryptedChat a1 = notificationsCustomSettingsActivity.getMessagesController().a1(Integer.valueOf((int) (g48Var.d & 4294967295L)));
                if (a1 != null) {
                    i = i5;
                    TLRPC.User X1 = notificationsCustomSettingsActivity.getMessagesController().X1(Long.valueOf(a1.user_id));
                    if (X1 != null) {
                        strArr4[z ? 1 : 0] = gz2.m(z ? 1 : 0, X1.first_name, X1.last_name);
                        strArr4[r5 == true ? 1 : 0] = muc.p(X1);
                    }
                } else {
                    i = i5;
                }
            } else {
                strArr = strArr2;
                i = i5;
                if (gl3.D(g48Var.d)) {
                    TLRPC.User X12 = notificationsCustomSettingsActivity.getMessagesController().X1(Long.valueOf(g48Var.d));
                    if (X12 != null && !X12.deleted) {
                        strArr4[z ? 1 : 0] = gz2.m(z ? 1 : 0, X12.first_name, X12.last_name);
                        strArr4[r5 == true ? 1 : 0] = muc.p(X12);
                        chat = X12;
                        obj = chat;
                        String str3 = strArr4[z ? 1 : 0];
                        strArr4[z ? 1 : 0] = str3.toLowerCase();
                        S0 = on6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
                            if ((str5 == null || !(str5.startsWith(str4) || le9.t(" ", str4, strArr4[r19]))) && (S0 == null || !(S0.startsWith(str4) || le9.t(" ", str4, S0)))) {
                                String str6 = strArr4[i7];
                                i3 = (str6 == null || !str6.startsWith(str4)) ? i6 : 2;
                            } else {
                                i3 = i7;
                            }
                            r5 = i7;
                            if (i3 != 0) {
                                if (i3 == r5) {
                                    arrayList5.add(cm.s0(str3, null, str4));
                                } else {
                                    arrayList5.add(cm.s0("@" + strArr4[r5 == true ? 1 : 0], null, "@" + str4));
                                }
                                arrayList4.add(g48Var);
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
                    TLRPC.Chat M0 = notificationsCustomSettingsActivity.getMessagesController().M0(Long.valueOf(-g48Var.d));
                    if (M0 != null) {
                        if (!M0.left && !M0.kicked && M0.migrated_to == null) {
                            strArr4[z ? 1 : 0] = M0.title;
                            strArr4[r5 == true ? 1 : 0] = dg2.K(M0, z);
                            chat = M0;
                            obj = chat;
                            String str32 = strArr4[z ? 1 : 0];
                            strArr4[z ? 1 : 0] = str32.toLowerCase();
                            S0 = on6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
            S0 = on6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
        cm.f3(new j37((Object) d48Var, (Object) arrayList4, (Object) arrayList5, (Object) arrayList3, (byte) 16));
    }

    private final void c() {
        lg8 lg8Var = (lg8) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        lg8Var.I1();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                lg8Var.X1(on6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                lg8Var.X1(on6.M0(R.string.AppName, null), on6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? on6.G(intValue, "Seconds", new Object[0]) : on6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lg8Var.getParentActivity());
        String a0 = on6.a0("RestoreEmailSent", null, 2131745683, tL_auth_passwordRecovery.email_pattern);
        ee eeVar = alertDialog$Builder.a;
        eeVar.X = a0;
        eeVar.V = on6.M0(2131745681, null);
        alertDialog$Builder.j(on6.M0(2131747437, null), new mt6(lg8Var, tL_auth_passwordRecovery, (byte) 18));
        Dialog showDialog = lg8Var.showDialog(eeVar);
        if (showDialog != null) {
            showDialog.setCanceledOnTouchOutside(false);
            showDialog.setCancelable(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:290:0x0585, code lost:
    
        if (r3 != 0) goto L240;
     */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:302:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x05e5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SparseIntArray sparseIntArray;
        SQLiteCursor sQLiteCursor;
        Exception e;
        cu6 cu6Var;
        SQLitePreparedStatement sQLitePreparedStatement;
        int i;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement2;
        NativeByteBuffer nativeByteBuffer;
        int i2;
        SQLiteCursor sQLiteCursor2;
        NativeByteBuffer byteBufferValue;
        TL_ephemeral.EphemeralMessage W;
        int i3;
        byte b = 4;
        long j = 0;
        NativeByteBuffer nativeByteBuffer2 = null;
        r7 = null;
        TLRPC.User user = null;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ep7 ep7Var = (ep7) this.b;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.c;
                chatFull.about = (String) this.d;
                ep7Var.getMessagesStorage().S1(chatFull, false);
                v18 notificationCenter = ep7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, chatFull, 0, bool, bool);
                return;
            case 1:
                zo7 zo7Var = (zo7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = zo7Var.c;
                if (tLObject instanceof TLRPC.TL_savedMusic) {
                    TLRPC.TL_savedMusic tL_savedMusic = (TLRPC.TL_savedMusic) tLObject;
                    if (zo7Var.d <= 0 && arrayList2.size() == 1) {
                        if (((ug7) arrayList2.get(0)).F0() == null || arrayList.isEmpty() || ((ug7) arrayList.get(0)).F0() == null || ((ug7) arrayList2.get(0)).F0().id != ((ug7) arrayList.get(0)).F0().id) {
                            arrayList2.clear();
                        } else {
                            arrayList.remove(0);
                        }
                    }
                    zo7Var.d = tL_savedMusic.count;
                    arrayList2.addAll(arrayList);
                    zo7Var.e = arrayList2.size() >= zo7Var.d;
                }
                zo7Var.f = false;
                v18.f(zo7Var.a).k(v18.X3, zo7Var);
                return;
            case 2:
                sr7 sr7Var = (sr7) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                uj7 uj7Var = (uj7) this.d;
                sr7Var.getClass();
                int size = arrayList3.size();
                while (i4 < size) {
                    Object obj = arrayList3.get(i4);
                    i4++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage = (TL_ephemeral.EphemeralMessage) obj;
                    long n = gl3.n(ephemeralMessage.peer_id);
                    long n2 = gl3.n(ephemeralMessage.from_id);
                    int i5 = ephemeralMessage.anchor_msg_id;
                    ha5 ha5Var = sr7Var.r0;
                    int i6 = ephemeralMessage.id;
                    cu6 cu6Var2 = (cu6) ha5Var.a;
                    SparseIntArray sparseIntArray2 = (SparseIntArray) cu6Var2.f(n);
                    long j2 = j;
                    if (sparseIntArray2 == null) {
                        sparseIntArray = new SparseIntArray();
                        cu6Var2.k(n, sparseIntArray);
                    } else {
                        sparseIntArray = sparseIntArray2;
                    }
                    sparseIntArray.put(i5, i6);
                    TLRPC.Message c0 = sr7Var.c0(n, i5);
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
                sr7Var.k1(arrayList3, true);
                uj7Var.run();
                return;
            case 3:
                sr7 sr7Var2 = (sr7) this.b;
                cu6 cu6Var3 = (cu6) this.c;
                cu6 cu6Var4 = (cu6) this.d;
                if (cu6Var3 != null) {
                    try {
                        int m = cu6Var3.m();
                        for (int i7 = 0; i7 < m; i7++) {
                            SQLiteDatabase sQLiteDatabase = sr7Var2.b;
                            Locale locale = Locale.US;
                            sQLiteDatabase.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) cu6Var3.n(i7)) + ") AND uid = " + cu6Var3.j(i7) + " AND media = 0").stepThis().dispose();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = null;
                        try {
                            sr7Var2.p(e, true);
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
                if (cu6Var4 != null) {
                    int m2 = cu6Var4.m();
                    for (int i8 = 0; i8 < m2; i8++) {
                        SQLiteDatabase sQLiteDatabase2 = sr7Var2.b;
                        Locale locale2 = Locale.US;
                        sQLiteDatabase2.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) cu6Var4.n(i8)) + ") AND uid = " + cu6Var4.j(i8) + " AND media = 1").stepThis().dispose();
                    }
                }
                SQLiteCursor queryFinalized = sr7Var2.b.queryFinalized("SELECT mid, date, media, uid FROM enc_tasks_v4 WHERE date = (SELECT min(date) FROM enc_tasks_v4)", new Object[0]);
                int i9 = 0;
                cu6 cu6Var5 = null;
                cu6 cu6Var6 = null;
                while (queryFinalized.next()) {
                    try {
                        int intValue = queryFinalized.intValue(0);
                        i9 = queryFinalized.intValue(1);
                        int intValue2 = queryFinalized.intValue(2);
                        long longValue = queryFinalized.longValue(3);
                        if (intValue2 == -1) {
                            if (intValue > 0) {
                                if (cu6Var6 == null) {
                                    cu6Var6 = new cu6();
                                }
                                cu6Var = cu6Var6;
                            }
                            if (cu6Var5 == null) {
                                cu6Var5 = new cu6();
                            }
                            cu6Var = cu6Var6;
                            cu6Var6 = cu6Var5;
                        }
                        ArrayList arrayList4 = (ArrayList) cu6Var6.f(longValue);
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            cu6Var6.k(longValue, arrayList4);
                        }
                        arrayList4.add(Integer.valueOf(intValue));
                        cu6Var6 = cu6Var;
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = queryFinalized;
                        sr7Var2.p(e, true);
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
                ep7 messagesController = sr7Var2.getMessagesController();
                messagesController.getClass();
                Utilities.d.b(new uf6((Object) messagesController, (Object) cu6Var5, (Object) cu6Var6, i9, (byte) 10));
                return;
            case 4:
                sr7 sr7Var3 = (sr7) this.b;
                String str = (String) this.d;
                String str2 = (String) this.c;
                try {
                    if (str.length() != 0) {
                        SQLiteDatabase sQLiteDatabase3 = sr7Var3.b;
                        Locale locale3 = Locale.US;
                        sQLiteDatabase3.executeFast("UPDATE user_phones_v7 SET deleted = 0 WHERE sphone IN(" + str + ")").stepThis().dispose();
                    }
                    if (str2.length() != 0) {
                        SQLiteDatabase sQLiteDatabase4 = sr7Var3.b;
                        Locale locale4 = Locale.US;
                        sQLiteDatabase4.executeFast("UPDATE user_phones_v7 SET deleted = 1 WHERE sphone IN(" + str2 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    sr7Var3.p(e4, true);
                    return;
                }
            case 5:
                sr7 sr7Var4 = (sr7) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str3 = (String) this.d;
                try {
                    int currentTime = sr7Var4.getConnectionsManager().getCurrentTime();
                    try {
                        if (!(tLObject2 instanceof TLRPC.TL_messages_botCallbackAnswer)) {
                            if (tLObject2 instanceof TLRPC.TL_messages_botResults) {
                                i = ((TLRPC.TL_messages_botResults) tLObject2).cache_time;
                            }
                            executeFast = sr7Var4.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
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
                            sr7Var4.p(e, true);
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
                    executeFast = sr7Var4.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
                } catch (Exception e6) {
                    e = e6;
                    sQLitePreparedStatement = null;
                } catch (Throwable th6) {
                    th = th6;
                    sQLitePreparedStatement = null;
                }
            case 6:
                sr7 sr7Var5 = (sr7) this.b;
                TL_feed.FeedPosition feedPosition = (TL_feed.FeedPosition) this.c;
                TL_feed.FeedPosition feedPosition2 = (TL_feed.FeedPosition) this.d;
                try {
                    try {
                        sQLitePreparedStatement2 = sr7Var5.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
                    } catch (Throwable th7) {
                        th = th7;
                    }
                    try {
                        sQLitePreparedStatement2.requery();
                        sQLitePreparedStatement2.bindInteger(1, 1);
                        if (feedPosition == null || feedPosition.peer == null) {
                            sQLitePreparedStatement2.bindNull(2);
                            nativeByteBuffer2 = null;
                        } else {
                            nativeByteBuffer2 = new NativeByteBuffer(feedPosition.getObjectSize());
                            try {
                                feedPosition.serializeToStream(nativeByteBuffer2);
                                sQLitePreparedStatement2.bindByteBuffer(2, nativeByteBuffer2);
                            } catch (Exception e7) {
                                e = e7;
                                nativeByteBuffer = null;
                                sr7Var5.p(e, true);
                                if (nativeByteBuffer2 != null) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                if (sQLitePreparedStatement2 == null) {
                                }
                                sQLitePreparedStatement2.dispose();
                                return;
                            } catch (Throwable th8) {
                                th = th8;
                                nativeByteBuffer = null;
                                if (nativeByteBuffer2 != null) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                if (sQLitePreparedStatement2 != null) {
                                }
                                throw th;
                            }
                        }
                        if (feedPosition2 == null || feedPosition2.peer == null) {
                            sQLitePreparedStatement2.bindNull(3);
                            nativeByteBuffer = null;
                        } else {
                            NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(feedPosition2.getObjectSize());
                            try {
                                feedPosition2.serializeToStream(nativeByteBuffer4);
                                sQLitePreparedStatement2.bindByteBuffer(3, nativeByteBuffer4);
                                nativeByteBuffer = nativeByteBuffer4;
                            } catch (Exception e8) {
                                e = e8;
                                nativeByteBuffer = nativeByteBuffer4;
                                sr7Var5.p(e, true);
                                if (nativeByteBuffer2 != null) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                if (sQLitePreparedStatement2 == null) {
                                }
                                sQLitePreparedStatement2.dispose();
                                return;
                            } catch (Throwable th9) {
                                th = th9;
                                nativeByteBuffer = nativeByteBuffer4;
                                if (nativeByteBuffer2 != null) {
                                    nativeByteBuffer2.reuse();
                                }
                                if (nativeByteBuffer != null) {
                                    nativeByteBuffer.reuse();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                throw th;
                            }
                        }
                        try {
                            sQLitePreparedStatement2.bindLong(4, System.currentTimeMillis());
                            sQLitePreparedStatement2.step();
                            if (nativeByteBuffer2 != null) {
                                nativeByteBuffer2.reuse();
                            }
                            if (nativeByteBuffer != null) {
                                nativeByteBuffer.reuse();
                            }
                        } catch (Exception e9) {
                            e = e9;
                            sr7Var5.p(e, true);
                            if (nativeByteBuffer2 != null) {
                                nativeByteBuffer2.reuse();
                            }
                            if (nativeByteBuffer != null) {
                                nativeByteBuffer.reuse();
                            }
                            if (sQLitePreparedStatement2 == null) {
                                return;
                            }
                            sQLitePreparedStatement2.dispose();
                            return;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        nativeByteBuffer2 = null;
                        nativeByteBuffer = null;
                        sr7Var5.p(e, true);
                        if (nativeByteBuffer2 != null) {
                        }
                        if (nativeByteBuffer != null) {
                        }
                        if (sQLitePreparedStatement2 == null) {
                        }
                        sQLitePreparedStatement2.dispose();
                        return;
                    } catch (Throwable th10) {
                        th = th10;
                        nativeByteBuffer2 = null;
                        nativeByteBuffer = null;
                        if (nativeByteBuffer2 != null) {
                        }
                        if (nativeByteBuffer != null) {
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
            case 7:
                ((sr7) this.b).getNotificationCenter().k(52, Long.valueOf(ug7.B0(((ug7) this.c).k)), (ArrayList) this.d);
                return;
            case 8:
                sr7 sr7Var6 = (sr7) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                uq1 uq1Var = (uq1) this.d;
                long e12 = sr7Var6.getUserConfig().e();
                int size2 = arrayList5.size();
                while (i2 < size2) {
                    int i10 = i2 + 1;
                    ug7 ug7Var = (ug7) arrayList5.get(i2);
                    if (!ug7Var.r1 && !ug7.f4(ug7Var.k)) {
                        try {
                            sQLiteCursor2 = sr7Var6.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = ? AND mid = ?", Long.valueOf(ug7.B0(ug7Var.k)), Integer.valueOf(ug7Var.f1()));
                            try {
                                try {
                                    if (sQLiteCursor2.next() && (byteBufferValue = sQLiteCursor2.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        TLdeserialize.readAttachPath(byteBufferValue, e12);
                                        byteBufferValue.reuse();
                                        ug7Var.k.attachPath = TLdeserialize.attachPath;
                                        ug7Var.K(true);
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    if (sQLiteCursor2 != null) {
                                        sQLiteCursor2.dispose();
                                    }
                                    throw th;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                pj4.g(e, true);
                                i2 = sQLiteCursor2 == null ? i10 : 0;
                                sQLiteCursor2.dispose();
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
                cm.f3(uq1Var);
                return;
            case 9:
                a();
                return;
            case 10:
                sr7 sr7Var7 = (sr7) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                tj7 tj7Var = (tj7) this.d;
                sr7Var7.getClass();
                int size3 = arrayList6.size();
                while (i4 < size3) {
                    Object obj2 = arrayList6.get(i4);
                    i4++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage2 = (TL_ephemeral.EphemeralMessage) obj2;
                    if (ephemeralMessage2.top_msg_id == 0 && (W = sr7Var7.W(ephemeralMessage2.id, gl3.n(ephemeralMessage2.peer_id))) != null && (i3 = W.top_msg_id) != 0) {
                        ephemeralMessage2.top_msg_id = i3;
                        TLRPC.MessageReplyHeader messageReplyHeader = ephemeralMessage2.reply_to;
                        if (messageReplyHeader != null) {
                            messageReplyHeader.forum_topic = true;
                        }
                        ephemeralMessage2.flags |= 2;
                    }
                }
                sr7Var7.k1(arrayList6, true);
                tj7Var.run();
                return;
            case 11:
                cm.f3(new dq7((cd5) this.d, sr7.a0(((jy7) this.b).a).i0(((TLRPC.TL_contact) this.c).user_id), (byte) 18));
                return;
            case 12:
                jy7 jy7Var = (jy7) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                cd5 cd5Var = (cd5) this.d;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    ep7.s1(jy7Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    ep7.s1(jy7Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    long n3 = gl3.n(tL_contacts_resolvedPeer.peer);
                    if (n3 >= 0) {
                        user = ep7.s1(jy7Var.a).X1(Long.valueOf(n3));
                    }
                }
                cd5Var.a(user);
                return;
            case 13:
                ((pz7) this.b).s1((TLObject) this.c, (TL_feed.TL_feed_setInterestCategories) this.d);
                return;
            case 14:
                vz7 vz7Var = (vz7) this.b;
                e eVar = (e) this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) this.d;
                if (vz7Var.isFinishing()) {
                    return;
                }
                vz7Var.finishFragment();
                if (eVar == null || spannableStringBuilder == null) {
                    return;
                }
                cm.g3(new dq7(eVar, spannableStringBuilder, (byte) 22), 60L);
                return;
            case 15:
                e08 e08Var = (e08) this.b;
                cba cbaVar = (cba) this.c;
                TLRPC.User user2 = (TLRPC.User) this.d;
                cbaVar.dismiss();
                e08Var.a.presentFragment(ProfileActivity.i3(user2.id));
                return;
            case 16:
                e08 e08Var2 = (e08) this.b;
                y56 y56Var = (y56) this.c;
                String str4 = (String) this.d;
                y56Var.v();
                pz7 pz7Var = e08Var2.a;
                jy7 jy7Var2 = new jy7(pz7Var, pz7Var.getParentActivity());
                jy7Var2.C0(str4, false);
                jy7Var2.show();
                return;
            case 17:
                e08 e08Var3 = (e08) this.b;
                String str5 = (String) this.d;
                gz2 gz2Var = (gz2) this.c;
                pz7 pz7Var2 = e08Var3.a;
                if (pz7Var2.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str5, null));
                        intent.putExtra("sms_body", gz2Var.s(1));
                        pz7Var2.getParentActivity().startActivityForResult(intent, 500);
                        return;
                    } catch (Exception e15) {
                        pj4.g(e15, true);
                        return;
                    }
                }
                return;
            case 18:
                ((e08) this.b).c((ug7) this.c, (CharacterStyle) this.d);
                return;
            case 19:
                cm.f3(new dq7((kf5) this.d, ((e08) this.b).a.getMessagesStorage().i0(((TLRPC.TL_contact) this.c).user_id), (byte) 26));
                return;
            case 20:
                b();
                return;
            case 21:
                ((NotificationsSettingsActivity) this.b).M0((ArrayList) this.c, (wy2) this.d);
                return;
            case 22:
                r58 r58Var = (r58) this.b;
                ug7 ug7Var2 = (ug7) this.c;
                e eVar2 = (e) this.d;
                TL_payments.TL_resolveStarGiftOffer tL_resolveStarGiftOffer = new TL_payments.TL_resolveStarGiftOffer();
                tL_resolveStarGiftOffer.offer_msg_id = ug7Var2.f1();
                tL_resolveStarGiftOffer.decline = true;
                ConnectionsManager.getInstance(r58Var.c).sendRequestTyped(tL_resolveStarGiftOffer, new tm7(r58Var, eVar2, b));
                return;
            case 23:
                v58 v58Var = (v58) this.b;
                String str6 = (String) this.d;
                Bitmap bitmap = (Bitmap) this.c;
                v58Var.e = str6;
                v58Var.b.setImageBitmap(bitmap);
                v58Var.b.setVisibility(0);
                v58Var.j0();
                return;
            case 24:
                boolean[] zArr = (boolean[]) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                a58 a58Var = (a58) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                a58Var.a(0L);
                return;
            case 25:
                boolean[] zArr2 = (boolean[]) this.b;
                k21 k21Var = (k21) this.c;
                ee eeVar = (ee) this.d;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                k21Var.c(false);
                eeVar.dismiss();
                return;
            case 26:
                h9b h9bVar = (h9b) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                String str7 = (String) this.d;
                e S = LaunchActivity.S();
                d51 d51Var = h9bVar != null ? (d51) h9bVar.run() : null;
                if (d51Var == null) {
                    d51Var = S != null ? d51.b0(S) : d51.Y();
                }
                TLRPC.Document document = starGift.getDocument();
                w41 q = document != null ? d51Var.q(document, str7) : d51Var.Q(R.raw.contact_check, 36, str7);
                q.u = true;
                q.j();
                return;
            case 27:
                ((w88) this.b).o0((TLObject) this.d, (TLRPC.TL_error) this.c);
                return;
            case 28:
                c();
                return;
            default:
                ((lu4) this.b).S(((TLRPC.TL_error) this.c).text, (String) this.d);
                return;
        }
    }

    public /* synthetic */ ln7(Object obj, String str, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
    }
}
