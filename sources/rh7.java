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
import org.telegram.tlgen.TLMethod_messages_getSavedReactionTags;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rh7(y8b y8bVar, TLObject tLObject, pk7 pk7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = y8bVar;
        this.c = tLObject;
        this.d = pk7Var;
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
        aic aicVar = (aic) this.d;
        uhc uhcVar = (uhc) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (aicVar) {
            arrayList = uhcVar.b;
            arrayList2 = uhcVar.d;
            arrayList3 = uhcVar.c;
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
                xhc xhcVar = (xhc) pair.first;
                xhc xhcVar2 = (xhc) pair.second;
                xhc xhcVar3 = new xhc();
                if (xhcVar2 != null && (tL_textWithEntities5 = xhcVar2.a) != null) {
                    xhcVar3.a = tL_textWithEntities5;
                } else if (xhcVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    xhcVar3.a = qgc.I0(xhcVar.a, tL_textWithEntities);
                }
                if (xhcVar.b.size() != (xhcVar2 == null ? 0 : xhcVar2.b.size())) {
                    ArrayList arrayList6 = xhcVar.b;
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
                        xhcVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (xhcVar2 != null) {
                        xhcVar3.b = xhcVar2.b;
                    }
                }
                if (xhcVar2 != null && (tL_textWithEntities3 = xhcVar2.c) != null) {
                    xhcVar3.c = tL_textWithEntities3;
                } else if (xhcVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    xhcVar3.c = qgc.I0(xhcVar.c, tL_textWithEntities2);
                }
                arrayList5.add(xhcVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((xpc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (xhc) arrayList5.get(i13), uhcVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    aicVar.L(j, false);
                    xw7.e().k(xw7.X4, 1, wi6.M0(2131743423, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    xw7.e().k(xw7.X4, 1, wi6.M0(2131743424, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((xpc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, uhcVar.e);
                    }
                    synchronized (aicVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            aicVar.y.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (aicVar) {
            }
        }
        i = 0;
        synchronized (aicVar) {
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
    
        zf4.g(r0, r5);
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
        r8b r8bVar;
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
                pk7 pk7Var = (pk7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                cqc cqcVar = (cqc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                pk7Var.m4(updates.users, false);
                pk7Var.f4(updates.chats, false);
                if (cqcVar != null) {
                    cqcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    dk.f(pk7Var.currentAccount, pk7Var.M0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                pu0 pu0Var = (pu0) this.d;
                de deVar = (de) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                cqc cqcVar2 = (cqc) this.c;
                deVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    pk7.u1(pu0Var.a).m4(connectedstarrefbots.users, false);
                    for (int i4 = 0; i4 < connectedstarrefbots.connected_bots.size(); i4++) {
                        if (connectedstarrefbots.connected_bots.get(i4).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i4).revoked) {
                            cqcVar2.a(connectedstarrefbots.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                cqcVar2.a(null);
                return;
            case 2:
                ji2 ji2Var = (ji2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                xf2 xf2Var = new xf2(j3, ji2Var.N, null, ji2Var.E, tL_chatBannedRights, str4, 1, true, false, null);
                xf2Var.Y0 = new uh2(ji2Var, tLObject2);
                ji2Var.presentFragment(xf2Var);
                return;
            case 3:
                ji2 ji2Var2 = (ji2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                xf2 xf2Var2 = new xf2(j4, ji2Var2.N, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                xf2Var2.Y0 = new vh2(ji2Var2, tLObject3);
                ji2Var2.presentFragment(xf2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                en3 en3Var = (en3) this.d;
                en7 en7Var = (en7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = en7Var.b;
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
                                zf4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                bm.g3(new dn3(en3Var, b));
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
                bm.g3(new dn3(en3Var, b));
                return;
            case 6:
                en3 en3Var2 = (en3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                dn3 dn3Var = (dn3) this.f;
                pk7.u1(en3Var2.a).m4(arrayList5, true);
                en3Var2.h.addAll(arrayList5);
                en3Var2.f = j6;
                en3Var2.g = str7;
                en3Var2.e = TextUtils.isEmpty(str7);
                en3Var2.d = true;
                dn3Var.run();
                return;
            case 7:
                a45 a45Var = (a45) this.d;
                r8b r8bVar2 = (r8b) this.e;
                long j7 = this.b;
                cqc cqcVar3 = (cqc) this.c;
                Context context = (Context) this.f;
                h31 h31Var = a45Var.a2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) bm.W2(i6 == 1 ? wi6.M0(2131749863, str3) : wi6.a0(str3, str3, 2131749859, a45Var.U1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < r8bVar2.l.size() && hashSet.size() < i3) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) r8bVar2.l.get(i7);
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
                        spannableStringBuilder2.append((CharSequence) wi6.a0(null, null, 2131749857, qi3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new bn(document2, h31Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            r8bVar2 = r8bVar2;
                        }
                        r8bVar = r8bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) bm.H2(bm.m2(spannableStringBuilder2, new bh2(a45Var, cqcVar3, j7, (byte) 23)), true));
                    } else {
                        r8bVar = r8bVar2;
                        spannableStringBuilder.append((CharSequence) bm.H2(bm.m2(wi6.M0(2131749858, null), new gh1(context, (byte) 2)), true));
                    }
                    h31 h31Var2 = i6 == 0 ? h31Var : a45Var.b2;
                    h31Var2.setText(spannableStringBuilder);
                    h31Var2.setMaxWidth(in5.a(h31Var2.getText(), h31Var2.getPaint()));
                    i6++;
                    r8bVar2 = r8bVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                de deVar2 = (de) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                vm7 vm7Var = (vm7) this.f;
                try {
                    deVar2.dismiss();
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    b36.y1 = joinaspeers.peers;
                    b36.A1 = j8;
                    b36.z1 = SystemClock.elapsedRealtime();
                    int i8 = k5Var.a;
                    b36.B1 = i8;
                    pk7.u1(i8).f4(joinaspeers.chats, false);
                    pk7.u1(k5Var.a).m4(joinaspeers.users, false);
                    vm7Var.p(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                pk7 pk7Var2 = (pk7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                mk7 mk7Var = (mk7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    pk7Var2.v1.l(j9);
                    return;
                }
                pk7Var2.getClass();
                mk7Var.c = SystemClock.elapsedRealtime();
                mk7Var.d = false;
                mk7Var.a = arrayList6;
                mk7Var.b = num;
                pk7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                pk7 pk7Var3 = (pk7) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                long j10 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLMethod_messages_getSavedReactionTags tLMethod_messages_getSavedReactionTags = (TLMethod_messages_getSavedReactionTags) this.f;
                if (tLObject5 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject5;
                    pk7Var3.U4.k(j10, tL_messages_savedReactionsTags);
                    pk7Var3.getNotificationCenter().k(xw7.n3, Long.valueOf(j10));
                    pk7Var3.K4(j10, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject5 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tLMethod_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    pk7Var3.U4.k(j10, tL_messages_savedReactionsTags2);
                    pk7Var3.getNotificationCenter().k(xw7.n3, Long.valueOf(j10));
                    pk7Var3.K4(j10, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 11:
                pk7 pk7Var4 = (pk7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject6 = (TLObject) this.c;
                long j11 = this.b;
                um1 um1Var = (um1) this.f;
                boolean z3 = tL_error == null && (tLObject6 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = pk7Var4.Z3.edit();
                    pk7Var4.g4(edit, j11, false);
                    edit.putBoolean("dialog_bar_archived" + j11, false);
                    edit.apply();
                    pk7Var4.getNotificationCenter().k(3, new Object[0]);
                    pk7Var4.getNotificationCenter().k(82, Long.valueOf(j11));
                    pk7Var4.k3(pk7Var4.Z1(Long.valueOf(j11)), null, true);
                }
                um1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                xv6 xv6Var = (xv6) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (xv6Var.g != null) {
                    try {
                        new File(xv6Var.g).delete();
                    } catch (Exception e4) {
                        zf4.g(e4, true);
                    }
                }
                xv6Var.d = j12;
                xv6Var.g = str8;
                xv6Var.e = null;
                xv6Var.f = null;
                photoViewer.p5.b.setLoading(false);
                qn8 qn8Var = photoViewer.d;
                if (qn8Var != null) {
                    qn8Var.X(photoViewer.O4);
                }
                wl8 wl8Var = photoViewer.h1;
                if (wl8Var != null) {
                    wl8Var.setImage(bitmap);
                }
                photoViewer.p2(0);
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
                RectF rectF = ProfileActivity.g7;
                zArr[0] = true;
                bm.r(profileActivity.E5);
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    ((TL_stories.StoryItem) arrayList7.get(i9)).pinned = zArr2[i9];
                }
                profileActivity.getMessagesController().Q1().q0(j13, arrayList7, false);
                return;
            case 14:
                pia piaVar = (pia) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final d86 d86Var = (d86) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                gia giaVar = new gia(piaVar);
                giaVar.b = arrayList8;
                giaVar.j = j14;
                giaVar.g = piaVar.getMessagesController().l1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i10 = 0;
                String str9 = "zip";
                while (i10 < size + 1) {
                    Uri uri2 = i10 == 0 ? uri : (Uri) arrayList8.get(i10 - 1);
                    if (uri2 == null || bm.K1(uri2, b3)) {
                        arrayList = arrayList8;
                        i2 = i10;
                        str = str9;
                        if (i2 == 0) {
                            final byte b4 = 0;
                            bm.g3(new Runnable() { // from class: uha
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    d86 d86Var2 = d86Var;
                                    switch (b5) {
                                        case 0:
                                            d86Var2.run(0L);
                                            break;
                                        case 1:
                                            d86Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, wi6.M0(2131748922, null), 0).show();
                                            d86Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String s = uf4.s(MediaController.x(uri));
                        String str10 = (s == null || !s.endsWith(".zip")) ? "txt" : str9;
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
                                    zf4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    zf4.g(e, z2);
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
                                zf4.g(e, z2);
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
                                    giaVar.h += length;
                                    if (i2 != 0) {
                                        giaVar.f.add(p);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b5 = 2;
                                            bm.g3(new Runnable() { // from class: uha
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b52 = b5;
                                                    d86 d86Var2 = d86Var;
                                                    switch (b52) {
                                                        case 0:
                                                            d86Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            d86Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, wi6.M0(2131748922, null), 0).show();
                                                            d86Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        giaVar.a = p;
                                    }
                                    giaVar.c.add(p);
                                    hashMap.put(p, giaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b6 = 1;
                                bm.g3(new Runnable() { // from class: uha
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        d86 d86Var2 = d86Var;
                                        switch (b52) {
                                            case 0:
                                                d86Var2.run(0L);
                                                break;
                                            case 1:
                                                d86Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, wi6.M0(2131748922, null), 0).show();
                                                d86Var2.run(0L);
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
                bm.g3(new rh7((Object) piaVar, (Object) hashMap, j14, (Object) giaVar, (Object) d86Var, (byte) 15));
                return;
            case 15:
                pia piaVar2 = (pia) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                gia giaVar2 = (gia) this.c;
                d86 d86Var2 = (d86) this.f;
                piaVar2.y.putAll(hashMap2);
                piaVar2.E.k(j15, giaVar2);
                piaVar2.getFileLoader().j0(giaVar2.a, false, true, 0L, 67108864, true);
                piaVar2.getNotificationCenter().k(xw7.x1, Long.valueOf(j15));
                d86Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    zf4.g(th9, true);
                    return;
                }
            case 16:
                o6b o6bVar = (o6b) this.d;
                r11 r11Var = (r11) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                r11Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        o6bVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        o6bVar.j().t(wi6.M0(2131743356, null), null).k(false);
                        return;
                    }
                }
                int i11 = o6bVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull a2 = pk7.u1(i11).a2(j16);
                    if (a2 != null) {
                        int max = Math.max(0, a2.stargifts_count - 1);
                        a2.stargifts_count = max;
                        if (max <= 0) {
                            a2.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull N0 = pk7.u1(i11).N0(-j16);
                    if (N0 != null) {
                        int max2 = Math.max(0, N0.stargifts_count - 1);
                        N0.stargifts_count = max2;
                        if (max2 <= 0) {
                            N0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = o6bVar.z2;
                int i12 = o6bVar.a;
                if (savedStarGift2 != null) {
                    a9b v = a9b.v(i12, false);
                    TL_stars.SavedStarGift savedStarGift3 = o6bVar.z2;
                    if (savedStarGift3 != null) {
                        r8b D = v.D(j16, false);
                        if (D != null) {
                            D.n(savedStarGift3);
                        }
                        q8b q8bVar = (q8b) v.K.get(j16);
                        if (q8bVar != null) {
                            ArrayList arrayList9 = q8bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                r8b e10 = q8bVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.n(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    q8bVar.o(tL_starGiftCollection.collection_id);
                                }
                            }
                            r8b r8bVar3 = q8bVar.g;
                            if (r8bVar3 != null) {
                                r8bVar3.n(savedStarGift3);
                            }
                            if (z4) {
                                q8bVar.j();
                                xw7.f(q8bVar.a).k(xw7.N3, Long.valueOf(q8bVar.b), q8bVar);
                            }
                        }
                    }
                } else {
                    a9b.v(i12, false).M(j16);
                }
                o6bVar.dismiss();
                bm.g3(new g4b((byte) 0));
                return;
            case 17:
                a9b a9bVar = (a9b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                fc7 fc7Var = (fc7) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = a9bVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                pk7.u1(i14).m4(tL_messages_messages.users, false);
                pk7.u1(i14).f4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    fc7Var.k = tL_messages_messages.messages.get(0);
                    a9bVar.k0(fc7Var, j17, runnable, true);
                    return;
                }
            case 18:
                a9b a9bVar2 = (a9b) this.d;
                vpc vpcVar = (vpc) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (a9bVar2.e) {
                    a9bVar2.e(j18, tLObject9, tL_textWithEntities, vpcVar);
                    return;
                } else {
                    a9b.c("NO_BALANCE");
                    vpcVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                bm.h3(new ed6(profileActivity2, (byte) 29), 200L);
                j41 b0 = j41.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = wi6.M0(2131744590, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = bm.W2(wi6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                y8b y8bVar = (y8b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                pk7 pk7Var5 = (pk7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                y8bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new af7(pk7Var5, tLObject10, (byte) 8));
                    return;
                }
                if (tL_error3 != null) {
                    y8bVar.b.f((int) (-y8bVar.h), y8bVar.c(), y8bVar.g);
                    xw7.f(y8bVar.q.a).k(xw7.q1, Long.valueOf(fc7.E0(y8bVar.b.k)), Integer.valueOf(y8bVar.b.i1()), y8bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = y8bVar.a.a;
                        zv1 zv1Var = y8bVar.c;
                        if (j21 >= 0) {
                            str2 = moc.l(zv1Var.getMessagesController().Z1(Long.valueOf(y8bVar.a.a)));
                        } else {
                            TLRPC.Chat M02 = zv1Var.getMessagesController().M0(Long.valueOf(-y8bVar.a.a));
                            str2 = M02 == null ? "" : M02.title;
                        }
                        String str12 = str2;
                        Context parentActivity = y8bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.L1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new uab(parentActivity, y8bVar.c.getResourceProvider(), j20, 5, str12, new x8b(y8bVar, j20, b2), 0L).show();
                    }
                    y8bVar.q.Q(false);
                    y8bVar.q.L();
                    return;
                }
                return;
            case 21:
                wbb wbbVar = (wbb) this.d;
                long j22 = this.b;
                a9b a9bVar3 = (a9b) this.e;
                fc7 fc7Var2 = (fc7) this.c;
                zv1 zv1Var2 = (zv1) this.f;
                eg6 eg6Var = wbbVar.H1;
                long j23 = wbbVar.u1;
                if (eg6Var == null) {
                    y8b c0 = a9bVar3.c0(fc7Var2, zv1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        bm.g3(new c7b((Object) wbbVar, (Object) c0, (byte) 5));
                        return;
                    }
                    return;
                }
                int intValue = eg6Var.a.f(Long.valueOf(j22)).intValue();
                wbbVar.G1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    wbbVar.dismiss();
                    return;
                } else {
                    bm.g3(new gbb(wbbVar, b3));
                    return;
                }
            case 22:
                aic aicVar = (aic) this.d;
                vhc vhcVar = (vhc) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (aicVar) {
                    arrayList2 = vhcVar.b;
                    arrayList3 = vhcVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((xpc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), vhcVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            aicVar.L(j24, false);
                            xw7.e().k(xw7.X4, 1, wi6.M0(2131743423, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            xw7.e().k(xw7.X4, 1, wi6.M0(2131743424, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((xpc) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, vhcVar.d);
                    }
                }
                synchronized (aicVar) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        aicVar.y.remove(arrayList2.get(i17));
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
                ffd ffdVar = (ffd) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                ffdVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ rh7(pu0 pu0Var, de deVar, TLObject tLObject, long j, cqc cqcVar) {
        this.a = (byte) 1;
        this.d = pu0Var;
        this.e = deVar;
        this.f = tLObject;
        this.b = j;
        this.c = cqcVar;
    }

    public /* synthetic */ rh7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ rh7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ rh7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ rh7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
