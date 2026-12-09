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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gg7(q5b q5bVar, TLObject tLObject, xi7 xi7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = q5bVar;
        this.c = tLObject;
        this.d = xi7Var;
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
        ndc ndcVar = (ndc) this.d;
        hdc hdcVar = (hdc) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (ndcVar) {
            arrayList = hdcVar.b;
            arrayList2 = hdcVar.d;
            arrayList3 = hdcVar.c;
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
                kdc kdcVar = (kdc) pair.first;
                kdc kdcVar2 = (kdc) pair.second;
                kdc kdcVar3 = new kdc();
                if (kdcVar2 != null && (tL_textWithEntities5 = kdcVar2.a) != null) {
                    kdcVar3.a = tL_textWithEntities5;
                } else if (kdcVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    kdcVar3.a = dcc.H0(kdcVar.a, tL_textWithEntities);
                }
                if (kdcVar.b.size() != (kdcVar2 == null ? 0 : kdcVar2.b.size())) {
                    ArrayList arrayList6 = kdcVar.b;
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
                        kdcVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (kdcVar2 != null) {
                        kdcVar3.b = kdcVar2.b;
                    }
                }
                if (kdcVar2 != null && (tL_textWithEntities3 = kdcVar2.c) != null) {
                    kdcVar3.c = tL_textWithEntities3;
                } else if (kdcVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    kdcVar3.c = dcc.H0(kdcVar.c, tL_textWithEntities2);
                }
                arrayList5.add(kdcVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((blc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (kdc) arrayList5.get(i13), hdcVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    ndcVar.L(j, false);
                    dv7.e().k(dv7.U4, 1, kh6.M0(2131743534, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    dv7.e().k(dv7.U4, 1, kh6.M0(2131743535, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((blc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, hdcVar.e);
                    }
                    synchronized (ndcVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            ndcVar.y.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (ndcVar) {
            }
        }
        i = 0;
        synchronized (ndcVar) {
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
    
        mf4.g(r0, r5);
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
        j5b j5bVar;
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
                xi7 xi7Var = (xi7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                glc glcVar = (glc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                xi7Var.k4(updates.users, false);
                xi7Var.d4(updates.chats, false);
                if (glcVar != null) {
                    glcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    dk.f(xi7Var.currentAccount, xi7Var.M0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                tu0 tu0Var = (tu0) this.d;
                de deVar = (de) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                glc glcVar2 = (glc) this.c;
                deVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    xi7.s1(tu0Var.a).k4(connectedstarrefbots.users, false);
                    for (int i4 = 0; i4 < connectedstarrefbots.connected_bots.size(); i4++) {
                        if (connectedstarrefbots.connected_bots.get(i4).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i4).revoked) {
                            glcVar2.a(connectedstarrefbots.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                glcVar2.a(null);
                return;
            case 2:
                ai2 ai2Var = (ai2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                pf2 pf2Var = new pf2(j3, ai2Var.N, null, ai2Var.E, tL_chatBannedRights, str4, 1, true, false, null);
                pf2Var.Y0 = new lh2(ai2Var, tLObject2);
                ai2Var.presentFragment(pf2Var);
                return;
            case 3:
                ai2 ai2Var2 = (ai2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                pf2 pf2Var2 = new pf2(j4, ai2Var2.N, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                pf2Var2.Y0 = new mh2(ai2Var2, tLObject3);
                ai2Var2.presentFragment(pf2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                sm3 sm3Var = (sm3) this.d;
                ml7 ml7Var = (ml7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = ml7Var.b;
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
                                mf4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                bm.f3(new rm3(sm3Var, b));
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
                bm.f3(new rm3(sm3Var, b));
                return;
            case 6:
                sm3 sm3Var2 = (sm3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                rm3 rm3Var = (rm3) this.f;
                xi7.s1(sm3Var2.a).k4(arrayList5, true);
                sm3Var2.h.addAll(arrayList5);
                sm3Var2.f = j6;
                sm3Var2.g = str7;
                sm3Var2.e = TextUtils.isEmpty(str7);
                sm3Var2.d = true;
                rm3Var.run();
                return;
            case 7:
                a35 a35Var = (a35) this.d;
                j5b j5bVar2 = (j5b) this.e;
                long j7 = this.b;
                glc glcVar3 = (glc) this.c;
                Context context = (Context) this.f;
                k31 k31Var = a35Var.a2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) bm.V2(i6 == 1 ? kh6.M0(2131749903, str3) : kh6.a0(str3, str3, 2131749899, a35Var.U1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < j5bVar2.l.size() && hashSet.size() < i3) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) j5bVar2.l.get(i7);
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
                        spannableStringBuilder2.append((CharSequence) kh6.a0(null, null, 2131749897, gi3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new bn(document2, k31Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            j5bVar2 = j5bVar2;
                        }
                        j5bVar = j5bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) bm.G2(bm.l2(spannableStringBuilder2, new tg2(a35Var, glcVar3, j7, (byte) 23)), true));
                    } else {
                        j5bVar = j5bVar2;
                        spannableStringBuilder.append((CharSequence) bm.G2(bm.l2(kh6.M0(2131749898, null), new ih1(context, (byte) 2)), true));
                    }
                    k31 k31Var2 = i6 == 0 ? k31Var : a35Var.b2;
                    k31Var2.setText(spannableStringBuilder);
                    k31Var2.setMaxWidth(yl5.a(k31Var2.getText(), k31Var2.getPaint()));
                    i6++;
                    j5bVar2 = j5bVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                de deVar2 = (de) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                dl7 dl7Var = (dl7) this.f;
                try {
                    deVar2.dismiss();
                } catch (Exception e3) {
                    mf4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    r16.y1 = joinaspeers.peers;
                    r16.A1 = j8;
                    r16.z1 = SystemClock.elapsedRealtime();
                    int i8 = k5Var.a;
                    r16.B1 = i8;
                    xi7.s1(i8).d4(joinaspeers.chats, false);
                    xi7.s1(k5Var.a).k4(joinaspeers.users, false);
                    dl7Var.g(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                xi7 xi7Var2 = (xi7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                ui7 ui7Var = (ui7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    xi7Var2.v1.l(j9);
                    return;
                }
                xi7Var2.getClass();
                ui7Var.c = SystemClock.elapsedRealtime();
                ui7Var.d = false;
                ui7Var.a = arrayList6;
                ui7Var.b = num;
                xi7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                xi7 xi7Var3 = (xi7) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                long j10 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = (TLRPC.TL_messages_getSavedReactionTags) this.f;
                if (tLObject5 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject5;
                    xi7Var3.U4.k(j10, tL_messages_savedReactionsTags);
                    xi7Var3.getNotificationCenter().k(dv7.k3, Long.valueOf(j10));
                    xi7Var3.I4(j10, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject5 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tL_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    xi7Var3.U4.k(j10, tL_messages_savedReactionsTags2);
                    xi7Var3.getNotificationCenter().k(dv7.k3, Long.valueOf(j10));
                    xi7Var3.I4(j10, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 11:
                xi7 xi7Var4 = (xi7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject6 = (TLObject) this.c;
                long j11 = this.b;
                cn1 cn1Var = (cn1) this.f;
                boolean z3 = tL_error == null && (tLObject6 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = xi7Var4.Z3.edit();
                    xi7Var4.e4(edit, j11, false);
                    edit.putBoolean("dialog_bar_archived" + j11, false);
                    edit.apply();
                    xi7Var4.getNotificationCenter().k(3, new Object[0]);
                    xi7Var4.getNotificationCenter().k(82, Long.valueOf(j11));
                    xi7Var4.i3(xi7Var4.X1(Long.valueOf(j11)), null, true);
                }
                cn1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                hu6 hu6Var = (hu6) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (hu6Var.g != null) {
                    try {
                        new File(hu6Var.g).delete();
                    } catch (Exception e4) {
                        mf4.g(e4, true);
                    }
                }
                hu6Var.d = j12;
                hu6Var.g = str8;
                hu6Var.e = null;
                hu6Var.f = null;
                photoViewer.p5.b.setLoading(false);
                dl8 dl8Var = photoViewer.d;
                if (dl8Var != null) {
                    dl8Var.X(photoViewer.O4);
                }
                ij8 ij8Var = photoViewer.h1;
                if (ij8Var != null) {
                    ij8Var.setImage(bitmap);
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
                bm.r(profileActivity.D5);
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    ((TL_stories.StoryItem) arrayList7.get(i9)).pinned = zArr2[i9];
                }
                profileActivity.getMessagesController().O1().q0(j13, arrayList7, false);
                return;
            case 14:
                qfa qfaVar = (qfa) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final x66 x66Var = (x66) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                hfa hfaVar = new hfa(qfaVar);
                hfaVar.b = arrayList8;
                hfaVar.j = j14;
                hfaVar.g = qfaVar.getMessagesController().j1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i10 = 0;
                String str9 = "zip";
                while (i10 < size + 1) {
                    Uri uri2 = i10 == 0 ? uri : (Uri) arrayList8.get(i10 - 1);
                    if (uri2 == null || bm.J1(uri2, b3)) {
                        arrayList = arrayList8;
                        i2 = i10;
                        str = str9;
                        if (i2 == 0) {
                            final byte b4 = 0;
                            bm.f3(new Runnable() { // from class: vea
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    x66 x66Var2 = x66Var;
                                    switch (b5) {
                                        case 0:
                                            x66Var2.run(0L);
                                            break;
                                        case 1:
                                            x66Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, kh6.M0(2131748988, null), 0).show();
                                            x66Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String r = hf4.r(MediaController.y(uri));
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
                                    mf4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    mf4.g(e, z2);
                                    file.delete();
                                    if (q != null) {
                                    }
                                    i10 = i2 + 1;
                                    str9 = str;
                                    arrayList8 = arrayList;
                                    b3 = 0;
                                }
                                file.delete();
                                if (q != null) {
                                }
                                i10 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b3 = 0;
                            } catch (Exception e9) {
                                e = e9;
                                z2 = true;
                                mf4.g(e, z2);
                                file.delete();
                                if (q != null) {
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
                        if (q != null) {
                            str = str9;
                        } else {
                            File file2 = new File(q);
                            if (file2.exists()) {
                                long length = file2.length();
                                if (length != 0) {
                                    str = str9;
                                    hfaVar.h += length;
                                    if (i2 != 0) {
                                        hfaVar.f.add(q);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b5 = 2;
                                            bm.f3(new Runnable() { // from class: vea
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b52 = b5;
                                                    x66 x66Var2 = x66Var;
                                                    switch (b52) {
                                                        case 0:
                                                            x66Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            x66Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, kh6.M0(2131748988, null), 0).show();
                                                            x66Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        hfaVar.a = q;
                                    }
                                    hfaVar.c.add(q);
                                    hashMap.put(q, hfaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b6 = 1;
                                bm.f3(new Runnable() { // from class: vea
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        x66 x66Var2 = x66Var;
                                        switch (b52) {
                                            case 0:
                                                x66Var2.run(0L);
                                                break;
                                            case 1:
                                                x66Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, kh6.M0(2131748988, null), 0).show();
                                                x66Var2.run(0L);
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
                bm.f3(new gg7((Object) qfaVar, (Object) hashMap, j14, (Object) hfaVar, (Object) x66Var, (byte) 15));
                return;
            case 15:
                qfa qfaVar2 = (qfa) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                hfa hfaVar2 = (hfa) this.c;
                x66 x66Var2 = (x66) this.f;
                qfaVar2.y.putAll(hashMap2);
                qfaVar2.E.k(j15, hfaVar2);
                qfaVar2.getFileLoader().i0(hfaVar2.a, false, true, 0L, 67108864, true);
                qfaVar2.getNotificationCenter().k(dv7.x1, Long.valueOf(j15));
                x66Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    mf4.g(th9, true);
                    return;
                }
            case 16:
                h3b h3bVar = (h3b) this.d;
                u11 u11Var = (u11) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                u11Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        h3bVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        h3bVar.j().t(kh6.M0(2131743467, null), null).k(false);
                        return;
                    }
                }
                int i11 = h3bVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull Y1 = xi7.s1(i11).Y1(j16);
                    if (Y1 != null) {
                        int max = Math.max(0, Y1.stargifts_count - 1);
                        Y1.stargifts_count = max;
                        if (max <= 0) {
                            Y1.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull N0 = xi7.s1(i11).N0(-j16);
                    if (N0 != null) {
                        int max2 = Math.max(0, N0.stargifts_count - 1);
                        N0.stargifts_count = max2;
                        if (max2 <= 0) {
                            N0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = h3bVar.w2;
                int i12 = h3bVar.a;
                if (savedStarGift2 != null) {
                    s5b v = s5b.v(i12, false);
                    TL_stars.SavedStarGift savedStarGift3 = h3bVar.w2;
                    if (savedStarGift3 != null) {
                        j5b D = v.D(j16, false);
                        if (D != null) {
                            D.n(savedStarGift3);
                        }
                        i5b i5bVar = (i5b) v.K.get(j16);
                        if (i5bVar != null) {
                            ArrayList arrayList9 = i5bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                j5b e10 = i5bVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.n(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    i5bVar.o(tL_starGiftCollection.collection_id);
                                }
                            }
                            j5b j5bVar3 = i5bVar.g;
                            if (j5bVar3 != null) {
                                j5bVar3.n(savedStarGift3);
                            }
                            if (z4) {
                                i5bVar.j();
                                dv7.f(i5bVar.a).k(dv7.K3, Long.valueOf(i5bVar.b), i5bVar);
                            }
                        }
                    }
                } else {
                    s5b.v(i12, false).M(j16);
                }
                h3bVar.dismiss();
                bm.f3(new mta((byte) 2));
                return;
            case 17:
                s5b s5bVar = (s5b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                pa7 pa7Var = (pa7) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = s5bVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                xi7.s1(i14).k4(tL_messages_messages.users, false);
                xi7.s1(i14).d4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    pa7Var.k = tL_messages_messages.messages.get(0);
                    s5bVar.k0(pa7Var, j17, runnable, true);
                    return;
                }
            case 18:
                s5b s5bVar2 = (s5b) this.d;
                zkc zkcVar = (zkc) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (s5bVar2.e) {
                    s5bVar2.e(j18, tLObject9, tL_textWithEntities, zkcVar);
                    return;
                } else {
                    s5b.c("NO_BALANCE");
                    zkcVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                bm.g3(new sb6(profileActivity2, (byte) 29), 200L);
                m41 b0 = m41.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = kh6.M0(2131744699, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = bm.V2(kh6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                q5b q5bVar = (q5b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                xi7 xi7Var5 = (xi7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                q5bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new dd7(xi7Var5, tLObject10, (byte) 7));
                    return;
                }
                if (tL_error3 != null) {
                    q5bVar.b.f((int) (-q5bVar.h), q5bVar.c(), q5bVar.g);
                    dv7.f(q5bVar.q.a).k(dv7.q1, Long.valueOf(pa7.B0(q5bVar.b.k)), Integer.valueOf(q5bVar.b.f1()), q5bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = q5bVar.a.a;
                        kw1 kw1Var = q5bVar.c;
                        if (j21 >= 0) {
                            str2 = bkc.l(kw1Var.getMessagesController().X1(Long.valueOf(q5bVar.a.a)));
                        } else {
                            TLRPC.Chat M02 = kw1Var.getMessagesController().M0(Long.valueOf(-q5bVar.a.a));
                            str2 = M02 == null ? "" : M02.title;
                        }
                        String str12 = str2;
                        Context parentActivity = q5bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.H1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new m7b(parentActivity, q5bVar.c.getResourceProvider(), j20, 5, str12, new p5b(q5bVar, j20, b2), 0L).show();
                    }
                    q5bVar.q.Q(false);
                    q5bVar.q.L();
                    return;
                }
                return;
            case 21:
                p8b p8bVar = (p8b) this.d;
                long j22 = this.b;
                s5b s5bVar3 = (s5b) this.e;
                pa7 pa7Var2 = (pa7) this.c;
                kw1 kw1Var2 = (kw1) this.f;
                te6 te6Var = p8bVar.H1;
                long j23 = p8bVar.u1;
                if (te6Var == null) {
                    q5b c0 = s5bVar3.c0(pa7Var2, kw1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        bm.f3(new fqa((Object) p8bVar, (Object) c0, (byte) 24));
                        return;
                    }
                    return;
                }
                int intValue = te6Var.a.f(Long.valueOf(j22)).intValue();
                p8bVar.G1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    p8bVar.dismiss();
                    return;
                } else {
                    bm.f3(new z7b(p8bVar, b3));
                    return;
                }
            case 22:
                ndc ndcVar = (ndc) this.d;
                idc idcVar = (idc) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (ndcVar) {
                    arrayList2 = idcVar.b;
                    arrayList3 = idcVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((blc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), idcVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            ndcVar.L(j24, false);
                            dv7.e().k(dv7.U4, 1, kh6.M0(2131743534, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            dv7.e().k(dv7.U4, 1, kh6.M0(2131743535, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((blc) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, idcVar.d);
                    }
                }
                synchronized (ndcVar) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        ndcVar.y.remove(arrayList2.get(i17));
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
                y9d y9dVar = (y9d) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                y9dVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ gg7(tu0 tu0Var, de deVar, TLObject tLObject, long j, glc glcVar) {
        this.a = (byte) 1;
        this.d = tu0Var;
        this.e = deVar;
        this.f = tLObject;
        this.b = j;
        this.c = glcVar;
    }

    public /* synthetic */ gg7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ gg7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ gg7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ gg7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
