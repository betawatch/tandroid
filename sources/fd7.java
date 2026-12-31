// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.Toast;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImportingService;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class fd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fd7(j0b j0bVar, TLObject tLObject, gg7 gg7Var, jxb jxbVar, long j) {
        this.a = (byte) 20;
        this.e = j0bVar;
        this.c = tLObject;
        this.d = gg7Var;
        this.f = jxbVar;
        this.b = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0196 A[LOOP:4: B:85:0x0190->B:87:0x0196, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i;
        int i2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i3;
        int i4;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i5;
        TLRPC.TL_textWithEntities tL_textWithEntities4;
        TLRPC.TL_textWithEntities tL_textWithEntities5;
        ecf ecfVar = (ecf) this.d;
        zbf zbfVar = (zbf) this.e;
        TLObject tLObject = (TLObject) this.c;
        jxb jxbVar = (jxb) this.f;
        long j = this.b;
        synchronized (ecfVar) {
            arrayList = zbfVar.b;
            arrayList2 = zbfVar.d;
            arrayList3 = zbfVar.c;
        }
        if (tLObject instanceof qpd) {
            ArrayList<TLRPC.TL_textWithEntities> arrayList4 = ((qpd) tLObject).result;
            ArrayList arrayList5 = new ArrayList();
            int size = arrayList3.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList3.get(i7);
                int i8 = i7 + 1;
                Pair pair = (Pair) obj;
                ccf ccfVar = (ccf) pair.first;
                ccf ccfVar2 = (ccf) pair.second;
                ccf ccfVar3 = new ccf();
                if (ccfVar2 != null && (tL_textWithEntities5 = ccfVar2.a) != null) {
                    ccfVar3.a = tL_textWithEntities5;
                } else if (ccfVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    ccfVar3.a = paf.L0(ccfVar.a, tL_textWithEntities);
                }
                if (ccfVar.b.size() != (ccfVar2 == null ? 0 : ccfVar2.b.size())) {
                    ArrayList arrayList6 = ccfVar.b;
                    int size2 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj2 = arrayList6.get(i9);
                        i9++;
                        int i10 = size;
                        toc tocVar = (toc) obj2;
                        int i11 = i8;
                        if (i6 >= arrayList4.size()) {
                            tL_textWithEntities4 = new TLRPC.TL_textWithEntities();
                            i5 = i6;
                        } else {
                            i5 = i6 + 1;
                            tL_textWithEntities4 = arrayList4.get(i6);
                        }
                        xoc xocVar = new xoc();
                        xocVar.text = tL_textWithEntities4;
                        xocVar.option = tocVar.option;
                        ccfVar3.b.add(xocVar);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (ccfVar2 != null) {
                        ccfVar3.b = ccfVar2.b;
                    }
                }
                if (ccfVar2 != null && (tL_textWithEntities3 = ccfVar2.c) != null) {
                    ccfVar3.c = tL_textWithEntities3;
                } else if (ccfVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    ccfVar3.c = paf.L0(ccfVar.c, tL_textWithEntities2);
                }
                arrayList5.add(ccfVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((tjf) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (ccf) arrayList5.get(i13), zbfVar.e);
            }
        } else {
            if (jxbVar != null) {
                if ("TO_LANG_INVALID".equals(jxbVar.text)) {
                    ecfVar.U(j, false);
                    ws7.e().k(ws7.Y4, 1, rf6.M0(2131743359, null));
                } else if ("QUOTA_EXCEEDED".equals(jxbVar.text)) {
                    i = 0;
                    ws7.e().k(ws7.Y4, 1, rf6.M0(2131743360, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((tjf) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, zbfVar.e);
                    }
                    synchronized (ecfVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            ecfVar.H.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (ecfVar) {
            }
        }
        i = 0;
        synchronized (ecfVar) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:198|(6:199|200|201|202|(1:(2:288|289)(3:204|(3:285|286|287)(5:206|207|(1:209)|210|(4:215|216|217|(4:218|219|220|(4:222|223|224|226)(2:276|277)))(2:212|213))|214))|278)|(3:279|280|281)|242|243) */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03cd, code lost:
    
        if (r2.collection_id.contains(java.lang.Integer.valueOf(r11.collection_id)) != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x05a8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x05a9, code lost:
    
        qe4.g(r0, r5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0a24  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        byte b;
        c0b c0bVar;
        int i;
        fwc fwcVar;
        TLRPC.Document b2;
        ArrayList arrayList;
        int i2;
        String str;
        boolean z2;
        ZipInputStream zipInputStream;
        String str2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i3 = 3;
        String str3 = null;
        byte b3 = 1;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                gg7 gg7Var = (gg7) this.d;
                g8d g8dVar = (g8d) this.e;
                yjf yjfVar = (yjf) this.c;
                lnd lndVar = (lnd) this.f;
                long j = this.b;
                gg7Var.o4(g8dVar.users, false);
                gg7Var.h4(g8dVar.chats, false);
                if (yjfVar != null) {
                    yjfVar.a(lndVar);
                    return;
                } else {
                    sk.f(gg7Var.currentAccount, gg7Var.O0(Long.valueOf(j)), lndVar);
                    return;
                }
            case 1:
                qu0 qu0Var = (qu0) this.d;
                bf bfVar = (bf) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                yjf yjfVar2 = (yjf) this.c;
                bfVar.dismiss();
                if (tLObject instanceof cqd) {
                    cqd cqdVar = (cqd) tLObject;
                    gg7.w1(qu0Var.a).o4(cqdVar.users, false);
                    for (int i4 = 0; i4 < cqdVar.connected_bots.size(); i4++) {
                        if (cqdVar.connected_bots.get(i4).bot_id == j2 && !cqdVar.connected_bots.get(i4).revoked) {
                            yjfVar2.a(cqdVar.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                yjfVar2.a(null);
                return;
            case 2:
                ig2 ig2Var = (ig2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                ce2 ce2Var = new ce2(j3, ig2Var.Q, null, ig2Var.H, tL_chatBannedRights, str4, 1, true, false, null);
                ce2Var.b1 = new uf2(ig2Var, tLObject2);
                ig2Var.presentFragment(ce2Var);
                return;
            case 3:
                ig2 ig2Var2 = (ig2) this.d;
                long j4 = this.b;
                jqb jqbVar = (jqb) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                ce2 ce2Var2 = new ce2(j4, ig2Var2.Q, jqbVar, null, null, str5, 0, true, false, null);
                ce2Var2.b1 = new vf2(ig2Var2, tLObject3);
                ig2Var2.presentFragment(ce2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (jxb) this.c, (Runnable) this.f);
                return;
            case 5:
                am3 am3Var = (am3) this.d;
                wi7 wi7Var = (wi7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = wi7Var.b;
                try {
                    sQLiteDatabase.executeFast("DELETE FROM popular_bots").stepThis().dispose();
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO popular_bots VALUES(?, ?, ?, ?)");
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        try {
                            executeFast.requery();
                            executeFast.bindLong(1, ((Long) arrayList4.get(i5)).longValue());
                            executeFast.bindLong(2, j5);
                            executeFast.bindString(3, str6);
                            executeFast.bindInteger(4, i5);
                            executeFast.step();
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            z = true;
                            try {
                                qe4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                pm.h3(new zl3(am3Var, b));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLitePreparedStatement = executeFast;
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    if (executeFast != null) {
                        executeFast.dispose();
                    }
                    b = 1;
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                    sQLitePreparedStatement = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLitePreparedStatement = null;
                }
                pm.h3(new zl3(am3Var, b));
                return;
            case 6:
                am3 am3Var2 = (am3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                zl3 zl3Var = (zl3) this.f;
                gg7.w1(am3Var2.a).o4(arrayList5, true);
                am3Var2.h.addAll(arrayList5);
                am3Var2.f = j6;
                am3Var2.g = str7;
                am3Var2.e = TextUtils.isEmpty(str7);
                am3Var2.d = true;
                zl3Var.run();
                return;
            case 7:
                d25 d25Var = (d25) this.d;
                c0b c0bVar2 = (c0b) this.e;
                long j7 = this.b;
                yjf yjfVar3 = (yjf) this.c;
                Context context = (Context) this.f;
                kk kkVar = d25Var.d2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) pm.X2(i6 == 1 ? rf6.M0(2131749829, str3) : rf6.a0(str3, str3, 2131749825, d25Var.X1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < c0bVar2.l.size() && hashSet.size() < i3) {
                        etc etcVar = (etc) c0bVar2.l.get(i7);
                        if (etcVar == null || (fwcVar = etcVar.gift) == null || (b2 = roe.b(fwcVar)) == null) {
                            i = i7;
                        } else {
                            i = i7;
                            if (!hashSet.contains(Long.valueOf(b2.id))) {
                                hashSet2.add(b2);
                                hashSet.add(Long.valueOf(b2.id));
                            }
                        }
                        i7 = i + 1;
                        i3 = 3;
                    }
                    if (hashSet2.size() > 0) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        spannableStringBuilder2.append((CharSequence) rf6.a0(null, null, 2131749823, nth.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new pn(document, kkVar.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            c0bVar2 = c0bVar2;
                        }
                        c0bVar = c0bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) pm.I2(pm.m2(spannableStringBuilder2, new bf2(d25Var, yjfVar3, j7, (byte) 25)), true));
                    } else {
                        c0bVar = c0bVar2;
                        spannableStringBuilder.append((CharSequence) pm.I2(pm.m2(rf6.M0(2131749824, null), new ch1(context, (byte) 2)), true));
                    }
                    kk kkVar2 = i6 == 0 ? kkVar : d25Var.e2;
                    kkVar2.setText(spannableStringBuilder);
                    kkVar2.setMaxWidth(wj5.a(kkVar2.getText(), kkVar2.getPaint()));
                    i6++;
                    c0bVar2 = c0bVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                bf bfVar2 = (bf) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                l5 l5Var = (l5) this.c;
                ni7 ni7Var = (ni7) this.f;
                try {
                    bfVar2.dismiss();
                } catch (Exception e3) {
                    qe4.g(e3, true);
                }
                if (tLObject4 != null) {
                    hsd hsdVar = (hsd) tLObject4;
                    oz5.B1 = hsdVar.peers;
                    oz5.D1 = j8;
                    oz5.C1 = SystemClock.elapsedRealtime();
                    int i8 = l5Var.a;
                    oz5.E1 = i8;
                    gg7.w1(i8).h4(hsdVar.chats, false);
                    gg7.w1(l5Var.a).o4(hsdVar.users, false);
                    ni7Var.s(hsdVar.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                gg7 gg7Var2 = (gg7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                dg7 dg7Var = (dg7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    gg7Var2.y1.l(j9);
                    return;
                }
                gg7Var2.getClass();
                dg7Var.c = SystemClock.elapsedRealtime();
                dg7Var.d = false;
                dg7Var.a = arrayList6;
                dg7Var.b = num;
                gg7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                gg7 gg7Var3 = (gg7) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                long j10 = this.b;
                rod rodVar = (rod) this.c;
                xbe xbeVar = (xbe) this.f;
                if (tLObject5 instanceof sod) {
                    sod sodVar = (sod) tLObject5;
                    gg7Var3.Y4.k(j10, sodVar);
                    gg7Var3.getNotificationCenter().k(ws7.n3, Long.valueOf(j10));
                    gg7Var3.M4(j10, sodVar);
                    return;
                }
                if ((tLObject5 instanceof tod) && rodVar == null && xbeVar.hash == 0) {
                    sod sodVar2 = new sod();
                    gg7Var3.Y4.k(j10, sodVar2);
                    gg7Var3.getNotificationCenter().k(ws7.n3, Long.valueOf(j10));
                    gg7Var3.M4(j10, sodVar2);
                    return;
                }
                return;
            case 11:
                gg7 gg7Var4 = (gg7) this.d;
                jxb jxbVar = (jxb) this.e;
                TLObject tLObject6 = (TLObject) this.c;
                long j11 = this.b;
                im1 im1Var = (im1) this.f;
                boolean z3 = jxbVar == null && (loa.d(flb.b, tLObject6) || loa.d(flb.a, tLObject6));
                if (z3) {
                    SharedPreferences.Editor edit = gg7Var4.c4.edit();
                    gg7Var4.i4(edit, j11, false);
                    edit.putBoolean("dialog_bar_archived" + j11, false);
                    edit.apply();
                    gg7Var4.getNotificationCenter().k(3, new Object[0]);
                    gg7Var4.getNotificationCenter().k(82, Long.valueOf(j11));
                    gg7Var4.l3(gg7Var4.b2(Long.valueOf(j11)), null, true);
                }
                im1Var.a(Boolean.valueOf(z3), jxbVar);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                ds6 ds6Var = (ds6) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (ds6Var.g != null) {
                    try {
                        new File(ds6Var.g).delete();
                    } catch (Exception e4) {
                        qe4.g(e4, true);
                    }
                }
                ds6Var.d = j12;
                ds6Var.g = str8;
                ds6Var.e = null;
                ds6Var.f = null;
                photoViewer.s5.b.setLoading(false);
                ki8 ki8Var = photoViewer.d;
                if (ki8Var != null) {
                    ki8Var.X(photoViewer.R4);
                }
                tg8 tg8Var = photoViewer.k1;
                if (tg8Var != null) {
                    tg8Var.setImage(bitmap);
                }
                photoViewer.p2(0);
                CheckBox checkBox = photoViewer.R0;
                if (checkBox.y) {
                    return;
                }
                checkBox.callOnClick();
                return;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) this.d;
                boolean[] zArr = (boolean[]) this.e;
                ArrayList arrayList7 = (ArrayList) this.c;
                boolean[] zArr2 = (boolean[]) this.f;
                long j13 = this.b;
                RectF rectF = ProfileActivity.o7;
                zArr[0] = true;
                pm.r(profileActivity.M5);
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    ((e0d) arrayList7.get(i9)).pinned = zArr2[i9];
                }
                profileActivity.getMessagesController().S1().q0(j13, arrayList7, false);
                return;
            case 14:
                hba hbaVar = (hba) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final u46 u46Var = (u46) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                zaa zaaVar = new zaa(hbaVar);
                zaaVar.b = arrayList8;
                zaaVar.j = j14;
                zaaVar.g = hbaVar.getMessagesController().n1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i10 = 0;
                String str9 = "zip";
                while (i10 < size + 1) {
                    Uri uri2 = i10 == 0 ? uri : (Uri) arrayList8.get(i10 - 1);
                    if (uri2 == null || pm.K1(uri2, b4)) {
                        arrayList = arrayList8;
                        i2 = i10;
                        str = str9;
                        if (i2 == 0) {
                            final byte b5 = 0;
                            pm.h3(new Runnable() { // from class: maa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    u46 u46Var2 = u46Var;
                                    switch (b6) {
                                        case 0:
                                            u46Var2.run(0L);
                                            break;
                                        case 1:
                                            u46Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, rf6.M0(2131748892, null), 0).show();
                                            u46Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String s = le4.s(MediaController.w(uri));
                        String str10 = (s == null || !s.endsWith(".zip")) ? "txt" : str9;
                        String o = MediaController.o(-1L, uri2, str10);
                        if (str9.equals(str10)) {
                            File file = new File(o);
                            try {
                                zipInputStream = new ZipInputStream(new FileInputStream(file));
                                try {
                                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                                    while (true) {
                                        if (nextEntry == null) {
                                            arrayList = arrayList8;
                                            i2 = i10;
                                        } else {
                                            String name = nextEntry.getName();
                                            if (name == null) {
                                                nextEntry = zipInputStream.getNextEntry();
                                            } else {
                                                int lastIndexOf = name.lastIndexOf("/");
                                                if (lastIndexOf >= 0) {
                                                    name = name.substring(lastIndexOf + 1);
                                                }
                                                if (name.endsWith(".txt")) {
                                                    File p = MediaController.p(name);
                                                    o = p.getAbsolutePath();
                                                    FileOutputStream fileOutputStream = new FileOutputStream(p);
                                                    byte[] bArr = new byte[1024];
                                                    arrayList = arrayList8;
                                                    while (true) {
                                                        try {
                                                            int read = zipInputStream.read(bArr);
                                                            i2 = i10;
                                                            if (read > 0) {
                                                                try {
                                                                    fileOutputStream.write(bArr, 0, read);
                                                                    i10 = i2;
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    Throwable th5 = th;
                                                                    try {
                                                                        zipInputStream.close();
                                                                    } catch (Throwable th6) {
                                                                        th5.addSuppressed(th6);
                                                                    }
                                                                    throw th5;
                                                                    break;
                                                                }
                                                            } else {
                                                                fileOutputStream.close();
                                                            }
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            i2 = i10;
                                                            Throwable th52 = th;
                                                            zipInputStream.close();
                                                            throw th52;
                                                        }
                                                    }
                                                } else {
                                                    nextEntry = zipInputStream.getNextEntry();
                                                    arrayList8 = arrayList8;
                                                    i10 = i10;
                                                }
                                            }
                                        }
                                    }
                                    zipInputStream.closeEntry();
                                } catch (Throwable th8) {
                                    th = th8;
                                    arrayList = arrayList8;
                                }
                            } catch (IOException e5) {
                                e = e5;
                                arrayList = arrayList8;
                                i2 = i10;
                            } catch (Exception e6) {
                                e = e6;
                                arrayList = arrayList8;
                                i2 = i10;
                            }
                            try {
                                zipInputStream.close();
                                z2 = true;
                            } catch (IOException e7) {
                                e = e7;
                                z2 = true;
                                try {
                                    qe4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    qe4.g(e, z2);
                                    file.delete();
                                    if (o != null) {
                                    }
                                    i10 = i2 + 1;
                                    str9 = str;
                                    arrayList8 = arrayList;
                                    b4 = 0;
                                }
                                file.delete();
                                if (o != null) {
                                }
                                i10 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b4 = 0;
                            } catch (Exception e9) {
                                e = e9;
                                z2 = true;
                                qe4.g(e, z2);
                                file.delete();
                                if (o != null) {
                                }
                                i10 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b4 = 0;
                            }
                            file.delete();
                        } else {
                            arrayList = arrayList8;
                            i2 = i10;
                        }
                        if (o != null) {
                            str = str9;
                        } else {
                            File file2 = new File(o);
                            if (file2.exists()) {
                                long length = file2.length();
                                if (length != 0) {
                                    str = str9;
                                    zaaVar.h += length;
                                    if (i2 != 0) {
                                        zaaVar.f.add(o);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b6 = 2;
                                            pm.h3(new Runnable() { // from class: maa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b62 = b6;
                                                    u46 u46Var2 = u46Var;
                                                    switch (b62) {
                                                        case 0:
                                                            u46Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            u46Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, rf6.M0(2131748892, null), 0).show();
                                                            u46Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        zaaVar.a = o;
                                    }
                                    zaaVar.c.add(o);
                                    hashMap.put(o, zaaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b7 = 1;
                                pm.h3(new Runnable() { // from class: maa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b7;
                                        u46 u46Var2 = u46Var;
                                        switch (b62) {
                                            case 0:
                                                u46Var2.run(0L);
                                                break;
                                            case 1:
                                                u46Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, rf6.M0(2131748892, null), 0).show();
                                                u46Var2.run(0L);
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        }
                    }
                    i10 = i2 + 1;
                    str9 = str;
                    arrayList8 = arrayList;
                    b4 = 0;
                }
                pm.h3(new fd7((Object) hbaVar, (Object) hashMap, j14, (Object) zaaVar, (Object) u46Var, (byte) 15));
                return;
            case 15:
                hba hbaVar2 = (hba) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                zaa zaaVar2 = (zaa) this.c;
                u46 u46Var2 = (u46) this.f;
                hbaVar2.y.putAll(hashMap2);
                hbaVar2.H.k(j15, zaaVar2);
                hbaVar2.getFileLoader().j0(zaaVar2.a, false, true, 0L, 67108864, true);
                hbaVar2.getNotificationCenter().k(ws7.x1, Long.valueOf(j15));
                u46Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    qe4.g(th9, true);
                    return;
                }
            case 16:
                zxa zxaVar = (zxa) this.d;
                t11 t11Var = (t11) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                jxb jxbVar2 = (jxb) this.f;
                t11Var.c(false);
                if (!loa.d(flb.b, tLObject7)) {
                    if (jxbVar2 != null) {
                        zxaVar.j().f0(jxbVar2, false);
                        return;
                    } else {
                        zxaVar.j().t(rf6.M0(2131743292, null), null).k(false);
                        return;
                    }
                }
                int i11 = zxaVar.a;
                if (j16 >= 0) {
                    t8d c2 = gg7.w1(i11).c2(j16);
                    if (c2 != null) {
                        int max = Math.max(0, c2.stargifts_count - 1);
                        c2.stargifts_count = max;
                        if (max <= 0) {
                            c2.flags2 &= -257;
                        }
                    }
                } else {
                    lqb P0 = gg7.w1(i11).P0(-j16);
                    if (P0 != null) {
                        int max2 = Math.max(0, P0.stargifts_count - 1);
                        P0.stargifts_count = max2;
                        if (max2 <= 0) {
                            P0.flags2 &= -262145;
                        }
                    }
                }
                etc etcVar2 = zxaVar.C2;
                int i12 = zxaVar.a;
                if (etcVar2 != null) {
                    l0b v = l0b.v(i12, false);
                    etc etcVar3 = zxaVar.C2;
                    if (etcVar3 != null) {
                        c0b D = v.D(j16, false);
                        if (D != null) {
                            D.n(etcVar3);
                        }
                        b0b b0bVar = (b0b) v.K.get(j16);
                        if (b0bVar != null) {
                            ArrayList arrayList9 = b0bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                kxc kxcVar = (kxc) obj;
                                c0b e10 = b0bVar.e(kxcVar.collection_id);
                                boolean z5 = e10 != null && e10.n(etcVar3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                kxcVar.gifts_count = Math.max(0, kxcVar.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    b0bVar.o(kxcVar.collection_id);
                                }
                            }
                            c0b c0bVar3 = b0bVar.g;
                            if (c0bVar3 != null) {
                                c0bVar3.n(etcVar3);
                            }
                            if (z4) {
                                b0bVar.j();
                                ws7.f(b0bVar.a).k(ws7.N3, Long.valueOf(b0bVar.b), b0bVar);
                            }
                        }
                    }
                } else {
                    l0b.v(i12, false).M(j16);
                }
                zxaVar.dismiss();
                pm.h3(new doa((byte) 3));
                return;
            case 17:
                l0b l0bVar = (l0b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                z77 z77Var = (z77) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = l0bVar.a;
                if (!(tLObject8 instanceof rnd)) {
                    runnable.run();
                    return;
                }
                rnd rndVar = (rnd) tLObject8;
                gg7.w1(i14).o4(rndVar.users, false);
                gg7.w1(i14).h4(rndVar.chats, false);
                if (rndVar.messages.size() != 1 || !(rndVar.messages.get(0) instanceof thc) || !(rndVar.messages.get(0).media instanceof egc)) {
                    runnable.run();
                    return;
                } else {
                    z77Var.k = rndVar.messages.get(0);
                    l0bVar.k0(z77Var, j17, runnable, true);
                    return;
                }
            case 18:
                l0b l0bVar2 = (l0b) this.d;
                rjf rjfVar = (rjf) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (l0bVar2.e) {
                    l0bVar2.e(j18, tLObject9, tL_textWithEntities, rjfVar);
                    return;
                } else {
                    l0b.c("NO_BALANCE");
                    rjfVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                fwc fwcVar2 = (fwc) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                pm.i3(new nza(profileActivity2, b4), 200L);
                j41 b0 = j41.b0(profileActivity2);
                TLRPC.Document document2 = fwcVar2.sticker;
                String M0 = rf6.M0(2131744527, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = pm.X2(rf6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document2, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                j0b j0bVar = (j0b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                gg7 gg7Var5 = (gg7) this.d;
                jxb jxbVar3 = (jxb) this.f;
                long j20 = this.b;
                j0bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new ka7(gg7Var5, tLObject10, (byte) 8));
                    return;
                }
                if (jxbVar3 != null) {
                    j0bVar.b.f((int) (-j0bVar.h), j0bVar.c(), j0bVar.g);
                    ws7.f(j0bVar.q.a).k(ws7.q1, Long.valueOf(z77.E0(j0bVar.b.k)), Integer.valueOf(j0bVar.b.j1()), j0bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(jxbVar3.text)) {
                        long j21 = j0bVar.a.a;
                        wu1 wu1Var = j0bVar.c;
                        if (j21 >= 0) {
                            str2 = iif.l(wu1Var.getMessagesController().b2(Long.valueOf(j0bVar.a.a)));
                        } else {
                            iqb O0 = wu1Var.getMessagesController().O0(Long.valueOf(-j0bVar.a.a));
                            str2 = O0 == null ? "" : O0.title;
                        }
                        String str12 = str2;
                        Context parentActivity = j0bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.N1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new c2b(parentActivity, j0bVar.c.getResourceProvider(), j20, 5, str12, new i0b(j0bVar, j20, b3), 0L).show();
                    }
                    j0bVar.q.Q(false);
                    j0bVar.q.L();
                    return;
                }
                return;
            case 21:
                e3b e3bVar = (e3b) this.d;
                long j22 = this.b;
                l0b l0bVar3 = (l0b) this.e;
                z77 z77Var2 = (z77) this.c;
                wu1 wu1Var2 = (wu1) this.f;
                kc6 kc6Var = e3bVar.K1;
                long j23 = e3bVar.x1;
                if (kc6Var == null) {
                    j0b c0 = l0bVar3.c0(z77Var2, wu1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        pm.h3(new jua((Object) e3bVar, (Object) c0, (byte) 19));
                        return;
                    }
                    return;
                }
                int intValue = kc6Var.a.f(Long.valueOf(j22)).intValue();
                e3bVar.J1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    e3bVar.dismiss();
                    return;
                } else {
                    pm.h3(new o2b(e3bVar, b4));
                    return;
                }
            case 22:
                ecf ecfVar = (ecf) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                mga mgaVar = (mga) this.c;
                ft6 ft6Var = (ft6) this.f;
                long j24 = this.b;
                if (zArr3[0]) {
                    return;
                }
                mgaVar.run();
                ft6Var.run();
                ecfVar.U(j24, false);
                return;
            case 23:
                a();
                return;
            case 24:
                ecf ecfVar2 = (ecf) this.d;
                acf acfVar = (acf) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                jxb jxbVar4 = (jxb) this.f;
                long j25 = this.b;
                synchronized (ecfVar2) {
                    arrayList2 = acfVar.b;
                    arrayList3 = acfVar.c;
                }
                if (tLObject11 instanceof opd) {
                    ArrayList<trc> arrayList10 = ((opd) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((tjf) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), acfVar.d);
                    }
                } else {
                    if (jxbVar4 != null) {
                        if ("TO_LANG_INVALID".equals(jxbVar4.text)) {
                            ecfVar2.U(j25, false);
                            ws7.e().k(ws7.Y4, 1, rf6.M0(2131743359, null));
                        } else if ("QUOTA_EXCEEDED".equals(jxbVar4.text)) {
                            ws7.e().k(ws7.Y4, 1, rf6.M0(2131743360, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((tjf) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, acfVar.d);
                    }
                }
                synchronized (ecfVar2) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        ecfVar2.H.remove(arrayList2.get(i17));
                    }
                }
                return;
            default:
                boolean[] zArr4 = (boolean[]) this.d;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.e;
                int[] iArr = (int[]) this.c;
                w9g w9gVar = (w9g) this.f;
                long j26 = this.b;
                if (zArr4[0]) {
                    return;
                }
                zArr4[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                w9gVar.b(3, null, j26);
                return;
        }
    }

    public /* synthetic */ fd7(qu0 qu0Var, bf bfVar, TLObject tLObject, long j, yjf yjfVar) {
        this.a = (byte) 1;
        this.d = qu0Var;
        this.e = bfVar;
        this.f = tLObject;
        this.b = j;
        this.c = yjfVar;
    }

    public /* synthetic */ fd7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ fd7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ fd7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ fd7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
