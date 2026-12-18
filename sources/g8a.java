// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.io.Serializable;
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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g8a implements NativeLifecycleLock.NativePointerRunnable, n8a, wd, i47, QuickAckDelegate, wvc, jr7, qm9, kx2, fj7, rm9, jx8, ya9, yj6, sm9, azb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g8a(d99 d99Var, wd4 wd4Var, td4 td4Var) {
        this.a = (byte) 21;
        this.b = d99Var;
        this.c = td4Var;
    }

    @Override // qm9
    public final boolean J(View view) {
        byte b = this.a;
        return false;
    }

    @Override // jx8
    public final void a(TLRPC.MessageMedia messageMedia) {
        ecc eccVar = (ecc) this.b;
        zw1 zw1Var = (zw1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = eccVar.K.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        eccVar.K.k.media = messageMedia;
        zw1Var.getSendMessagesHelper().s(eccVar.K, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // kx2
    public final void accept(Object obj) {
        twb twbVar = (twb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        n83 n83Var = (n83) obj;
        swb swbVar = new swb(n83Var.b, en2.s(n83Var.a, n83Var.c));
        twbVar.c.add(swbVar);
        long j = n83Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = twbVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            twbVar.g(swbVar);
        }
    }

    @Override // n8a
    public final Object apply(Object obj) {
        p8a p8aVar = (p8a) this.b;
        nc0 nc0Var = (nc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        mb0 mb0Var = p8aVar.d;
        ArrayList d = p8aVar.d(sQLiteDatabase, nc0Var, mb0Var.b);
        for (i29 i29Var : i29.values()) {
            if (i29Var != nc0Var.c) {
                int size = mb0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(p8aVar.d(sQLiteDatabase, nc0Var.b(i29Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < d.size(); i++) {
            sb.append(((ac0) d.get(i)).a);
            if (i < d.size() - 1) {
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
                set.add(new o8a(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d.listIterator();
        while (listIterator.hasNext()) {
            ac0 ac0Var = (ac0) listIterator.next();
            long j2 = ac0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                kb0 c = ac0Var.c.c();
                for (o8a o8aVar : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(o8aVar.a, o8aVar.b);
                }
                listIterator.set(new ac0(j2, ac0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override // i47
    public final void c(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((h47) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = m14.c(((h47) arrayList.get(i)).a);
                    if (m14.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        ekc ekcVar;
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
                    h6c h6cVar = (h6c) g0Var.e.get(i);
                    if (h6cVar.a >= 100 && !h6cVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = on6.M0(2131747403, "OpenInEditor");
                        String M02 = on6.M0(2131745024, "ShareTheme");
                        TLRPC.TL_theme tL_theme = h6cVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (tL_theme == null || !tL_theme.creator) ? null : on6.M0(2131743665, "ThemeSetUrl"), on6.M0(2131751445, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        az5 az5Var = new az5(f0Var, h6cVar, g0Var, b2);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.T = charSequenceArr;
                        eeVar.U = iArr;
                        eeVar.Q = az5Var;
                        themeActivity.showDialog(eeVar);
                        eeVar.m(eeVar.O0.size() - 1, j6c.v0(null, j6c.k7, false), j6c.v0(null, j6c.j7, false));
                        break;
                    }
                }
                break;
            default:
                cu1 cu1Var = (cu1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((bjc) ((fjc) obj2).s.c.get(i)).a;
                if (tL_forumTopic != null && (ekcVar = cu1Var.a.j2) != null && ekcVar.l(tL_forumTopic, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // qm9
    public final void f(float f, float f2, int i, View view) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                prb prbVar = (prb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = prbVar.P;
                cu6 cu6Var = prbVar.b;
                jrb jrbVar = prbVar.y;
                HashMap hashMap = prbVar.d;
                ArrayList arrayList3 = prbVar.c;
                urb urbVar = prbVar.d0;
                az0 az0Var = urbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    erb erbVar = (erb) arrayList2.get(i);
                    int i2 = erbVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            if (i2 == 9) {
                                byte b2 = erbVar.q;
                                if (b2 != 0) {
                                    if (b2 != 1) {
                                        if (b2 != 5) {
                                            if (b2 == 6) {
                                                urbVar.z1 = false;
                                                prbVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = prbVar.getContext();
                                            int i4 = urb.W1;
                                            ee eeVar = new ee(3, urbVar.K0, context2);
                                            eeVar.r(500L);
                                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                                            getgroupcallstreamrtmpurl.live_story = true;
                                            TLRPC.InputPeer inputPeer = urbVar.l1;
                                            if (inputPeer == null) {
                                                inputPeer = new TLRPC.TL_inputPeerSelf();
                                            }
                                            getgroupcallstreamrtmpurl.peer = inputPeer;
                                            ConnectionsManager.getInstance(urbVar.a).sendRequest(getgroupcallstreamrtmpurl, new nh8((Object) prbVar, (Object) eeVar, (Object) getgroupcallstreamrtmpurl, (byte) 28));
                                            break;
                                        }
                                    } else {
                                        TLRPC.InputPeer inputPeer2 = urbVar.l1;
                                        long m = inputPeer2 != null ? gl3.m(inputPeer2) : ztc.h(urbVar.a).e();
                                        int i5 = urb.W1;
                                        y56 I = y56.I(prbVar, urbVar.K0, view);
                                        I.b(R.drawable.msg_addfolder, on6.M0(2131744309, null), new hw9(prbVar, m, (byte) 10), false);
                                        I.k();
                                        y56.e(I, ep7.s1(urbVar.a).O1().A(m, true), urbVar.t1, false, null, new tv9(prbVar, I, (byte) 17));
                                        I.c0();
                                        break;
                                    }
                                } else {
                                    zrb zrbVar = urbVar.V1;
                                    if (zrbVar != null) {
                                        zrbVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof b3c) {
                            b3c b3cVar = (b3c) view;
                            b3cVar.setChecked(!b3cVar.d());
                            erbVar.k = b3cVar.d();
                            byte b3 = erbVar.c;
                            if (b3 != 0) {
                                if (b3 != 1) {
                                    if (b3 == 2) {
                                        urbVar.u1 = b3cVar.d();
                                        prbVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = b3cVar.d();
                                    urbVar.w1 = d;
                                    boolean z = urbVar.l1 instanceof TLRPC.TL_inputPeerChannel;
                                    f6c f6cVar = urbVar.K0;
                                    if (d) {
                                        w41 G = new d51(az0Var, f6cVar).G(R.raw.msg_story_keep, 4, on6.M0(z ? 2131744228 : 2131744192, null));
                                        G.j = 5000;
                                        G.k(true);
                                    } else {
                                        w41 G2 = new d51(az0Var, f6cVar).G(R.raw.fire_on, 4, on6.M0(z ? 2131744229 : 2131744206, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    }
                                    prbVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = b3cVar.d();
                                urbVar.v1 = d2;
                                r11 = urbVar.G1 == 4 ? (byte) 1 : (byte) 0;
                                f6c f6cVar2 = urbVar.K0;
                                if (!d2) {
                                    w41 G3 = new d51(az0Var, f6cVar2).G(R.raw.passcode_lock_close, 4, on6.M0(r11 != 0 ? 2131744204 : 2131744205, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                    break;
                                } else {
                                    w41 G4 = new d51(az0Var, f6cVar2).G(R.raw.ic_save_to_gallery, 4, on6.M0(r11 != 0 ? 2131744190 : 2131744191, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!erbVar.n || !urbVar.y1) {
                        byte b4 = erbVar.i;
                        if (b4 != 1) {
                            if (b4 != 3) {
                                if (b4 != 2) {
                                    if (b4 != 4) {
                                        if (b4 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            urbVar.G1 = erbVar.i;
                                            jrbVar.d.a();
                                        } else {
                                            TLRPC.Chat chat = erbVar.h;
                                            if (chat != null) {
                                                long j = chat.id;
                                                int i6 = urb.W1;
                                                if (urbVar.E0(chat) > 200) {
                                                    try {
                                                        prbVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, urbVar.K0, prbVar.getContext());
                                                    String M0 = on6.M0(2131749079, null);
                                                    ee eeVar2 = alertDialog$Builder.a;
                                                    eeVar2.V = M0;
                                                    eeVar2.X = on6.M0(2131749078, null);
                                                    y40.v(null, 2131747437, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            cu6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    prbVar.j(true);
                                                } else {
                                                    TLRPC.Chat M02 = ep7.s1(urbVar.a).M0(Long.valueOf(j));
                                                    TLRPC.ChatFull N0 = ep7.s1(urbVar.a).N0(j);
                                                    if (N0 == null || (chatParticipants = N0.participants) == null || (arrayList = chatParticipants.participants) == null || arrayList.isEmpty() || N0.participants.participants.size() < N0.participants_count - 1) {
                                                        ee eeVar3 = prbVar.K;
                                                        if (eeVar3 != null) {
                                                            eeVar3.dismiss();
                                                            prbVar.K = null;
                                                        }
                                                        prbVar.L = j;
                                                        ee eeVar4 = new ee(3, urbVar.K0, prbVar.getContext());
                                                        prbVar.K = eeVar4;
                                                        eeVar4.r(50L);
                                                        sr7 a0 = sr7.a0(urbVar.a);
                                                        a0.a.b(new zg9(prbVar, M02, a0, j));
                                                    } else {
                                                        prbVar.e(j, N0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(prbVar.M)) {
                                                        jrbVar.setText("");
                                                        prbVar.M = null;
                                                        prbVar.h(false);
                                                    }
                                                }
                                            } else {
                                                TLRPC.User user = erbVar.g;
                                                if (user != null) {
                                                    if (prbVar.a == 0) {
                                                        urbVar.G1 = 0;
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
                                                        cu6Var.k(j2, Boolean.FALSE);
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
                                                        if (!TextUtils.isEmpty(prbVar.M)) {
                                                            jrbVar.setText("");
                                                            prbVar.M = null;
                                                            prbVar.h(false);
                                                        }
                                                        cu6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    prbVar.j(true);
                                                }
                                            }
                                        }
                                        prbVar.g(true);
                                        prbVar.f(true);
                                        jrbVar.P = true;
                                        break;
                                    } else {
                                        if (urbVar.G1 == 4) {
                                            urbVar.F1 = 4;
                                            urbVar.k1.E(1);
                                        }
                                        urbVar.G1 = 4;
                                        prbVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (urbVar.G1 == 2) {
                                        urbVar.F1 = 2;
                                        urbVar.k1.E(1);
                                    }
                                    urbVar.G1 = 2;
                                    prbVar.g(true);
                                    break;
                                }
                            } else {
                                if (urbVar.G1 == 3 || (urbVar.q1.isEmpty() && urbVar.r1.isEmpty())) {
                                    urbVar.F1 = 3;
                                    urbVar.k1.E(1);
                                }
                                urbVar.G1 = 3;
                                prbVar.g(true);
                                break;
                            }
                        } else {
                            if (urbVar.G1 == 1 || urbVar.C0().isEmpty()) {
                                urbVar.F1 = 1;
                                urbVar.k1.E(1);
                            }
                            urbVar.G1 = 1;
                            prbVar.g(true);
                            break;
                        }
                    } else {
                        new arb(context, urbVar.a, urbVar.D1, urbVar.l1, new hrb(prbVar, r11), urbVar.K0).show();
                        break;
                    }
                }
                break;
            case 13:
                ((ThemeActivity) obj2).H0((Context) obj, view, i, f);
                break;
            default:
                wvc wvcVar = (wvc) obj;
                zqc G5 = ((qsc) obj2).k3.G(i);
                if (G5 != null) {
                    wvcVar.k(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    @Override // ya9
    public final void g(g48 g48Var) {
        pic picVar = (pic) this.b;
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
        sic sicVar = picVar.a;
        sicVar.e.add(Integer.valueOf(tL_forumTopic.id));
        sicVar.h0();
    }

    @Override // azb
    public final Object i() {
        byte b = this.a;
        Object obj = this.c;
        vb0 vb0Var = (vb0) this.b;
        switch (b) {
            case 25:
                Iterable iterable = (Iterable) obj;
                p8a p8aVar = (p8a) vb0Var.c;
                p8aVar.getClass();
                if (iterable.iterator().hasNext()) {
                    p8aVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(p8a.i(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((p8a) vb0Var.i).e(((Integer) r2.getValue()).intValue(), dq6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // yj6
    public final void invoke(Object obj) {
        d99 d99Var = (d99) this.b;
        td4 td4Var = (td4) this.c;
        y3a y3aVar = (y3a) obj;
        ((ulc) d99Var.b).p.getClass();
        y3aVar.getClass();
        pj4.g(td4Var, true);
        y3aVar.b.countDown();
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        lza lzaVar = ((m0b) this.b).N1;
        float floatValue = ((Float) number).floatValue();
        float floatValue2 = ((Float) serializable).floatValue();
        float floatValue3 = ((Float) serializable2).floatValue();
        ProfileActivity profileActivity = (ProfileActivity) ((br4) lzaVar).b;
        RectF rectF = ProfileActivity.v7;
        profileActivity.e2((Canvas) obj, (txa) this.c, (RectF) obj2, floatValue, floatValue2, floatValue3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jr7
    public final void m(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                m0b m0bVar = (m0b) obj2;
                e eVar = m0bVar.i1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((r18) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(v18.L2, Long.valueOf(m0bVar.a1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().c5(false);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                lic licVar = ((xhc) obj2).b;
                licVar.getNotificationCenter().n(licVar, 4);
                licVar.getNotificationCenter().k(4, new Object[0]);
                licVar.finishFragment();
                licVar.getNotificationCenter().k(v18.L2, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                break;
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        boolean z;
        aw5 aw5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                io3 io3Var = (io3) obj2;
                io3Var.getClass();
                eeVar.dismiss();
                io3Var.P0.getDownloadController().j((ArrayList) obj);
                io3Var.R(false);
                break;
            case 5:
                wia wiaVar = (wia) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    wiaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    xj8 xj8Var = new xj8((Object) wiaVar, (Object) user, (Object) twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.c0 = (byte) 0;
                    twoStepVerificationActivity.e0 = xj8Var;
                    S.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 9:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = l47.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(ztc.w0).sendRequest(tL_stickers_deleteStickerSet, new hi2((byte) 9));
                break;
            case 12:
                ((ThemeActivity) obj2).G0((hob) obj);
                break;
            case 16:
                f0 f0Var = (f0) obj2;
                i6c i6cVar = (i6c) obj;
                f0Var.getClass();
                ep7.s1(i6cVar.I).J4(i6cVar, null, i6cVar == j6c.J, true);
                HashMap hashMap = j6c.H;
                if (i6cVar.b == null) {
                    z = false;
                } else {
                    if (j6c.I == i6cVar) {
                        j6c.q(j6c.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i6cVar == j6c.J) {
                        j6c.J = (i6c) hashMap.get("Dark Blue");
                    }
                    i6cVar.s();
                    j6c.G.remove(i6cVar);
                    hashMap.remove(i6cVar.a);
                    e6c e6cVar = i6cVar.m0;
                    if (e6cVar != null) {
                        e6cVar.a();
                    }
                    j6c.F.remove(i6cVar);
                    new File(i6cVar.b).delete();
                    j6c.w1(true, false);
                }
                if (z) {
                    aw5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) aw5Var).V(true, true);
                }
                v18.e().k(v18.t4, new Object[0]);
                break;
            case 22:
                ((mqc) obj2).A0((byte[]) obj);
                break;
            case 27:
                i5d i5dVar = (i5d) obj2;
                ((boolean[]) obj)[0] = true;
                i5dVar.s0 = 17;
                Intent intent = new Intent(i5dVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", i5dVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", i5dVar.a);
                try {
                    i5dVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    pj4.g(th, true);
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
                eeVar.dismiss();
                ced cedVar = new ced();
                cedVar.r = !((Boolean) obj).booleanValue();
                ((jed) obj2).presentFragment(cedVar);
                break;
        }
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        noa noaVar = (noa) this.b;
        TLRPC.Message message = (TLRPC.Message) this.c;
        cm.f3(new sma(noaVar, message, message.id, (byte) 1));
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
        byte b = this.a;
    }

    public /* synthetic */ g8a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        ((RtpReceiver) this.b).lambda$SetObserver$4((RtpReceiver.Observer) this.c, j);
    }

    @Override // sm9
    public final void e() {
    }

    @Override // ya9
    public final void h() {
    }

    @Override // sm9
    public final void j(float f) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void l(View view, float f, float f2) {
    }

    private final void n(View view, float f, float f2) {
    }

    @Override // sm9
    public final boolean f(float f, float f2, int i, View view) {
        qsc qscVar = (qsc) this.b;
        xvc xvcVar = (xvc) this.c;
        zqc G = qscVar.k3.G(i);
        if (G == null) {
            return false;
        }
        return xvcVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
