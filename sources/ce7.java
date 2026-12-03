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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ce7(a3b a3bVar, TLObject tLObject, ah7 ah7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = a3bVar;
        this.c = tLObject;
        this.d = ah7Var;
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
        zac zacVar = (zac) this.d;
        tac tacVar = (tac) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (zacVar) {
            arrayList = tacVar.b;
            arrayList2 = tacVar.d;
            arrayList3 = tacVar.c;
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
                wac wacVar = (wac) pair.first;
                wac wacVar2 = (wac) pair.second;
                wac wacVar3 = new wac();
                if (wacVar2 != null && (tL_textWithEntities5 = wacVar2.a) != null) {
                    wacVar3.a = tL_textWithEntities5;
                } else if (wacVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    wacVar3.a = p9c.G0(wacVar.a, tL_textWithEntities);
                }
                if (wacVar.b.size() != (wacVar2 == null ? 0 : wacVar2.b.size())) {
                    ArrayList arrayList6 = wacVar.b;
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
                        wacVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (wacVar2 != null) {
                        wacVar3.b = wacVar2.b;
                    }
                }
                if (wacVar2 != null && (tL_textWithEntities3 = wacVar2.c) != null) {
                    wacVar3.c = tL_textWithEntities3;
                } else if (wacVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    wacVar3.c = p9c.G0(wacVar.c, tL_textWithEntities2);
                }
                arrayList5.add(wacVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((lic) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (wac) arrayList5.get(i13), tacVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    zacVar.K(j, false);
                    es7.e().k(es7.S4, 1, qf6.M0(2131743585, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    es7.e().k(es7.S4, 1, qf6.M0(2131743586, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((lic) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, tacVar.e);
                    }
                    synchronized (zacVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            zacVar.x.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (zacVar) {
            }
        }
        i = 0;
        synchronized (zacVar) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:193|(6:194|195|196|197|(1:(2:283|284)(3:199|(3:280|281|282)(5:201|202|(1:204)|205|(4:210|211|212|(4:213|214|215|(4:217|218|219|221)(2:271|272)))(2:207|208))|209))|273)|(3:274|275|276)|233|234) */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03a8, code lost:
    
        if (r2.collection_id.contains(java.lang.Integer.valueOf(r10.collection_id)) != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0583, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0584, code lost:
    
        ve4.g(r0, r5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x09f3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        byte b;
        t2b t2bVar;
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
                ah7 ah7Var = (ah7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                qic qicVar = (qic) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                ah7Var.k4(updates.users, false);
                ah7Var.d4(updates.chats, false);
                if (qicVar != null) {
                    qicVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    rj.f(ah7Var.currentAccount, ah7Var.M0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                ju0 ju0Var = (ju0) this.d;
                qd qdVar = (qd) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                qic qicVar2 = (qic) this.c;
                qdVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    ah7.s1(ju0Var.a).k4(connectedstarrefbots.users, false);
                    for (int i3 = 0; i3 < connectedstarrefbots.connected_bots.size(); i3++) {
                        if (connectedstarrefbots.connected_bots.get(i3).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i3).revoked) {
                            qicVar2.a(connectedstarrefbots.connected_bots.get(i3));
                            return;
                        }
                    }
                }
                qicVar2.a(null);
                return;
            case 2:
                sh2 sh2Var = (sh2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                hf2 hf2Var = new hf2(j3, sh2Var.N, null, sh2Var.E, tL_chatBannedRights, str4, 1, true, false, null);
                hf2Var.Y0 = new dh2(sh2Var, tLObject2);
                sh2Var.presentFragment(hf2Var);
                return;
            case 3:
                sh2 sh2Var2 = (sh2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                hf2 hf2Var2 = new hf2(j4, sh2Var2.N, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                hf2Var2.Y0 = new eh2(sh2Var2, tLObject3);
                sh2Var2.presentFragment(hf2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                jm3 jm3Var = (jm3) this.d;
                pj7 pj7Var = (pj7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = pj7Var.b;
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
                                ve4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                pl.e3(new im3(jm3Var, b));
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
                pl.e3(new im3(jm3Var, b));
                return;
            case 6:
                jm3 jm3Var2 = (jm3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                im3 im3Var = (im3) this.f;
                ah7.s1(jm3Var2.a).k4(arrayList5, true);
                jm3Var2.h.addAll(arrayList5);
                jm3Var2.f = j6;
                jm3Var2.g = str7;
                jm3Var2.e = TextUtils.isEmpty(str7);
                jm3Var2.d = true;
                im3Var.run();
                return;
            case 7:
                i15 i15Var = (i15) this.d;
                t2b t2bVar2 = (t2b) this.e;
                long j7 = this.b;
                qic qicVar3 = (qic) this.c;
                Context context = (Context) this.f;
                a31 a31Var = i15Var.a2;
                int i5 = 0;
                while (i5 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) pl.U2(i5 == 1 ? qf6.M0(2131749901, str3) : qf6.a0(str3, str3, 2131749897, i15Var.U1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i6 = 0;
                    while (i6 < t2bVar2.l.size() && hashSet.size() < b2) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) t2bVar2.l.get(i6);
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
                        spannableStringBuilder2.append((CharSequence) qf6.a0(null, null, 2131749895, vh3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new pm(document2, a31Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            t2bVar2 = t2bVar2;
                        }
                        t2bVar = t2bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) pl.F2(pl.k2(spannableStringBuilder2, new lg2(i15Var, qicVar3, j7, (byte) 23)), true));
                    } else {
                        t2bVar = t2bVar2;
                        spannableStringBuilder.append((CharSequence) pl.F2(pl.k2(qf6.M0(2131749896, null), new zg1(context, (byte) 2)), true));
                    }
                    a31 a31Var2 = i5 == 0 ? a31Var : i15Var.b2;
                    a31Var2.setText(spannableStringBuilder);
                    a31Var2.setMaxWidth(gk5.a(a31Var2.getText(), a31Var2.getPaint()));
                    i5++;
                    t2bVar2 = t2bVar;
                    b2 = 3;
                    str3 = null;
                }
                return;
            case 8:
                qd qdVar2 = (qd) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                gj7 gj7Var = (gj7) this.f;
                try {
                    qdVar2.dismiss();
                } catch (Exception e3) {
                    ve4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    zz5.y1 = joinaspeers.peers;
                    zz5.A1 = j8;
                    zz5.z1 = SystemClock.elapsedRealtime();
                    int i7 = k5Var.a;
                    zz5.B1 = i7;
                    ah7.s1(i7).d4(joinaspeers.chats, false);
                    ah7.s1(k5Var.a).k4(joinaspeers.users, false);
                    gj7Var.i(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                ah7 ah7Var2 = (ah7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                xg7 xg7Var = (xg7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    ah7Var2.v1.l(j9);
                    return;
                }
                ah7Var2.getClass();
                xg7Var.c = SystemClock.elapsedRealtime();
                xg7Var.d = false;
                xg7Var.a = arrayList6;
                xg7Var.b = num;
                ah7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                ah7 ah7Var3 = (ah7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject5 = (TLObject) this.c;
                long j10 = this.b;
                sm1 sm1Var = (sm1) this.f;
                boolean z3 = tL_error == null && (tLObject5 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = ah7Var3.Z3.edit();
                    ah7Var3.e4(edit, j10, false);
                    edit.putBoolean("dialog_bar_archived" + j10, false);
                    edit.apply();
                    ah7Var3.getNotificationCenter().k(3, new Object[0]);
                    ah7Var3.getNotificationCenter().k(80, Long.valueOf(j10));
                    ah7Var3.i3(ah7Var3.X1(Long.valueOf(j10)), null, true);
                }
                sm1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 11:
                ah7 ah7Var4 = (ah7) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                long j11 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = (TLRPC.TL_messages_getSavedReactionTags) this.f;
                if (tLObject6 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject6;
                    ah7Var4.S4.k(j11, tL_messages_savedReactionsTags);
                    ah7Var4.getNotificationCenter().k(es7.i3, Long.valueOf(j11));
                    ah7Var4.I4(j11, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject6 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tL_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    ah7Var4.S4.k(j11, tL_messages_savedReactionsTags2);
                    ah7Var4.getNotificationCenter().k(es7.i3, Long.valueOf(j11));
                    ah7Var4.I4(j11, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                ms6 ms6Var = (ms6) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (ms6Var.g != null) {
                    try {
                        new File(ms6Var.g).delete();
                    } catch (Exception e4) {
                        ve4.g(e4, true);
                    }
                }
                ms6Var.d = j12;
                ms6Var.g = str8;
                ms6Var.e = null;
                ms6Var.f = null;
                photoViewer.p5.b.setLoading(false);
                hi8 hi8Var = photoViewer.d;
                if (hi8Var != null) {
                    hi8Var.X(photoViewer.O4);
                }
                pg8 pg8Var = photoViewer.h1;
                if (pg8Var != null) {
                    pg8Var.setImage(bitmap);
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
                RectF rectF = ProfileActivity.a7;
                zArr[0] = true;
                pl.r(profileActivity.D5);
                for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                    ((TL_stories.StoryItem) arrayList7.get(i8)).pinned = zArr2[i8];
                }
                profileActivity.getMessagesController().O1().q0(j13, arrayList7, false);
                return;
            case 14:
                dda ddaVar = (dda) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final c56 c56Var = (c56) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                uca ucaVar = new uca(ddaVar);
                ucaVar.b = arrayList8;
                ucaVar.j = j14;
                ucaVar.g = ddaVar.getMessagesController().j1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i9 = 0;
                String str9 = "zip";
                while (i9 < size + 1) {
                    Uri uri2 = i9 == 0 ? uri : (Uri) arrayList8.get(i9 - 1);
                    if (uri2 == null || pl.I1(uri2, b4)) {
                        arrayList = arrayList8;
                        i2 = i9;
                        str = str9;
                        if (i2 == 0) {
                            final byte b5 = 0;
                            pl.e3(new Runnable() { // from class: hca
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    c56 c56Var2 = c56Var;
                                    switch (b6) {
                                        case 0:
                                            c56Var2.run(0L);
                                            break;
                                        case 1:
                                            c56Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, qf6.M0(2131748996, null), 0).show();
                                            c56Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String r = qe4.r(MediaController.y(uri));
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
                                    ve4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    ve4.g(e, z2);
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
                                ve4.g(e, z2);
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
                                    ucaVar.h += length;
                                    if (i2 != 0) {
                                        ucaVar.f.add(q);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b6 = 2;
                                            pl.e3(new Runnable() { // from class: hca
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b62 = b6;
                                                    c56 c56Var2 = c56Var;
                                                    switch (b62) {
                                                        case 0:
                                                            c56Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            c56Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, qf6.M0(2131748996, null), 0).show();
                                                            c56Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        ucaVar.a = q;
                                    }
                                    ucaVar.c.add(q);
                                    hashMap.put(q, ucaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b7 = 1;
                                pl.e3(new Runnable() { // from class: hca
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b7;
                                        c56 c56Var2 = c56Var;
                                        switch (b62) {
                                            case 0:
                                                c56Var2.run(0L);
                                                break;
                                            case 1:
                                                c56Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, qf6.M0(2131748996, null), 0).show();
                                                c56Var2.run(0L);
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
                pl.e3(new ce7((Object) ddaVar, (Object) hashMap, j14, (Object) ucaVar, (Object) c56Var, (byte) 15));
                return;
            case 15:
                dda ddaVar2 = (dda) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                uca ucaVar2 = (uca) this.c;
                c56 c56Var2 = (c56) this.f;
                ddaVar2.y.putAll(hashMap2);
                ddaVar2.E.k(j15, ucaVar2);
                ddaVar2.getFileLoader().i0(ucaVar2.a, false, true, 0L, 67108864, true);
                ddaVar2.getNotificationCenter().k(es7.v1, Long.valueOf(j15));
                c56Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    ve4.g(th9, true);
                    return;
                }
            case 16:
                q0b q0bVar = (q0b) this.d;
                k11 k11Var = (k11) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                k11Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        q0bVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        q0bVar.j().t(qf6.M0(2131743518, null), null).k(false);
                        return;
                    }
                }
                int i10 = q0bVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull Y1 = ah7.s1(i10).Y1(j16);
                    if (Y1 != null) {
                        int max = Math.max(0, Y1.stargifts_count - 1);
                        Y1.stargifts_count = max;
                        if (max <= 0) {
                            Y1.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull N0 = ah7.s1(i10).N0(-j16);
                    if (N0 != null) {
                        int max2 = Math.max(0, N0.stargifts_count - 1);
                        N0.stargifts_count = max2;
                        if (max2 <= 0) {
                            N0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = q0bVar.w2;
                int i11 = q0bVar.a;
                if (savedStarGift2 != null) {
                    c3b v = c3b.v(i11, false);
                    TL_stars.SavedStarGift savedStarGift3 = q0bVar.w2;
                    if (savedStarGift3 != null) {
                        t2b D = v.D(j16, false);
                        if (D != null) {
                            D.n(savedStarGift3);
                        }
                        s2b s2bVar = (s2b) v.K.get(j16);
                        if (s2bVar != null) {
                            ArrayList arrayList9 = s2bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i12 = 0;
                            while (i12 < size2) {
                                Object obj = arrayList9.get(i12);
                                i12++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                t2b e10 = s2bVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.n(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    s2bVar.o(tL_starGiftCollection.collection_id);
                                }
                            }
                            t2b t2bVar3 = s2bVar.g;
                            if (t2bVar3 != null) {
                                t2bVar3.n(savedStarGift3);
                            }
                            if (z4) {
                                s2bVar.j();
                                es7.f(s2bVar.a).k(es7.I3, Long.valueOf(s2bVar.b), s2bVar);
                            }
                        }
                    }
                } else {
                    c3b.v(i11, false).M(j16);
                }
                q0bVar.dismiss();
                pl.e3(new hya((byte) 0));
                return;
            case 17:
                c3b c3bVar = (c3b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                u87 u87Var = (u87) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i13 = c3bVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                ah7.s1(i13).k4(tL_messages_messages.users, false);
                ah7.s1(i13).d4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    u87Var.k = tL_messages_messages.messages.get(0);
                    c3bVar.k0(u87Var, j17, runnable, true);
                    return;
                }
            case 18:
                c3b c3bVar2 = (c3b) this.d;
                jic jicVar = (jic) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (c3bVar2.e) {
                    c3bVar2.e(j18, tLObject9, tL_textWithEntities, jicVar);
                    return;
                } else {
                    c3b.c("NO_BALANCE");
                    jicVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                pl.f3(new x96(profileActivity2, (byte) 29), 200L);
                c41 b0 = c41.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = qf6.M0(2131744750, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = pl.U2(qf6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                a3b a3bVar = (a3b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                ah7 ah7Var5 = (ah7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                a3bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new gc7(ah7Var5, tLObject10, (byte) 7));
                    return;
                }
                if (tL_error3 != null) {
                    a3bVar.b.f((int) (-a3bVar.h), a3bVar.c(), a3bVar.g);
                    es7.f(a3bVar.q.a).k(es7.o1, Long.valueOf(u87.B0(a3bVar.b.k)), Integer.valueOf(a3bVar.b.f1()), a3bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = a3bVar.a.a;
                        cw1 cw1Var = a3bVar.c;
                        if (j21 >= 0) {
                            str2 = mhc.l(cw1Var.getMessagesController().X1(Long.valueOf(a3bVar.a.a)));
                        } else {
                            TLRPC.Chat M02 = cw1Var.getMessagesController().M0(Long.valueOf(-a3bVar.a.a));
                            str2 = M02 == null ? "" : M02.title;
                        }
                        String str12 = str2;
                        Context parentActivity = a3bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.H1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new v4b(parentActivity, a3bVar.c.getResourceProvider(), j20, 5, str12, new z2b(a3bVar, j20, b3), 0L).show();
                    }
                    a3bVar.q.Q(false);
                    a3bVar.q.L();
                    return;
                }
                return;
            case 21:
                w5b w5bVar = (w5b) this.d;
                long j22 = this.b;
                c3b c3bVar3 = (c3b) this.e;
                u87 u87Var2 = (u87) this.c;
                cw1 cw1Var2 = (cw1) this.f;
                zc6 zc6Var = w5bVar.H1;
                long j23 = w5bVar.u1;
                if (zc6Var == null) {
                    a3b c0 = c3bVar3.c0(u87Var2, cw1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        pl.e3(new p2b(w5bVar, c0, b2));
                        return;
                    }
                    return;
                }
                int intValue = zc6Var.a.f(Long.valueOf(j22)).intValue();
                w5bVar.G1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    w5bVar.dismiss();
                    return;
                } else {
                    pl.e3(new g5b(w5bVar, b4));
                    return;
                }
            case 22:
                zac zacVar = (zac) this.d;
                uac uacVar = (uac) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (zacVar) {
                    arrayList2 = uacVar.b;
                    arrayList3 = uacVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i14 = 0; i14 < min; i14++) {
                        ((lic) arrayList3.get(i14)).a((Integer) arrayList2.get(i14), arrayList10.get(i14), uacVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            zacVar.K(j24, false);
                            es7.e().k(es7.S4, 1, qf6.M0(2131743585, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            es7.e().k(es7.S4, 1, qf6.M0(2131743586, null));
                        }
                    }
                    for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                        ((lic) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), null, uacVar.d);
                    }
                }
                synchronized (zacVar) {
                    for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                        zacVar.x.remove(arrayList2.get(i16));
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
                j7d j7dVar = (j7d) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                j7dVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ ce7(ju0 ju0Var, qd qdVar, TLObject tLObject, long j, qic qicVar) {
        this.a = (byte) 1;
        this.d = ju0Var;
        this.e = qdVar;
        this.f = tLObject;
        this.b = j;
        this.c = qicVar;
    }

    public /* synthetic */ ce7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ce7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ce7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ ce7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
