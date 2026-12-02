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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class od7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ od7(h2b h2bVar, TLObject tLObject, fg7 fg7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = h2bVar;
        this.c = tLObject;
        this.d = fg7Var;
        this.f = tL_error;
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
        gac gacVar = (gac) this.d;
        aac aacVar = (aac) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (gacVar) {
            arrayList = aacVar.b;
            arrayList2 = aacVar.d;
            arrayList3 = aacVar.c;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            ArrayList<TLRPC.TL_textWithEntities> arrayList4 = ((TLRPC.TL_messages_translateResult) tLObject).result;
            ArrayList arrayList5 = new ArrayList();
            int size = arrayList3.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList3.get(i7);
                int i8 = i7 + 1;
                Pair pair = (Pair) obj;
                dac dacVar = (dac) pair.first;
                dac dacVar2 = (dac) pair.second;
                dac dacVar3 = new dac();
                if (dacVar2 != null && (tL_textWithEntities5 = dacVar2.a) != null) {
                    dacVar3.a = tL_textWithEntities5;
                } else if (dacVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    dacVar3.a = w8c.G0(dacVar.a, tL_textWithEntities);
                }
                if (dacVar.b.size() != (dacVar2 == null ? 0 : dacVar2.b.size())) {
                    ArrayList arrayList6 = dacVar.b;
                    int size2 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj2 = arrayList6.get(i9);
                        i9++;
                        int i10 = size;
                        TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) obj2;
                        int i11 = i8;
                        if (i6 >= arrayList4.size()) {
                            tL_textWithEntities4 = new TLRPC.TL_textWithEntities();
                            i5 = i6;
                        } else {
                            i5 = i6 + 1;
                            tL_textWithEntities4 = arrayList4.get(i6);
                        }
                        TLRPC.TL_pollAnswer tL_pollAnswer = new TLRPC.TL_pollAnswer();
                        tL_pollAnswer.text = tL_textWithEntities4;
                        tL_pollAnswer.option = pollAnswer.option;
                        dacVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (dacVar2 != null) {
                        dacVar3.b = dacVar2.b;
                    }
                }
                if (dacVar2 != null && (tL_textWithEntities3 = dacVar2.c) != null) {
                    dacVar3.c = tL_textWithEntities3;
                } else if (dacVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    dacVar3.c = w8c.G0(dacVar.c, tL_textWithEntities2);
                }
                arrayList5.add(dacVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((qhc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (dac) arrayList5.get(i13), aacVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    gacVar.K(j, false);
                    or7.e().k(or7.S4, 1, ue6.M0(2131743588, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    or7.e().k(or7.S4, 1, ue6.M0(2131743589, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((qhc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, aacVar.e);
                    }
                    synchronized (gacVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            gacVar.x.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (gacVar) {
            }
        }
        i = 0;
        synchronized (gacVar) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:193|(6:194|195|196|197|(1:(2:283|284)(3:199|(3:280|281|282)(5:201|202|(1:204)|205|(4:210|211|212|(4:213|214|215|(4:217|218|219|221)(2:271|272)))(2:207|208))|209))|273)|(3:274|275|276)|233|234) */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03a6, code lost:
    
        if (r2.collection_id.contains(java.lang.Integer.valueOf(r10.collection_id)) != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0581, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0582, code lost:
    
        zd4.g(r0, r5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x09f1  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        byte b;
        a2b a2bVar;
        int i;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        ArrayList arrayList;
        int i2;
        String str;
        boolean z2;
        ZipInputStream zipInputStream;
        String str2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        byte b2 = 3;
        String str3 = null;
        byte b3 = 1;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                fg7 fg7Var = (fg7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                vhc vhcVar = (vhc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                fg7Var.j4(updates.users, false);
                fg7Var.c4(updates.chats, false);
                if (vhcVar != null) {
                    vhcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    ij.f(fg7Var.currentAccount, fg7Var.M0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                wt0 wt0Var = (wt0) this.d;
                hd hdVar = (hd) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                vhc vhcVar2 = (vhc) this.c;
                hdVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    fg7.s1(wt0Var.a).j4(connectedstarrefbots.users, false);
                    for (int i3 = 0; i3 < connectedstarrefbots.connected_bots.size(); i3++) {
                        if (connectedstarrefbots.connected_bots.get(i3).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i3).revoked) {
                            vhcVar2.a(connectedstarrefbots.connected_bots.get(i3));
                            return;
                        }
                    }
                }
                vhcVar2.a(null);
                return;
            case 2:
                eh2 eh2Var = (eh2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                te2 te2Var = new te2(j3, eh2Var.N, null, eh2Var.E, tL_chatBannedRights, str4, 1, true, false, null);
                te2Var.Y0 = new pg2(eh2Var, tLObject2);
                eh2Var.presentFragment(te2Var);
                return;
            case 3:
                eh2 eh2Var2 = (eh2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                te2 te2Var2 = new te2(j4, eh2Var2.N, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                te2Var2.Y0 = new qg2(eh2Var2, tLObject3);
                eh2Var2.presentFragment(te2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                pl3 pl3Var = (pl3) this.d;
                vi7 vi7Var = (vi7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = vi7Var.b;
                try {
                    sQLiteDatabase.executeFast("DELETE FROM popular_bots").stepThis().dispose();
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO popular_bots VALUES(?, ?, ?, ?)");
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        try {
                            executeFast.requery();
                            executeFast.bindLong(1, ((Long) arrayList4.get(i4)).longValue());
                            executeFast.bindLong(2, j5);
                            executeFast.bindString(3, str6);
                            executeFast.bindInteger(4, i4);
                            executeFast.step();
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            z = true;
                            try {
                                zd4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                gl.d3(new ol3(pl3Var, b));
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
                gl.d3(new ol3(pl3Var, b));
                return;
            case 6:
                pl3 pl3Var2 = (pl3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                ol3 ol3Var = (ol3) this.f;
                fg7.s1(pl3Var2.a).j4(arrayList5, true);
                pl3Var2.h.addAll(arrayList5);
                pl3Var2.f = j6;
                pl3Var2.g = str7;
                pl3Var2.e = TextUtils.isEmpty(str7);
                pl3Var2.d = true;
                ol3Var.run();
                return;
            case 7:
                m05 m05Var = (m05) this.d;
                a2b a2bVar2 = (a2b) this.e;
                long j7 = this.b;
                vhc vhcVar3 = (vhc) this.c;
                Context context = (Context) this.f;
                n21 n21Var = m05Var.a2;
                int i5 = 0;
                while (i5 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) gl.T2(i5 == 1 ? ue6.M0(2131749901, str3) : ue6.a0(str3, str3, 2131749897, m05Var.U1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i6 = 0;
                    while (i6 < a2bVar2.l.size() && hashSet.size() < b2) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) a2bVar2.l.get(i6);
                        if (savedStarGift == null || (starGift = savedStarGift.gift) == null || (document = starGift.getDocument()) == null) {
                            i = i6;
                        } else {
                            i = i6;
                            if (!hashSet.contains(Long.valueOf(document.id))) {
                                hashSet2.add(document);
                                hashSet.add(Long.valueOf(document.id));
                            }
                        }
                        i6 = i + 1;
                        b2 = 3;
                    }
                    if (hashSet2.size() > 0) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        spannableStringBuilder2.append((CharSequence) ue6.a0(null, null, 2131749895, bh3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new gm(document2, n21Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            a2bVar2 = a2bVar2;
                        }
                        a2bVar = a2bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) gl.E2(gl.j2(spannableStringBuilder2, new xf2(m05Var, vhcVar3, j7, (byte) 23)), true));
                    } else {
                        a2bVar = a2bVar2;
                        spannableStringBuilder.append((CharSequence) gl.E2(gl.j2(ue6.M0(2131749896, null), new lg1(context, (byte) 2)), true));
                    }
                    n21 n21Var2 = i5 == 0 ? n21Var : m05Var.b2;
                    n21Var2.setText(spannableStringBuilder);
                    n21Var2.setMaxWidth(kj5.a(n21Var2.getText(), n21Var2.getPaint()));
                    i5++;
                    a2bVar2 = a2bVar;
                    b2 = 3;
                    str3 = null;
                }
                return;
            case 8:
                hd hdVar2 = (hd) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                mi7 mi7Var = (mi7) this.f;
                try {
                    hdVar2.dismiss();
                } catch (Exception e3) {
                    zd4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    dz5.y1 = joinaspeers.peers;
                    dz5.A1 = j8;
                    dz5.z1 = SystemClock.elapsedRealtime();
                    int i7 = k5Var.a;
                    dz5.B1 = i7;
                    fg7.s1(i7).c4(joinaspeers.chats, false);
                    fg7.s1(k5Var.a).j4(joinaspeers.users, false);
                    mi7Var.i(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                fg7 fg7Var2 = (fg7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                cg7 cg7Var = (cg7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    fg7Var2.t1.l(j9);
                    return;
                }
                fg7Var2.getClass();
                cg7Var.c = SystemClock.elapsedRealtime();
                cg7Var.d = false;
                cg7Var.a = arrayList6;
                cg7Var.b = num;
                fg7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                fg7 fg7Var3 = (fg7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject5 = (TLObject) this.c;
                long j10 = this.b;
                dm1 dm1Var = (dm1) this.f;
                boolean z3 = tL_error == null && (tLObject5 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = fg7Var3.X3.edit();
                    fg7Var3.d4(edit, j10, false);
                    edit.putBoolean("dialog_bar_archived" + j10, false);
                    edit.apply();
                    fg7Var3.getNotificationCenter().k(3, new Object[0]);
                    fg7Var3.getNotificationCenter().k(80, Long.valueOf(j10));
                    fg7Var3.i3(fg7Var3.X1(Long.valueOf(j10)), null, true);
                }
                dm1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 11:
                fg7 fg7Var4 = (fg7) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                long j11 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = (TLRPC.TL_messages_getSavedReactionTags) this.f;
                if (tLObject6 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject6;
                    fg7Var4.Q4.k(j11, tL_messages_savedReactionsTags);
                    fg7Var4.getNotificationCenter().k(or7.i3, Long.valueOf(j11));
                    fg7Var4.H4(j11, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject6 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tL_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    fg7Var4.Q4.k(j11, tL_messages_savedReactionsTags2);
                    fg7Var4.getNotificationCenter().k(or7.i3, Long.valueOf(j11));
                    fg7Var4.H4(j11, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                rr6 rr6Var = (rr6) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (rr6Var.g != null) {
                    try {
                        new File(rr6Var.g).delete();
                    } catch (Exception e4) {
                        zd4.g(e4, true);
                    }
                }
                rr6Var.d = j12;
                rr6Var.g = str8;
                rr6Var.e = null;
                rr6Var.f = null;
                photoViewer.p5.b.setLoading(false);
                rh8 rh8Var = photoViewer.d;
                if (rh8Var != null) {
                    rh8Var.X(photoViewer.O4);
                }
                zf8 zf8Var = photoViewer.h1;
                if (zf8Var != null) {
                    zf8Var.setImage(bitmap);
                }
                photoViewer.o2(0);
                CheckBox checkBox = photoViewer.O0;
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
                RectF rectF = ProfileActivity.Z6;
                zArr[0] = true;
                gl.r(profileActivity.D5);
                for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                    ((TL_stories.StoryItem) arrayList7.get(i8)).pinned = zArr2[i8];
                }
                profileActivity.getMessagesController().O1().q0(j13, arrayList7, false);
                return;
            case 14:
                oca ocaVar = (oca) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final g46 g46Var = (g46) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                fca fcaVar = new fca(ocaVar);
                fcaVar.b = arrayList8;
                fcaVar.j = j14;
                fcaVar.g = ocaVar.getMessagesController().j1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i9 = 0;
                String str9 = "zip";
                while (i9 < size + 1) {
                    Uri uri2 = i9 == 0 ? uri : (Uri) arrayList8.get(i9 - 1);
                    if (uri2 == null || gl.H1(uri2, b4)) {
                        arrayList = arrayList8;
                        i2 = i9;
                        str = str9;
                        if (i2 == 0) {
                            final byte b5 = 0;
                            gl.d3(new Runnable() { // from class: sba
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    g46 g46Var2 = g46Var;
                                    switch (b6) {
                                        case 0:
                                            g46Var2.run(0L);
                                            break;
                                        case 1:
                                            g46Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, ue6.M0(2131748996, null), 0).show();
                                            g46Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String r = ud4.r(MediaController.y(uri));
                        String str10 = (r == null || !r.endsWith(".zip")) ? "txt" : str9;
                        String q = MediaController.q(-1L, uri2, str10);
                        if (str9.equals(str10)) {
                            File file = new File(q);
                            try {
                                zipInputStream = new ZipInputStream(new FileInputStream(file));
                                try {
                                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                                    while (true) {
                                        if (nextEntry == null) {
                                            arrayList = arrayList8;
                                            i2 = i9;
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
                                                    File r2 = MediaController.r(name);
                                                    q = r2.getAbsolutePath();
                                                    FileOutputStream fileOutputStream = new FileOutputStream(r2);
                                                    byte[] bArr = new byte[1024];
                                                    arrayList = arrayList8;
                                                    while (true) {
                                                        try {
                                                            int read = zipInputStream.read(bArr);
                                                            i2 = i9;
                                                            if (read > 0) {
                                                                try {
                                                                    fileOutputStream.write(bArr, 0, read);
                                                                    i9 = i2;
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
                                                            i2 = i9;
                                                            Throwable th52 = th;
                                                            zipInputStream.close();
                                                            throw th52;
                                                        }
                                                    }
                                                } else {
                                                    nextEntry = zipInputStream.getNextEntry();
                                                    arrayList8 = arrayList8;
                                                    i9 = i9;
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
                                i2 = i9;
                            } catch (Exception e6) {
                                e = e6;
                                arrayList = arrayList8;
                                i2 = i9;
                            }
                            try {
                                zipInputStream.close();
                                z2 = true;
                            } catch (IOException e7) {
                                e = e7;
                                z2 = true;
                                try {
                                    zd4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    zd4.g(e, z2);
                                    file.delete();
                                    if (q != null) {
                                    }
                                    i9 = i2 + 1;
                                    str9 = str;
                                    arrayList8 = arrayList;
                                    b4 = 0;
                                }
                                file.delete();
                                if (q != null) {
                                }
                                i9 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b4 = 0;
                            } catch (Exception e9) {
                                e = e9;
                                z2 = true;
                                zd4.g(e, z2);
                                file.delete();
                                if (q != null) {
                                }
                                i9 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b4 = 0;
                            }
                            file.delete();
                        } else {
                            arrayList = arrayList8;
                            i2 = i9;
                        }
                        if (q != null) {
                            str = str9;
                        } else {
                            File file2 = new File(q);
                            if (file2.exists()) {
                                long length = file2.length();
                                if (length != 0) {
                                    str = str9;
                                    fcaVar.h += length;
                                    if (i2 != 0) {
                                        fcaVar.f.add(q);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b6 = 2;
                                            gl.d3(new Runnable() { // from class: sba
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b62 = b6;
                                                    g46 g46Var2 = g46Var;
                                                    switch (b62) {
                                                        case 0:
                                                            g46Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            g46Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, ue6.M0(2131748996, null), 0).show();
                                                            g46Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        fcaVar.a = q;
                                    }
                                    fcaVar.c.add(q);
                                    hashMap.put(q, fcaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b7 = 1;
                                gl.d3(new Runnable() { // from class: sba
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b7;
                                        g46 g46Var2 = g46Var;
                                        switch (b62) {
                                            case 0:
                                                g46Var2.run(0L);
                                                break;
                                            case 1:
                                                g46Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, ue6.M0(2131748996, null), 0).show();
                                                g46Var2.run(0L);
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        }
                    }
                    i9 = i2 + 1;
                    str9 = str;
                    arrayList8 = arrayList;
                    b4 = 0;
                }
                gl.d3(new od7((Object) ocaVar, (Object) hashMap, j14, (Object) fcaVar, (Object) g46Var, (byte) 15));
                return;
            case 15:
                oca ocaVar2 = (oca) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                fca fcaVar2 = (fca) this.c;
                g46 g46Var2 = (g46) this.f;
                ocaVar2.y.putAll(hashMap2);
                ocaVar2.E.k(j15, fcaVar2);
                ocaVar2.getFileLoader().i0(fcaVar2.a, false, true, 0L, 67108864, true);
                ocaVar2.getNotificationCenter().k(or7.v1, Long.valueOf(j15));
                g46Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    zd4.g(th9, true);
                    return;
                }
            case 16:
                xza xzaVar = (xza) this.d;
                x01 x01Var = (x01) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                x01Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        xzaVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        xzaVar.j().t(ue6.M0(2131743521, null), null).k(false);
                        return;
                    }
                }
                int i10 = xzaVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull Y1 = fg7.s1(i10).Y1(j16);
                    if (Y1 != null) {
                        int max = Math.max(0, Y1.stargifts_count - 1);
                        Y1.stargifts_count = max;
                        if (max <= 0) {
                            Y1.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull N0 = fg7.s1(i10).N0(-j16);
                    if (N0 != null) {
                        int max2 = Math.max(0, N0.stargifts_count - 1);
                        N0.stargifts_count = max2;
                        if (max2 <= 0) {
                            N0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = xzaVar.w2;
                int i11 = xzaVar.a;
                if (savedStarGift2 != null) {
                    j2b v = j2b.v(i11, false);
                    TL_stars.SavedStarGift savedStarGift3 = xzaVar.w2;
                    if (savedStarGift3 != null) {
                        a2b D = v.D(j16, false);
                        if (D != null) {
                            D.m(savedStarGift3);
                        }
                        z1b z1bVar = (z1b) v.K.get(j16);
                        if (z1bVar != null) {
                            ArrayList arrayList9 = z1bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i12 = 0;
                            while (i12 < size2) {
                                Object obj = arrayList9.get(i12);
                                i12++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                a2b e10 = z1bVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.m(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    z1bVar.n(tL_starGiftCollection.collection_id);
                                }
                            }
                            a2b a2bVar3 = z1bVar.g;
                            if (a2bVar3 != null) {
                                a2bVar3.m(savedStarGift3);
                            }
                            if (z4) {
                                z1bVar.j();
                                or7.f(z1bVar.a).k(or7.I3, Long.valueOf(z1bVar.b), z1bVar);
                            }
                        }
                    }
                } else {
                    j2b.v(i11, false).M(j16);
                }
                xzaVar.dismiss();
                gl.d3(new oxa((byte) 0));
                return;
            case 17:
                j2b j2bVar = (j2b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                z77 z77Var = (z77) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i13 = j2bVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                fg7.s1(i13).j4(tL_messages_messages.users, false);
                fg7.s1(i13).c4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    z77Var.k = tL_messages_messages.messages.get(0);
                    j2bVar.k0(z77Var, j17, runnable, true);
                    return;
                }
            case 18:
                j2b j2bVar2 = (j2b) this.d;
                ohc ohcVar = (ohc) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (j2bVar2.e) {
                    j2bVar2.e(j18, tLObject9, tL_textWithEntities, ohcVar);
                    return;
                } else {
                    j2b.c("NO_BALANCE");
                    ohcVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                gl.e3(new xz8(profileActivity2, b3), 200L);
                p31 b0 = p31.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = ue6.M0(2131744753, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = gl.T2(ue6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                h2b h2bVar = (h2b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                fg7 fg7Var5 = (fg7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                h2bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.c(new mb7(fg7Var5, tLObject10, (byte) 7));
                    return;
                }
                if (tL_error3 != null) {
                    h2bVar.b.f((int) (-h2bVar.h), h2bVar.c(), h2bVar.g);
                    or7.f(h2bVar.q.a).k(or7.o1, Long.valueOf(z77.B0(h2bVar.b.k)), Integer.valueOf(h2bVar.b.e1()), h2bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = h2bVar.a.a;
                        ov1 ov1Var = h2bVar.c;
                        if (j21 >= 0) {
                            str2 = rgc.l(ov1Var.getMessagesController().X1(Long.valueOf(h2bVar.a.a)));
                        } else {
                            TLRPC.Chat M02 = ov1Var.getMessagesController().M0(Long.valueOf(-h2bVar.a.a));
                            str2 = M02 == null ? "" : M02.title;
                        }
                        String str12 = str2;
                        Context parentActivity = h2bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.H1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new c4b(parentActivity, h2bVar.c.getResourceProvider(), j20, 5, str12, new g2b(h2bVar, j20, b3), 0L).show();
                    }
                    h2bVar.q.Q(false);
                    h2bVar.q.L();
                    return;
                }
                return;
            case 21:
                d5b d5bVar = (d5b) this.d;
                long j22 = this.b;
                j2b j2bVar3 = (j2b) this.e;
                z77 z77Var2 = (z77) this.c;
                ov1 ov1Var2 = (ov1) this.f;
                dc6 dc6Var = d5bVar.H1;
                long j23 = d5bVar.u1;
                if (dc6Var == null) {
                    h2b c0 = j2bVar3.c0(z77Var2, ov1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        gl.d3(new w1b(d5bVar, c0, b2));
                        return;
                    }
                    return;
                }
                int intValue = dc6Var.a.f(Long.valueOf(j22)).intValue();
                d5bVar.G1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    d5bVar.dismiss();
                    return;
                } else {
                    gl.d3(new n4b(d5bVar, b4));
                    return;
                }
            case 22:
                gac gacVar = (gac) this.d;
                bac bacVar = (bac) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (gacVar) {
                    arrayList2 = bacVar.b;
                    arrayList3 = bacVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i14 = 0; i14 < min; i14++) {
                        ((qhc) arrayList3.get(i14)).a((Integer) arrayList2.get(i14), arrayList10.get(i14), bacVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            gacVar.K(j24, false);
                            or7.e().k(or7.S4, 1, ue6.M0(2131743588, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            or7.e().k(or7.S4, 1, ue6.M0(2131743589, null));
                        }
                    }
                    for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                        ((qhc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), null, bacVar.d);
                    }
                }
                synchronized (gacVar) {
                    for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                        gacVar.x.remove(arrayList2.get(i16));
                    }
                }
                return;
            case 23:
                a();
                return;
            default:
                boolean[] zArr3 = (boolean[]) this.d;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.e;
                int[] iArr = (int[]) this.c;
                k6d k6dVar = (k6d) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                k6dVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ od7(wt0 wt0Var, hd hdVar, TLObject tLObject, long j, vhc vhcVar) {
        this.a = (byte) 1;
        this.d = wt0Var;
        this.e = hdVar;
        this.f = tLObject;
        this.b = j;
        this.c = vhcVar;
    }

    public /* synthetic */ od7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ od7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ od7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ od7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
