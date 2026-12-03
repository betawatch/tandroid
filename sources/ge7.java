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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ge7(z2b z2bVar, TLObject tLObject, yg7 yg7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = z2bVar;
        this.c = tLObject;
        this.d = yg7Var;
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
        yac yacVar = (yac) this.d;
        sac sacVar = (sac) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (yacVar) {
            arrayList = sacVar.b;
            arrayList2 = sacVar.d;
            arrayList3 = sacVar.c;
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
                vac vacVar = (vac) pair.first;
                vac vacVar2 = (vac) pair.second;
                vac vacVar3 = new vac();
                if (vacVar2 != null && (tL_textWithEntities5 = vacVar2.a) != null) {
                    vacVar3.a = tL_textWithEntities5;
                } else if (vacVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    vacVar3.a = o9c.G0(vacVar.a, tL_textWithEntities);
                }
                if (vacVar.b.size() != (vacVar2 == null ? 0 : vacVar2.b.size())) {
                    ArrayList arrayList6 = vacVar.b;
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
                        vacVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (vacVar2 != null) {
                        vacVar3.b = vacVar2.b;
                    }
                }
                if (vacVar2 != null && (tL_textWithEntities3 = vacVar2.c) != null) {
                    vacVar3.c = tL_textWithEntities3;
                } else if (vacVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    vacVar3.c = o9c.G0(vacVar.c, tL_textWithEntities2);
                }
                arrayList5.add(vacVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((kic) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (vac) arrayList5.get(i13), sacVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    yacVar.K(j, false);
                    ds7.e().k(ds7.S4, 1, of6.M0(2131743587, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    ds7.e().k(ds7.S4, 1, of6.M0(2131743588, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((kic) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, sacVar.e);
                    }
                    synchronized (yacVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            yacVar.x.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (yacVar) {
            }
        }
        i = 0;
        synchronized (yacVar) {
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
    
        ue4.g(r0, r5);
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
        s2b s2bVar;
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
                yg7 yg7Var = (yg7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                pic picVar = (pic) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                yg7Var.i4(updates.users, false);
                yg7Var.b4(updates.chats, false);
                if (picVar != null) {
                    picVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    qj.f(yg7Var.currentAccount, yg7Var.M0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                iu0 iu0Var = (iu0) this.d;
                pd pdVar = (pd) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                pic picVar2 = (pic) this.c;
                pdVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    yg7.s1(iu0Var.a).i4(connectedstarrefbots.users, false);
                    for (int i3 = 0; i3 < connectedstarrefbots.connected_bots.size(); i3++) {
                        if (connectedstarrefbots.connected_bots.get(i3).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i3).revoked) {
                            picVar2.a(connectedstarrefbots.connected_bots.get(i3));
                            return;
                        }
                    }
                }
                picVar2.a(null);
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
                oj7 oj7Var = (oj7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = oj7Var.b;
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
                                ue4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                ol.d3(new hm3(im3Var, b));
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
                ol.d3(new hm3(im3Var, b));
                return;
            case 6:
                im3 im3Var2 = (im3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                hm3 hm3Var = (hm3) this.f;
                yg7.s1(im3Var2.a).i4(arrayList5, true);
                im3Var2.h.addAll(arrayList5);
                im3Var2.f = j6;
                im3Var2.g = str7;
                im3Var2.e = TextUtils.isEmpty(str7);
                im3Var2.d = true;
                hm3Var.run();
                return;
            case 7:
                g15 g15Var = (g15) this.d;
                s2b s2bVar2 = (s2b) this.e;
                long j7 = this.b;
                pic picVar3 = (pic) this.c;
                Context context = (Context) this.f;
                z21 z21Var = g15Var.a2;
                int i5 = 0;
                while (i5 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ol.T2(i5 == 1 ? of6.M0(2131749901, str3) : of6.a0(str3, str3, 2131749897, g15Var.U1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i6 = 0;
                    while (i6 < s2bVar2.l.size() && hashSet.size() < b2) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) s2bVar2.l.get(i6);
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
                        spannableStringBuilder2.append((CharSequence) of6.a0(null, null, 2131749895, uh3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new om(document2, z21Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            s2bVar2 = s2bVar2;
                        }
                        s2bVar = s2bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) ol.E2(ol.j2(spannableStringBuilder2, new kg2(g15Var, picVar3, j7, (byte) 23)), true));
                    } else {
                        s2bVar = s2bVar2;
                        spannableStringBuilder.append((CharSequence) ol.E2(ol.j2(of6.M0(2131749896, null), new yg1(context, (byte) 2)), true));
                    }
                    z21 z21Var2 = i5 == 0 ? z21Var : g15Var.b2;
                    z21Var2.setText(spannableStringBuilder);
                    z21Var2.setMaxWidth(ek5.a(z21Var2.getText(), z21Var2.getPaint()));
                    i5++;
                    s2bVar2 = s2bVar;
                    b2 = 3;
                    str3 = null;
                }
                return;
            case 8:
                pd pdVar2 = (pd) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                fj7 fj7Var = (fj7) this.f;
                try {
                    pdVar2.dismiss();
                } catch (Exception e3) {
                    ue4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    xz5.y1 = joinaspeers.peers;
                    xz5.A1 = j8;
                    xz5.z1 = SystemClock.elapsedRealtime();
                    int i7 = k5Var.a;
                    xz5.B1 = i7;
                    yg7.s1(i7).b4(joinaspeers.chats, false);
                    yg7.s1(k5Var.a).i4(joinaspeers.users, false);
                    fj7Var.i(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                yg7 yg7Var2 = (yg7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                vg7 vg7Var = (vg7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    yg7Var2.t1.l(j9);
                    return;
                }
                yg7Var2.getClass();
                vg7Var.c = SystemClock.elapsedRealtime();
                vg7Var.d = false;
                vg7Var.a = arrayList6;
                vg7Var.b = num;
                yg7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                yg7 yg7Var3 = (yg7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject5 = (TLObject) this.c;
                long j10 = this.b;
                qm1 qm1Var = (qm1) this.f;
                boolean z3 = tL_error == null && (tLObject5 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = yg7Var3.X3.edit();
                    yg7Var3.c4(edit, j10, false);
                    edit.putBoolean("dialog_bar_archived" + j10, false);
                    edit.apply();
                    yg7Var3.getNotificationCenter().k(3, new Object[0]);
                    yg7Var3.getNotificationCenter().k(80, Long.valueOf(j10));
                    yg7Var3.h3(yg7Var3.X1(Long.valueOf(j10)), null, true);
                }
                qm1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 11:
                yg7 yg7Var4 = (yg7) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                long j11 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = (TLRPC.TL_messages_getSavedReactionTags) this.f;
                if (tLObject6 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject6;
                    yg7Var4.Q4.k(j11, tL_messages_savedReactionsTags);
                    yg7Var4.getNotificationCenter().k(ds7.i3, Long.valueOf(j11));
                    yg7Var4.G4(j11, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject6 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tL_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    yg7Var4.Q4.k(j11, tL_messages_savedReactionsTags2);
                    yg7Var4.getNotificationCenter().k(ds7.i3, Long.valueOf(j11));
                    yg7Var4.G4(j11, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                ks6 ks6Var = (ks6) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (ks6Var.g != null) {
                    try {
                        new File(ks6Var.g).delete();
                    } catch (Exception e4) {
                        ue4.g(e4, true);
                    }
                }
                ks6Var.d = j12;
                ks6Var.g = str8;
                ks6Var.e = null;
                ks6Var.f = null;
                photoViewer.p5.b.setLoading(false);
                gi8 gi8Var = photoViewer.d;
                if (gi8Var != null) {
                    gi8Var.X(photoViewer.O4);
                }
                og8 og8Var = photoViewer.h1;
                if (og8Var != null) {
                    og8Var.setImage(bitmap);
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
                ol.r(profileActivity.D5);
                for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                    ((TL_stories.StoryItem) arrayList7.get(i8)).pinned = zArr2[i8];
                }
                profileActivity.getMessagesController().O1().q0(j13, arrayList7, false);
                return;
            case 14:
                cda cdaVar = (cda) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final a56 a56Var = (a56) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                tca tcaVar = new tca(cdaVar);
                tcaVar.b = arrayList8;
                tcaVar.j = j14;
                tcaVar.g = cdaVar.getMessagesController().j1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i9 = 0;
                String str9 = "zip";
                while (i9 < size + 1) {
                    Uri uri2 = i9 == 0 ? uri : (Uri) arrayList8.get(i9 - 1);
                    if (uri2 == null || ol.H1(uri2, b4)) {
                        arrayList = arrayList8;
                        i2 = i9;
                        str = str9;
                        if (i2 == 0) {
                            final byte b5 = 0;
                            ol.d3(new Runnable() { // from class: gca
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    a56 a56Var2 = a56Var;
                                    switch (b6) {
                                        case 0:
                                            a56Var2.run(0L);
                                            break;
                                        case 1:
                                            a56Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, of6.M0(2131748996, null), 0).show();
                                            a56Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String r = pe4.r(MediaController.x(uri));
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
                                                    File q = MediaController.q(name);
                                                    p = q.getAbsolutePath();
                                                    FileOutputStream fileOutputStream = new FileOutputStream(q);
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
                                    ue4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    ue4.g(e, z2);
                                    file.delete();
                                    if (p != null) {
                                    }
                                    i9 = i2 + 1;
                                    str9 = str;
                                    arrayList8 = arrayList;
                                    b4 = 0;
                                }
                                file.delete();
                                if (p != null) {
                                }
                                i9 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b4 = 0;
                            } catch (Exception e9) {
                                e = e9;
                                z2 = true;
                                ue4.g(e, z2);
                                file.delete();
                                if (p != null) {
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
                        if (p != null) {
                            str = str9;
                        } else {
                            File file2 = new File(p);
                            if (file2.exists()) {
                                long length = file2.length();
                                if (length != 0) {
                                    str = str9;
                                    tcaVar.h += length;
                                    if (i2 != 0) {
                                        tcaVar.f.add(p);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b6 = 2;
                                            ol.d3(new Runnable() { // from class: gca
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b62 = b6;
                                                    a56 a56Var2 = a56Var;
                                                    switch (b62) {
                                                        case 0:
                                                            a56Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            a56Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, of6.M0(2131748996, null), 0).show();
                                                            a56Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        tcaVar.a = p;
                                    }
                                    tcaVar.c.add(p);
                                    hashMap.put(p, tcaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b7 = 1;
                                ol.d3(new Runnable() { // from class: gca
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b7;
                                        a56 a56Var2 = a56Var;
                                        switch (b62) {
                                            case 0:
                                                a56Var2.run(0L);
                                                break;
                                            case 1:
                                                a56Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, of6.M0(2131748996, null), 0).show();
                                                a56Var2.run(0L);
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
                ol.d3(new ge7((Object) cdaVar, (Object) hashMap, j14, (Object) tcaVar, (Object) a56Var, (byte) 15));
                return;
            case 15:
                cda cdaVar2 = (cda) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                tca tcaVar2 = (tca) this.c;
                a56 a56Var2 = (a56) this.f;
                cdaVar2.y.putAll(hashMap2);
                cdaVar2.E.k(j15, tcaVar2);
                cdaVar2.getFileLoader().i0(tcaVar2.a, false, true, 0L, 67108864, true);
                cdaVar2.getNotificationCenter().k(ds7.v1, Long.valueOf(j15));
                a56Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    ue4.g(th9, true);
                    return;
                }
            case 16:
                p0b p0bVar = (p0b) this.d;
                j11 j11Var = (j11) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                j11Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        p0bVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        p0bVar.j().t(of6.M0(2131743520, null), null).k(false);
                        return;
                    }
                }
                int i10 = p0bVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull Y1 = yg7.s1(i10).Y1(j16);
                    if (Y1 != null) {
                        int max = Math.max(0, Y1.stargifts_count - 1);
                        Y1.stargifts_count = max;
                        if (max <= 0) {
                            Y1.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull N0 = yg7.s1(i10).N0(-j16);
                    if (N0 != null) {
                        int max2 = Math.max(0, N0.stargifts_count - 1);
                        N0.stargifts_count = max2;
                        if (max2 <= 0) {
                            N0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = p0bVar.w2;
                int i11 = p0bVar.a;
                if (savedStarGift2 != null) {
                    b3b v = b3b.v(i11, false);
                    TL_stars.SavedStarGift savedStarGift3 = p0bVar.w2;
                    if (savedStarGift3 != null) {
                        s2b D = v.D(j16, false);
                        if (D != null) {
                            D.m(savedStarGift3);
                        }
                        r2b r2bVar = (r2b) v.K.get(j16);
                        if (r2bVar != null) {
                            ArrayList arrayList9 = r2bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i12 = 0;
                            while (i12 < size2) {
                                Object obj = arrayList9.get(i12);
                                i12++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                s2b e10 = r2bVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.m(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    r2bVar.n(tL_starGiftCollection.collection_id);
                                }
                            }
                            s2b s2bVar3 = r2bVar.g;
                            if (s2bVar3 != null) {
                                s2bVar3.m(savedStarGift3);
                            }
                            if (z4) {
                                r2bVar.j();
                                ds7.f(r2bVar.a).k(ds7.I3, Long.valueOf(r2bVar.b), r2bVar);
                            }
                        }
                    }
                } else {
                    b3b.v(i11, false).M(j16);
                }
                p0bVar.dismiss();
                ol.d3(new gya((byte) 0));
                return;
            case 17:
                b3b b3bVar = (b3b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                s87 s87Var = (s87) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i13 = b3bVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                yg7.s1(i13).i4(tL_messages_messages.users, false);
                yg7.s1(i13).b4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    s87Var.k = tL_messages_messages.messages.get(0);
                    b3bVar.k0(s87Var, j17, runnable, true);
                    return;
                }
            case 18:
                b3b b3bVar2 = (b3b) this.d;
                iic iicVar = (iic) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (b3bVar2.e) {
                    b3bVar2.e(j18, tLObject9, tL_textWithEntities, iicVar);
                    return;
                } else {
                    b3b.c("NO_BALANCE");
                    iicVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                ol.e3(new n09(profileActivity2, b3), 200L);
                b41 b0 = b41.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = of6.M0(2131744752, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = ol.T2(of6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                z2b z2bVar = (z2b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                yg7 yg7Var5 = (yg7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                z2bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.c(new ec7(yg7Var5, tLObject10, (byte) 7));
                    return;
                }
                if (tL_error3 != null) {
                    z2bVar.b.f((int) (-z2bVar.h), z2bVar.c(), z2bVar.g);
                    ds7.f(z2bVar.q.a).k(ds7.o1, Long.valueOf(s87.B0(z2bVar.b.k)), Integer.valueOf(z2bVar.b.e1()), z2bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = z2bVar.a.a;
                        bw1 bw1Var = z2bVar.c;
                        if (j21 >= 0) {
                            str2 = lhc.l(bw1Var.getMessagesController().X1(Long.valueOf(z2bVar.a.a)));
                        } else {
                            TLRPC.Chat M02 = bw1Var.getMessagesController().M0(Long.valueOf(-z2bVar.a.a));
                            str2 = M02 == null ? "" : M02.title;
                        }
                        String str12 = str2;
                        Context parentActivity = z2bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.H1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new u4b(parentActivity, z2bVar.c.getResourceProvider(), j20, 5, str12, new y2b(z2bVar, j20, b3), 0L).show();
                    }
                    z2bVar.q.Q(false);
                    z2bVar.q.L();
                    return;
                }
                return;
            case 21:
                v5b v5bVar = (v5b) this.d;
                long j22 = this.b;
                b3b b3bVar3 = (b3b) this.e;
                s87 s87Var2 = (s87) this.c;
                bw1 bw1Var2 = (bw1) this.f;
                xc6 xc6Var = v5bVar.H1;
                long j23 = v5bVar.u1;
                if (xc6Var == null) {
                    z2b c0 = b3bVar3.c0(s87Var2, bw1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        ol.d3(new o2b(v5bVar, c0, b2));
                        return;
                    }
                    return;
                }
                int intValue = xc6Var.a.f(Long.valueOf(j22)).intValue();
                v5bVar.G1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    v5bVar.dismiss();
                    return;
                } else {
                    ol.d3(new f5b(v5bVar, b4));
                    return;
                }
            case 22:
                yac yacVar = (yac) this.d;
                tac tacVar = (tac) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (yacVar) {
                    arrayList2 = tacVar.b;
                    arrayList3 = tacVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i14 = 0; i14 < min; i14++) {
                        ((kic) arrayList3.get(i14)).a((Integer) arrayList2.get(i14), arrayList10.get(i14), tacVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            yacVar.K(j24, false);
                            ds7.e().k(ds7.S4, 1, of6.M0(2131743587, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            ds7.e().k(ds7.S4, 1, of6.M0(2131743588, null));
                        }
                    }
                    for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                        ((kic) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), null, tacVar.d);
                    }
                }
                synchronized (yacVar) {
                    for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                        yacVar.x.remove(arrayList2.get(i16));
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
                i7d i7dVar = (i7d) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                i7dVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ ge7(iu0 iu0Var, pd pdVar, TLObject tLObject, long j, pic picVar) {
        this.a = (byte) 1;
        this.d = iu0Var;
        this.e = pdVar;
        this.f = tLObject;
        this.b = j;
        this.c = picVar;
    }

    public /* synthetic */ ge7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ge7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ge7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ ge7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
