// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.QuickAckDelegate;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.tlgen.TLMethod_stickers_deleteStickerSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class l8a implements i21, NativeLifecycleLock.NativePointerRunnable, b9a, we, f57, QuickAckDelegate, hs7, jn9, ly2, ck7, kn9, wx8, rb9, fl6, ln9, vzb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l8a(r29 r29Var, ye4 ye4Var, ve4 ve4Var) {
        this.a = (byte) 21;
        this.b = r29Var;
        this.c = ve4Var;
    }

    @Override // jn9
    public final boolean G(View view) {
        byte b = this.a;
        return false;
    }

    @Override // wx8
    public final void a(TLRPC.MessageMedia messageMedia) {
        adc adcVar = (adc) this.b;
        wx1 wx1Var = (wx1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = adcVar.K.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        adcVar.K.k.media = messageMedia;
        wx1Var.getSendMessagesHelper().s(adcVar.K, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // ly2
    public final void accept(Object obj) {
        pxb pxbVar = (pxb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        p93 p93Var = (p93) obj;
        oxb oxbVar = new oxb(p93Var.b, fo2.u(p93Var.a, p93Var.c));
        pxbVar.c.add(oxbVar);
        long j = p93Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = pxbVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            pxbVar.g(oxbVar);
        }
    }

    @Override // b9a
    public final Object apply(Object obj) {
        d9a d9aVar = (d9a) this.b;
        nd0 nd0Var = (nd0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        mc0 mc0Var = d9aVar.d;
        ArrayList e = d9aVar.e(sQLiteDatabase, nd0Var, mc0Var.b);
        for (v29 v29Var : v29.values()) {
            if (v29Var != nd0Var.c) {
                int size = mc0Var.b - e.size();
                if (size <= 0) {
                    break;
                }
                e.addAll(d9aVar.e(sQLiteDatabase, nd0Var.b(v29Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < e.size(); i++) {
            sb.append(((ad0) e.get(i)).a);
            if (i < e.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (query.moveToNext()) {
            try {
                long j = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j), set);
                }
                set.add(new c9a(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = e.listIterator();
        while (listIterator.hasNext()) {
            ad0 ad0Var = (ad0) listIterator.next();
            long j2 = ad0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                kc0 c = ad0Var.c.c();
                for (c9a c9aVar : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(c9aVar.a, c9aVar.b);
                }
                listIterator.set(new ad0(j2, ad0Var.b, c.b()));
            }
        }
        return e;
    }

    @Override // f57
    public final void c(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((e57) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = s24.c(((e57) arrayList.get(i)).a);
                    if (s24.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // i21
    public final void cancel() {
        s8a s8aVar = (s8a) this.b;
        s8aVar.b.removeCallbacks((k8a) this.c);
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        ykc ykcVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b2 = 1;
        switch (b) {
            case 15:
                f0 f0Var = (f0) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (i >= 0 && i < g0Var.e.size()) {
                    b7c b7cVar = (b7c) g0Var.e.get(i);
                    if (b7cVar.a >= 100 && !b7cVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = uo6.M0(2131747362, "OpenInEditor");
                        String M02 = uo6.M0(2131744982, "ShareTheme");
                        TLRPC.TL_theme tL_theme = b7cVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (tL_theme == null || !tL_theme.creator) ? null : uo6.M0(2131743594, "ThemeSetUrl"), uo6.M0(2131751409, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        d06 d06Var = new d06(f0Var, b7cVar, g0Var, b2);
                        ef efVar = alertDialog$Builder.a;
                        efVar.T = charSequenceArr;
                        efVar.U = iArr;
                        efVar.Q = d06Var;
                        themeActivity.showDialog(efVar);
                        efVar.m(efVar.O0.size() - 1, d7c.v0(null, d7c.k7, false), d7c.v0(null, d7c.j7, false));
                        break;
                    }
                }
                break;
            default:
                yu1 yu1Var = (yu1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((vjc) ((zjc) obj2).s.c.get(i)).a;
                if (tL_forumTopic != null && (ykcVar = yu1Var.a.k2) != null && ykcVar.l(tL_forumTopic, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // jn9
    public final void f(float f, float f2, int i, View view) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                ssb ssbVar = (ssb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = ssbVar.P;
                jv6 jv6Var = ssbVar.b;
                msb msbVar = ssbVar.y;
                HashMap hashMap = ssbVar.d;
                ArrayList arrayList3 = ssbVar.c;
                ysb ysbVar = ssbVar.d0;
                yz0 yz0Var = ysbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    isb isbVar = (isb) arrayList2.get(i);
                    int i2 = isbVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            byte b2 = 9;
                            if (i2 == 9) {
                                byte b3 = isbVar.q;
                                if (b3 != 0) {
                                    if (b3 != 1) {
                                        if (b3 != 5) {
                                            if (b3 == 6) {
                                                ysbVar.z1 = false;
                                                ssbVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = ssbVar.getContext();
                                            int i4 = ysb.W1;
                                            ef efVar = new ef(3, ysbVar.K0, context2);
                                            efVar.r(500L);
                                            TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = new TLMethod_phone_getGroupCallStreamRtmpUrl();
                                            tLMethod_phone_getGroupCallStreamRtmpUrl.live_story = true;
                                            TLRPC.InputPeer inputPeer = ysbVar.l1;
                                            if (inputPeer == null) {
                                                inputPeer = new TLRPC.TL_inputPeerSelf();
                                            }
                                            tLMethod_phone_getGroupCallStreamRtmpUrl.peer = inputPeer;
                                            ConnectionsManager.getInstance(ysbVar.a).sendRequest(tLMethod_phone_getGroupCallStreamRtmpUrl, new q39(ssbVar, efVar, tLMethod_phone_getGroupCallStreamRtmpUrl, (byte) 25));
                                            break;
                                        }
                                    } else {
                                        TLRPC.InputPeer inputPeer2 = ysbVar.l1;
                                        long m = inputPeer2 != null ? im3.m(inputPeer2) : yuc.h(ysbVar.a).e();
                                        int i5 = ysb.W1;
                                        d76 I = d76.I(ssbVar, ysbVar.K0, view);
                                        I.b(R.drawable.msg_addfolder, uo6.M0(2131744238, null), new t5a(ssbVar, m, b2), false);
                                        I.k();
                                        d76.e(I, cq7.w1(ysbVar.a).S1().A(m, true), ysbVar.t1, false, null, new ut9(ssbVar, I, (byte) 22));
                                        I.c0();
                                        break;
                                    }
                                } else {
                                    dtb dtbVar = ysbVar.V1;
                                    if (dtbVar != null) {
                                        dtbVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof w3c) {
                            w3c w3cVar = (w3c) view;
                            w3cVar.setChecked(!w3cVar.d());
                            isbVar.k = w3cVar.d();
                            byte b4 = isbVar.c;
                            if (b4 != 0) {
                                if (b4 != 1) {
                                    if (b4 == 2) {
                                        ysbVar.u1 = w3cVar.d();
                                        ssbVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = w3cVar.d();
                                    ysbVar.w1 = d;
                                    boolean z = ysbVar.l1 instanceof TLRPC.TL_inputPeerChannel;
                                    z6c z6cVar = ysbVar.K0;
                                    if (d) {
                                        u51 G = new b61(yz0Var, z6cVar).G(R.raw.msg_story_keep, 4, uo6.M0(z ? 2131744157 : 2131744121, null));
                                        G.j = 5000;
                                        G.k(true);
                                    } else {
                                        u51 G2 = new b61(yz0Var, z6cVar).G(R.raw.fire_on, 4, uo6.M0(z ? 2131744158 : 2131744135, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    }
                                    ssbVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = w3cVar.d();
                                ysbVar.v1 = d2;
                                r11 = ysbVar.G1 == 4 ? (byte) 1 : (byte) 0;
                                z6c z6cVar2 = ysbVar.K0;
                                if (!d2) {
                                    u51 G3 = new b61(yz0Var, z6cVar2).G(R.raw.passcode_lock_close, 4, uo6.M0(r11 != 0 ? 2131744133 : 2131744134, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                    break;
                                } else {
                                    u51 G4 = new b61(yz0Var, z6cVar2).G(R.raw.ic_save_to_gallery, 4, uo6.M0(r11 != 0 ? 2131744119 : 2131744120, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!isbVar.n || !ysbVar.y1) {
                        byte b5 = isbVar.i;
                        if (b5 != 1) {
                            if (b5 != 3) {
                                if (b5 != 2) {
                                    if (b5 != 4) {
                                        if (b5 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            ysbVar.G1 = isbVar.i;
                                            msbVar.d.a();
                                        } else {
                                            TLRPC.Chat chat = isbVar.h;
                                            if (chat != null) {
                                                long j = chat.id;
                                                int i6 = ysb.W1;
                                                if (ysbVar.F0(chat) > 200) {
                                                    try {
                                                        ssbVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar.K0, ssbVar.getContext());
                                                    String M0 = uo6.M0(2131749036, null);
                                                    ef efVar2 = alertDialog$Builder.a;
                                                    efVar2.V = M0;
                                                    efVar2.X = uo6.M0(2131749035, null);
                                                    y50.v(null, 2131747396, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            jv6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    ssbVar.j(true);
                                                } else {
                                                    TLRPC.Chat O0 = cq7.w1(ysbVar.a).O0(Long.valueOf(j));
                                                    TLRPC.ChatFull P0 = cq7.w1(ysbVar.a).P0(j);
                                                    if (P0 == null || (chatParticipants = P0.participants) == null || (arrayList = chatParticipants.participants) == null || arrayList.isEmpty() || P0.participants.participants.size() < P0.participants_count - 1) {
                                                        ef efVar3 = ssbVar.K;
                                                        if (efVar3 != null) {
                                                            efVar3.dismiss();
                                                            ssbVar.K = null;
                                                        }
                                                        ssbVar.L = j;
                                                        ef efVar4 = new ef(3, ysbVar.K0, ssbVar.getContext());
                                                        ssbVar.K = efVar4;
                                                        efVar4.r(50L);
                                                        qs7 a0 = qs7.a0(ysbVar.a);
                                                        a0.a.b(new th9(ssbVar, O0, a0, j));
                                                    } else {
                                                        ssbVar.e(j, P0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(ssbVar.M)) {
                                                        msbVar.setText("");
                                                        ssbVar.M = null;
                                                        ssbVar.h(false);
                                                    }
                                                }
                                            } else {
                                                TLRPC.User user = isbVar.g;
                                                if (user != null) {
                                                    if (ssbVar.a == 0) {
                                                        ysbVar.G1 = 0;
                                                    }
                                                    long j2 = user.id;
                                                    HashSet hashSet = new HashSet(arrayList3);
                                                    if (arrayList3.contains(Long.valueOf(j2))) {
                                                        Iterator it = hashMap.entrySet().iterator();
                                                        while (it.hasNext()) {
                                                            Map.Entry entry = (Map.Entry) it.next();
                                                            if (((ArrayList) entry.getValue()).contains(Long.valueOf(j2))) {
                                                                it.remove();
                                                                hashSet.addAll((Collection) entry.getValue());
                                                            }
                                                        }
                                                        hashSet.remove(Long.valueOf(j2));
                                                        jv6Var.k(j2, Boolean.FALSE);
                                                    } else {
                                                        Iterator it2 = hashMap.entrySet().iterator();
                                                        while (it2.hasNext()) {
                                                            Map.Entry entry2 = (Map.Entry) it2.next();
                                                            if (((ArrayList) entry2.getValue()).contains(Long.valueOf(j2))) {
                                                                it2.remove();
                                                                hashSet.addAll((Collection) entry2.getValue());
                                                            }
                                                        }
                                                        hashSet.add(Long.valueOf(j2));
                                                        if (!TextUtils.isEmpty(ssbVar.M)) {
                                                            msbVar.setText("");
                                                            ssbVar.M = null;
                                                            ssbVar.h(false);
                                                        }
                                                        jv6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    ssbVar.j(true);
                                                }
                                            }
                                        }
                                        ssbVar.g(true);
                                        ssbVar.f(true);
                                        msbVar.P = true;
                                        break;
                                    } else {
                                        if (ysbVar.G1 == 4) {
                                            ysbVar.F1 = 4;
                                            ysbVar.k1.E(1);
                                        }
                                        ysbVar.G1 = 4;
                                        ssbVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (ysbVar.G1 == 2) {
                                        ysbVar.F1 = 2;
                                        ysbVar.k1.E(1);
                                    }
                                    ysbVar.G1 = 2;
                                    ssbVar.g(true);
                                    break;
                                }
                            } else {
                                if (ysbVar.G1 == 3 || (ysbVar.q1.isEmpty() && ysbVar.r1.isEmpty())) {
                                    ysbVar.F1 = 3;
                                    ysbVar.k1.E(1);
                                }
                                ysbVar.G1 = 3;
                                ssbVar.g(true);
                                break;
                            }
                        } else {
                            if (ysbVar.G1 == 1 || ysbVar.D0().isEmpty()) {
                                ysbVar.F1 = 1;
                                ysbVar.k1.E(1);
                            }
                            ysbVar.G1 = 1;
                            ssbVar.g(true);
                            break;
                        }
                    } else {
                        new esb(context, ysbVar.a, ysbVar.D1, ysbVar.l1, new ksb(ssbVar, r11), ysbVar.K0).show();
                        break;
                    }
                }
                break;
            case 13:
                ((ThemeActivity) obj2).H0((Context) obj, view, i, f);
                break;
            default:
                axc axcVar = (axc) obj;
                yrc G5 = ((ptc) obj2).j3.G(i);
                if (G5 != null) {
                    axcVar.m(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    @Override // rb9
    public final void h(h58 h58Var) {
        jjc jjcVar = (jjc) this.b;
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
        mjc mjcVar = jjcVar.a;
        mjcVar.e.add(Integer.valueOf(tL_forumTopic.id));
        mjcVar.h0();
    }

    @Override // fl6
    public final void invoke(Object obj) {
        r29 r29Var = (r29) this.b;
        ve4 ve4Var = (ve4) this.c;
        m4a m4aVar = (m4a) obj;
        ((qmc) r29Var.b).p.getClass();
        m4aVar.getClass();
        rk4.g(ve4Var, true);
        m4aVar.b.countDown();
    }

    @Override // vzb
    public final Object n() {
        byte b = this.a;
        Object obj = this.c;
        vc0 vc0Var = (vc0) this.b;
        switch (b) {
            case 25:
                Iterable iterable = (Iterable) obj;
                d9a d9aVar = (d9a) vc0Var.c;
                d9aVar.getClass();
                if (iterable.iterator().hasNext()) {
                    d9aVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(d9a.j(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((d9a) vc0Var.i).f(((Integer) r2.getValue()).intValue(), jr6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hs7
    public final void p(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                a1b a1bVar = (a1b) obj2;
                e eVar = a1bVar.k1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((r28) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(v28.L2, Long.valueOf(a1bVar.c1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().h5(false);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                gjc gjcVar = ((sic) obj2).b;
                gjcVar.getNotificationCenter().n(gjcVar, 4);
                gjcVar.getNotificationCenter().k(4, new Object[0]);
                gjcVar.finishFragment();
                gjcVar.getNotificationCenter().k(v28.L2, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                break;
        }
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        epa epaVar = (epa) this.b;
        TLRPC.Message message = (TLRPC.Message) this.c;
        cn.g3(new ena(epaVar, message, message.id, (byte) 1));
    }

    @Override // jn9
    public final void x(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        boolean z;
        dx5 dx5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                lp3 lp3Var = (lp3) obj2;
                lp3Var.getClass();
                efVar.dismiss();
                lp3Var.P0.getDownloadController().j((ArrayList) obj);
                lp3Var.R(false);
                break;
            case 6:
                mja mjaVar = (mja) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    mjaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    jk8 jk8Var = new jk8((Object) mjaVar, (Object) user, (Object) twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.c0 = (byte) 0;
                    twoStepVerificationActivity.e0 = jk8Var;
                    T.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 9:
                ((Runnable) obj2).run();
                TLMethod_stickers_deleteStickerSet tLMethod_stickers_deleteStickerSet = new TLMethod_stickers_deleteStickerSet();
                tLMethod_stickers_deleteStickerSet.stickerset = i57.c0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(yuc.w0).sendRequest(tLMethod_stickers_deleteStickerSet, new jj2((byte) 9));
                break;
            case 12:
                ((ThemeActivity) obj2).G0((epb) obj);
                break;
            case 16:
                f0 f0Var = (f0) obj2;
                c7c c7cVar = (c7c) obj;
                f0Var.getClass();
                cq7.w1(c7cVar.I).O4(c7cVar, null, c7cVar == d7c.J, true);
                HashMap hashMap = d7c.H;
                if (c7cVar.b == null) {
                    z = false;
                } else {
                    if (d7c.I == c7cVar) {
                        d7c.q(d7c.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (c7cVar == d7c.J) {
                        d7c.J = (c7c) hashMap.get("Dark Blue");
                    }
                    c7cVar.s();
                    d7c.G.remove(c7cVar);
                    hashMap.remove(c7cVar.a);
                    y6c y6cVar = c7cVar.m0;
                    if (y6cVar != null) {
                        y6cVar.a();
                    }
                    d7c.F.remove(c7cVar);
                    new File(c7cVar.b).delete();
                    d7c.x1(true, false);
                }
                if (z) {
                    dx5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) dx5Var).W(true, true);
                }
                v28.e().k(v28.x4, new Object[0]);
                break;
            case 22:
                ((lrc) obj2).A0((byte[]) obj);
                break;
            case 27:
                Runnable runnable = (Runnable) obj;
                wbc wbcVar = ((dwc) obj2).n;
                if (wbcVar != null) {
                    wbcVar.run();
                }
                runnable.run();
                break;
            case 28:
                h6d h6dVar = (h6d) obj2;
                ((boolean[]) obj)[0] = true;
                h6dVar.s0 = 17;
                Intent intent = new Intent(h6dVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", h6dVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", h6dVar.a);
                try {
                    h6dVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    rk4.g(th, true);
                    return;
                }
            default:
                Activity activity = (Activity) obj2;
                Intent intent2 = new Intent(activity, (Class<?>) LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent2);
                break;
        }
    }

    public /* synthetic */ l8a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        ((RtpReceiver) this.b).lambda$SetObserver$4((RtpReceiver.Observer) this.c, j);
    }

    @Override // ln9
    public final void e() {
    }

    @Override // rb9
    public final void i() {
    }

    @Override // ln9
    public final void j(float f) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void g(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override // ln9
    public final boolean f(float f, float f2, int i, View view) {
        ptc ptcVar = (ptc) this.b;
        bxc bxcVar = (bxc) this.c;
        yrc G = ptcVar.j3.G(i);
        if (G == null) {
            return false;
        }
        return bxcVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
