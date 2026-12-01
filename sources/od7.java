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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class od7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ od7(g2b g2bVar, TLObject tLObject, fg7 fg7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = g2bVar;
        this.c = tLObject;
        this.d = fg7Var;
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
        dac dacVar = (dac) this.d;
        x9c x9cVar = (x9c) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (dacVar) {
            arrayList = x9cVar.b;
            arrayList2 = x9cVar.d;
            arrayList3 = x9cVar.c;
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
                aac aacVar = (aac) pair.first;
                aac aacVar2 = (aac) pair.second;
                aac aacVar3 = new aac();
                if (aacVar2 != null && (tL_textWithEntities5 = aacVar2.a) != null) {
                    aacVar3.a = tL_textWithEntities5;
                } else if (aacVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    aacVar3.a = u8c.G0(aacVar.a, tL_textWithEntities);
                }
                if (aacVar.b.size() != (aacVar2 == null ? 0 : aacVar2.b.size())) {
                    ArrayList arrayList6 = aacVar.b;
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
                        aacVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (aacVar2 != null) {
                        aacVar3.b = aacVar2.b;
                    }
                }
                if (aacVar2 != null && (tL_textWithEntities3 = aacVar2.c) != null) {
                    aacVar3.c = tL_textWithEntities3;
                } else if (aacVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    aacVar3.c = u8c.G0(aacVar.c, tL_textWithEntities2);
                }
                arrayList5.add(aacVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((nhc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (aac) arrayList5.get(i13), x9cVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    dacVar.K(j, false);
                    nr7.e().k(nr7.S4, 1, ve6.M0(2131743593, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    nr7.e().k(nr7.S4, 1, ve6.M0(2131743594, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((nhc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, x9cVar.e);
                    }
                    synchronized (dacVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            dacVar.x.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (dacVar) {
            }
        }
        i = 0;
        synchronized (dacVar) {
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
    
        ae4.g(r0, r5);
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
        z1b z1bVar;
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
                fg7 fg7Var = (fg7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                shc shcVar = (shc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                fg7Var.j4(updates.users, false);
                fg7Var.c4(updates.chats, false);
                if (shcVar != null) {
                    shcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    ij.f(fg7Var.currentAccount, fg7Var.M0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                wt0 wt0Var = (wt0) this.d;
                hd hdVar = (hd) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                shc shcVar2 = (shc) this.c;
                hdVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    fg7.s1(wt0Var.a).j4(connectedstarrefbots.users, false);
                    for (int i4 = 0; i4 < connectedstarrefbots.connected_bots.size(); i4++) {
                        if (connectedstarrefbots.connected_bots.get(i4).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i4).revoked) {
                            shcVar2.a(connectedstarrefbots.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                shcVar2.a(null);
                return;
            case 2:
                eh2 eh2Var = (eh2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                te2 te2Var = new te2(j3, eh2Var.N, null, eh2Var.E, tL_chatBannedRights, str4, 1, true, false, null);
                te2Var.Y0 = new pg2(eh2Var, tLObject2);
                eh2Var.presentFragment(te2Var);
                return;
            case 3:
                eh2 eh2Var2 = (eh2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                te2 te2Var2 = new te2(j4, eh2Var2.N, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                te2Var2.Y0 = new qg2(eh2Var2, tLObject3);
                eh2Var2.presentFragment(te2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                pl3 pl3Var = (pl3) this.d;
                vi7 vi7Var = (vi7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = vi7Var.b;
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
                                ae4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                gl.d3(new ol3(pl3Var, b));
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
                gl.d3(new ol3(pl3Var, b));
                return;
            case 6:
                pl3 pl3Var2 = (pl3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                ol3 ol3Var = (ol3) this.f;
                fg7.s1(pl3Var2.a).j4(arrayList5, true);
                pl3Var2.h.addAll(arrayList5);
                pl3Var2.f = j6;
                pl3Var2.g = str7;
                pl3Var2.e = TextUtils.isEmpty(str7);
                pl3Var2.d = true;
                ol3Var.run();
                return;
            case 7:
                n05 n05Var = (n05) this.d;
                z1b z1bVar2 = (z1b) this.e;
                long j7 = this.b;
                shc shcVar3 = (shc) this.c;
                Context context = (Context) this.f;
                n21 n21Var = n05Var.a2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) gl.T2(i6 == 1 ? ve6.M0(2131749901, str3) : ve6.a0(str3, str3, 2131749897, n05Var.U1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < z1bVar2.l.size() && hashSet.size() < i3) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) z1bVar2.l.get(i7);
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
                        spannableStringBuilder2.append((CharSequence) ve6.a0(null, null, 2131749895, bh3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new gm(document2, n21Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            z1bVar2 = z1bVar2;
                        }
                        z1bVar = z1bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) gl.E2(gl.j2(spannableStringBuilder2, new xf2(n05Var, shcVar3, j7, (byte) 23)), true));
                    } else {
                        z1bVar = z1bVar2;
                        spannableStringBuilder.append((CharSequence) gl.E2(gl.j2(ve6.M0(2131749896, null), new lg1(context, (byte) 2)), true));
                    }
                    n21 n21Var2 = i6 == 0 ? n21Var : n05Var.b2;
                    n21Var2.setText(spannableStringBuilder);
                    n21Var2.setMaxWidth(lj5.a(n21Var2.getText(), n21Var2.getPaint()));
                    i6++;
                    z1bVar2 = z1bVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                hd hdVar2 = (hd) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                ni7 ni7Var = (ni7) this.f;
                try {
                    hdVar2.dismiss();
                } catch (Exception e3) {
                    ae4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    ez5.y1 = joinaspeers.peers;
                    ez5.A1 = j8;
                    ez5.z1 = SystemClock.elapsedRealtime();
                    int i8 = k5Var.a;
                    ez5.B1 = i8;
                    fg7.s1(i8).c4(joinaspeers.chats, false);
                    fg7.s1(k5Var.a).j4(joinaspeers.users, false);
                    ni7Var.i(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                fg7 fg7Var2 = (fg7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                cg7 cg7Var = (cg7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    fg7Var2.t1.l(j9);
                    return;
                }
                fg7Var2.getClass();
                cg7Var.c = SystemClock.elapsedRealtime();
                cg7Var.d = false;
                cg7Var.a = arrayList6;
                cg7Var.b = num;
                fg7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                fg7 fg7Var3 = (fg7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject5 = (TLObject) this.c;
                long j10 = this.b;
                dm1 dm1Var = (dm1) this.f;
                boolean z3 = tL_error == null && (tLObject5 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = fg7Var3.X3.edit();
                    fg7Var3.d4(edit, j10, false);
                    edit.putBoolean("dialog_bar_archived" + j10, false);
                    edit.apply();
                    fg7Var3.getNotificationCenter().k(3, new Object[0]);
                    fg7Var3.getNotificationCenter().k(80, Long.valueOf(j10));
                    fg7Var3.i3(fg7Var3.X1(Long.valueOf(j10)), null, true);
                }
                dm1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 11:
                fg7 fg7Var4 = (fg7) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                long j11 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = (TLRPC.TL_messages_getSavedReactionTags) this.f;
                if (tLObject6 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject6;
                    fg7Var4.Q4.k(j11, tL_messages_savedReactionsTags);
                    fg7Var4.getNotificationCenter().k(nr7.i3, Long.valueOf(j11));
                    fg7Var4.H4(j11, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject6 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tL_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    fg7Var4.Q4.k(j11, tL_messages_savedReactionsTags2);
                    fg7Var4.getNotificationCenter().k(nr7.i3, Long.valueOf(j11));
                    fg7Var4.H4(j11, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                sr6 sr6Var = (sr6) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (sr6Var.g != null) {
                    try {
                        new File(sr6Var.g).delete();
                    } catch (Exception e4) {
                        ae4.g(e4, true);
                    }
                }
                sr6Var.d = j12;
                sr6Var.g = str8;
                sr6Var.e = null;
                sr6Var.f = null;
                photoViewer.p5.b.setLoading(false);
                qh8 qh8Var = photoViewer.d;
                if (qh8Var != null) {
                    qh8Var.X(photoViewer.O4);
                }
                yf8 yf8Var = photoViewer.h1;
                if (yf8Var != null) {
                    yf8Var.setImage(bitmap);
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
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    ((TL_stories.StoryItem) arrayList7.get(i9)).pinned = zArr2[i9];
                }
                profileActivity.getMessagesController().O1().q0(j13, arrayList7, false);
                return;
            case 14:
                nca ncaVar = (nca) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final h46 h46Var = (h46) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                eca ecaVar = new eca(ncaVar);
                ecaVar.b = arrayList8;
                ecaVar.j = j14;
                ecaVar.g = ncaVar.getMessagesController().j1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i10 = 0;
                String str9 = "zip";
                while (i10 < size + 1) {
                    Uri uri2 = i10 == 0 ? uri : (Uri) arrayList8.get(i10 - 1);
                    if (uri2 == null || gl.H1(uri2, b4)) {
                        arrayList = arrayList8;
                        i2 = i10;
                        str = str9;
                        if (i2 == 0) {
                            final byte b5 = 0;
                            gl.d3(new Runnable() { // from class: rba
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    h46 h46Var2 = h46Var;
                                    switch (b6) {
                                        case 0:
                                            h46Var2.run(0L);
                                            break;
                                        case 1:
                                            h46Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, ve6.M0(2131748996, null), 0).show();
                                            h46Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String r = vd4.r(MediaController.y(uri));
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
                                    ae4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    ae4.g(e, z2);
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
                                ae4.g(e, z2);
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
                                    ecaVar.h += length;
                                    if (i2 != 0) {
                                        ecaVar.f.add(q);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b6 = 2;
                                            gl.d3(new Runnable() { // from class: rba
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b62 = b6;
                                                    h46 h46Var2 = h46Var;
                                                    switch (b62) {
                                                        case 0:
                                                            h46Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            h46Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, ve6.M0(2131748996, null), 0).show();
                                                            h46Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        ecaVar.a = q;
                                    }
                                    ecaVar.c.add(q);
                                    hashMap.put(q, ecaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b7 = 1;
                                gl.d3(new Runnable() { // from class: rba
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b7;
                                        h46 h46Var2 = h46Var;
                                        switch (b62) {
                                            case 0:
                                                h46Var2.run(0L);
                                                break;
                                            case 1:
                                                h46Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, ve6.M0(2131748996, null), 0).show();
                                                h46Var2.run(0L);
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
                gl.d3(new od7((Object) ncaVar, (Object) hashMap, j14, (Object) ecaVar, (Object) h46Var, (byte) 15));
                return;
            case 15:
                nca ncaVar2 = (nca) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                eca ecaVar2 = (eca) this.c;
                h46 h46Var2 = (h46) this.f;
                ncaVar2.y.putAll(hashMap2);
                ncaVar2.E.k(j15, ecaVar2);
                ncaVar2.getFileLoader().i0(ecaVar2.a, false, true, 0L, 67108864, true);
                ncaVar2.getNotificationCenter().k(nr7.v1, Long.valueOf(j15));
                h46Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    ae4.g(th9, true);
                    return;
                }
            case 16:
                wza wzaVar = (wza) this.d;
                x01 x01Var = (x01) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                x01Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        wzaVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        wzaVar.j().t(ve6.M0(2131743526, null), null).k(false);
                        return;
                    }
                }
                int i11 = wzaVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull Y1 = fg7.s1(i11).Y1(j16);
                    if (Y1 != null) {
                        int max = Math.max(0, Y1.stargifts_count - 1);
                        Y1.stargifts_count = max;
                        if (max <= 0) {
                            Y1.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull N0 = fg7.s1(i11).N0(-j16);
                    if (N0 != null) {
                        int max2 = Math.max(0, N0.stargifts_count - 1);
                        N0.stargifts_count = max2;
                        if (max2 <= 0) {
                            N0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = wzaVar.w2;
                int i12 = wzaVar.a;
                if (savedStarGift2 != null) {
                    i2b v = i2b.v(i12, false);
                    TL_stars.SavedStarGift savedStarGift3 = wzaVar.w2;
                    if (savedStarGift3 != null) {
                        z1b D = v.D(j16, false);
                        if (D != null) {
                            D.m(savedStarGift3);
                        }
                        x1b x1bVar = (x1b) v.K.get(j16);
                        if (x1bVar != null) {
                            ArrayList arrayList9 = x1bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                z1b e10 = x1bVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.m(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    x1bVar.n(tL_starGiftCollection.collection_id);
                                }
                            }
                            z1b z1bVar3 = x1bVar.g;
                            if (z1bVar3 != null) {
                                z1bVar3.m(savedStarGift3);
                            }
                            if (z4) {
                                x1bVar.j();
                                nr7.f(x1bVar.a).k(nr7.I3, Long.valueOf(x1bVar.b), x1bVar);
                            }
                        }
                    }
                } else {
                    i2b.v(i12, false).M(j16);
                }
                wzaVar.dismiss();
                gl.d3(new nxa((byte) 0));
                return;
            case 17:
                i2b i2bVar = (i2b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                a87 a87Var = (a87) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = i2bVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                fg7.s1(i14).j4(tL_messages_messages.users, false);
                fg7.s1(i14).c4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    a87Var.k = tL_messages_messages.messages.get(0);
                    i2bVar.k0(a87Var, j17, runnable, true);
                    return;
                }
            case 18:
                i2b i2bVar2 = (i2b) this.d;
                lhc lhcVar = (lhc) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (i2bVar2.e) {
                    i2bVar2.e(j18, tLObject9, tL_textWithEntities, lhcVar);
                    return;
                } else {
                    i2b.c("NO_BALANCE");
                    lhcVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                gl.e3(new wz8(profileActivity2, b3), 200L);
                p31 b0 = p31.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = ve6.M0(2131744758, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = gl.T2(ve6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                g2b g2bVar = (g2b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                fg7 fg7Var5 = (fg7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                g2bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.c(new mb7(fg7Var5, tLObject10, (byte) 7));
                    return;
                }
                if (tL_error3 != null) {
                    g2bVar.b.f((int) (-g2bVar.h), g2bVar.c(), g2bVar.g);
                    nr7.f(g2bVar.q.a).k(nr7.o1, Long.valueOf(a87.B0(g2bVar.b.k)), Integer.valueOf(g2bVar.b.e1()), g2bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = g2bVar.a.a;
                        ov1 ov1Var = g2bVar.c;
                        if (j21 >= 0) {
                            str2 = ogc.l(ov1Var.getMessagesController().X1(Long.valueOf(g2bVar.a.a)));
                        } else {
                            TLRPC.Chat M02 = ov1Var.getMessagesController().M0(Long.valueOf(-g2bVar.a.a));
                            str2 = M02 == null ? "" : M02.title;
                        }
                        String str12 = str2;
                        Context parentActivity = g2bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.H1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new b4b(parentActivity, g2bVar.c.getResourceProvider(), j20, 5, str12, new f2b(g2bVar, j20, b3), 0L).show();
                    }
                    g2bVar.q.Q(false);
                    g2bVar.q.L();
                    return;
                }
                return;
            case 21:
                c5b c5bVar = (c5b) this.d;
                long j22 = this.b;
                i2b i2bVar3 = (i2b) this.e;
                a87 a87Var2 = (a87) this.c;
                ov1 ov1Var2 = (ov1) this.f;
                ec6 ec6Var = c5bVar.H1;
                long j23 = c5bVar.u1;
                if (ec6Var == null) {
                    g2b c0 = i2bVar3.c0(a87Var2, ov1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        gl.d3(new y1b(c5bVar, c0, b2));
                        return;
                    }
                    return;
                }
                int intValue = ec6Var.a.f(Long.valueOf(j22)).intValue();
                c5bVar.G1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    c5bVar.dismiss();
                    return;
                } else {
                    gl.d3(new m4b(c5bVar, b4));
                    return;
                }
            case 22:
                dac dacVar = (dac) this.d;
                y9c y9cVar = (y9c) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (dacVar) {
                    arrayList2 = y9cVar.b;
                    arrayList3 = y9cVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((nhc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), y9cVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            dacVar.K(j24, false);
                            nr7.e().k(nr7.S4, 1, ve6.M0(2131743593, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            nr7.e().k(nr7.S4, 1, ve6.M0(2131743594, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((nhc) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, y9cVar.d);
                    }
                }
                synchronized (dacVar) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        dacVar.x.remove(arrayList2.get(i17));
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
                j6d j6dVar = (j6d) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                j6dVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ od7(wt0 wt0Var, hd hdVar, TLObject tLObject, long j, shc shcVar) {
        this.a = (byte) 1;
        this.d = wt0Var;
        this.e = hdVar;
        this.f = tLObject;
        this.b = j;
        this.c = shcVar;
    }

    public /* synthetic */ od7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ od7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ od7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ od7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
