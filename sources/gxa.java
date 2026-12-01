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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gxa(rpb rpbVar, hd hdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = rpbVar;
        this.e = hdVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        u8c u8cVar = (u8c) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        e8c e8cVar = u8cVar.u1;
        t8c t8cVar = u8cVar.D1;
        u8cVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            u8cVar.O0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                u8cVar.K1 = false;
                TLRPC.TL_textWithEntities G0 = u8c.G0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(G0.text);
                a87.b(valueOf, G0.entities, false, true, false, false, 0);
                u8cVar.v1.setText(u8cVar.H0(valueOf));
                t8cVar.D(e8cVar);
                return;
            }
        }
        if (u8cVar.K1) {
            u8cVar.dismiss();
            nr7.e().k(nr7.S4, 1, ve6.M0(2131743593, null));
            return;
        }
        nsb.y(null, 2131743593, new p31((FrameLayout) u8cVar.b, u8cVar.H0), null);
        p8c p8cVar = u8cVar.s1.e;
        String str = u8cVar.r1;
        u8cVar.q1 = str;
        p8cVar.setText(u8c.E0(str, null, null));
        t8cVar.D(e8cVar);
    }

    private final void b() {
        dac dacVar = (dac) this.b;
        a87 a87Var = (a87) this.c;
        h21 h21Var = (h21) this.d;
        cq2 cq2Var = (cq2) this.e;
        a87Var.k.originalLanguage = "und";
        dacVar.getMessagesStorage().Z1(h21Var.a, a87Var.k);
        dacVar.L.remove(h21Var);
        cq2Var.a("und");
    }

    private final void c() {
        dac dacVar = (dac) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        String str = (String) this.d;
        bac bacVar = (bac) this.e;
        storyItem.detectedLng = str;
        dacVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        dacVar.J.remove(bacVar);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).n0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        scc sccVar = (scc) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            sccVar.k0(new xbc(sccVar, str, (byte) 3));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            sccVar.C0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            sccVar.K0(ve6.M0(2131743578, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            sccVar.K0(ve6.M0(2131743578, null), ve6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ve6.G(intValue, "Seconds", new Object[0]) : ve6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void f() {
        ydc ydcVar = (ydc) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = ydcVar.a;
        fg7.s1(i).j4(arrayList, true);
        ArrayList arrayList3 = ydcVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            xdc xdcVar = (xdc) arrayList3.get(i2);
            if (xdcVar == null || xdcVar.a() <= 0 || hashSet.contains(Long.valueOf(xdcVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        ydcVar.c = true;
        ydcVar.d = false;
        if (isEmpty != isEmpty2) {
            nr7.f(i).k(nr7.e3, new Object[0]);
        }
        ydcVar.e();
        if (ydcVar.e) {
            ydcVar.e = false;
            ydcVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        as2 as2Var = (as2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        cj7 cj7Var = (cj7) as2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) as2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            cj7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            cj7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = cj7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            cj7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = cj7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), cj7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            lo2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            cj7.f(b);
            lo2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            lo2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void h() {
        e Q;
        ngc ngcVar = (ngc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = ngcVar.a;
        ArrayList arrayList = (ArrayList) ngcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                fg7.s1(i).j4(tL_contacts_resolvedPeer.users, false);
                fg7.s1(i).c4(tL_contacts_resolvedPeer.chats, false);
                vi7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long B1 = a87.B1(tL_contacts_resolvedPeer.peer);
                ngcVar.b.put(str, new mgc(B1));
                while (i2 < arrayList.size()) {
                    ((shc) arrayList.get(i2)).a(Long.valueOf(B1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((shc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((shc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            nsb.y(null, 2131750639, p31.b0(Q), null);
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (ix5) this.e);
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
        kr6 kr6Var;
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
                wza wzaVar = (wza) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error != null || !(tLObject instanceof TLRPC.Updates)) {
                    wzaVar.j().g0(tL_error, false);
                    return;
                }
                wzaVar.i2 = true;
                wzaVar.m3 = null;
                wzaVar.X0(inputSavedStarGift, (TLRPC.Updates) tLObject, new hwa(wzaVar, (byte) 13));
                Utilities.d.c(new bca((Object) wzaVar, (Object) tLObject, (byte) 20));
                return;
            case 1:
                vya vyaVar = (vya) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                hn hnVar = vyaVar.I;
                vyaVar.i0 = false;
                if (starGift != null) {
                    gl.d3(runnable);
                    return;
                }
                u69 u69Var = vyaVar.m0;
                if (u69Var != null) {
                    u69Var.d();
                    gl.e3(new nxa((byte) 1), 750L);
                }
                vyaVar.R.animate().alpha(0.0f).start();
                vyaVar.T.animate().alpha(1.0f).start();
                vyaVar.H.animate().alpha(1.0f).start();
                vyaVar.S.animate().alpha(0.0f).start();
                vyaVar.Q.animate().alpha(1.0f).start();
                vyaVar.N.setText(gl.T2(ve6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                hnVar.setText(ve6.M0(2131749733, null));
                hnVar.setTranslationY(gl.M(6.0f));
                vyaVar.J.setAlpha(0.0f);
                if (vyaVar.P != null) {
                    int i4 = 0;
                    while (true) {
                        h05[] h05VarArr = vyaVar.P;
                        if (i4 < h05VarArr.length) {
                            gl.C2(h05VarArr[i4]);
                            i4++;
                        } else {
                            vyaVar.P = null;
                        }
                    }
                }
                vyaVar.P = new h05[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift2 = (TL_stars.StarGift) arrayList3.get(i5);
                    h05 h05Var = new h05(vyaVar.a0, vyaVar.a, vyaVar.getContext());
                    h05Var.h(starGift2, false, false, false, false, true);
                    h05Var.y.setVisibility(8);
                    h05Var.setRibbonColor(-3065286);
                    ne0 ne0Var = h05Var.E;
                    FrameLayout.LayoutParams e = uxe.e(42, 42, 17);
                    h05Var.F = e;
                    ne0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z2 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = vyaVar.O;
                    vyaVar.P[i5] = h05Var;
                    linearLayout.addView(h05Var, uxe.q(74, 74, 0.0f, 51, 0, 0, z2 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 2:
                g6b g6bVar = (g6b) this.b;
                cl1 cl1Var = (cl1) this.c;
                String str = (String) this.d;
                u6b u6bVar = (u6b) this.e;
                v6b v6bVar = g6bVar.x;
                if (cl1Var != null) {
                    v6bVar.V.o(str, cl1Var);
                    if (!u6bVar.b && (i = u6bVar.a) >= 0) {
                        View m = v6bVar.U.m(i);
                        if (m instanceof g6b) {
                            g6bVar.r.e = cl1Var;
                            g6b g6bVar2 = (g6b) m;
                            g6bVar2.b.u0.d(false, false);
                            g6bVar2.g(false);
                        }
                    }
                }
                v6bVar.b0();
                return;
            case 3:
                h6b h6bVar = (h6b) this.b;
                cl1 cl1Var2 = (cl1) this.c;
                String str2 = (String) this.d;
                khc khcVar = (khc) this.e;
                h6bVar.k = false;
                h6bVar.d = cl1Var2;
                h6bVar.g = str2;
                f6b f6bVar = (f6b) khcVar.run();
                if (f6bVar != null) {
                    f6bVar.e(h6bVar, true);
                    return;
                }
                return;
            case 4:
                l8b l8bVar = (l8b) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                j8b j8bVar = (j8b) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!(tLObject2 instanceof TLRPC.TL_messageMediaDocument)) {
                    l8bVar.i();
                    l8bVar.n(tL_error2);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject2;
                    j8bVar.e = ov6.c0(tL_messageMediaDocument.document, j8bVar.c);
                    j8bVar.f = tL_messageMediaDocument;
                    l8bVar.b();
                    return;
                }
            case 5:
                l8b l8bVar2 = (l8b) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                oe8 oe8Var = (oe8) this.d;
                i8b i8bVar = (i8b) this.e;
                l8bVar2.H = true;
                l8bVar2.I = (i8b[]) arrayList4.toArray(new i8b[0]);
                oe8Var.a(i8bVar);
                return;
            case 6:
                qf8 qf8Var = (qf8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.e;
                qf8Var.V1 = 0;
                if (tL_error3 != null || !(tLObject3 instanceof Vector)) {
                    ij.c0(qf8Var.a, tL_error3, qf8Var.B1, tL_messages_getAttachedStickers, new Object[0]);
                    qf8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject3;
                if (vector.objects.isEmpty()) {
                    qf8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    qf8Var.L1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    qf8Var.G0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                qf8Var.M1 = arrayList5;
                arrayList5.addAll(vector.objects);
                qf8Var.i1.setLayoutParams(uxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                qf8Var.m1.setVisibility(8);
                qf8Var.z1[0].setVisibility(8);
                qf8Var.j1.f();
                return;
            case 7:
                t9b t9bVar = (t9b) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                ov6 ov6Var = (ov6) this.e;
                t9bVar.V1 = 0;
                if (tL_error4 != null) {
                    t9bVar.dismiss();
                    e eVar = t9bVar.B1;
                    if (eVar != null) {
                        nsb.y(null, 2131754378, p31.b0(eVar), null);
                        return;
                    }
                    return;
                }
                xg8 xg8Var = new xg8(t9bVar, b2);
                xg8Var.addTarget(t9bVar.b);
                TransitionManager.beginDelayedTransition(t9bVar.c, xg8Var);
                t9bVar.n1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                t9bVar.I1 = tL_messages_stickerSet;
                ov6Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = t9bVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    t9bVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = t9bVar.I1;
                t9bVar.X1 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                t9bVar.y0();
                ov6Var.s1(t9bVar.I1);
                t9bVar.Q0();
                t9bVar.O0();
                t9bVar.N0();
                t9bVar.j1.f();
                return;
            case 8:
                sab sabVar = (sab) this.b;
                TLObject tLObject5 = (TLObject) this.d;
                shc shcVar = (shc) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                sabVar.i = false;
                if (tLObject5 instanceof TL_stories.TL_storyAlbum) {
                    xab a = xab.a((TL_stories.TL_storyAlbum) tLObject5);
                    sabVar.h.add(a);
                    sabVar.f(true);
                    shcVar.a(a);
                    return;
                }
                if (tL_error5 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    p31.b0(S).g0(tL_error5, false);
                }
                nr7 f2 = nr7.f(sabVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(sabVar.b);
                objArr[1] = sabVar;
                f2.k(nr7.k3, objArr);
                return;
            case 9:
                int i7 = 2;
                int i8 = 5;
                int i9 = 4;
                wab wabVar = (wab) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                vi7 vi7Var = (vi7) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i10 = wabVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = wabVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j6 = wabVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(dbb.k0(arrayList6));
                mm9.r("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = vi7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i10).stepThis().dispose();
                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i11 = 0;
                        while (i11 < arrayList6.size()) {
                            TL_stories.StoryItem storyItem = ((a87) arrayList6.get(i11)).l;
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
                                executeFast.bindInteger(i8, wabVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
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
                            vi7Var.p(th, b);
                            gl.d3(new tab(wabVar, b));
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
                gl.d3(new tab(wabVar, b));
                return;
            case 10:
                cdb cdbVar = (cdb) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                shc shcVar2 = (shc) this.e;
                cdbVar.getClass();
                sjc sjcVar = new sjc();
                sjcVar.J = true;
                sjcVar.Z = cdbVar.c1;
                sjcVar.h = cdbVar.k0;
                sjcVar.i = cdbVar.l0;
                sjcVar.k = cdbVar.i0;
                sjcVar.l = cdbVar.j0;
                File file = cdbVar.P0;
                sjcVar.B = file == null ? null : file.getPath();
                File file2 = cdbVar.W0;
                sjcVar.D = file2 == null ? null : file2.getPath();
                File file3 = cdbVar.X0;
                sjcVar.E = file3 == null ? null : file3.getPath();
                File file4 = cdbVar.Y0;
                sjcVar.F = file4 == null ? null : file4.getPath();
                int s = MediaController.s(sjcVar.k, sjcVar.l, sjcVar.m, true);
                float f3 = 8.0f;
                if (!cdbVar.K || str3 == null || cdbVar.v()) {
                    File file5 = cdbVar.Z0;
                    if (file5 != null) {
                        sjcVar.o = file5.getAbsolutePath();
                    } else {
                        sjcVar.o = str3;
                    }
                    sjcVar.I = true;
                    sjcVar.L = cdbVar.S;
                    if (cdbVar.v()) {
                        int i12 = 0;
                        boolean z3 = false;
                        while (i12 < cdbVar.T.size()) {
                            cdb cdbVar2 = (cdb) cdbVar.T.get(i12);
                            if (cdbVar2.K) {
                                cdbVar2.k0 = Math.max(cdbVar2.k0, iArr[i12][1]);
                                cdbVar2.l0 = Math.max(cdbVar2.l0, iArr[i12][2]);
                                cdbVar2.h0 = Math.max(cdbVar2.h0, iArr[i12][4]);
                                z3 = true;
                            }
                            i12++;
                            z3 = z3;
                        }
                        ArrayList a2 = rjc.a(cdbVar);
                        sjcVar.M = a2;
                        if (z3) {
                            int size = a2.size();
                            int i13 = 0;
                            rjc rjcVar = null;
                            long j7 = 0;
                            while (i13 < size) {
                                Object obj = a2.get(i13);
                                i13++;
                                rjc rjcVar2 = (rjc) obj;
                                float f4 = f3;
                                if (rjcVar2.b) {
                                    long j8 = rjcVar2.o;
                                    if (j8 > j7) {
                                        rjcVar = rjcVar2;
                                        j7 = j8;
                                    }
                                }
                                f3 = f4;
                            }
                            f = f3;
                            if (rjcVar != null) {
                                float f5 = rjcVar.o;
                                float f6 = rjcVar.k;
                                float f7 = rjcVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                cdbVar.h0 = j9;
                                sjcVar.v = j9;
                                sjcVar.r = j9;
                                j = -(rjcVar.f + ((long) (f7 * f5)));
                                rjcVar.f = j;
                                ArrayList arrayList8 = sjcVar.M;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj2 = arrayList8.get(i14);
                                    i14++;
                                    rjc rjcVar3 = (rjc) obj2;
                                    if (rjcVar3.b && rjcVar3 != rjcVar) {
                                        rjcVar3.f += j;
                                    }
                                }
                                sjcVar.a = -1L;
                                sjcVar.b = -1L;
                                sjcVar.t = true;
                                sjcVar.j = -1;
                                sjcVar.u = 1.0f;
                                sjcVar.m = -1;
                                sjcVar.n = 30;
                                sjcVar.q = (long) (((cdbVar.h0 / 1000.0f) * s) / f);
                                sjcVar.A = null;
                            }
                        } else {
                            long j10 = cdbVar.S0;
                            cdbVar.h0 = j10;
                            sjcVar.v = j10;
                            sjcVar.r = j10;
                            f = 8.0f;
                        }
                    } else {
                        f = 8.0f;
                        if (cdbVar.o0 != null) {
                            long j11 = (long) ((cdbVar.t0 - cdbVar.s0) * cdbVar.q0);
                            cdbVar.h0 = j11;
                            sjcVar.v = j11;
                            sjcVar.r = j11;
                        } else if (cdbVar.y != null) {
                            long j12 = (long) ((cdbVar.F - cdbVar.E) * cdbVar.C);
                            cdbVar.h0 = j12;
                            sjcVar.v = j12;
                            sjcVar.r = j12;
                        } else {
                            long j13 = cdbVar.S0;
                            cdbVar.h0 = j13;
                            sjcVar.v = j13;
                            sjcVar.r = j13;
                        }
                    }
                    j = 0;
                    sjcVar.a = -1L;
                    sjcVar.b = -1L;
                    sjcVar.t = true;
                    sjcVar.j = -1;
                    sjcVar.u = 1.0f;
                    sjcVar.m = -1;
                    sjcVar.n = 30;
                    sjcVar.q = (long) (((cdbVar.h0 / 1000.0f) * s) / f);
                    sjcVar.A = null;
                } else {
                    sjcVar.o = str3;
                    sjcVar.I = false;
                    sjcVar.n = Math.min(59, iArr[0][7]);
                    int C = MediaController.C(str3);
                    if (C == -1) {
                        C = iArr[0][3];
                    }
                    sjcVar.j = C;
                    if (C >= 1000000 || (arrayList2 = cdbVar.T0) == null || arrayList2.isEmpty()) {
                        int i15 = sjcVar.j;
                        if (i15 < 500000) {
                            sjcVar.m = 2500000;
                            sjcVar.j = -1;
                        } else {
                            sjcVar.m = Utilities.j(i15, 3000000, 500000);
                        }
                    } else {
                        sjcVar.m = 2000000;
                        sjcVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(sjcVar.j);
                    sb2.append(" => ");
                    m00.q(sjcVar.m, sb2);
                    int i16 = iArr[0][4];
                    long j14 = i16;
                    cdbVar.h0 = j14;
                    sjcVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (cdbVar.Z * f8)) * 1000;
                    sjcVar.a = j15;
                    long j16 = ((long) (cdbVar.a0 * f8)) * 1000;
                    sjcVar.b = j16;
                    sjcVar.r = j16 - j15;
                    sjcVar.u = cdbVar.P;
                    sjcVar.t = cdbVar.Y;
                    sjcVar.q = (long) sw6.d(i16 / 1000.0f, s, 8.0f, r2[5]);
                    sjcVar.q = Math.max(cdbVar.L.length(), sjcVar.q);
                    sjcVar.A = cdbVar.a1;
                    File file6 = cdbVar.Q0;
                    sjcVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                sjcVar.R = cdbVar.a;
                sjcVar.T = cdbVar.z0;
                sjcVar.S = cdbVar.y0;
                sjcVar.c = -1L;
                kr6 kr6Var2 = cdbVar.m0;
                if (kr6Var2 != null) {
                    kr6Var = kr6Var2.clone();
                    sjcVar.H = kr6Var;
                } else {
                    kr6Var = new kr6();
                    sjcVar.H = kr6Var;
                }
                kr6Var.B = new Matrix();
                sjcVar.H.B.set(cdbVar.n0);
                sjcVar.G = cdbVar.T0;
                sjcVar.P = Integer.valueOf(cdbVar.A0);
                sjcVar.Q = Integer.valueOf(cdbVar.B0);
                sjcVar.U = true;
                sjcVar.K = cdbVar.d1;
                sjcVar.a0.clear();
                if (cdbVar.v() && !cdbVar.Y) {
                    ArrayList arrayList9 = sjcVar.M;
                    int size3 = arrayList9.size();
                    int i17 = 0;
                    while (i17 < size3) {
                        Object obj3 = arrayList9.get(i17);
                        i17++;
                        rjc rjcVar4 = (rjc) obj3;
                        if (rjcVar4.b && rjcVar4.e > 0.0f && !rjcVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(rjcVar4.d);
                            mixedSoundInfo.volume = rjcVar4.e;
                            float f9 = rjcVar4.j;
                            float f10 = rjcVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = rjcVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((rjcVar4.k - f9) * f10)) * 1000;
                            sjcVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = cdbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = cdbVar.u0;
                    float f11 = cdbVar.s0;
                    float f12 = cdbVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (cdbVar.K) {
                        long j18 = ((long) (cdbVar.r0 - (cdbVar.Z * cdbVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((cdbVar.t0 - f11) * f12)) * 1000;
                    sjcVar.a0.add(mixedSoundInfo2);
                }
                String str4 = cdbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = cdbVar.G;
                    float f13 = cdbVar.E;
                    float f14 = cdbVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (cdbVar.K) {
                        long j21 = ((long) (cdbVar.D - (cdbVar.Z * cdbVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((cdbVar.F - f13) * f14)) * 1000;
                    sjcVar.a0.add(mixedSoundInfo3);
                }
                shcVar2.a(sjcVar);
                return;
            case 11:
                rpb rpbVar = (rpb) this.b;
                hd hdVar = (hd) this.e;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                try {
                    hdVar.dismiss();
                } catch (Exception e2) {
                    ae4.g(e2, true);
                }
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    fg7.s1(rpbVar.d).J3(0);
                    return;
                }
                if (tL_error6 == null || tL_error6.code != -1000) {
                    String M0 = ve6.M0(2131751062, null);
                    if (tL_error6 != null) {
                        StringBuilder l = m00.l(M0, "\n");
                        l.append(tL_error6.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rpbVar.getContext());
                    String M02 = ve6.M0(R.string.AppName, null);
                    hd hdVar2 = alertDialog$Builder.a;
                    hdVar2.S = M02;
                    hdVar2.U = M0;
                    m00.u(null, 2131747550, alertDialog$Builder, null);
                    return;
                }
                return;
            case 12:
                TLObject tLObject7 = (TLObject) this.d;
                atb atbVar = (atb) this.b;
                btb btbVar = (btb) this.c;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                ctb.A--;
                if (tLObject7 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject7;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (atbVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (atbVar != null) {
                                atbVar.r = tL_theme2;
                            } else {
                                btbVar.G = tL_theme2;
                                btbVar.H = false;
                                btbVar.h0 = null;
                                btbVar.i0 = null;
                                nr7.f(btbVar.F).a(btbVar, nr7.Y1);
                                nr7.f(btbVar.F).a(btbVar, nr7.Z1);
                                vd4 H = vd4.H(btbVar.F);
                                TLRPC.TL_theme tL_theme3 = btbVar.G;
                                H.Z(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (btb.a(atbVar, themeSettings)) {
                            z = false;
                        } else {
                            btb.g(atbVar, themeSettings);
                            btb btbVar2 = ctb.I;
                            if (btbVar2 == btbVar && btbVar2.Z == atbVar.a) {
                                ctb.r1(false, false);
                                ctb.J(a.b, false);
                                btb btbVar3 = ctb.I;
                                ctb.I1(btbVar3, ctb.J == btbVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        atbVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r13 = z;
                    }
                    if (ctb.A != 0) {
                        ctb.B = (int) (System.currentTimeMillis() / 1000);
                        ctb.w1(r13, false);
                        return;
                    }
                    return;
                }
                r13 = false;
                if (ctb.A != 0) {
                }
                break;
            case 13:
                ((u61) this.b).a(ctb.R0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 14:
                x2c x2cVar = (x2c) this.b;
                TLObject tLObject8 = (TLObject) this.d;
                String str5 = (String) this.c;
                hd hdVar3 = (hd) this.e;
                b3c b3cVar = x2cVar.a;
                if (tLObject8 != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject8;
                    for (int i18 = 0; i18 < updates.updates.size(); i18++) {
                        if (updates.updates.get(i18) instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i18);
                            TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                            tL_messageActionTopicCreate.title = str5;
                            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                            tL_messageService.action = tL_messageActionTopicCreate;
                            tL_messageService.peer_id = b3cVar.getMessagesController().y1(b3cVar.a);
                            tL_messageService.dialog_id = b3cVar.a;
                            tL_messageService.id = tL_updateMessageID.id;
                            tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                            ArrayList arrayList10 = new ArrayList();
                            i3 = ((e) b3cVar).currentAccount;
                            arrayList10.add(new a87(i3, tL_messageService, false, false));
                            TLRPC.Chat M03 = b3cVar.getMessagesController().M0(Long.valueOf(-b3cVar.a));
                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                            tL_forumTopic.id = tL_updateMessageID.id;
                            long j23 = b3cVar.b;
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
                            tL_forumTopic.from_id = b3cVar.getMessagesController().y1(b3cVar.getUserConfig().n);
                            tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                            tL_forumTopic.icon_color = b3cVar.F;
                            ov1 ov1Var = b3cVar.E;
                            if (ov1Var != null) {
                                ov1Var.fb();
                                ov1Var.jb();
                                ov1Var.Nb(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                ov1Var.c = true;
                                ov1Var.M6();
                                ov1Var.ud(true);
                                ov1Var.p1.n(true);
                                ov1Var.Ad();
                                ov1Var.g2.setCurrentTopic(ov1Var.c());
                                ov1Var.xd(true);
                                ov1Var.Nc(true);
                                ov1Var.C7(true);
                                ov1Var.G4(true, true);
                                ov1Var.Ya();
                                b3cVar.getMessagesController().h4.q(b3cVar.a, tL_forumTopic, true);
                                b3cVar.finishFragment();
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -b3cVar.a);
                                bundle.putInt("message_id", 1);
                                bundle.putInt("unread_count", 0);
                                bundle.putBoolean("historyPreloaded", false);
                                ov1 ov1Var2 = new ov1(bundle);
                                ov1Var2.Nb(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                ov1Var2.c = true;
                                b3cVar.getMessagesController().h4.q(b3cVar.a, tL_forumTopic, true);
                                b3cVar.presentFragment(ov1Var2);
                            }
                        }
                    }
                }
                hdVar3.dismiss();
                return;
            case 15:
                o6c o6cVar = (o6c) this.b;
                ix5 ix5Var = (ix5) this.c;
                fg7 fg7Var = (fg7) this.d;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) this.e;
                ix5Var.v();
                fg7Var.h4.t(-o6cVar.f, tL_forumTopic2.id, !tL_forumTopic2.pinned, o6cVar.s);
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

    public /* synthetic */ gxa(ngc ngcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = ngcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ gxa(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public /* synthetic */ gxa(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ gxa(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ gxa(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public /* synthetic */ gxa(TLObject tLObject, atb atbVar, btb btbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = atbVar;
        this.c = btbVar;
        this.e = tL_theme;
    }
}
