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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ p0b(xsb xsbVar, ce ceVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = xsbVar;
        this.e = ceVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        xbc xbcVar = (xbc) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        hbc hbcVar = xbcVar.u1;
        wbc wbcVar = xbcVar.D1;
        xbcVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            xbcVar.P0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                xbcVar.K1 = false;
                TLRPC.TL_textWithEntities H0 = xbc.H0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                ca7.b(valueOf, H0.entities, false, true, false, false, 0);
                xbcVar.v1.setText(xbcVar.I0(valueOf));
                wbcVar.D(hbcVar);
                return;
            }
        }
        if (xbcVar.K1) {
            xbcVar.dismiss();
            ru7.e().k(ru7.U4, 1, jh6.M0(2131743520, null));
            return;
        }
        gwb.x(null, 2131743520, new m41((FrameLayout) xbcVar.b, xbcVar.H0), null);
        sbc sbcVar = xbcVar.s1.e;
        String str = xbcVar.r1;
        xbcVar.q1 = str;
        sbcVar.setText(xbc.F0(str, null, null, false));
        wbcVar.D(hbcVar);
    }

    private final void b() {
        hdc hdcVar = (hdc) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        String str = (String) this.d;
        fdc fdcVar = (fdc) this.e;
        storyItem.detectedLng = str;
        hdcVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        hdcVar.K.remove(fdcVar);
    }

    private final void c() {
        ((TwoStepVerificationActivity) this.b).p0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void d() {
        tfc tfcVar = (tfc) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            tfcVar.e0(new nqb((Object) tfcVar, (Object) str, (byte) 25));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            tfcVar.z0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            tfcVar.H0(jh6.M0(2131743505, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            tfcVar.H0(jh6.M0(2131743505, null), jh6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? jh6.G(intValue, "Seconds", new Object[0]) : jh6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void e() {
        zgc zgcVar = (zgc) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = zgcVar.a;
        li7.s1(i).k4(arrayList, true);
        ArrayList arrayList3 = zgcVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            ygc ygcVar = (ygc) arrayList3.get(i2);
            if (ygcVar == null || ygcVar.a() <= 0 || hashSet.contains(Long.valueOf(ygcVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        zgcVar.c = true;
        zgcVar.d = false;
        if (isEmpty != isEmpty2) {
            ru7.f(i).k(ru7.g3, new Object[0]);
        }
        zgcVar.e();
        if (zgcVar.e) {
            zgcVar.e = false;
            zgcVar.d();
        }
    }

    private final void f() {
        String e;
        BufferedWriter bufferedWriter;
        ws2 ws2Var = (ws2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        gl7 gl7Var = (gl7) ws2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) ws2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            gl7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            gl7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = gl7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            gl7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = gl7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), gl7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            ip2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            gl7.f(b);
            ip2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            ip2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void g() {
        e Q;
        qjc qjcVar = (qjc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = qjcVar.a;
        ArrayList arrayList = (ArrayList) qjcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                li7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                li7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                zk7.a0(i).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long C1 = ca7.C1(tL_contacts_resolvedPeer.peer);
                qjcVar.b.put(str, new pjc(C1));
                while (i2 < arrayList.size()) {
                    ((xkc) arrayList.get(i2)).a(Long.valueOf(C1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((xkc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((xkc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            gwb.x(null, 2131750641, m41.b0(Q), null);
        }
    }

    private final void h() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (uz5) this.e);
    }

    private final void i() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.d, (TLRPC.TL_error) this.c, (Context) this.b, (Runnable) this.e);
    }

    private final void j() {
        ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_phone.checkGroupCall) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.d, (k5) this.e, (TLRPC.TL_error) this.c);
    }

    private final void l() {
        ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void m() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.d, (TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v9 */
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
        float f;
        long j;
        nt6 nt6Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList2;
        boolean z;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i2;
        byte b2 = 3;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        switch (this.a) {
            case 0:
                d3b d3bVar = (d3b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error != null || !(tLObject instanceof TLRPC.Updates)) {
                    d3bVar.j().g0(tL_error, false);
                    return;
                }
                d3bVar.l2 = true;
                d3bVar.q3 = null;
                byte b3 = 12;
                d3bVar.X0(inputSavedStarGift, (TLRPC.Updates) tLObject, new nza(d3bVar, b3));
                Utilities.d.b(new zpa(d3bVar, tLObject, b3));
                return;
            case 1:
                b2b b2bVar = (b2b) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                io ioVar = b2bVar.I;
                b2bVar.i0 = false;
                if (starGift != null) {
                    am.f3(runnable);
                    return;
                }
                ca9 ca9Var = b2bVar.m0;
                if (ca9Var != null) {
                    ca9Var.d();
                    am.g3(new fta((byte) 4), 750L);
                }
                b2bVar.R.animate().alpha(0.0f).start();
                b2bVar.T.animate().alpha(1.0f).start();
                b2bVar.H.animate().alpha(1.0f).start();
                b2bVar.S.animate().alpha(0.0f).start();
                b2bVar.Q.animate().alpha(1.0f).start();
                b2bVar.N.setText(am.V2(jh6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                ioVar.setText(jh6.M0(2131749736, null));
                ioVar.setTranslationY(am.M(6.0f));
                b2bVar.J.setAlpha(0.0f);
                if (b2bVar.P != null) {
                    int i3 = 0;
                    while (true) {
                        u25[] u25VarArr = b2bVar.P;
                        if (i3 < u25VarArr.length) {
                            am.E2(u25VarArr[i3]);
                            i3++;
                        } else {
                            b2bVar.P = null;
                        }
                    }
                }
                b2bVar.P = new u25[arrayList3.size()];
                int i4 = 0;
                while (i4 < arrayList3.size()) {
                    TL_stars.StarGift starGift2 = (TL_stars.StarGift) arrayList3.get(i4);
                    u25 u25Var = new u25(b2bVar.a0, b2bVar.a, b2bVar.getContext());
                    u25Var.h(starGift2, false, false, false, false, true);
                    u25Var.y.setVisibility(8);
                    u25Var.setRibbonColor(-3065286);
                    lf0 lf0Var = u25Var.E;
                    FrameLayout.LayoutParams e = b1f.e(42, 42, 17);
                    u25Var.F = e;
                    lf0Var.setLayoutParams(e);
                    int i5 = i4 + 1;
                    boolean z2 = i5 >= arrayList3.size();
                    LinearLayout linearLayout = b2bVar.O;
                    b2bVar.P[i4] = u25Var;
                    linearLayout.addView(u25Var, b1f.q(74, 74, 0.0f, 51, 0, 0, z2 ? 0 : 6, 0));
                    i4 = i5;
                }
                return;
            case 2:
                n9b n9bVar = (n9b) this.b;
                xl1 xl1Var = (xl1) this.c;
                String str = (String) this.d;
                bab babVar = (bab) this.e;
                cab cabVar = n9bVar.x;
                if (xl1Var != null) {
                    cabVar.V.o(str, xl1Var);
                    if (!babVar.b && (i = babVar.a) >= 0) {
                        View m = cabVar.U.m(i);
                        if (m instanceof n9b) {
                            n9bVar.r.e = xl1Var;
                            n9b n9bVar2 = (n9b) m;
                            n9bVar2.b.u0.d(false, false);
                            n9bVar2.g(false);
                        }
                    }
                }
                cabVar.d0();
                return;
            case 3:
                o9b o9bVar = (o9b) this.b;
                xl1 xl1Var2 = (xl1) this.c;
                String str2 = (String) this.d;
                pkc pkcVar = (pkc) this.e;
                o9bVar.k = false;
                o9bVar.d = xl1Var2;
                o9bVar.g = str2;
                m9b m9bVar = (m9b) pkcVar.run();
                if (m9bVar != null) {
                    m9bVar.e(o9bVar, true);
                    return;
                }
                return;
            case 4:
                sbb sbbVar = (sbb) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                qbb qbbVar = (qbb) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!(tLObject2 instanceof TLRPC.TL_messageMediaDocument)) {
                    sbbVar.i();
                    sbbVar.n(tL_error2);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject2;
                    qbbVar.e = rx6.c0(tL_messageMediaDocument.document, qbbVar.c);
                    qbbVar.f = tL_messageMediaDocument;
                    sbbVar.b();
                    return;
                }
            case 5:
                sbb sbbVar2 = (sbb) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                qh8 qh8Var = (qh8) this.d;
                pbb pbbVar = (pbb) this.e;
                sbbVar2.H = true;
                sbbVar2.I = (pbb[]) arrayList4.toArray(new pbb[0]);
                qh8Var.a(pbbVar);
                return;
            case 6:
                ri8 ri8Var = (ri8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.e;
                ri8Var.V1 = 0;
                if (tL_error3 != null || !(tLObject3 instanceof Vector)) {
                    ck.c0(ri8Var.a, tL_error3, ri8Var.B1, tL_messages_getAttachedStickers, new Object[0]);
                    ri8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject3;
                if (vector.objects.isEmpty()) {
                    ri8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    ri8Var.L1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    ri8Var.G0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                ri8Var.M1 = arrayList5;
                arrayList5.addAll(vector.objects);
                ri8Var.i1.setLayoutParams(b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                ri8Var.m1.setVisibility(8);
                ri8Var.z1[0].setVisibility(8);
                ri8Var.j1.f();
                return;
            case 7:
                adb adbVar = (adb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                rx6 rx6Var = (rx6) this.e;
                adbVar.V1 = 0;
                if (tL_error4 != null) {
                    adbVar.dismiss();
                    e eVar = adbVar.B1;
                    if (eVar != null) {
                        gwb.x(null, 2131754378, m41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                zj8 zj8Var = new zj8(adbVar, b2);
                zj8Var.addTarget(adbVar.b);
                TransitionManager.beginDelayedTransition(adbVar.c, zj8Var);
                adbVar.n1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                adbVar.I1 = tL_messages_stickerSet;
                rx6Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = adbVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    adbVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = adbVar.I1;
                adbVar.X1 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                adbVar.y0();
                rx6Var.s1(adbVar.I1);
                adbVar.Q0();
                adbVar.O0();
                adbVar.N0();
                adbVar.j1.f();
                return;
            case 8:
                beb bebVar = (beb) this.b;
                TLObject tLObject5 = (TLObject) this.d;
                xkc xkcVar = (xkc) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                bebVar.i = false;
                if (tLObject5 instanceof TL_stories.TL_storyAlbum) {
                    geb a = geb.a((TL_stories.TL_storyAlbum) tLObject5);
                    bebVar.h.add(a);
                    bebVar.g(true);
                    xkcVar.a(a);
                    return;
                }
                if (tL_error5 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    m41.b0(S).g0(tL_error5, false);
                }
                ru7 f2 = ru7.f(bebVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(bebVar.b);
                objArr[1] = bebVar;
                f2.k(ru7.m3, objArr);
                return;
            case 9:
                int i6 = 5;
                int i7 = 4;
                int i8 = 2;
                feb febVar = (feb) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                zk7 zk7Var = (zk7) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i9 = febVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = febVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j6 = febVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(meb.k0(arrayList6));
                gp9.s("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = zk7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i9).stepThis().dispose();
                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i10 = 0;
                        while (i10 < arrayList6.size()) {
                            TL_stories.StoryItem storyItem = ((ca7) arrayList6.get(i10)).l;
                            if (storyItem == null) {
                                arrayList = arrayList6;
                            } else {
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                                storyItem.serializeToStream(nativeByteBuffer);
                                executeFast.requery();
                                executeFast.bindLong(1, j6);
                                executeFast.bindInteger(i8, storyItem.id);
                                executeFast.bindByteBuffer(3, nativeByteBuffer);
                                executeFast.bindInteger(i7, b4);
                                executeFast.bindInteger(i6, febVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
                                arrayList = arrayList6;
                                executeFast.bindInteger(6, arrayList7.indexOf(Integer.valueOf(storyItem.id)) + 1);
                                executeFast.step();
                                nativeByteBuffer.reuse();
                                sQLitePreparedStatement3.requery();
                                sQLitePreparedStatement3.bindLong(1, j6);
                                i6 = 5;
                                sQLitePreparedStatement3.bindInteger(2, i9);
                                sQLitePreparedStatement3.bindInteger(3, storyItem.id);
                                sQLitePreparedStatement3.bindInteger(4, i10);
                                sQLitePreparedStatement3.step();
                            }
                            i10++;
                            arrayList6 = arrayList;
                            i7 = 4;
                            i8 = 2;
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
                            zk7Var.p(th, b);
                            am.f3(new ceb(febVar, b));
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
                am.f3(new ceb(febVar, b));
                return;
            case 10:
                kgb kgbVar = (kgb) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                xkc xkcVar2 = (xkc) this.e;
                kgbVar.getClass();
                wmc wmcVar = new wmc();
                wmcVar.J = true;
                wmcVar.Z = kgbVar.c1;
                wmcVar.h = kgbVar.k0;
                wmcVar.i = kgbVar.l0;
                wmcVar.k = kgbVar.i0;
                wmcVar.l = kgbVar.j0;
                File file = kgbVar.P0;
                wmcVar.B = file == null ? null : file.getPath();
                File file2 = kgbVar.W0;
                wmcVar.D = file2 == null ? null : file2.getPath();
                File file3 = kgbVar.X0;
                wmcVar.E = file3 == null ? null : file3.getPath();
                File file4 = kgbVar.Y0;
                wmcVar.F = file4 == null ? null : file4.getPath();
                int r = MediaController.r(wmcVar.k, wmcVar.l, wmcVar.m, true);
                float f3 = 8.0f;
                if (!kgbVar.K || str3 == null || kgbVar.v()) {
                    File file5 = kgbVar.Z0;
                    if (file5 != null) {
                        wmcVar.o = file5.getAbsolutePath();
                    } else {
                        wmcVar.o = str3;
                    }
                    wmcVar.I = true;
                    wmcVar.L = kgbVar.S;
                    if (kgbVar.v()) {
                        int i11 = 0;
                        boolean z3 = false;
                        while (i11 < kgbVar.T.size()) {
                            kgb kgbVar2 = (kgb) kgbVar.T.get(i11);
                            if (kgbVar2.K) {
                                kgbVar2.k0 = Math.max(kgbVar2.k0, iArr[i11][1]);
                                kgbVar2.l0 = Math.max(kgbVar2.l0, iArr[i11][2]);
                                kgbVar2.h0 = Math.max(kgbVar2.h0, iArr[i11][4]);
                                z3 = true;
                            }
                            i11++;
                            z3 = z3;
                        }
                        ArrayList a2 = vmc.a(kgbVar);
                        wmcVar.M = a2;
                        if (z3) {
                            int size = a2.size();
                            int i12 = 0;
                            vmc vmcVar = null;
                            long j7 = 0;
                            while (i12 < size) {
                                Object obj = a2.get(i12);
                                i12++;
                                vmc vmcVar2 = (vmc) obj;
                                float f4 = f3;
                                if (vmcVar2.b) {
                                    long j8 = vmcVar2.o;
                                    if (j8 > j7) {
                                        vmcVar = vmcVar2;
                                        j7 = j8;
                                    }
                                }
                                f3 = f4;
                            }
                            f = f3;
                            if (vmcVar != null) {
                                float f5 = vmcVar.o;
                                float f6 = vmcVar.k;
                                float f7 = vmcVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                kgbVar.h0 = j9;
                                wmcVar.v = j9;
                                wmcVar.r = j9;
                                j = -(vmcVar.f + ((long) (f7 * f5)));
                                vmcVar.f = j;
                                ArrayList arrayList8 = wmcVar.M;
                                int size2 = arrayList8.size();
                                int i13 = 0;
                                while (i13 < size2) {
                                    Object obj2 = arrayList8.get(i13);
                                    i13++;
                                    vmc vmcVar3 = (vmc) obj2;
                                    if (vmcVar3.b && vmcVar3 != vmcVar) {
                                        vmcVar3.f += j;
                                    }
                                }
                                wmcVar.a = -1L;
                                wmcVar.b = -1L;
                                wmcVar.t = true;
                                wmcVar.j = -1;
                                wmcVar.u = 1.0f;
                                wmcVar.m = -1;
                                wmcVar.n = 30;
                                wmcVar.q = (long) (((kgbVar.h0 / 1000.0f) * r) / f);
                                wmcVar.A = null;
                            }
                        } else {
                            long j10 = kgbVar.S0;
                            kgbVar.h0 = j10;
                            wmcVar.v = j10;
                            wmcVar.r = j10;
                            f = 8.0f;
                        }
                    } else {
                        f = 8.0f;
                        if (kgbVar.o0 != null) {
                            long j11 = (long) ((kgbVar.t0 - kgbVar.s0) * kgbVar.q0);
                            kgbVar.h0 = j11;
                            wmcVar.v = j11;
                            wmcVar.r = j11;
                        } else if (kgbVar.y != null) {
                            long j12 = (long) ((kgbVar.F - kgbVar.E) * kgbVar.C);
                            kgbVar.h0 = j12;
                            wmcVar.v = j12;
                            wmcVar.r = j12;
                        } else {
                            long j13 = kgbVar.S0;
                            kgbVar.h0 = j13;
                            wmcVar.v = j13;
                            wmcVar.r = j13;
                        }
                    }
                    j = 0;
                    wmcVar.a = -1L;
                    wmcVar.b = -1L;
                    wmcVar.t = true;
                    wmcVar.j = -1;
                    wmcVar.u = 1.0f;
                    wmcVar.m = -1;
                    wmcVar.n = 30;
                    wmcVar.q = (long) (((kgbVar.h0 / 1000.0f) * r) / f);
                    wmcVar.A = null;
                } else {
                    wmcVar.o = str3;
                    wmcVar.I = false;
                    wmcVar.n = Math.min(59, iArr[0][7]);
                    int B = MediaController.B(str3);
                    if (B == -1) {
                        B = iArr[0][3];
                    }
                    wmcVar.j = B;
                    if (B >= 1000000 || (arrayList2 = kgbVar.T0) == null || arrayList2.isEmpty()) {
                        int i14 = wmcVar.j;
                        if (i14 < 500000) {
                            wmcVar.m = 2500000;
                            wmcVar.j = -1;
                        } else {
                            wmcVar.m = Utilities.j(i14, 3000000, 500000);
                        }
                    } else {
                        wmcVar.m = 2000000;
                        wmcVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(wmcVar.j);
                    sb2.append(" => ");
                    j10.q(wmcVar.m, sb2);
                    int i15 = iArr[0][4];
                    long j14 = i15;
                    kgbVar.h0 = j14;
                    wmcVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (kgbVar.Z * f8)) * 1000;
                    wmcVar.a = j15;
                    long j16 = ((long) (kgbVar.a0 * f8)) * 1000;
                    wmcVar.b = j16;
                    wmcVar.r = j16 - j15;
                    wmcVar.u = kgbVar.P;
                    wmcVar.t = kgbVar.Y;
                    wmcVar.q = (long) xz6.d(i15 / 1000.0f, r, 8.0f, r2[5]);
                    wmcVar.q = Math.max(kgbVar.L.length(), wmcVar.q);
                    wmcVar.A = kgbVar.a1;
                    File file6 = kgbVar.Q0;
                    wmcVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                wmcVar.R = kgbVar.a;
                wmcVar.T = kgbVar.z0;
                wmcVar.S = kgbVar.y0;
                wmcVar.c = -1L;
                nt6 nt6Var2 = kgbVar.m0;
                if (nt6Var2 != null) {
                    nt6Var = nt6Var2.clone();
                    wmcVar.H = nt6Var;
                } else {
                    nt6Var = new nt6();
                    wmcVar.H = nt6Var;
                }
                nt6Var.B = new Matrix();
                wmcVar.H.B.set(kgbVar.n0);
                wmcVar.G = kgbVar.T0;
                wmcVar.P = Integer.valueOf(kgbVar.A0);
                wmcVar.Q = Integer.valueOf(kgbVar.B0);
                wmcVar.U = true;
                wmcVar.K = kgbVar.d1;
                wmcVar.a0.clear();
                if (kgbVar.v() && !kgbVar.Y) {
                    ArrayList arrayList9 = wmcVar.M;
                    int size3 = arrayList9.size();
                    int i16 = 0;
                    while (i16 < size3) {
                        Object obj3 = arrayList9.get(i16);
                        i16++;
                        vmc vmcVar4 = (vmc) obj3;
                        if (vmcVar4.b && vmcVar4.e > 0.0f && !vmcVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(vmcVar4.d);
                            mixedSoundInfo.volume = vmcVar4.e;
                            float f9 = vmcVar4.j;
                            float f10 = vmcVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = vmcVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((vmcVar4.k - f9) * f10)) * 1000;
                            wmcVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = kgbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = kgbVar.u0;
                    float f11 = kgbVar.s0;
                    float f12 = kgbVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (kgbVar.K) {
                        long j18 = ((long) (kgbVar.r0 - (kgbVar.Z * kgbVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((kgbVar.t0 - f11) * f12)) * 1000;
                    wmcVar.a0.add(mixedSoundInfo2);
                }
                String str4 = kgbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = kgbVar.G;
                    float f13 = kgbVar.E;
                    float f14 = kgbVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (kgbVar.K) {
                        long j21 = ((long) (kgbVar.D - (kgbVar.Z * kgbVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((kgbVar.F - f13) * f14)) * 1000;
                    wmcVar.a0.add(mixedSoundInfo3);
                }
                xkcVar2.a(wmcVar);
                return;
            case 11:
                xsb xsbVar = (xsb) this.b;
                ce ceVar = (ce) this.e;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                try {
                    ceVar.dismiss();
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    li7.s1(xsbVar.d).K3(0);
                    return;
                }
                if (tL_error6 == null || tL_error6.code != -1000) {
                    String M0 = jh6.M0(2131751064, null);
                    if (tL_error6 != null) {
                        StringBuilder l = j10.l(M0, "\n");
                        l.append(tL_error6.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xsbVar.getContext());
                    String M02 = jh6.M0(R.string.AppName, null);
                    ce ceVar2 = alertDialog$Builder.a;
                    ceVar2.S = M02;
                    ceVar2.U = M0;
                    j10.u(null, 2131747489, alertDialog$Builder, null);
                    return;
                }
                return;
            case 12:
                TLObject tLObject7 = (TLObject) this.d;
                hwb hwbVar = (hwb) this.b;
                iwb iwbVar = (iwb) this.c;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                jwb.A--;
                if (tLObject7 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject7;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (hwbVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (hwbVar != null) {
                                hwbVar.r = tL_theme2;
                            } else {
                                iwbVar.G = tL_theme2;
                                iwbVar.H = false;
                                iwbVar.h0 = null;
                                iwbVar.i0 = null;
                                ru7.f(iwbVar.F).a(iwbVar, ru7.a2);
                                ru7.f(iwbVar.F).a(iwbVar, ru7.b2);
                                gf4 H = gf4.H(iwbVar.F);
                                TLRPC.TL_theme tL_theme3 = iwbVar.G;
                                H.Z(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (iwb.a(hwbVar, themeSettings)) {
                            z = false;
                        } else {
                            iwb.g(hwbVar, themeSettings);
                            iwb iwbVar2 = jwb.I;
                            if (iwbVar2 == iwbVar && iwbVar2.Z == hwbVar.a) {
                                jwb.t1(false, false);
                                jwb.J(a.b, false);
                                iwb iwbVar3 = jwb.I;
                                jwb.K1(iwbVar3, jwb.J == iwbVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        hwbVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r12 = z;
                    }
                    if (jwb.A != 0) {
                        jwb.B = (int) (System.currentTimeMillis() / 1000);
                        jwb.y1(r12, false);
                        return;
                    }
                    return;
                }
                r12 = false;
                if (jwb.A != 0) {
                }
                break;
            case 13:
                ((r71) this.b).a(jwb.S0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 14:
                b6c b6cVar = (b6c) this.b;
                TLObject tLObject8 = (TLObject) this.d;
                String str5 = (String) this.c;
                ce ceVar3 = (ce) this.e;
                f6c f6cVar = b6cVar.a;
                if (tLObject8 != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject8;
                    for (int i17 = 0; i17 < updates.updates.size(); i17++) {
                        if (updates.updates.get(i17) instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i17);
                            TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                            tL_messageActionTopicCreate.title = str5;
                            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                            tL_messageService.action = tL_messageActionTopicCreate;
                            tL_messageService.peer_id = f6cVar.getMessagesController().y1(f6cVar.a);
                            tL_messageService.dialog_id = f6cVar.a;
                            tL_messageService.id = tL_updateMessageID.id;
                            tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                            ArrayList arrayList10 = new ArrayList();
                            i2 = ((e) f6cVar).currentAccount;
                            arrayList10.add(new ca7(i2, tL_messageService, false, false));
                            TLRPC.Chat M03 = f6cVar.getMessagesController().M0(Long.valueOf(-f6cVar.a));
                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                            tL_forumTopic.id = tL_updateMessageID.id;
                            long j23 = f6cVar.b;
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
                            tL_forumTopic.from_id = f6cVar.getMessagesController().y1(f6cVar.getUserConfig().n);
                            tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                            tL_forumTopic.icon_color = f6cVar.F;
                            hw1 hw1Var = f6cVar.E;
                            if (hw1Var != null) {
                                hw1Var.hb();
                                hw1Var.lb();
                                hw1Var.Qb(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                hw1Var.c = true;
                                hw1Var.O6();
                                hw1Var.zd(true);
                                hw1Var.p1.n(true);
                                hw1Var.Fd();
                                hw1Var.g2.setCurrentTopic(hw1Var.c());
                                hw1Var.Cd(true);
                                hw1Var.Rc(true);
                                hw1Var.E7(true);
                                hw1Var.I4(true, true);
                                hw1Var.ab();
                                f6cVar.getMessagesController().j4.q(f6cVar.a, tL_forumTopic, true);
                                f6cVar.finishFragment();
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -f6cVar.a);
                                bundle.putInt("message_id", 1);
                                bundle.putInt("unread_count", 0);
                                bundle.putBoolean("historyPreloaded", false);
                                hw1 hw1Var2 = new hw1(bundle);
                                hw1Var2.Qb(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                hw1Var2.c = true;
                                f6cVar.getMessagesController().j4.q(f6cVar.a, tL_forumTopic, true);
                                f6cVar.presentFragment(hw1Var2);
                            }
                        }
                    }
                }
                ceVar3.dismiss();
                return;
            case 15:
                a();
                return;
            case 16:
                hdc hdcVar = (hdc) this.b;
                ca7 ca7Var = (ca7) this.c;
                e31 e31Var = (e31) this.d;
                yq2 yq2Var = (yq2) this.e;
                ca7Var.k.originalLanguage = "und";
                hdcVar.getMessagesStorage().a2(e31Var.a, ca7Var.k);
                hdcVar.M.remove(e31Var);
                yq2Var.a("und");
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
                ((hzc) this.b).H0((LinearLayout) this.c, (c) this.d, (uz5) this.e);
                return;
        }
    }

    public /* synthetic */ p0b(qjc qjcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 22;
        this.b = qjcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ p0b(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 24;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public /* synthetic */ p0b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ p0b(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ p0b(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public /* synthetic */ p0b(TLObject tLObject, hwb hwbVar, iwb iwbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = hwbVar;
        this.c = iwbVar;
        this.e = tL_theme;
    }
}
