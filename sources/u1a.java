// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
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
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u1a implements ed, kv6, QuickAckDelegate, mi7, jb9, ru2, kb9, lm8, rz8, lb9, vlb, OnSuccessListener, g6d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u1a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // lm8
    public final void a(TLRPC.MessageMedia messageMedia) {
        qyb qybVar = (qyb) this.b;
        ov1 ov1Var = (ov1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = qybVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        qybVar.H.k.media = messageMedia;
        ov1Var.getSendMessagesHelper().s(qybVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // ru2
    public final void accept(Object obj) {
        qjb qjbVar = (qjb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        v53 v53Var = (v53) obj;
        pjb pjbVar = new pjb(v53Var.b, rcf.l3(v53Var.a, v53Var.c));
        qjbVar.c.add(pjbVar);
        long j = v53Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = qjbVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            qjbVar.g(pjbVar);
        }
    }

    @Override // kv6
    public final void b(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((jv6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = yw3.c(((jv6) arrayList.get(i)).a);
                    if (yw3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        q6c q6cVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b2 = 1;
        switch (b) {
            case 11:
                f0 f0Var = (f0) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (i >= 0 && i < g0Var.e.size()) {
                    ctb ctbVar = (ctb) g0Var.e.get(i);
                    if (ctbVar.a >= 100 && !ctbVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = ue6.M0(2131747511, "OpenInEditor");
                        String M02 = ue6.M0(2131745141, "ShareTheme");
                        TLRPC.TL_theme tL_theme = ctbVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (tL_theme == null || !tL_theme.creator) ? null : ue6.M0(2131743785, "ThemeSetUrl"), ue6.M0(2131751443, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        tq5 tq5Var = new tq5(f0Var, ctbVar, g0Var, b2);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.Q = charSequenceArr;
                        hdVar.R = iArr;
                        hdVar.N = tq5Var;
                        themeActivity.showDialog(hdVar);
                        hdVar.l(hdVar.O0.size() - 1, etb.w0(null, etb.q7, false), etb.w0(null, etb.p7, false));
                        break;
                    }
                }
                break;
            default:
                ps1 ps1Var = (ps1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((o5c) ((s5c) obj2).s.c.get(i)).a;
                if (tL_forumTopic != null && (q6cVar = ps1Var.a.g2) != null && q6cVar.l(tL_forumTopic, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // rz8
    public final void e(du7 du7Var) {
        b5c b5cVar = (b5c) this.b;
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
        e5c e5cVar = b5cVar.a;
        e5cVar.e.add(Integer.valueOf(tL_forumTopic.id));
        e5cVar.a0();
    }

    @Override // jb9
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // jb9
    public final void h(float f, float f2, int i, View view) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                ueb uebVar = (ueb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = uebVar.M;
                fl6 fl6Var = uebVar.b;
                neb nebVar = uebVar.y;
                HashMap hashMap = uebVar.d;
                ArrayList arrayList3 = uebVar.c;
                zeb zebVar = uebVar.a0;
                px0 px0Var = zebVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    jeb jebVar = (jeb) arrayList2.get(i);
                    int i2 = jebVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            if (i2 == 9) {
                                byte b2 = jebVar.q;
                                if (b2 != 0) {
                                    byte b3 = 5;
                                    if (b2 != 1) {
                                        if (b2 != 5) {
                                            if (b2 == 6) {
                                                zebVar.w1 = false;
                                                uebVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = uebVar.getContext();
                                            int i4 = zeb.T1;
                                            hd hdVar = new hd(3, zebVar.H0, context2);
                                            hdVar.q(500L);
                                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                                            getgroupcallstreamrtmpurl.live_story = true;
                                            TLRPC.InputPeer inputPeer = zebVar.i1;
                                            if (inputPeer == null) {
                                                inputPeer = new TLRPC.TL_inputPeerSelf();
                                            }
                                            getgroupcallstreamrtmpurl.peer = inputPeer;
                                            ConnectionsManager.getInstance(zebVar.a).sendRequest(getgroupcallstreamrtmpurl, new es8(uebVar, hdVar, getgroupcallstreamrtmpurl, (byte) 23));
                                            break;
                                        }
                                    } else {
                                        TLRPC.InputPeer inputPeer2 = zebVar.i1;
                                        long m = inputPeer2 != null ? bh3.m(inputPeer2) : dgc.h(zebVar.a).e();
                                        int i5 = zeb.T1;
                                        hx5 I = hx5.I(uebVar, zebVar.H0, view);
                                        I.b(R.drawable.msg_addfolder, ue6.M0(2131744429, null), new ova(uebVar, m, b3), false);
                                        I.k();
                                        hx5.e(I, fg7.s1(zebVar.a).O1().A(m, true), zebVar.q1, false, null, new zv9(uebVar, I, (byte) 14));
                                        I.c0();
                                        break;
                                    }
                                } else {
                                    efb efbVar = zebVar.S1;
                                    if (efbVar != null) {
                                        efbVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof xpb) {
                            xpb xpbVar = (xpb) view;
                            xpbVar.setChecked(!xpbVar.d());
                            jebVar.k = xpbVar.d();
                            byte b4 = jebVar.c;
                            if (b4 != 0) {
                                if (b4 != 1) {
                                    if (b4 == 2) {
                                        zebVar.r1 = xpbVar.d();
                                        uebVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = xpbVar.d();
                                    zebVar.t1 = d;
                                    boolean z = zebVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                    atb atbVar = zebVar.H0;
                                    if (d) {
                                        h31 G = new p31(px0Var, atbVar).G(R.raw.msg_story_keep, 4, ue6.M0(z ? 2131744348 : 2131744312, null));
                                        G.j = 5000;
                                        G.k(true);
                                    } else {
                                        h31 G2 = new p31(px0Var, atbVar).G(R.raw.fire_on, 4, ue6.M0(z ? 2131744349 : 2131744326, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    }
                                    uebVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = xpbVar.d();
                                zebVar.s1 = d2;
                                r11 = zebVar.D1 == 4 ? (byte) 1 : (byte) 0;
                                atb atbVar2 = zebVar.H0;
                                if (!d2) {
                                    h31 G3 = new p31(px0Var, atbVar2).G(R.raw.passcode_lock_close, 4, ue6.M0(r11 != 0 ? 2131744324 : 2131744325, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                    break;
                                } else {
                                    h31 G4 = new p31(px0Var, atbVar2).G(R.raw.ic_save_to_gallery, 4, ue6.M0(r11 != 0 ? 2131744310 : 2131744311, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!jebVar.n || !zebVar.v1) {
                        byte b5 = jebVar.i;
                        if (b5 != 1) {
                            if (b5 != 3) {
                                if (b5 != 2) {
                                    if (b5 != 4) {
                                        if (b5 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            zebVar.D1 = jebVar.i;
                                            nebVar.d.a();
                                        } else {
                                            TLRPC.Chat chat = jebVar.h;
                                            if (chat != null) {
                                                long j = chat.id;
                                                int i6 = zeb.T1;
                                                if (zebVar.E0(chat) > 200) {
                                                    try {
                                                        uebVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zebVar.H0, uebVar.getContext());
                                                    String M0 = ue6.M0(2131749140, null);
                                                    hd hdVar2 = alertDialog$Builder.a;
                                                    hdVar2.S = M0;
                                                    hdVar2.U = ue6.M0(2131749139, null);
                                                    m00.u(null, 2131747545, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            fl6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    uebVar.j(true);
                                                } else {
                                                    TLRPC.Chat M02 = fg7.s1(zebVar.a).M0(Long.valueOf(j));
                                                    TLRPC.ChatFull N0 = fg7.s1(zebVar.a).N0(j);
                                                    if (N0 == null || (chatParticipants = N0.participants) == null || (arrayList = chatParticipants.participants) == null || arrayList.isEmpty() || N0.participants.participants.size() < N0.participants_count - 1) {
                                                        hd hdVar3 = uebVar.H;
                                                        if (hdVar3 != null) {
                                                            hdVar3.dismiss();
                                                            uebVar.H = null;
                                                        }
                                                        uebVar.I = j;
                                                        hd hdVar4 = new hd(3, zebVar.H0, uebVar.getContext());
                                                        uebVar.H = hdVar4;
                                                        hdVar4.q(50L);
                                                        vi7 a0 = vi7.a0(zebVar.a);
                                                        a0.a.c(new r59(uebVar, M02, a0, j));
                                                    } else {
                                                        uebVar.e(j, N0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(uebVar.J)) {
                                                        nebVar.setText("");
                                                        uebVar.J = null;
                                                        uebVar.h(false);
                                                    }
                                                }
                                            } else {
                                                TLRPC.User user = jebVar.g;
                                                if (user != null) {
                                                    if (uebVar.a == 0) {
                                                        zebVar.D1 = 0;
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
                                                        fl6Var.k(j2, Boolean.FALSE);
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
                                                        if (!TextUtils.isEmpty(uebVar.J)) {
                                                            nebVar.setText("");
                                                            uebVar.J = null;
                                                            uebVar.h(false);
                                                        }
                                                        fl6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    uebVar.j(true);
                                                }
                                            }
                                        }
                                        uebVar.g(true);
                                        uebVar.f(true);
                                        nebVar.M = true;
                                        break;
                                    } else {
                                        if (zebVar.D1 == 4) {
                                            zebVar.C1 = 4;
                                            zebVar.h1.E(1);
                                        }
                                        zebVar.D1 = 4;
                                        uebVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (zebVar.D1 == 2) {
                                        zebVar.C1 = 2;
                                        zebVar.h1.E(1);
                                    }
                                    zebVar.D1 = 2;
                                    uebVar.g(true);
                                    break;
                                }
                            } else {
                                if (zebVar.D1 == 3 || (zebVar.n1.isEmpty() && zebVar.o1.isEmpty())) {
                                    zebVar.C1 = 3;
                                    zebVar.h1.E(1);
                                }
                                zebVar.D1 = 3;
                                uebVar.g(true);
                                break;
                            }
                        } else {
                            if (zebVar.D1 == 1 || zebVar.C0().isEmpty()) {
                                zebVar.C1 = 1;
                                zebVar.h1.E(1);
                            }
                            zebVar.D1 = 1;
                            uebVar.g(true);
                            break;
                        }
                    } else {
                        new feb(context, zebVar.a, zebVar.A1, zebVar.i1, new leb(uebVar, r11), zebVar.H0).show();
                        break;
                    }
                }
                break;
            case 10:
                ((ThemeActivity) obj2).z0((Context) obj, view, i, f);
                break;
            default:
                thc thcVar = (thc) obj;
                hdc G5 = ((vec) obj2).g3.G(i);
                if (G5 != null) {
                    thcVar.f(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mi7
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                foa foaVar = (foa) obj2;
                e eVar = foaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((kr7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(or7.J2, Long.valueOf(foaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().b5(false);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                y4c y4cVar = ((j4c) obj2).b;
                y4cVar.getNotificationCenter().n(y4cVar, 4);
                y4cVar.getNotificationCenter().k(4, new Object[0]);
                y4cVar.finishFragment();
                y4cVar.getNotificationCenter().k(or7.J2, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                break;
        }
    }

    @Override // vlb
    public final Object j() {
        byte b = this.a;
        Object obj = this.c;
        la0 la0Var = (la0) this.b;
        switch (b) {
            case 20:
                Iterable iterable = (Iterable) obj;
                xw9 xw9Var = (xw9) la0Var.c;
                xw9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    xw9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(xw9.g(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((xw9) la0Var.i).e(((Integer) r2.getValue()).intValue(), ih6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        dn2 dn2Var = (dn2) this.b;
        o51 o51Var = (o51) this.c;
        zd4.b("wear-auth: /token delivered to " + ((String) dn2Var.e));
        o51Var.setLoading(false);
        c2d.d = null;
        yx0 yx0Var = c2d.c;
        if (yx0Var != null) {
            yx0Var.dismiss();
            c2d.c = null;
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        boolean z;
        wn5 wn5Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fk3 fk3Var = (fk3) obj2;
                fk3Var.getClass();
                hdVar.dismiss();
                fk3Var.M0.getDownloadController().j((ArrayList) obj);
                fk3Var.R(false);
                break;
            case 3:
                x6a x6aVar = (x6a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    x6aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    y88 y88Var = new y88((Object) x6aVar, (Object) user, (Object) twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = y88Var;
                    S.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 6:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = nv6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(dgc.t0).sendRequest(tL_stickers_deleteStickerSet, new ag2((byte) 9));
                break;
            case 9:
                ((ThemeActivity) obj2).y0((pdb) obj);
                break;
            case 12:
                f0 f0Var = (f0) obj2;
                dtb dtbVar = (dtb) obj;
                f0Var.getClass();
                fg7.s1(dtbVar.F).I4(dtbVar, null, dtbVar == etb.J, true);
                HashMap hashMap = etb.H;
                if (dtbVar.b == null) {
                    z = false;
                } else {
                    if (etb.I == dtbVar) {
                        etb.t(etb.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (dtbVar == etb.J) {
                        etb.J = (dtb) hashMap.get("Dark Blue");
                    }
                    dtbVar.s();
                    etb.G.remove(dtbVar);
                    hashMap.remove(dtbVar.a);
                    zsb zsbVar = dtbVar.j0;
                    if (zsbVar != null) {
                        zsbVar.a();
                    }
                    etb.F.remove(dtbVar);
                    new File(dtbVar.b).delete();
                    etb.w1(true, false);
                }
                if (z) {
                    wn5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) wn5Var).W(true, true);
                }
                or7.e().k(or7.r4, new Object[0]);
                break;
            case 17:
                ((ucc) obj2).y0((byte[]) obj);
                break;
            case 22:
                vpc vpcVar = (vpc) obj2;
                ((boolean[]) obj)[0] = true;
                vpcVar.p0 = 17;
                Intent intent = new Intent(vpcVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", vpcVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", vpcVar.a);
                try {
                    vpcVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    zd4.g(th, true);
                    return;
                }
            case 23:
                Activity activity = (Activity) obj2;
                Intent intent2 = new Intent(activity, (Class<?>) LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent2);
                break;
            case 24:
                hdVar.dismiss();
                myc mycVar = new myc();
                mycVar.r = !((Boolean) obj).booleanValue();
                ((syc) obj2).presentFragment(mycVar);
                break;
            case 25:
                ((olc) obj2).run();
                ((yx0) obj).dismiss();
                break;
            case 26:
                c cVar = (c) obj;
                x01 g = hdVar.g(i, true, true);
                g.d();
                pyc pycVar = new pyc((syc) obj2, g, b2);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.D0(new pa1((Object) cVar, (Object) new gy1((Object) cVar, (Object) pycVar, (byte) 29), true, false, (byte) 3));
                break;
            default:
                y01.r((Activity) obj2, Uri.parse((String) obj), true, false);
                break;
        }
    }

    @Override // g6d
    public final Object run() {
        w wVar = (w) this.b;
        byte[] bArr = (byte[]) this.c;
        synchronized (wVar) {
            if (bArr != null) {
                if (wVar.d.size() + bArr.length <= 16777216) {
                    wVar.d.write(bArr, 0, bArr.length);
                }
            }
            wVar.d.reset();
            throw new IllegalStateException("Widget engine: argument too large");
        }
        return null;
    }

    @Override // lb9
    public final void g() {
    }

    @Override // rz8
    public final void m() {
    }

    @Override // lb9
    public final void l(float f) {
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        oca ocaVar = (oca) this.b;
        TLRPC.Message message = (TLRPC.Message) this.c;
        gl.d3(new saa(ocaVar, message, message.id, (byte) 1));
    }

    private final void d(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override // lb9
    public final boolean h(float f, float f2, int i, View view) {
        vec vecVar = (vec) this.b;
        uhc uhcVar = (uhc) this.c;
        hdc G = vecVar.g3.G(i);
        if (G == null) {
            return false;
        }
        return uhcVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
