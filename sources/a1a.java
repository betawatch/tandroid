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
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a1a implements b1a, vd, py6, QuickAckDelegate, anc, tl7, vf9, ew2, pd7, wf9, sq8, g49, xf9, zqb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a1a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // sq8
    public final void a(TLRPC.MessageMedia messageMedia) {
        w3c w3cVar = (w3c) this.b;
        gw1 gw1Var = (gw1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = w3cVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        w3cVar.H.k.media = messageMedia;
        gw1Var.getSendMessagesHelper().s(w3cVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // ew2
    public final void accept(Object obj) {
        tob tobVar = (tob) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        k73 k73Var = (k73) obj;
        sob sobVar = new sob(k73Var.b, cif.l3(k73Var.a, k73Var.c));
        tobVar.c.add(sobVar);
        long j = k73Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = tobVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            tobVar.g(sobVar);
        }
    }

    @Override // b1a
    public final Object apply(Object obj) {
        d1a d1aVar = (d1a) this.b;
        cc0 cc0Var = (cc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        bb0 bb0Var = d1aVar.d;
        ArrayList d = d1aVar.d(sQLiteDatabase, cc0Var, bb0Var.b);
        for (pv8 pv8Var : pv8.values()) {
            if (pv8Var != cc0Var.c) {
                int size = bb0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(d1aVar.d(sQLiteDatabase, cc0Var.b(pv8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < d.size(); i++) {
            sb.append(((pb0) d.get(i)).a);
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
                set.add(new c1a(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d.listIterator();
        while (listIterator.hasNext()) {
            pb0 pb0Var = (pb0) listIterator.next();
            long j2 = pb0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                za0 c = pb0Var.c.c();
                for (c1a c1aVar : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(c1aVar.a, c1aVar.b);
                }
                listIterator.set(new pb0(j2, pb0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override // g49
    public final void b(fy7 fy7Var) {
        gac gacVar = (gac) this.b;
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
        jac jacVar = gacVar.a;
        jacVar.e.add(Integer.valueOf(tL_forumTopic.id));
        jacVar.b0();
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        vbc vbcVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b2 = 1;
        switch (b) {
            case 14:
                f0 f0Var = (f0) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (i >= 0 && i < g0Var.e.size()) {
                    eyb eybVar = (eyb) g0Var.e.get(i);
                    if (eybVar.a >= 100 && !eybVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = ki6.M0(2131747439, "OpenInEditor");
                        String M02 = ki6.M0(2131745060, "ShareTheme");
                        TLRPC.TL_theme tL_theme = eybVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (tL_theme == null || !tL_theme.creator) ? null : ki6.M0(2131743701, "ThemeSetUrl"), ki6.M0(2131751445, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        gu5 gu5Var = new gu5(f0Var, eybVar, g0Var, b2);
                        de deVar = alertDialog$Builder.a;
                        deVar.Q = charSequenceArr;
                        deVar.R = iArr;
                        deVar.N = gu5Var;
                        themeActivity.showDialog(deVar);
                        deVar.m(deVar.L0.size() - 1, gyb.v0(null, gyb.k7, false), gyb.v0(null, gyb.j7, false));
                        break;
                    }
                }
                break;
            default:
                kt1 kt1Var = (kt1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((sac) ((wac) obj2).s.c.get(i)).a;
                if (tL_forumTopic != null && (vbcVar = kt1Var.a.g2) != null && vbcVar.l(tL_forumTopic, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // vf9
    public final void g(float f, float f2, int i, View view) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                xjb xjbVar = (xjb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = xjbVar.M;
                wo6 wo6Var = xjbVar.b;
                rjb rjbVar = xjbVar.y;
                HashMap hashMap = xjbVar.d;
                ArrayList arrayList3 = xjbVar.c;
                dkb dkbVar = xjbVar.a0;
                my0 my0Var = dkbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    njb njbVar = (njb) arrayList2.get(i);
                    int i2 = njbVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            if (i2 == 9) {
                                byte b2 = njbVar.q;
                                if (b2 != 0) {
                                    byte b3 = 5;
                                    if (b2 != 1) {
                                        if (b2 != 5) {
                                            if (b2 == 6) {
                                                dkbVar.w1 = false;
                                                xjbVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = xjbVar.getContext();
                                            int i4 = dkb.T1;
                                            de deVar = new de(3, dkbVar.H0, context2);
                                            deVar.r(500L);
                                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                                            getgroupcallstreamrtmpurl.live_story = true;
                                            TLRPC.InputPeer inputPeer = dkbVar.i1;
                                            if (inputPeer == null) {
                                                inputPeer = new TLRPC.TL_inputPeerSelf();
                                            }
                                            getgroupcallstreamrtmpurl.peer = inputPeer;
                                            ConnectionsManager.getInstance(dkbVar.a).sendRequest(getgroupcallstreamrtmpurl, new kw8(xjbVar, deVar, getgroupcallstreamrtmpurl, (byte) 25));
                                            break;
                                        }
                                    } else {
                                        TLRPC.InputPeer inputPeer2 = dkbVar.i1;
                                        long m = inputPeer2 != null ? si3.m(inputPeer2) : ilc.h(dkbVar.a).e();
                                        int i5 = dkb.T1;
                                        v06 I = v06.I(xjbVar, dkbVar.H0, view);
                                        I.b(R.drawable.msg_addfolder, ki6.M0(2131744345, null), new j0b(xjbVar, m, b3), false);
                                        I.k();
                                        v06.e(I, oj7.s1(dkbVar.a).O1().A(m, true), dkbVar.q1, false, null, new wo9(xjbVar, I, (byte) 17));
                                        I.c0();
                                        break;
                                    }
                                } else {
                                    ikb ikbVar = dkbVar.S1;
                                    if (ikbVar != null) {
                                        ikbVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof avb) {
                            avb avbVar = (avb) view;
                            avbVar.setChecked(!avbVar.d());
                            njbVar.k = avbVar.d();
                            byte b4 = njbVar.c;
                            if (b4 != 0) {
                                if (b4 != 1) {
                                    if (b4 == 2) {
                                        dkbVar.r1 = avbVar.d();
                                        xjbVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = avbVar.d();
                                    dkbVar.t1 = d;
                                    boolean z = dkbVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                    cyb cybVar = dkbVar.H0;
                                    if (d) {
                                        e41 G = new m41(my0Var, cybVar).G(R.raw.msg_story_keep, 4, ki6.M0(z ? 2131744264 : 2131744228, null));
                                        G.j = 5000;
                                        G.k(true);
                                    } else {
                                        e41 G2 = new m41(my0Var, cybVar).G(R.raw.fire_on, 4, ki6.M0(z ? 2131744265 : 2131744242, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    }
                                    xjbVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = avbVar.d();
                                dkbVar.s1 = d2;
                                r11 = dkbVar.D1 == 4 ? (byte) 1 : (byte) 0;
                                cyb cybVar2 = dkbVar.H0;
                                if (!d2) {
                                    e41 G3 = new m41(my0Var, cybVar2).G(R.raw.passcode_lock_close, 4, ki6.M0(r11 != 0 ? 2131744240 : 2131744241, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                    break;
                                } else {
                                    e41 G4 = new m41(my0Var, cybVar2).G(R.raw.ic_save_to_gallery, 4, ki6.M0(r11 != 0 ? 2131744226 : 2131744227, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!njbVar.n || !dkbVar.v1) {
                        byte b5 = njbVar.i;
                        if (b5 != 1) {
                            if (b5 != 3) {
                                if (b5 != 2) {
                                    if (b5 != 4) {
                                        if (b5 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            dkbVar.D1 = njbVar.i;
                                            rjbVar.d.a();
                                        } else {
                                            TLRPC.Chat chat = njbVar.h;
                                            if (chat != null) {
                                                long j = chat.id;
                                                int i6 = dkb.T1;
                                                if (dkbVar.E0(chat) > 200) {
                                                    try {
                                                        xjbVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, dkbVar.H0, xjbVar.getContext());
                                                    String M0 = ki6.M0(2131749115, null);
                                                    de deVar2 = alertDialog$Builder.a;
                                                    deVar2.S = M0;
                                                    deVar2.U = ki6.M0(2131749114, null);
                                                    o40.v(null, 2131747473, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            wo6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    xjbVar.j(true);
                                                } else {
                                                    TLRPC.Chat M02 = oj7.s1(dkbVar.a).M0(Long.valueOf(j));
                                                    TLRPC.ChatFull N0 = oj7.s1(dkbVar.a).N0(j);
                                                    if (N0 == null || (chatParticipants = N0.participants) == null || (arrayList = chatParticipants.participants) == null || arrayList.isEmpty() || N0.participants.participants.size() < N0.participants_count - 1) {
                                                        de deVar3 = xjbVar.H;
                                                        if (deVar3 != null) {
                                                            deVar3.dismiss();
                                                            xjbVar.H = null;
                                                        }
                                                        xjbVar.I = j;
                                                        de deVar4 = new de(3, dkbVar.H0, xjbVar.getContext());
                                                        xjbVar.H = deVar4;
                                                        deVar4.r(50L);
                                                        cm7 a0 = cm7.a0(dkbVar.a);
                                                        a0.a.b(new ea9(xjbVar, M02, a0, j));
                                                    } else {
                                                        xjbVar.e(j, N0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(xjbVar.J)) {
                                                        rjbVar.setText("");
                                                        xjbVar.J = null;
                                                        xjbVar.h(false);
                                                    }
                                                }
                                            } else {
                                                TLRPC.User user = njbVar.g;
                                                if (user != null) {
                                                    if (xjbVar.a == 0) {
                                                        dkbVar.D1 = 0;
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
                                                        wo6Var.k(j2, Boolean.FALSE);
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
                                                        if (!TextUtils.isEmpty(xjbVar.J)) {
                                                            rjbVar.setText("");
                                                            xjbVar.J = null;
                                                            xjbVar.h(false);
                                                        }
                                                        wo6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    xjbVar.j(true);
                                                }
                                            }
                                        }
                                        xjbVar.g(true);
                                        xjbVar.f(true);
                                        rjbVar.M = true;
                                        break;
                                    } else {
                                        if (dkbVar.D1 == 4) {
                                            dkbVar.C1 = 4;
                                            dkbVar.h1.E(1);
                                        }
                                        dkbVar.D1 = 4;
                                        xjbVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (dkbVar.D1 == 2) {
                                        dkbVar.C1 = 2;
                                        dkbVar.h1.E(1);
                                    }
                                    dkbVar.D1 = 2;
                                    xjbVar.g(true);
                                    break;
                                }
                            } else {
                                if (dkbVar.D1 == 3 || (dkbVar.n1.isEmpty() && dkbVar.o1.isEmpty())) {
                                    dkbVar.C1 = 3;
                                    dkbVar.h1.E(1);
                                }
                                dkbVar.D1 = 3;
                                xjbVar.g(true);
                                break;
                            }
                        } else {
                            if (dkbVar.D1 == 1 || dkbVar.C0().isEmpty()) {
                                dkbVar.C1 = 1;
                                dkbVar.h1.E(1);
                            }
                            dkbVar.D1 = 1;
                            xjbVar.g(true);
                            break;
                        }
                    } else {
                        new jjb(context, dkbVar.a, dkbVar.A1, dkbVar.i1, new pjb(xjbVar, r11), dkbVar.H0).show();
                        break;
                    }
                }
                break;
            case 12:
                ((ThemeActivity) obj2).A0((Context) obj, view, i, f);
                break;
            default:
                anc ancVar = (anc) obj;
                kic G5 = ((akc) obj2).h3.G(i);
                if (G5 != null) {
                    ancVar.j(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    @Override // py6
    public final void i(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((oy6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = ry3.c(((oy6) arrayList.get(i)).a);
                    if (ry3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        sra sraVar = ((tsa) this.b).e2;
        float floatValue = ((Float) number).floatValue();
        float floatValue2 = ((Float) serializable).floatValue();
        float floatValue3 = ((Float) serializable2).floatValue();
        ProfileActivity profileActivity = (ProfileActivity) ((c09) sraVar).b;
        RectF rectF = ProfileActivity.s7;
        profileActivity.X1((Canvas) obj, (wpa) this.c, (RectF) obj2, floatValue, floatValue2, floatValue3);
    }

    @Override // vf9
    public final void l(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // zqb
    public final Object m() {
        byte b = this.a;
        Object obj = this.c;
        kb0 kb0Var = (kb0) this.b;
        switch (b) {
            case 23:
                Iterable iterable = (Iterable) obj;
                d1a d1aVar = (d1a) kb0Var.c;
                d1aVar.getClass();
                if (iterable.iterator().hasNext()) {
                    d1aVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(d1a.g(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((d1a) kb0Var.i).e(((Integer) r2.getValue()).intValue(), yk6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tl7
    public final void n(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                tsa tsaVar = (tsa) obj2;
                e eVar = tsaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((qv7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(uv7.L2, Long.valueOf(tsaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().c5(false);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                dac dacVar = ((p9c) obj2).b;
                dacVar.getNotificationCenter().n(dacVar, 4);
                dacVar.getNotificationCenter().k(4, new Object[0]);
                dacVar.finishFragment();
                dacVar.getNotificationCenter().k(uv7.L2, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        boolean z;
        ir5 ir5Var;
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                vl3 vl3Var = (vl3) obj2;
                vl3Var.getClass();
                deVar.dismiss();
                vl3Var.M0.getDownloadController().j((ArrayList) obj);
                vl3Var.R(false);
                break;
            case 4:
                dba dbaVar = (dba) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    dbaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    hd8 hd8Var = new hd8((Object) dbaVar, (Object) user, (Object) twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.Z = (byte) 0;
                    twoStepVerificationActivity.b0 = hd8Var;
                    S.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 8:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = sy6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(ilc.t0).sendRequest(tL_stickers_deleteStickerSet, new eh2((byte) 9));
                break;
            case 11:
                ((ThemeActivity) obj2).z0((cpb) obj);
                break;
            case 15:
                f0 f0Var = (f0) obj2;
                fyb fybVar = (fyb) obj;
                f0Var.getClass();
                oj7.s1(fybVar.F).J4(fybVar, null, fybVar == gyb.J, true);
                HashMap hashMap = gyb.H;
                if (fybVar.b == null) {
                    z = false;
                } else {
                    if (gyb.I == fybVar) {
                        gyb.q(gyb.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (fybVar == gyb.J) {
                        gyb.J = (fyb) hashMap.get("Dark Blue");
                    }
                    fybVar.s();
                    gyb.G.remove(fybVar);
                    hashMap.remove(fybVar.a);
                    byb bybVar = fybVar.j0;
                    if (bybVar != null) {
                        bybVar.a();
                    }
                    gyb.F.remove(fybVar);
                    new File(fybVar.b).delete();
                    gyb.w1(true, false);
                }
                if (z) {
                    ir5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) ir5Var).V(true, true);
                }
                uv7.e().k(uv7.t4, new Object[0]);
                break;
            case 20:
                ((xhc) obj2).t0((byte[]) obj);
                break;
            case 25:
                avc avcVar = (avc) obj2;
                ((boolean[]) obj)[0] = true;
                avcVar.p0 = 17;
                Intent intent = new Intent(avcVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", avcVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", avcVar.a);
                try {
                    avcVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    cg4.g(th, true);
                    return;
                }
            case 26:
                Activity activity = (Activity) obj2;
                Intent intent2 = new Intent(activity, (Class<?>) LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent2);
                break;
            case 27:
                deVar.dismiss();
                v3d v3dVar = new v3d();
                v3dVar.r = !((Boolean) obj).booleanValue();
                ((b4d) obj2).presentFragment(v3dVar);
                break;
            case 28:
                ((kwc) obj2).run();
                ((vy0) obj).dismiss();
                break;
            default:
                c cVar = (c) obj;
                u11 h = deVar.h(i, true, true);
                h.d();
                y3d y3dVar = new y3d((b4d) obj2, h, b2);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.E0(new pb1((Object) cVar, (Object) new o85(cVar, y3dVar, b3), true, false, (byte) 3));
                break;
        }
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        tga tgaVar = (tga) this.b;
        TLRPC.Message message = (TLRPC.Message) this.c;
        bm.f3(new xea(tgaVar, message, message.id, (byte) 1));
    }

    @Override // vf9
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    @Override // xf9
    public final void e() {
    }

    @Override // g49
    public final void f() {
    }

    @Override // xf9
    public final void h(float f) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }

    @Override // xf9
    public final boolean g(float f, float f2, int i, View view) {
        akc akcVar = (akc) this.b;
        bnc bncVar = (bnc) this.c;
        kic G = akcVar.h3.G(i);
        if (G == null) {
            return false;
        }
        return bncVar.i(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
