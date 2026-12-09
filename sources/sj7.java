// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.SparseArray;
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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class sj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sj7(Object obj, Object obj2, Object obj3, byte b) {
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
        ml7 ml7Var;
        boolean z2;
        ml7 ml7Var2;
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
        ml7 ml7Var3 = (ml7) this.b;
        ArrayList arrayList5 = (ArrayList) this.c;
        Runnable runnable2 = (Runnable) this.d;
        try {
            SparseArray sparseArray2 = new SparseArray();
            int size3 = ml7Var3.I.size();
            for (int i9 = 0; i9 < size3; i9++) {
                di7 di7Var = (di7) ml7Var3.I.get(i9);
                sparseArray2.put(di7Var.a, di7Var);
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
                        int i12 = xi7.w5;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (dialogFilter2.non_contacts) {
                        int i13 = xi7.w5;
                        i |= 2;
                    }
                    if (dialogFilter2.groups) {
                        int i14 = xi7.w5;
                        i |= 4;
                    }
                    if (dialogFilter2.broadcasts) {
                        int i15 = xi7.w5;
                        i |= 8;
                    }
                    if (dialogFilter2.bots) {
                        int i16 = xi7.w5;
                        i |= 16;
                    }
                    if (dialogFilter2.exclude_muted) {
                        int i17 = xi7.w5;
                        i |= 32;
                    }
                    if (dialogFilter2.exclude_read) {
                        int i18 = xi7.w5;
                        i2 = i | 64;
                    } else {
                        i2 = i;
                    }
                    ArrayList arrayList12 = arrayList6;
                    if (dialogFilter2.exclude_archived) {
                        int i19 = xi7.w5;
                        i2 |= 128;
                    }
                    if (dialogFilter2 instanceof TLRPC.TL_dialogFilterChatlist) {
                        int i20 = xi7.w5;
                        i2 = dialogFilter2.has_my_invites ? i2 | 1536 : i2 | 512;
                    }
                    int i21 = i10;
                    di7 di7Var2 = (di7) ml7Var3.J.get(dialogFilter2.id);
                    if (di7Var2 != null) {
                        sparseArray2.remove(dialogFilter2.id);
                        sparseArray = sparseArray2;
                        if (TextUtils.equals(di7Var2.b, dialogFilter2.title.text) && dy6.M(di7Var2.c, dialogFilter2.title.entities)) {
                            z4 = false;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = dialogFilter2.title;
                            di7Var2.b = tL_textWithEntities.text;
                            di7Var2.c = tL_textWithEntities.entities;
                            z4 = true;
                        }
                        boolean z8 = di7Var2.n;
                        boolean z9 = z4;
                        boolean z10 = dialogFilter2.title_noanimate;
                        if (z8 != z10) {
                            di7Var2.n = z10;
                            z9 = true;
                        }
                        int i22 = (dialogFilter2.flags & TLObject.FLAG_27) != 0 ? dialogFilter2.color : -1;
                        if (di7Var2.m != i22) {
                            di7Var2.m = i22;
                            z9 = true;
                        }
                        if (di7Var2.g != i2) {
                            di7Var2.g = i2;
                            z5 = true;
                            z9 = true;
                        } else {
                            z5 = false;
                        }
                        HashSet hashSet2 = new HashSet(di7Var2.h);
                        hashSet2.addAll(di7Var2.i);
                        HashSet hashSet3 = new HashSet();
                        boolean z11 = z5;
                        if (di7Var2.j.size() != 0) {
                            ArrayList arrayList13 = new ArrayList();
                            runnable = runnable2;
                            int size5 = di7Var2.j.size();
                            ml7Var = ml7Var3;
                            int i23 = 0;
                            boolean z12 = false;
                            while (i23 < size5) {
                                int i24 = size5;
                                try {
                                    long keyAt = di7Var2.j.keyAt(i23);
                                    if (gi3.B(keyAt)) {
                                        z12 = true;
                                    }
                                    arrayList13.add(Long.valueOf(keyAt));
                                    i23++;
                                    size5 = i24;
                                } catch (Exception e) {
                                    e = e;
                                    ml7Var3 = ml7Var;
                                    z = true;
                                    ml7Var3.p(e, z);
                                    return;
                                }
                            }
                            if (z12) {
                                linkedHashMap = new LinkedHashMap();
                                arrayList3 = arrayList8;
                                hashMap6 = hashMap8;
                                Collections.sort(arrayList13, new xh4(di7Var2.j, (byte) 1));
                                int size6 = arrayList13.size();
                                int i25 = 0;
                                while (i25 < size6) {
                                    Long l = (Long) arrayList13.get(i25);
                                    if (gi3.B(l.longValue())) {
                                        arrayList4 = arrayList13;
                                        linkedHashMap.put(Integer.valueOf(i25), l);
                                    } else {
                                        arrayList4 = arrayList13;
                                    }
                                    i25++;
                                    arrayList13 = arrayList4;
                                }
                                size = di7Var2.j.size();
                                i5 = 0;
                                while (true) {
                                    longSparseIntArray = di7Var2.j;
                                    if (i5 < size) {
                                        break;
                                    }
                                    long keyAt2 = longSparseIntArray.keyAt(i5);
                                    if (!gi3.B(keyAt2)) {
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
                                    int size7 = di7Var2.j.size();
                                    if (linkedHashMap != null) {
                                        while (true) {
                                            Long l2 = (Long) linkedHashMap.remove(Integer.valueOf(size7));
                                            if (l2 == null) {
                                                break;
                                            }
                                            di7Var2.j.put(l2.longValue(), size7);
                                            size7++;
                                            linkedHashMap = linkedHashMap;
                                            hashSet = hashSet;
                                        }
                                    }
                                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                                    HashSet hashSet4 = hashSet;
                                    di7Var2.j.put(valueOf2.longValue(), size7);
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
                                        di7Var2.j.put(((Long) ((Map.Entry) it.next()).getValue()).longValue(), di7Var2.j.size());
                                    }
                                }
                                z6 = z11;
                                z7 = z9;
                                i7 = 0;
                                while (i7 < 2) {
                                    ArrayList O1 = ml7.O1(i7 == 0 ? dialogFilter2.include_peers : dialogFilter2.exclude_peers);
                                    ArrayList arrayList14 = i7 == 0 ? di7Var2.h : di7Var2.i;
                                    if (i7 == 0) {
                                        ArrayList O12 = ml7.O1(dialogFilter2.pinned_peers);
                                        i8 = i7;
                                        for (int i28 = 0; i28 < O12.size(); i28++) {
                                            O1.remove(O12.get(i28));
                                        }
                                        O1.addAll(0, O12);
                                    } else {
                                        i8 = i7;
                                    }
                                    int size8 = O1.size();
                                    boolean z13 = O1.size() != arrayList14.size();
                                    if (!z13) {
                                        int i29 = 0;
                                        while (true) {
                                            if (i29 >= size8) {
                                                break;
                                            }
                                            int i30 = size8;
                                            if (!arrayList14.contains(O1.get(i29))) {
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
                                            di7Var2.h = O1;
                                        } else {
                                            di7Var2.i = O1;
                                        }
                                        z6 = true;
                                        z7 = true;
                                    }
                                    i7 = i8 + 1;
                                }
                                if (!hashSet3.isEmpty()) {
                                    hashMap10.put(Integer.valueOf(di7Var2.a), hashSet3);
                                    z7 = true;
                                }
                                if (z7) {
                                    arrayList10.add(di7Var2);
                                }
                                if (z6) {
                                    hashSet = hashSet5;
                                } else {
                                    hashSet = hashSet5;
                                    hashSet.add(Integer.valueOf(di7Var2.a));
                                }
                                hashMap = hashMap7;
                                hashMap2 = hashMap10;
                                arrayList = arrayList3;
                                hashMap3 = hashMap6;
                            }
                        } else {
                            ml7Var = ml7Var3;
                            runnable = runnable2;
                        }
                        arrayList3 = arrayList8;
                        hashMap6 = hashMap8;
                        linkedHashMap = null;
                        size = di7Var2.j.size();
                        i5 = 0;
                        while (true) {
                            longSparseIntArray = di7Var2.j;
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
                        ml7Var = ml7Var3;
                        ArrayList arrayList15 = arrayList8;
                        HashMap hashMap11 = hashMap8;
                        sparseArray = sparseArray2;
                        runnable = runnable2;
                        try {
                            di7 di7Var3 = new di7();
                            di7Var3.a = dialogFilter2.id;
                            di7Var3.g = i2;
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = dialogFilter2.title;
                            di7Var3.b = tL_textWithEntities2.text;
                            di7Var3.c = tL_textWithEntities2.entities;
                            di7Var3.n = dialogFilter2.title_noanimate;
                            di7Var3.m = (dialogFilter2.flags & TLObject.FLAG_27) != 0 ? dialogFilter2.color : -1;
                            di7Var3.e = -1;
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
                                        if (!di7Var3.h.contains(valueOf)) {
                                            di7Var3.h.add(valueOf);
                                        }
                                        HashMap hashMap13 = hashMap10;
                                        int i33 = i31;
                                        z3 = true;
                                        try {
                                            di7Var3.j.put(valueOf.longValue(), di7Var3.j.size() + 1);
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
                                            ml7Var3 = ml7Var;
                                            ml7Var3.p(e, z);
                                            return;
                                        }
                                    }
                                }
                                int i34 = i31;
                                HashMap hashMap14 = hashMap7;
                                HashMap hashMap15 = hashMap10;
                                ArrayList<TLRPC.InputPeer> arrayList16 = i34 == 0 ? dialogFilter2.include_peers : dialogFilter2.exclude_peers;
                                ArrayList arrayList17 = i34 == 0 ? di7Var3.h : di7Var3.i;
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
                            arrayList10.add(di7Var3);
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
                    ml7Var3 = ml7Var;
                    hashMap8 = hashMap3;
                    hashMap7 = hashMap;
                    i10 = i21 + 1;
                    arrayList5 = arrayList11;
                } catch (Exception e4) {
                    e = e4;
                    z2 = true;
                    z = z2;
                    ml7Var3.p(e, z);
                    return;
                }
            }
            ml7Var = ml7Var3;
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
                ml7Var2 = ml7Var;
                try {
                    H0 = new TLRPC.TL_messages_dialogs();
                } catch (Exception e5) {
                    e = e5;
                    ml7Var3 = ml7Var2;
                    z = true;
                    ml7Var3.p(e, z);
                    return;
                }
            } else {
                try {
                    ml7Var2 = ml7Var;
                } catch (Exception e6) {
                    e = e6;
                    ml7Var2 = ml7Var;
                    ml7Var3 = ml7Var2;
                    z = z2;
                    ml7Var3.p(e, z);
                    return;
                }
                try {
                    H0 = ml7Var2.H0(arrayList7, arrayList19, new ArrayList(), TextUtils.join(",", arrayList9));
                    int size11 = H0.dialogs.size();
                    for (int i36 = 0; i36 < size11; i36++) {
                        hashMap9.remove(Long.valueOf(H0.dialogs.get(i36).id));
                    }
                } catch (Exception e7) {
                    e = e7;
                    ml7Var3 = ml7Var2;
                    z = z2;
                    ml7Var3.p(e, z);
                    return;
                }
            }
            final TLRPC.TL_messages_dialogs tL_messages_dialogs = H0;
            final ArrayList arrayList20 = new ArrayList();
            if (!arrayList7.isEmpty()) {
                ml7Var2.m0(arrayList7, arrayList20, false);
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
                ml7Var2.R(TextUtils.join(str3, arrayList19), arrayList21);
                int size13 = arrayList21.size();
                for (int i38 = 0; i38 < size13; i38++) {
                    hashMap17.remove(Long.valueOf(((TLRPC.Chat) arrayList21.get(i38)).id));
                }
            }
            if (hashMap16.isEmpty() && hashMap17.isEmpty()) {
                if (hashMap9.isEmpty()) {
                    ml7Var3 = ml7Var2;
                    try {
                        ml7Var3.a1(tL_messages_dialogs, null, arrayList20, arrayList21, arrayList10, sparseArray3, arrayList18, hashMap18, hashSet, runnable3);
                        return;
                    } catch (Exception e8) {
                        e = e8;
                        z = z2;
                        ml7Var3.p(e, z);
                        return;
                    }
                }
            }
            ml7Var3 = ml7Var2;
            final xi7 messagesController = ml7Var3.getMessagesController();
            final TLRPC.TL_messages_dialogs tL_messages_dialogs2 = new TLRPC.TL_messages_dialogs();
            messagesController.getClass();
            Utilities.d.b(new Runnable() { // from class: zg7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:41:0x015f  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    TLRPC.TL_users_getUsers tL_users_getUsers;
                    xi7 xi7Var;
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
                    xi7 xi7Var2;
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
                            xi7Var = xi7.this;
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
                            tL_users_getUsers.id.add(xi7Var.p1((TLRPC.InputPeer) entry.getValue()));
                            if (tL_users_getUsers.id.size() == 100) {
                                break;
                            } else {
                                arrayList30 = arrayList29;
                            }
                        }
                        arrayList30 = arrayList29;
                        xi7Var.O4(tL_users_getUsers, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_users_getUsers != null) {
                        xi7Var.O4(tL_users_getUsers, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    TLRPC.TL_messages_getChats tL_messages_getChats = null;
                    loop2: while (true) {
                        tL_channels_getChannels = null;
                        for (Map.Entry entry2 : hashMap17.entrySet()) {
                            xi7Var2 = xi7Var;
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
                                    xi7Var = xi7Var2;
                                    tL_messages_dialogs4 = tL_messages_dialogs6;
                                    xi7Var.O4(tL_messages_getChats, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                                    tL_messages_getChats = null;
                                } else {
                                    tL_messages_dialogs3 = tL_messages_dialogs5;
                                    xi7Var = xi7Var2;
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
                                    TLRPC.Chat M0 = xi7.s1(njc.t0).M0(Long.valueOf(inputPeer4.channel_id));
                                    if (M0 != null && M0.access_hash == 0 && M0.fromMessageId != 0 && M0.fromMessageDialogId != 0) {
                                        TLRPC.TL_inputChannelFromMessage tL_inputChannelFromMessage = new TLRPC.TL_inputChannelFromMessage();
                                        arrayList28 = arrayList24;
                                        tL_inputChannelFromMessage.channel_id = inputPeer4.channel_id;
                                        tL_inputChannelFromMessage.peer = xi7.s1(njc.t0).j1(M0.fromMessageDialogId);
                                        tL_inputChannelFromMessage.msg_id = M0.fromMessageId;
                                        tL_inputChannel = tL_inputChannelFromMessage;
                                        arrayList31.add(tL_inputChannel);
                                        if (tL_channels_getChannels2.id.size() != 100) {
                                            break;
                                        }
                                        tL_messages_dialogs3 = tL_messages_dialogs5;
                                        xi7Var = xi7Var2;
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
                                xi7Var = xi7Var2;
                                tL_messages_dialogs4 = tL_messages_dialogs6;
                            }
                        }
                        tL_messages_dialogs3 = tL_messages_dialogs5;
                        xi7Var = xi7Var2;
                        tL_messages_dialogs4 = tL_messages_dialogs6;
                        arrayList24 = arrayList28;
                        arrayList22 = arrayList26;
                        arrayList23 = arrayList27;
                        xi7Var.O4(tL_channels_getChannels2, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_messages_getChats != null) {
                        xi7Var.O4(tL_messages_getChats, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    if (tL_channels_getChannels != null) {
                        xi7Var.O4(tL_channels_getChannels, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
                    }
                    xi7 xi7Var3 = xi7Var;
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
                        xi7Var3.O4(tL_messages_getPeerDialogs, arrayList32, tL_messages_dialogs7, tL_messages_dialogs8, arrayList33, arrayList34, arrayList35, sparseArray5, arrayList36, hashMap20, hashSet7, runnable4);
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
                        xi7Var3.O4(tL_messages_getPeerDialogs, arrayList30, tL_messages_dialogs3, tL_messages_dialogs4, arrayList22, arrayList23, arrayList24, sparseArray4, arrayList25, hashMap19, hashSet6, runnable4);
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
    /* JADX WARN: Type inference failed for: r12v10, types: [kh6] */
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
        mx7 mx7Var = (mx7) this.b;
        String str2 = (String) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = mx7Var.n;
        String lowerCase = str2.trim().toLowerCase();
        if (lowerCase.length() == 0) {
            bm.f3(new g47(mx7Var, new ArrayList(), new ArrayList(), new ArrayList()));
            return;
        }
        ?? r5 = 1;
        boolean z = false;
        String S02 = kh6.D0().S0(lowerCase, true, false);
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
            px7 px7Var = (px7) arrayList2.get(i5);
            String[] strArr4 = strArr3;
            if (gi3.B(px7Var.d)) {
                strArr = strArr2;
                TLRPC.EncryptedChat a1 = notificationsCustomSettingsActivity.getMessagesController().a1(Integer.valueOf((int) (px7Var.d & 4294967295L)));
                if (a1 != null) {
                    i = i5;
                    TLRPC.User X1 = notificationsCustomSettingsActivity.getMessagesController().X1(Long.valueOf(a1.user_id));
                    if (X1 != null) {
                        strArr4[z ? 1 : 0] = sx2.m(z ? 1 : 0, X1.first_name, X1.last_name);
                        strArr4[r5 == true ? 1 : 0] = bkc.p(X1);
                    }
                } else {
                    i = i5;
                }
            } else {
                strArr = strArr2;
                i = i5;
                if (gi3.D(px7Var.d)) {
                    TLRPC.User X12 = notificationsCustomSettingsActivity.getMessagesController().X1(Long.valueOf(px7Var.d));
                    if (X12 != null && !X12.deleted) {
                        strArr4[z ? 1 : 0] = sx2.m(z ? 1 : 0, X12.first_name, X12.last_name);
                        strArr4[r5 == true ? 1 : 0] = bkc.p(X12);
                        chat = X12;
                        obj = chat;
                        String str3 = strArr4[z ? 1 : 0];
                        strArr4[z ? 1 : 0] = str3.toLowerCase();
                        S0 = kh6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
                            if ((str5 == null || !(str5.startsWith(str4) || op9.t(" ", str4, strArr4[r19]))) && (S0 == null || !(S0.startsWith(str4) || op9.t(" ", str4, S0)))) {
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
                                arrayList4.add(px7Var);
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
                    TLRPC.Chat M0 = notificationsCustomSettingsActivity.getMessagesController().M0(Long.valueOf(-px7Var.d));
                    if (M0 != null) {
                        if (!M0.left && !M0.kicked && M0.migrated_to == null) {
                            strArr4[z ? 1 : 0] = M0.title;
                            strArr4[r5 == true ? 1 : 0] = we2.K(M0, z);
                            chat = M0;
                            obj = chat;
                            String str32 = strArr4[z ? 1 : 0];
                            strArr4[z ? 1 : 0] = str32.toLowerCase();
                            S0 = kh6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
            S0 = kh6.D0().S0(strArr4[z ? 1 : 0], r5, z);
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
        bm.f3(new g47(mx7Var, arrayList4, arrayList5, arrayList3));
    }

    private final void c() {
        w88 w88Var = (w88) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        w88Var.A1();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                w88Var.P1(kh6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                w88Var.P1(kh6.M0(R.string.AppName, null), kh6.a0("FloodWaitTime", null, 2131750639, intValue < 60 ? kh6.G(intValue, "Seconds", new Object[0]) : kh6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w88Var.getParentActivity());
        String a0 = kh6.a0("RestoreEmailSent", null, 2131745743, tL_auth_passwordRecovery.email_pattern);
        de deVar = alertDialog$Builder.a;
        deVar.U = a0;
        deVar.S = kh6.M0(2131745741, null);
        alertDialog$Builder.j(kh6.M0(2131747497, null), new ns6(w88Var, tL_auth_passwordRecovery, (byte) 15));
        Dialog showDialog = w88Var.showDialog(deVar);
        if (showDialog != null) {
            showDialog.setCanceledOnTouchOutside(false);
            showDialog.setCancelable(false);
        }
    }

    private final void d() {
        int i;
        m88 m88Var = (m88) this.b;
        byte[] bArr = (byte[]) this.c;
        String str = (String) this.d;
        SecureRandom secureRandom = Utilities.b;
        w88 w88Var = m88Var.e;
        secureRandom.setSeed(w88Var.K.secure_random);
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        TL_account.Password password = w88Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = b0a.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        byte[] j1 = w88.j1();
        w88Var.d1 = j1;
        w88Var.c1 = Utilities.g(Utilities.o(32L, j1));
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = w88Var.K.new_secure_algo;
        byte b = 0;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] m = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
            w88Var.f1 = m;
            byte[] bArr2 = new byte[32];
            System.arraycopy(m, 0, bArr2, 0, 32);
            byte[] bArr3 = new byte[16];
            System.arraycopy(w88Var.f1, 32, bArr3, 0, 16);
            byte[] bArr4 = w88Var.d1;
            Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
            updatepasswordsettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
            TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
            tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
            tL_secureSecretSettings.secure_secret = w88Var.d1;
            tL_secureSecretSettings.secure_secret_id = w88Var.c1;
            passwordinputsettings.flags |= 4;
        }
        i = ((e) w88Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(updatepasswordsettings, new j88(m88Var, b));
    }

    private final void e() {
        int i;
        int i2;
        int i3;
        s88 s88Var = (s88) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
        int i4 = s88Var.M;
        w88 w88Var = s88Var.R;
        w88Var.A1();
        s88Var.K = false;
        if (tL_error == null) {
            s88Var.r();
            s88Var.q();
            w88Var.C1.c(w88Var.F, (String) w88Var.t1.get("phone"), null, null, null, null, null, null, null, null, new n78(w88Var, (byte) 6), null);
            return;
        }
        s88Var.L = tL_error.text;
        if ((i4 == 3 && ((i3 = s88Var.N) == 4 || i3 == 2)) || ((i4 == 2 && ((i = s88Var.N) == 4 || i == 3)) || (i4 == 4 && s88Var.N == 2))) {
            s88Var.p();
        }
        if (i4 == 2) {
            bm.B3(true);
            dv7.e().a(s88Var, dv7.l4);
        } else if (i4 == 3) {
            bm.A3(true);
            dv7.e().a(s88Var, dv7.m4);
        }
        s88Var.J = true;
        if (i4 != 3) {
            i2 = ((e) w88Var).currentAccount;
            dk.c0(i2, tL_error, w88Var, verifyphone, new Object[0]);
        }
        w88Var.Q1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                s88Var.c(true);
                w88Var.N1(null, 0, true);
                return;
            }
            return;
        }
        int i5 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = s88Var.d;
            if (i5 >= editTextBoldCursorArr.length) {
                editTextBoldCursorArr[0].requestFocus();
                return;
            } else {
                editTextBoldCursorArr[i5].setText("");
                i5++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:319:0x0721, code lost:
    
        if (r8 != 0) goto L270;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:215:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:330:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x077d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Throwable th;
        Exception e;
        wn6 wn6Var;
        int currentTime;
        int i;
        SQLitePreparedStatement executeFast;
        NativeByteBuffer nativeByteBuffer;
        SQLitePreparedStatement sQLitePreparedStatement;
        NativeByteBuffer nativeByteBuffer2;
        int i2;
        SQLiteCursor sQLiteCursor;
        NativeByteBuffer byteBufferValue;
        TL_ephemeral.EphemeralMessage W;
        int i3;
        TLRPC.TL_availableReaction tL_availableReaction;
        boolean[] zArr;
        boolean z;
        ImageReceiver imageReceiver;
        TLRPC.TL_availableReaction tL_availableReaction2;
        qm qmVar;
        SQLiteCursor sQLiteCursor2 = null;
        r6 = null;
        TLRPC.User user = null;
        SQLiteCursor sQLiteCursor3 = null;
        r6 = null;
        r6 = null;
        NativeByteBuffer nativeByteBuffer3 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        NativeByteBuffer nativeByteBuffer4 = null;
        r6 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        sQLiteCursor2 = null;
        switch (this.a) {
            case 0:
                ml7 ml7Var = (ml7) this.b;
                wn6 wn6Var2 = (wn6) this.c;
                wn6 wn6Var3 = (wn6) this.d;
                if (wn6Var2 != null) {
                    try {
                        try {
                            int m = wn6Var2.m();
                            for (int i4 = 0; i4 < m; i4++) {
                                SQLiteDatabase sQLiteDatabase = ml7Var.b;
                                Locale locale = Locale.US;
                                sQLiteDatabase.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) wn6Var2.n(i4)) + ") AND uid = " + wn6Var2.j(i4) + " AND media = 0").stepThis().dispose();
                            }
                        } catch (Exception e2) {
                            e = e2;
                            ml7Var.p(e, true);
                            if (sQLiteCursor2 == null) {
                                sQLiteCursor2.dispose();
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                        }
                        throw th;
                    }
                }
                if (wn6Var3 != null) {
                    int m2 = wn6Var3.m();
                    for (int i5 = 0; i5 < m2; i5++) {
                        SQLiteDatabase sQLiteDatabase2 = ml7Var.b;
                        Locale locale2 = Locale.US;
                        sQLiteDatabase2.executeFast("DELETE FROM enc_tasks_v4 WHERE mid IN(" + TextUtils.join(",", (Iterable) wn6Var3.n(i5)) + ") AND uid = " + wn6Var3.j(i5) + " AND media = 1").stepThis().dispose();
                    }
                }
                SQLiteCursor queryFinalized = ml7Var.b.queryFinalized("SELECT mid, date, media, uid FROM enc_tasks_v4 WHERE date = (SELECT min(date) FROM enc_tasks_v4)", new Object[0]);
                int i6 = 0;
                wn6 wn6Var4 = null;
                wn6 wn6Var5 = null;
                while (queryFinalized.next()) {
                    try {
                        int intValue = queryFinalized.intValue(0);
                        i6 = queryFinalized.intValue(1);
                        int intValue2 = queryFinalized.intValue(2);
                        long longValue = queryFinalized.longValue(3);
                        if (intValue2 == -1) {
                            if (intValue > 0) {
                                if (wn6Var5 == null) {
                                    wn6Var5 = new wn6();
                                }
                                wn6Var = wn6Var5;
                            }
                            if (wn6Var4 == null) {
                                wn6Var4 = new wn6();
                            }
                            wn6Var = wn6Var5;
                            wn6Var5 = wn6Var4;
                        }
                        ArrayList arrayList = (ArrayList) wn6Var5.f(longValue);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            wn6Var5.k(longValue, arrayList);
                        }
                        arrayList.add(Integer.valueOf(intValue));
                        wn6Var5 = wn6Var;
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor2 = queryFinalized;
                        ml7Var.p(e, true);
                        if (sQLiteCursor2 == null) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor2 = queryFinalized;
                        if (sQLiteCursor2 != null) {
                        }
                        throw th;
                    }
                }
                queryFinalized.dispose();
                xi7 messagesController = ml7Var.getMessagesController();
                messagesController.getClass();
                Utilities.d.b(new r96((Object) messagesController, (Object) wn6Var4, (Object) wn6Var5, i6, (byte) 10));
                return;
            case 1:
                ml7 ml7Var2 = (ml7) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    if (str.length() != 0) {
                        SQLiteDatabase sQLiteDatabase3 = ml7Var2.b;
                        Locale locale3 = Locale.US;
                        sQLiteDatabase3.executeFast("UPDATE user_phones_v7 SET deleted = 0 WHERE sphone IN(" + str + ")").stepThis().dispose();
                    }
                    if (str2.length() != 0) {
                        SQLiteDatabase sQLiteDatabase4 = ml7Var2.b;
                        Locale locale4 = Locale.US;
                        sQLiteDatabase4.executeFast("UPDATE user_phones_v7 SET deleted = 1 WHERE sphone IN(" + str2 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    ml7Var2.p(e4, true);
                    return;
                }
            case 2:
                ml7 ml7Var3 = (ml7) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str3 = (String) this.d;
                try {
                    try {
                        currentTime = ml7Var3.getConnectionsManager().getCurrentTime();
                    } catch (Exception e5) {
                        e = e5;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                try {
                    if (!(tLObject instanceof TLRPC.TL_messages_botCallbackAnswer)) {
                        if (tLObject instanceof TLRPC.TL_messages_botResults) {
                            i = ((TLRPC.TL_messages_botResults) tLObject).cache_time;
                        }
                        executeFast = ml7Var3.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
                        NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(tLObject.getObjectSize());
                        tLObject.serializeToStream(nativeByteBuffer5);
                        executeFast.bindString(1, str3);
                        executeFast.bindInteger(2, currentTime);
                        executeFast.bindByteBuffer(3, nativeByteBuffer5);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer5.reuse();
                        return;
                    }
                    i = ((TLRPC.TL_messages_botCallbackAnswer) tLObject).cache_time;
                    NativeByteBuffer nativeByteBuffer52 = new NativeByteBuffer(tLObject.getObjectSize());
                    tLObject.serializeToStream(nativeByteBuffer52);
                    executeFast.bindString(1, str3);
                    executeFast.bindInteger(2, currentTime);
                    executeFast.bindByteBuffer(3, nativeByteBuffer52);
                    executeFast.step();
                    executeFast.dispose();
                    nativeByteBuffer52.reuse();
                    return;
                } catch (Exception e6) {
                    e = e6;
                    sQLitePreparedStatement2 = executeFast;
                    ml7Var3.p(e, true);
                    if (sQLitePreparedStatement2 != null) {
                        sQLitePreparedStatement2.dispose();
                        return;
                    }
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement2 = executeFast;
                    if (sQLitePreparedStatement2 != null) {
                        sQLitePreparedStatement2.dispose();
                    }
                    throw th;
                }
                currentTime += i;
                executeFast = ml7Var3.b.executeFast("REPLACE INTO botcache VALUES(?, ?, ?)");
            case 3:
                ml7 ml7Var4 = (ml7) this.b;
                TL_feed.FeedPosition feedPosition = (TL_feed.FeedPosition) this.c;
                TL_feed.FeedPosition feedPosition2 = (TL_feed.FeedPosition) this.d;
                try {
                    sQLitePreparedStatement = ml7Var4.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
                    try {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, 1);
                        if (feedPosition == null || feedPosition.peer == null) {
                            sQLitePreparedStatement.bindNull(2);
                            nativeByteBuffer2 = null;
                        } else {
                            nativeByteBuffer2 = new NativeByteBuffer(feedPosition.getObjectSize());
                            try {
                                feedPosition.serializeToStream(nativeByteBuffer2);
                                sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer2);
                            } catch (Exception e7) {
                                e = e7;
                                nativeByteBuffer = nativeByteBuffer3;
                                nativeByteBuffer4 = nativeByteBuffer2;
                                try {
                                    ml7Var4.p(e, true);
                                    if (nativeByteBuffer4 != null) {
                                    }
                                    if (nativeByteBuffer != null) {
                                    }
                                    if (sQLitePreparedStatement == null) {
                                    }
                                    sQLitePreparedStatement.dispose();
                                    return;
                                } catch (Throwable th6) {
                                    th = th6;
                                    if (nativeByteBuffer4 != null) {
                                        nativeByteBuffer4.reuse();
                                    }
                                    if (nativeByteBuffer != null) {
                                        nativeByteBuffer.reuse();
                                    }
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                nativeByteBuffer = nativeByteBuffer3;
                                nativeByteBuffer4 = nativeByteBuffer2;
                                if (nativeByteBuffer4 != null) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                throw th;
                            }
                        }
                        if (feedPosition2 == null || feedPosition2.peer == null) {
                            sQLitePreparedStatement.bindNull(3);
                        } else {
                            nativeByteBuffer = new NativeByteBuffer(feedPosition2.getObjectSize());
                            try {
                                feedPosition2.serializeToStream(nativeByteBuffer);
                                sQLitePreparedStatement.bindByteBuffer(3, nativeByteBuffer);
                                nativeByteBuffer3 = nativeByteBuffer;
                            } catch (Exception e8) {
                                e = e8;
                                nativeByteBuffer4 = nativeByteBuffer2;
                                ml7Var4.p(e, true);
                                if (nativeByteBuffer4 != null) {
                                    nativeByteBuffer4.reuse();
                                }
                                if (nativeByteBuffer != null) {
                                    nativeByteBuffer.reuse();
                                }
                                if (sQLitePreparedStatement == null) {
                                    return;
                                }
                                sQLitePreparedStatement.dispose();
                                return;
                            } catch (Throwable th8) {
                                th = th8;
                                nativeByteBuffer4 = nativeByteBuffer2;
                                if (nativeByteBuffer4 != null) {
                                }
                                if (nativeByteBuffer != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                throw th;
                            }
                        }
                        sQLitePreparedStatement.bindLong(4, System.currentTimeMillis());
                        sQLitePreparedStatement.step();
                        if (nativeByteBuffer2 != null) {
                            nativeByteBuffer2.reuse();
                        }
                        if (nativeByteBuffer3 != null) {
                            nativeByteBuffer3.reuse();
                        }
                    } catch (Exception e9) {
                        e = e9;
                        nativeByteBuffer = null;
                    } catch (Throwable th9) {
                        th = th9;
                        nativeByteBuffer = null;
                    }
                } catch (Exception e10) {
                    e = e10;
                    nativeByteBuffer = null;
                    sQLitePreparedStatement = null;
                } catch (Throwable th10) {
                    th = th10;
                    nativeByteBuffer = null;
                    sQLitePreparedStatement = null;
                }
                sQLitePreparedStatement.dispose();
                return;
            case 4:
                ((ml7) this.b).getNotificationCenter().k(52, Long.valueOf(pa7.B0(((pa7) this.c).k)), (ArrayList) this.d);
                return;
            case 5:
                ml7 ml7Var5 = (ml7) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                bq1 bq1Var = (bq1) this.d;
                long e11 = ml7Var5.getUserConfig().e();
                int size = arrayList2.size();
                while (i2 < size) {
                    int i7 = i2 + 1;
                    pa7 pa7Var = (pa7) arrayList2.get(i2);
                    if (!pa7Var.r1 && !pa7.b4(pa7Var.k)) {
                        try {
                            sQLiteCursor = ml7Var5.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = ? AND mid = ?", Long.valueOf(pa7.B0(pa7Var.k)), Integer.valueOf(pa7Var.f1()));
                            try {
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        TLdeserialize.readAttachPath(byteBufferValue, e11);
                                        byteBufferValue.reuse();
                                        pa7Var.k.attachPath = TLdeserialize.attachPath;
                                        pa7Var.K(true);
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    sQLiteCursor3 = sQLiteCursor;
                                    if (sQLiteCursor3 != null) {
                                        sQLiteCursor3.dispose();
                                    }
                                    throw th;
                                }
                            } catch (Exception e12) {
                                e = e12;
                                mf4.g(e, true);
                                i2 = sQLiteCursor == null ? i7 : 0;
                                sQLiteCursor.dispose();
                            }
                        } catch (Exception e13) {
                            e = e13;
                            sQLiteCursor = null;
                        } catch (Throwable th12) {
                            th = th12;
                        }
                        sQLiteCursor.dispose();
                    }
                }
                bm.f3(bq1Var);
                return;
            case 6:
                a();
                return;
            case 7:
                ml7 ml7Var6 = (ml7) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                md7 md7Var = (md7) this.d;
                ml7Var6.getClass();
                int size2 = arrayList3.size();
                int i8 = 0;
                while (i8 < size2) {
                    Object obj = arrayList3.get(i8);
                    i8++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage = (TL_ephemeral.EphemeralMessage) obj;
                    if (ephemeralMessage.top_msg_id == 0 && (W = ml7Var6.W(ephemeralMessage.id, gi3.n(ephemeralMessage.peer_id))) != null && (i3 = W.top_msg_id) != 0) {
                        ephemeralMessage.top_msg_id = i3;
                        TLRPC.MessageReplyHeader messageReplyHeader = ephemeralMessage.reply_to;
                        if (messageReplyHeader != null) {
                            messageReplyHeader.forum_topic = true;
                        }
                        ephemeralMessage.flags |= 2;
                    }
                }
                ml7Var6.i1(arrayList3, true);
                md7Var.run();
                return;
            case 8:
                bm.f3(new sk7((u75) this.d, ml7.a0(((sr7) this.b).a).i0(((TLRPC.TL_contact) this.c).user_id), (byte) 8));
                return;
            case 9:
                sr7 sr7Var = (sr7) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                u75 u75Var = (u75) this.d;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    xi7.s1(sr7Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    xi7.s1(sr7Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    long n = gi3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user = xi7.s1(sr7Var.a).X1(Long.valueOf(n));
                    }
                }
                u75Var.a(user);
                return;
            case 10:
                ((zs7) this.b).k1((TLObject) this.c, (TL_feed.TL_feed_setInterestCategories) this.d);
                return;
            case 11:
                ft7 ft7Var = (ft7) this.b;
                e eVar = (e) this.c;
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) this.d;
                if (ft7Var.isFinishing()) {
                    return;
                }
                ft7Var.finishFragment();
                if (eVar == null || spannableStringBuilder == null) {
                    return;
                }
                bm.g3(new sk7(eVar, spannableStringBuilder, (byte) 12), 60L);
                return;
            case 12:
                nt7 nt7Var = (nt7) this.b;
                j2a j2aVar = (j2a) this.c;
                TLRPC.User user2 = (TLRPC.User) this.d;
                j2aVar.dismiss();
                nt7Var.a.presentFragment(ProfileActivity.a3(user2.id));
                return;
            case 13:
                nt7 nt7Var2 = (nt7) this.b;
                wz5 wz5Var = (wz5) this.c;
                String str4 = (String) this.d;
                wz5Var.v();
                zs7 zs7Var = nt7Var2.a;
                sr7 sr7Var2 = new sr7(zs7Var, zs7Var.getParentActivity());
                sr7Var2.C0(str4, false);
                sr7Var2.show();
                return;
            case 14:
                nt7 nt7Var3 = (nt7) this.b;
                String str5 = (String) this.c;
                sx2 sx2Var = (sx2) this.d;
                zs7 zs7Var2 = nt7Var3.a;
                if (zs7Var2.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str5, null));
                        intent.putExtra("sms_body", sx2Var.s(1));
                        zs7Var2.getParentActivity().startActivityForResult(intent, 500);
                        return;
                    } catch (Exception e14) {
                        mf4.g(e14, true);
                        return;
                    }
                }
                return;
            case 15:
                ((nt7) this.b).c((pa7) this.c, (CharacterStyle) this.d);
                return;
            case 16:
                bm.f3(new sk7((aa5) this.d, ((nt7) this.b).a.getMessagesStorage().i0(((TLRPC.TL_contact) this.c).user_id), (byte) 16));
                return;
            case 17:
                b();
                return;
            case 18:
                ((NotificationsSettingsActivity) this.b).E0((ArrayList) this.c, (hx2) this.d);
                return;
            case 19:
                boolean[] zArr2 = (boolean[]) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                jy7 jy7Var = (jy7) this.d;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                jy7Var.a(0L);
                return;
            case 20:
                boolean[] zArr3 = (boolean[]) this.b;
                u11 u11Var = (u11) this.c;
                de deVar = (de) this.d;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                u11Var.c(false);
                deVar.dismiss();
                return;
            case 21:
                ((n18) this.b).h0((TLObject) this.d, (TLRPC.TL_error) this.c);
                return;
            case 22:
                c();
                return;
            case 23:
                ((kt4) this.b).G(((TLRPC.TL_error) this.c).text, (String) this.d);
                return;
            case 24:
                d();
                return;
            case 25:
                e();
                return;
            case 26:
                p pVar = (p) this.b;
                TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = (TLRPC.TL_payments_validatedRequestedInfo) this.c;
                y38 y38Var = (y38) this.d;
                pVar.getClass();
                pVar.F0 = tL_payments_validatedRequestedInfo;
                y38Var.run();
                pVar.J0(false);
                pVar.N0(true, false);
                return;
            case 27:
                ((p) this.b).m0((TL_account.Password) this.c, (byte[]) this.d);
                return;
            case 28:
                ((p) this.b).u0((TLRPC.TL_error) this.c, (TLRPC.TL_payments_sendPaymentForm) this.d);
                return;
            default:
                nd8 nd8Var = (nd8) this.b;
                bd9 bd9Var = (bd9) this.c;
                View view = (View) this.d;
                ie8 ie8Var = nd8Var.a;
                ie8Var.U2 = true;
                he8 he8Var = ie8Var.o1;
                ImageReceiver imageReceiver2 = ie8Var.L2;
                boolean[] zArr4 = {false};
                veb vebVar = ie8Var.e0;
                vebVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new pl(vebVar, (byte) 2)).setDuration(150L).start();
                int M = bm.M(8.0f);
                veb vebVar2 = new veb(ie8Var.getContext(), ie8Var.X0);
                ie8Var.e0 = vebVar2;
                vebVar2.setPadding(M, M, M, M);
                ie8Var.d0.addView(ie8Var.e0, k1f.e(40, 40, 3));
                qm qmVar2 = ie8Var.O2;
                if (qmVar2 != null) {
                    qmVar2.o(ie8Var);
                    ie8Var.O2 = null;
                }
                sm smVar = ie8Var.M2;
                if (smVar != null) {
                    smVar.d(ie8Var);
                    ie8Var.M2 = null;
                }
                ie8Var.P2 = false;
                if (bd9Var.g != 0) {
                    ie8Var.P2 = true;
                    qm qmVar3 = new qm(2, ie8Var.c2, bd9Var.g);
                    ie8Var.O2 = qmVar3;
                    qmVar3.b(ie8Var);
                } else if (bd9Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) dy6.d0(ie8Var.c2).r.get(bd9Var.f)) != null) {
                    ie8Var.N2.Y(null, null, ws5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document = tL_availableReaction.around_animation;
                    String a = xc9.a();
                    ws5 b = ws5.b(document);
                    zArr = zArr4;
                    imageReceiver2.d0(b, a, null, null, null, 0);
                    if (imageReceiver2.y() != null) {
                        imageReceiver2.y().J(0, false, true);
                    }
                    ie8Var.e0.setReaction(bd9Var);
                    if (ie8Var.d1) {
                        TL_stories.StoryItem storyItem = he8Var.a;
                        if (storyItem.sent_reaction == null) {
                            if (storyItem.views == null) {
                                storyItem.views = new TL_stories.TL_storyViews();
                            }
                            TL_stories.StoryItem storyItem2 = he8Var.a;
                            TL_stories.StoryViews storyViews = storyItem2.views;
                            z = true;
                            storyViews.reactions_count++;
                            ed9.b(null, storyItem2.sent_reaction, storyViews);
                            ie8Var.c1(true);
                            if (bd9Var.g != 0 && (qmVar = ie8Var.e0.f) != null) {
                                sm a2 = sm.a(qmVar, false, z);
                                ie8Var.M2 = a2;
                                a2.f(ie8Var);
                            }
                            ie8Var.s1.i0(ie8Var.b1, he8Var.a, bd9Var);
                            int[] iArr = new int[2];
                            view.getLocationInWindow(iArr);
                            int[] iArr2 = new int[2];
                            ie8Var.getLocationInWindow(iArr2);
                            ie8Var.W2 = iArr[0] - iArr2[0];
                            ie8Var.X2 = iArr[1] - iArr2[1];
                            ie8Var.Y2 = view.getMeasuredHeight();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ie8Var.V2 = 0.0f;
                            ie8Var.invalidate();
                            veb vebVar3 = ie8Var.e0;
                            vebVar3.setAllowDrawReaction(false);
                            imageReceiver = vebVar3.e;
                            if (bd9Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) dy6.d0(njc.t0).r.get(bd9Var.f)) != null) {
                                imageReceiver.d0(ws5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                                imageReceiver.M(0);
                            }
                            ofFloat.addUpdateListener(new hl(nd8Var, ofFloat, zArr, (byte) 4));
                            ofFloat.addListener(new k8(nd8Var, zArr, vebVar3, (byte) 10));
                            ofFloat.setDuration(220L);
                            ofFloat.start();
                            ie8Var.Q0(false);
                            return;
                        }
                    }
                    z = true;
                    if (bd9Var.g != 0) {
                        sm a22 = sm.a(qmVar, false, z);
                        ie8Var.M2 = a22;
                        a22.f(ie8Var);
                    }
                    ie8Var.s1.i0(ie8Var.b1, he8Var.a, bd9Var);
                    int[] iArr3 = new int[2];
                    view.getLocationInWindow(iArr3);
                    int[] iArr22 = new int[2];
                    ie8Var.getLocationInWindow(iArr22);
                    ie8Var.W2 = iArr3[0] - iArr22[0];
                    ie8Var.X2 = iArr3[1] - iArr22[1];
                    ie8Var.Y2 = view.getMeasuredHeight();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ie8Var.V2 = 0.0f;
                    ie8Var.invalidate();
                    veb vebVar32 = ie8Var.e0;
                    vebVar32.setAllowDrawReaction(false);
                    imageReceiver = vebVar32.e;
                    if (bd9Var.g == 0) {
                        imageReceiver.d0(ws5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                        imageReceiver.M(0);
                    }
                    ofFloat2.addUpdateListener(new hl(nd8Var, ofFloat2, zArr, (byte) 4));
                    ofFloat2.addListener(new k8(nd8Var, zArr, vebVar32, (byte) 10));
                    ofFloat2.setDuration(220L);
                    ofFloat2.start();
                    ie8Var.Q0(false);
                    return;
                }
                zArr = zArr4;
                ie8Var.e0.setReaction(bd9Var);
                if (ie8Var.d1) {
                }
                z = true;
                if (bd9Var.g != 0) {
                }
                ie8Var.s1.i0(ie8Var.b1, he8Var.a, bd9Var);
                int[] iArr32 = new int[2];
                view.getLocationInWindow(iArr32);
                int[] iArr222 = new int[2];
                ie8Var.getLocationInWindow(iArr222);
                ie8Var.W2 = iArr32[0] - iArr222[0];
                ie8Var.X2 = iArr32[1] - iArr222[1];
                ie8Var.Y2 = view.getMeasuredHeight();
                ValueAnimator ofFloat22 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ie8Var.V2 = 0.0f;
                ie8Var.invalidate();
                veb vebVar322 = ie8Var.e0;
                vebVar322.setAllowDrawReaction(false);
                imageReceiver = vebVar322.e;
                if (bd9Var.g == 0) {
                }
                ofFloat22.addUpdateListener(new hl(nd8Var, ofFloat22, zArr, (byte) 4));
                ofFloat22.addListener(new k8(nd8Var, zArr, vebVar322, (byte) 10));
                ofFloat22.setDuration(220L);
                ofFloat22.start();
                ie8Var.Q0(false);
                return;
        }
    }
}
