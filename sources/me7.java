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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class me7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ me7(m4b m4bVar, TLObject tLObject, kh7 kh7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = m4bVar;
        this.c = tLObject;
        this.d = kh7Var;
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
        ncc nccVar = (ncc) this.d;
        hcc hccVar = (hcc) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (nccVar) {
            arrayList = hccVar.b;
            arrayList2 = hccVar.d;
            arrayList3 = hccVar.c;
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
                kcc kccVar = (kcc) pair.first;
                kcc kccVar2 = (kcc) pair.second;
                kcc kccVar3 = new kcc();
                if (kccVar2 != null && (tL_textWithEntities5 = kccVar2.a) != null) {
                    kccVar3.a = tL_textWithEntities5;
                } else if (kccVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    kccVar3.a = dbc.H0(kccVar.a, tL_textWithEntities);
                }
                if (kccVar.b.size() != (kccVar2 == null ? 0 : kccVar2.b.size())) {
                    ArrayList arrayList6 = kccVar.b;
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
                        kccVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (kccVar2 != null) {
                        kccVar3.b = kccVar2.b;
                    }
                }
                if (kccVar2 != null && (tL_textWithEntities3 = kccVar2.c) != null) {
                    kccVar3.c = tL_textWithEntities3;
                } else if (kccVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    kccVar3.c = dbc.H0(kccVar.c, tL_textWithEntities2);
                }
                arrayList5.add(kccVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((akc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (kcc) arrayList5.get(i13), hccVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    nccVar.L(j, false);
                    rt7.e().k(rt7.U4, 1, ag6.M0(2131743542, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    rt7.e().k(rt7.U4, 1, ag6.M0(2131743543, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((akc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, hccVar.e);
                    }
                    synchronized (nccVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            nccVar.y.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (nccVar) {
            }
        }
        i = 0;
        synchronized (nccVar) {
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
    
        ef4.g(r0, r5);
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
        f4b f4bVar;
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
                kh7 kh7Var = (kh7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                fkc fkcVar = (fkc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                kh7Var.k4(updates.users, false);
                kh7Var.d4(updates.chats, false);
                if (fkcVar != null) {
                    fkcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    rj.f(kh7Var.currentAccount, kh7Var.M0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                ju0 ju0Var = (ju0) this.d;
                qd qdVar = (qd) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                fkc fkcVar2 = (fkc) this.c;
                qdVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    kh7.s1(ju0Var.a).k4(connectedstarrefbots.users, false);
                    for (int i4 = 0; i4 < connectedstarrefbots.connected_bots.size(); i4++) {
                        if (connectedstarrefbots.connected_bots.get(i4).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i4).revoked) {
                            fkcVar2.a(connectedstarrefbots.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                fkcVar2.a(null);
                return;
            case 2:
                rh2 rh2Var = (rh2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                gf2 gf2Var = new gf2(j3, rh2Var.N, null, rh2Var.E, tL_chatBannedRights, str4, 1, true, false, null);
                gf2Var.Y0 = new ch2(rh2Var, tLObject2);
                rh2Var.presentFragment(gf2Var);
                return;
            case 3:
                rh2 rh2Var2 = (rh2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                gf2 gf2Var2 = new gf2(j4, rh2Var2.N, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                gf2Var2.Y0 = new dh2(rh2Var2, tLObject3);
                rh2Var2.presentFragment(gf2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                im3 im3Var = (im3) this.d;
                ak7 ak7Var = (ak7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = ak7Var.b;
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
                                ef4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                pl.e3(new hm3(im3Var, b));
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
                pl.e3(new hm3(im3Var, b));
                return;
            case 6:
                im3 im3Var2 = (im3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                hm3 hm3Var = (hm3) this.f;
                kh7.s1(im3Var2.a).k4(arrayList5, true);
                im3Var2.h.addAll(arrayList5);
                im3Var2.f = j6;
                im3Var2.g = str7;
                im3Var2.e = TextUtils.isEmpty(str7);
                im3Var2.d = true;
                hm3Var.run();
                return;
            case 7:
                q15 q15Var = (q15) this.d;
                f4b f4bVar2 = (f4b) this.e;
                long j7 = this.b;
                fkc fkcVar3 = (fkc) this.c;
                Context context = (Context) this.f;
                a31 a31Var = q15Var.a2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) pl.U2(i6 == 1 ? ag6.M0(2131749901, str3) : ag6.a0(str3, str3, 2131749897, q15Var.U1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < f4bVar2.l.size() && hashSet.size() < i3) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) f4bVar2.l.get(i7);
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
                        spannableStringBuilder2.append((CharSequence) ag6.a0(null, null, 2131749895, uh3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new pm(document2, a31Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            f4bVar2 = f4bVar2;
                        }
                        f4bVar = f4bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) pl.F2(pl.k2(spannableStringBuilder2, new kg2(q15Var, fkcVar3, j7, (byte) 23)), true));
                    } else {
                        f4bVar = f4bVar2;
                        spannableStringBuilder.append((CharSequence) pl.F2(pl.k2(ag6.M0(2131749896, null), new yg1(context, (byte) 2)), true));
                    }
                    a31 a31Var2 = i6 == 0 ? a31Var : q15Var.b2;
                    a31Var2.setText(spannableStringBuilder);
                    a31Var2.setMaxWidth(ok5.a(a31Var2.getText(), a31Var2.getPaint()));
                    i6++;
                    f4bVar2 = f4bVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                qd qdVar2 = (qd) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                rj7 rj7Var = (rj7) this.f;
                try {
                    qdVar2.dismiss();
                } catch (Exception e3) {
                    ef4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    i06.y1 = joinaspeers.peers;
                    i06.A1 = j8;
                    i06.z1 = SystemClock.elapsedRealtime();
                    int i8 = k5Var.a;
                    i06.B1 = i8;
                    kh7.s1(i8).d4(joinaspeers.chats, false);
                    kh7.s1(k5Var.a).k4(joinaspeers.users, false);
                    rj7Var.g(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                kh7 kh7Var2 = (kh7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                hh7 hh7Var = (hh7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    kh7Var2.v1.l(j9);
                    return;
                }
                kh7Var2.getClass();
                hh7Var.c = SystemClock.elapsedRealtime();
                hh7Var.d = false;
                hh7Var.a = arrayList6;
                hh7Var.b = num;
                kh7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                kh7 kh7Var3 = (kh7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject5 = (TLObject) this.c;
                long j10 = this.b;
                rm1 rm1Var = (rm1) this.f;
                boolean z3 = tL_error == null && (tLObject5 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = kh7Var3.Z3.edit();
                    kh7Var3.e4(edit, j10, false);
                    edit.putBoolean("dialog_bar_archived" + j10, false);
                    edit.apply();
                    kh7Var3.getNotificationCenter().k(3, new Object[0]);
                    kh7Var3.getNotificationCenter().k(82, Long.valueOf(j10));
                    kh7Var3.i3(kh7Var3.X1(Long.valueOf(j10)), null, true);
                }
                rm1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 11:
                kh7 kh7Var4 = (kh7) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                long j11 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = (TLRPC.TL_messages_getSavedReactionTags) this.f;
                if (tLObject6 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject6;
                    kh7Var4.S4.k(j11, tL_messages_savedReactionsTags);
                    kh7Var4.getNotificationCenter().k(rt7.k3, Long.valueOf(j11));
                    kh7Var4.I4(j11, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject6 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tL_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    kh7Var4.S4.k(j11, tL_messages_savedReactionsTags2);
                    kh7Var4.getNotificationCenter().k(rt7.k3, Long.valueOf(j11));
                    kh7Var4.I4(j11, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                ws6 ws6Var = (ws6) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (ws6Var.g != null) {
                    try {
                        new File(ws6Var.g).delete();
                    } catch (Exception e4) {
                        ef4.g(e4, true);
                    }
                }
                ws6Var.d = j12;
                ws6Var.g = str8;
                ws6Var.e = null;
                ws6Var.f = null;
                photoViewer.p5.b.setLoading(false);
                oj8 oj8Var = photoViewer.d;
                if (oj8Var != null) {
                    oj8Var.X(photoViewer.O4);
                }
                wh8 wh8Var = photoViewer.h1;
                if (wh8Var != null) {
                    wh8Var.setImage(bitmap);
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
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    ((TL_stories.StoryItem) arrayList7.get(i9)).pinned = zArr2[i9];
                }
                profileActivity.getMessagesController().O1().q0(j13, arrayList7, false);
                return;
            case 14:
                kea keaVar = (kea) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final l56 l56Var = (l56) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                bea beaVar = new bea(keaVar);
                beaVar.b = arrayList8;
                beaVar.j = j14;
                beaVar.g = keaVar.getMessagesController().j1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i10 = 0;
                String str9 = "zip";
                while (i10 < size + 1) {
                    Uri uri2 = i10 == 0 ? uri : (Uri) arrayList8.get(i10 - 1);
                    if (uri2 == null || pl.I1(uri2, b3)) {
                        arrayList = arrayList8;
                        i2 = i10;
                        str = str9;
                        if (i2 == 0) {
                            final byte b4 = 0;
                            pl.e3(new Runnable() { // from class: pda
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    l56 l56Var2 = l56Var;
                                    switch (b5) {
                                        case 0:
                                            l56Var2.run(0L);
                                            break;
                                        case 1:
                                            l56Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, ag6.M0(2131748996, null), 0).show();
                                            l56Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String r = ze4.r(MediaController.y(uri));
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
                                    ef4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    ef4.g(e, z2);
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
                                ef4.g(e, z2);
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
                                    beaVar.h += length;
                                    if (i2 != 0) {
                                        beaVar.f.add(q);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b5 = 2;
                                            pl.e3(new Runnable() { // from class: pda
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b52 = b5;
                                                    l56 l56Var2 = l56Var;
                                                    switch (b52) {
                                                        case 0:
                                                            l56Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            l56Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, ag6.M0(2131748996, null), 0).show();
                                                            l56Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        beaVar.a = q;
                                    }
                                    beaVar.c.add(q);
                                    hashMap.put(q, beaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b6 = 1;
                                pl.e3(new Runnable() { // from class: pda
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        l56 l56Var2 = l56Var;
                                        switch (b52) {
                                            case 0:
                                                l56Var2.run(0L);
                                                break;
                                            case 1:
                                                l56Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, ag6.M0(2131748996, null), 0).show();
                                                l56Var2.run(0L);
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
                pl.e3(new me7((Object) keaVar, (Object) hashMap, j14, (Object) beaVar, (Object) l56Var, (byte) 15));
                return;
            case 15:
                kea keaVar2 = (kea) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                bea beaVar2 = (bea) this.c;
                l56 l56Var2 = (l56) this.f;
                keaVar2.y.putAll(hashMap2);
                keaVar2.E.k(j15, beaVar2);
                keaVar2.getFileLoader().i0(beaVar2.a, false, true, 0L, 67108864, true);
                keaVar2.getNotificationCenter().k(rt7.x1, Long.valueOf(j15));
                l56Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    ef4.g(th9, true);
                    return;
                }
            case 16:
                d2b d2bVar = (d2b) this.d;
                k11 k11Var = (k11) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                k11Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        d2bVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        d2bVar.j().t(ag6.M0(2131743475, null), null).k(false);
                        return;
                    }
                }
                int i11 = d2bVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull Y1 = kh7.s1(i11).Y1(j16);
                    if (Y1 != null) {
                        int max = Math.max(0, Y1.stargifts_count - 1);
                        Y1.stargifts_count = max;
                        if (max <= 0) {
                            Y1.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull N0 = kh7.s1(i11).N0(-j16);
                    if (N0 != null) {
                        int max2 = Math.max(0, N0.stargifts_count - 1);
                        N0.stargifts_count = max2;
                        if (max2 <= 0) {
                            N0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = d2bVar.w2;
                int i12 = d2bVar.a;
                if (savedStarGift2 != null) {
                    o4b v = o4b.v(i12, false);
                    TL_stars.SavedStarGift savedStarGift3 = d2bVar.w2;
                    if (savedStarGift3 != null) {
                        f4b D = v.D(j16, false);
                        if (D != null) {
                            D.n(savedStarGift3);
                        }
                        e4b e4bVar = (e4b) v.K.get(j16);
                        if (e4bVar != null) {
                            ArrayList arrayList9 = e4bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                f4b e10 = e4bVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.n(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    e4bVar.o(tL_starGiftCollection.collection_id);
                                }
                            }
                            f4b f4bVar3 = e4bVar.g;
                            if (f4bVar3 != null) {
                                f4bVar3.n(savedStarGift3);
                            }
                            if (z4) {
                                e4bVar.j();
                                rt7.f(e4bVar.a).k(rt7.K3, Long.valueOf(e4bVar.b), e4bVar);
                            }
                        }
                    }
                } else {
                    o4b.v(i12, false).M(j16);
                }
                d2bVar.dismiss();
                pl.e3(new wua((byte) 2));
                return;
            case 17:
                o4b o4bVar = (o4b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                e97 e97Var = (e97) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = o4bVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                kh7.s1(i14).k4(tL_messages_messages.users, false);
                kh7.s1(i14).d4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    e97Var.k = tL_messages_messages.messages.get(0);
                    o4bVar.k0(e97Var, j17, runnable, true);
                    return;
                }
            case 18:
                o4b o4bVar2 = (o4b) this.d;
                yjc yjcVar = (yjc) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (o4bVar2.e) {
                    o4bVar2.e(j18, tLObject9, tL_textWithEntities, yjcVar);
                    return;
                } else {
                    o4b.c("NO_BALANCE");
                    yjcVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                pl.f3(new ha6(profileActivity2, (byte) 29), 200L);
                c41 b0 = c41.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = ag6.M0(2131744707, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = pl.U2(ag6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                m4b m4bVar = (m4b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                kh7 kh7Var5 = (kh7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                m4bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new pc7(kh7Var5, tLObject10, (byte) 7));
                    return;
                }
                if (tL_error3 != null) {
                    m4bVar.b.f((int) (-m4bVar.h), m4bVar.c(), m4bVar.g);
                    rt7.f(m4bVar.q.a).k(rt7.q1, Long.valueOf(e97.B0(m4bVar.b.k)), Integer.valueOf(m4bVar.b.f1()), m4bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = m4bVar.a.a;
                        bw1 bw1Var = m4bVar.c;
                        if (j21 >= 0) {
                            str2 = bjc.l(bw1Var.getMessagesController().X1(Long.valueOf(m4bVar.a.a)));
                        } else {
                            TLRPC.Chat M02 = bw1Var.getMessagesController().M0(Long.valueOf(-m4bVar.a.a));
                            str2 = M02 == null ? "" : M02.title;
                        }
                        String str12 = str2;
                        Context parentActivity = m4bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.H1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new h6b(parentActivity, m4bVar.c.getResourceProvider(), j20, 5, str12, new l4b(m4bVar, j20, b2), 0L).show();
                    }
                    m4bVar.q.Q(false);
                    m4bVar.q.L();
                    return;
                }
                return;
            case 21:
                k7b k7bVar = (k7b) this.d;
                long j22 = this.b;
                o4b o4bVar3 = (o4b) this.e;
                e97 e97Var2 = (e97) this.c;
                bw1 bw1Var2 = (bw1) this.f;
                id6 id6Var = k7bVar.H1;
                long j23 = k7bVar.u1;
                if (id6Var == null) {
                    m4b c0 = o4bVar3.c0(e97Var2, bw1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        pl.e3(new pza((Object) k7bVar, (Object) c0, (byte) 14));
                        return;
                    }
                    return;
                }
                int intValue = id6Var.a.f(Long.valueOf(j22)).intValue();
                k7bVar.G1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    k7bVar.dismiss();
                    return;
                } else {
                    pl.e3(new u6b(k7bVar, b3));
                    return;
                }
            case 22:
                ncc nccVar = (ncc) this.d;
                icc iccVar = (icc) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (nccVar) {
                    arrayList2 = iccVar.b;
                    arrayList3 = iccVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((akc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), iccVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            nccVar.L(j24, false);
                            rt7.e().k(rt7.U4, 1, ag6.M0(2131743542, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            rt7.e().k(rt7.U4, 1, ag6.M0(2131743543, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((akc) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, iccVar.d);
                    }
                }
                synchronized (nccVar) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        nccVar.y.remove(arrayList2.get(i17));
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
                z8d z8dVar = (z8d) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                z8dVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ me7(ju0 ju0Var, qd qdVar, TLObject tLObject, long j, fkc fkcVar) {
        this.a = (byte) 1;
        this.d = ju0Var;
        this.e = qdVar;
        this.f = tLObject;
        this.b = j;
        this.c = fkcVar;
    }

    public /* synthetic */ me7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ me7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ me7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ me7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
