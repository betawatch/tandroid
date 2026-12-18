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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ lm7(yeb yebVar, TLObject tLObject, ep7 ep7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = yebVar;
        this.c = tLObject;
        this.d = ep7Var;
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
        boc bocVar = (boc) this.d;
        vnc vncVar = (vnc) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (bocVar) {
            arrayList = vncVar.b;
            arrayList2 = vncVar.d;
            arrayList3 = vncVar.c;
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
                ync yncVar = (ync) pair.first;
                ync yncVar2 = (ync) pair.second;
                ync yncVar3 = new ync();
                if (yncVar2 != null && (tL_textWithEntities5 = yncVar2.a) != null) {
                    yncVar3.a = tL_textWithEntities5;
                } else if (yncVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    yncVar3.a = rmc.H0(yncVar.a, tL_textWithEntities);
                }
                if (yncVar.b.size() != (yncVar2 == null ? 0 : yncVar2.b.size())) {
                    ArrayList arrayList6 = yncVar.b;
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
                        yncVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (yncVar2 != null) {
                        yncVar3.b = yncVar2.b;
                    }
                }
                if (yncVar2 != null && (tL_textWithEntities3 = yncVar2.c) != null) {
                    yncVar3.c = tL_textWithEntities3;
                } else if (yncVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    yncVar3.c = rmc.H0(yncVar.c, tL_textWithEntities2);
                }
                arrayList5.add(yncVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((tvc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (ync) arrayList5.get(i13), vncVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    bocVar.L(j, false);
                    v18.e().k(v18.U4, 1, on6.M0(2131743468, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    v18.e().k(v18.U4, 1, on6.M0(2131743469, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((tvc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, vncVar.e);
                    }
                    synchronized (bocVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            bocVar.y.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (bocVar) {
            }
        }
        i = 0;
        synchronized (bocVar) {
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
    
        pj4.g(r0, r5);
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
        reb rebVar;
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
                ep7 ep7Var = (ep7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                yvc yvcVar = (yvc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                ep7Var.k4(updates.users, false);
                ep7Var.d4(updates.chats, false);
                if (yvcVar != null) {
                    yvcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    ek.f(ep7Var.currentAccount, ep7Var.M0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                hv0 hv0Var = (hv0) this.d;
                ee eeVar = (ee) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                yvc yvcVar2 = (yvc) this.c;
                eeVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    ep7.s1(hv0Var.a).k4(connectedstarrefbots.users, false);
                    for (int i4 = 0; i4 < connectedstarrefbots.connected_bots.size(); i4++) {
                        if (connectedstarrefbots.connected_bots.get(i4).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i4).revoked) {
                            yvcVar2.a(connectedstarrefbots.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                yvcVar2.a(null);
                return;
            case 2:
                mj2 mj2Var = (mj2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                ah2 ah2Var = new ah2(j3, mj2Var.Q, null, mj2Var.H, tL_chatBannedRights, str4, 1, true, false, null);
                ah2Var.b1 = new xi2(mj2Var, tLObject2);
                mj2Var.presentFragment(ah2Var);
                return;
            case 3:
                mj2 mj2Var2 = (mj2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                ah2 ah2Var2 = new ah2(j4, mj2Var2.Q, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                ah2Var2.b1 = new yi2(mj2Var2, tLObject3);
                mj2Var2.presentFragment(ah2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                sp3 sp3Var = (sp3) this.d;
                sr7 sr7Var = (sr7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = sr7Var.b;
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
                                pj4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                cm.f3(new rp3(sp3Var, b));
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
                cm.f3(new rp3(sp3Var, b));
                return;
            case 6:
                sp3 sp3Var2 = (sp3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                rp3 rp3Var = (rp3) this.f;
                ep7.s1(sp3Var2.a).k4(arrayList5, true);
                sp3Var2.h.addAll(arrayList5);
                sp3Var2.f = j6;
                sp3Var2.g = str7;
                sp3Var2.e = TextUtils.isEmpty(str7);
                sp3Var2.d = true;
                rp3Var.run();
                return;
            case 7:
                u75 u75Var = (u75) this.d;
                reb rebVar2 = (reb) this.e;
                long j7 = this.b;
                yvc yvcVar3 = (yvc) this.c;
                Context context = (Context) this.f;
                c41 c41Var = u75Var.d2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) cm.V2(i6 == 1 ? on6.M0(2131749876, str3) : on6.a0(str3, str3, 2131749872, u75Var.X1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < rebVar2.l.size() && hashSet.size() < i3) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) rebVar2.l.get(i7);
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
                        spannableStringBuilder2.append((CharSequence) on6.a0(null, null, 2131749870, gl3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new cn(document2, c41Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            rebVar2 = rebVar2;
                        }
                        rebVar = rebVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) cm.G2(cm.l2(spannableStringBuilder2, new ei2(u75Var, yvcVar3, j7, (byte) 25)), true));
                    } else {
                        rebVar = rebVar2;
                        spannableStringBuilder.append((CharSequence) cm.G2(cm.l2(on6.M0(2131749871, null), new di1(context, (byte) 2)), true));
                    }
                    c41 c41Var2 = i6 == 0 ? c41Var : u75Var.e2;
                    c41Var2.setText(spannableStringBuilder);
                    c41Var2.setMaxWidth(pr5.a(c41Var2.getText(), c41Var2.getPaint()));
                    i6++;
                    rebVar2 = rebVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                ee eeVar2 = (ee) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                jr7 jr7Var = (jr7) this.f;
                try {
                    eeVar2.dismiss();
                } catch (Exception e3) {
                    pj4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    v76.B1 = joinaspeers.peers;
                    v76.D1 = j8;
                    v76.C1 = SystemClock.elapsedRealtime();
                    int i8 = k5Var.a;
                    v76.E1 = i8;
                    ep7.s1(i8).d4(joinaspeers.chats, false);
                    ep7.s1(k5Var.a).k4(joinaspeers.users, false);
                    jr7Var.m(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                ep7 ep7Var2 = (ep7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                bp7 bp7Var = (bp7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    ep7Var2.y1.l(j9);
                    return;
                }
                ep7Var2.getClass();
                bp7Var.c = SystemClock.elapsedRealtime();
                bp7Var.d = false;
                bp7Var.a = arrayList6;
                bp7Var.b = num;
                ep7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                ep7 ep7Var3 = (ep7) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                long j10 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = (TLRPC.TL_messages_getSavedReactionTags) this.f;
                if (tLObject5 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject5;
                    ep7Var3.X4.k(j10, tL_messages_savedReactionsTags);
                    ep7Var3.getNotificationCenter().k(v18.k3, Long.valueOf(j10));
                    ep7Var3.I4(j10, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject5 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tL_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    ep7Var3.X4.k(j10, tL_messages_savedReactionsTags2);
                    ep7Var3.getNotificationCenter().k(v18.k3, Long.valueOf(j10));
                    ep7Var3.I4(j10, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 11:
                ep7 ep7Var4 = (ep7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject6 = (TLObject) this.c;
                long j11 = this.b;
                tn1 tn1Var = (tn1) this.f;
                boolean z3 = tL_error == null && (tLObject6 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = ep7Var4.c4.edit();
                    ep7Var4.e4(edit, j11, false);
                    edit.putBoolean("dialog_bar_archived" + j11, false);
                    edit.apply();
                    ep7Var4.getNotificationCenter().k(3, new Object[0]);
                    ep7Var4.getNotificationCenter().k(82, Long.valueOf(j11));
                    ep7Var4.i3(ep7Var4.X1(Long.valueOf(j11)), null, true);
                }
                tn1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                p07 p07Var = (p07) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (p07Var.g != null) {
                    try {
                        new File(p07Var.g).delete();
                    } catch (Exception e4) {
                        pj4.g(e4, true);
                    }
                }
                p07Var.d = j12;
                p07Var.g = str8;
                p07Var.e = null;
                p07Var.f = null;
                photoViewer.s5.b.setLoading(false);
                ps8 ps8Var = photoViewer.d;
                if (ps8Var != null) {
                    ps8Var.X(photoViewer.R4);
                }
                wq8 wq8Var = photoViewer.k1;
                if (wq8Var != null) {
                    wq8Var.setImage(bitmap);
                }
                photoViewer.o2(0);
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
                RectF rectF = ProfileActivity.v7;
                zArr[0] = true;
                cm.r(profileActivity.G5);
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    ((TL_stories.StoryItem) arrayList7.get(i9)).pinned = zArr2[i9];
                }
                profileActivity.getMessagesController().O1().q0(j13, arrayList7, false);
                return;
            case 14:
                noa noaVar = (noa) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final zc6 zc6Var = (zc6) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                eoa eoaVar = new eoa(noaVar);
                eoaVar.b = arrayList8;
                eoaVar.j = j14;
                eoaVar.g = noaVar.getMessagesController().j1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i10 = 0;
                String str9 = "zip";
                while (i10 < size + 1) {
                    Uri uri2 = i10 == 0 ? uri : (Uri) arrayList8.get(i10 - 1);
                    if (uri2 == null || cm.J1(uri2, b3)) {
                        arrayList = arrayList8;
                        i2 = i10;
                        str = str9;
                        if (i2 == 0) {
                            final byte b4 = 0;
                            cm.f3(new Runnable() { // from class: sna
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    zc6 zc6Var2 = zc6Var;
                                    switch (b5) {
                                        case 0:
                                            zc6Var2.run(0L);
                                            break;
                                        case 1:
                                            zc6Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, on6.M0(2131748935, null), 0).show();
                                            zc6Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String r = kj4.r(MediaController.w(uri));
                        String str10 = (r == null || !r.endsWith(".zip")) ? "txt" : str9;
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
                                    pj4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    pj4.g(e, z2);
                                    file.delete();
                                    if (o != null) {
                                    }
                                    i10 = i2 + 1;
                                    str9 = str;
                                    arrayList8 = arrayList;
                                    b3 = 0;
                                }
                                file.delete();
                                if (o != null) {
                                }
                                i10 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b3 = 0;
                            } catch (Exception e9) {
                                e = e9;
                                z2 = true;
                                pj4.g(e, z2);
                                file.delete();
                                if (o != null) {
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
                        if (o != null) {
                            str = str9;
                        } else {
                            File file2 = new File(o);
                            if (file2.exists()) {
                                long length = file2.length();
                                if (length != 0) {
                                    str = str9;
                                    eoaVar.h += length;
                                    if (i2 != 0) {
                                        eoaVar.f.add(o);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b5 = 2;
                                            cm.f3(new Runnable() { // from class: sna
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b52 = b5;
                                                    zc6 zc6Var2 = zc6Var;
                                                    switch (b52) {
                                                        case 0:
                                                            zc6Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            zc6Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, on6.M0(2131748935, null), 0).show();
                                                            zc6Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        eoaVar.a = o;
                                    }
                                    eoaVar.c.add(o);
                                    hashMap.put(o, eoaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b6 = 1;
                                cm.f3(new Runnable() { // from class: sna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        zc6 zc6Var2 = zc6Var;
                                        switch (b52) {
                                            case 0:
                                                zc6Var2.run(0L);
                                                break;
                                            case 1:
                                                zc6Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, on6.M0(2131748935, null), 0).show();
                                                zc6Var2.run(0L);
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
                cm.f3(new lm7((Object) noaVar, (Object) hashMap, j14, (Object) eoaVar, (Object) zc6Var, (byte) 15));
                return;
            case 15:
                noa noaVar2 = (noa) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                eoa eoaVar2 = (eoa) this.c;
                zc6 zc6Var2 = (zc6) this.f;
                noaVar2.y.putAll(hashMap2);
                noaVar2.H.k(j15, eoaVar2);
                noaVar2.getFileLoader().i0(eoaVar2.a, false, true, 0L, 67108864, true);
                noaVar2.getNotificationCenter().k(v18.x1, Long.valueOf(j15));
                zc6Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    pj4.g(th9, true);
                    return;
                }
            case 16:
                pcb pcbVar = (pcb) this.d;
                k21 k21Var = (k21) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                k21Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        pcbVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        pcbVar.j().t(on6.M0(2131743401, null), null).k(false);
                        return;
                    }
                }
                int i11 = pcbVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull Y1 = ep7.s1(i11).Y1(j16);
                    if (Y1 != null) {
                        int max = Math.max(0, Y1.stargifts_count - 1);
                        Y1.stargifts_count = max;
                        if (max <= 0) {
                            Y1.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull N0 = ep7.s1(i11).N0(-j16);
                    if (N0 != null) {
                        int max2 = Math.max(0, N0.stargifts_count - 1);
                        N0.stargifts_count = max2;
                        if (max2 <= 0) {
                            N0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = pcbVar.C2;
                int i12 = pcbVar.a;
                if (savedStarGift2 != null) {
                    afb v = afb.v(i12, false);
                    TL_stars.SavedStarGift savedStarGift3 = pcbVar.C2;
                    if (savedStarGift3 != null) {
                        reb D = v.D(j16, false);
                        if (D != null) {
                            D.n(savedStarGift3);
                        }
                        qeb qebVar = (qeb) v.K.get(j16);
                        if (qebVar != null) {
                            ArrayList arrayList9 = qebVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                reb e10 = qebVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.n(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    qebVar.o(tL_starGiftCollection.collection_id);
                                }
                            }
                            reb rebVar3 = qebVar.g;
                            if (rebVar3 != null) {
                                rebVar3.n(savedStarGift3);
                            }
                            if (z4) {
                                qebVar.j();
                                v18.f(qebVar.a).k(v18.K3, Long.valueOf(qebVar.b), qebVar);
                            }
                        }
                    }
                } else {
                    afb.v(i12, false).M(j16);
                }
                pcbVar.dismiss();
                cm.f3(new f5b((byte) 2));
                return;
            case 17:
                afb afbVar = (afb) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                ug7 ug7Var = (ug7) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = afbVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                ep7.s1(i14).k4(tL_messages_messages.users, false);
                ep7.s1(i14).d4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    ug7Var.k = tL_messages_messages.messages.get(0);
                    afbVar.k0(ug7Var, j17, runnable, true);
                    return;
                }
            case 18:
                afb afbVar2 = (afb) this.d;
                rvc rvcVar = (rvc) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (afbVar2.e) {
                    afbVar2.e(j18, tLObject9, tL_textWithEntities, rvcVar);
                    return;
                } else {
                    afb.c("NO_BALANCE");
                    rvcVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                cm.g3(new wh6(profileActivity2, (byte) 29), 200L);
                d51 b0 = d51.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = on6.M0(2131744633, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = cm.V2(on6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                yeb yebVar = (yeb) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                ep7 ep7Var5 = (ep7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                yebVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new kj7(ep7Var5, tLObject10, (byte) 7));
                    return;
                }
                if (tL_error3 != null) {
                    yebVar.b.f((int) (-yebVar.h), yebVar.c(), yebVar.g);
                    v18.f(yebVar.q.a).k(v18.q1, Long.valueOf(ug7.B0(yebVar.b.k)), Integer.valueOf(yebVar.b.f1()), yebVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = yebVar.a.a;
                        zw1 zw1Var = yebVar.c;
                        if (j21 >= 0) {
                            str2 = muc.l(zw1Var.getMessagesController().X1(Long.valueOf(yebVar.a.a)));
                        } else {
                            TLRPC.Chat M02 = zw1Var.getMessagesController().M0(Long.valueOf(-yebVar.a.a));
                            str2 = M02 == null ? "" : M02.title;
                        }
                        String str12 = str2;
                        Context parentActivity = yebVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.L1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new ugb(parentActivity, yebVar.c.getResourceProvider(), j20, 5, str12, new xeb(yebVar, j20, b2), 0L).show();
                    }
                    yebVar.q.Q(false);
                    yebVar.q.L();
                    return;
                }
                return;
            case 21:
                whb whbVar = (whb) this.d;
                long j22 = this.b;
                afb afbVar3 = (afb) this.e;
                ug7 ug7Var2 = (ug7) this.c;
                zw1 zw1Var2 = (zw1) this.f;
                wk6 wk6Var = whbVar.K1;
                long j23 = whbVar.x1;
                if (wk6Var == null) {
                    yeb c0 = afbVar3.c0(ug7Var2, zw1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        cm.f3(new gab((Object) whbVar, (Object) c0, (byte) 10));
                        return;
                    }
                    return;
                }
                int intValue = wk6Var.a.f(Long.valueOf(j22)).intValue();
                whbVar.J1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    whbVar.dismiss();
                    return;
                } else {
                    cm.f3(new ghb(whbVar, b3));
                    return;
                }
            case 22:
                boc bocVar = (boc) this.d;
                wnc wncVar = (wnc) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (bocVar) {
                    arrayList2 = wncVar.b;
                    arrayList3 = wncVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((tvc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), wncVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            bocVar.L(j24, false);
                            v18.e().k(v18.U4, 1, on6.M0(2131743468, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            v18.e().k(v18.U4, 1, on6.M0(2131743469, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((tvc) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, wncVar.d);
                    }
                }
                synchronized (bocVar) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        bocVar.y.remove(arrayList2.get(i17));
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
                hmd hmdVar = (hmd) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                hmdVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ lm7(hv0 hv0Var, ee eeVar, TLObject tLObject, long j, yvc yvcVar) {
        this.a = (byte) 1;
        this.d = hv0Var;
        this.e = eeVar;
        this.f = tLObject;
        this.b = j;
        this.c = yvcVar;
    }

    public /* synthetic */ lm7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ lm7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ lm7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ lm7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
