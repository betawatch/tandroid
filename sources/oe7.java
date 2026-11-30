// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.net.Uri;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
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
import org.telegram.messenger.ImageReceiver;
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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oe7(Object obj, Object obj2, Object obj3, byte b) {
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
        rg7 rg7Var;
        boolean z2;
        rg7 rg7Var2;
        TLRPC.TL_messages_dialogs H0;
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
        rg7 rg7Var3 = (rg7) this.b;
        ArrayList arrayList5 = (ArrayList) this.c;
        Runnable runnable2 = (Runnable) this.d;
        try {
            SparseArray sparseArray2 = new SparseArray();
            int size3 = rg7Var3.I.size();
            for (int i9 = 0; i9 < size3; i9++) {
                id7 id7Var = (id7) rg7Var3.I.get(i9);
                sparseArray2.put(id7Var.a, id7Var);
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
                        int i12 = ce7.s5;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (dialogFilter2.non_contacts) {
                        int i13 = ce7.s5;
                        i |= 2;
                    }
                    if (dialogFilter2.groups) {
                        int i14 = ce7.s5;
                        i |= 4;
                    }
                    if (dialogFilter2.broadcasts) {
                        int i15 = ce7.s5;
                        i |= 8;
                    }
                    if (dialogFilter2.bots) {
                        int i16 = ce7.s5;
                        i |= 16;
                    }
                    if (dialogFilter2.exclude_muted) {
                        int i17 = ce7.s5;
                        i |= 32;
                    }
                    if (dialogFilter2.exclude_read) {
                        int i18 = ce7.s5;
                        i2 = i | 64;
                    } else {
                        i2 = i;
                    }
                    ArrayList arrayList12 = arrayList6;
                    if (dialogFilter2.exclude_archived) {
                        int i19 = ce7.s5;
                        i2 |= 128;
                    }
                    if (dialogFilter2 instanceof TLRPC.TL_dialogFilterChatlist) {
                        int i20 = ce7.s5;
                        i2 = dialogFilter2.has_my_invites ? i2 | 1536 : i2 | 512;
                    }
                    int i21 = i10;
                    id7 id7Var2 = (id7) rg7Var3.J.get(dialogFilter2.id);
                    if (id7Var2 != null) {
                        sparseArray2.remove(dialogFilter2.id);
                        sparseArray = sparseArray2;
                        if (TextUtils.equals(id7Var2.b, dialogFilter2.title.text) && ot6.M(id7Var2.c, dialogFilter2.title.entities)) {
                            z4 = false;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = dialogFilter2.title;
                            id7Var2.b = tL_textWithEntities.text;
                            id7Var2.c = tL_textWithEntities.entities;
                            z4 = true;
                        }
                        boolean z8 = id7Var2.n;
                        boolean z9 = z4;
                        boolean z10 = dialogFilter2.title_noanimate;
                        if (z8 != z10) {
                            id7Var2.n = z10;
                            z9 = true;
                        }
                        int i22 = (dialogFilter2.flags & TLObject.FLAG_27) != 0 ? dialogFilter2.color : -1;
                        if (id7Var2.m != i22) {
                            id7Var2.m = i22;
                            z9 = true;
                        }
                        if (id7Var2.g != i2) {
                            id7Var2.g = i2;
                            z5 = true;
                            z9 = true;
                        } else {
                            z5 = false;
                        }
                        HashSet hashSet2 = new HashSet(id7Var2.h);
                        hashSet2.addAll(id7Var2.i);
                        HashSet hashSet3 = new HashSet();
                        boolean z11 = z5;
                        if (id7Var2.j.size() != 0) {
                            ArrayList arrayList13 = new ArrayList();
                            runnable = runnable2;
                            int size5 = id7Var2.j.size();
                            rg7Var = rg7Var3;
                            int i23 = 0;
                            boolean z12 = false;
                            while (i23 < size5) {
                                int i24 = size5;
                                try {
                                    long keyAt = id7Var2.j.keyAt(i23);
                                    if (fg3.B(keyAt)) {
                                        z12 = true;
                                    }
                                    arrayList13.add(Long.valueOf(keyAt));
                                    i23++;
                                    size5 = i24;
                                } catch (Exception e) {
                                    e = e;
                                    rg7Var3 = rg7Var;
                                    z = true;
                                    rg7Var3.p(e, z);
                                    return;
                                }
                            }
                            if (z12) {
                                linkedHashMap = new LinkedHashMap();
                                arrayList3 = arrayList8;
                                hashMap6 = hashMap8;
                                Collections.sort(arrayList13, new if4(id7Var2.j, (byte) 1));
                                int size6 = arrayList13.size();
                                int i25 = 0;
                                while (i25 < size6) {
                                    Long l = (Long) arrayList13.get(i25);
                                    if (fg3.B(l.longValue())) {
                                        arrayList4 = arrayList13;
                                        linkedHashMap.put(Integer.valueOf(i25), l);
                                    } else {
                                        arrayList4 = arrayList13;
                                    }
                                    i25++;
                                    arrayList13 = arrayList4;
                                }
                                size = id7Var2.j.size();
                                i5 = 0;
                                while (true) {
                                    longSparseIntArray = id7Var2.j;
                                    if (i5 < size) {
                                        break;
                                    }
                                    long keyAt2 = longSparseIntArray.keyAt(i5);
                                    if (!fg3.B(keyAt2)) {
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
                                    int size7 = id7Var2.j.size();
                                    if (linkedHashMap != null) {
                                        while (true) {
                                            Long l2 = (Long) linkedHashMap.remove(Integer.valueOf(size7));
                                            if (l2 == null) {
                                                break;
                                            }
                                            id7Var2.j.put(l2.longValue(), size7);
                                            size7++;
                                            linkedHashMap = linkedHashMap;
                                            hashSet = hashSet;
                                        }
                                    }
                                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                                    HashSet hashSet4 = hashSet;
                                    id7Var2.j.put(valueOf2.longValue(), size7);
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
                                        id7Var2.j.put(((Long) ((Map.Entry) it.next()).getValue()).longValue(), id7Var2.j.size());
                                    }
                                }
                                z6 = z11;
                                z7 = z9;
                                i7 = 0;
                                while (i7 < 2) {
                                    ArrayList N1 = rg7.N1(i7 == 0 ? dialogFilter2.include_peers : dialogFilter2.exclude_peers);
                                    ArrayList arrayList14 = i7 == 0 ? id7Var2.h : id7Var2.i;
                                    if (i7 == 0) {
                                        ArrayList N12 = rg7.N1(dialogFilter2.pinned_peers);
                                        i8 = i7;
                                        for (int i28 = 0; i28 < N12.size(); i28++) {
                                            N1.remove(N12.get(i28));
                                        }
                                        N1.addAll(0, N12);
                                    } else {
                                        i8 = i7;
                                    }
                                    int size8 = N1.size();
                                    boolean z13 = N1.size() != arrayList14.size();
                                    if (!z13) {
                                        int i29 = 0;
                                        while (true) {
                                            if (i29 >= size8) {
                                                break;
                                            }
                                            int i30 = size8;
                                            if (!arrayList14.contains(N1.get(i29))) {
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
                                            id7Var2.h = N1;
                                        } else {
                                            id7Var2.i = N1;
                                        }
                                        z6 = true;
                                        z7 = true;
                                    }
                                    i7 = i8 + 1;
                                }
                                if (!hashSet3.isEmpty()) {
                                    hashMap10.put(Integer.valueOf(id7Var2.a), hashSet3);
                                    z7 = true;
                                }
                                if (z7) {
                                    arrayList10.add(id7Var2);
                                }
                                if (z6) {
                                    hashSet = hashSet5;
                                } else {
                                    hashSet = hashSet5;
                                    hashSet.add(Integer.valueOf(id7Var2.a));
                                }
                                hashMap = hashMap7;
                                hashMap2 = hashMap10;
                                arrayList = arrayList3;
                                hashMap3 = hashMap6;
                            }
                        } else {
                            rg7Var = rg7Var3;
                            runnable = runnable2;
                        }
                        arrayList3 = arrayList8;
                        hashMap6 = hashMap8;
                        linkedHashMap = null;
                        size = id7Var2.j.size();
                        i5 = 0;
                        while (true) {
                            longSparseIntArray = id7Var2.j;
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
                        rg7Var = rg7Var3;
                        ArrayList arrayList15 = arrayList8;
                        HashMap hashMap11 = hashMap8;
                        sparseArray = sparseArray2;
                        runnable = runnable2;
                        try {
                            id7 id7Var3 = new id7();
                            id7Var3.a = dialogFilter2.id;
                            id7Var3.g = i2;
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = dialogFilter2.title;
                            id7Var3.b = tL_textWithEntities2.text;
                            id7Var3.c = tL_textWithEntities2.entities;
                            id7Var3.n = dialogFilter2.title_noanimate;
                            id7Var3.m = (dialogFilter2.flags & TLObject.FLAG_27) != 0 ? dialogFilter2.color : -1;
                            id7Var3.e = -1;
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
                                        if (!id7Var3.h.contains(valueOf)) {
                                            id7Var3.h.add(valueOf);
                                        }
                                        HashMap hashMap13 = hashMap10;
                                        int i33 = i31;
                                        z3 = true;
                                        try {
                                            id7Var3.j.put(valueOf.longValue(), id7Var3.j.size() + 1);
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
                                            rg7Var3 = rg7Var;
                                            rg7Var3.p(e, z);
                                            return;
                                        }
                                    }
                                }
                                int i34 = i31;
                                HashMap hashMap14 = hashMap7;
                                HashMap hashMap15 = hashMap10;
                                ArrayList<TLRPC.InputPeer> arrayList16 = i34 == 0 ? dialogFilter2.include_peers : dialogFilter2.exclude_peers;
                                ArrayList arrayList17 = i34 == 0 ? id7Var3.h : id7Var3.i;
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
                            arrayList10.add(id7Var3);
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
                    rg7Var3 = rg7Var;
                    hashMap8 = hashMap3;
                    hashMap7 = hashMap;
                    i10 = i21 + 1;
                    arrayList5 = arrayList11;
                } catch (Exception e4) {
                    e = e4;
                    z2 = true;
                    z = z2;
                    rg7Var3.p(e, z);
                    return;
                }
            }
            rg7Var = rg7Var3;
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
                rg7Var2 = rg7Var;
                try {
                    H0 = new TLRPC.TL_messages_dialogs();
                } catch (Exception e5) {
                    e = e5;
                    rg7Var3 = rg7Var2;
                    z = true;
                    rg7Var3.p(e, z);
                    return;
                }
            } else {
                try {
                    rg7Var2 = rg7Var;
                } catch (Exception e6) {
                    e = e6;
                    rg7Var2 = rg7Var;
                    rg7Var3 = rg7Var2;
                    z = z2;
                    rg7Var3.p(e, z);
                    return;
                }
                try {
                    H0 = rg7Var2.H0(arrayList7, arrayList19, new ArrayList(), TextUtils.join(",", arrayList9));
                    int size11 = H0.dialogs.size();
                    for (int i36 = 0; i36 < size11; i36++) {
                        hashMap9.remove(Long.valueOf(H0.dialogs.get(i36).id));
                    }
                } catch (Exception e7) {
                    e = e7;
                    rg7Var3 = rg7Var2;
                    z = z2;
                    rg7Var3.p(e, z);
                    return;
                }
            }
            final TLRPC.TL_messages_dialogs tL_messages_dialogs = H0;
            final ArrayList arrayList20 = new ArrayList();
            if (!arrayList7.isEmpty()) {
                rg7Var2.m0(arrayList7, arrayList20, false);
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
                rg7Var2.R(TextUtils.join(str3, arrayList19), arrayList21);
                int size13 = arrayList21.size();
                for (int i38 = 0; i38 < size13; i38++) {
                    hashMap17.remove(Long.valueOf(((TLRPC.Chat) arrayList21.get(i38)).id));
                }
            }
            if (hashMap16.isEmpty() && hashMap17.isEmpty()) {
                if (hashMap9.isEmpty()) {
                    rg7Var3 = rg7Var2;
                    try {
                        rg7Var3.Z0(tL_messages_dialogs, null, arrayList20, arrayList21, arrayList10, sparseArray3, arrayList18, hashMap18, hashSet, runnable3);
                        return;
                    } catch (Exception e8) {
                        e = e8;
                        z = z2;
                        rg7Var3.p(e, z);
                        return;
                    }
                }
            }
            rg7Var3 = rg7Var2;
            final ce7 messagesController = rg7Var3.getMessagesController();
            final TLRPC.TL_messages_dialogs tL_messages_dialogs2 = new TLRPC.TL_messages_dialogs();
            messagesController.getClass();
            Utilities.d.c(new Runnable() { // from class: ec7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:41:0x015f  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    TLRPC.TL_users_getUsers tL_users_getUsers;
                    ce7 ce7Var;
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
                    ce7 ce7Var2;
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
                            ce7Var = ce7.this;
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
                            tL_users_getUsers.id.add(ce7Var.p1((TLRPC.InputPeer) entry.getValue()));
                            if (tL_users_getUsers.id.size() == 100) {
                                break;
                            } else {
                                arrayList30 = arrayList29;
                            }
                        }
                        arrayList30 = arrayList29;
                        ce7Var.N4(tL_users_getUsers, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_users_getUsers != null) {
                        ce7Var.N4(tL_users_getUsers, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    TLRPC.TL_messages_getChats tL_messages_getChats = null;
                    loop2: while (true) {
                        tL_channels_getChannels = null;
                        for (Map.Entry entry2 : hashMap17.entrySet()) {
                            ce7Var2 = ce7Var;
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
                                    ce7Var = ce7Var2;
                                    tL_messages_dialogs4 = tL_messages_dialogs6;
                                    ce7Var.N4(tL_messages_getChats, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                                    tL_messages_getChats = null;
                                } else {
                                    tL_messages_dialogs3 = tL_messages_dialogs5;
                                    ce7Var = ce7Var2;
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
                                    TLRPC.Chat M0 = ce7.s1(pdc.t0).M0(Long.valueOf(inputPeer4.channel_id));
                                    if (M0 != null && M0.access_hash == 0 && M0.fromMessageId != 0 && M0.fromMessageDialogId != 0) {
                                        TLRPC.TL_inputChannelFromMessage tL_inputChannelFromMessage = new TLRPC.TL_inputChannelFromMessage();
                                        arrayList28 = arrayList24;
                                        tL_inputChannelFromMessage.channel_id = inputPeer4.channel_id;
                                        tL_inputChannelFromMessage.peer = ce7.s1(pdc.t0).j1(M0.fromMessageDialogId);
                                        tL_inputChannelFromMessage.msg_id = M0.fromMessageId;
                                        tL_inputChannel = tL_inputChannelFromMessage;
                                        arrayList31.add(tL_inputChannel);
                                        if (tL_channels_getChannels2.id.size() != 100) {
                                            break;
                                        }
                                        tL_messages_dialogs3 = tL_messages_dialogs5;
                                        ce7Var = ce7Var2;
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
                                ce7Var = ce7Var2;
                                tL_messages_dialogs4 = tL_messages_dialogs6;
                            }
                        }
                        tL_messages_dialogs3 = tL_messages_dialogs5;
                        ce7Var = ce7Var2;
                        tL_messages_dialogs4 = tL_messages_dialogs6;
                        arrayList24 = arrayList28;
                        arrayList22 = arrayList26;
                        arrayList23 = arrayList27;
                        ce7Var.N4(tL_channels_getChannels2, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_messages_getChats != null) {
                        ce7Var.N4(tL_messages_getChats, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_channels_getChannels != null) {
                        ce7Var.N4(tL_channels_getChannels, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    ce7 ce7Var3 = ce7Var;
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
                        ce7Var3.N4(tL_messages_getPeerDialogs, arrayList32, tL_messages_dialogs7, tL_messages_dialogs8, arrayList33, arrayList34, arrayList35, sparseArray5, arrayList36, hashMap20, hashSet7, runnable4);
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
                        ce7Var3.N4(tL_messages_getPeerDialogs, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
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
    /* JADX WARN: Type inference failed for: r12v10, types: [sc6] */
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
        nr7 nr7Var = (nr7) this.b;
        String str2 = (String) this.d;
        ArrayList arrayList2 = (ArrayList) this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = nr7Var.n;
        String lowerCase = str2.trim().toLowerCase();
        if (lowerCase.length() == 0) {
            gl.d3(new sz6(nr7Var, new ArrayList(), new ArrayList(), new ArrayList()));
            return;
        }
        ?? r5 = 1;
        boolean z = false;
        String S02 = sc6.D0().S0(lowerCase, true, false);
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
            qr7 qr7Var = (qr7) arrayList2.get(i5);
            String[] strArr4 = strArr3;
            if (fg3.B(qr7Var.d)) {
                strArr = strArr2;
                TLRPC.EncryptedChat a1 = notificationsCustomSettingsActivity.getMessagesController().a1(Integer.valueOf((int) (qr7Var.d & 4294967295L)));
                if (a1 != null) {
                    i = i5;
                    TLRPC.User X1 = notificationsCustomSettingsActivity.getMessagesController().X1(Long.valueOf(a1.user_id));
                    if (X1 != null) {
                        strArr4[z ? 1 : 0] = uv2.m(z ? 1 : 0, X1.first_name, X1.last_name);
                        strArr4[r5 == true ? 1 : 0] = cec.p(X1);
                    }
                } else {
                    i = i5;
                }
            } else {
                strArr = strArr2;
                i = i5;
                if (fg3.D(qr7Var.d)) {
                    TLRPC.User X12 = notificationsCustomSettingsActivity.getMessagesController().X1(Long.valueOf(qr7Var.d));
                    if (X12 != null && !X12.deleted) {
                        strArr4[z ? 1 : 0] = uv2.m(z ? 1 : 0, X12.first_name, X12.last_name);
                        strArr4[r5 == true ? 1 : 0] = cec.p(X12);
                        chat = X12;
                        obj = chat;
                        String str3 = strArr4[z ? 1 : 0];
                        strArr4[z ? 1 : 0] = str3.toLowerCase();
                        S0 = sc6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
                            if ((str5 == null || !(str5.startsWith(str4) || ck9.t(" ", str4, strArr4[r19]))) && (S0 == null || !(S0.startsWith(str4) || ck9.t(" ", str4, S0)))) {
                                String str6 = strArr4[i7];
                                i3 = (str6 == null || !str6.startsWith(str4)) ? i6 : 2;
                            } else {
                                i3 = i7;
                            }
                            r5 = i7;
                            if (i3 != 0) {
                                if (i3 == r5) {
                                    arrayList5.add(gl.s0(str3, null, str4));
                                } else {
                                    arrayList5.add(gl.s0("@" + strArr4[r5 == true ? 1 : 0], null, "@" + str4));
                                }
                                arrayList4.add(qr7Var);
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
                    TLRPC.Chat M0 = notificationsCustomSettingsActivity.getMessagesController().M0(Long.valueOf(-qr7Var.d));
                    if (M0 != null) {
                        if (!M0.left && !M0.kicked && M0.migrated_to == null) {
                            strArr4[z ? 1 : 0] = M0.title;
                            strArr4[r5 == true ? 1 : 0] = fd2.K(M0, z);
                            chat = M0;
                            obj = chat;
                            String str32 = strArr4[z ? 1 : 0];
                            strArr4[z ? 1 : 0] = str32.toLowerCase();
                            S0 = sc6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
            S0 = sc6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
        gl.d3(new sz6(nr7Var, arrayList4, arrayList5, arrayList3));
    }

    private final void c() {
        int i;
        p28 p28Var = (p28) this.b;
        byte[] bArr = (byte[]) this.c;
        String str = (String) this.d;
        SecureRandom secureRandom = Utilities.b;
        z28 z28Var = p28Var.e;
        secureRandom.setSeed(z28Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = z28Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = nu9.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] i1 = z28.i1();
        z28Var.d1 = i1;
        z28Var.c1 = Utilities.g(Utilities.o(32L, i1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = z28Var.K.new_secure_algo;
        byte b = 0;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            z28Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(z28Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = z28Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = z28Var.d1;
            tL_secureSecretSettings.secure_secret_id = z28Var.c1;
            passwordinputsettings.flags |= 4;
        }
        i = ((e) z28Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(updatepasswordsettings, new m28(p28Var, b));
    }

    private final void d() {
        int i;
        int i2;
        int i3;
        v28 v28Var = (v28) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
        int i4 = v28Var.M;
        z28 z28Var = v28Var.R;
        z28Var.z1();
        v28Var.K = false;
        if (tL_error == null) {
            v28Var.r();
            v28Var.q();
            z28Var.C1.c(z28Var.F, (String) z28Var.t1.get("phone"), null, null, null, null, null, null, null, null, new q18(z28Var, (byte) 6), null);
            return;
        }
        v28Var.L = tL_error.text;
        if ((i4 == 3 && ((i3 = v28Var.N) == 4 || i3 == 2)) || ((i4 == 2 && ((i = v28Var.N) == 4 || i == 3)) || (i4 == 4 && v28Var.N == 2))) {
            v28Var.p();
        }
        if (i4 == 2) {
            gl.z3(true);
            ep7.e().a(v28Var, ep7.j4);
        } else if (i4 == 3) {
            gl.y3(true);
            ep7.e().a(v28Var, ep7.k4);
        }
        v28Var.J = true;
        if (i4 != 3) {
            i2 = ((e) z28Var).currentAccount;
            ij.c0(i2, tL_error, z28Var, verifyphone, new Object[0]);
        }
        z28Var.P1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                v28Var.c(true);
                z28Var.M1(null, 0, true);
                return;
            }
            return;
        }
        int i5 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = v28Var.d;
            if (i5 >= editTextBoldCursorArr.length) {
                editTextBoldCursorArr[0].requestFocus();
                return;
            } else {
                editTextBoldCursorArr[i5].setText("");
                i5++;
            }
        }
    }

    private final void e() {
        p pVar = (p) this.b;
        TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = (TLRPC.TL_payments_validatedRequestedInfo) this.c;
        an7 an7Var = (an7) this.d;
        pVar.getClass();
        pVar.F0 = tL_payments_validatedRequestedInfo;
        an7Var.run();
        pVar.I0(false);
        pVar.M0(true, false);
    }

    private final void f() {
        ((p) this.b).k0((TL_account.Password) this.c, (byte[]) this.d);
    }

    private final void g() {
        ((p) this.b).s0((TLRPC.TL_error) this.c, (TLRPC.TL_payments_sendPaymentForm) this.d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:285:0x079e, code lost:
    
        if (r3 != 0) goto L237;
     */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0802  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        Exception e;
        ej6 ej6Var;
        SQLitePreparedStatement sQLitePreparedStatement;
        int currentTime;
        int i;
        SQLitePreparedStatement executeFast;
        int i2;
        SQLiteCursor sQLiteCursor2;
        NativeByteBuffer byteBufferValue;
        TL_ephemeral.EphemeralMessage W;
        int i3;
        TLRPC.TL_availableReaction tL_availableReaction;
        TLRPC.TL_availableReaction tL_availableReaction2;
        vl vlVar;
        byte b = 6;
        byte b2 = 15;
        TLRPC.User user = null;
        int i4 = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                rg7 rg7Var = (rg7) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                t87 t87Var = (t87) this.d;
                rg7Var.getClass();
                int size = arrayList.size();
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage = (TL_ephemeral.EphemeralMessage) obj;
                    long n = fg3.n(ephemeralMessage.peer_id);
                    long n2 = fg3.n(ephemeralMessage.from_id);
                    int i5 = ephemeralMessage.anchor_msg_id;
                    t05 t05Var = rg7Var.o0;
                    int i6 = ephemeralMessage.id;
                    ej6 ej6Var2 = (ej6) t05Var.a;
                    SparseIntArray sparseIntArray = (SparseIntArray) ej6Var2.f(n);
                    if (sparseIntArray == null) {
                        sparseIntArray = new SparseIntArray();
                        ej6Var2.k(n, sparseIntArray);
                    }
                    sparseIntArray.put(i5, i6);
                    TLRPC.Message c0 = rg7Var.c0(n, i5);
                    if (c0 != null) {
                        ephemeralMessage.peer_id = c0.peer_id;
                        ephemeralMessage.from_id = c0.from_id;
                        ephemeralMessage.out = c0.out;
                        if (n2 > 0) {
                            ephemeralMessage.via_bot_id = n2;
                        }
                    }
                }
                rg7Var.h1(arrayList, true);
                t87Var.run();
                return;
            case 1:
                rg7 rg7Var2 = (rg7) this.b;
                ej6 ej6Var3 = (ej6) this.c;
                ej6 ej6Var4 = (ej6) this.d;
                if (ej6Var3 != null) {
                    try {
                        int m = ej6Var3.m();
                        for (int i7 = 0; i7 < m; i7++) {
                            SQLiteDatabase sQLiteDatabase = rg7Var2.b;
                            Locale locale = Locale.US;
                            sQLiteDatabase.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) ej6Var3.n(i7)) + ") AND uid = " + ej6Var3.j(i7) + " AND media = 0").stepThis().dispose();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = null;
                        try {
                            rg7Var2.p(e, true);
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
                if (ej6Var4 != null) {
                    int m2 = ej6Var4.m();
                    for (int i8 = 0; i8 < m2; i8++) {
                        SQLiteDatabase sQLiteDatabase2 = rg7Var2.b;
                        Locale locale2 = Locale.US;
                        sQLiteDatabase2.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) ej6Var4.n(i8)) + ") AND uid = " + ej6Var4.j(i8) + " AND media = 1").stepThis().dispose();
                    }
                }
                SQLiteCursor queryFinalized = rg7Var2.b.queryFinalized("SELECT mid, date, media, uid FROM enc_tasks_v4 WHERE date = (SELECT min(date) FROM enc_tasks_v4)", new Object[0]);
                int i9 = 0;
                ej6 ej6Var5 = null;
                ej6 ej6Var6 = null;
                while (queryFinalized.next()) {
                    try {
                        int intValue = queryFinalized.intValue(0);
                        i9 = queryFinalized.intValue(1);
                        int intValue2 = queryFinalized.intValue(2);
                        long longValue = queryFinalized.longValue(3);
                        if (intValue2 == -1) {
                            if (intValue > 0) {
                                if (ej6Var6 == null) {
                                    ej6Var6 = new ej6();
                                }
                                ej6Var = ej6Var6;
                            }
                            if (ej6Var5 == null) {
                                ej6Var5 = new ej6();
                            }
                            ej6Var = ej6Var5;
                        }
                        ArrayList arrayList2 = (ArrayList) ej6Var.f(longValue);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            ej6Var.k(longValue, arrayList2);
                        }
                        arrayList2.add(Integer.valueOf(intValue));
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = queryFinalized;
                        rg7Var2.p(e, true);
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
                ce7 messagesController = rg7Var2.getMessagesController();
                messagesController.getClass();
                Utilities.d.c(new a56((Object) messagesController, (Object) ej6Var5, (Object) ej6Var6, i9, (byte) 10));
                return;
            case 2:
                rg7 rg7Var3 = (rg7) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    if (str.length() != 0) {
                        SQLiteDatabase sQLiteDatabase3 = rg7Var3.b;
                        Locale locale3 = Locale.US;
                        sQLiteDatabase3.executeFast("UPDATE user_phones_v7 SET deleted = 0 WHERE sphone IN(" + str + ")").stepThis().dispose();
                    }
                    if (str2.length() != 0) {
                        SQLiteDatabase sQLiteDatabase4 = rg7Var3.b;
                        Locale locale4 = Locale.US;
                        sQLiteDatabase4.executeFast("UPDATE user_phones_v7 SET deleted = 1 WHERE sphone IN(" + str2 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    rg7Var3.p(e4, true);
                    return;
                }
            case 3:
                rg7 rg7Var4 = (rg7) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str3 = (String) this.d;
                try {
                    currentTime = rg7Var4.getConnectionsManager().getCurrentTime();
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLitePreparedStatement = null;
                }
                try {
                    if (!(tLObject instanceof TLRPC.TL_messages_botCallbackAnswer)) {
                        if (tLObject instanceof TLRPC.TL_messages_botResults) {
                            i = ((TLRPC.TL_messages_botResults) tLObject).cache_time;
                        }
                        executeFast = rg7Var4.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tLObject.getObjectSize());
                        tLObject.serializeToStream(nativeByteBuffer);
                        executeFast.bindString(1, str3);
                        executeFast.bindInteger(2, currentTime);
                        executeFast.bindByteBuffer(3, nativeByteBuffer);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                        return;
                    }
                    i = ((TLRPC.TL_messages_botCallbackAnswer) tLObject).cache_time;
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tLObject.getObjectSize());
                    tLObject.serializeToStream(nativeByteBuffer2);
                    executeFast.bindString(1, str3);
                    executeFast.bindInteger(2, currentTime);
                    executeFast.bindByteBuffer(3, nativeByteBuffer2);
                    executeFast.step();
                    executeFast.dispose();
                    nativeByteBuffer2.reuse();
                    return;
                } catch (Exception e6) {
                    e = e6;
                    sQLitePreparedStatement = executeFast;
                    try {
                        rg7Var4.p(e, true);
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
                executeFast = rg7Var4.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
            case 4:
                ((rg7) this.b).getNotificationCenter().k(50, Long.valueOf(y57.B0(((y57) this.d).k)), (ArrayList) this.c);
                return;
            case 5:
                rg7 rg7Var5 = (rg7) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                so1 so1Var = (so1) this.d;
                long e7 = rg7Var5.getUserConfig().e();
                int size2 = arrayList3.size();
                while (i2 < size2) {
                    int i10 = i2 + 1;
                    y57 y57Var = (y57) arrayList3.get(i2);
                    if (!y57Var.r1 && !y57.a4(y57Var.k)) {
                        try {
                            sQLiteCursor2 = rg7Var5.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = ? AND mid = ?", Long.valueOf(y57.B0(y57Var.k)), Integer.valueOf(y57Var.e1()));
                            try {
                                try {
                                    if (sQLiteCursor2.next() && (byteBufferValue = sQLiteCursor2.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        TLdeserialize.readAttachPath(byteBufferValue, e7);
                                        byteBufferValue.reuse();
                                        y57Var.k.attachPath = TLdeserialize.attachPath;
                                        y57Var.K(true);
                                    }
                                } catch (Exception e8) {
                                    e = e8;
                                    yc4.g(e, true);
                                    i2 = sQLiteCursor2 == null ? i10 : 0;
                                    sQLiteCursor2.dispose();
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e9) {
                            e = e9;
                            sQLiteCursor2 = null;
                        } catch (Throwable th8) {
                            th = th8;
                            sQLiteCursor2 = null;
                        }
                        sQLiteCursor2.dispose();
                    }
                }
                gl.d3(so1Var);
                return;
            case 6:
                a();
                return;
            case 7:
                rg7 rg7Var6 = (rg7) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                s87 s87Var = (s87) this.d;
                rg7Var6.getClass();
                int size3 = arrayList4.size();
                while (i4 < size3) {
                    Object obj2 = arrayList4.get(i4);
                    i4++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage2 = (TL_ephemeral.EphemeralMessage) obj2;
                    if (ephemeralMessage2.top_msg_id == 0 && (W = rg7Var6.W(ephemeralMessage2.id, fg3.n(ephemeralMessage2.peer_id))) != null && (i3 = W.top_msg_id) != 0) {
                        ephemeralMessage2.top_msg_id = i3;
                        TLRPC.MessageReplyHeader messageReplyHeader = ephemeralMessage2.reply_to;
                        if (messageReplyHeader != null) {
                            messageReplyHeader.forum_topic = true;
                        }
                        ephemeralMessage2.flags |= 2;
                    }
                }
                rg7Var6.h1(arrayList4, true);
                s87Var.run();
                return;
            case 8:
                gl.d3(new an7((s45) this.d, rg7.a0(((cn7) this.b).a).i0(((TLRPC.TL_contact) this.c).user_id), b3));
                return;
            case 9:
                cn7 cn7Var = (cn7) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                s45 s45Var = (s45) this.d;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    ce7.s1(cn7Var.a).j4(tL_contacts_resolvedPeer.users, false);
                    ce7.s1(cn7Var.a).c4(tL_contacts_resolvedPeer.chats, false);
                    long n3 = fg3.n(tL_contacts_resolvedPeer.peer);
                    if (n3 >= 0) {
                        user = ce7.s1(cn7Var.a).X1(Long.valueOf(n3));
                    }
                }
                s45Var.a(user);
                return;
            case 10:
                zn7 zn7Var = (zn7) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = (TL_feed.TL_feed_setInterestCategories) this.d;
                HashSet hashSet = zn7Var.e;
                wn7[] wn7VarArr = zn7Var.b;
                if (zn7Var.h) {
                    return;
                }
                zn7Var.f = false;
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    hashSet.clear();
                    hashSet.addAll(tL_feed_setInterestCategories.category_ids);
                    zn7Var.s = true;
                    for (int size4 = wn7VarArr[0].a.size() - 1; size4 >= 0; size4--) {
                        if (wn7VarArr[0].a.get(size4) instanceof TL_feed.TL_feedItemInterestCategories) {
                            wn7VarArr[0].a.remove(size4);
                        }
                    }
                    zn7.P0(wn7VarArr[0]);
                    w21 Q = e31.b0(zn7Var).Q(R.raw.contact_check, 36, sc6.M0(2131747979, null));
                    a21 a21Var = Q.e;
                    Q.l = true;
                    a21Var.pillStyle = true;
                    a21Var.f();
                    if (a21Var instanceof d21) {
                        int themedColor = zn7Var.getThemedColor(pqb.yj);
                        ((d21) a21Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
                    }
                    Q.j();
                } else {
                    mqb.x(null, 2131747980, e31.b0(zn7Var), null);
                }
                zn7Var.Q0(true);
                return;
            case 11:
                zn7 zn7Var2 = (zn7) this.b;
                wn7 wn7Var = (wn7) this.c;
                y57 y57Var2 = (y57) this.d;
                if (zn7Var2.h || !wn7Var.a.remove(y57Var2)) {
                    return;
                }
                wn7Var.c.remove(y57Var2);
                zn7.P0(wn7Var);
                return;
            case 12:
                go7 go7Var = (go7) this.b;
                ww9 ww9Var = (ww9) this.c;
                TLRPC.User user2 = (TLRPC.User) this.d;
                ww9Var.dismiss();
                go7Var.a.presentFragment(ProfileActivity.P2(user2.id));
                return;
            case 13:
                go7 go7Var2 = (go7) this.b;
                gv5 gv5Var = (gv5) this.c;
                String str4 = (String) this.d;
                gv5Var.v();
                zn7 zn7Var3 = go7Var2.a;
                cn7 cn7Var2 = new cn7(zn7Var3, zn7Var3.getParentActivity());
                cn7Var2.I0(str4, false);
                cn7Var2.show();
                return;
            case 14:
                go7 go7Var3 = (go7) this.b;
                String str5 = (String) this.c;
                uv2 uv2Var = (uv2) this.d;
                zn7 zn7Var4 = go7Var3.a;
                if (zn7Var4.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str5, null));
                        intent.putExtra("sms_body", uv2Var.s(1));
                        zn7Var4.getParentActivity().startActivityForResult(intent, 500);
                        return;
                    } catch (Exception e10) {
                        yc4.g(e10, true);
                        return;
                    }
                }
                return;
            case 15:
                ((go7) this.b).c((y57) this.c, (CharacterStyle) this.d);
                return;
            case 16:
                gl.d3(new an7((l55) this.d, ((go7) this.b).a.getMessagesStorage().i0(((TLRPC.TL_contact) this.c).user_id), b));
                return;
            case 17:
                b();
                return;
            case 18:
                ((NotificationsSettingsActivity) this.b).D0((ArrayList) this.c, (jv2) this.d);
                return;
            case 19:
                boolean[] zArr = (boolean[]) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                ks7 ks7Var = (ks7) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                ks7Var.a(0L);
                return;
            case 20:
                boolean[] zArr2 = (boolean[]) this.b;
                m01 m01Var = (m01) this.c;
                hd hdVar = (hd) this.d;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                m01Var.c(false);
                hdVar.dismiss();
                return;
            case 21:
                ((rv7) this.b).f0((TLObject) this.d, (TLRPC.TL_error) this.c);
                return;
            case 22:
                z28 z28Var = (z28) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                z28Var.z1();
                if (tL_error != null) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        z28Var.O1(sc6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    } else {
                        int intValue3 = Utilities.z(tL_error.text).intValue();
                        z28Var.O1(sc6.M0(R.string.AppName, null), sc6.a0("FloodWaitTime", null, 2131750638, intValue3 < 60 ? sc6.G(intValue3, "Seconds", new Object[0]) : sc6.G(intValue3 / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject4;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z28Var.getParentActivity());
                alertDialog$Builder.a.U = sc6.a0("RestoreEmailSent", null, 2131745799, tL_auth_passwordRecovery.email_pattern);
                alertDialog$Builder.a.S = sc6.M0(2131745797, null);
                alertDialog$Builder.j(sc6.M0(2131747550, null), new wn6(z28Var, tL_auth_passwordRecovery, b2));
                Dialog showDialog = z28Var.showDialog(alertDialog$Builder.a);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 23:
                ((rn4) this.b).Z(((TLRPC.TL_error) this.c).text, (String) this.d);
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
                r78 r78Var = (r78) this.b;
                e79 e79Var = (e79) this.c;
                View view = (View) this.d;
                m88 m88Var = r78Var.a;
                m88Var.e3 = true;
                l88 l88Var = m88Var.y1;
                ImageReceiver imageReceiver = m88Var.V2;
                boolean[] zArr3 = {false};
                w8b w8bVar = m88Var.o0;
                w8bVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new uk(w8bVar, (byte) 2)).setDuration(150L).start();
                int M = gl.M(8.0f);
                w8b w8bVar2 = new w8b(m88Var.getContext(), m88Var.h1);
                m88Var.o0 = w8bVar2;
                w8bVar2.setPadding(M, M, M, M);
                m88Var.n0.addView(m88Var.o0, que.e(40, 40, 3));
                vl vlVar2 = m88Var.Y2;
                if (vlVar2 != null) {
                    vlVar2.o(m88Var);
                    m88Var.Y2 = null;
                }
                xl xlVar = m88Var.W2;
                if (xlVar != null) {
                    xlVar.d(m88Var);
                    m88Var.W2 = null;
                }
                m88Var.Z2 = false;
                if (e79Var.g != 0) {
                    m88Var.Z2 = true;
                    vl vlVar3 = new vl(2, m88Var.m2, e79Var.g);
                    m88Var.Y2 = vlVar3;
                    vlVar3.b(m88Var);
                } else if (e79Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) ot6.d0(m88Var.m2).r.get(e79Var.f)) != null) {
                    m88Var.X2.Y(null, null, io5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    imageReceiver.d0(io5.b(tL_availableReaction.around_animation), a79.a(), null, null, null, 0);
                    if (imageReceiver.y() != null) {
                        imageReceiver.y().I(0, false, true);
                    }
                }
                m88Var.o0.setReaction(e79Var);
                if (m88Var.n1) {
                    TL_stories.StoryItem storyItem = l88Var.a;
                    if (storyItem.sent_reaction == null) {
                        if (storyItem.views == null) {
                            storyItem.views = new TL_stories.TL_storyViews();
                        }
                        TL_stories.StoryItem storyItem2 = l88Var.a;
                        TL_stories.StoryViews storyViews = storyItem2.views;
                        storyViews.reactions_count++;
                        h79.b(null, storyItem2.sent_reaction, storyViews);
                        m88Var.i1(true);
                    }
                }
                if (e79Var.g != 0 && (vlVar = m88Var.o0.f) != null) {
                    xl a = xl.a(vlVar, false, true);
                    m88Var.W2 = a;
                    a.f(m88Var);
                }
                m88Var.C1.i0(m88Var.l1, l88Var.a, e79Var);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                int[] iArr2 = new int[2];
                m88Var.getLocationInWindow(iArr2);
                m88Var.g3 = iArr[0] - iArr2[0];
                m88Var.h3 = iArr[1] - iArr2[1];
                m88Var.i3 = view.getMeasuredHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                m88Var.f3 = 0.0f;
                m88Var.invalidate();
                w8b w8bVar3 = m88Var.o0;
                w8bVar3.setAllowDrawReaction(false);
                ImageReceiver imageReceiver2 = w8bVar3.e;
                if (e79Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) ot6.d0(pdc.t0).r.get(e79Var.f)) != null) {
                    imageReceiver2.d0(io5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                    imageReceiver2.M(0);
                }
                ofFloat.addUpdateListener(new mk(r78Var, ofFloat, zArr3, (byte) 4));
                ofFloat.addListener(new i8(r78Var, zArr3, w8bVar3, (byte) 10));
                ofFloat.setDuration(220L);
                ofFloat.start();
                m88Var.W0(false);
                return;
        }
    }

    public /* synthetic */ oe7(Object obj, Object obj2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = arrayList;
    }
}
