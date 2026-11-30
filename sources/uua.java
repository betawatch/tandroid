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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ uua(dnb dnbVar, hd hdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = dnbVar;
        this.e = hdVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        i6c i6cVar = (i6c) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        s5c s5cVar = i6cVar.y1;
        h6c h6cVar = i6cVar.H1;
        i6cVar.l1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            i6cVar.U0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                i6cVar.O1 = false;
                TLRPC.TL_textWithEntities M0 = i6c.M0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0.text);
                y57.b(valueOf, M0.entities, false, true, false, false, 0);
                i6cVar.z1.setText(i6cVar.N0(valueOf));
                h6cVar.D(s5cVar);
                return;
            }
        }
        if (i6cVar.O1) {
            i6cVar.dismiss();
            ep7.e().k(ep7.S4, 1, sc6.M0(2131743593, null));
            return;
        }
        mqb.x(null, 2131743593, new e31((FrameLayout) i6cVar.b, i6cVar.J0), null);
        d6c d6cVar = i6cVar.w1.e;
        String str = i6cVar.v1;
        i6cVar.u1 = str;
        d6cVar.setText(i6c.K0(str, null, null));
        h6cVar.D(s5cVar);
    }

    private final void b() {
        r7c r7cVar = (r7c) this.b;
        y57 y57Var = (y57) this.c;
        w11 w11Var = (w11) this.d;
        ip2 ip2Var = (ip2) this.e;
        y57Var.k.originalLanguage = "und";
        r7cVar.getMessagesStorage().Z1(w11Var.a, y57Var.k);
        r7cVar.L.remove(w11Var);
        ip2Var.a("und");
    }

    private final void c() {
        r7c r7cVar = (r7c) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        String str = (String) this.d;
        p7c p7cVar = (p7c) this.e;
        storyItem.detectedLng = str;
        r7cVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        r7cVar.J.remove(p7cVar);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).m0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        gac gacVar = (gac) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            gacVar.j0(new n9c(gacVar, str, (byte) 2));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            gacVar.C0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            gacVar.K0(sc6.M0(2131743578, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            gacVar.K0(sc6.M0(2131743578, null), sc6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? sc6.G(intValue, "Seconds", new Object[0]) : sc6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void f() {
        mbc mbcVar = (mbc) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = mbcVar.a;
        ce7.s1(i).j4(arrayList, true);
        ArrayList arrayList3 = mbcVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            lbc lbcVar = (lbc) arrayList3.get(i2);
            if (lbcVar == null || lbcVar.a() <= 0 || hashSet.contains(Long.valueOf(lbcVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        mbcVar.c = true;
        mbcVar.d = false;
        if (isEmpty != isEmpty2) {
            ep7.f(i).k(ep7.f3, new Object[0]);
        }
        mbcVar.e();
        if (mbcVar.e) {
            mbcVar.e = false;
            mbcVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        ce4 ce4Var = (ce4) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        yg7 yg7Var = (yg7) ce4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) ce4Var.g;
        if (((String) atomicMarkableReference.getReference()) != null) {
            yg7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            yg7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = yg7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            yg7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = yg7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), yg7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            sn2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            yg7.f(b);
            sn2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            sn2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void h() {
        e Q;
        bec becVar = (bec) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = becVar.a;
        ArrayList arrayList = (ArrayList) becVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                ce7.s1(i).j4(tL_contacts_resolvedPeer.users, false);
                ce7.s1(i).c4(tL_contacts_resolvedPeer.chats, false);
                rg7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long B1 = y57.B1(tL_contacts_resolvedPeer.peer);
                becVar.b.put(str, new aec(B1));
                while (i2 < arrayList.size()) {
                    ((gfc) arrayList.get(i2)).a(Long.valueOf(B1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((gfc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((gfc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            mqb.x(null, 2131750639, e31.b0(Q), null);
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (gv5) this.e);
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
        jp6 jp6Var;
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
                kxa kxaVar = (kxa) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error != null || !(tLObject instanceof TLRPC.Updates)) {
                    kxaVar.j().g0(tL_error, false);
                    return;
                }
                kxaVar.m2 = true;
                kxaVar.q3 = null;
                kxaVar.d1(inputSavedStarGift, (TLRPC.Updates) tLObject, new vta(kxaVar, (byte) 13));
                Utilities.d.c(new x9a((Object) kxaVar, (Object) tLObject, (byte) 19));
                return;
            case 1:
                jwa jwaVar = (jwa) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                hn hnVar = jwaVar.I;
                jwaVar.i0 = false;
                if (starGift != null) {
                    gl.d3(runnable);
                    return;
                }
                m49 m49Var = jwaVar.m0;
                if (m49Var != null) {
                    m49Var.d();
                    gl.e3(new bva((byte) 1), 750L);
                }
                jwaVar.R.animate().alpha(0.0f).start();
                jwaVar.T.animate().alpha(1.0f).start();
                jwaVar.H.animate().alpha(1.0f).start();
                jwaVar.S.animate().alpha(0.0f).start();
                jwaVar.Q.animate().alpha(1.0f).start();
                jwaVar.N.setText(gl.T2(sc6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                hnVar.setText(sc6.M0(2131749733, null));
                hnVar.setTranslationY(gl.M(6.0f));
                jwaVar.J.setAlpha(0.0f);
                if (jwaVar.P != null) {
                    int i4 = 0;
                    while (true) {
                        py4[] py4VarArr = jwaVar.P;
                        if (i4 < py4VarArr.length) {
                            gl.C2(py4VarArr[i4]);
                            i4++;
                        } else {
                            jwaVar.P = null;
                        }
                    }
                }
                jwaVar.P = new py4[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift2 = (TL_stars.StarGift) arrayList3.get(i5);
                    py4 py4Var = new py4(jwaVar.a0, jwaVar.a, jwaVar.getContext());
                    py4Var.h(starGift2, false, false, false, false, true);
                    py4Var.y.setVisibility(8);
                    py4Var.setRibbonColor(-3065286);
                    de0 de0Var = py4Var.E;
                    FrameLayout.LayoutParams e = que.e(42, 42, 17);
                    py4Var.F = e;
                    de0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z2 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = jwaVar.O;
                    jwaVar.P[i5] = py4Var;
                    linearLayout.addView(py4Var, que.q(74, 74, 0.0f, 51, 0, 0, z2 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 2:
                v3b v3bVar = (v3b) this.b;
                qk1 qk1Var = (qk1) this.c;
                String str = (String) this.d;
                j4b j4bVar = (j4b) this.e;
                k4b k4bVar = v3bVar.x;
                if (qk1Var != null) {
                    k4bVar.V.l(str, qk1Var);
                    if (!j4bVar.b && (i = j4bVar.a) >= 0) {
                        View m = k4bVar.U.m(i);
                        if (m instanceof v3b) {
                            v3bVar.r.e = qk1Var;
                            v3b v3bVar2 = (v3b) m;
                            v3bVar2.b.u0.d(false, false);
                            v3bVar2.g(false);
                        }
                    }
                }
                k4bVar.a0();
                return;
            case 3:
                w3b w3bVar = (w3b) this.b;
                qk1 qk1Var2 = (qk1) this.c;
                String str2 = (String) this.d;
                yec yecVar = (yec) this.e;
                w3bVar.k = false;
                w3bVar.d = qk1Var2;
                w3bVar.g = str2;
                u3b u3bVar = (u3b) yecVar.run();
                if (u3bVar != null) {
                    u3bVar.e(w3bVar, true);
                    return;
                }
                return;
            case 4:
                a6b a6bVar = (a6b) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                y5b y5bVar = (y5b) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!(tLObject2 instanceof TLRPC.TL_messageMediaDocument)) {
                    a6bVar.i();
                    a6bVar.n(tL_error2);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject2;
                    y5bVar.e = ot6.c0(tL_messageMediaDocument.document, y5bVar.c);
                    y5bVar.f = tL_messageMediaDocument;
                    a6bVar.b();
                    return;
                }
            case 5:
                a6b a6bVar2 = (a6b) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ec8 ec8Var = (ec8) this.d;
                x5b x5bVar = (x5b) this.e;
                a6bVar2.H = true;
                a6bVar2.I = (x5b[]) arrayList4.toArray(new x5b[0]);
                ec8Var.a(x5bVar);
                return;
            case 6:
                ed8 ed8Var = (ed8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.e;
                ed8Var.Z1 = 0;
                if (tL_error3 != null || !(tLObject3 instanceof Vector)) {
                    ij.c0(ed8Var.a, tL_error3, ed8Var.F1, tL_messages_getAttachedStickers, new Object[0]);
                    ed8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject3;
                if (vector.objects.isEmpty()) {
                    ed8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    ed8Var.P1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    ed8Var.M0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                ed8Var.Q1 = arrayList5;
                arrayList5.addAll(vector.objects);
                ed8Var.m1.setLayoutParams(que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                ed8Var.q1.setVisibility(8);
                ed8Var.D1[0].setVisibility(8);
                ed8Var.n1.f();
                return;
            case 7:
                i7b i7bVar = (i7b) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                ot6 ot6Var = (ot6) this.e;
                i7bVar.Z1 = 0;
                if (tL_error4 != null) {
                    i7bVar.dismiss();
                    e eVar = i7bVar.F1;
                    if (eVar != null) {
                        mqb.x(null, 2131754378, e31.b0(eVar), null);
                        return;
                    }
                    return;
                }
                le8 le8Var = new le8(i7bVar, b2);
                le8Var.addTarget(i7bVar.b);
                TransitionManager.beginDelayedTransition(i7bVar.c, le8Var);
                i7bVar.r1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                i7bVar.M1 = tL_messages_stickerSet;
                ot6Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = i7bVar.M1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    i7bVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = i7bVar.M1;
                i7bVar.b2 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                i7bVar.E0();
                ot6Var.s1(i7bVar.M1);
                i7bVar.W0();
                i7bVar.U0();
                i7bVar.T0();
                i7bVar.n1.f();
                return;
            case 8:
                h8b h8bVar = (h8b) this.b;
                TLObject tLObject5 = (TLObject) this.d;
                gfc gfcVar = (gfc) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                h8bVar.i = false;
                if (tLObject5 instanceof TL_stories.TL_storyAlbum) {
                    m8b a = m8b.a((TL_stories.TL_storyAlbum) tLObject5);
                    h8bVar.h.add(a);
                    h8bVar.f(true);
                    gfcVar.a(a);
                    return;
                }
                if (tL_error5 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    e31.b0(S).g0(tL_error5, false);
                }
                ep7 f2 = ep7.f(h8bVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(h8bVar.b);
                objArr[1] = h8bVar;
                f2.k(ep7.l3, objArr);
                return;
            case 9:
                int i7 = 2;
                int i8 = 5;
                int i9 = 4;
                l8b l8bVar = (l8b) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                rg7 rg7Var = (rg7) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i10 = l8bVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = l8bVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j6 = l8bVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(s8b.k0(arrayList6));
                ck9.s("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = rg7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i10).stepThis().dispose();
                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i11 = 0;
                        while (i11 < arrayList6.size()) {
                            TL_stories.StoryItem storyItem = ((y57) arrayList6.get(i11)).l;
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
                                executeFast.bindInteger(i8, l8bVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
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
                            rg7Var.p(th, b);
                            gl.d3(new i8b(l8bVar, b));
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
                gl.d3(new i8b(l8bVar, b));
                return;
            case 10:
                rab rabVar = (rab) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                gfc gfcVar2 = (gfc) this.e;
                rabVar.getClass();
                fhc fhcVar = new fhc();
                fhcVar.J = true;
                fhcVar.Z = rabVar.c1;
                fhcVar.h = rabVar.k0;
                fhcVar.i = rabVar.l0;
                fhcVar.k = rabVar.i0;
                fhcVar.l = rabVar.j0;
                File file = rabVar.P0;
                fhcVar.B = file == null ? null : file.getPath();
                File file2 = rabVar.W0;
                fhcVar.D = file2 == null ? null : file2.getPath();
                File file3 = rabVar.X0;
                fhcVar.E = file3 == null ? null : file3.getPath();
                File file4 = rabVar.Y0;
                fhcVar.F = file4 == null ? null : file4.getPath();
                int s = MediaController.s(fhcVar.k, fhcVar.l, fhcVar.m, true);
                float f3 = 8.0f;
                if (!rabVar.K || str3 == null || rabVar.v()) {
                    File file5 = rabVar.Z0;
                    if (file5 != null) {
                        fhcVar.o = file5.getAbsolutePath();
                    } else {
                        fhcVar.o = str3;
                    }
                    fhcVar.I = true;
                    fhcVar.L = rabVar.S;
                    if (rabVar.v()) {
                        int i12 = 0;
                        boolean z3 = false;
                        while (i12 < rabVar.T.size()) {
                            rab rabVar2 = (rab) rabVar.T.get(i12);
                            if (rabVar2.K) {
                                rabVar2.k0 = Math.max(rabVar2.k0, iArr[i12][1]);
                                rabVar2.l0 = Math.max(rabVar2.l0, iArr[i12][2]);
                                rabVar2.h0 = Math.max(rabVar2.h0, iArr[i12][4]);
                                z3 = true;
                            }
                            i12++;
                            z3 = z3;
                        }
                        ArrayList a2 = ehc.a(rabVar);
                        fhcVar.M = a2;
                        if (z3) {
                            int size = a2.size();
                            int i13 = 0;
                            ehc ehcVar = null;
                            long j7 = 0;
                            while (i13 < size) {
                                Object obj = a2.get(i13);
                                i13++;
                                ehc ehcVar2 = (ehc) obj;
                                float f4 = f3;
                                if (ehcVar2.b) {
                                    long j8 = ehcVar2.o;
                                    if (j8 > j7) {
                                        ehcVar = ehcVar2;
                                        j7 = j8;
                                    }
                                }
                                f3 = f4;
                            }
                            f = f3;
                            if (ehcVar != null) {
                                float f5 = ehcVar.o;
                                float f6 = ehcVar.k;
                                float f7 = ehcVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                rabVar.h0 = j9;
                                fhcVar.v = j9;
                                fhcVar.r = j9;
                                j = -(ehcVar.f + ((long) (f7 * f5)));
                                ehcVar.f = j;
                                ArrayList arrayList8 = fhcVar.M;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj2 = arrayList8.get(i14);
                                    i14++;
                                    ehc ehcVar3 = (ehc) obj2;
                                    if (ehcVar3.b && ehcVar3 != ehcVar) {
                                        ehcVar3.f += j;
                                    }
                                }
                                fhcVar.a = -1L;
                                fhcVar.b = -1L;
                                fhcVar.t = true;
                                fhcVar.j = -1;
                                fhcVar.u = 1.0f;
                                fhcVar.m = -1;
                                fhcVar.n = 30;
                                fhcVar.q = (long) (((rabVar.h0 / 1000.0f) * s) / f);
                                fhcVar.A = null;
                            }
                        } else {
                            long j10 = rabVar.S0;
                            rabVar.h0 = j10;
                            fhcVar.v = j10;
                            fhcVar.r = j10;
                            f = 8.0f;
                        }
                    } else {
                        f = 8.0f;
                        if (rabVar.o0 != null) {
                            long j11 = (long) ((rabVar.t0 - rabVar.s0) * rabVar.q0);
                            rabVar.h0 = j11;
                            fhcVar.v = j11;
                            fhcVar.r = j11;
                        } else if (rabVar.y != null) {
                            long j12 = (long) ((rabVar.F - rabVar.E) * rabVar.C);
                            rabVar.h0 = j12;
                            fhcVar.v = j12;
                            fhcVar.r = j12;
                        } else {
                            long j13 = rabVar.S0;
                            rabVar.h0 = j13;
                            fhcVar.v = j13;
                            fhcVar.r = j13;
                        }
                    }
                    j = 0;
                    fhcVar.a = -1L;
                    fhcVar.b = -1L;
                    fhcVar.t = true;
                    fhcVar.j = -1;
                    fhcVar.u = 1.0f;
                    fhcVar.m = -1;
                    fhcVar.n = 30;
                    fhcVar.q = (long) (((rabVar.h0 / 1000.0f) * s) / f);
                    fhcVar.A = null;
                } else {
                    fhcVar.o = str3;
                    fhcVar.I = false;
                    fhcVar.n = Math.min(59, iArr[0][7]);
                    int C = MediaController.C(str3);
                    if (C == -1) {
                        C = iArr[0][3];
                    }
                    fhcVar.j = C;
                    if (C >= 1000000 || (arrayList2 = rabVar.T0) == null || arrayList2.isEmpty()) {
                        int i15 = fhcVar.j;
                        if (i15 < 500000) {
                            fhcVar.m = 2500000;
                            fhcVar.j = -1;
                        } else {
                            fhcVar.m = Utilities.j(i15, 3000000, 500000);
                        }
                    } else {
                        fhcVar.m = 2000000;
                        fhcVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(fhcVar.j);
                    sb2.append(" => ");
                    b00.q(fhcVar.m, sb2);
                    int i16 = iArr[0][4];
                    long j14 = i16;
                    rabVar.h0 = j14;
                    fhcVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (rabVar.Z * f8)) * 1000;
                    fhcVar.a = j15;
                    long j16 = ((long) (rabVar.a0 * f8)) * 1000;
                    fhcVar.b = j16;
                    fhcVar.r = j16 - j15;
                    fhcVar.u = rabVar.P;
                    fhcVar.t = rabVar.Y;
                    fhcVar.q = (long) uv6.d(i16 / 1000.0f, s, 8.0f, r2[5]);
                    fhcVar.q = Math.max(rabVar.L.length(), fhcVar.q);
                    fhcVar.A = rabVar.a1;
                    File file6 = rabVar.Q0;
                    fhcVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                fhcVar.R = rabVar.a;
                fhcVar.T = rabVar.z0;
                fhcVar.S = rabVar.y0;
                fhcVar.c = -1L;
                jp6 jp6Var2 = rabVar.m0;
                if (jp6Var2 != null) {
                    jp6Var = jp6Var2.clone();
                    fhcVar.H = jp6Var;
                } else {
                    jp6Var = new jp6();
                    fhcVar.H = jp6Var;
                }
                jp6Var.B = new Matrix();
                fhcVar.H.B.set(rabVar.n0);
                fhcVar.G = rabVar.T0;
                fhcVar.P = Integer.valueOf(rabVar.A0);
                fhcVar.Q = Integer.valueOf(rabVar.B0);
                fhcVar.U = true;
                fhcVar.K = rabVar.d1;
                fhcVar.a0.clear();
                if (rabVar.v() && !rabVar.Y) {
                    ArrayList arrayList9 = fhcVar.M;
                    int size3 = arrayList9.size();
                    int i17 = 0;
                    while (i17 < size3) {
                        Object obj3 = arrayList9.get(i17);
                        i17++;
                        ehc ehcVar4 = (ehc) obj3;
                        if (ehcVar4.b && ehcVar4.e > 0.0f && !ehcVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(ehcVar4.d);
                            mixedSoundInfo.volume = ehcVar4.e;
                            float f9 = ehcVar4.j;
                            float f10 = ehcVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = ehcVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((ehcVar4.k - f9) * f10)) * 1000;
                            fhcVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = rabVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = rabVar.u0;
                    float f11 = rabVar.s0;
                    float f12 = rabVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (rabVar.K) {
                        long j18 = ((long) (rabVar.r0 - (rabVar.Z * rabVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((rabVar.t0 - f11) * f12)) * 1000;
                    fhcVar.a0.add(mixedSoundInfo2);
                }
                String str4 = rabVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = rabVar.G;
                    float f13 = rabVar.E;
                    float f14 = rabVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (rabVar.K) {
                        long j21 = ((long) (rabVar.D - (rabVar.Z * rabVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((rabVar.F - f13) * f14)) * 1000;
                    fhcVar.a0.add(mixedSoundInfo3);
                }
                gfcVar2.a(fhcVar);
                return;
            case 11:
                dnb dnbVar = (dnb) this.b;
                hd hdVar = (hd) this.e;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                try {
                    hdVar.dismiss();
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    ce7.s1(dnbVar.d).J3(0);
                    return;
                }
                if (tL_error6 == null || tL_error6.code != -1000) {
                    String M0 = sc6.M0(2131751062, null);
                    if (tL_error6 != null) {
                        StringBuilder l = b00.l(M0, "\n");
                        l.append(tL_error6.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dnbVar.getContext());
                    String M02 = sc6.M0(R.string.AppName, null);
                    hd hdVar2 = alertDialog$Builder.a;
                    hdVar2.S = M02;
                    hdVar2.U = M0;
                    b00.u(null, 2131747550, alertDialog$Builder, null);
                    return;
                }
                return;
            case 12:
                TLObject tLObject7 = (TLObject) this.d;
                nqb nqbVar = (nqb) this.b;
                oqb oqbVar = (oqb) this.c;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                pqb.A--;
                if (tLObject7 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject7;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (nqbVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (nqbVar != null) {
                                nqbVar.r = tL_theme2;
                            } else {
                                oqbVar.G = tL_theme2;
                                oqbVar.H = false;
                                oqbVar.h0 = null;
                                oqbVar.i0 = null;
                                ep7.f(oqbVar.F).a(oqbVar, ep7.Y1);
                                ep7.f(oqbVar.F).a(oqbVar, ep7.Z1);
                                tc4 H = tc4.H(oqbVar.F);
                                TLRPC.TL_theme tL_theme3 = oqbVar.G;
                                H.Y(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (oqb.a(nqbVar, themeSettings)) {
                            z = false;
                        } else {
                            oqb.g(nqbVar, themeSettings);
                            oqb oqbVar2 = pqb.I;
                            if (oqbVar2 == oqbVar && oqbVar2.Z == nqbVar.a) {
                                pqb.r1(false, false);
                                pqb.J(a.b, false);
                                oqb oqbVar3 = pqb.I;
                                pqb.I1(oqbVar3, pqb.J == oqbVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        nqbVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r13 = z;
                    }
                    if (pqb.A != 0) {
                        pqb.B = (int) (System.currentTimeMillis() / 1000);
                        pqb.w1(r13, false);
                        return;
                    }
                    return;
                }
                r13 = false;
                if (pqb.A != 0) {
                }
                break;
            case 13:
                ((j61) this.b).a(pqb.R0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 14:
                j0c j0cVar = (j0c) this.b;
                TLObject tLObject8 = (TLObject) this.d;
                String str5 = (String) this.c;
                hd hdVar3 = (hd) this.e;
                n0c n0cVar = j0cVar.a;
                if (tLObject8 != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject8;
                    for (int i18 = 0; i18 < updates.updates.size(); i18++) {
                        if (updates.updates.get(i18) instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i18);
                            TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                            tL_messageActionTopicCreate.title = str5;
                            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                            tL_messageService.action = tL_messageActionTopicCreate;
                            tL_messageService.peer_id = n0cVar.getMessagesController().y1(n0cVar.a);
                            tL_messageService.dialog_id = n0cVar.a;
                            tL_messageService.id = tL_updateMessageID.id;
                            tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                            ArrayList arrayList10 = new ArrayList();
                            i3 = ((e) n0cVar).currentAccount;
                            arrayList10.add(new y57(i3, tL_messageService, false, false));
                            TLRPC.Chat M03 = n0cVar.getMessagesController().M0(Long.valueOf(-n0cVar.a));
                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                            tL_forumTopic.id = tL_updateMessageID.id;
                            long j23 = n0cVar.b;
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
                            tL_forumTopic.from_id = n0cVar.getMessagesController().y1(n0cVar.getUserConfig().n);
                            tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                            tL_forumTopic.icon_color = n0cVar.F;
                            cv1 cv1Var = n0cVar.E;
                            if (cv1Var != null) {
                                cv1Var.fb();
                                cv1Var.jb();
                                cv1Var.Nb(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                cv1Var.c = true;
                                cv1Var.M6();
                                cv1Var.vd(true);
                                cv1Var.p1.n(true);
                                cv1Var.Bd();
                                cv1Var.g2.setCurrentTopic(cv1Var.c());
                                cv1Var.yd(true);
                                cv1Var.Oc(true);
                                cv1Var.D7(true);
                                cv1Var.G4(true, true);
                                cv1Var.Ya();
                                n0cVar.getMessagesController().h4.q(n0cVar.a, tL_forumTopic, true);
                                n0cVar.finishFragment();
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -n0cVar.a);
                                bundle.putInt("message_id", 1);
                                bundle.putInt("unread_count", 0);
                                bundle.putBoolean("historyPreloaded", false);
                                cv1 cv1Var2 = new cv1(bundle);
                                cv1Var2.Nb(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                cv1Var2.c = true;
                                n0cVar.getMessagesController().h4.q(n0cVar.a, tL_forumTopic, true);
                                n0cVar.presentFragment(cv1Var2);
                            }
                        }
                    }
                }
                hdVar3.dismiss();
                return;
            case 15:
                c4c c4cVar = (c4c) this.b;
                gv5 gv5Var = (gv5) this.c;
                ce7 ce7Var = (ce7) this.d;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) this.e;
                gv5Var.v();
                ce7Var.h4.t(-c4cVar.f, tL_forumTopic2.id, !tL_forumTopic2.pinned, c4cVar.s);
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

    public /* synthetic */ uua(bec becVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = becVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ uua(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public /* synthetic */ uua(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ uua(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ uua(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public /* synthetic */ uua(TLObject tLObject, nqb nqbVar, oqb oqbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = nqbVar;
        this.c = oqbVar;
        this.e = tL_theme;
    }
}
