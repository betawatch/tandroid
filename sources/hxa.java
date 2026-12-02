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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hxa(tpb tpbVar, hd hdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = tpbVar;
        this.e = hdVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        w8c w8cVar = (w8c) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        g8c g8cVar = w8cVar.u1;
        v8c v8cVar = w8cVar.D1;
        w8cVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            w8cVar.O0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                w8cVar.K1 = false;
                TLRPC.TL_textWithEntities G0 = w8c.G0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(G0.text);
                z77.b(valueOf, G0.entities, false, true, false, false, 0);
                w8cVar.v1.setText(w8cVar.H0(valueOf));
                v8cVar.D(g8cVar);
                return;
            }
        }
        if (w8cVar.K1) {
            w8cVar.dismiss();
            or7.e().k(or7.S4, 1, ue6.M0(2131743588, null));
            return;
        }
        psb.y(null, 2131743588, new p31((FrameLayout) w8cVar.b, w8cVar.H0), null);
        r8c r8cVar = w8cVar.s1.e;
        String str = w8cVar.r1;
        w8cVar.q1 = str;
        r8cVar.setText(w8c.E0(str, null, null));
        v8cVar.D(g8cVar);
    }

    private final void b() {
        gac gacVar = (gac) this.b;
        z77 z77Var = (z77) this.c;
        h21 h21Var = (h21) this.d;
        cq2 cq2Var = (cq2) this.e;
        z77Var.k.originalLanguage = "und";
        gacVar.getMessagesStorage().Z1(h21Var.a, z77Var.k);
        gacVar.L.remove(h21Var);
        cq2Var.a("und");
    }

    private final void c() {
        gac gacVar = (gac) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        String str = (String) this.d;
        eac eacVar = (eac) this.e;
        storyItem.detectedLng = str;
        gacVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        gacVar.J.remove(eacVar);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).o0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        ucc uccVar = (ucc) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            uccVar.l0(new j9c(uccVar, str, (byte) 4));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            uccVar.D0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            uccVar.L0(ue6.M0(2131743573, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            uccVar.L0(ue6.M0(2131743573, null), ue6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ue6.G(intValue, "Seconds", new Object[0]) : ue6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void f() {
        aec aecVar = (aec) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = aecVar.a;
        fg7.s1(i).j4(arrayList, true);
        ArrayList arrayList3 = aecVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            zdc zdcVar = (zdc) arrayList3.get(i2);
            if (zdcVar == null || zdcVar.a() <= 0 || hashSet.contains(Long.valueOf(zdcVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        aecVar.c = true;
        aecVar.d = false;
        if (isEmpty != isEmpty2) {
            or7.f(i).k(or7.e3, new Object[0]);
        }
        aecVar.e();
        if (aecVar.e) {
            aecVar.e = false;
            aecVar.d();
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
        qgc qgcVar = (qgc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = qgcVar.a;
        ArrayList arrayList = (ArrayList) qgcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                fg7.s1(i).j4(tL_contacts_resolvedPeer.users, false);
                fg7.s1(i).c4(tL_contacts_resolvedPeer.chats, false);
                vi7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long B1 = z77.B1(tL_contacts_resolvedPeer.peer);
                qgcVar.b.put(str, new pgc(B1));
                while (i2 < arrayList.size()) {
                    ((vhc) arrayList.get(i2)).a(Long.valueOf(B1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((vhc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((vhc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            psb.y(null, 2131750639, p31.b0(Q), null);
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (hx5) this.e);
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
        jr6 jr6Var;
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
                xza xzaVar = (xza) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error != null || !(tLObject instanceof TLRPC.Updates)) {
                    xzaVar.j().g0(tL_error, false);
                    return;
                }
                xzaVar.i2 = true;
                xzaVar.m3 = null;
                xzaVar.X0(inputSavedStarGift, (TLRPC.Updates) tLObject, new iwa(xzaVar, (byte) 13));
                Utilities.d.c(new vba((Object) xzaVar, (Object) tLObject, (byte) 21));
                return;
            case 1:
                wya wyaVar = (wya) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                hn hnVar = wyaVar.I;
                wyaVar.i0 = false;
                if (starGift != null) {
                    gl.d3(runnable);
                    return;
                }
                w69 w69Var = wyaVar.m0;
                if (w69Var != null) {
                    w69Var.d();
                    gl.e3(new oxa((byte) 1), 750L);
                }
                wyaVar.R.animate().alpha(0.0f).start();
                wyaVar.T.animate().alpha(1.0f).start();
                wyaVar.H.animate().alpha(1.0f).start();
                wyaVar.S.animate().alpha(0.0f).start();
                wyaVar.Q.animate().alpha(1.0f).start();
                wyaVar.N.setText(gl.T2(ue6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                hnVar.setText(ue6.M0(2131749733, null));
                hnVar.setTranslationY(gl.M(6.0f));
                wyaVar.J.setAlpha(0.0f);
                if (wyaVar.P != null) {
                    int i4 = 0;
                    while (true) {
                        g05[] g05VarArr = wyaVar.P;
                        if (i4 < g05VarArr.length) {
                            gl.C2(g05VarArr[i4]);
                            i4++;
                        } else {
                            wyaVar.P = null;
                        }
                    }
                }
                wyaVar.P = new g05[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift2 = (TL_stars.StarGift) arrayList3.get(i5);
                    g05 g05Var = new g05(wyaVar.a0, wyaVar.a, wyaVar.getContext());
                    g05Var.h(starGift2, false, false, false, false, true);
                    g05Var.y.setVisibility(8);
                    g05Var.setRibbonColor(-3065286);
                    ne0 ne0Var = g05Var.E;
                    FrameLayout.LayoutParams e = vxe.e(42, 42, 17);
                    g05Var.F = e;
                    ne0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z2 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = wyaVar.O;
                    wyaVar.P[i5] = g05Var;
                    linearLayout.addView(g05Var, vxe.q(74, 74, 0.0f, 51, 0, 0, z2 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 2:
                h6b h6bVar = (h6b) this.b;
                cl1 cl1Var = (cl1) this.c;
                String str = (String) this.d;
                v6b v6bVar = (v6b) this.e;
                w6b w6bVar = h6bVar.x;
                if (cl1Var != null) {
                    w6bVar.V.o(str, cl1Var);
                    if (!v6bVar.b && (i = v6bVar.a) >= 0) {
                        View m = w6bVar.U.m(i);
                        if (m instanceof h6b) {
                            h6bVar.r.e = cl1Var;
                            h6b h6bVar2 = (h6b) m;
                            h6bVar2.b.u0.d(false, false);
                            h6bVar2.g(false);
                        }
                    }
                }
                w6bVar.c0();
                return;
            case 3:
                i6b i6bVar = (i6b) this.b;
                cl1 cl1Var2 = (cl1) this.c;
                String str2 = (String) this.d;
                nhc nhcVar = (nhc) this.e;
                i6bVar.k = false;
                i6bVar.d = cl1Var2;
                i6bVar.g = str2;
                g6b g6bVar = (g6b) nhcVar.run();
                if (g6bVar != null) {
                    g6bVar.e(i6bVar, true);
                    return;
                }
                return;
            case 4:
                m8b m8bVar = (m8b) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                k8b k8bVar = (k8b) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!(tLObject2 instanceof TLRPC.TL_messageMediaDocument)) {
                    m8bVar.i();
                    m8bVar.n(tL_error2);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject2;
                    k8bVar.e = nv6.c0(tL_messageMediaDocument.document, k8bVar.c);
                    k8bVar.f = tL_messageMediaDocument;
                    m8bVar.b();
                    return;
                }
            case 5:
                m8b m8bVar2 = (m8b) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                pe8 pe8Var = (pe8) this.d;
                j8b j8bVar = (j8b) this.e;
                m8bVar2.H = true;
                m8bVar2.I = (j8b[]) arrayList4.toArray(new j8b[0]);
                pe8Var.a(j8bVar);
                return;
            case 6:
                rf8 rf8Var = (rf8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.e;
                rf8Var.V1 = 0;
                if (tL_error3 != null || !(tLObject3 instanceof Vector)) {
                    ij.c0(rf8Var.a, tL_error3, rf8Var.B1, tL_messages_getAttachedStickers, new Object[0]);
                    rf8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject3;
                if (vector.objects.isEmpty()) {
                    rf8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    rf8Var.L1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    rf8Var.G0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                rf8Var.M1 = arrayList5;
                arrayList5.addAll(vector.objects);
                rf8Var.i1.setLayoutParams(vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                rf8Var.m1.setVisibility(8);
                rf8Var.z1[0].setVisibility(8);
                rf8Var.j1.f();
                return;
            case 7:
                u9b u9bVar = (u9b) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                nv6 nv6Var = (nv6) this.e;
                u9bVar.V1 = 0;
                if (tL_error4 != null) {
                    u9bVar.dismiss();
                    e eVar = u9bVar.B1;
                    if (eVar != null) {
                        psb.y(null, 2131754378, p31.b0(eVar), null);
                        return;
                    }
                    return;
                }
                yg8 yg8Var = new yg8(u9bVar, b2);
                yg8Var.addTarget(u9bVar.b);
                TransitionManager.beginDelayedTransition(u9bVar.c, yg8Var);
                u9bVar.n1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                u9bVar.I1 = tL_messages_stickerSet;
                nv6Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = u9bVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    u9bVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = u9bVar.I1;
                u9bVar.X1 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                u9bVar.y0();
                nv6Var.s1(u9bVar.I1);
                u9bVar.Q0();
                u9bVar.O0();
                u9bVar.N0();
                u9bVar.j1.f();
                return;
            case 8:
                tab tabVar = (tab) this.b;
                TLObject tLObject5 = (TLObject) this.d;
                vhc vhcVar = (vhc) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                tabVar.i = false;
                if (tLObject5 instanceof TL_stories.TL_storyAlbum) {
                    yab a = yab.a((TL_stories.TL_storyAlbum) tLObject5);
                    tabVar.h.add(a);
                    tabVar.f(true);
                    vhcVar.a(a);
                    return;
                }
                if (tL_error5 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    p31.b0(S).g0(tL_error5, false);
                }
                or7 f2 = or7.f(tabVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(tabVar.b);
                objArr[1] = tabVar;
                f2.k(or7.k3, objArr);
                return;
            case 9:
                int i7 = 2;
                int i8 = 5;
                int i9 = 4;
                xab xabVar = (xab) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                vi7 vi7Var = (vi7) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i10 = xabVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = xabVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j6 = xabVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(ebb.k0(arrayList6));
                nm9.r("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = vi7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i10).stepThis().dispose();
                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i11 = 0;
                        while (i11 < arrayList6.size()) {
                            TL_stories.StoryItem storyItem = ((z77) arrayList6.get(i11)).l;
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
                                executeFast.bindInteger(i8, xabVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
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
                            gl.d3(new uab(xabVar, b));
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
                gl.d3(new uab(xabVar, b));
                return;
            case 10:
                ddb ddbVar = (ddb) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                vhc vhcVar2 = (vhc) this.e;
                ddbVar.getClass();
                vjc vjcVar = new vjc();
                vjcVar.J = true;
                vjcVar.Z = ddbVar.c1;
                vjcVar.h = ddbVar.k0;
                vjcVar.i = ddbVar.l0;
                vjcVar.k = ddbVar.i0;
                vjcVar.l = ddbVar.j0;
                File file = ddbVar.P0;
                vjcVar.B = file == null ? null : file.getPath();
                File file2 = ddbVar.W0;
                vjcVar.D = file2 == null ? null : file2.getPath();
                File file3 = ddbVar.X0;
                vjcVar.E = file3 == null ? null : file3.getPath();
                File file4 = ddbVar.Y0;
                vjcVar.F = file4 == null ? null : file4.getPath();
                int s = MediaController.s(vjcVar.k, vjcVar.l, vjcVar.m, true);
                float f3 = 8.0f;
                if (!ddbVar.K || str3 == null || ddbVar.v()) {
                    File file5 = ddbVar.Z0;
                    if (file5 != null) {
                        vjcVar.o = file5.getAbsolutePath();
                    } else {
                        vjcVar.o = str3;
                    }
                    vjcVar.I = true;
                    vjcVar.L = ddbVar.S;
                    if (ddbVar.v()) {
                        int i12 = 0;
                        boolean z3 = false;
                        while (i12 < ddbVar.T.size()) {
                            ddb ddbVar2 = (ddb) ddbVar.T.get(i12);
                            if (ddbVar2.K) {
                                ddbVar2.k0 = Math.max(ddbVar2.k0, iArr[i12][1]);
                                ddbVar2.l0 = Math.max(ddbVar2.l0, iArr[i12][2]);
                                ddbVar2.h0 = Math.max(ddbVar2.h0, iArr[i12][4]);
                                z3 = true;
                            }
                            i12++;
                            z3 = z3;
                        }
                        ArrayList a2 = ujc.a(ddbVar);
                        vjcVar.M = a2;
                        if (z3) {
                            int size = a2.size();
                            int i13 = 0;
                            ujc ujcVar = null;
                            long j7 = 0;
                            while (i13 < size) {
                                Object obj = a2.get(i13);
                                i13++;
                                ujc ujcVar2 = (ujc) obj;
                                float f4 = f3;
                                if (ujcVar2.b) {
                                    long j8 = ujcVar2.o;
                                    if (j8 > j7) {
                                        ujcVar = ujcVar2;
                                        j7 = j8;
                                    }
                                }
                                f3 = f4;
                            }
                            f = f3;
                            if (ujcVar != null) {
                                float f5 = ujcVar.o;
                                float f6 = ujcVar.k;
                                float f7 = ujcVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                ddbVar.h0 = j9;
                                vjcVar.v = j9;
                                vjcVar.r = j9;
                                j = -(ujcVar.f + ((long) (f7 * f5)));
                                ujcVar.f = j;
                                ArrayList arrayList8 = vjcVar.M;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj2 = arrayList8.get(i14);
                                    i14++;
                                    ujc ujcVar3 = (ujc) obj2;
                                    if (ujcVar3.b && ujcVar3 != ujcVar) {
                                        ujcVar3.f += j;
                                    }
                                }
                                vjcVar.a = -1L;
                                vjcVar.b = -1L;
                                vjcVar.t = true;
                                vjcVar.j = -1;
                                vjcVar.u = 1.0f;
                                vjcVar.m = -1;
                                vjcVar.n = 30;
                                vjcVar.q = (long) (((ddbVar.h0 / 1000.0f) * s) / f);
                                vjcVar.A = null;
                            }
                        } else {
                            long j10 = ddbVar.S0;
                            ddbVar.h0 = j10;
                            vjcVar.v = j10;
                            vjcVar.r = j10;
                            f = 8.0f;
                        }
                    } else {
                        f = 8.0f;
                        if (ddbVar.o0 != null) {
                            long j11 = (long) ((ddbVar.t0 - ddbVar.s0) * ddbVar.q0);
                            ddbVar.h0 = j11;
                            vjcVar.v = j11;
                            vjcVar.r = j11;
                        } else if (ddbVar.y != null) {
                            long j12 = (long) ((ddbVar.F - ddbVar.E) * ddbVar.C);
                            ddbVar.h0 = j12;
                            vjcVar.v = j12;
                            vjcVar.r = j12;
                        } else {
                            long j13 = ddbVar.S0;
                            ddbVar.h0 = j13;
                            vjcVar.v = j13;
                            vjcVar.r = j13;
                        }
                    }
                    j = 0;
                    vjcVar.a = -1L;
                    vjcVar.b = -1L;
                    vjcVar.t = true;
                    vjcVar.j = -1;
                    vjcVar.u = 1.0f;
                    vjcVar.m = -1;
                    vjcVar.n = 30;
                    vjcVar.q = (long) (((ddbVar.h0 / 1000.0f) * s) / f);
                    vjcVar.A = null;
                } else {
                    vjcVar.o = str3;
                    vjcVar.I = false;
                    vjcVar.n = Math.min(59, iArr[0][7]);
                    int C = MediaController.C(str3);
                    if (C == -1) {
                        C = iArr[0][3];
                    }
                    vjcVar.j = C;
                    if (C >= 1000000 || (arrayList2 = ddbVar.T0) == null || arrayList2.isEmpty()) {
                        int i15 = vjcVar.j;
                        if (i15 < 500000) {
                            vjcVar.m = 2500000;
                            vjcVar.j = -1;
                        } else {
                            vjcVar.m = Utilities.j(i15, 3000000, 500000);
                        }
                    } else {
                        vjcVar.m = 2000000;
                        vjcVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(vjcVar.j);
                    sb2.append(" => ");
                    m00.q(vjcVar.m, sb2);
                    int i16 = iArr[0][4];
                    long j14 = i16;
                    ddbVar.h0 = j14;
                    vjcVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (ddbVar.Z * f8)) * 1000;
                    vjcVar.a = j15;
                    long j16 = ((long) (ddbVar.a0 * f8)) * 1000;
                    vjcVar.b = j16;
                    vjcVar.r = j16 - j15;
                    vjcVar.u = ddbVar.P;
                    vjcVar.t = ddbVar.Y;
                    vjcVar.q = (long) rw6.d(i16 / 1000.0f, s, 8.0f, r2[5]);
                    vjcVar.q = Math.max(ddbVar.L.length(), vjcVar.q);
                    vjcVar.A = ddbVar.a1;
                    File file6 = ddbVar.Q0;
                    vjcVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                vjcVar.R = ddbVar.a;
                vjcVar.T = ddbVar.z0;
                vjcVar.S = ddbVar.y0;
                vjcVar.c = -1L;
                jr6 jr6Var2 = ddbVar.m0;
                if (jr6Var2 != null) {
                    jr6Var = jr6Var2.clone();
                    vjcVar.H = jr6Var;
                } else {
                    jr6Var = new jr6();
                    vjcVar.H = jr6Var;
                }
                jr6Var.B = new Matrix();
                vjcVar.H.B.set(ddbVar.n0);
                vjcVar.G = ddbVar.T0;
                vjcVar.P = Integer.valueOf(ddbVar.A0);
                vjcVar.Q = Integer.valueOf(ddbVar.B0);
                vjcVar.U = true;
                vjcVar.K = ddbVar.d1;
                vjcVar.a0.clear();
                if (ddbVar.v() && !ddbVar.Y) {
                    ArrayList arrayList9 = vjcVar.M;
                    int size3 = arrayList9.size();
                    int i17 = 0;
                    while (i17 < size3) {
                        Object obj3 = arrayList9.get(i17);
                        i17++;
                        ujc ujcVar4 = (ujc) obj3;
                        if (ujcVar4.b && ujcVar4.e > 0.0f && !ujcVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(ujcVar4.d);
                            mixedSoundInfo.volume = ujcVar4.e;
                            float f9 = ujcVar4.j;
                            float f10 = ujcVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = ujcVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((ujcVar4.k - f9) * f10)) * 1000;
                            vjcVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = ddbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = ddbVar.u0;
                    float f11 = ddbVar.s0;
                    float f12 = ddbVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (ddbVar.K) {
                        long j18 = ((long) (ddbVar.r0 - (ddbVar.Z * ddbVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((ddbVar.t0 - f11) * f12)) * 1000;
                    vjcVar.a0.add(mixedSoundInfo2);
                }
                String str4 = ddbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = ddbVar.G;
                    float f13 = ddbVar.E;
                    float f14 = ddbVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (ddbVar.K) {
                        long j21 = ((long) (ddbVar.D - (ddbVar.Z * ddbVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((ddbVar.F - f13) * f14)) * 1000;
                    vjcVar.a0.add(mixedSoundInfo3);
                }
                vhcVar2.a(vjcVar);
                return;
            case 11:
                tpb tpbVar = (tpb) this.b;
                hd hdVar = (hd) this.e;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                try {
                    hdVar.dismiss();
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    fg7.s1(tpbVar.d).J3(0);
                    return;
                }
                if (tL_error6 == null || tL_error6.code != -1000) {
                    String M0 = ue6.M0(2131751062, null);
                    if (tL_error6 != null) {
                        StringBuilder l = m00.l(M0, "\n");
                        l.append(tL_error6.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tpbVar.getContext());
                    String M02 = ue6.M0(R.string.AppName, null);
                    hd hdVar2 = alertDialog$Builder.a;
                    hdVar2.S = M02;
                    hdVar2.U = M0;
                    m00.u(null, 2131747545, alertDialog$Builder, null);
                    return;
                }
                return;
            case 12:
                TLObject tLObject7 = (TLObject) this.d;
                ctb ctbVar = (ctb) this.b;
                dtb dtbVar = (dtb) this.c;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                etb.A--;
                if (tLObject7 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject7;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (ctbVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (ctbVar != null) {
                                ctbVar.r = tL_theme2;
                            } else {
                                dtbVar.G = tL_theme2;
                                dtbVar.H = false;
                                dtbVar.h0 = null;
                                dtbVar.i0 = null;
                                or7.f(dtbVar.F).a(dtbVar, or7.Y1);
                                or7.f(dtbVar.F).a(dtbVar, or7.Z1);
                                ud4 H = ud4.H(dtbVar.F);
                                TLRPC.TL_theme tL_theme3 = dtbVar.G;
                                H.Z(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (dtb.a(ctbVar, themeSettings)) {
                            z = false;
                        } else {
                            dtb.g(ctbVar, themeSettings);
                            dtb dtbVar2 = etb.I;
                            if (dtbVar2 == dtbVar && dtbVar2.Z == ctbVar.a) {
                                etb.r1(false, false);
                                etb.J(a.b, false);
                                dtb dtbVar3 = etb.I;
                                etb.I1(dtbVar3, etb.J == dtbVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        ctbVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r13 = z;
                    }
                    if (etb.A != 0) {
                        etb.B = (int) (System.currentTimeMillis() / 1000);
                        etb.w1(r13, false);
                        return;
                    }
                    return;
                }
                r13 = false;
                if (etb.A != 0) {
                }
                break;
            case 13:
                ((u61) this.b).a(etb.R0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 14:
                z2c z2cVar = (z2c) this.b;
                TLObject tLObject8 = (TLObject) this.d;
                String str5 = (String) this.c;
                hd hdVar3 = (hd) this.e;
                d3c d3cVar = z2cVar.a;
                if (tLObject8 != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject8;
                    for (int i18 = 0; i18 < updates.updates.size(); i18++) {
                        if (updates.updates.get(i18) instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i18);
                            TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                            tL_messageActionTopicCreate.title = str5;
                            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                            tL_messageService.action = tL_messageActionTopicCreate;
                            tL_messageService.peer_id = d3cVar.getMessagesController().y1(d3cVar.a);
                            tL_messageService.dialog_id = d3cVar.a;
                            tL_messageService.id = tL_updateMessageID.id;
                            tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                            ArrayList arrayList10 = new ArrayList();
                            i3 = ((e) d3cVar).currentAccount;
                            arrayList10.add(new z77(i3, tL_messageService, false, false));
                            TLRPC.Chat M03 = d3cVar.getMessagesController().M0(Long.valueOf(-d3cVar.a));
                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                            tL_forumTopic.id = tL_updateMessageID.id;
                            long j23 = d3cVar.b;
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
                            tL_forumTopic.from_id = d3cVar.getMessagesController().y1(d3cVar.getUserConfig().n);
                            tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                            tL_forumTopic.icon_color = d3cVar.F;
                            ov1 ov1Var = d3cVar.E;
                            if (ov1Var != null) {
                                ov1Var.gb();
                                ov1Var.kb();
                                ov1Var.Ob(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                ov1Var.c = true;
                                ov1Var.N6();
                                ov1Var.vd(true);
                                ov1Var.p1.n(true);
                                ov1Var.Bd();
                                ov1Var.g2.setCurrentTopic(ov1Var.c());
                                ov1Var.yd(true);
                                ov1Var.Oc(true);
                                ov1Var.D7(true);
                                ov1Var.H4(true, true);
                                ov1Var.Za();
                                d3cVar.getMessagesController().h4.q(d3cVar.a, tL_forumTopic, true);
                                d3cVar.finishFragment();
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -d3cVar.a);
                                bundle.putInt("message_id", 1);
                                bundle.putInt("unread_count", 0);
                                bundle.putBoolean("historyPreloaded", false);
                                ov1 ov1Var2 = new ov1(bundle);
                                ov1Var2.Ob(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                ov1Var2.c = true;
                                d3cVar.getMessagesController().h4.q(d3cVar.a, tL_forumTopic, true);
                                d3cVar.presentFragment(ov1Var2);
                            }
                        }
                    }
                }
                hdVar3.dismiss();
                return;
            case 15:
                q6c q6cVar = (q6c) this.b;
                hx5 hx5Var = (hx5) this.c;
                fg7 fg7Var = (fg7) this.d;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) this.e;
                hx5Var.v();
                fg7Var.h4.t(-q6cVar.f, tL_forumTopic2.id, !tL_forumTopic2.pinned, q6cVar.s);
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

    public /* synthetic */ hxa(qgc qgcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = qgcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ hxa(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public /* synthetic */ hxa(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ hxa(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ hxa(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public /* synthetic */ hxa(TLObject tLObject, ctb ctbVar, dtb dtbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = ctbVar;
        this.c = dtbVar;
        this.e = tL_theme;
    }
}
