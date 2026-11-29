// default package

import android.content.Context;
import android.graphics.Matrix;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.transition.TransitionManager;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gwa(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        s6c s6cVar = (s6c) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        c6c c6cVar = s6cVar.y1;
        r6c r6cVar = s6cVar.H1;
        s6cVar.l1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            s6cVar.U0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                s6cVar.O1 = false;
                TLRPC.TL_textWithEntities M0 = s6c.M0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0.text);
                s67.b(valueOf, M0.entities, false, true, false, false, 0);
                s6cVar.z1.setText(s6cVar.N0(valueOf));
                r6cVar.D(c6cVar);
                return;
            }
        }
        if (s6cVar.O1) {
            s6cVar.dismiss();
            op7.e().k(op7.S4, 1, nd6.M0(2131743569, null));
            return;
        }
        yqb.x(null, 2131743569, new d41((FrameLayout) s6cVar.b, s6cVar.J0), null);
        n6c n6cVar = s6cVar.w1.e;
        String str = s6cVar.v1;
        s6cVar.u1 = str;
        n6cVar.setText(s6c.K0(str, null, null));
        r6cVar.D(c6cVar);
    }

    private final void b() {
        ((TwoStepVerificationActivity) this.b).o0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void c() {
        rac racVar = (rac) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte b = 0;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            racVar.l0(new mac(racVar, str, b));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            racVar.D0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            racVar.L0(nd6.M0(2131743554, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            racVar.L0(nd6.M0(2131743554, null), nd6.a0("FloodWaitTime", null, 2131750614, intValue < 60 ? nd6.G(intValue, "Seconds", new Object[0]) : nd6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void d() {
        xbc xbcVar = (xbc) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        HashSet hashSet = (HashSet) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = xbcVar.a;
        ye7.t1(i).k4(arrayList, true);
        ArrayList arrayList3 = xbcVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            wbc wbcVar = (wbc) arrayList3.get(i2);
            if (wbcVar == null || wbcVar.a() <= 0 || hashSet.contains(Long.valueOf(wbcVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        xbcVar.c = true;
        xbcVar.d = false;
        if (isEmpty != isEmpty2) {
            op7.f(i).k(op7.e3, new Object[0]);
        }
        xbcVar.e();
        if (xbcVar.e) {
            xbcVar.e = false;
            xbcVar.d();
        }
    }

    private final void e() {
        String e;
        BufferedWriter bufferedWriter;
        je4 je4Var = (je4) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        uh7 uh7Var = (uh7) je4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) je4Var.g;
        if (((String) atomicMarkableReference.getReference()) != null) {
            uh7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            uh7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = uh7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            uh7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = uh7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), uh7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            po2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            uh7.f(b);
            po2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            po2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void f() {
        e Q;
        mec mecVar = (mec) this.b;
        String str = (String) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        int i = mecVar.a;
        ArrayList arrayList = (ArrayList) mecVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                ye7.t1(i).k4(tL_contacts_resolvedPeer.users, false);
                ye7.t1(i).d4(tL_contacts_resolvedPeer.chats, false);
                nh7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long B1 = s67.B1(tL_contacts_resolvedPeer.peer);
                mecVar.b.put(str, new lec(B1));
                while (i2 < arrayList.size()) {
                    ((rfc) arrayList.get(i2)).a(Long.valueOf(B1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((rfc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((rfc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            yqb.x(null, 2131750615, d41.b0(Q), null);
        }
    }

    private final void g() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (bw5) this.e);
    }

    private final void h() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.b, (TLRPC.TL_error) this.c, (Context) this.d, (Runnable) this.e);
    }

    private final void i() {
        ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_phone.checkGroupCall) this.e);
    }

    private final void j() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.c, (k5) this.d, (TLRPC.TL_error) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void l() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.c, (TL_phone.PhoneCall) this.d, (TL_phone.exportGroupCallInvite) this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        TLRPC.StickerSet stickerSet;
        char c;
        e S;
        SQLitePreparedStatement sQLitePreparedStatement;
        byte b;
        ArrayList arrayList;
        int i2;
        float f;
        long j;
        dq6 dq6Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList2;
        boolean z2;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i3;
        byte b2 = 3;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        switch (this.a) {
            case 0:
                rwa rwaVar = (rwa) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                jo joVar = rwaVar.I;
                rwaVar.i0 = false;
                if (starGift != null) {
                    hm.c3(runnable);
                    return;
                }
                t49 t49Var = rwaVar.m0;
                if (t49Var != null) {
                    t49Var.d();
                    z = true;
                    hm.d3(new jva((byte) 1), 750L);
                } else {
                    z = true;
                }
                rwaVar.R.animate().alpha(0.0f).start();
                rwaVar.T.animate().alpha(1.0f).start();
                rwaVar.H.animate().alpha(1.0f).start();
                rwaVar.S.animate().alpha(0.0f).start();
                rwaVar.Q.animate().alpha(1.0f).start();
                rwaVar.N.setText(hm.S2(nd6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                joVar.setText(nd6.M0(2131749709, null));
                joVar.setTranslationY(hm.L(6.0f));
                rwaVar.J.setAlpha(0.0f);
                if (rwaVar.P != null) {
                    int i4 = 0;
                    while (true) {
                        lz4[] lz4VarArr = rwaVar.P;
                        if (i4 < lz4VarArr.length) {
                            hm.B2(lz4VarArr[i4]);
                            i4++;
                        } else {
                            rwaVar.P = null;
                        }
                    }
                }
                rwaVar.P = new lz4[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift2 = (TL_stars.StarGift) arrayList3.get(i5);
                    lz4 lz4Var = new lz4(rwaVar.a0, rwaVar.a, rwaVar.getContext());
                    lz4Var.h(starGift2, false, false, false, false, true);
                    lz4Var.y.setVisibility(8);
                    lz4Var.setRibbonColor(-3065286);
                    df0 df0Var = lz4Var.E;
                    FrameLayout.LayoutParams e = dve.e(42, 42, 17);
                    lz4Var.F = e;
                    df0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z3 = i6 >= arrayList3.size() ? z : false;
                    LinearLayout linearLayout = rwaVar.O;
                    rwaVar.P[i5] = lz4Var;
                    linearLayout.addView(lz4Var, dve.q(74, 74, 0.0f, 51, 0, 0, z3 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 1:
                b4b b4bVar = (b4b) this.b;
                ol1 ol1Var = (ol1) this.c;
                String str = (String) this.d;
                p4b p4bVar = (p4b) this.e;
                q4b q4bVar = b4bVar.x;
                if (ol1Var != null) {
                    q4bVar.V.l(str, ol1Var);
                    if (!p4bVar.b && (i = p4bVar.a) >= 0) {
                        View m = q4bVar.U.m(i);
                        if (m instanceof b4b) {
                            b4bVar.r.e = ol1Var;
                            b4b b4bVar2 = (b4b) m;
                            b4bVar2.b.u0.d(false, false);
                            b4bVar2.g(false);
                        }
                    }
                }
                q4bVar.c0();
                return;
            case 2:
                c4b c4bVar = (c4b) this.b;
                ol1 ol1Var2 = (ol1) this.c;
                String str2 = (String) this.d;
                jfc jfcVar = (jfc) this.e;
                c4bVar.k = false;
                c4bVar.d = ol1Var2;
                c4bVar.g = str2;
                a4b a4bVar = (a4b) jfcVar.run();
                if (a4bVar != null) {
                    a4bVar.e(c4bVar, true);
                    return;
                }
                return;
            case 3:
                h6b h6bVar = (h6b) this.b;
                TLObject tLObject = (TLObject) this.c;
                f6b f6bVar = (f6b) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (!(tLObject instanceof TLRPC.TL_messageMediaDocument)) {
                    h6bVar.i();
                    h6bVar.n(tL_error);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject;
                    f6bVar.e = iu6.c0(tL_messageMediaDocument.document, f6bVar.c);
                    f6bVar.f = tL_messageMediaDocument;
                    h6bVar.b();
                    return;
                }
            case 4:
                h6b h6bVar2 = (h6b) this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                nc8 nc8Var = (nc8) this.c;
                e6b e6bVar = (e6b) this.e;
                h6bVar2.H = true;
                h6bVar2.I = (e6b[]) arrayList4.toArray(new e6b[0]);
                nc8Var.a(e6bVar);
                return;
            case 5:
                od8 od8Var = (od8) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.e;
                od8Var.Z1 = 0;
                if (tL_error2 != null || !(tLObject2 instanceof Vector)) {
                    jk.c0(od8Var.a, tL_error2, od8Var.F1, tL_messages_getAttachedStickers, new Object[0]);
                    od8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject2;
                if (vector.objects.isEmpty()) {
                    od8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    od8Var.P1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    od8Var.M0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                od8Var.Q1 = arrayList5;
                arrayList5.addAll(vector.objects);
                od8Var.m1.setLayoutParams(dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                od8Var.q1.setVisibility(8);
                od8Var.D1[0].setVisibility(8);
                od8Var.n1.f();
                return;
            case 6:
                p7b p7bVar = (p7b) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                iu6 iu6Var = (iu6) this.e;
                p7bVar.Z1 = 0;
                if (tL_error3 != null) {
                    p7bVar.dismiss();
                    e eVar = p7bVar.F1;
                    if (eVar != null) {
                        yqb.x(null, 2131754378, d41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                ve8 ve8Var = new ve8(p7bVar, b2);
                ve8Var.addTarget(p7bVar.b);
                TransitionManager.beginDelayedTransition(p7bVar.c, ve8Var);
                p7bVar.r1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject3;
                p7bVar.M1 = tL_messages_stickerSet;
                iu6Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = p7bVar.M1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    p7bVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = p7bVar.M1;
                p7bVar.b2 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                p7bVar.E0();
                iu6Var.s1(p7bVar.M1);
                p7bVar.W0();
                p7bVar.U0();
                p7bVar.T0();
                p7bVar.n1.f();
                return;
            case 7:
                o8b o8bVar = (o8b) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                rfc rfcVar = (rfc) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                o8bVar.i = false;
                if (tLObject4 instanceof TL_stories.TL_storyAlbum) {
                    t8b a = t8b.a((TL_stories.TL_storyAlbum) tLObject4);
                    o8bVar.h.add(a);
                    o8bVar.f(true);
                    rfcVar.a(a);
                    return;
                }
                if (tL_error4 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    d41.b0(S).g0(tL_error4, false);
                }
                op7 f2 = op7.f(o8bVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(o8bVar.b);
                objArr[1] = o8bVar;
                f2.k(op7.k3, objArr);
                return;
            case 8:
                int i7 = 2;
                int i8 = 5;
                int i9 = 4;
                s8b s8bVar = (s8b) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                nh7 nh7Var = (nh7) this.c;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i10 = s8bVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = s8bVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j6 = s8bVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(z8b.k0(arrayList6));
                mk9.s("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = nh7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i10).stepThis().dispose();
                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i11 = 0;
                        while (i11 < arrayList6.size()) {
                            TL_stories.StoryItem storyItem = ((s67) arrayList6.get(i11)).l;
                            if (storyItem == null) {
                                arrayList = arrayList6;
                                i2 = i9;
                            } else {
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                                storyItem.serializeToStream(nativeByteBuffer);
                                executeFast.requery();
                                executeFast.bindLong(1, j6);
                                executeFast.bindInteger(i7, storyItem.id);
                                executeFast.bindByteBuffer(3, nativeByteBuffer);
                                executeFast.bindInteger(i9, b3);
                                executeFast.bindInteger(i8, s8bVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
                                arrayList = arrayList6;
                                executeFast.bindInteger(6, arrayList7.indexOf(Integer.valueOf(storyItem.id)) + 1);
                                executeFast.step();
                                nativeByteBuffer.reuse();
                                sQLitePreparedStatement3.requery();
                                sQLitePreparedStatement3.bindLong(1, j6);
                                i8 = 5;
                                sQLitePreparedStatement3.bindInteger(2, i10);
                                sQLitePreparedStatement3.bindInteger(3, storyItem.id);
                                i2 = 4;
                                sQLitePreparedStatement3.bindInteger(4, i11);
                                sQLitePreparedStatement3.step();
                            }
                            i11++;
                            i9 = i2;
                            arrayList6 = arrayList;
                            i7 = 2;
                        }
                        if (executeFast != null) {
                            executeFast.dispose();
                        }
                        if (sQLitePreparedStatement3 != null) {
                            sQLitePreparedStatement3.dispose();
                        }
                        b = 1;
                    } catch (Throwable th) {
                        th = th;
                        sQLitePreparedStatement = sQLitePreparedStatement3;
                        b = 1;
                        sQLitePreparedStatement2 = executeFast;
                        try {
                            nh7Var.p(th, b);
                            hm.c3(new p8b(s8bVar, b));
                            return;
                        } finally {
                            if (sQLitePreparedStatement2 != null) {
                                sQLitePreparedStatement2.dispose();
                            }
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    sQLitePreparedStatement = null;
                    b = 1;
                }
                hm.c3(new p8b(s8bVar, b));
                return;
            case 9:
                zab zabVar = (zab) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                rfc rfcVar2 = (rfc) this.e;
                zabVar.getClass();
                qhc qhcVar = new qhc();
                qhcVar.J = true;
                qhcVar.Z = zabVar.c1;
                qhcVar.h = zabVar.k0;
                qhcVar.i = zabVar.l0;
                qhcVar.k = zabVar.i0;
                qhcVar.l = zabVar.j0;
                File file = zabVar.P0;
                qhcVar.B = file == null ? null : file.getPath();
                File file2 = zabVar.W0;
                qhcVar.D = file2 == null ? null : file2.getPath();
                File file3 = zabVar.X0;
                qhcVar.E = file3 == null ? null : file3.getPath();
                File file4 = zabVar.Y0;
                qhcVar.F = file4 == null ? null : file4.getPath();
                int s = MediaController.s(qhcVar.k, qhcVar.l, qhcVar.m, true);
                float f3 = 8.0f;
                if (!zabVar.K || str3 == null || zabVar.v()) {
                    File file5 = zabVar.Z0;
                    if (file5 != null) {
                        qhcVar.o = file5.getAbsolutePath();
                    } else {
                        qhcVar.o = str3;
                    }
                    qhcVar.I = true;
                    qhcVar.L = zabVar.S;
                    if (zabVar.v()) {
                        int i12 = 0;
                        boolean z4 = false;
                        while (i12 < zabVar.T.size()) {
                            zab zabVar2 = (zab) zabVar.T.get(i12);
                            if (zabVar2.K) {
                                zabVar2.k0 = Math.max(zabVar2.k0, iArr[i12][1]);
                                zabVar2.l0 = Math.max(zabVar2.l0, iArr[i12][2]);
                                zabVar2.h0 = Math.max(zabVar2.h0, iArr[i12][4]);
                                z4 = true;
                            }
                            i12++;
                            z4 = z4;
                        }
                        ArrayList a2 = phc.a(zabVar);
                        qhcVar.M = a2;
                        if (z4) {
                            int size = a2.size();
                            int i13 = 0;
                            phc phcVar = null;
                            long j7 = 0;
                            while (i13 < size) {
                                Object obj = a2.get(i13);
                                i13++;
                                phc phcVar2 = (phc) obj;
                                float f4 = f3;
                                if (phcVar2.b) {
                                    long j8 = phcVar2.o;
                                    if (j8 > j7) {
                                        phcVar = phcVar2;
                                        j7 = j8;
                                    }
                                }
                                f3 = f4;
                            }
                            f = f3;
                            if (phcVar != null) {
                                float f5 = phcVar.o;
                                float f6 = phcVar.k;
                                float f7 = phcVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                zabVar.h0 = j9;
                                qhcVar.v = j9;
                                qhcVar.r = j9;
                                j = -(phcVar.f + ((long) (f7 * f5)));
                                phcVar.f = j;
                                ArrayList arrayList8 = qhcVar.M;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj2 = arrayList8.get(i14);
                                    i14++;
                                    phc phcVar3 = (phc) obj2;
                                    if (phcVar3.b && phcVar3 != phcVar) {
                                        phcVar3.f += j;
                                    }
                                }
                                qhcVar.a = -1L;
                                qhcVar.b = -1L;
                                qhcVar.t = true;
                                qhcVar.j = -1;
                                qhcVar.u = 1.0f;
                                qhcVar.m = -1;
                                qhcVar.n = 30;
                                qhcVar.q = (long) (((zabVar.h0 / 1000.0f) * s) / f);
                                qhcVar.A = null;
                            }
                        } else {
                            long j10 = zabVar.S0;
                            zabVar.h0 = j10;
                            qhcVar.v = j10;
                            qhcVar.r = j10;
                            f = 8.0f;
                        }
                    } else {
                        f = 8.0f;
                        if (zabVar.o0 != null) {
                            long j11 = (long) ((zabVar.t0 - zabVar.s0) * zabVar.q0);
                            zabVar.h0 = j11;
                            qhcVar.v = j11;
                            qhcVar.r = j11;
                        } else if (zabVar.y != null) {
                            long j12 = (long) ((zabVar.F - zabVar.E) * zabVar.C);
                            zabVar.h0 = j12;
                            qhcVar.v = j12;
                            qhcVar.r = j12;
                        } else {
                            long j13 = zabVar.S0;
                            zabVar.h0 = j13;
                            qhcVar.v = j13;
                            qhcVar.r = j13;
                        }
                    }
                    j = 0;
                    qhcVar.a = -1L;
                    qhcVar.b = -1L;
                    qhcVar.t = true;
                    qhcVar.j = -1;
                    qhcVar.u = 1.0f;
                    qhcVar.m = -1;
                    qhcVar.n = 30;
                    qhcVar.q = (long) (((zabVar.h0 / 1000.0f) * s) / f);
                    qhcVar.A = null;
                } else {
                    qhcVar.o = str3;
                    qhcVar.I = false;
                    qhcVar.n = Math.min(59, iArr[0][7]);
                    int C = MediaController.C(str3);
                    if (C == -1) {
                        C = iArr[0][3];
                    }
                    qhcVar.j = C;
                    if (C >= 1000000 || (arrayList2 = zabVar.T0) == null || arrayList2.isEmpty()) {
                        int i15 = qhcVar.j;
                        if (i15 < 500000) {
                            qhcVar.m = 2500000;
                            qhcVar.j = -1;
                        } else {
                            qhcVar.m = Utilities.j(i15, 3000000, 500000);
                        }
                    } else {
                        qhcVar.m = 2000000;
                        qhcVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(qhcVar.j);
                    sb2.append(" => ");
                    b10.q(qhcVar.m, sb2);
                    int i16 = iArr[0][4];
                    long j14 = i16;
                    zabVar.h0 = j14;
                    qhcVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (zabVar.Z * f8)) * 1000;
                    qhcVar.a = j15;
                    long j16 = ((long) (zabVar.a0 * f8)) * 1000;
                    qhcVar.b = j16;
                    qhcVar.r = j16 - j15;
                    qhcVar.u = zabVar.P;
                    qhcVar.t = zabVar.Y;
                    qhcVar.q = (long) ow6.d(i16 / 1000.0f, s, 8.0f, r2[5]);
                    qhcVar.q = Math.max(zabVar.L.length(), qhcVar.q);
                    qhcVar.A = zabVar.a1;
                    File file6 = zabVar.Q0;
                    qhcVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                qhcVar.R = zabVar.a;
                qhcVar.T = zabVar.z0;
                qhcVar.S = zabVar.y0;
                qhcVar.c = -1L;
                dq6 dq6Var2 = zabVar.m0;
                if (dq6Var2 != null) {
                    dq6Var = dq6Var2.clone();
                    qhcVar.H = dq6Var;
                } else {
                    dq6Var = new dq6();
                    qhcVar.H = dq6Var;
                }
                dq6Var.B = new Matrix();
                qhcVar.H.B.set(zabVar.n0);
                qhcVar.G = zabVar.T0;
                qhcVar.P = Integer.valueOf(zabVar.A0);
                qhcVar.Q = Integer.valueOf(zabVar.B0);
                qhcVar.U = true;
                qhcVar.K = zabVar.d1;
                qhcVar.a0.clear();
                if (zabVar.v() && !zabVar.Y) {
                    ArrayList arrayList9 = qhcVar.M;
                    int size3 = arrayList9.size();
                    int i17 = 0;
                    while (i17 < size3) {
                        Object obj3 = arrayList9.get(i17);
                        i17++;
                        phc phcVar4 = (phc) obj3;
                        if (phcVar4.b && phcVar4.e > 0.0f && !phcVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(phcVar4.d);
                            mixedSoundInfo.volume = phcVar4.e;
                            float f9 = phcVar4.j;
                            float f10 = phcVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = phcVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((phcVar4.k - f9) * f10)) * 1000;
                            qhcVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = zabVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = zabVar.u0;
                    float f11 = zabVar.s0;
                    float f12 = zabVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (zabVar.K) {
                        long j18 = ((long) (zabVar.r0 - (zabVar.Z * zabVar.h0))) * 1000;
                        mixedSoundInfo2.startTime = j18;
                        j5 = j18;
                        j4 = 0;
                    } else {
                        j4 = 0;
                        mixedSoundInfo2.startTime = 0L;
                        j5 = 0;
                    }
                    long j19 = j5 + j;
                    mixedSoundInfo2.startTime = j19;
                    if (j19 < j4) {
                        mixedSoundInfo2.audioOffset = j17 - j19;
                        mixedSoundInfo2.startTime = j4;
                    }
                    mixedSoundInfo2.duration = ((long) ((zabVar.t0 - f11) * f12)) * 1000;
                    qhcVar.a0.add(mixedSoundInfo2);
                }
                String str4 = zabVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = zabVar.G;
                    float f13 = zabVar.E;
                    float f14 = zabVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (zabVar.K) {
                        long j21 = ((long) (zabVar.D - (zabVar.Z * zabVar.h0))) * 1000;
                        mixedSoundInfo3.startTime = j21;
                        j3 = j21;
                        j2 = 0;
                    } else {
                        j2 = 0;
                        mixedSoundInfo3.startTime = 0L;
                        j3 = 0;
                    }
                    long j22 = j3 + j;
                    mixedSoundInfo3.startTime = j22;
                    if (j22 < j2) {
                        mixedSoundInfo3.audioOffset = j20 - j22;
                        mixedSoundInfo3.startTime = j2;
                    }
                    mixedSoundInfo3.duration = ((long) ((zabVar.F - f13) * f14)) * 1000;
                    qhcVar.a0.add(mixedSoundInfo3);
                }
                rfcVar2.a(qhcVar);
                return;
            case 10:
                pnb pnbVar = (pnb) this.b;
                ie ieVar = (ie) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                try {
                    ieVar.dismiss();
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
                if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                    ye7.t1(pnbVar.d).K3(0);
                    return;
                }
                if (tL_error5 == null || tL_error5.code != -1000) {
                    String M0 = nd6.M0(2131751038, null);
                    if (tL_error5 != null) {
                        StringBuilder l = b10.l(M0, "\n");
                        l.append(tL_error5.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pnbVar.getContext());
                    String M02 = nd6.M0(R.string.AppName, null);
                    ie ieVar2 = alertDialog$Builder.a;
                    ieVar2.S = M02;
                    ieVar2.U = M0;
                    b10.u(null, 2131747526, alertDialog$Builder, null);
                    return;
                }
                return;
            case 11:
                TLObject tLObject6 = (TLObject) this.b;
                zqb zqbVar = (zqb) this.c;
                arb arbVar = (arb) this.d;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                brb.A--;
                if (tLObject6 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject6;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (zqbVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (zqbVar != null) {
                                zqbVar.r = tL_theme2;
                            } else {
                                arbVar.G = tL_theme2;
                                arbVar.H = false;
                                arbVar.h0 = null;
                                arbVar.i0 = null;
                                op7.f(arbVar.F).a(arbVar, op7.Y1);
                                op7.f(arbVar.F).a(arbVar, op7.Z1);
                                ad4 G = ad4.G(arbVar.F);
                                TLRPC.TL_theme tL_theme3 = arbVar.G;
                                G.X(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (arb.a(zqbVar, themeSettings)) {
                            z2 = false;
                        } else {
                            arb.g(zqbVar, themeSettings);
                            arb arbVar2 = brb.I;
                            if (arbVar2 == arbVar && arbVar2.Z == zqbVar.a) {
                                brb.r1(false, false);
                                brb.J(a.b, false);
                                arb arbVar3 = brb.I;
                                brb.I1(arbVar3, brb.J == arbVar3, -1, null);
                            }
                            z2 = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        zqbVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r13 = z2;
                    }
                    if (brb.A != 0) {
                        brb.B = (int) (System.currentTimeMillis() / 1000);
                        brb.w1(r13, false);
                        return;
                    }
                    return;
                }
                r13 = false;
                if (brb.A != 0) {
                }
                break;
            case 12:
                ((i71) this.b).a(brb.R0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 13:
                u0c u0cVar = (u0c) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str5 = (String) this.d;
                ie ieVar3 = (ie) this.e;
                y0c y0cVar = u0cVar.a;
                if (tLObject7 != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject7;
                    for (int i18 = 0; i18 < updates.updates.size(); i18++) {
                        if (updates.updates.get(i18) instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i18);
                            TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                            tL_messageActionTopicCreate.title = str5;
                            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                            tL_messageService.action = tL_messageActionTopicCreate;
                            tL_messageService.peer_id = y0cVar.getMessagesController().z1(y0cVar.a);
                            tL_messageService.dialog_id = y0cVar.a;
                            tL_messageService.id = tL_updateMessageID.id;
                            tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                            ArrayList arrayList10 = new ArrayList();
                            i3 = ((e) y0cVar).currentAccount;
                            arrayList10.add(new s67(i3, tL_messageService, false, false));
                            TLRPC.Chat N0 = y0cVar.getMessagesController().N0(Long.valueOf(-y0cVar.a));
                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                            tL_forumTopic.id = tL_updateMessageID.id;
                            long j23 = y0cVar.b;
                            if (j23 != 0) {
                                tL_forumTopic.icon_emoji_id = j23;
                                tL_forumTopic.flags |= 1;
                            }
                            tL_forumTopic.my = true;
                            tL_forumTopic.flags |= 2;
                            tL_forumTopic.topicStartMessage = tL_messageService;
                            tL_forumTopic.title = str5;
                            tL_forumTopic.top_message = tL_messageService.id;
                            tL_forumTopic.topMessage = tL_messageService;
                            tL_forumTopic.from_id = y0cVar.getMessagesController().z1(y0cVar.getUserConfig().n);
                            tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                            tL_forumTopic.icon_color = y0cVar.F;
                            zv1 zv1Var = y0cVar.E;
                            if (zv1Var != null) {
                                zv1Var.gb();
                                zv1Var.kb();
                                zv1Var.Ob(arrayList10, N0, tL_messageService.id, 1, 1, tL_forumTopic);
                                zv1Var.c = true;
                                zv1Var.N6();
                                zv1Var.xd(true);
                                zv1Var.p1.n(true);
                                zv1Var.Dd();
                                zv1Var.g2.setCurrentTopic(zv1Var.c());
                                zv1Var.Ad(true);
                                zv1Var.Qc(true);
                                zv1Var.E7(true);
                                zv1Var.H4(true, true);
                                zv1Var.Za();
                                y0cVar.getMessagesController().h4.q(y0cVar.a, tL_forumTopic, true);
                                y0cVar.finishFragment();
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -y0cVar.a);
                                bundle.putInt("message_id", 1);
                                bundle.putInt("unread_count", 0);
                                bundle.putBoolean("historyPreloaded", false);
                                zv1 zv1Var2 = new zv1(bundle);
                                zv1Var2.Ob(arrayList10, N0, tL_messageService.id, 1, 1, tL_forumTopic);
                                zv1Var2.c = true;
                                y0cVar.getMessagesController().h4.q(y0cVar.a, tL_forumTopic, true);
                                y0cVar.presentFragment(zv1Var2);
                            }
                        }
                    }
                }
                ieVar3.dismiss();
                return;
            case 14:
                m4c m4cVar = (m4c) this.b;
                bw5 bw5Var = (bw5) this.c;
                ye7 ye7Var = (ye7) this.d;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) this.e;
                bw5Var.u();
                ye7Var.h4.t(-m4cVar.f, tL_forumTopic2.id, !tL_forumTopic2.pinned, m4cVar.s);
                return;
            case 15:
                a();
                return;
            case 16:
                b8c b8cVar = (b8c) this.b;
                s67 s67Var = (s67) this.c;
                v21 v21Var = (v21) this.d;
                fq2 fq2Var = (fq2) this.e;
                s67Var.k.originalLanguage = "und";
                b8cVar.getMessagesStorage().Z1(v21Var.a, s67Var.k);
                b8cVar.L.remove(v21Var);
                fq2Var.a("und");
                return;
            case 17:
                b8c b8cVar2 = (b8c) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.c;
                String str6 = (String) this.d;
                z7c z7cVar = (z7c) this.e;
                storyItem2.detectedLng = str6;
                b8cVar2.getMessagesController().P1().k.h(storyItem2.dialogId, storyItem2);
                b8cVar2.J.remove(z7cVar);
                return;
            case 18:
                b();
                return;
            case 19:
                c();
                return;
            case 20:
                d();
                return;
            case 21:
                e();
                return;
            case 22:
                f();
                return;
            case 23:
                g();
                return;
            case 24:
                h();
                return;
            case 25:
                i();
                return;
            case 26:
                j();
                return;
            case 27:
                k();
                return;
            case 28:
                l();
                return;
            default:
                ((ytc) this.b).E0((LinearLayout) this.c, (c) this.d, (bw5) this.e);
                return;
        }
    }

    public /* synthetic */ gwa(Object obj, ArrayList arrayList, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = arrayList;
        this.c = obj2;
        this.e = obj3;
    }
}
