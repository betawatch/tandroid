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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nc7(c1b c1bVar, TLObject tLObject, ef7 ef7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = c1bVar;
        this.c = tLObject;
        this.d = ef7Var;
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
        y8c y8cVar = (y8c) this.d;
        s8c s8cVar = (s8c) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (y8cVar) {
            arrayList = s8cVar.b;
            arrayList2 = s8cVar.d;
            arrayList3 = s8cVar.c;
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
                v8c v8cVar = (v8c) pair.first;
                v8c v8cVar2 = (v8c) pair.second;
                v8c v8cVar3 = new v8c();
                if (v8cVar2 != null && (tL_textWithEntities5 = v8cVar2.a) != null) {
                    v8cVar3.a = tL_textWithEntities5;
                } else if (v8cVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    v8cVar3.a = p7c.M0(v8cVar.a, tL_textWithEntities);
                }
                if (v8cVar.b.size() != (v8cVar2 == null ? 0 : v8cVar2.b.size())) {
                    ArrayList arrayList6 = v8cVar.b;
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
                        v8cVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (v8cVar2 != null) {
                        v8cVar3.b = v8cVar2.b;
                    }
                }
                if (v8cVar2 != null && (tL_textWithEntities3 = v8cVar2.c) != null) {
                    v8cVar3.c = tL_textWithEntities3;
                } else if (v8cVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    v8cVar3.c = p7c.M0(v8cVar.c, tL_textWithEntities2);
                }
                arrayList5.add(v8cVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((igc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (v8c) arrayList5.get(i13), s8cVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    y8cVar.K(j, false);
                    lq7.e().k(lq7.S4, 1, xd6.M0(2131743593, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    lq7.e().k(lq7.S4, 1, xd6.M0(2131743594, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((igc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, s8cVar.e);
                    }
                    synchronized (y8cVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            y8cVar.x.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (y8cVar) {
            }
        }
        i = 0;
        synchronized (y8cVar) {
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
    
        ed4.g(r0, r5);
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
        v0b v0bVar;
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
        int i3 = 3;
        byte b2 = 2;
        String str3 = null;
        byte b3 = 1;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                ef7 ef7Var = (ef7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                ngc ngcVar = (ngc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                ef7Var.j4(updates.users, false);
                ef7Var.c4(updates.chats, false);
                if (ngcVar != null) {
                    ngcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    jj.f(ef7Var.currentAccount, ef7Var.M0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                kt0 kt0Var = (kt0) this.d;
                id idVar = (id) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                ngc ngcVar2 = (ngc) this.c;
                idVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    ef7.s1(kt0Var.a).j4(connectedstarrefbots.users, false);
                    for (int i4 = 0; i4 < connectedstarrefbots.connected_bots.size(); i4++) {
                        if (connectedstarrefbots.connected_bots.get(i4).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i4).revoked) {
                            ngcVar2.a(connectedstarrefbots.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                ngcVar2.a(null);
                return;
            case 2:
                lg2 lg2Var = (lg2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                zd2 zd2Var = new zd2(j3, lg2Var.N, null, lg2Var.E, tL_chatBannedRights, str4, 1, true, false, null);
                zd2Var.Y0 = new wf2(lg2Var, tLObject2);
                lg2Var.presentFragment(zd2Var);
                return;
            case 3:
                lg2 lg2Var2 = (lg2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                zd2 zd2Var2 = new zd2(j4, lg2Var2.N, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                zd2Var2.Y0 = new xf2(lg2Var2, tLObject3);
                lg2Var2.presentFragment(zd2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                xk3 xk3Var = (xk3) this.d;
                uh7 uh7Var = (uh7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = uh7Var.b;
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
                                ed4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                hl.d3(new wk3(xk3Var, b));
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
                hl.d3(new wk3(xk3Var, b));
                return;
            case 6:
                xk3 xk3Var2 = (xk3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                wk3 wk3Var = (wk3) this.f;
                ef7.s1(xk3Var2.a).j4(arrayList5, true);
                xk3Var2.h.addAll(arrayList5);
                xk3Var2.f = j6;
                xk3Var2.g = str7;
                xk3Var2.e = TextUtils.isEmpty(str7);
                xk3Var2.d = true;
                wk3Var.run();
                return;
            case 7:
                qz4 qz4Var = (qz4) this.d;
                v0b v0bVar2 = (v0b) this.e;
                long j7 = this.b;
                ngc ngcVar3 = (ngc) this.c;
                Context context = (Context) this.f;
                c21 c21Var = qz4Var.e2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) hl.T2(i6 == 1 ? xd6.M0(2131749901, str3) : xd6.a0(str3, str3, 2131749897, qz4Var.Y1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < v0bVar2.l.size() && hashSet.size() < i3) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) v0bVar2.l.get(i7);
                        if (savedStarGift == null || (starGift = savedStarGift.gift) == null || (document = starGift.getDocument()) == null) {
                            i = i7;
                        } else {
                            i = i7;
                            if (!hashSet.contains(Long.valueOf(document.id))) {
                                hashSet2.add(document);
                                hashSet.add(Long.valueOf(document.id));
                            }
                        }
                        i7 = i + 1;
                        i3 = 3;
                    }
                    if (hashSet2.size() > 0) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        spannableStringBuilder2.append((CharSequence) xd6.a0(null, null, 2131749895, ig3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new hm(document2, c21Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            v0bVar2 = v0bVar2;
                        }
                        v0bVar = v0bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) hl.E2(hl.j2(spannableStringBuilder2, new ef2(qz4Var, ngcVar3, j7, (byte) 23)), true));
                    } else {
                        v0bVar = v0bVar2;
                        spannableStringBuilder.append((CharSequence) hl.E2(hl.j2(xd6.M0(2131749896, null), new zf1(context, (byte) 2)), true));
                    }
                    c21 c21Var2 = i6 == 0 ? c21Var : qz4Var.f2;
                    c21Var2.setText(spannableStringBuilder);
                    c21Var2.setMaxWidth(ni5.a(c21Var2.getText(), c21Var2.getPaint()));
                    i6++;
                    v0bVar2 = v0bVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                id idVar2 = (id) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                mh7 mh7Var = (mh7) this.f;
                try {
                    idVar2.dismiss();
                } catch (Exception e3) {
                    ed4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    fy5.C1 = joinaspeers.peers;
                    fy5.E1 = j8;
                    fy5.D1 = SystemClock.elapsedRealtime();
                    int i8 = k5Var.a;
                    fy5.F1 = i8;
                    ef7.s1(i8).c4(joinaspeers.chats, false);
                    ef7.s1(k5Var.a).j4(joinaspeers.users, false);
                    mh7Var.A(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                ef7 ef7Var2 = (ef7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                bf7 bf7Var = (bf7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    ef7Var2.t1.l(j9);
                    return;
                }
                ef7Var2.getClass();
                bf7Var.c = SystemClock.elapsedRealtime();
                bf7Var.d = false;
                bf7Var.a = arrayList6;
                bf7Var.b = num;
                ef7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                ef7 ef7Var3 = (ef7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject5 = (TLObject) this.c;
                long j10 = this.b;
                rl1 rl1Var = (rl1) this.f;
                boolean z3 = tL_error == null && (tLObject5 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = ef7Var3.X3.edit();
                    ef7Var3.d4(edit, j10, false);
                    edit.putBoolean("dialog_bar_archived" + j10, false);
                    edit.apply();
                    ef7Var3.getNotificationCenter().k(3, new Object[0]);
                    ef7Var3.getNotificationCenter().k(80, Long.valueOf(j10));
                    ef7Var3.i3(ef7Var3.X1(Long.valueOf(j10)), null, true);
                }
                rl1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 11:
                ef7 ef7Var4 = (ef7) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                long j11 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = (TLRPC.TL_messages_getSavedReactionTags) this.f;
                if (tLObject6 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject6;
                    ef7Var4.Q4.k(j11, tL_messages_savedReactionsTags);
                    ef7Var4.getNotificationCenter().k(lq7.i3, Long.valueOf(j11));
                    ef7Var4.H4(j11, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject6 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tL_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    ef7Var4.Q4.k(j11, tL_messages_savedReactionsTags2);
                    ef7Var4.getNotificationCenter().k(lq7.i3, Long.valueOf(j11));
                    ef7Var4.H4(j11, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                uq6 uq6Var = (uq6) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (uq6Var.g != null) {
                    try {
                        new File(uq6Var.g).delete();
                    } catch (Exception e4) {
                        ed4.g(e4, true);
                    }
                }
                uq6Var.d = j12;
                uq6Var.g = str8;
                uq6Var.e = null;
                uq6Var.f = null;
                photoViewer.p5.b.setLoading(false);
                mg8 mg8Var = photoViewer.d;
                if (mg8Var != null) {
                    mg8Var.X(photoViewer.O4);
                }
                ue8 ue8Var = photoViewer.h1;
                if (ue8Var != null) {
                    ue8Var.setImage(bitmap);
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
                hl.r(profileActivity.D5);
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    ((TL_stories.StoryItem) arrayList7.get(i9)).pinned = zArr2[i9];
                }
                profileActivity.getMessagesController().O1().q0(j13, arrayList7, false);
                return;
            case 14:
                kba kbaVar = (kba) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final j36 j36Var = (j36) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                bba bbaVar = new bba(kbaVar);
                bbaVar.b = arrayList8;
                bbaVar.j = j14;
                bbaVar.g = kbaVar.getMessagesController().j1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i10 = 0;
                String str9 = "zip";
                while (i10 < size + 1) {
                    Uri uri2 = i10 == 0 ? uri : (Uri) arrayList8.get(i10 - 1);
                    if (uri2 == null || hl.H1(uri2, b4)) {
                        arrayList = arrayList8;
                        i2 = i10;
                        str = str9;
                        if (i2 == 0) {
                            final byte b5 = 0;
                            hl.d3(new Runnable() { // from class: oaa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    j36 j36Var2 = j36Var;
                                    switch (b6) {
                                        case 0:
                                            j36Var2.run(0L);
                                            break;
                                        case 1:
                                            j36Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, xd6.M0(2131748996, null), 0).show();
                                            j36Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String r = zc4.r(MediaController.y(uri));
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
                                                    File r2 = MediaController.r(name);
                                                    q = r2.getAbsolutePath();
                                                    FileOutputStream fileOutputStream = new FileOutputStream(r2);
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
                                    ed4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    ed4.g(e, z2);
                                    file.delete();
                                    if (q != null) {
                                    }
                                    i10 = i2 + 1;
                                    str9 = str;
                                    arrayList8 = arrayList;
                                    b4 = 0;
                                }
                                file.delete();
                                if (q != null) {
                                }
                                i10 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b4 = 0;
                            } catch (Exception e9) {
                                e = e9;
                                z2 = true;
                                ed4.g(e, z2);
                                file.delete();
                                if (q != null) {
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
                        if (q != null) {
                            str = str9;
                        } else {
                            File file2 = new File(q);
                            if (file2.exists()) {
                                long length = file2.length();
                                if (length != 0) {
                                    str = str9;
                                    bbaVar.h += length;
                                    if (i2 != 0) {
                                        bbaVar.f.add(q);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b6 = 2;
                                            hl.d3(new Runnable() { // from class: oaa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b62 = b6;
                                                    j36 j36Var2 = j36Var;
                                                    switch (b62) {
                                                        case 0:
                                                            j36Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            j36Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, xd6.M0(2131748996, null), 0).show();
                                                            j36Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        bbaVar.a = q;
                                    }
                                    bbaVar.c.add(q);
                                    hashMap.put(q, bbaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b7 = 1;
                                hl.d3(new Runnable() { // from class: oaa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b7;
                                        j36 j36Var2 = j36Var;
                                        switch (b62) {
                                            case 0:
                                                j36Var2.run(0L);
                                                break;
                                            case 1:
                                                j36Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, xd6.M0(2131748996, null), 0).show();
                                                j36Var2.run(0L);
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
                hl.d3(new nc7((Object) kbaVar, (Object) hashMap, j14, (Object) bbaVar, (Object) j36Var, (byte) 15));
                return;
            case 15:
                kba kbaVar2 = (kba) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                bba bbaVar2 = (bba) this.c;
                j36 j36Var2 = (j36) this.f;
                kbaVar2.y.putAll(hashMap2);
                kbaVar2.E.k(j15, bbaVar2);
                kbaVar2.getFileLoader().h0(bbaVar2.a, false, true, 0L, 67108864, true);
                kbaVar2.getNotificationCenter().k(lq7.v1, Long.valueOf(j15));
                j36Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    ed4.g(th9, true);
                    return;
                }
            case 16:
                sya syaVar = (sya) this.d;
                m01 m01Var = (m01) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                m01Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        syaVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        syaVar.j().t(xd6.M0(2131743526, null), null).k(false);
                        return;
                    }
                }
                int i11 = syaVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull Y1 = ef7.s1(i11).Y1(j16);
                    if (Y1 != null) {
                        int max = Math.max(0, Y1.stargifts_count - 1);
                        Y1.stargifts_count = max;
                        if (max <= 0) {
                            Y1.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull N0 = ef7.s1(i11).N0(-j16);
                    if (N0 != null) {
                        int max2 = Math.max(0, N0.stargifts_count - 1);
                        N0.stargifts_count = max2;
                        if (max2 <= 0) {
                            N0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = syaVar.A2;
                int i12 = syaVar.a;
                if (savedStarGift2 != null) {
                    e1b v = e1b.v(i12, false);
                    TL_stars.SavedStarGift savedStarGift3 = syaVar.A2;
                    if (savedStarGift3 != null) {
                        v0b D = v.D(j16, false);
                        if (D != null) {
                            D.m(savedStarGift3);
                        }
                        t0b t0bVar = (t0b) v.K.get(j16);
                        if (t0bVar != null) {
                            ArrayList arrayList9 = t0bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                v0b e10 = t0bVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.m(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    t0bVar.n(tL_starGiftCollection.collection_id);
                                }
                            }
                            v0b v0bVar3 = t0bVar.g;
                            if (v0bVar3 != null) {
                                v0bVar3.m(savedStarGift3);
                            }
                            if (z4) {
                                t0bVar.j();
                                lq7.f(t0bVar.a).k(lq7.I3, Long.valueOf(t0bVar.b), t0bVar);
                            }
                        }
                    }
                } else {
                    e1b.v(i12, false).M(j16);
                }
                syaVar.dismiss();
                hl.d3(new jwa((byte) 0));
                return;
            case 17:
                e1b e1bVar = (e1b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                a77 a77Var = (a77) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = e1bVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                ef7.s1(i14).j4(tL_messages_messages.users, false);
                ef7.s1(i14).c4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    a77Var.k = tL_messages_messages.messages.get(0);
                    e1bVar.k0(a77Var, j17, runnable, true);
                    return;
                }
            case 18:
                e1b e1bVar2 = (e1b) this.d;
                ggc ggcVar = (ggc) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (e1bVar2.e) {
                    e1bVar2.e(j18, tLObject9, tL_textWithEntities, ggcVar);
                    return;
                } else {
                    e1b.c("NO_BALANCE");
                    ggcVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                hl.e3(new ty8(profileActivity2, b3), 200L);
                e31 b0 = e31.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = xd6.M0(2131744758, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = hl.T2(xd6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                c1b c1bVar = (c1b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                ef7 ef7Var5 = (ef7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                c1bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.c(new la7(ef7Var5, tLObject10, (byte) 7));
                    return;
                }
                if (tL_error3 != null) {
                    c1bVar.b.f((int) (-c1bVar.h), c1bVar.c(), c1bVar.g);
                    lq7.f(c1bVar.q.a).k(lq7.o1, Long.valueOf(a77.B0(c1bVar.b.k)), Integer.valueOf(c1bVar.b.e1()), c1bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = c1bVar.a.a;
                        cv1 cv1Var = c1bVar.c;
                        if (j21 >= 0) {
                            str2 = jfc.l(cv1Var.getMessagesController().X1(Long.valueOf(c1bVar.a.a)));
                        } else {
                            TLRPC.Chat M02 = cv1Var.getMessagesController().M0(Long.valueOf(-c1bVar.a.a));
                            str2 = M02 == null ? "" : M02.title;
                        }
                        String str12 = str2;
                        Context parentActivity = c1bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.H1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new x2b(parentActivity, c1bVar.c.getResourceProvider(), j20, 5, str12, new b1b(c1bVar, j20, b3), 0L).show();
                    }
                    c1bVar.q.Q(false);
                    c1bVar.q.L();
                    return;
                }
                return;
            case 21:
                y3b y3bVar = (y3b) this.d;
                long j22 = this.b;
                e1b e1bVar3 = (e1b) this.e;
                a77 a77Var2 = (a77) this.c;
                cv1 cv1Var2 = (cv1) this.f;
                fb6 fb6Var = y3bVar.L1;
                long j23 = y3bVar.y1;
                if (fb6Var == null) {
                    c1b c0 = e1bVar3.c0(a77Var2, cv1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        hl.d3(new u0b(y3bVar, c0, b2));
                        return;
                    }
                    return;
                }
                int intValue = fb6Var.a.f(Long.valueOf(j22)).intValue();
                y3bVar.K1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    y3bVar.dismiss();
                    return;
                } else {
                    hl.d3(new i3b(y3bVar, b4));
                    return;
                }
            case 22:
                y8c y8cVar = (y8c) this.d;
                t8c t8cVar = (t8c) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (y8cVar) {
                    arrayList2 = t8cVar.b;
                    arrayList3 = t8cVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((igc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), t8cVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            y8cVar.K(j24, false);
                            lq7.e().k(lq7.S4, 1, xd6.M0(2131743593, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            lq7.e().k(lq7.S4, 1, xd6.M0(2131743594, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((igc) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, t8cVar.d);
                    }
                }
                synchronized (y8cVar) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        y8cVar.x.remove(arrayList2.get(i17));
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
                f5d f5dVar = (f5d) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                f5dVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ nc7(kt0 kt0Var, id idVar, TLObject tLObject, long j, ngc ngcVar) {
        this.a = (byte) 1;
        this.d = kt0Var;
        this.e = idVar;
        this.f = tLObject;
        this.b = j;
        this.c = ngcVar;
    }

    public /* synthetic */ nc7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ nc7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ nc7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ nc7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
