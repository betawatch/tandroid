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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ aya(mqb mqbVar, qd qdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = mqbVar;
        this.e = qdVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        p9c p9cVar = (p9c) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        z8c z8cVar = p9cVar.u1;
        o9c o9cVar = p9cVar.D1;
        p9cVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            p9cVar.O0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                p9cVar.K1 = false;
                TLRPC.TL_textWithEntities G0 = p9c.G0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(G0.text);
                u87.b(valueOf, G0.entities, false, true, false, false, 0);
                p9cVar.v1.setText(p9cVar.H0(valueOf));
                o9cVar.D(z8cVar);
                return;
            }
        }
        if (p9cVar.K1) {
            p9cVar.dismiss();
            es7.e().k(es7.S4, 1, qf6.M0(2131743585, null));
            return;
        }
        zzb.x(null, 2131743585, new c41((FrameLayout) p9cVar.b, p9cVar.H0), null);
        k9c k9cVar = p9cVar.s1.e;
        String str = p9cVar.r1;
        p9cVar.q1 = str;
        k9cVar.setText(p9c.E0(str, null, null));
        o9cVar.D(z8cVar);
    }

    private final void b() {
        zac zacVar = (zac) this.b;
        u87 u87Var = (u87) this.c;
        u21 u21Var = (u21) this.d;
        qq2 qq2Var = (qq2) this.e;
        u87Var.k.originalLanguage = "und";
        zacVar.getMessagesStorage().a2(u21Var.a, u87Var.k);
        zacVar.L.remove(u21Var);
        qq2Var.a("und");
    }

    private final void c() {
        zac zacVar = (zac) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        String str = (String) this.d;
        xac xacVar = (xac) this.e;
        storyItem.detectedLng = str;
        zacVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        zacVar.J.remove(xacVar);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).o0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        pdc pdcVar = (pdc) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            pdcVar.l0(new cac(pdcVar, str, (byte) 4));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            pdcVar.D0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            pdcVar.L0(qf6.M0(2131743570, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            pdcVar.L0(qf6.M0(2131743570, null), qf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? qf6.G(intValue, "Seconds", new Object[0]) : qf6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void f() {
        vec vecVar = (vec) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = vecVar.a;
        ah7.s1(i).k4(arrayList, true);
        ArrayList arrayList3 = vecVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            uec uecVar = (uec) arrayList3.get(i2);
            if (uecVar == null || uecVar.a() <= 0 || hashSet.contains(Long.valueOf(uecVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        vecVar.c = true;
        vecVar.d = false;
        if (isEmpty != isEmpty2) {
            es7.f(i).k(es7.e3, new Object[0]);
        }
        vecVar.e();
        if (vecVar.e) {
            vecVar.e = false;
            vecVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        os2 os2Var = (os2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        wj7 wj7Var = (wj7) os2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) os2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            wj7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            wj7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = wj7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            wj7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = wj7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), wj7.b));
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
            wj7.f(b);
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
        lhc lhcVar = (lhc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = lhcVar.a;
        ArrayList arrayList = (ArrayList) lhcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                ah7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                ah7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                pj7.a0(i).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long C1 = u87.C1(tL_contacts_resolvedPeer.peer);
                lhcVar.b.put(str, new khc(C1));
                while (i2 < arrayList.size()) {
                    ((qic) arrayList.get(i2)).a(Long.valueOf(C1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((qic) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((qic) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            zzb.x(null, 2131750639, c41.b0(Q), null);
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (dy5) this.e);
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
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v9, types: [boolean] */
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
        es6 es6Var;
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
                q0b q0bVar = (q0b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error != null || !(tLObject instanceof TLRPC.Updates)) {
                    q0bVar.j().g0(tL_error, false);
                    return;
                }
                q0bVar.i2 = true;
                q0bVar.m3 = null;
                q0bVar.X0(inputSavedStarGift, (TLRPC.Updates) tLObject, new bxa(q0bVar, (byte) 13));
                Utilities.d.b(new kca((Object) q0bVar, (Object) tLObject, (byte) 21));
                return;
            case 1:
                pza pzaVar = (pza) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                vn vnVar = pzaVar.I;
                pzaVar.i0 = false;
                if (starGift != null) {
                    pl.e3(runnable);
                    return;
                }
                o79 o79Var = pzaVar.m0;
                if (o79Var != null) {
                    o79Var.d();
                    pl.f3(new hya((byte) 1), 750L);
                }
                pzaVar.R.animate().alpha(0.0f).start();
                pzaVar.T.animate().alpha(1.0f).start();
                pzaVar.H.animate().alpha(1.0f).start();
                pzaVar.S.animate().alpha(0.0f).start();
                pzaVar.Q.animate().alpha(1.0f).start();
                pzaVar.N.setText(pl.U2(qf6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                vnVar.setText(qf6.M0(2131749733, null));
                vnVar.setTranslationY(pl.M(6.0f));
                pzaVar.J.setAlpha(0.0f);
                if (pzaVar.P != null) {
                    int i4 = 0;
                    while (true) {
                        c15[] c15VarArr = pzaVar.P;
                        if (i4 < c15VarArr.length) {
                            pl.D2(c15VarArr[i4]);
                            i4++;
                        } else {
                            pzaVar.P = null;
                        }
                    }
                }
                pzaVar.P = new c15[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift2 = (TL_stars.StarGift) arrayList3.get(i5);
                    c15 c15Var = new c15(pzaVar.a0, pzaVar.a, pzaVar.getContext());
                    c15Var.h(starGift2, false, false, false, false, true);
                    c15Var.y.setVisibility(8);
                    c15Var.setRibbonColor(-3065286);
                    bf0 bf0Var = c15Var.E;
                    FrameLayout.LayoutParams e = sye.e(42, 42, 17);
                    c15Var.F = e;
                    bf0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z2 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = pzaVar.O;
                    pzaVar.P[i5] = c15Var;
                    linearLayout.addView(c15Var, sye.q(74, 74, 0.0f, 51, 0, 0, z2 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 2:
                a7b a7bVar = (a7b) this.b;
                ql1 ql1Var = (ql1) this.c;
                String str = (String) this.d;
                o7b o7bVar = (o7b) this.e;
                p7b p7bVar = a7bVar.x;
                if (ql1Var != null) {
                    p7bVar.V.o(str, ql1Var);
                    if (!o7bVar.b && (i = o7bVar.a) >= 0) {
                        View m = p7bVar.U.m(i);
                        if (m instanceof a7b) {
                            a7bVar.r.e = ql1Var;
                            a7b a7bVar2 = (a7b) m;
                            a7bVar2.b.u0.d(false, false);
                            a7bVar2.g(false);
                        }
                    }
                }
                p7bVar.c0();
                return;
            case 3:
                b7b b7bVar = (b7b) this.b;
                ql1 ql1Var2 = (ql1) this.c;
                String str2 = (String) this.d;
                iic iicVar = (iic) this.e;
                b7bVar.k = false;
                b7bVar.d = ql1Var2;
                b7bVar.g = str2;
                z6b z6bVar = (z6b) iicVar.run();
                if (z6bVar != null) {
                    z6bVar.e(b7bVar, true);
                    return;
                }
                return;
            case 4:
                f9b f9bVar = (f9b) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                d9b d9bVar = (d9b) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!(tLObject2 instanceof TLRPC.TL_messageMediaDocument)) {
                    f9bVar.i();
                    f9bVar.n(tL_error2);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject2;
                    d9bVar.e = iw6.c0(tL_messageMediaDocument.document, d9bVar.c);
                    d9bVar.f = tL_messageMediaDocument;
                    f9bVar.b();
                    return;
                }
            case 5:
                f9b f9bVar2 = (f9b) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ff8 ff8Var = (ff8) this.d;
                c9b c9bVar = (c9b) this.e;
                f9bVar2.H = true;
                f9bVar2.I = (c9b[]) arrayList4.toArray(new c9b[0]);
                ff8Var.a(c9bVar);
                return;
            case 6:
                hg8 hg8Var = (hg8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.e;
                hg8Var.V1 = 0;
                if (tL_error3 != null || !(tLObject3 instanceof Vector)) {
                    rj.c0(hg8Var.a, tL_error3, hg8Var.B1, tL_messages_getAttachedStickers, new Object[0]);
                    hg8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject3;
                if (vector.objects.isEmpty()) {
                    hg8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    hg8Var.L1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    hg8Var.G0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                hg8Var.M1 = arrayList5;
                arrayList5.addAll(vector.objects);
                hg8Var.i1.setLayoutParams(sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                hg8Var.m1.setVisibility(8);
                hg8Var.z1[0].setVisibility(8);
                hg8Var.j1.f();
                return;
            case 7:
                nab nabVar = (nab) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                iw6 iw6Var = (iw6) this.e;
                nabVar.V1 = 0;
                if (tL_error4 != null) {
                    nabVar.dismiss();
                    e eVar = nabVar.B1;
                    if (eVar != null) {
                        zzb.x(null, 2131754378, c41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                oh8 oh8Var = new oh8(nabVar, b2);
                oh8Var.addTarget(nabVar.b);
                TransitionManager.beginDelayedTransition(nabVar.c, oh8Var);
                nabVar.n1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                nabVar.I1 = tL_messages_stickerSet;
                iw6Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = nabVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    nabVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = nabVar.I1;
                nabVar.X1 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                nabVar.y0();
                iw6Var.s1(nabVar.I1);
                nabVar.Q0();
                nabVar.O0();
                nabVar.N0();
                nabVar.j1.f();
                return;
            case 8:
                mbb mbbVar = (mbb) this.b;
                TLObject tLObject5 = (TLObject) this.d;
                qic qicVar = (qic) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                mbbVar.i = false;
                if (tLObject5 instanceof TL_stories.TL_storyAlbum) {
                    rbb a = rbb.a((TL_stories.TL_storyAlbum) tLObject5);
                    mbbVar.h.add(a);
                    mbbVar.g(true);
                    qicVar.a(a);
                    return;
                }
                if (tL_error5 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    c41.b0(S).g0(tL_error5, false);
                }
                es7 f2 = es7.f(mbbVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(mbbVar.b);
                objArr[1] = mbbVar;
                f2.k(es7.k3, objArr);
                return;
            case 9:
                int i7 = 2;
                int i8 = 5;
                int i9 = 4;
                qbb qbbVar = (qbb) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                pj7 pj7Var = (pj7) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i10 = qbbVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = qbbVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j6 = qbbVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(xbb.k0(arrayList6));
                ep9.r("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = pj7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i10).stepThis().dispose();
                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i11 = 0;
                        while (i11 < arrayList6.size()) {
                            TL_stories.StoryItem storyItem = ((u87) arrayList6.get(i11)).l;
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
                                executeFast.bindInteger(i8, qbbVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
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
                            pj7Var.p(th, b);
                            pl.e3(new nbb(qbbVar, b));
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
                pl.e3(new nbb(qbbVar, b));
                return;
            case 10:
                wdb wdbVar = (wdb) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                qic qicVar2 = (qic) this.e;
                wdbVar.getClass();
                pkc pkcVar = new pkc();
                pkcVar.J = true;
                pkcVar.Z = wdbVar.c1;
                pkcVar.h = wdbVar.k0;
                pkcVar.i = wdbVar.l0;
                pkcVar.k = wdbVar.i0;
                pkcVar.l = wdbVar.j0;
                File file = wdbVar.P0;
                pkcVar.B = file == null ? null : file.getPath();
                File file2 = wdbVar.W0;
                pkcVar.D = file2 == null ? null : file2.getPath();
                File file3 = wdbVar.X0;
                pkcVar.E = file3 == null ? null : file3.getPath();
                File file4 = wdbVar.Y0;
                pkcVar.F = file4 == null ? null : file4.getPath();
                int s = MediaController.s(pkcVar.k, pkcVar.l, pkcVar.m, true);
                float f3 = 8.0f;
                if (!wdbVar.K || str3 == null || wdbVar.v()) {
                    File file5 = wdbVar.Z0;
                    if (file5 != null) {
                        pkcVar.o = file5.getAbsolutePath();
                    } else {
                        pkcVar.o = str3;
                    }
                    pkcVar.I = true;
                    pkcVar.L = wdbVar.S;
                    if (wdbVar.v()) {
                        int i12 = 0;
                        boolean z3 = false;
                        while (i12 < wdbVar.T.size()) {
                            wdb wdbVar2 = (wdb) wdbVar.T.get(i12);
                            if (wdbVar2.K) {
                                wdbVar2.k0 = Math.max(wdbVar2.k0, iArr[i12][1]);
                                wdbVar2.l0 = Math.max(wdbVar2.l0, iArr[i12][2]);
                                wdbVar2.h0 = Math.max(wdbVar2.h0, iArr[i12][4]);
                                z3 = true;
                            }
                            i12++;
                            z3 = z3;
                        }
                        ArrayList a2 = okc.a(wdbVar);
                        pkcVar.M = a2;
                        if (z3) {
                            int size = a2.size();
                            int i13 = 0;
                            okc okcVar = null;
                            long j7 = 0;
                            while (i13 < size) {
                                Object obj = a2.get(i13);
                                i13++;
                                okc okcVar2 = (okc) obj;
                                float f4 = f3;
                                if (okcVar2.b) {
                                    long j8 = okcVar2.o;
                                    if (j8 > j7) {
                                        okcVar = okcVar2;
                                        j7 = j8;
                                    }
                                }
                                f3 = f4;
                            }
                            f = f3;
                            if (okcVar != null) {
                                float f5 = okcVar.o;
                                float f6 = okcVar.k;
                                float f7 = okcVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                wdbVar.h0 = j9;
                                pkcVar.v = j9;
                                pkcVar.r = j9;
                                j = -(okcVar.f + ((long) (f7 * f5)));
                                okcVar.f = j;
                                ArrayList arrayList8 = pkcVar.M;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj2 = arrayList8.get(i14);
                                    i14++;
                                    okc okcVar3 = (okc) obj2;
                                    if (okcVar3.b && okcVar3 != okcVar) {
                                        okcVar3.f += j;
                                    }
                                }
                                pkcVar.a = -1L;
                                pkcVar.b = -1L;
                                pkcVar.t = true;
                                pkcVar.j = -1;
                                pkcVar.u = 1.0f;
                                pkcVar.m = -1;
                                pkcVar.n = 30;
                                pkcVar.q = (long) (((wdbVar.h0 / 1000.0f) * s) / f);
                                pkcVar.A = null;
                            }
                        } else {
                            long j10 = wdbVar.S0;
                            wdbVar.h0 = j10;
                            pkcVar.v = j10;
                            pkcVar.r = j10;
                            f = 8.0f;
                        }
                    } else {
                        f = 8.0f;
                        if (wdbVar.o0 != null) {
                            long j11 = (long) ((wdbVar.t0 - wdbVar.s0) * wdbVar.q0);
                            wdbVar.h0 = j11;
                            pkcVar.v = j11;
                            pkcVar.r = j11;
                        } else if (wdbVar.y != null) {
                            long j12 = (long) ((wdbVar.F - wdbVar.E) * wdbVar.C);
                            wdbVar.h0 = j12;
                            pkcVar.v = j12;
                            pkcVar.r = j12;
                        } else {
                            long j13 = wdbVar.S0;
                            wdbVar.h0 = j13;
                            pkcVar.v = j13;
                            pkcVar.r = j13;
                        }
                    }
                    j = 0;
                    pkcVar.a = -1L;
                    pkcVar.b = -1L;
                    pkcVar.t = true;
                    pkcVar.j = -1;
                    pkcVar.u = 1.0f;
                    pkcVar.m = -1;
                    pkcVar.n = 30;
                    pkcVar.q = (long) (((wdbVar.h0 / 1000.0f) * s) / f);
                    pkcVar.A = null;
                } else {
                    pkcVar.o = str3;
                    pkcVar.I = false;
                    pkcVar.n = Math.min(59, iArr[0][7]);
                    int C = MediaController.C(str3);
                    if (C == -1) {
                        C = iArr[0][3];
                    }
                    pkcVar.j = C;
                    if (C >= 1000000 || (arrayList2 = wdbVar.T0) == null || arrayList2.isEmpty()) {
                        int i15 = pkcVar.j;
                        if (i15 < 500000) {
                            pkcVar.m = 2500000;
                            pkcVar.j = -1;
                        } else {
                            pkcVar.m = Utilities.j(i15, 3000000, 500000);
                        }
                    } else {
                        pkcVar.m = 2000000;
                        pkcVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(pkcVar.j);
                    sb2.append(" => ");
                    a10.q(pkcVar.m, sb2);
                    int i16 = iArr[0][4];
                    long j14 = i16;
                    wdbVar.h0 = j14;
                    pkcVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (wdbVar.Z * f8)) * 1000;
                    pkcVar.a = j15;
                    long j16 = ((long) (wdbVar.a0 * f8)) * 1000;
                    pkcVar.b = j16;
                    pkcVar.r = j16 - j15;
                    pkcVar.u = wdbVar.P;
                    pkcVar.t = wdbVar.Y;
                    pkcVar.q = (long) en4.A(i16 / 1000.0f, s, 8.0f, r2[5]);
                    pkcVar.q = Math.max(wdbVar.L.length(), pkcVar.q);
                    pkcVar.A = wdbVar.a1;
                    File file6 = wdbVar.Q0;
                    pkcVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                pkcVar.R = wdbVar.a;
                pkcVar.T = wdbVar.z0;
                pkcVar.S = wdbVar.y0;
                pkcVar.c = -1L;
                es6 es6Var2 = wdbVar.m0;
                if (es6Var2 != null) {
                    es6Var = es6Var2.clone();
                    pkcVar.H = es6Var;
                } else {
                    es6Var = new es6();
                    pkcVar.H = es6Var;
                }
                es6Var.B = new Matrix();
                pkcVar.H.B.set(wdbVar.n0);
                pkcVar.G = wdbVar.T0;
                pkcVar.P = Integer.valueOf(wdbVar.A0);
                pkcVar.Q = Integer.valueOf(wdbVar.B0);
                pkcVar.U = true;
                pkcVar.K = wdbVar.d1;
                pkcVar.a0.clear();
                if (wdbVar.v() && !wdbVar.Y) {
                    ArrayList arrayList9 = pkcVar.M;
                    int size3 = arrayList9.size();
                    int i17 = 0;
                    while (i17 < size3) {
                        Object obj3 = arrayList9.get(i17);
                        i17++;
                        okc okcVar4 = (okc) obj3;
                        if (okcVar4.b && okcVar4.e > 0.0f && !okcVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(okcVar4.d);
                            mixedSoundInfo.volume = okcVar4.e;
                            float f9 = okcVar4.j;
                            float f10 = okcVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = okcVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((okcVar4.k - f9) * f10)) * 1000;
                            pkcVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = wdbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = wdbVar.u0;
                    float f11 = wdbVar.s0;
                    float f12 = wdbVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (wdbVar.K) {
                        long j18 = ((long) (wdbVar.r0 - (wdbVar.Z * wdbVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((wdbVar.t0 - f11) * f12)) * 1000;
                    pkcVar.a0.add(mixedSoundInfo2);
                }
                String str4 = wdbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = wdbVar.G;
                    float f13 = wdbVar.E;
                    float f14 = wdbVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (wdbVar.K) {
                        long j21 = ((long) (wdbVar.D - (wdbVar.Z * wdbVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((wdbVar.F - f13) * f14)) * 1000;
                    pkcVar.a0.add(mixedSoundInfo3);
                }
                qicVar2.a(pkcVar);
                return;
            case 11:
                mqb mqbVar = (mqb) this.b;
                qd qdVar = (qd) this.e;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                try {
                    qdVar.dismiss();
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    ah7.s1(mqbVar.d).K3(0);
                    return;
                }
                if (tL_error6 == null || tL_error6.code != -1000) {
                    String M0 = qf6.M0(2131751062, null);
                    if (tL_error6 != null) {
                        StringBuilder l = a10.l(M0, "\n");
                        l.append(tL_error6.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mqbVar.getContext());
                    String M02 = qf6.M0(R.string.AppName, null);
                    qd qdVar2 = alertDialog$Builder.a;
                    qdVar2.S = M02;
                    qdVar2.U = M0;
                    a10.u(null, 2131747545, alertDialog$Builder, null);
                    return;
                }
                return;
            case 12:
                TLObject tLObject7 = (TLObject) this.d;
                utb utbVar = (utb) this.b;
                vtb vtbVar = (vtb) this.c;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                wtb.A--;
                if (tLObject7 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject7;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (utbVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (utbVar != null) {
                                utbVar.r = tL_theme2;
                            } else {
                                vtbVar.G = tL_theme2;
                                vtbVar.H = false;
                                vtbVar.h0 = null;
                                vtbVar.i0 = null;
                                es7.f(vtbVar.F).a(vtbVar, es7.Y1);
                                es7.f(vtbVar.F).a(vtbVar, es7.Z1);
                                qe4 H = qe4.H(vtbVar.F);
                                TLRPC.TL_theme tL_theme3 = vtbVar.G;
                                H.Z(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (vtb.a(utbVar, themeSettings)) {
                            z = false;
                        } else {
                            vtb.g(utbVar, themeSettings);
                            vtb vtbVar2 = wtb.I;
                            if (vtbVar2 == vtbVar && vtbVar2.Z == utbVar.a) {
                                wtb.r1(false, false);
                                wtb.J(a.b, false);
                                vtb vtbVar3 = wtb.I;
                                wtb.I1(vtbVar3, wtb.J == vtbVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        utbVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r13 = z;
                    }
                    if (wtb.A != 0) {
                        wtb.B = (int) (System.currentTimeMillis() / 1000);
                        wtb.w1(r13, false);
                        return;
                    }
                    return;
                }
                r13 = false;
                if (wtb.A != 0) {
                }
                break;
            case 13:
                ((h71) this.b).a(wtb.R0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 14:
                s3c s3cVar = (s3c) this.b;
                TLObject tLObject8 = (TLObject) this.d;
                String str5 = (String) this.c;
                qd qdVar3 = (qd) this.e;
                w3c w3cVar = s3cVar.a;
                if (tLObject8 != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject8;
                    for (int i18 = 0; i18 < updates.updates.size(); i18++) {
                        if (updates.updates.get(i18) instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i18);
                            TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                            tL_messageActionTopicCreate.title = str5;
                            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                            tL_messageService.action = tL_messageActionTopicCreate;
                            tL_messageService.peer_id = w3cVar.getMessagesController().y1(w3cVar.a);
                            tL_messageService.dialog_id = w3cVar.a;
                            tL_messageService.id = tL_updateMessageID.id;
                            tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                            ArrayList arrayList10 = new ArrayList();
                            i3 = ((e) w3cVar).currentAccount;
                            arrayList10.add(new u87(i3, tL_messageService, false, false));
                            TLRPC.Chat M03 = w3cVar.getMessagesController().M0(Long.valueOf(-w3cVar.a));
                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                            tL_forumTopic.id = tL_updateMessageID.id;
                            long j23 = w3cVar.b;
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
                            tL_forumTopic.from_id = w3cVar.getMessagesController().y1(w3cVar.getUserConfig().n);
                            tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                            tL_forumTopic.icon_color = w3cVar.F;
                            cw1 cw1Var = w3cVar.E;
                            if (cw1Var != null) {
                                cw1Var.gb();
                                cw1Var.kb();
                                cw1Var.Ob(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                cw1Var.c = true;
                                cw1Var.N6();
                                cw1Var.wd(true);
                                cw1Var.p1.n(true);
                                cw1Var.Cd();
                                cw1Var.g2.setCurrentTopic(cw1Var.c());
                                cw1Var.zd(true);
                                cw1Var.Oc(true);
                                cw1Var.D7(true);
                                cw1Var.H4(true, true);
                                cw1Var.Za();
                                w3cVar.getMessagesController().j4.q(w3cVar.a, tL_forumTopic, true);
                                w3cVar.finishFragment();
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -w3cVar.a);
                                bundle.putInt("message_id", 1);
                                bundle.putInt("unread_count", 0);
                                bundle.putBoolean("historyPreloaded", false);
                                cw1 cw1Var2 = new cw1(bundle);
                                cw1Var2.Ob(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                cw1Var2.c = true;
                                w3cVar.getMessagesController().j4.q(w3cVar.a, tL_forumTopic, true);
                                w3cVar.presentFragment(cw1Var2);
                            }
                        }
                    }
                }
                qdVar3.dismiss();
                return;
            case 15:
                j7c j7cVar = (j7c) this.b;
                dy5 dy5Var = (dy5) this.c;
                ah7 ah7Var = (ah7) this.d;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) this.e;
                dy5Var.v();
                ah7Var.j4.t(-j7cVar.f, tL_forumTopic2.id, !tL_forumTopic2.pinned, j7cVar.s);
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

    public /* synthetic */ aya(lhc lhcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = lhcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ aya(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public /* synthetic */ aya(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ aya(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ aya(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public /* synthetic */ aya(TLObject tLObject, utb utbVar, vtb vtbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = utbVar;
        this.c = vtbVar;
        this.e = tL_theme;
    }
}
