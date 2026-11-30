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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cwa(lob lobVar, id idVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = lobVar;
        this.e = idVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        p7c p7cVar = (p7c) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        z6c z6cVar = p7cVar.y1;
        o7c o7cVar = p7cVar.H1;
        p7cVar.l1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            p7cVar.U0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                p7cVar.O1 = false;
                TLRPC.TL_textWithEntities M0 = p7c.M0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0.text);
                a77.b(valueOf, M0.entities, false, true, false, false, 0);
                p7cVar.z1.setText(p7cVar.N0(valueOf));
                o7cVar.D(z6cVar);
                return;
            }
        }
        if (p7cVar.O1) {
            p7cVar.dismiss();
            lq7.e().k(lq7.S4, 1, xd6.M0(2131743593, null));
            return;
        }
        irb.y(null, 2131743593, new e31((FrameLayout) p7cVar.b, p7cVar.J0), null);
        k7c k7cVar = p7cVar.w1.e;
        String str = p7cVar.v1;
        p7cVar.u1 = str;
        k7cVar.setText(p7c.K0(str, null, null));
        o7cVar.D(z6cVar);
    }

    private final void b() {
        y8c y8cVar = (y8c) this.b;
        a77 a77Var = (a77) this.c;
        w11 w11Var = (w11) this.d;
        jp2 jp2Var = (jp2) this.e;
        a77Var.k.originalLanguage = "und";
        y8cVar.getMessagesStorage().Z1(w11Var.a, a77Var.k);
        y8cVar.L.remove(w11Var);
        jp2Var.a("und");
    }

    private final void c() {
        y8c y8cVar = (y8c) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        String str = (String) this.d;
        w8c w8cVar = (w8c) this.e;
        storyItem.detectedLng = str;
        y8cVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        y8cVar.J.remove(w8cVar);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).n0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        nbc nbcVar = (nbc) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            nbcVar.k0(new sac(nbcVar, str, (byte) 3));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            nbcVar.C0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            nbcVar.K0(xd6.M0(2131743578, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            nbcVar.K0(xd6.M0(2131743578, null), xd6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? xd6.G(intValue, "Seconds", new Object[0]) : xd6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void f() {
        tcc tccVar = (tcc) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = tccVar.a;
        ef7.s1(i).j4(arrayList, true);
        ArrayList arrayList3 = tccVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            scc sccVar = (scc) arrayList3.get(i2);
            if (sccVar == null || sccVar.a() <= 0 || hashSet.contains(Long.valueOf(sccVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        tccVar.c = true;
        tccVar.d = false;
        if (isEmpty != isEmpty2) {
            lq7.f(i).k(lq7.e3, new Object[0]);
        }
        tccVar.e();
        if (tccVar.e) {
            tccVar.e = false;
            tccVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        hr2 hr2Var = (hr2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        bi7 bi7Var = (bi7) hr2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) hr2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            bi7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            bi7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = bi7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            bi7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = bi7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), bi7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            tn2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            bi7.f(b);
            tn2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            tn2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void h() {
        e Q;
        ifc ifcVar = (ifc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = ifcVar.a;
        ArrayList arrayList = (ArrayList) ifcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                ef7.s1(i).j4(tL_contacts_resolvedPeer.users, false);
                ef7.s1(i).c4(tL_contacts_resolvedPeer.chats, false);
                uh7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long B1 = a77.B1(tL_contacts_resolvedPeer.peer);
                ifcVar.b.put(str, new hfc(B1));
                while (i2 < arrayList.size()) {
                    ((ngc) arrayList.get(i2)).a(Long.valueOf(B1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((ngc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((ngc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            irb.y(null, 2131750639, e31.b0(Q), null);
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (jw5) this.e);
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
        mq6 mq6Var;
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
                sya syaVar = (sya) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error != null || !(tLObject instanceof TLRPC.Updates)) {
                    syaVar.j().g0(tL_error, false);
                    return;
                }
                syaVar.m2 = true;
                syaVar.q3 = null;
                syaVar.d1(inputSavedStarGift, (TLRPC.Updates) tLObject, new dva(syaVar, (byte) 13));
                Utilities.d.c(new yaa((Object) syaVar, (Object) tLObject, (byte) 20));
                return;
            case 1:
                rxa rxaVar = (rxa) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                in inVar = rxaVar.I;
                rxaVar.i0 = false;
                if (starGift != null) {
                    hl.d3(runnable);
                    return;
                }
                s59 s59Var = rxaVar.m0;
                if (s59Var != null) {
                    s59Var.d();
                    hl.e3(new jwa((byte) 1), 750L);
                }
                rxaVar.R.animate().alpha(0.0f).start();
                rxaVar.T.animate().alpha(1.0f).start();
                rxaVar.H.animate().alpha(1.0f).start();
                rxaVar.S.animate().alpha(0.0f).start();
                rxaVar.Q.animate().alpha(1.0f).start();
                rxaVar.N.setText(hl.T2(xd6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                inVar.setText(xd6.M0(2131749733, null));
                inVar.setTranslationY(hl.M(6.0f));
                rxaVar.J.setAlpha(0.0f);
                if (rxaVar.P != null) {
                    int i4 = 0;
                    while (true) {
                        kz4[] kz4VarArr = rxaVar.P;
                        if (i4 < kz4VarArr.length) {
                            hl.C2(kz4VarArr[i4]);
                            i4++;
                        } else {
                            rxaVar.P = null;
                        }
                    }
                }
                rxaVar.P = new kz4[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift2 = (TL_stars.StarGift) arrayList3.get(i5);
                    kz4 kz4Var = new kz4(rxaVar.a0, rxaVar.a, rxaVar.getContext());
                    kz4Var.h(starGift2, false, false, false, false, true);
                    kz4Var.y.setVisibility(8);
                    kz4Var.setRibbonColor(-3065286);
                    de0 de0Var = kz4Var.E;
                    FrameLayout.LayoutParams e = rwe.e(42, 42, 17);
                    kz4Var.F = e;
                    de0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z2 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = rxaVar.O;
                    rxaVar.P[i5] = kz4Var;
                    linearLayout.addView(kz4Var, rwe.q(74, 74, 0.0f, 51, 0, 0, z2 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 2:
                b5b b5bVar = (b5b) this.b;
                qk1 qk1Var = (qk1) this.c;
                String str = (String) this.d;
                p5b p5bVar = (p5b) this.e;
                q5b q5bVar = b5bVar.x;
                if (qk1Var != null) {
                    q5bVar.V.l(str, qk1Var);
                    if (!p5bVar.b && (i = p5bVar.a) >= 0) {
                        View m = q5bVar.U.m(i);
                        if (m instanceof b5b) {
                            b5bVar.r.e = qk1Var;
                            b5b b5bVar2 = (b5b) m;
                            b5bVar2.b.u0.d(false, false);
                            b5bVar2.g(false);
                        }
                    }
                }
                q5bVar.b0();
                return;
            case 3:
                c5b c5bVar = (c5b) this.b;
                qk1 qk1Var2 = (qk1) this.c;
                String str2 = (String) this.d;
                fgc fgcVar = (fgc) this.e;
                c5bVar.k = false;
                c5bVar.d = qk1Var2;
                c5bVar.g = str2;
                a5b a5bVar = (a5b) fgcVar.run();
                if (a5bVar != null) {
                    a5bVar.e(c5bVar, true);
                    return;
                }
                return;
            case 4:
                g7b g7bVar = (g7b) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                e7b e7bVar = (e7b) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!(tLObject2 instanceof TLRPC.TL_messageMediaDocument)) {
                    g7bVar.i();
                    g7bVar.n(tL_error2);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject2;
                    e7bVar.e = qu6.c0(tL_messageMediaDocument.document, e7bVar.c);
                    e7bVar.f = tL_messageMediaDocument;
                    g7bVar.b();
                    return;
                }
            case 5:
                g7b g7bVar2 = (g7b) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ld8 ld8Var = (ld8) this.d;
                d7b d7bVar = (d7b) this.e;
                g7bVar2.H = true;
                g7bVar2.I = (d7b[]) arrayList4.toArray(new d7b[0]);
                ld8Var.a(d7bVar);
                return;
            case 6:
                me8 me8Var = (me8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.e;
                me8Var.Z1 = 0;
                if (tL_error3 != null || !(tLObject3 instanceof Vector)) {
                    jj.c0(me8Var.a, tL_error3, me8Var.F1, tL_messages_getAttachedStickers, new Object[0]);
                    me8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject3;
                if (vector.objects.isEmpty()) {
                    me8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    me8Var.P1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    me8Var.M0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                me8Var.Q1 = arrayList5;
                arrayList5.addAll(vector.objects);
                me8Var.m1.setLayoutParams(rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                me8Var.q1.setVisibility(8);
                me8Var.D1[0].setVisibility(8);
                me8Var.n1.f();
                return;
            case 7:
                p8b p8bVar = (p8b) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                qu6 qu6Var = (qu6) this.e;
                p8bVar.Z1 = 0;
                if (tL_error4 != null) {
                    p8bVar.dismiss();
                    e eVar = p8bVar.F1;
                    if (eVar != null) {
                        irb.y(null, 2131754378, e31.b0(eVar), null);
                        return;
                    }
                    return;
                }
                tf8 tf8Var = new tf8(p8bVar, b2);
                tf8Var.addTarget(p8bVar.b);
                TransitionManager.beginDelayedTransition(p8bVar.c, tf8Var);
                p8bVar.r1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                p8bVar.M1 = tL_messages_stickerSet;
                qu6Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = p8bVar.M1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    p8bVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = p8bVar.M1;
                p8bVar.b2 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                p8bVar.E0();
                qu6Var.s1(p8bVar.M1);
                p8bVar.W0();
                p8bVar.U0();
                p8bVar.T0();
                p8bVar.n1.f();
                return;
            case 8:
                o9b o9bVar = (o9b) this.b;
                TLObject tLObject5 = (TLObject) this.d;
                ngc ngcVar = (ngc) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                o9bVar.i = false;
                if (tLObject5 instanceof TL_stories.TL_storyAlbum) {
                    t9b a = t9b.a((TL_stories.TL_storyAlbum) tLObject5);
                    o9bVar.h.add(a);
                    o9bVar.f(true);
                    ngcVar.a(a);
                    return;
                }
                if (tL_error5 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    e31.b0(S).g0(tL_error5, false);
                }
                lq7 f2 = lq7.f(o9bVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(o9bVar.b);
                objArr[1] = o9bVar;
                f2.k(lq7.k3, objArr);
                return;
            case 9:
                int i7 = 2;
                int i8 = 5;
                int i9 = 4;
                s9b s9bVar = (s9b) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                uh7 uh7Var = (uh7) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i10 = s9bVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = s9bVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j6 = s9bVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(z9b.k0(arrayList6));
                jl9.r("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = uh7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i10).stepThis().dispose();
                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i11 = 0;
                        while (i11 < arrayList6.size()) {
                            TL_stories.StoryItem storyItem = ((a77) arrayList6.get(i11)).l;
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
                                executeFast.bindInteger(i8, s9bVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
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
                            uh7Var.p(th, b);
                            hl.d3(new p9b(s9bVar, b));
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
                hl.d3(new p9b(s9bVar, b));
                return;
            case 10:
                zbb zbbVar = (zbb) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                ngc ngcVar2 = (ngc) this.e;
                zbbVar.getClass();
                nic nicVar = new nic();
                nicVar.J = true;
                nicVar.Z = zbbVar.c1;
                nicVar.h = zbbVar.k0;
                nicVar.i = zbbVar.l0;
                nicVar.k = zbbVar.i0;
                nicVar.l = zbbVar.j0;
                File file = zbbVar.P0;
                nicVar.B = file == null ? null : file.getPath();
                File file2 = zbbVar.W0;
                nicVar.D = file2 == null ? null : file2.getPath();
                File file3 = zbbVar.X0;
                nicVar.E = file3 == null ? null : file3.getPath();
                File file4 = zbbVar.Y0;
                nicVar.F = file4 == null ? null : file4.getPath();
                int s = MediaController.s(nicVar.k, nicVar.l, nicVar.m, true);
                float f3 = 8.0f;
                if (!zbbVar.K || str3 == null || zbbVar.v()) {
                    File file5 = zbbVar.Z0;
                    if (file5 != null) {
                        nicVar.o = file5.getAbsolutePath();
                    } else {
                        nicVar.o = str3;
                    }
                    nicVar.I = true;
                    nicVar.L = zbbVar.S;
                    if (zbbVar.v()) {
                        int i12 = 0;
                        boolean z3 = false;
                        while (i12 < zbbVar.T.size()) {
                            zbb zbbVar2 = (zbb) zbbVar.T.get(i12);
                            if (zbbVar2.K) {
                                zbbVar2.k0 = Math.max(zbbVar2.k0, iArr[i12][1]);
                                zbbVar2.l0 = Math.max(zbbVar2.l0, iArr[i12][2]);
                                zbbVar2.h0 = Math.max(zbbVar2.h0, iArr[i12][4]);
                                z3 = true;
                            }
                            i12++;
                            z3 = z3;
                        }
                        ArrayList a2 = mic.a(zbbVar);
                        nicVar.M = a2;
                        if (z3) {
                            int size = a2.size();
                            int i13 = 0;
                            mic micVar = null;
                            long j7 = 0;
                            while (i13 < size) {
                                Object obj = a2.get(i13);
                                i13++;
                                mic micVar2 = (mic) obj;
                                float f4 = f3;
                                if (micVar2.b) {
                                    long j8 = micVar2.o;
                                    if (j8 > j7) {
                                        micVar = micVar2;
                                        j7 = j8;
                                    }
                                }
                                f3 = f4;
                            }
                            f = f3;
                            if (micVar != null) {
                                float f5 = micVar.o;
                                float f6 = micVar.k;
                                float f7 = micVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                zbbVar.h0 = j9;
                                nicVar.v = j9;
                                nicVar.r = j9;
                                j = -(micVar.f + ((long) (f7 * f5)));
                                micVar.f = j;
                                ArrayList arrayList8 = nicVar.M;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj2 = arrayList8.get(i14);
                                    i14++;
                                    mic micVar3 = (mic) obj2;
                                    if (micVar3.b && micVar3 != micVar) {
                                        micVar3.f += j;
                                    }
                                }
                                nicVar.a = -1L;
                                nicVar.b = -1L;
                                nicVar.t = true;
                                nicVar.j = -1;
                                nicVar.u = 1.0f;
                                nicVar.m = -1;
                                nicVar.n = 30;
                                nicVar.q = (long) (((zbbVar.h0 / 1000.0f) * s) / f);
                                nicVar.A = null;
                            }
                        } else {
                            long j10 = zbbVar.S0;
                            zbbVar.h0 = j10;
                            nicVar.v = j10;
                            nicVar.r = j10;
                            f = 8.0f;
                        }
                    } else {
                        f = 8.0f;
                        if (zbbVar.o0 != null) {
                            long j11 = (long) ((zbbVar.t0 - zbbVar.s0) * zbbVar.q0);
                            zbbVar.h0 = j11;
                            nicVar.v = j11;
                            nicVar.r = j11;
                        } else if (zbbVar.y != null) {
                            long j12 = (long) ((zbbVar.F - zbbVar.E) * zbbVar.C);
                            zbbVar.h0 = j12;
                            nicVar.v = j12;
                            nicVar.r = j12;
                        } else {
                            long j13 = zbbVar.S0;
                            zbbVar.h0 = j13;
                            nicVar.v = j13;
                            nicVar.r = j13;
                        }
                    }
                    j = 0;
                    nicVar.a = -1L;
                    nicVar.b = -1L;
                    nicVar.t = true;
                    nicVar.j = -1;
                    nicVar.u = 1.0f;
                    nicVar.m = -1;
                    nicVar.n = 30;
                    nicVar.q = (long) (((zbbVar.h0 / 1000.0f) * s) / f);
                    nicVar.A = null;
                } else {
                    nicVar.o = str3;
                    nicVar.I = false;
                    nicVar.n = Math.min(59, iArr[0][7]);
                    int C = MediaController.C(str3);
                    if (C == -1) {
                        C = iArr[0][3];
                    }
                    nicVar.j = C;
                    if (C >= 1000000 || (arrayList2 = zbbVar.T0) == null || arrayList2.isEmpty()) {
                        int i15 = nicVar.j;
                        if (i15 < 500000) {
                            nicVar.m = 2500000;
                            nicVar.j = -1;
                        } else {
                            nicVar.m = Utilities.j(i15, 3000000, 500000);
                        }
                    } else {
                        nicVar.m = 2000000;
                        nicVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(nicVar.j);
                    sb2.append(" => ");
                    b00.q(nicVar.m, sb2);
                    int i16 = iArr[0][4];
                    long j14 = i16;
                    zbbVar.h0 = j14;
                    nicVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (zbbVar.Z * f8)) * 1000;
                    nicVar.a = j15;
                    long j16 = ((long) (zbbVar.a0 * f8)) * 1000;
                    nicVar.b = j16;
                    nicVar.r = j16 - j15;
                    nicVar.u = zbbVar.P;
                    nicVar.t = zbbVar.Y;
                    nicVar.q = (long) uv6.d(i16 / 1000.0f, s, 8.0f, r2[5]);
                    nicVar.q = Math.max(zbbVar.L.length(), nicVar.q);
                    nicVar.A = zbbVar.a1;
                    File file6 = zbbVar.Q0;
                    nicVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                nicVar.R = zbbVar.a;
                nicVar.T = zbbVar.z0;
                nicVar.S = zbbVar.y0;
                nicVar.c = -1L;
                mq6 mq6Var2 = zbbVar.m0;
                if (mq6Var2 != null) {
                    mq6Var = mq6Var2.clone();
                    nicVar.H = mq6Var;
                } else {
                    mq6Var = new mq6();
                    nicVar.H = mq6Var;
                }
                mq6Var.B = new Matrix();
                nicVar.H.B.set(zbbVar.n0);
                nicVar.G = zbbVar.T0;
                nicVar.P = Integer.valueOf(zbbVar.A0);
                nicVar.Q = Integer.valueOf(zbbVar.B0);
                nicVar.U = true;
                nicVar.K = zbbVar.d1;
                nicVar.a0.clear();
                if (zbbVar.v() && !zbbVar.Y) {
                    ArrayList arrayList9 = nicVar.M;
                    int size3 = arrayList9.size();
                    int i17 = 0;
                    while (i17 < size3) {
                        Object obj3 = arrayList9.get(i17);
                        i17++;
                        mic micVar4 = (mic) obj3;
                        if (micVar4.b && micVar4.e > 0.0f && !micVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(micVar4.d);
                            mixedSoundInfo.volume = micVar4.e;
                            float f9 = micVar4.j;
                            float f10 = micVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = micVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((micVar4.k - f9) * f10)) * 1000;
                            nicVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = zbbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = zbbVar.u0;
                    float f11 = zbbVar.s0;
                    float f12 = zbbVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (zbbVar.K) {
                        long j18 = ((long) (zbbVar.r0 - (zbbVar.Z * zbbVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((zbbVar.t0 - f11) * f12)) * 1000;
                    nicVar.a0.add(mixedSoundInfo2);
                }
                String str4 = zbbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = zbbVar.G;
                    float f13 = zbbVar.E;
                    float f14 = zbbVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (zbbVar.K) {
                        long j21 = ((long) (zbbVar.D - (zbbVar.Z * zbbVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((zbbVar.F - f13) * f14)) * 1000;
                    nicVar.a0.add(mixedSoundInfo3);
                }
                ngcVar2.a(nicVar);
                return;
            case 11:
                lob lobVar = (lob) this.b;
                id idVar = (id) this.e;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                try {
                    idVar.dismiss();
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    ef7.s1(lobVar.d).J3(0);
                    return;
                }
                if (tL_error6 == null || tL_error6.code != -1000) {
                    String M0 = xd6.M0(2131751062, null);
                    if (tL_error6 != null) {
                        StringBuilder l = b00.l(M0, "\n");
                        l.append(tL_error6.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lobVar.getContext());
                    String M02 = xd6.M0(R.string.AppName, null);
                    id idVar2 = alertDialog$Builder.a;
                    idVar2.S = M02;
                    idVar2.U = M0;
                    b00.u(null, 2131747550, alertDialog$Builder, null);
                    return;
                }
                return;
            case 12:
                TLObject tLObject7 = (TLObject) this.d;
                vrb vrbVar = (vrb) this.b;
                wrb wrbVar = (wrb) this.c;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                xrb.A--;
                if (tLObject7 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject7;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (vrbVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (vrbVar != null) {
                                vrbVar.r = tL_theme2;
                            } else {
                                wrbVar.G = tL_theme2;
                                wrbVar.H = false;
                                wrbVar.h0 = null;
                                wrbVar.i0 = null;
                                lq7.f(wrbVar.F).a(wrbVar, lq7.Y1);
                                lq7.f(wrbVar.F).a(wrbVar, lq7.Z1);
                                zc4 H = zc4.H(wrbVar.F);
                                TLRPC.TL_theme tL_theme3 = wrbVar.G;
                                H.Y(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (wrb.a(vrbVar, themeSettings)) {
                            z = false;
                        } else {
                            wrb.g(vrbVar, themeSettings);
                            wrb wrbVar2 = xrb.I;
                            if (wrbVar2 == wrbVar && wrbVar2.Z == vrbVar.a) {
                                xrb.r1(false, false);
                                xrb.J(a.b, false);
                                wrb wrbVar3 = xrb.I;
                                xrb.I1(wrbVar3, xrb.J == wrbVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        vrbVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r13 = z;
                    }
                    if (xrb.A != 0) {
                        xrb.B = (int) (System.currentTimeMillis() / 1000);
                        xrb.w1(r13, false);
                        return;
                    }
                    return;
                }
                r13 = false;
                if (xrb.A != 0) {
                }
                break;
            case 13:
                ((j61) this.b).a(xrb.R0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 14:
                q1c q1cVar = (q1c) this.b;
                TLObject tLObject8 = (TLObject) this.d;
                String str5 = (String) this.c;
                id idVar3 = (id) this.e;
                u1c u1cVar = q1cVar.a;
                if (tLObject8 != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject8;
                    for (int i18 = 0; i18 < updates.updates.size(); i18++) {
                        if (updates.updates.get(i18) instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i18);
                            TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                            tL_messageActionTopicCreate.title = str5;
                            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                            tL_messageService.action = tL_messageActionTopicCreate;
                            tL_messageService.peer_id = u1cVar.getMessagesController().y1(u1cVar.a);
                            tL_messageService.dialog_id = u1cVar.a;
                            tL_messageService.id = tL_updateMessageID.id;
                            tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                            ArrayList arrayList10 = new ArrayList();
                            i3 = ((e) u1cVar).currentAccount;
                            arrayList10.add(new a77(i3, tL_messageService, false, false));
                            TLRPC.Chat M03 = u1cVar.getMessagesController().M0(Long.valueOf(-u1cVar.a));
                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                            tL_forumTopic.id = tL_updateMessageID.id;
                            long j23 = u1cVar.b;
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
                            tL_forumTopic.from_id = u1cVar.getMessagesController().y1(u1cVar.getUserConfig().n);
                            tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                            tL_forumTopic.icon_color = u1cVar.F;
                            cv1 cv1Var = u1cVar.E;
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
                                cv1Var.C7(true);
                                cv1Var.G4(true, true);
                                cv1Var.Ya();
                                u1cVar.getMessagesController().h4.q(u1cVar.a, tL_forumTopic, true);
                                u1cVar.finishFragment();
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -u1cVar.a);
                                bundle.putInt("message_id", 1);
                                bundle.putInt("unread_count", 0);
                                bundle.putBoolean("historyPreloaded", false);
                                cv1 cv1Var2 = new cv1(bundle);
                                cv1Var2.Nb(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                cv1Var2.c = true;
                                u1cVar.getMessagesController().h4.q(u1cVar.a, tL_forumTopic, true);
                                u1cVar.presentFragment(cv1Var2);
                            }
                        }
                    }
                }
                idVar3.dismiss();
                return;
            case 15:
                j5c j5cVar = (j5c) this.b;
                jw5 jw5Var = (jw5) this.c;
                ef7 ef7Var = (ef7) this.d;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) this.e;
                jw5Var.v();
                ef7Var.h4.t(-j5cVar.f, tL_forumTopic2.id, !tL_forumTopic2.pinned, j5cVar.s);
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

    public /* synthetic */ cwa(ifc ifcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = ifcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ cwa(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public /* synthetic */ cwa(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ cwa(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ cwa(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public /* synthetic */ cwa(TLObject tLObject, vrb vrbVar, wrb wrbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = vrbVar;
        this.c = wrbVar;
        this.e = tL_theme;
    }
}
