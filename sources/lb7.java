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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ lb7(uza uzaVar, TLObject tLObject, ce7 ce7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = uzaVar;
        this.c = tLObject;
        this.d = ce7Var;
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
        r7c r7cVar = (r7c) this.d;
        l7c l7cVar = (l7c) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (r7cVar) {
            arrayList = l7cVar.b;
            arrayList2 = l7cVar.d;
            arrayList3 = l7cVar.c;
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
                o7c o7cVar = (o7c) pair.first;
                o7c o7cVar2 = (o7c) pair.second;
                o7c o7cVar3 = new o7c();
                if (o7cVar2 != null && (tL_textWithEntities5 = o7cVar2.a) != null) {
                    o7cVar3.a = tL_textWithEntities5;
                } else if (o7cVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    o7cVar3.a = i6c.M0(o7cVar.a, tL_textWithEntities);
                }
                if (o7cVar.b.size() != (o7cVar2 == null ? 0 : o7cVar2.b.size())) {
                    ArrayList arrayList6 = o7cVar.b;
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
                        o7cVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (o7cVar2 != null) {
                        o7cVar3.b = o7cVar2.b;
                    }
                }
                if (o7cVar2 != null && (tL_textWithEntities3 = o7cVar2.c) != null) {
                    o7cVar3.c = tL_textWithEntities3;
                } else if (o7cVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    o7cVar3.c = i6c.M0(o7cVar.c, tL_textWithEntities2);
                }
                arrayList5.add(o7cVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((bfc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (o7c) arrayList5.get(i13), l7cVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    r7cVar.K(j, false);
                    ep7.e().k(ep7.S4, 1, sc6.M0(2131743593, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    ep7.e().k(ep7.S4, 1, sc6.M0(2131743594, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((bfc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, l7cVar.e);
                    }
                    synchronized (r7cVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            r7cVar.x.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (r7cVar) {
            }
        }
        i = 0;
        synchronized (r7cVar) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x03a6, code lost:
    
        if (r2.collection_id.contains(java.lang.Integer.valueOf(r10.collection_id)) != false) goto L132;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:238:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x09e7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        byte b;
        nza nzaVar;
        int i;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        ArrayList arrayList;
        String str;
        String str2;
        String str3;
        boolean z2;
        String str4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2 = 3;
        String str5 = null;
        byte b2 = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                ce7 ce7Var = (ce7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                gfc gfcVar = (gfc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                ce7Var.j4(updates.users, false);
                ce7Var.c4(updates.chats, false);
                if (gfcVar != null) {
                    gfcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    ij.f(ce7Var.currentAccount, ce7Var.M0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                kt0 kt0Var = (kt0) this.d;
                hd hdVar = (hd) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                gfc gfcVar2 = (gfc) this.c;
                hdVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    ce7.s1(kt0Var.a).j4(connectedstarrefbots.users, false);
                    for (int i3 = 0; i3 < connectedstarrefbots.connected_bots.size(); i3++) {
                        if (connectedstarrefbots.connected_bots.get(i3).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i3).revoked) {
                            gfcVar2.a(connectedstarrefbots.connected_bots.get(i3));
                            return;
                        }
                    }
                }
                gfcVar2.a(null);
                return;
            case 2:
                kg2 kg2Var = (kg2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str6 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                yd2 yd2Var = new yd2(j3, kg2Var.N, null, kg2Var.E, tL_chatBannedRights, str6, 1, true, false, null);
                yd2Var.Y0 = new vf2(kg2Var, tLObject2);
                kg2Var.presentFragment(yd2Var);
                return;
            case 3:
                kg2 kg2Var2 = (kg2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str7 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                yd2 yd2Var2 = new yd2(j4, kg2Var2.N, tL_chatAdminRights, null, null, str7, 0, true, false, null);
                yd2Var2.Y0 = new wf2(kg2Var2, tLObject3);
                kg2Var2.presentFragment(yd2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                vk3 vk3Var = (vk3) this.d;
                rg7 rg7Var = (rg7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str8 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = rg7Var.b;
                try {
                    sQLiteDatabase.executeFast("DELETE FROM popular_bots").stepThis().dispose();
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO popular_bots VALUES(?, ?, ?, ?)");
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        try {
                            executeFast.requery();
                            executeFast.bindLong(1, ((Long) arrayList4.get(i4)).longValue());
                            executeFast.bindLong(2, j5);
                            executeFast.bindString(3, str8);
                            executeFast.bindInteger(4, i4);
                            executeFast.step();
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            z = true;
                            try {
                                yc4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                gl.d3(new uk3(vk3Var, b));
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
                gl.d3(new uk3(vk3Var, b));
                return;
            case 6:
                vk3 vk3Var2 = (vk3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str9 = (String) this.c;
                uk3 uk3Var = (uk3) this.f;
                ce7.s1(vk3Var2.a).j4(arrayList5, true);
                vk3Var2.h.addAll(arrayList5);
                vk3Var2.f = j6;
                vk3Var2.g = str9;
                vk3Var2.e = TextUtils.isEmpty(str9);
                vk3Var2.d = true;
                uk3Var.run();
                return;
            case 7:
                vy4 vy4Var = (vy4) this.d;
                nza nzaVar2 = (nza) this.e;
                long j7 = this.b;
                gfc gfcVar3 = (gfc) this.c;
                Context context = (Context) this.f;
                c21 c21Var = vy4Var.e2;
                int i5 = 0;
                while (i5 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) gl.T2(i5 == 1 ? sc6.M0(2131749901, str5) : sc6.a0(str5, str5, 2131749897, vy4Var.Y1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i6 = 0;
                    while (i6 < nzaVar2.l.size() && hashSet.size() < i2) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) nzaVar2.l.get(i6);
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
                        i2 = 3;
                    }
                    if (hashSet2.size() > 0) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        spannableStringBuilder2.append((CharSequence) sc6.a0(null, null, 2131749895, fg3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new gm(document2, c21Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            nzaVar2 = nzaVar2;
                        }
                        nzaVar = nzaVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) gl.E2(gl.j2(spannableStringBuilder2, new df2(vy4Var, gfcVar3, j7, (byte) 23)), true));
                    } else {
                        nzaVar = nzaVar2;
                        spannableStringBuilder.append((CharSequence) gl.E2(gl.j2(sc6.M0(2131749896, null), new zf1(context, (byte) 2)), true));
                    }
                    c21 c21Var2 = i5 == 0 ? c21Var : vy4Var.f2;
                    c21Var2.setText(spannableStringBuilder);
                    c21Var2.setMaxWidth(jh5.a(c21Var2.getText(), c21Var2.getPaint()));
                    i5++;
                    nzaVar2 = nzaVar;
                    i2 = 3;
                    str5 = null;
                }
                return;
            case 8:
                hd hdVar2 = (hd) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                jg7 jg7Var = (jg7) this.f;
                try {
                    hdVar2.dismiss();
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    cx5.C1 = joinaspeers.peers;
                    cx5.E1 = j8;
                    cx5.D1 = SystemClock.elapsedRealtime();
                    int i7 = k5Var.a;
                    cx5.F1 = i7;
                    ce7.s1(i7).c4(joinaspeers.chats, false);
                    ce7.s1(k5Var.a).j4(joinaspeers.users, false);
                    jg7Var.A(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                ce7 ce7Var2 = (ce7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                zd7 zd7Var = (zd7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    ce7Var2.t1.l(j9);
                    return;
                }
                ce7Var2.getClass();
                zd7Var.c = SystemClock.elapsedRealtime();
                zd7Var.d = false;
                zd7Var.a = arrayList6;
                zd7Var.b = num;
                ce7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                ce7 ce7Var3 = (ce7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject5 = (TLObject) this.c;
                long j10 = this.b;
                rl1 rl1Var = (rl1) this.f;
                boolean z3 = tL_error == null && (tLObject5 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = ce7Var3.X3.edit();
                    ce7Var3.d4(edit, j10, false);
                    edit.putBoolean("dialog_bar_archived" + j10, false);
                    edit.apply();
                    ce7Var3.getNotificationCenter().k(3, new Object[0]);
                    ce7Var3.getNotificationCenter().k(80, Long.valueOf(j10));
                    ce7Var3.i3(ce7Var3.X1(Long.valueOf(j10)), null, true);
                }
                rl1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 11:
                ce7 ce7Var4 = (ce7) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                long j11 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = (TLRPC.TL_messages_getSavedReactionTags) this.f;
                if (tLObject6 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject6;
                    ce7Var4.Q4.k(j11, tL_messages_savedReactionsTags);
                    ce7Var4.getNotificationCenter().k(ep7.j3, Long.valueOf(j11));
                    ce7Var4.H4(j11, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject6 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tL_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    ce7Var4.Q4.k(j11, tL_messages_savedReactionsTags2);
                    ce7Var4.getNotificationCenter().k(ep7.j3, Long.valueOf(j11));
                    ce7Var4.H4(j11, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                rp6 rp6Var = (rp6) this.e;
                long j12 = this.b;
                String str10 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.d9;
                if (rp6Var.g != null) {
                    try {
                        new File(rp6Var.g).delete();
                    } catch (Exception e4) {
                        yc4.g(e4, true);
                    }
                }
                rp6Var.d = j12;
                rp6Var.g = str10;
                rp6Var.e = null;
                rp6Var.f = null;
                photoViewer.p5.b.setLoading(false);
                ef8 ef8Var = photoViewer.d;
                if (ef8Var != null) {
                    ef8Var.X(photoViewer.O4);
                }
                md8 md8Var = photoViewer.h1;
                if (md8Var != null) {
                    md8Var.setImage(bitmap);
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
                eaa eaaVar = (eaa) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final g26 g26Var = (g26) this.f;
                String str11 = "zip";
                String str12 = "txt";
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                u9a u9aVar = new u9a(eaaVar);
                u9aVar.b = arrayList8;
                u9aVar.j = j14;
                u9aVar.g = eaaVar.getMessagesController().j1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i9 = 0;
                while (i9 < size + 1) {
                    Uri uri2 = i9 == 0 ? uri : (Uri) arrayList8.get(i9 - 1);
                    if (uri2 == null || gl.H1(uri2, b2)) {
                        arrayList = arrayList8;
                        str = str11;
                        str2 = str12;
                        if (i9 == 0) {
                            final byte b4 = 0;
                            gl.d3(new Runnable() { // from class: i9a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    g26 g26Var2 = g26Var;
                                    switch (b5) {
                                        case 0:
                                            g26Var2.run(0L);
                                            break;
                                        case 1:
                                            g26Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, sc6.M0(2131748996, null), 0).show();
                                            g26Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String r = tc4.r(MediaController.y(uri));
                        if (r == null || !r.endsWith(".zip")) {
                            str2 = str12;
                            str3 = str2;
                        } else {
                            str3 = str11;
                            str2 = str12;
                        }
                        String q = MediaController.q(-1L, uri2, str3);
                        if (str11.equals(str3)) {
                            File file = new File(q);
                            try {
                                ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));
                                try {
                                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                                    while (true) {
                                        if (nextEntry == null) {
                                            arrayList = arrayList8;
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
                                                    while (true) {
                                                        int read = zipInputStream.read(bArr);
                                                        arrayList = arrayList8;
                                                        if (read > 0) {
                                                            try {
                                                                fileOutputStream.write(bArr, 0, read);
                                                                arrayList8 = arrayList;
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
                                                    }
                                                } else {
                                                    nextEntry = zipInputStream.getNextEntry();
                                                    arrayList8 = arrayList8;
                                                }
                                            }
                                        }
                                    }
                                    zipInputStream.closeEntry();
                                    try {
                                        zipInputStream.close();
                                        z2 = true;
                                    } catch (IOException e5) {
                                        e = e5;
                                        z2 = true;
                                        try {
                                            yc4.g(e, true);
                                        } catch (Exception e6) {
                                            e = e6;
                                            yc4.g(e, z2);
                                            file.delete();
                                            if (q != null) {
                                            }
                                            i9++;
                                            str12 = str2;
                                            str11 = str;
                                            arrayList8 = arrayList;
                                            b2 = 0;
                                        }
                                        file.delete();
                                        if (q != null) {
                                        }
                                        i9++;
                                        str12 = str2;
                                        str11 = str;
                                        arrayList8 = arrayList;
                                        b2 = 0;
                                    } catch (Exception e7) {
                                        e = e7;
                                        z2 = true;
                                        yc4.g(e, z2);
                                        file.delete();
                                        if (q != null) {
                                        }
                                        i9++;
                                        str12 = str2;
                                        str11 = str;
                                        arrayList8 = arrayList;
                                        b2 = 0;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    arrayList = arrayList8;
                                }
                            } catch (IOException e8) {
                                e = e8;
                                arrayList = arrayList8;
                            } catch (Exception e9) {
                                e = e9;
                                arrayList = arrayList8;
                            }
                            try {
                                file.delete();
                            } catch (Exception e10) {
                                yc4.g(e10, z2);
                            }
                        } else {
                            arrayList = arrayList8;
                        }
                        if (q != null) {
                            str = str11;
                        } else {
                            File file2 = new File(q);
                            if (file2.exists()) {
                                long length = file2.length();
                                if (length != 0) {
                                    str = str11;
                                    u9aVar.h += length;
                                    if (i9 != 0) {
                                        u9aVar.f.add(q);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b5 = 2;
                                            gl.d3(new Runnable() { // from class: i9a
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b52 = b5;
                                                    g26 g26Var2 = g26Var;
                                                    switch (b52) {
                                                        case 0:
                                                            g26Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            g26Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, sc6.M0(2131748996, null), 0).show();
                                                            g26Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        u9aVar.a = q;
                                    }
                                    u9aVar.c.add(q);
                                    hashMap.put(q, u9aVar);
                                }
                            }
                            str = str11;
                            if (i9 == 0) {
                                final byte b6 = 1;
                                gl.d3(new Runnable() { // from class: i9a
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        g26 g26Var2 = g26Var;
                                        switch (b52) {
                                            case 0:
                                                g26Var2.run(0L);
                                                break;
                                            case 1:
                                                g26Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, sc6.M0(2131748996, null), 0).show();
                                                g26Var2.run(0L);
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        }
                    }
                    i9++;
                    str12 = str2;
                    str11 = str;
                    arrayList8 = arrayList;
                    b2 = 0;
                }
                gl.d3(new lb7((Object) eaaVar, (Object) hashMap, j14, (Object) u9aVar, (Object) g26Var, (byte) 15));
                return;
            case 15:
                eaa eaaVar2 = (eaa) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                u9a u9aVar2 = (u9a) this.c;
                g26 g26Var2 = (g26) this.f;
                eaaVar2.y.putAll(hashMap2);
                eaaVar2.E.k(j15, u9aVar2);
                eaaVar2.getFileLoader().h0(u9aVar2.a, false, true, 0L, 67108864, true);
                eaaVar2.getNotificationCenter().k(ep7.v1, Long.valueOf(j15));
                g26Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th8) {
                    yc4.g(th8, true);
                    return;
                }
            case 16:
                kxa kxaVar = (kxa) this.d;
                m01 m01Var = (m01) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                m01Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        kxaVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        kxaVar.j().t(sc6.M0(2131743526, null), null).k(false);
                        return;
                    }
                }
                int i10 = kxaVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull Y1 = ce7.s1(i10).Y1(j16);
                    if (Y1 != null) {
                        int max = Math.max(0, Y1.stargifts_count - 1);
                        Y1.stargifts_count = max;
                        if (max <= 0) {
                            Y1.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull N0 = ce7.s1(i10).N0(-j16);
                    if (N0 != null) {
                        int max2 = Math.max(0, N0.stargifts_count - 1);
                        N0.stargifts_count = max2;
                        if (max2 <= 0) {
                            N0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = kxaVar.A2;
                int i11 = kxaVar.a;
                if (savedStarGift2 != null) {
                    wza v = wza.v(i11, false);
                    TL_stars.SavedStarGift savedStarGift3 = kxaVar.A2;
                    if (savedStarGift3 != null) {
                        nza D = v.D(j16, false);
                        if (D != null) {
                            D.m(savedStarGift3);
                        }
                        mza mzaVar = (mza) v.K.get(j16);
                        if (mzaVar != null) {
                            ArrayList arrayList9 = mzaVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i12 = 0;
                            while (i12 < size2) {
                                Object obj = arrayList9.get(i12);
                                i12++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                nza e11 = mzaVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e11 != null && e11.m(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    mzaVar.n(tL_starGiftCollection.collection_id);
                                }
                            }
                            nza nzaVar3 = mzaVar.g;
                            if (nzaVar3 != null) {
                                nzaVar3.m(savedStarGift3);
                            }
                            if (z4) {
                                mzaVar.j();
                                ep7.f(mzaVar.a).k(ep7.J3, Long.valueOf(mzaVar.b), mzaVar);
                            }
                        }
                    }
                } else {
                    wza.v(i11, false).M(j16);
                }
                kxaVar.dismiss();
                gl.d3(new bva((byte) 0));
                return;
            case 17:
                wza wzaVar = (wza) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                y57 y57Var = (y57) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i13 = wzaVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                ce7.s1(i13).j4(tL_messages_messages.users, false);
                ce7.s1(i13).c4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    y57Var.k = tL_messages_messages.messages.get(0);
                    wzaVar.k0(y57Var, j17, runnable, true);
                    return;
                }
            case 18:
                wza wzaVar2 = (wza) this.d;
                zec zecVar = (zec) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (wzaVar2.e) {
                    wzaVar2.e(j18, tLObject9, tL_textWithEntities, zecVar);
                    return;
                } else {
                    wza.c("NO_BALANCE");
                    zecVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str13 = (String) this.f;
                gl.e3(new kx8(profileActivity2, b3), 200L);
                e31 b0 = e31.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = sc6.M0(2131744758, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = gl.T2(sc6.G((int) j19, "StarsGiftCompletedChannelText", str13));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                uza uzaVar = (uza) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                ce7 ce7Var5 = (ce7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                uzaVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.c(new j97(ce7Var5, tLObject10, (byte) 7));
                    return;
                }
                if (tL_error3 != null) {
                    uzaVar.b.f((int) (-uzaVar.h), uzaVar.c(), uzaVar.g);
                    ep7.f(uzaVar.q.a).k(ep7.o1, Long.valueOf(y57.B0(uzaVar.b.k)), Integer.valueOf(uzaVar.b.e1()), uzaVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = uzaVar.a.a;
                        cv1 cv1Var = uzaVar.c;
                        if (j21 >= 0) {
                            str4 = cec.l(cv1Var.getMessagesController().X1(Long.valueOf(uzaVar.a.a)));
                        } else {
                            TLRPC.Chat M02 = cv1Var.getMessagesController().M0(Long.valueOf(-uzaVar.a.a));
                            str4 = M02 == null ? "" : M02.title;
                        }
                        String str14 = str4;
                        Context parentActivity = uzaVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.H1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new r1b(parentActivity, uzaVar.c.getResourceProvider(), j20, 5, str14, new tza(uzaVar, j20, b3), 0L).show();
                    }
                    uzaVar.q.Q(false);
                    uzaVar.q.L();
                    return;
                }
                return;
            case 21:
                s2b s2bVar = (s2b) this.d;
                long j22 = this.b;
                wza wzaVar3 = (wza) this.e;
                y57 y57Var2 = (y57) this.c;
                cv1 cv1Var2 = (cv1) this.f;
                ca6 ca6Var = s2bVar.L1;
                long j23 = s2bVar.y1;
                if (ca6Var == null) {
                    uza c0 = wzaVar3.c0(y57Var2, cv1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        gl.d3(new h0b(s2bVar, c0, b3));
                        return;
                    }
                    return;
                }
                int intValue = ca6Var.a.f(Long.valueOf(j22)).intValue();
                s2bVar.K1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    s2bVar.dismiss();
                    return;
                } else {
                    gl.d3(new c2b(s2bVar, b2));
                    return;
                }
            case 22:
                r7c r7cVar = (r7c) this.d;
                m7c m7cVar = (m7c) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (r7cVar) {
                    arrayList2 = m7cVar.b;
                    arrayList3 = m7cVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i14 = 0; i14 < min; i14++) {
                        ((bfc) arrayList3.get(i14)).a((Integer) arrayList2.get(i14), arrayList10.get(i14), m7cVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            r7cVar.K(j24, false);
                            ep7.e().k(ep7.S4, 1, sc6.M0(2131743593, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            ep7.e().k(ep7.S4, 1, sc6.M0(2131743594, null));
                        }
                    }
                    for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                        ((bfc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), null, m7cVar.d);
                    }
                }
                synchronized (r7cVar) {
                    for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                        r7cVar.x.remove(arrayList2.get(i16));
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
                n3d n3dVar = (n3d) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                n3dVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ lb7(kt0 kt0Var, hd hdVar, TLObject tLObject, long j, gfc gfcVar) {
        this.a = (byte) 1;
        this.d = kt0Var;
        this.e = hdVar;
        this.f = tLObject;
        this.b = j;
        this.c = gfcVar;
    }

    public /* synthetic */ lb7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ lb7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ lb7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ lb7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
