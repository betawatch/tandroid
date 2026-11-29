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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ic7(c0b c0bVar, TLObject tLObject, ye7 ye7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = c0bVar;
        this.c = tLObject;
        this.d = ye7Var;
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
        b8c b8cVar = (b8c) this.d;
        v7c v7cVar = (v7c) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (b8cVar) {
            arrayList = v7cVar.b;
            arrayList2 = v7cVar.d;
            arrayList3 = v7cVar.c;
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
                y7c y7cVar = (y7c) pair.first;
                y7c y7cVar2 = (y7c) pair.second;
                y7c y7cVar3 = new y7c();
                if (y7cVar2 != null && (tL_textWithEntities5 = y7cVar2.a) != null) {
                    y7cVar3.a = tL_textWithEntities5;
                } else if (y7cVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    y7cVar3.a = s6c.M0(y7cVar.a, tL_textWithEntities);
                }
                if (y7cVar.b.size() != (y7cVar2 == null ? 0 : y7cVar2.b.size())) {
                    ArrayList arrayList6 = y7cVar.b;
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
                        y7cVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (y7cVar2 != null) {
                        y7cVar3.b = y7cVar2.b;
                    }
                }
                if (y7cVar2 != null && (tL_textWithEntities3 = y7cVar2.c) != null) {
                    y7cVar3.c = tL_textWithEntities3;
                } else if (y7cVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    y7cVar3.c = s6c.M0(y7cVar.c, tL_textWithEntities2);
                }
                arrayList5.add(y7cVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((mfc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (y7c) arrayList5.get(i13), v7cVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    b8cVar.K(j, false);
                    op7.e().k(op7.S4, 1, nd6.M0(2131743569, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    op7.e().k(op7.S4, 1, nd6.M0(2131743570, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((mfc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, v7cVar.e);
                    }
                    synchronized (b8cVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            b8cVar.x.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (b8cVar) {
            }
        }
        i = 0;
        synchronized (b8cVar) {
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
    
        fd4.g(r0, r5);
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
        vza vzaVar;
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
                ye7 ye7Var = (ye7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                rfc rfcVar = (rfc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                ye7Var.k4(updates.users, false);
                ye7Var.d4(updates.chats, false);
                if (rfcVar != null) {
                    rfcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    jk.f(ye7Var.currentAccount, ye7Var.N0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                ku0 ku0Var = (ku0) this.d;
                ie ieVar = (ie) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                rfc rfcVar2 = (rfc) this.c;
                ieVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    ye7.t1(ku0Var.a).k4(connectedstarrefbots.users, false);
                    for (int i4 = 0; i4 < connectedstarrefbots.connected_bots.size(); i4++) {
                        if (connectedstarrefbots.connected_bots.get(i4).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i4).revoked) {
                            rfcVar2.a(connectedstarrefbots.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                rfcVar2.a(null);
                return;
            case 2:
                hh2 hh2Var = (hh2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                we2 we2Var = new we2(j3, hh2Var.N, null, hh2Var.E, tL_chatBannedRights, str4, 1, true, false, null);
                we2Var.Y0 = new sg2(hh2Var, tLObject2);
                hh2Var.presentFragment(we2Var);
                return;
            case 3:
                hh2 hh2Var2 = (hh2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                we2 we2Var2 = new we2(j4, hh2Var2.N, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                we2Var2.Y0 = new tg2(hh2Var2, tLObject3);
                hh2Var2.presentFragment(we2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                sl3 sl3Var = (sl3) this.d;
                nh7 nh7Var = (nh7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = nh7Var.b;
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
                                fd4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                hm.c3(new rl3(sl3Var, b));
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
                hm.c3(new rl3(sl3Var, b));
                return;
            case 6:
                sl3 sl3Var2 = (sl3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                rl3 rl3Var = (rl3) this.f;
                ye7.t1(sl3Var2.a).k4(arrayList5, true);
                sl3Var2.h.addAll(arrayList5);
                sl3Var2.f = j6;
                sl3Var2.g = str7;
                sl3Var2.e = TextUtils.isEmpty(str7);
                sl3Var2.d = true;
                rl3Var.run();
                return;
            case 7:
                rz4 rz4Var = (rz4) this.d;
                vza vzaVar2 = (vza) this.e;
                long j7 = this.b;
                rfc rfcVar3 = (rfc) this.c;
                Context context = (Context) this.f;
                b31 b31Var = rz4Var.e2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) hm.S2(i6 == 1 ? nd6.M0(2131749877, str3) : nd6.a0(str3, str3, 2131749873, rz4Var.Y1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < vzaVar2.l.size() && hashSet.size() < i3) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) vzaVar2.l.get(i7);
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
                        spannableStringBuilder2.append((CharSequence) nd6.a0(null, null, 2131749871, fh3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new hn(document2, b31Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            vzaVar2 = vzaVar2;
                        }
                        vzaVar = vzaVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) hm.D2(hm.i2(spannableStringBuilder2, new ag2(rz4Var, rfcVar3, j7, (byte) 23)), true));
                    } else {
                        vzaVar = vzaVar2;
                        spannableStringBuilder.append((CharSequence) hm.D2(hm.i2(nd6.M0(2131749872, null), new xg1(context, (byte) 2)), true));
                    }
                    b31 b31Var2 = i6 == 0 ? b31Var : rz4Var.f2;
                    b31Var2.setText(spannableStringBuilder);
                    b31Var2.setMaxWidth(ei5.a(b31Var2.getText(), b31Var2.getPaint()));
                    i6++;
                    vzaVar2 = vzaVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                ie ieVar2 = (ie) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                fh7 fh7Var = (fh7) this.f;
                try {
                    ieVar2.dismiss();
                } catch (Exception e3) {
                    fd4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    xx5.C1 = joinaspeers.peers;
                    xx5.E1 = j8;
                    xx5.D1 = SystemClock.elapsedRealtime();
                    int i8 = k5Var.a;
                    xx5.F1 = i8;
                    ye7.t1(i8).d4(joinaspeers.chats, false);
                    ye7.t1(k5Var.a).k4(joinaspeers.users, false);
                    fh7Var.A(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                ye7 ye7Var2 = (ye7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                ve7 ve7Var = (ve7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    ye7Var2.t1.l(j9);
                    return;
                }
                ye7Var2.getClass();
                ve7Var.c = SystemClock.elapsedRealtime();
                ve7Var.d = false;
                ve7Var.a = arrayList6;
                ve7Var.b = num;
                ye7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                ye7 ye7Var3 = (ye7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject5 = (TLObject) this.c;
                long j10 = this.b;
                pm1 pm1Var = (pm1) this.f;
                boolean z3 = tL_error == null && (tLObject5 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = ye7Var3.X3.edit();
                    ye7Var3.e4(edit, j10, false);
                    edit.putBoolean("dialog_bar_archived" + j10, false);
                    edit.apply();
                    ye7Var3.getNotificationCenter().k(3, new Object[0]);
                    ye7Var3.getNotificationCenter().k(80, Long.valueOf(j10));
                    ye7Var3.j3(ye7Var3.Y1(Long.valueOf(j10)), null, true);
                }
                pm1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 11:
                ye7 ye7Var4 = (ye7) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                long j11 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = (TLRPC.TL_messages_getSavedReactionTags) this.f;
                if (tLObject6 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject6;
                    ye7Var4.R4.k(j11, tL_messages_savedReactionsTags);
                    ye7Var4.getNotificationCenter().k(op7.i3, Long.valueOf(j11));
                    ye7Var4.I4(j11, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject6 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tL_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    ye7Var4.R4.k(j11, tL_messages_savedReactionsTags2);
                    ye7Var4.getNotificationCenter().k(op7.i3, Long.valueOf(j11));
                    ye7Var4.I4(j11, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                lq6 lq6Var = (lq6) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (lq6Var.g != null) {
                    try {
                        new File(lq6Var.g).delete();
                    } catch (Exception e4) {
                        fd4.g(e4, true);
                    }
                }
                lq6Var.d = j12;
                lq6Var.g = str8;
                lq6Var.e = null;
                lq6Var.f = null;
                photoViewer.p5.b.setLoading(false);
                of8 of8Var = photoViewer.d;
                if (of8Var != null) {
                    of8Var.X(photoViewer.O4);
                }
                wd8 wd8Var = photoViewer.h1;
                if (wd8Var != null) {
                    wd8Var.setImage(bitmap);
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
                RectF rectF = ProfileActivity.e7;
                zArr[0] = true;
                hm.r(profileActivity.I5);
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    ((TL_stories.StoryItem) arrayList7.get(i9)).pinned = zArr2[i9];
                }
                profileActivity.getMessagesController().P1().q0(j13, arrayList7, false);
                return;
            case 14:
                jaa jaaVar = (jaa) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final b36 b36Var = (b36) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                aaa aaaVar = new aaa(jaaVar);
                aaaVar.b = arrayList8;
                aaaVar.j = j14;
                aaaVar.g = jaaVar.getMessagesController().k1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i10 = 0;
                String str9 = "zip";
                while (i10 < size + 1) {
                    Uri uri2 = i10 == 0 ? uri : (Uri) arrayList8.get(i10 - 1);
                    if (uri2 == null || hm.G1(uri2, b4)) {
                        arrayList = arrayList8;
                        i2 = i10;
                        str = str9;
                        if (i2 == 0) {
                            final byte b5 = 0;
                            hm.c3(new Runnable() { // from class: o9a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    b36 b36Var2 = b36Var;
                                    switch (b6) {
                                        case 0:
                                            b36Var2.run(0L);
                                            break;
                                        case 1:
                                            b36Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, nd6.M0(2131748972, null), 0).show();
                                            b36Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String q = ad4.q(MediaController.y(uri));
                        String str10 = (q == null || !q.endsWith(".zip")) ? "txt" : str9;
                        String q2 = MediaController.q(-1L, uri2, str10);
                        if (str9.equals(str10)) {
                            File file = new File(q2);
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
                                                    File r = MediaController.r(name);
                                                    q2 = r.getAbsolutePath();
                                                    FileOutputStream fileOutputStream = new FileOutputStream(r);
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
                                    fd4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    fd4.g(e, z2);
                                    file.delete();
                                    if (q2 != null) {
                                    }
                                    i10 = i2 + 1;
                                    str9 = str;
                                    arrayList8 = arrayList;
                                    b4 = 0;
                                }
                                file.delete();
                                if (q2 != null) {
                                }
                                i10 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b4 = 0;
                            } catch (Exception e9) {
                                e = e9;
                                z2 = true;
                                fd4.g(e, z2);
                                file.delete();
                                if (q2 != null) {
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
                        if (q2 != null) {
                            str = str9;
                        } else {
                            File file2 = new File(q2);
                            if (file2.exists()) {
                                long length = file2.length();
                                if (length != 0) {
                                    str = str9;
                                    aaaVar.h += length;
                                    if (i2 != 0) {
                                        aaaVar.f.add(q2);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b6 = 2;
                                            hm.c3(new Runnable() { // from class: o9a
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b62 = b6;
                                                    b36 b36Var2 = b36Var;
                                                    switch (b62) {
                                                        case 0:
                                                            b36Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            b36Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, nd6.M0(2131748972, null), 0).show();
                                                            b36Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        aaaVar.a = q2;
                                    }
                                    aaaVar.c.add(q2);
                                    hashMap.put(q2, aaaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b7 = 1;
                                hm.c3(new Runnable() { // from class: o9a
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b7;
                                        b36 b36Var2 = b36Var;
                                        switch (b62) {
                                            case 0:
                                                b36Var2.run(0L);
                                                break;
                                            case 1:
                                                b36Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, nd6.M0(2131748972, null), 0).show();
                                                b36Var2.run(0L);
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
                hm.c3(new ic7((Object) jaaVar, (Object) hashMap, j14, (Object) aaaVar, (Object) b36Var, (byte) 15));
                return;
            case 15:
                jaa jaaVar2 = (jaa) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                aaa aaaVar2 = (aaa) this.c;
                b36 b36Var2 = (b36) this.f;
                jaaVar2.y.putAll(hashMap2);
                jaaVar2.E.k(j15, aaaVar2);
                jaaVar2.getFileLoader().g0(aaaVar2.a, false, true, 0L, 67108864, true);
                jaaVar2.getNotificationCenter().k(op7.v1, Long.valueOf(j15));
                b36Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    fd4.g(th9, true);
                    return;
                }
            case 16:
                sxa sxaVar = (sxa) this.d;
                l11 l11Var = (l11) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                l11Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        sxaVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        sxaVar.j().t(nd6.M0(2131743502, null), null).k(false);
                        return;
                    }
                }
                int i11 = sxaVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull Z1 = ye7.t1(i11).Z1(j16);
                    if (Z1 != null) {
                        int max = Math.max(0, Z1.stargifts_count - 1);
                        Z1.stargifts_count = max;
                        if (max <= 0) {
                            Z1.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull O0 = ye7.t1(i11).O0(-j16);
                    if (O0 != null) {
                        int max2 = Math.max(0, O0.stargifts_count - 1);
                        O0.stargifts_count = max2;
                        if (max2 <= 0) {
                            O0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = sxaVar.A2;
                int i12 = sxaVar.a;
                if (savedStarGift2 != null) {
                    e0b v = e0b.v(i12, false);
                    TL_stars.SavedStarGift savedStarGift3 = sxaVar.A2;
                    if (savedStarGift3 != null) {
                        vza D = v.D(j16, false);
                        if (D != null) {
                            D.m(savedStarGift3);
                        }
                        uza uzaVar = (uza) v.K.get(j16);
                        if (uzaVar != null) {
                            ArrayList arrayList9 = uzaVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                vza e10 = uzaVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.m(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    uzaVar.n(tL_starGiftCollection.collection_id);
                                }
                            }
                            vza vzaVar3 = uzaVar.g;
                            if (vzaVar3 != null) {
                                vzaVar3.m(savedStarGift3);
                            }
                            if (z4) {
                                uzaVar.j();
                                op7.f(uzaVar.a).k(op7.I3, Long.valueOf(uzaVar.b), uzaVar);
                            }
                        }
                    }
                } else {
                    e0b.v(i12, false).M(j16);
                }
                sxaVar.dismiss();
                hm.c3(new jva((byte) 0));
                return;
            case 17:
                e0b e0bVar = (e0b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                s67 s67Var = (s67) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = e0bVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                ye7.t1(i14).k4(tL_messages_messages.users, false);
                ye7.t1(i14).d4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    s67Var.k = tL_messages_messages.messages.get(0);
                    e0bVar.k0(s67Var, j17, runnable, true);
                    return;
                }
            case 18:
                e0b e0bVar2 = (e0b) this.d;
                kfc kfcVar = (kfc) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (e0bVar2.e) {
                    e0bVar2.e(j18, tLObject9, tL_textWithEntities, kfcVar);
                    return;
                } else {
                    e0b.c("NO_BALANCE");
                    kfcVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                hm.d3(new fw8(profileActivity2, b2), 200L);
                d41 b0 = d41.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = nd6.M0(2131744734, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = hm.S2(nd6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                c0b c0bVar = (c0b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                ye7 ye7Var5 = (ye7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                c0bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.c(new fa7(ye7Var5, tLObject10, (byte) 7));
                    return;
                }
                if (tL_error3 != null) {
                    c0bVar.b.f((int) (-c0bVar.h), c0bVar.c(), c0bVar.g);
                    op7.f(c0bVar.q.a).k(op7.o1, Long.valueOf(s67.B0(c0bVar.b.k)), Integer.valueOf(c0bVar.b.e1()), c0bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = c0bVar.a.a;
                        zv1 zv1Var = c0bVar.c;
                        if (j21 >= 0) {
                            str2 = nec.l(zv1Var.getMessagesController().Y1(Long.valueOf(c0bVar.a.a)));
                        } else {
                            TLRPC.Chat N0 = zv1Var.getMessagesController().N0(Long.valueOf(-c0bVar.a.a));
                            str2 = N0 == null ? "" : N0.title;
                        }
                        String str12 = str2;
                        Context parentActivity = c0bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.H1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new x1b(parentActivity, c0bVar.c.getResourceProvider(), j20, 5, str12, new b0b(c0bVar, j20, b3), 0L).show();
                    }
                    c0bVar.q.Q(false);
                    c0bVar.q.L();
                    return;
                }
                return;
            case 21:
                y2b y2bVar = (y2b) this.d;
                long j22 = this.b;
                e0b e0bVar3 = (e0b) this.e;
                s67 s67Var2 = (s67) this.c;
                zv1 zv1Var2 = (zv1) this.f;
                xa6 xa6Var = y2bVar.L1;
                long j23 = y2bVar.y1;
                if (xa6Var == null) {
                    c0b c0 = e0bVar3.c0(s67Var2, zv1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        hm.c3(new naa((Object) y2bVar, (Object) c0, (byte) 29));
                        return;
                    }
                    return;
                }
                int intValue = xa6Var.a.f(Long.valueOf(j22)).intValue();
                y2bVar.K1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    y2bVar.dismiss();
                    return;
                } else {
                    hm.c3(new i2b(y2bVar, b4));
                    return;
                }
            case 22:
                b8c b8cVar = (b8c) this.d;
                w7c w7cVar = (w7c) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (b8cVar) {
                    arrayList2 = w7cVar.b;
                    arrayList3 = w7cVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((mfc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), w7cVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            b8cVar.K(j24, false);
                            op7.e().k(op7.S4, 1, nd6.M0(2131743569, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            op7.e().k(op7.S4, 1, nd6.M0(2131743570, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((mfc) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, w7cVar.d);
                    }
                }
                synchronized (b8cVar) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        b8cVar.x.remove(arrayList2.get(i17));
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
                y3d y3dVar = (y3d) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                y3dVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ ic7(ku0 ku0Var, ie ieVar, TLObject tLObject, long j, rfc rfcVar) {
        this.a = (byte) 1;
        this.d = ku0Var;
        this.e = ieVar;
        this.f = tLObject;
        this.b = j;
        this.c = rfcVar;
    }

    public /* synthetic */ ic7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ic7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ic7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ ic7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
