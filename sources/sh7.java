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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class sh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sh7(f7b f7bVar, TLObject tLObject, mk7 mk7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = f7bVar;
        this.c = tLObject;
        this.d = mk7Var;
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
        x3f x3fVar = (x3f) this.d;
        r3f r3fVar = (r3f) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (x3fVar) {
            arrayList = r3fVar.b;
            arrayList2 = r3fVar.d;
            arrayList3 = r3fVar.c;
        }
        if (tLObject instanceof chd) {
            ArrayList<TLRPC.TL_textWithEntities> arrayList4 = ((chd) tLObject).result;
            ArrayList arrayList5 = new ArrayList();
            int size = arrayList3.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList3.get(i7);
                int i8 = i7 + 1;
                Pair pair = (Pair) obj;
                u3f u3fVar = (u3f) pair.first;
                u3f u3fVar2 = (u3f) pair.second;
                u3f u3fVar3 = new u3f();
                if (u3fVar2 != null && (tL_textWithEntities5 = u3fVar2.a) != null) {
                    u3fVar3.a = tL_textWithEntities5;
                } else if (u3fVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    u3fVar3.a = h2f.L0(u3fVar.a, tL_textWithEntities);
                }
                if (u3fVar.b.size() != (u3fVar2 == null ? 0 : u3fVar2.b.size())) {
                    ArrayList arrayList6 = u3fVar.b;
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
                        u3fVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (u3fVar2 != null) {
                        u3fVar3.b = u3fVar2.b;
                    }
                }
                if (u3fVar2 != null && (tL_textWithEntities3 = u3fVar2.c) != null) {
                    u3fVar3.c = tL_textWithEntities3;
                } else if (u3fVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    u3fVar3.c = h2f.L0(u3fVar.c, tL_textWithEntities2);
                }
                arrayList5.add(u3fVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((pbf) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (u3f) arrayList5.get(i13), r3fVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    x3fVar.U(j, false);
                    ex7.e().k(ex7.Y4, 1, fj6.M0(2131743361, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    ex7.e().k(ex7.Y4, 1, fj6.M0(2131743362, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((pbf) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, r3fVar.e);
                    }
                    synchronized (x3fVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            x3fVar.H.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (x3fVar) {
            }
        }
        i = 0;
        synchronized (x3fVar) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:198|(6:199|200|201|202|(1:(2:288|289)(3:204|(3:285|286|287)(5:206|207|(1:209)|210|(4:215|216|217|(4:218|219|220|(4:222|223|224|226)(2:276|277)))(2:212|213))|214))|278)|(3:279|280|281)|242|243) */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03cd, code lost:
    
        if (r2.collection_id.contains(java.lang.Integer.valueOf(r11.collection_id)) != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x05a8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x05a9, code lost:
    
        ug4.g(r0, r5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0a24  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        byte b;
        y6b y6bVar;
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
                mk7 mk7Var = (mk7) this.d;
                y1d y1dVar = (y1d) this.e;
                ubf ubfVar = (ubf) this.c;
                efd efdVar = (efd) this.f;
                long j = this.b;
                mk7Var.o4(y1dVar.users, false);
                mk7Var.h4(y1dVar.chats, false);
                if (ubfVar != null) {
                    ubfVar.a(efdVar);
                    return;
                } else {
                    qk.f(mk7Var.currentAccount, mk7Var.O0(Long.valueOf(j)), efdVar);
                    return;
                }
            case 1:
                bv0 bv0Var = (bv0) this.d;
                ze zeVar = (ze) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                ubf ubfVar2 = (ubf) this.c;
                zeVar.dismiss();
                if (tLObject instanceof nhd) {
                    nhd nhdVar = (nhd) tLObject;
                    mk7.w1(bv0Var.a).o4(nhdVar.users, false);
                    for (int i4 = 0; i4 < nhdVar.connected_bots.size(); i4++) {
                        if (nhdVar.connected_bots.get(i4).bot_id == j2 && !nhdVar.connected_bots.get(i4).revoked) {
                            ubfVar2.a(nhdVar.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                ubfVar2.a(null);
                return;
            case 2:
                vh2 vh2Var = (vh2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                mf2 mf2Var = new mf2(j3, vh2Var.Q, null, vh2Var.H, tL_chatBannedRights, str4, 1, true, false, null);
                mf2Var.b1 = new hh2(vh2Var, tLObject2);
                vh2Var.presentFragment(mf2Var);
                return;
            case 3:
                vh2 vh2Var2 = (vh2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                mf2 mf2Var2 = new mf2(j4, vh2Var2.Q, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                mf2Var2.b1 = new ih2(vh2Var2, tLObject3);
                vh2Var2.presentFragment(mf2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                rn3 rn3Var = (rn3) this.d;
                cn7 cn7Var = (cn7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = cn7Var.b;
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
                                ug4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                nm.h3(new qn3(rn3Var, b));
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
                nm.h3(new qn3(rn3Var, b));
                return;
            case 6:
                rn3 rn3Var2 = (rn3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                qn3 qn3Var = (qn3) this.f;
                mk7.w1(rn3Var2.a).o4(arrayList5, true);
                rn3Var2.h.addAll(arrayList5);
                rn3Var2.f = j6;
                rn3Var2.g = str7;
                rn3Var2.e = TextUtils.isEmpty(str7);
                rn3Var2.d = true;
                qn3Var.run();
                return;
            case 7:
                x45 x45Var = (x45) this.d;
                y6b y6bVar2 = (y6b) this.e;
                long j7 = this.b;
                ubf ubfVar3 = (ubf) this.c;
                Context context = (Context) this.f;
                ik ikVar = x45Var.d2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) nm.X2(i6 == 1 ? fj6.M0(2131749829, str3) : fj6.a0(str3, str3, 2131749825, x45Var.X1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < y6bVar2.l.size() && hashSet.size() < i3) {
                        voc vocVar = (voc) y6bVar2.l.get(i7);
                        if (vocVar == null || (starGift = vocVar.gift) == null || (document = starGift.getDocument()) == null) {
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
                        spannableStringBuilder2.append((CharSequence) fj6.a0(null, null, 2131749823, gj3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new nn(document2, ikVar.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            y6bVar2 = y6bVar2;
                        }
                        y6bVar = y6bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) nm.I2(nm.m2(spannableStringBuilder2, new og2(x45Var, ubfVar3, j7, (byte) 25)), true));
                    } else {
                        y6bVar = y6bVar2;
                        spannableStringBuilder.append((CharSequence) nm.I2(nm.m2(fj6.M0(2131749824, null), new rh1(context, (byte) 2)), true));
                    }
                    ik ikVar2 = i6 == 0 ? ikVar : x45Var.e2;
                    ikVar2.setText(spannableStringBuilder);
                    ikVar2.setMaxWidth(an5.a(ikVar2.getText(), ikVar2.getPaint()));
                    i6++;
                    y6bVar2 = y6bVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                ze zeVar2 = (ze) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                j5 j5Var = (j5) this.c;
                tm7 tm7Var = (tm7) this.f;
                try {
                    zeVar2.dismiss();
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
                if (tLObject4 != null) {
                    njd njdVar = (njd) tLObject4;
                    z26.B1 = njdVar.peers;
                    z26.D1 = j8;
                    z26.C1 = SystemClock.elapsedRealtime();
                    int i8 = j5Var.a;
                    z26.E1 = i8;
                    mk7.w1(i8).h4(njdVar.chats, false);
                    mk7.w1(j5Var.a).o4(njdVar.users, false);
                    tm7Var.n(njdVar.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                mk7 mk7Var2 = (mk7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                jk7 jk7Var = (jk7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    mk7Var2.y1.l(j9);
                    return;
                }
                mk7Var2.getClass();
                jk7Var.c = SystemClock.elapsedRealtime();
                jk7Var.d = false;
                jk7Var.a = arrayList6;
                jk7Var.b = num;
                mk7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                mk7 mk7Var3 = (mk7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject5 = (TLObject) this.c;
                long j10 = this.b;
                bn1 bn1Var = (bn1) this.f;
                boolean z3 = tL_error == null && (mob.d(psb.b, tLObject5) || mob.d(psb.a, tLObject5));
                if (z3) {
                    SharedPreferences.Editor edit = mk7Var3.c4.edit();
                    mk7Var3.i4(edit, j10, false);
                    edit.putBoolean("dialog_bar_archived" + j10, false);
                    edit.apply();
                    mk7Var3.getNotificationCenter().k(3, new Object[0]);
                    mk7Var3.getNotificationCenter().k(82, Long.valueOf(j10));
                    mk7Var3.l3(mk7Var3.b2(Long.valueOf(j10)), null, true);
                }
                bn1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 11:
                mk7 mk7Var4 = (mk7) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                long j11 = this.b;
                igd igdVar = (igd) this.c;
                w2e w2eVar = (w2e) this.f;
                if (tLObject6 instanceof jgd) {
                    jgd jgdVar = (jgd) tLObject6;
                    mk7Var4.Y4.k(j11, jgdVar);
                    mk7Var4.getNotificationCenter().k(ex7.n3, Long.valueOf(j11));
                    mk7Var4.M4(j11, jgdVar);
                    return;
                }
                if ((tLObject6 instanceof kgd) && igdVar == null && w2eVar.hash == 0) {
                    jgd jgdVar2 = new jgd();
                    mk7Var4.Y4.k(j11, jgdVar2);
                    mk7Var4.getNotificationCenter().k(ex7.n3, Long.valueOf(j11));
                    mk7Var4.M4(j11, jgdVar2);
                    return;
                }
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                bw6 bw6Var = (bw6) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (bw6Var.g != null) {
                    try {
                        new File(bw6Var.g).delete();
                    } catch (Exception e4) {
                        ug4.g(e4, true);
                    }
                }
                bw6Var.d = j12;
                bw6Var.g = str8;
                bw6Var.e = null;
                bw6Var.f = null;
                photoViewer.s5.b.setLoading(false);
                fn8 fn8Var = photoViewer.d;
                if (fn8Var != null) {
                    fn8Var.X(photoViewer.R4);
                }
                ol8 ol8Var = photoViewer.k1;
                if (ol8Var != null) {
                    ol8Var.setImage(bitmap);
                }
                photoViewer.p2(0);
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
                RectF rectF = ProfileActivity.o7;
                zArr[0] = true;
                nm.r(profileActivity.M5);
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    ((TL_stories.StoryItem) arrayList7.get(i9)).pinned = zArr2[i9];
                }
                profileActivity.getMessagesController().S1().q0(j13, arrayList7, false);
                return;
            case 14:
                oha ohaVar = (oha) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final e86 e86Var = (e86) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                fha fhaVar = new fha(ohaVar);
                fhaVar.b = arrayList8;
                fhaVar.j = j14;
                fhaVar.g = ohaVar.getMessagesController().n1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i10 = 0;
                String str9 = "zip";
                while (i10 < size + 1) {
                    Uri uri2 = i10 == 0 ? uri : (Uri) arrayList8.get(i10 - 1);
                    if (uri2 == null || nm.K1(uri2, b3)) {
                        arrayList = arrayList8;
                        i2 = i10;
                        str = str9;
                        if (i2 == 0) {
                            final byte b4 = 0;
                            nm.h3(new Runnable() { // from class: tga
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    e86 e86Var2 = e86Var;
                                    switch (b5) {
                                        case 0:
                                            e86Var2.run(0L);
                                            break;
                                        case 1:
                                            e86Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, fj6.M0(2131748892, null), 0).show();
                                            e86Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String s = pg4.s(MediaController.w(uri));
                        String str10 = (s == null || !s.endsWith(".zip")) ? "txt" : str9;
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
                                    ug4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    ug4.g(e, z2);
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
                                ug4.g(e, z2);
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
                                    fhaVar.h += length;
                                    if (i2 != 0) {
                                        fhaVar.f.add(o);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b5 = 2;
                                            nm.h3(new Runnable() { // from class: tga
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b52 = b5;
                                                    e86 e86Var2 = e86Var;
                                                    switch (b52) {
                                                        case 0:
                                                            e86Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            e86Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, fj6.M0(2131748892, null), 0).show();
                                                            e86Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        fhaVar.a = o;
                                    }
                                    fhaVar.c.add(o);
                                    hashMap.put(o, fhaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b6 = 1;
                                nm.h3(new Runnable() { // from class: tga
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        e86 e86Var2 = e86Var;
                                        switch (b52) {
                                            case 0:
                                                e86Var2.run(0L);
                                                break;
                                            case 1:
                                                e86Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, fj6.M0(2131748892, null), 0).show();
                                                e86Var2.run(0L);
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
                nm.h3(new sh7((Object) ohaVar, (Object) hashMap, j14, (Object) fhaVar, (Object) e86Var, (byte) 15));
                return;
            case 15:
                oha ohaVar2 = (oha) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                fha fhaVar2 = (fha) this.c;
                e86 e86Var2 = (e86) this.f;
                ohaVar2.y.putAll(hashMap2);
                ohaVar2.H.k(j15, fhaVar2);
                ohaVar2.getFileLoader().j0(fhaVar2.a, false, true, 0L, 67108864, true);
                ohaVar2.getNotificationCenter().k(ex7.x1, Long.valueOf(j15));
                e86Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    ug4.g(th9, true);
                    return;
                }
            case 16:
                v4b v4bVar = (v4b) this.d;
                e21 e21Var = (e21) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                e21Var.c(false);
                if (!mob.d(psb.b, tLObject7)) {
                    if (tL_error2 != null) {
                        v4bVar.i().g0(tL_error2, false);
                        return;
                    } else {
                        v4bVar.i().t(fj6.M0(2131743294, null), null).k(false);
                        return;
                    }
                }
                int i11 = v4bVar.a;
                if (j16 >= 0) {
                    l2d c2 = mk7.w1(i11).c2(j16);
                    if (c2 != null) {
                        int max = Math.max(0, c2.stargifts_count - 1);
                        c2.stargifts_count = max;
                        if (max <= 0) {
                            c2.flags2 &= -257;
                        }
                    }
                } else {
                    dxb P0 = mk7.w1(i11).P0(-j16);
                    if (P0 != null) {
                        int max2 = Math.max(0, P0.stargifts_count - 1);
                        P0.stargifts_count = max2;
                        if (max2 <= 0) {
                            P0.flags2 &= -262145;
                        }
                    }
                }
                voc vocVar2 = v4bVar.C2;
                int i12 = v4bVar.a;
                if (vocVar2 != null) {
                    h7b v = h7b.v(i12, false);
                    voc vocVar3 = v4bVar.C2;
                    if (vocVar3 != null) {
                        y6b D = v.D(j16, false);
                        if (D != null) {
                            D.n(vocVar3);
                        }
                        x6b x6bVar = (x6b) v.K.get(j16);
                        if (x6bVar != null) {
                            ArrayList arrayList9 = x6bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                atc atcVar = (atc) obj;
                                y6b e10 = x6bVar.e(atcVar.collection_id);
                                boolean z5 = e10 != null && e10.n(vocVar3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                atcVar.gifts_count = Math.max(0, atcVar.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    x6bVar.o(atcVar.collection_id);
                                }
                            }
                            y6b y6bVar3 = x6bVar.g;
                            if (y6bVar3 != null) {
                                y6bVar3.n(vocVar3);
                            }
                            if (z4) {
                                x6bVar.j();
                                ex7.f(x6bVar.a).k(ex7.N3, Long.valueOf(x6bVar.b), x6bVar);
                            }
                        }
                    }
                } else {
                    h7b.v(i12, false).M(j16);
                }
                v4bVar.dismiss();
                nm.h3(new uua((byte) 3));
                return;
            case 17:
                h7b h7bVar = (h7b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                dc7 dc7Var = (dc7) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = h7bVar.a;
                if (!(tLObject8 instanceof kfd)) {
                    runnable.run();
                    return;
                }
                kfd kfdVar = (kfd) tLObject8;
                mk7.w1(i14).o4(kfdVar.users, false);
                mk7.w1(i14).h4(kfdVar.chats, false);
                if (kfdVar.messages.size() != 1 || !(kfdVar.messages.get(0) instanceof TLRPC.TL_message) || !(kfdVar.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    dc7Var.k = kfdVar.messages.get(0);
                    h7bVar.k0(dc7Var, j17, runnable, true);
                    return;
                }
            case 18:
                h7b h7bVar2 = (h7b) this.d;
                nbf nbfVar = (nbf) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (h7bVar2.e) {
                    h7bVar2.e(j18, tLObject9, tL_textWithEntities, nbfVar);
                    return;
                } else {
                    h7b.c("NO_BALANCE");
                    nbfVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                nm.i3(new l6b(profileActivity2, b3), 200L);
                v41 b0 = v41.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = fj6.M0(2131744529, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = nm.X2(fj6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                f7b f7bVar = (f7b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                mk7 mk7Var5 = (mk7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                f7bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new hf7(mk7Var5, tLObject10, (byte) 8));
                    return;
                }
                if (tL_error3 != null) {
                    f7bVar.b.f((int) (-f7bVar.h), f7bVar.c(), f7bVar.g);
                    ex7.f(f7bVar.q.a).k(ex7.q1, Long.valueOf(dc7.E0(f7bVar.b.k)), Integer.valueOf(f7bVar.b.j1()), f7bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = f7bVar.a.a;
                        yv1 yv1Var = f7bVar.c;
                        if (j21 >= 0) {
                            str2 = faf.l(yv1Var.getMessagesController().b2(Long.valueOf(f7bVar.a.a)));
                        } else {
                            bxb O0 = yv1Var.getMessagesController().O0(Long.valueOf(-f7bVar.a.a));
                            str2 = O0 == null ? "" : O0.title;
                        }
                        String str12 = str2;
                        Context parentActivity = f7bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.N1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new a9b(parentActivity, f7bVar.c.getResourceProvider(), j20, 5, str12, new e7b(f7bVar, j20, b2), 0L).show();
                    }
                    f7bVar.q.Q(false);
                    f7bVar.q.L();
                    return;
                }
                return;
            case 21:
                cab cabVar = (cab) this.d;
                long j22 = this.b;
                h7b h7bVar3 = (h7b) this.e;
                dc7 dc7Var2 = (dc7) this.c;
                yv1 yv1Var2 = (yv1) this.f;
                yf6 yf6Var = cabVar.K1;
                long j23 = cabVar.x1;
                if (yf6Var == null) {
                    f7b c0 = h7bVar3.c0(dc7Var2, yv1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        nm.h3(new o1b((Object) cabVar, (Object) c0, (byte) 19));
                        return;
                    }
                    return;
                }
                int intValue = yf6Var.a.f(Long.valueOf(j22)).intValue();
                cabVar.J1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    cabVar.dismiss();
                    return;
                } else {
                    nm.h3(new m9b(cabVar, b3));
                    return;
                }
            case 22:
                x3f x3fVar = (x3f) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                xma xmaVar = (xma) this.c;
                qz6 qz6Var = (qz6) this.f;
                long j24 = this.b;
                if (zArr3[0]) {
                    return;
                }
                xmaVar.run();
                qz6Var.run();
                x3fVar.U(j24, false);
                return;
            case 23:
                x3f x3fVar2 = (x3f) this.d;
                s3f s3fVar = (s3f) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j25 = this.b;
                synchronized (x3fVar2) {
                    arrayList2 = s3fVar.b;
                    arrayList3 = s3fVar.c;
                }
                if (tLObject11 instanceof bhd) {
                    ArrayList<qoc> arrayList10 = ((bhd) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((pbf) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), s3fVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            x3fVar2.U(j25, false);
                            ex7.e().k(ex7.Y4, 1, fj6.M0(2131743361, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            ex7.e().k(ex7.Y4, 1, fj6.M0(2131743362, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((pbf) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, s3fVar.d);
                    }
                }
                synchronized (x3fVar2) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        x3fVar2.H.remove(arrayList2.get(i17));
                    }
                }
                return;
            case 24:
                a();
                return;
            default:
                boolean[] zArr4 = (boolean[]) this.d;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.e;
                int[] iArr = (int[]) this.c;
                f2g f2gVar = (f2g) this.f;
                long j26 = this.b;
                if (zArr4[0]) {
                    return;
                }
                zArr4[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                f2gVar.b(3, null, j26);
                return;
        }
    }

    public /* synthetic */ sh7(bv0 bv0Var, ze zeVar, TLObject tLObject, long j, ubf ubfVar) {
        this.a = (byte) 1;
        this.d = bv0Var;
        this.e = zeVar;
        this.f = tLObject;
        this.b = j;
        this.c = ubfVar;
    }

    public /* synthetic */ sh7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ sh7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ sh7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ sh7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
