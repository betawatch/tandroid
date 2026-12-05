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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qza(zrb zrbVar, qd qdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = zrbVar;
        this.e = qdVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        dbc dbcVar = (dbc) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        nac nacVar = dbcVar.u1;
        cbc cbcVar = dbcVar.D1;
        dbcVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            dbcVar.P0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                dbcVar.K1 = false;
                TLRPC.TL_textWithEntities H0 = dbc.H0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                e97.b(valueOf, H0.entities, false, true, false, false, 0);
                dbcVar.v1.setText(dbcVar.I0(valueOf));
                cbcVar.D(nacVar);
                return;
            }
        }
        if (dbcVar.K1) {
            dbcVar.dismiss();
            rt7.e().k(rt7.U4, 1, ag6.M0(2131743542, null));
            return;
        }
        wub.y(null, 2131743542, new c41((FrameLayout) dbcVar.b, dbcVar.H0), null);
        yac yacVar = dbcVar.s1.e;
        String str = dbcVar.r1;
        dbcVar.q1 = str;
        yacVar.setText(dbc.F0(str, null, null));
        cbcVar.D(nacVar);
    }

    private final void b() {
        ncc nccVar = (ncc) this.b;
        e97 e97Var = (e97) this.c;
        u21 u21Var = (u21) this.d;
        qq2 qq2Var = (qq2) this.e;
        e97Var.k.originalLanguage = "und";
        nccVar.getMessagesStorage().a2(u21Var.a, e97Var.k);
        nccVar.M.remove(u21Var);
        qq2Var.a("und");
    }

    private final void c() {
        ncc nccVar = (ncc) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        String str = (String) this.d;
        lcc lccVar = (lcc) this.e;
        storyItem.detectedLng = str;
        nccVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        nccVar.K.remove(lccVar);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).o0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        efc efcVar = (efc) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            efcVar.l0(new q0c((Object) efcVar, (Object) str, (byte) 15));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            efcVar.D0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            efcVar.L0(ag6.M0(2131743527, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            efcVar.L0(ag6.M0(2131743527, null), ag6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ag6.G(intValue, "Seconds", new Object[0]) : ag6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void f() {
        kgc kgcVar = (kgc) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = kgcVar.a;
        kh7.s1(i).k4(arrayList, true);
        ArrayList arrayList3 = kgcVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            jgc jgcVar = (jgc) arrayList3.get(i2);
            if (jgcVar == null || jgcVar.a() <= 0 || hashSet.contains(Long.valueOf(jgcVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        kgcVar.c = true;
        kgcVar.d = false;
        if (isEmpty != isEmpty2) {
            rt7.f(i).k(rt7.g3, new Object[0]);
        }
        kgcVar.e();
        if (kgcVar.e) {
            kgcVar.e = false;
            kgcVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        os2 os2Var = (os2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        hk7 hk7Var = (hk7) os2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) os2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            hk7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            hk7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = hk7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            hk7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = hk7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), hk7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            zo2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            hk7.f(b);
            zo2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            zo2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void h() {
        e Q;
        ajc ajcVar = (ajc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = ajcVar.a;
        ArrayList arrayList = (ArrayList) ajcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                kh7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                kh7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                ak7.a0(i).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long C1 = e97.C1(tL_contacts_resolvedPeer.peer);
                ajcVar.b.put(str, new zic(C1));
                while (i2 < arrayList.size()) {
                    ((fkc) arrayList.get(i2)).a(Long.valueOf(C1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((fkc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((fkc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            wub.y(null, 2131750639, c41.b0(Q), null);
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (ny5) this.e);
    }

    private final void j() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.d, (TLRPC.TL_error) this.c, (Context) this.b, (Runnable) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_phone.checkGroupCall) this.e);
    }

    private final void l() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.d, (k5) this.e, (TLRPC.TL_error) this.c);
    }

    private final void m() {
        ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v9, types: [boolean] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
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
        os6 os6Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList2;
        boolean z;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i3;
        byte b2 = 3;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        switch (this.a) {
            case 0:
                d2b d2bVar = (d2b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error != null || !(tLObject instanceof TLRPC.Updates)) {
                    d2bVar.j().g0(tL_error, false);
                    return;
                }
                d2bVar.i2 = true;
                d2bVar.m3 = null;
                d2bVar.X0(inputSavedStarGift, (TLRPC.Updates) tLObject, new pya(d2bVar, (byte) 13));
                Utilities.d.b(new pza((Object) d2bVar, (Object) tLObject, (byte) 2));
                return;
            case 1:
                c1b c1bVar = (c1b) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                vn vnVar = c1bVar.I;
                c1bVar.i0 = false;
                if (starGift != null) {
                    pl.e3(runnable);
                    return;
                }
                x89 x89Var = c1bVar.m0;
                if (x89Var != null) {
                    x89Var.d();
                    pl.f3(new wua((byte) 3), 750L);
                }
                c1bVar.R.animate().alpha(0.0f).start();
                c1bVar.T.animate().alpha(1.0f).start();
                c1bVar.H.animate().alpha(1.0f).start();
                c1bVar.S.animate().alpha(0.0f).start();
                c1bVar.Q.animate().alpha(1.0f).start();
                c1bVar.N.setText(pl.U2(ag6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                vnVar.setText(ag6.M0(2131749733, null));
                vnVar.setTranslationY(pl.M(6.0f));
                c1bVar.J.setAlpha(0.0f);
                if (c1bVar.P != null) {
                    int i4 = 0;
                    while (true) {
                        k15[] k15VarArr = c1bVar.P;
                        if (i4 < k15VarArr.length) {
                            pl.D2(k15VarArr[i4]);
                            i4++;
                        } else {
                            c1bVar.P = null;
                        }
                    }
                }
                c1bVar.P = new k15[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift2 = (TL_stars.StarGift) arrayList3.get(i5);
                    k15 k15Var = new k15(c1bVar.a0, c1bVar.a, c1bVar.getContext());
                    k15Var.h(starGift2, false, false, false, false, true);
                    k15Var.y.setVisibility(8);
                    k15Var.setRibbonColor(-3065286);
                    bf0 bf0Var = k15Var.E;
                    FrameLayout.LayoutParams e = j0f.e(42, 42, 17);
                    k15Var.F = e;
                    bf0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z2 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = c1bVar.O;
                    c1bVar.P[i5] = k15Var;
                    linearLayout.addView(k15Var, j0f.q(74, 74, 0.0f, 51, 0, 0, z2 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 2:
                n8b n8bVar = (n8b) this.b;
                pl1 pl1Var = (pl1) this.c;
                String str = (String) this.d;
                b9b b9bVar = (b9b) this.e;
                c9b c9bVar = n8bVar.x;
                if (pl1Var != null) {
                    c9bVar.V.o(str, pl1Var);
                    if (!b9bVar.b && (i = b9bVar.a) >= 0) {
                        View m = c9bVar.U.m(i);
                        if (m instanceof n8b) {
                            n8bVar.r.e = pl1Var;
                            n8b n8bVar2 = (n8b) m;
                            n8bVar2.b.u0.d(false, false);
                            n8bVar2.g(false);
                        }
                    }
                }
                c9bVar.c0();
                return;
            case 3:
                o8b o8bVar = (o8b) this.b;
                pl1 pl1Var2 = (pl1) this.c;
                String str2 = (String) this.d;
                xjc xjcVar = (xjc) this.e;
                o8bVar.k = false;
                o8bVar.d = pl1Var2;
                o8bVar.g = str2;
                m8b m8bVar = (m8b) xjcVar.run();
                if (m8bVar != null) {
                    m8bVar.e(o8bVar, true);
                    return;
                }
                return;
            case 4:
                sab sabVar = (sab) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                qab qabVar = (qab) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!(tLObject2 instanceof TLRPC.TL_messageMediaDocument)) {
                    sabVar.i();
                    sabVar.n(tL_error2);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject2;
                    qabVar.e = sw6.c0(tL_messageMediaDocument.document, qabVar.c);
                    qabVar.f = tL_messageMediaDocument;
                    sabVar.b();
                    return;
                }
            case 5:
                sab sabVar2 = (sab) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ng8 ng8Var = (ng8) this.d;
                pab pabVar = (pab) this.e;
                sabVar2.H = true;
                sabVar2.I = (pab[]) arrayList4.toArray(new pab[0]);
                ng8Var.a(pabVar);
                return;
            case 6:
                oh8 oh8Var = (oh8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.e;
                oh8Var.V1 = 0;
                if (tL_error3 != null || !(tLObject3 instanceof Vector)) {
                    rj.c0(oh8Var.a, tL_error3, oh8Var.B1, tL_messages_getAttachedStickers, new Object[0]);
                    oh8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject3;
                if (vector.objects.isEmpty()) {
                    oh8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    oh8Var.L1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    oh8Var.G0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                oh8Var.M1 = arrayList5;
                arrayList5.addAll(vector.objects);
                oh8Var.i1.setLayoutParams(j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                oh8Var.m1.setVisibility(8);
                oh8Var.z1[0].setVisibility(8);
                oh8Var.j1.f();
                return;
            case 7:
                zbb zbbVar = (zbb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                sw6 sw6Var = (sw6) this.e;
                zbbVar.V1 = 0;
                if (tL_error4 != null) {
                    zbbVar.dismiss();
                    e eVar = zbbVar.B1;
                    if (eVar != null) {
                        wub.y(null, 2131754378, c41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                vi8 vi8Var = new vi8(zbbVar, b2);
                vi8Var.addTarget(zbbVar.b);
                TransitionManager.beginDelayedTransition(zbbVar.c, vi8Var);
                zbbVar.n1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                zbbVar.I1 = tL_messages_stickerSet;
                sw6Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = zbbVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    zbbVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = zbbVar.I1;
                zbbVar.X1 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                zbbVar.y0();
                sw6Var.s1(zbbVar.I1);
                zbbVar.Q0();
                zbbVar.O0();
                zbbVar.N0();
                zbbVar.j1.f();
                return;
            case 8:
                bdb bdbVar = (bdb) this.b;
                TLObject tLObject5 = (TLObject) this.d;
                fkc fkcVar = (fkc) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                bdbVar.i = false;
                if (tLObject5 instanceof TL_stories.TL_storyAlbum) {
                    gdb a = gdb.a((TL_stories.TL_storyAlbum) tLObject5);
                    bdbVar.h.add(a);
                    bdbVar.g(true);
                    fkcVar.a(a);
                    return;
                }
                if (tL_error5 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    c41.b0(S).g0(tL_error5, false);
                }
                rt7 f2 = rt7.f(bdbVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(bdbVar.b);
                objArr[1] = bdbVar;
                f2.k(rt7.m3, objArr);
                return;
            case 9:
                int i7 = 2;
                int i8 = 5;
                int i9 = 4;
                fdb fdbVar = (fdb) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ak7 ak7Var = (ak7) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i10 = fdbVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = fdbVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j6 = fdbVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(mdb.k0(arrayList6));
                io9.r("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = ak7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i10).stepThis().dispose();
                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i11 = 0;
                        while (i11 < arrayList6.size()) {
                            TL_stories.StoryItem storyItem = ((e97) arrayList6.get(i11)).l;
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
                                executeFast.bindInteger(i8, fdbVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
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
                            ak7Var.p(th, b);
                            pl.e3(new cdb(fdbVar, b));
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
                pl.e3(new cdb(fdbVar, b));
                return;
            case 10:
                lfb lfbVar = (lfb) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                fkc fkcVar2 = (fkc) this.e;
                lfbVar.getClass();
                emc emcVar = new emc();
                emcVar.J = true;
                emcVar.Z = lfbVar.c1;
                emcVar.h = lfbVar.k0;
                emcVar.i = lfbVar.l0;
                emcVar.k = lfbVar.i0;
                emcVar.l = lfbVar.j0;
                File file = lfbVar.P0;
                emcVar.B = file == null ? null : file.getPath();
                File file2 = lfbVar.W0;
                emcVar.D = file2 == null ? null : file2.getPath();
                File file3 = lfbVar.X0;
                emcVar.E = file3 == null ? null : file3.getPath();
                File file4 = lfbVar.Y0;
                emcVar.F = file4 == null ? null : file4.getPath();
                int s = MediaController.s(emcVar.k, emcVar.l, emcVar.m, true);
                float f3 = 8.0f;
                if (!lfbVar.K || str3 == null || lfbVar.v()) {
                    File file5 = lfbVar.Z0;
                    if (file5 != null) {
                        emcVar.o = file5.getAbsolutePath();
                    } else {
                        emcVar.o = str3;
                    }
                    emcVar.I = true;
                    emcVar.L = lfbVar.S;
                    if (lfbVar.v()) {
                        int i12 = 0;
                        boolean z3 = false;
                        while (i12 < lfbVar.T.size()) {
                            lfb lfbVar2 = (lfb) lfbVar.T.get(i12);
                            if (lfbVar2.K) {
                                lfbVar2.k0 = Math.max(lfbVar2.k0, iArr[i12][1]);
                                lfbVar2.l0 = Math.max(lfbVar2.l0, iArr[i12][2]);
                                lfbVar2.h0 = Math.max(lfbVar2.h0, iArr[i12][4]);
                                z3 = true;
                            }
                            i12++;
                            z3 = z3;
                        }
                        ArrayList a2 = dmc.a(lfbVar);
                        emcVar.M = a2;
                        if (z3) {
                            int size = a2.size();
                            dmc dmcVar = null;
                            long j7 = 0;
                            int i13 = 0;
                            while (i13 < size) {
                                Object obj = a2.get(i13);
                                i13++;
                                dmc dmcVar2 = (dmc) obj;
                                float f4 = f3;
                                if (dmcVar2.b) {
                                    long j8 = dmcVar2.o;
                                    if (j8 > j7) {
                                        j7 = j8;
                                        dmcVar = dmcVar2;
                                    }
                                }
                                f3 = f4;
                            }
                            f = f3;
                            if (dmcVar != null) {
                                float f5 = dmcVar.o;
                                float f6 = dmcVar.k;
                                float f7 = dmcVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                lfbVar.h0 = j9;
                                emcVar.v = j9;
                                emcVar.r = j9;
                                j = -(dmcVar.f + ((long) (f7 * f5)));
                                dmcVar.f = j;
                                ArrayList arrayList8 = emcVar.M;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj2 = arrayList8.get(i14);
                                    i14++;
                                    dmc dmcVar3 = (dmc) obj2;
                                    if (dmcVar3.b && dmcVar3 != dmcVar) {
                                        dmcVar3.f += j;
                                    }
                                }
                                emcVar.a = -1L;
                                emcVar.b = -1L;
                                emcVar.t = true;
                                emcVar.j = -1;
                                emcVar.u = 1.0f;
                                emcVar.m = -1;
                                emcVar.n = 30;
                                emcVar.q = (long) (((lfbVar.h0 / 1000.0f) * s) / f);
                                emcVar.A = null;
                            }
                        } else {
                            long j10 = lfbVar.S0;
                            lfbVar.h0 = j10;
                            emcVar.v = j10;
                            emcVar.r = j10;
                            f = 8.0f;
                        }
                    } else {
                        f = 8.0f;
                        if (lfbVar.o0 != null) {
                            long j11 = (long) ((lfbVar.t0 - lfbVar.s0) * lfbVar.q0);
                            lfbVar.h0 = j11;
                            emcVar.v = j11;
                            emcVar.r = j11;
                        } else if (lfbVar.y != null) {
                            long j12 = (long) ((lfbVar.F - lfbVar.E) * lfbVar.C);
                            lfbVar.h0 = j12;
                            emcVar.v = j12;
                            emcVar.r = j12;
                        } else {
                            long j13 = lfbVar.S0;
                            lfbVar.h0 = j13;
                            emcVar.v = j13;
                            emcVar.r = j13;
                        }
                    }
                    j = 0;
                    emcVar.a = -1L;
                    emcVar.b = -1L;
                    emcVar.t = true;
                    emcVar.j = -1;
                    emcVar.u = 1.0f;
                    emcVar.m = -1;
                    emcVar.n = 30;
                    emcVar.q = (long) (((lfbVar.h0 / 1000.0f) * s) / f);
                    emcVar.A = null;
                } else {
                    emcVar.o = str3;
                    emcVar.I = false;
                    emcVar.n = Math.min(59, iArr[0][7]);
                    int C = MediaController.C(str3);
                    if (C == -1) {
                        C = iArr[0][3];
                    }
                    emcVar.j = C;
                    if (C >= 1000000 || (arrayList2 = lfbVar.T0) == null || arrayList2.isEmpty()) {
                        int i15 = emcVar.j;
                        if (i15 < 500000) {
                            emcVar.m = 2500000;
                            emcVar.j = -1;
                        } else {
                            emcVar.m = Utilities.j(i15, 3000000, 500000);
                        }
                    } else {
                        emcVar.m = 2000000;
                        emcVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(emcVar.j);
                    sb2.append(" => ");
                    a10.q(emcVar.m, sb2);
                    int i16 = iArr[0][4];
                    long j14 = i16;
                    lfbVar.h0 = j14;
                    emcVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (lfbVar.Z * f8)) * 1000;
                    emcVar.a = j15;
                    long j16 = ((long) (lfbVar.a0 * f8)) * 1000;
                    emcVar.b = j16;
                    emcVar.r = j16 - j15;
                    emcVar.u = lfbVar.P;
                    emcVar.t = lfbVar.Y;
                    emcVar.q = (long) wx6.d(i16 / 1000.0f, s, 8.0f, r2[5]);
                    emcVar.q = Math.max(lfbVar.L.length(), emcVar.q);
                    emcVar.A = lfbVar.a1;
                    File file6 = lfbVar.Q0;
                    emcVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                emcVar.R = lfbVar.a;
                emcVar.T = lfbVar.z0;
                emcVar.S = lfbVar.y0;
                emcVar.c = -1L;
                os6 os6Var2 = lfbVar.m0;
                if (os6Var2 != null) {
                    os6Var = os6Var2.clone();
                    emcVar.H = os6Var;
                } else {
                    os6Var = new os6();
                    emcVar.H = os6Var;
                }
                os6Var.B = new Matrix();
                emcVar.H.B.set(lfbVar.n0);
                emcVar.G = lfbVar.T0;
                emcVar.P = Integer.valueOf(lfbVar.A0);
                emcVar.Q = Integer.valueOf(lfbVar.B0);
                emcVar.U = true;
                emcVar.K = lfbVar.d1;
                emcVar.a0.clear();
                if (lfbVar.v() && !lfbVar.Y) {
                    ArrayList arrayList9 = emcVar.M;
                    int size3 = arrayList9.size();
                    int i17 = 0;
                    while (i17 < size3) {
                        Object obj3 = arrayList9.get(i17);
                        i17++;
                        dmc dmcVar4 = (dmc) obj3;
                        if (dmcVar4.b && dmcVar4.e > 0.0f && !dmcVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(dmcVar4.d);
                            mixedSoundInfo.volume = dmcVar4.e;
                            float f9 = dmcVar4.j;
                            float f10 = dmcVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = dmcVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((dmcVar4.k - f9) * f10)) * 1000;
                            emcVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = lfbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = lfbVar.u0;
                    float f11 = lfbVar.s0;
                    float f12 = lfbVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (lfbVar.K) {
                        long j18 = ((long) (lfbVar.r0 - (lfbVar.Z * lfbVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((lfbVar.t0 - f11) * f12)) * 1000;
                    emcVar.a0.add(mixedSoundInfo2);
                }
                String str4 = lfbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = lfbVar.G;
                    float f13 = lfbVar.E;
                    float f14 = lfbVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (lfbVar.K) {
                        long j21 = ((long) (lfbVar.D - (lfbVar.Z * lfbVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((lfbVar.F - f13) * f14)) * 1000;
                    emcVar.a0.add(mixedSoundInfo3);
                }
                fkcVar2.a(emcVar);
                return;
            case 11:
                zrb zrbVar = (zrb) this.b;
                qd qdVar = (qd) this.e;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                try {
                    qdVar.dismiss();
                } catch (Exception e2) {
                    ef4.g(e2, true);
                }
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    kh7.s1(zrbVar.d).K3(0);
                    return;
                }
                if (tL_error6 == null || tL_error6.code != -1000) {
                    String M0 = ag6.M0(2131751062, null);
                    if (tL_error6 != null) {
                        StringBuilder l = a10.l(M0, "\n");
                        l.append(tL_error6.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zrbVar.getContext());
                    String M02 = ag6.M0(R.string.AppName, null);
                    qd qdVar2 = alertDialog$Builder.a;
                    qdVar2.S = M02;
                    qdVar2.U = M0;
                    a10.u(null, 2131747505, alertDialog$Builder, null);
                    return;
                }
                return;
            case 12:
                TLObject tLObject7 = (TLObject) this.d;
                jvb jvbVar = (jvb) this.b;
                kvb kvbVar = (kvb) this.c;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                lvb.A--;
                if (tLObject7 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject7;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (jvbVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (jvbVar != null) {
                                jvbVar.r = tL_theme2;
                            } else {
                                kvbVar.G = tL_theme2;
                                kvbVar.H = false;
                                kvbVar.h0 = null;
                                kvbVar.i0 = null;
                                rt7.f(kvbVar.F).a(kvbVar, rt7.a2);
                                rt7.f(kvbVar.F).a(kvbVar, rt7.b2);
                                ze4 H = ze4.H(kvbVar.F);
                                TLRPC.TL_theme tL_theme3 = kvbVar.G;
                                H.Z(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (kvb.a(jvbVar, themeSettings)) {
                            z = false;
                        } else {
                            kvb.g(jvbVar, themeSettings);
                            kvb kvbVar2 = lvb.I;
                            if (kvbVar2 == kvbVar && kvbVar2.Z == jvbVar.a) {
                                lvb.r1(false, false);
                                lvb.J(a.b, false);
                                kvb kvbVar3 = lvb.I;
                                lvb.I1(kvbVar3, lvb.J == kvbVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        jvbVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r12 = z;
                    }
                    if (lvb.A != 0) {
                        lvb.B = (int) (System.currentTimeMillis() / 1000);
                        lvb.w1(r12, false);
                        return;
                    }
                    return;
                }
                r12 = false;
                if (lvb.A != 0) {
                }
                break;
            case 13:
                ((h71) this.b).a(lvb.R0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 14:
                g5c g5cVar = (g5c) this.b;
                TLObject tLObject8 = (TLObject) this.d;
                String str5 = (String) this.c;
                qd qdVar3 = (qd) this.e;
                k5c k5cVar = g5cVar.a;
                if (tLObject8 != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject8;
                    for (int i18 = 0; i18 < updates.updates.size(); i18++) {
                        if (updates.updates.get(i18) instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i18);
                            TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                            tL_messageActionTopicCreate.title = str5;
                            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                            tL_messageService.action = tL_messageActionTopicCreate;
                            tL_messageService.peer_id = k5cVar.getMessagesController().y1(k5cVar.a);
                            tL_messageService.dialog_id = k5cVar.a;
                            tL_messageService.id = tL_updateMessageID.id;
                            tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                            ArrayList arrayList10 = new ArrayList();
                            i3 = ((e) k5cVar).currentAccount;
                            arrayList10.add(new e97(i3, tL_messageService, false, false));
                            TLRPC.Chat M03 = k5cVar.getMessagesController().M0(Long.valueOf(-k5cVar.a));
                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                            tL_forumTopic.id = tL_updateMessageID.id;
                            long j23 = k5cVar.b;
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
                            tL_forumTopic.from_id = k5cVar.getMessagesController().y1(k5cVar.getUserConfig().n);
                            tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                            tL_forumTopic.icon_color = k5cVar.F;
                            bw1 bw1Var = k5cVar.E;
                            if (bw1Var != null) {
                                bw1Var.gb();
                                bw1Var.kb();
                                bw1Var.Pb(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                bw1Var.c = true;
                                bw1Var.N6();
                                bw1Var.xd(true);
                                bw1Var.p1.n(true);
                                bw1Var.Dd();
                                bw1Var.g2.setCurrentTopic(bw1Var.c());
                                bw1Var.Ad(true);
                                bw1Var.Pc(true);
                                bw1Var.D7(true);
                                bw1Var.H4(true, true);
                                bw1Var.Za();
                                k5cVar.getMessagesController().j4.q(k5cVar.a, tL_forumTopic, true);
                                k5cVar.finishFragment();
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -k5cVar.a);
                                bundle.putInt("message_id", 1);
                                bundle.putInt("unread_count", 0);
                                bundle.putBoolean("historyPreloaded", false);
                                bw1 bw1Var2 = new bw1(bundle);
                                bw1Var2.Pb(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                bw1Var2.c = true;
                                k5cVar.getMessagesController().j4.q(k5cVar.a, tL_forumTopic, true);
                                k5cVar.presentFragment(bw1Var2);
                            }
                        }
                    }
                }
                qdVar3.dismiss();
                return;
            case 15:
                x8c x8cVar = (x8c) this.b;
                ny5 ny5Var = (ny5) this.c;
                kh7 kh7Var = (kh7) this.d;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) this.e;
                ny5Var.v();
                kh7Var.j4.t(-x8cVar.f, tL_forumTopic2.id, !tL_forumTopic2.pinned, x8cVar.s);
                return;
            case 16:
                a();
                return;
            case 17:
                b();
                return;
            case 18:
                c();
                return;
            case 19:
                d();
                return;
            case 20:
                e();
                return;
            case 21:
                f();
                return;
            case 22:
                g();
                return;
            case 23:
                h();
                return;
            case 24:
                i();
                return;
            case 25:
                j();
                return;
            case 26:
                k();
                return;
            case 27:
                l();
                return;
            case 28:
                m();
                return;
            default:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.d, (TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.e);
                return;
        }
    }

    public /* synthetic */ qza(ajc ajcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = ajcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ qza(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public /* synthetic */ qza(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ qza(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ qza(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public /* synthetic */ qza(TLObject tLObject, jvb jvbVar, kvb kvbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = jvbVar;
        this.c = kvbVar;
        this.e = tL_theme;
    }
}
