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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l9a implements k21, NativeLifecycleLock.NativePointerRunnable, baa, we, u57, QuickAckDelegate, vs7, jo9, ny2, rk7, ko9, wy8, qc9, hl6, lo9, c1c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l9a(r39 r39Var, af4 af4Var, xe4 xe4Var) {
        this.a = (byte) 21;
        this.b = r39Var;
        this.c = xe4Var;
    }

    @Override // jo9
    public final boolean G(View view) {
        byte b = this.a;
        return false;
    }

    @Override // wy8
    public final void a(TLRPC.MessageMedia messageMedia) {
        kec kecVar = (kec) this.b;
        yx1 yx1Var = (yx1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = kecVar.K.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        kecVar.K.k.media = messageMedia;
        yx1Var.getSendMessagesHelper().s(kecVar.K, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // ny2
    public final void accept(Object obj) {
        uyb uybVar = (uyb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        r93 r93Var = (r93) obj;
        tyb tybVar = new tyb(r93Var.b, ho2.u(r93Var.a, r93Var.c));
        uybVar.c.add(tybVar);
        long j = r93Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = uybVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            uybVar.g(tybVar);
        }
    }

    @Override // baa
    public final Object apply(Object obj) {
        daa daaVar = (daa) this.b;
        nd0 nd0Var = (nd0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        mc0 mc0Var = daaVar.d;
        ArrayList e = daaVar.e(sQLiteDatabase, nd0Var, mc0Var.b);
        for (v39 v39Var : v39.values()) {
            if (v39Var != nd0Var.c) {
                int size = mc0Var.b - e.size();
                if (size <= 0) {
                    break;
                }
                e.addAll(daaVar.e(sQLiteDatabase, nd0Var.b(v39Var), size));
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
                set.add(new caa(query.getString(1), query.getString(2)));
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
                for (caa caaVar : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(caaVar.a, caaVar.b);
                }
                listIterator.set(new ad0(j2, ad0Var.b, c.b()));
            }
        }
        return e;
    }

    @Override // u57
    public final void c(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((t57) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = u24.c(((t57) arrayList.get(i)).a);
                    if (u24.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // k21
    public final void cancel() {
        s9a s9aVar = (s9a) this.b;
        s9aVar.b.removeCallbacks((k9a) this.c);
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        imc imcVar;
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
                    j8c j8cVar = (j8c) g0Var.e.get(i);
                    if (j8cVar.a >= 100 && !j8cVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = xo6.M0(2131747359, "OpenInEditor");
                        String M02 = xo6.M0(2131744979, "ShareTheme");
                        TLRPC.TL_theme tL_theme = j8cVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (tL_theme == null || !tL_theme.creator) ? null : xo6.M0(2131743591, "ThemeSetUrl"), xo6.M0(2131751409, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        h06 h06Var = new h06(f0Var, j8cVar, g0Var, b2);
                        ef efVar = alertDialog$Builder.a;
                        efVar.T = charSequenceArr;
                        efVar.U = iArr;
                        efVar.Q = h06Var;
                        themeActivity.showDialog(efVar);
                        efVar.m(efVar.O0.size() - 1, l8c.v0(null, l8c.k7, false), l8c.v0(null, l8c.j7, false));
                        break;
                    }
                }
                break;
            default:
                av1 av1Var = (av1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((flc) ((jlc) obj2).s.c.get(i)).a;
                if (tL_forumTopic != null && (imcVar = av1Var.a.k2) != null && imcVar.l(tL_forumTopic, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // jo9
    public final void f(float f, float f2, int i, View view) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                rtb rtbVar = (rtb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = rtbVar.P;
                mv6 mv6Var = rtbVar.b;
                ltb ltbVar = rtbVar.y;
                HashMap hashMap = rtbVar.d;
                ArrayList arrayList3 = rtbVar.c;
                wtb wtbVar = rtbVar.d0;
                zz0 zz0Var = wtbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    htb htbVar = (htb) arrayList2.get(i);
                    int i2 = htbVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            if (i2 == 9) {
                                byte b2 = htbVar.q;
                                if (b2 != 0) {
                                    if (b2 != 1) {
                                        if (b2 != 5) {
                                            if (b2 == 6) {
                                                wtbVar.z1 = false;
                                                rtbVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = rtbVar.getContext();
                                            int i4 = wtb.W1;
                                            ef efVar = new ef(3, wtbVar.K0, context2);
                                            efVar.r(500L);
                                            TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = new TLMethod_phone_getGroupCallStreamRtmpUrl();
                                            tLMethod_phone_getGroupCallStreamRtmpUrl.live_story = true;
                                            TLRPC.InputPeer inputPeer = wtbVar.l1;
                                            if (inputPeer == null) {
                                                inputPeer = new TLRPC.TL_inputPeerSelf();
                                            }
                                            tLMethod_phone_getGroupCallStreamRtmpUrl.peer = inputPeer;
                                            ConnectionsManager.getInstance(wtbVar.a).sendRequest(tLMethod_phone_getGroupCallStreamRtmpUrl, new zi8((Object) rtbVar, (Object) efVar, (Object) tLMethod_phone_getGroupCallStreamRtmpUrl, (byte) 28));
                                            break;
                                        }
                                    } else {
                                        TLRPC.InputPeer inputPeer2 = wtbVar.l1;
                                        long m = inputPeer2 != null ? km3.m(inputPeer2) : hwc.h(wtbVar.a).e();
                                        int i5 = wtb.W1;
                                        g76 I = g76.I(rtbVar, wtbVar.K0, view);
                                        I.b(R.drawable.msg_addfolder, xo6.M0(2131744235, null), new yx9(rtbVar, m, (byte) 10), false);
                                        I.k();
                                        g76.e(I, pq7.v1(wtbVar.a).R1().A(m, true), wtbVar.t1, false, null, new vh9(rtbVar, I, (byte) 23));
                                        I.c0();
                                        break;
                                    }
                                } else {
                                    bub bubVar = wtbVar.V1;
                                    if (bubVar != null) {
                                        bubVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof c5c) {
                            c5c c5cVar = (c5c) view;
                            c5cVar.setChecked(!c5cVar.d());
                            htbVar.k = c5cVar.d();
                            byte b3 = htbVar.c;
                            if (b3 != 0) {
                                if (b3 != 1) {
                                    if (b3 == 2) {
                                        wtbVar.u1 = c5cVar.d();
                                        rtbVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = c5cVar.d();
                                    wtbVar.w1 = d;
                                    boolean z = wtbVar.l1 instanceof TLRPC.TL_inputPeerChannel;
                                    h8c h8cVar = wtbVar.K0;
                                    if (d) {
                                        w51 G = new d61(zz0Var, h8cVar).G(R.raw.msg_story_keep, 4, xo6.M0(z ? 2131744154 : 2131744118, null));
                                        G.j = 5000;
                                        G.k(true);
                                    } else {
                                        w51 G2 = new d61(zz0Var, h8cVar).G(R.raw.fire_on, 4, xo6.M0(z ? 2131744155 : 2131744132, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    }
                                    rtbVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = c5cVar.d();
                                wtbVar.v1 = d2;
                                r11 = wtbVar.G1 == 4 ? (byte) 1 : (byte) 0;
                                h8c h8cVar2 = wtbVar.K0;
                                if (!d2) {
                                    w51 G3 = new d61(zz0Var, h8cVar2).G(R.raw.passcode_lock_close, 4, xo6.M0(r11 != 0 ? 2131744130 : 2131744131, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                    break;
                                } else {
                                    w51 G4 = new d61(zz0Var, h8cVar2).G(R.raw.ic_save_to_gallery, 4, xo6.M0(r11 != 0 ? 2131744116 : 2131744117, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!htbVar.n || !wtbVar.y1) {
                        byte b4 = htbVar.i;
                        if (b4 != 1) {
                            if (b4 != 3) {
                                if (b4 != 2) {
                                    if (b4 != 4) {
                                        if (b4 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            wtbVar.G1 = htbVar.i;
                                            ltbVar.d.a();
                                        } else {
                                            TLRPC.Chat chat = htbVar.h;
                                            if (chat != null) {
                                                long j = chat.id;
                                                int i6 = wtb.W1;
                                                if (wtbVar.F0(chat) > 200) {
                                                    try {
                                                        rtbVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wtbVar.K0, rtbVar.getContext());
                                                    String M0 = xo6.M0(2131749033, null);
                                                    ef efVar2 = alertDialog$Builder.a;
                                                    efVar2.V = M0;
                                                    efVar2.X = xo6.M0(2131749032, null);
                                                    y50.v(null, 2131747393, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            mv6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    rtbVar.j(true);
                                                } else {
                                                    TLRPC.Chat N0 = pq7.v1(wtbVar.a).N0(Long.valueOf(j));
                                                    TLRPC.ChatFull O0 = pq7.v1(wtbVar.a).O0(j);
                                                    if (O0 == null || (chatParticipants = O0.participants) == null || (arrayList = chatParticipants.participants) == null || arrayList.isEmpty() || O0.participants.participants.size() < O0.participants_count - 1) {
                                                        ef efVar3 = rtbVar.K;
                                                        if (efVar3 != null) {
                                                            efVar3.dismiss();
                                                            rtbVar.K = null;
                                                        }
                                                        rtbVar.L = j;
                                                        ef efVar4 = new ef(3, wtbVar.K0, rtbVar.getContext());
                                                        rtbVar.K = efVar4;
                                                        efVar4.r(50L);
                                                        et7 a0 = et7.a0(wtbVar.a);
                                                        a0.a.b(new ti9(rtbVar, N0, a0, j));
                                                    } else {
                                                        rtbVar.e(j, O0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(rtbVar.M)) {
                                                        ltbVar.setText("");
                                                        rtbVar.M = null;
                                                        rtbVar.h(false);
                                                    }
                                                }
                                            } else {
                                                TLRPC.User user = htbVar.g;
                                                if (user != null) {
                                                    if (rtbVar.a == 0) {
                                                        wtbVar.G1 = 0;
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
                                                        mv6Var.k(j2, Boolean.FALSE);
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
                                                        if (!TextUtils.isEmpty(rtbVar.M)) {
                                                            ltbVar.setText("");
                                                            rtbVar.M = null;
                                                            rtbVar.h(false);
                                                        }
                                                        mv6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    rtbVar.j(true);
                                                }
                                            }
                                        }
                                        rtbVar.g(true);
                                        rtbVar.f(true);
                                        ltbVar.P = true;
                                        break;
                                    } else {
                                        if (wtbVar.G1 == 4) {
                                            wtbVar.F1 = 4;
                                            wtbVar.k1.E(1);
                                        }
                                        wtbVar.G1 = 4;
                                        rtbVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (wtbVar.G1 == 2) {
                                        wtbVar.F1 = 2;
                                        wtbVar.k1.E(1);
                                    }
                                    wtbVar.G1 = 2;
                                    rtbVar.g(true);
                                    break;
                                }
                            } else {
                                if (wtbVar.G1 == 3 || (wtbVar.q1.isEmpty() && wtbVar.r1.isEmpty())) {
                                    wtbVar.F1 = 3;
                                    wtbVar.k1.E(1);
                                }
                                wtbVar.G1 = 3;
                                rtbVar.g(true);
                                break;
                            }
                        } else {
                            if (wtbVar.G1 == 1 || wtbVar.D0().isEmpty()) {
                                wtbVar.F1 = 1;
                                wtbVar.k1.E(1);
                            }
                            wtbVar.G1 = 1;
                            rtbVar.g(true);
                            break;
                        }
                    } else {
                        new dtb(context, wtbVar.a, wtbVar.D1, wtbVar.l1, new jtb(rtbVar, r11), wtbVar.K0).show();
                        break;
                    }
                }
                break;
            case 13:
                ((ThemeActivity) obj2).H0((Context) obj, view, i, f);
                break;
            default:
                iyc iycVar = (iyc) obj;
                htc G5 = ((yuc) obj2).j3.G(i);
                if (G5 != null) {
                    iycVar.m(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    @Override // qc9
    public final void h(v58 v58Var) {
        tkc tkcVar = (tkc) this.b;
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
        wkc wkcVar = tkcVar.a;
        wkcVar.e.add(Integer.valueOf(tL_forumTopic.id));
        wkcVar.h0();
    }

    @Override // hl6
    public final void invoke(Object obj) {
        r39 r39Var = (r39) this.b;
        xe4 xe4Var = (xe4) this.c;
        n5a n5aVar = (n5a) obj;
        ((ync) r39Var.b).p.getClass();
        n5aVar.getClass();
        tk4.g(xe4Var, true);
        n5aVar.b.countDown();
    }

    @Override // c1c
    public final Object n() {
        byte b = this.a;
        Object obj = this.c;
        vc0 vc0Var = (vc0) this.b;
        switch (b) {
            case 25:
                Iterable iterable = (Iterable) obj;
                daa daaVar = (daa) vc0Var.c;
                daaVar.getClass();
                if (iterable.iterator().hasNext()) {
                    daaVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(daa.j(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((daa) vc0Var.i).f(((Integer) r2.getValue()).intValue(), mr6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vs7
    public final void p(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                a2b a2bVar = (a2b) obj2;
                e eVar = a2bVar.k1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((f38) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(j38.L2, Long.valueOf(a2bVar.c1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().g5(false);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                qkc qkcVar = ((ckc) obj2).b;
                qkcVar.getNotificationCenter().n(qkcVar, 4);
                qkcVar.getNotificationCenter().k(4, new Object[0]);
                qkcVar.finishFragment();
                qkcVar.getNotificationCenter().k(j38.L2, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                break;
        }
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        eqa eqaVar = (eqa) this.b;
        TLRPC.Message message = (TLRPC.Message) this.c;
        cn.g3(new eoa(eqaVar, message, message.id, (byte) 1));
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        boolean z;
        hx5 hx5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                np3 np3Var = (np3) obj2;
                np3Var.getClass();
                efVar.dismiss();
                np3Var.P0.getDownloadController().j((ArrayList) obj);
                np3Var.R(false);
                break;
            case 6:
                nka nkaVar = (nka) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    nkaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    kl8 kl8Var = new kl8((Object) nkaVar, (Object) user, (Object) twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.c0 = (byte) 0;
                    twoStepVerificationActivity.e0 = kl8Var;
                    T.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 9:
                ((Runnable) obj2).run();
                TLMethod_stickers_deleteStickerSet tLMethod_stickers_deleteStickerSet = new TLMethod_stickers_deleteStickerSet();
                tLMethod_stickers_deleteStickerSet.stickerset = x57.c0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(hwc.w0).sendRequest(tLMethod_stickers_deleteStickerSet, new lj2((byte) 9));
                break;
            case 12:
                ((ThemeActivity) obj2).G0((rpb) obj);
                break;
            case 16:
                f0 f0Var = (f0) obj2;
                k8c k8cVar = (k8c) obj;
                f0Var.getClass();
                pq7.v1(k8cVar.I).N4(k8cVar, null, k8cVar == l8c.J, true);
                HashMap hashMap = l8c.H;
                if (k8cVar.b == null) {
                    z = false;
                } else {
                    if (l8c.I == k8cVar) {
                        l8c.q(l8c.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (k8cVar == l8c.J) {
                        l8c.J = (k8c) hashMap.get("Dark Blue");
                    }
                    k8cVar.s();
                    l8c.G.remove(k8cVar);
                    hashMap.remove(k8cVar.a);
                    g8c g8cVar = k8cVar.m0;
                    if (g8cVar != null) {
                        g8cVar.a();
                    }
                    l8c.F.remove(k8cVar);
                    new File(k8cVar.b).delete();
                    l8c.x1(true, false);
                }
                if (z) {
                    hx5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) hx5Var).W(true, true);
                }
                j38.e().k(j38.x4, new Object[0]);
                break;
            case 22:
                ((usc) obj2).A0((byte[]) obj);
                break;
            case 27:
                r7d r7dVar = (r7d) obj2;
                ((boolean[]) obj)[0] = true;
                r7dVar.s0 = 17;
                Intent intent = new Intent(r7dVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", r7dVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", r7dVar.a);
                try {
                    r7dVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    tk4.g(th, true);
                    return;
                }
            case 28:
                Activity activity = (Activity) obj2;
                Intent intent2 = new Intent(activity, (Class<?>) LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent2);
                break;
            default:
                efVar.dismiss();
                pgd pgdVar = new pgd();
                pgdVar.r = !((Boolean) obj).booleanValue();
                ((wgd) obj2).presentFragment(pgdVar);
                break;
        }
    }

    public /* synthetic */ l9a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        ((RtpReceiver) this.b).lambda$SetObserver$4((RtpReceiver.Observer) this.c, j);
    }

    @Override // lo9
    public final void e() {
    }

    @Override // qc9
    public final void i() {
    }

    @Override // lo9
    public final void j(float f) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void g(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override // lo9
    public final boolean f(float f, float f2, int i, View view) {
        yuc yucVar = (yuc) this.b;
        jyc jycVar = (jyc) this.c;
        htc G = yucVar.j3.G(i);
        if (G == null) {
            return false;
        }
        return jycVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
