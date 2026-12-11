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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tf7(m5b m5bVar, TLObject tLObject, li7 li7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = m5bVar;
        this.c = tLObject;
        this.d = li7Var;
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
        hdc hdcVar = (hdc) this.d;
        bdc bdcVar = (bdc) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (hdcVar) {
            arrayList = bdcVar.b;
            arrayList2 = bdcVar.d;
            arrayList3 = bdcVar.c;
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
                edc edcVar = (edc) pair.first;
                edc edcVar2 = (edc) pair.second;
                edc edcVar3 = new edc();
                if (edcVar2 != null && (tL_textWithEntities5 = edcVar2.a) != null) {
                    edcVar3.a = tL_textWithEntities5;
                } else if (edcVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    edcVar3.a = xbc.H0(edcVar.a, tL_textWithEntities);
                }
                if (edcVar.b.size() != (edcVar2 == null ? 0 : edcVar2.b.size())) {
                    ArrayList arrayList6 = edcVar.b;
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
                        edcVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (edcVar2 != null) {
                        edcVar3.b = edcVar2.b;
                    }
                }
                if (edcVar2 != null && (tL_textWithEntities3 = edcVar2.c) != null) {
                    edcVar3.c = tL_textWithEntities3;
                } else if (edcVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    edcVar3.c = xbc.H0(edcVar.c, tL_textWithEntities2);
                }
                arrayList5.add(edcVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((skc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (edc) arrayList5.get(i13), bdcVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    hdcVar.L(j, false);
                    ru7.e().k(ru7.U4, 1, jh6.M0(2131743520, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    ru7.e().k(ru7.U4, 1, jh6.M0(2131743521, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((skc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, bdcVar.e);
                    }
                    synchronized (hdcVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            hdcVar.y.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (hdcVar) {
            }
        }
        i = 0;
        synchronized (hdcVar) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:193|(6:194|195|196|197|(1:(2:283|284)(3:199|(3:280|281|282)(5:201|202|(1:204)|205|(4:210|211|212|(4:213|214|215|(4:217|218|219|221)(2:271|272)))(2:207|208))|209))|273)|(3:274|275|276)|233|234) */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03aa, code lost:
    
        if (r2.collection_id.contains(java.lang.Integer.valueOf(r10.collection_id)) != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0585, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0586, code lost:
    
        lf4.g(r0, r5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x09f5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        byte b;
        f5b f5bVar;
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
        String str3 = null;
        byte b2 = 1;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                li7 li7Var = (li7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                xkc xkcVar = (xkc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                li7Var.k4(updates.users, false);
                li7Var.d4(updates.chats, false);
                if (xkcVar != null) {
                    xkcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    ck.f(li7Var.currentAccount, li7Var.M0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                tu0 tu0Var = (tu0) this.d;
                ce ceVar = (ce) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                xkc xkcVar2 = (xkc) this.c;
                ceVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    li7.s1(tu0Var.a).k4(connectedstarrefbots.users, false);
                    for (int i4 = 0; i4 < connectedstarrefbots.connected_bots.size(); i4++) {
                        if (connectedstarrefbots.connected_bots.get(i4).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i4).revoked) {
                            xkcVar2.a(connectedstarrefbots.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                xkcVar2.a(null);
                return;
            case 2:
                zh2 zh2Var = (zh2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                of2 of2Var = new of2(j3, zh2Var.N, null, zh2Var.E, tL_chatBannedRights, str4, 1, true, false, null);
                of2Var.Y0 = new kh2(zh2Var, tLObject2);
                zh2Var.presentFragment(of2Var);
                return;
            case 3:
                zh2 zh2Var2 = (zh2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                of2 of2Var2 = new of2(j4, zh2Var2.N, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                of2Var2.Y0 = new lh2(zh2Var2, tLObject3);
                zh2Var2.presentFragment(of2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                rm3 rm3Var = (rm3) this.d;
                zk7 zk7Var = (zk7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = zk7Var.b;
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
                                lf4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                am.f3(new qm3(rm3Var, b));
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
                am.f3(new qm3(rm3Var, b));
                return;
            case 6:
                rm3 rm3Var2 = (rm3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                qm3 qm3Var = (qm3) this.f;
                li7.s1(rm3Var2.a).k4(arrayList5, true);
                rm3Var2.h.addAll(arrayList5);
                rm3Var2.f = j6;
                rm3Var2.g = str7;
                rm3Var2.e = TextUtils.isEmpty(str7);
                rm3Var2.d = true;
                qm3Var.run();
                return;
            case 7:
                a35 a35Var = (a35) this.d;
                f5b f5bVar2 = (f5b) this.e;
                long j7 = this.b;
                xkc xkcVar3 = (xkc) this.c;
                Context context = (Context) this.f;
                k31 k31Var = a35Var.a2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) am.V2(i6 == 1 ? jh6.M0(2131749904, str3) : jh6.a0(str3, str3, 2131749900, a35Var.U1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < f5bVar2.l.size() && hashSet.size() < i3) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) f5bVar2.l.get(i7);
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
                        spannableStringBuilder2.append((CharSequence) jh6.a0(null, null, 2131749898, fi3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new an(document2, k31Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            f5bVar2 = f5bVar2;
                        }
                        f5bVar = f5bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) am.G2(am.l2(spannableStringBuilder2, new sg2(a35Var, xkcVar3, j7, (byte) 23)), true));
                    } else {
                        f5bVar = f5bVar2;
                        spannableStringBuilder.append((CharSequence) am.G2(am.l2(jh6.M0(2131749899, null), new gh1(context, (byte) 2)), true));
                    }
                    k31 k31Var2 = i6 == 0 ? k31Var : a35Var.b2;
                    k31Var2.setText(spannableStringBuilder);
                    k31Var2.setMaxWidth(xl5.a(k31Var2.getText(), k31Var2.getPaint()));
                    i6++;
                    f5bVar2 = f5bVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                ce ceVar2 = (ce) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                qk7 qk7Var = (qk7) this.f;
                try {
                    ceVar2.dismiss();
                } catch (Exception e3) {
                    lf4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    p16.y1 = joinaspeers.peers;
                    p16.A1 = j8;
                    p16.z1 = SystemClock.elapsedRealtime();
                    int i8 = k5Var.a;
                    p16.B1 = i8;
                    li7.s1(i8).d4(joinaspeers.chats, false);
                    li7.s1(k5Var.a).k4(joinaspeers.users, false);
                    qk7Var.f(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                li7 li7Var2 = (li7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                ii7 ii7Var = (ii7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    li7Var2.v1.l(j9);
                    return;
                }
                li7Var2.getClass();
                ii7Var.c = SystemClock.elapsedRealtime();
                ii7Var.d = false;
                ii7Var.a = arrayList6;
                ii7Var.b = num;
                li7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                li7 li7Var3 = (li7) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                long j10 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = (TLRPC.TL_messages_getSavedReactionTags) this.f;
                if (tLObject5 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject5;
                    li7Var3.U4.k(j10, tL_messages_savedReactionsTags);
                    li7Var3.getNotificationCenter().k(ru7.k3, Long.valueOf(j10));
                    li7Var3.I4(j10, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject5 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tL_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    li7Var3.U4.k(j10, tL_messages_savedReactionsTags2);
                    li7Var3.getNotificationCenter().k(ru7.k3, Long.valueOf(j10));
                    li7Var3.I4(j10, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 11:
                li7 li7Var4 = (li7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject6 = (TLObject) this.c;
                long j11 = this.b;
                zm1 zm1Var = (zm1) this.f;
                boolean z3 = tL_error == null && (tLObject6 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = li7Var4.Z3.edit();
                    li7Var4.e4(edit, j11, false);
                    edit.putBoolean("dialog_bar_archived" + j11, false);
                    edit.apply();
                    li7Var4.getNotificationCenter().k(3, new Object[0]);
                    li7Var4.getNotificationCenter().k(82, Long.valueOf(j11));
                    li7Var4.i3(li7Var4.X1(Long.valueOf(j11)), null, true);
                }
                zm1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                vt6 vt6Var = (vt6) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (vt6Var.g != null) {
                    try {
                        new File(vt6Var.g).delete();
                    } catch (Exception e4) {
                        lf4.g(e4, true);
                    }
                }
                vt6Var.d = j12;
                vt6Var.g = str8;
                vt6Var.e = null;
                vt6Var.f = null;
                photoViewer.p5.b.setLoading(false);
                uk8 uk8Var = photoViewer.d;
                if (uk8Var != null) {
                    uk8Var.X(photoViewer.O4);
                }
                zi8 zi8Var = photoViewer.h1;
                if (zi8Var != null) {
                    zi8Var.setImage(bitmap);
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
                RectF rectF = ProfileActivity.s7;
                zArr[0] = true;
                am.r(profileActivity.D5);
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    ((TL_stories.StoryItem) arrayList7.get(i9)).pinned = zArr2[i9];
                }
                profileActivity.getMessagesController().O1().q0(j13, arrayList7, false);
                return;
            case 14:
                ifa ifaVar = (ifa) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final s66 s66Var = (s66) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                zea zeaVar = new zea(ifaVar);
                zeaVar.b = arrayList8;
                zeaVar.j = j14;
                zeaVar.g = ifaVar.getMessagesController().j1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i10 = 0;
                String str9 = "zip";
                while (i10 < size + 1) {
                    Uri uri2 = i10 == 0 ? uri : (Uri) arrayList8.get(i10 - 1);
                    if (uri2 == null || am.J1(uri2, b3)) {
                        arrayList = arrayList8;
                        i2 = i10;
                        str = str9;
                        if (i2 == 0) {
                            final byte b4 = 0;
                            am.f3(new Runnable() { // from class: nea
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    s66 s66Var2 = s66Var;
                                    switch (b5) {
                                        case 0:
                                            s66Var2.run(0L);
                                            break;
                                        case 1:
                                            s66Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, jh6.M0(2131748980, null), 0).show();
                                            s66Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String r = gf4.r(MediaController.x(uri));
                        String str10 = (r == null || !r.endsWith(".zip")) ? "txt" : str9;
                        String p = MediaController.p(-1L, uri2, str10);
                        if (str9.equals(str10)) {
                            File file = new File(p);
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
                                                    File q = MediaController.q(name);
                                                    p = q.getAbsolutePath();
                                                    FileOutputStream fileOutputStream = new FileOutputStream(q);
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
                                    lf4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    lf4.g(e, z2);
                                    file.delete();
                                    if (p != null) {
                                    }
                                    i10 = i2 + 1;
                                    str9 = str;
                                    arrayList8 = arrayList;
                                    b3 = 0;
                                }
                                file.delete();
                                if (p != null) {
                                }
                                i10 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b3 = 0;
                            } catch (Exception e9) {
                                e = e9;
                                z2 = true;
                                lf4.g(e, z2);
                                file.delete();
                                if (p != null) {
                                }
                                i10 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b3 = 0;
                            }
                            file.delete();
                        } else {
                            arrayList = arrayList8;
                            i2 = i10;
                        }
                        if (p != null) {
                            str = str9;
                        } else {
                            File file2 = new File(p);
                            if (file2.exists()) {
                                long length = file2.length();
                                if (length != 0) {
                                    str = str9;
                                    zeaVar.h += length;
                                    if (i2 != 0) {
                                        zeaVar.f.add(p);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b5 = 2;
                                            am.f3(new Runnable() { // from class: nea
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b52 = b5;
                                                    s66 s66Var2 = s66Var;
                                                    switch (b52) {
                                                        case 0:
                                                            s66Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            s66Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, jh6.M0(2131748980, null), 0).show();
                                                            s66Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        zeaVar.a = p;
                                    }
                                    zeaVar.c.add(p);
                                    hashMap.put(p, zeaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b6 = 1;
                                am.f3(new Runnable() { // from class: nea
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        s66 s66Var2 = s66Var;
                                        switch (b52) {
                                            case 0:
                                                s66Var2.run(0L);
                                                break;
                                            case 1:
                                                s66Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, jh6.M0(2131748980, null), 0).show();
                                                s66Var2.run(0L);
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
                    b3 = 0;
                }
                am.f3(new tf7((Object) ifaVar, (Object) hashMap, j14, (Object) zeaVar, (Object) s66Var, (byte) 15));
                return;
            case 15:
                ifa ifaVar2 = (ifa) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                zea zeaVar2 = (zea) this.c;
                s66 s66Var2 = (s66) this.f;
                ifaVar2.y.putAll(hashMap2);
                ifaVar2.E.k(j15, zeaVar2);
                ifaVar2.getFileLoader().i0(zeaVar2.a, false, true, 0L, 67108864, true);
                ifaVar2.getNotificationCenter().k(ru7.x1, Long.valueOf(j15));
                s66Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    lf4.g(th9, true);
                    return;
                }
            case 16:
                d3b d3bVar = (d3b) this.d;
                u11 u11Var = (u11) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                u11Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        d3bVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        d3bVar.j().t(jh6.M0(2131743453, null), null).k(false);
                        return;
                    }
                }
                int i11 = d3bVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull Y1 = li7.s1(i11).Y1(j16);
                    if (Y1 != null) {
                        int max = Math.max(0, Y1.stargifts_count - 1);
                        Y1.stargifts_count = max;
                        if (max <= 0) {
                            Y1.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull N0 = li7.s1(i11).N0(-j16);
                    if (N0 != null) {
                        int max2 = Math.max(0, N0.stargifts_count - 1);
                        N0.stargifts_count = max2;
                        if (max2 <= 0) {
                            N0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = d3bVar.z2;
                int i12 = d3bVar.a;
                if (savedStarGift2 != null) {
                    o5b v = o5b.v(i12, false);
                    TL_stars.SavedStarGift savedStarGift3 = d3bVar.z2;
                    if (savedStarGift3 != null) {
                        f5b D = v.D(j16, false);
                        if (D != null) {
                            D.n(savedStarGift3);
                        }
                        e5b e5bVar = (e5b) v.K.get(j16);
                        if (e5bVar != null) {
                            ArrayList arrayList9 = e5bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                f5b e10 = e5bVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.n(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    e5bVar.o(tL_starGiftCollection.collection_id);
                                }
                            }
                            f5b f5bVar3 = e5bVar.g;
                            if (f5bVar3 != null) {
                                f5bVar3.n(savedStarGift3);
                            }
                            if (z4) {
                                e5bVar.j();
                                ru7.f(e5bVar.a).k(ru7.K3, Long.valueOf(e5bVar.b), e5bVar);
                            }
                        }
                    }
                } else {
                    o5b.v(i12, false).M(j16);
                }
                d3bVar.dismiss();
                am.f3(new fta((byte) 2));
                return;
            case 17:
                o5b o5bVar = (o5b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                ca7 ca7Var = (ca7) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = o5bVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                li7.s1(i14).k4(tL_messages_messages.users, false);
                li7.s1(i14).d4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    ca7Var.k = tL_messages_messages.messages.get(0);
                    o5bVar.k0(ca7Var, j17, runnable, true);
                    return;
                }
            case 18:
                o5b o5bVar2 = (o5b) this.d;
                qkc qkcVar = (qkc) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (o5bVar2.e) {
                    o5bVar2.e(j18, tLObject9, tL_textWithEntities, qkcVar);
                    return;
                } else {
                    o5b.c("NO_BALANCE");
                    qkcVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                am.g3(new rb6(profileActivity2, (byte) 29), 200L);
                m41 b0 = m41.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = jh6.M0(2131744685, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = am.V2(jh6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                m5b m5bVar = (m5b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                li7 li7Var5 = (li7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                m5bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new rc7(li7Var5, tLObject10, (byte) 7));
                    return;
                }
                if (tL_error3 != null) {
                    m5bVar.b.f((int) (-m5bVar.h), m5bVar.c(), m5bVar.g);
                    ru7.f(m5bVar.q.a).k(ru7.q1, Long.valueOf(ca7.B0(m5bVar.b.k)), Integer.valueOf(m5bVar.b.f1()), m5bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = m5bVar.a.a;
                        hw1 hw1Var = m5bVar.c;
                        if (j21 >= 0) {
                            str2 = rjc.l(hw1Var.getMessagesController().X1(Long.valueOf(m5bVar.a.a)));
                        } else {
                            TLRPC.Chat M02 = hw1Var.getMessagesController().M0(Long.valueOf(-m5bVar.a.a));
                            str2 = M02 == null ? "" : M02.title;
                        }
                        String str12 = str2;
                        Context parentActivity = m5bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.I1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new i7b(parentActivity, m5bVar.c.getResourceProvider(), j20, 5, str12, new l5b(m5bVar, j20, b2), 0L).show();
                    }
                    m5bVar.q.Q(false);
                    m5bVar.q.L();
                    return;
                }
                return;
            case 21:
                k8b k8bVar = (k8b) this.d;
                long j22 = this.b;
                o5b o5bVar3 = (o5b) this.e;
                ca7 ca7Var2 = (ca7) this.c;
                hw1 hw1Var2 = (hw1) this.f;
                re6 re6Var = k8bVar.H1;
                long j23 = k8bVar.u1;
                if (re6Var == null) {
                    m5b c0 = o5bVar3.c0(ca7Var2, hw1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        am.f3(new zpa((Object) k8bVar, (Object) c0, (byte) 24));
                        return;
                    }
                    return;
                }
                int intValue = re6Var.a.f(Long.valueOf(j22)).intValue();
                k8bVar.G1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    k8bVar.dismiss();
                    return;
                } else {
                    am.f3(new u7b(k8bVar, b3));
                    return;
                }
            case 22:
                hdc hdcVar = (hdc) this.d;
                cdc cdcVar = (cdc) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (hdcVar) {
                    arrayList2 = cdcVar.b;
                    arrayList3 = cdcVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((skc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), cdcVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            hdcVar.L(j24, false);
                            ru7.e().k(ru7.U4, 1, jh6.M0(2131743520, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            ru7.e().k(ru7.U4, 1, jh6.M0(2131743521, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((skc) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, cdcVar.d);
                    }
                }
                synchronized (hdcVar) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        hdcVar.y.remove(arrayList2.get(i17));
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
                q9d q9dVar = (q9d) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                q9dVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ tf7(tu0 tu0Var, ce ceVar, TLObject tLObject, long j, xkc xkcVar) {
        this.a = (byte) 1;
        this.d = tu0Var;
        this.e = ceVar;
        this.f = tLObject;
        this.b = j;
        this.c = xkcVar;
    }

    public /* synthetic */ tf7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ tf7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ tf7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ tf7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
