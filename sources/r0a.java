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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r0a implements fd, nu6, QuickAckDelegate, mh7, ga9, xt2, ha9, gl8, ny8, ia9, pkb, OnSuccessListener, b5d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r0a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mh7
    public final void A(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                yma ymaVar = (yma) obj2;
                e eVar = ymaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((hq7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(lq7.J2, Long.valueOf(ymaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().b5(false);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                r3c r3cVar = ((b3c) obj2).b;
                r3cVar.getNotificationCenter().n(r3cVar, 4);
                r3cVar.getNotificationCenter().k(4, new Object[0]);
                r3cVar.finishFragment();
                r3cVar.getNotificationCenter().k(lq7.J2, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                break;
        }
    }

    @Override // gl8
    public final void a(TLRPC.MessageMedia messageMedia) {
        ixb ixbVar = (ixb) this.b;
        cv1 cv1Var = (cv1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = ixbVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        ixbVar.H.k.media = messageMedia;
        cv1Var.getSendMessagesHelper().s(ixbVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // xt2
    public final void accept(Object obj) {
        kib kibVar = (kib) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        a53 a53Var = (a53) obj;
        jib jibVar = new jib(a53Var.b, obf.l3(a53Var.a, a53Var.c));
        kibVar.c.add(jibVar);
        long j = a53Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = kibVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            kibVar.g(jibVar);
        }
    }

    @Override // nu6
    public final void b(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((mu6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = bw3.c(((mu6) arrayList.get(i)).a);
                    if (bw3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        j5c j5cVar;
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
                    vrb vrbVar = (vrb) g0Var.e.get(i);
                    if (vrbVar.a >= 100 && !vrbVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = xd6.M0(2131747516, "OpenInEditor");
                        String M02 = xd6.M0(2131745146, "ShareTheme");
                        TLRPC.TL_theme tL_theme = vrbVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (tL_theme == null || !tL_theme.creator) ? null : xd6.M0(2131743790, "ThemeSetUrl"), xd6.M0(2131751443, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        xp5 xp5Var = new xp5(f0Var, vrbVar, g0Var, b2);
                        id idVar = alertDialog$Builder.a;
                        idVar.Q = charSequenceArr;
                        idVar.R = iArr;
                        idVar.N = xp5Var;
                        themeActivity.showDialog(idVar);
                        idVar.l(idVar.O0.size() - 1, xrb.w0(null, xrb.q7, false), xrb.w0(null, xrb.p7, false));
                        break;
                    }
                }
                break;
            default:
                es1 es1Var = (es1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((h4c) ((l4c) obj2).s.c.get(i)).a;
                if (tL_forumTopic != null && (j5cVar = es1Var.a.g2) != null && j5cVar.l(tL_forumTopic, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ny8
    public final void e(ys7 ys7Var) {
        u3c u3cVar = (u3c) this.b;
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
        x3c x3cVar = u3cVar.a;
        x3cVar.e.add(Integer.valueOf(tL_forumTopic.id));
        x3cVar.Z();
    }

    @Override // ga9
    public final void h(float f, float f2, int i, View view) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                pdb pdbVar = (pdb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = pdbVar.M;
                ik6 ik6Var = pdbVar.b;
                jdb jdbVar = pdbVar.y;
                HashMap hashMap = pdbVar.d;
                ArrayList arrayList3 = pdbVar.c;
                udb udbVar = pdbVar.a0;
                ex0 ex0Var = udbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    fdb fdbVar = (fdb) arrayList2.get(i);
                    int i2 = fdbVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            if (i2 == 9) {
                                byte b2 = fdbVar.q;
                                if (b2 != 0) {
                                    byte b3 = 5;
                                    if (b2 != 1) {
                                        if (b2 != 5) {
                                            if (b2 == 6) {
                                                udbVar.A1 = false;
                                                pdbVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = pdbVar.getContext();
                                            int i4 = udb.X1;
                                            id idVar = new id(3, udbVar.J0, context2);
                                            idVar.q(500L);
                                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                                            getgroupcallstreamrtmpurl.live_story = true;
                                            TLRPC.InputPeer inputPeer = udbVar.m1;
                                            if (inputPeer == null) {
                                                inputPeer = new TLRPC.TL_inputPeerSelf();
                                            }
                                            getgroupcallstreamrtmpurl.peer = inputPeer;
                                            ConnectionsManager.getInstance(udbVar.a).sendRequest(getgroupcallstreamrtmpurl, new yq8(pdbVar, idVar, getgroupcallstreamrtmpurl, (byte) 23));
                                            break;
                                        }
                                    } else {
                                        TLRPC.InputPeer inputPeer2 = udbVar.m1;
                                        long m = inputPeer2 != null ? ig3.m(inputPeer2) : wec.h(udbVar.a).e();
                                        int i5 = udb.X1;
                                        jw5 I = jw5.I(pdbVar, udbVar.J0, view);
                                        I.b(R.drawable.msg_addfolder, xd6.M0(2131744434, null), new jua(pdbVar, m, b3), false);
                                        I.k();
                                        jw5.e(I, ef7.s1(udbVar.a).O1().A(m, true), udbVar.u1, false, null, new wu9(pdbVar, I, (byte) 14));
                                        I.c0();
                                        break;
                                    }
                                } else {
                                    zdb zdbVar = udbVar.W1;
                                    if (zdbVar != null) {
                                        zdbVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof pob) {
                            pob pobVar = (pob) view;
                            pobVar.setChecked(!pobVar.d());
                            fdbVar.k = pobVar.d();
                            byte b4 = fdbVar.c;
                            if (b4 != 0) {
                                if (b4 != 1) {
                                    if (b4 == 2) {
                                        udbVar.v1 = pobVar.d();
                                        pdbVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = pobVar.d();
                                    udbVar.x1 = d;
                                    boolean z = udbVar.m1 instanceof TLRPC.TL_inputPeerChannel;
                                    trb trbVar = udbVar.J0;
                                    if (d) {
                                        w21 G = new e31(ex0Var, trbVar).G(R.raw.msg_story_keep, 4, xd6.M0(z ? 2131744353 : 2131744317, null));
                                        G.j = 5000;
                                        G.k(true);
                                    } else {
                                        w21 G2 = new e31(ex0Var, trbVar).G(R.raw.fire_on, 4, xd6.M0(z ? 2131744354 : 2131744331, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    }
                                    pdbVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = pobVar.d();
                                udbVar.w1 = d2;
                                r11 = udbVar.H1 == 4 ? (byte) 1 : (byte) 0;
                                trb trbVar2 = udbVar.J0;
                                if (!d2) {
                                    w21 G3 = new e31(ex0Var, trbVar2).G(R.raw.passcode_lock_close, 4, xd6.M0(r11 != 0 ? 2131744329 : 2131744330, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                    break;
                                } else {
                                    w21 G4 = new e31(ex0Var, trbVar2).G(R.raw.ic_save_to_gallery, 4, xd6.M0(r11 != 0 ? 2131744315 : 2131744316, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!fdbVar.n || !udbVar.z1) {
                        byte b5 = fdbVar.i;
                        if (b5 != 1) {
                            if (b5 != 3) {
                                if (b5 != 2) {
                                    if (b5 != 4) {
                                        if (b5 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            udbVar.H1 = fdbVar.i;
                                            jdbVar.d.a();
                                        } else {
                                            TLRPC.Chat chat = fdbVar.h;
                                            if (chat != null) {
                                                long j = chat.id;
                                                int i6 = udb.X1;
                                                if (udbVar.K0(chat) > 200) {
                                                    try {
                                                        pdbVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, udbVar.J0, pdbVar.getContext());
                                                    String M0 = xd6.M0(2131749140, null);
                                                    id idVar2 = alertDialog$Builder.a;
                                                    idVar2.S = M0;
                                                    idVar2.U = xd6.M0(2131749139, null);
                                                    b00.u(null, 2131747550, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            ik6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    pdbVar.j(true);
                                                } else {
                                                    TLRPC.Chat M02 = ef7.s1(udbVar.a).M0(Long.valueOf(j));
                                                    TLRPC.ChatFull N0 = ef7.s1(udbVar.a).N0(j);
                                                    if (N0 == null || (chatParticipants = N0.participants) == null || (arrayList = chatParticipants.participants) == null || arrayList.isEmpty() || N0.participants.participants.size() < N0.participants_count - 1) {
                                                        id idVar3 = pdbVar.H;
                                                        if (idVar3 != null) {
                                                            idVar3.dismiss();
                                                            pdbVar.H = null;
                                                        }
                                                        pdbVar.I = j;
                                                        id idVar4 = new id(3, udbVar.J0, pdbVar.getContext());
                                                        pdbVar.H = idVar4;
                                                        idVar4.q(50L);
                                                        uh7 a0 = uh7.a0(udbVar.a);
                                                        a0.a.c(new n49(pdbVar, M02, a0, j));
                                                    } else {
                                                        pdbVar.e(j, N0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(pdbVar.J)) {
                                                        jdbVar.setText("");
                                                        pdbVar.J = null;
                                                        pdbVar.h(false);
                                                    }
                                                }
                                            } else {
                                                TLRPC.User user = fdbVar.g;
                                                if (user != null) {
                                                    if (pdbVar.a == 0) {
                                                        udbVar.H1 = 0;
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
                                                        ik6Var.k(j2, Boolean.FALSE);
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
                                                        if (!TextUtils.isEmpty(pdbVar.J)) {
                                                            jdbVar.setText("");
                                                            pdbVar.J = null;
                                                            pdbVar.h(false);
                                                        }
                                                        ik6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    pdbVar.j(true);
                                                }
                                            }
                                        }
                                        pdbVar.g(true);
                                        pdbVar.f(true);
                                        jdbVar.M = true;
                                        break;
                                    } else {
                                        if (udbVar.H1 == 4) {
                                            udbVar.G1 = 4;
                                            udbVar.l1.F(1);
                                        }
                                        udbVar.H1 = 4;
                                        pdbVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (udbVar.H1 == 2) {
                                        udbVar.G1 = 2;
                                        udbVar.l1.F(1);
                                    }
                                    udbVar.H1 = 2;
                                    pdbVar.g(true);
                                    break;
                                }
                            } else {
                                if (udbVar.H1 == 3 || (udbVar.r1.isEmpty() && udbVar.s1.isEmpty())) {
                                    udbVar.G1 = 3;
                                    udbVar.l1.F(1);
                                }
                                udbVar.H1 = 3;
                                pdbVar.g(true);
                                break;
                            }
                        } else {
                            if (udbVar.H1 == 1 || udbVar.I0().isEmpty()) {
                                udbVar.G1 = 1;
                                udbVar.l1.F(1);
                            }
                            udbVar.H1 = 1;
                            pdbVar.g(true);
                            break;
                        }
                    } else {
                        new bdb(context, udbVar.a, udbVar.E1, udbVar.m1, new hdb(pdbVar, r11), udbVar.J0).show();
                        break;
                    }
                }
                break;
            case 10:
                ((ThemeActivity) obj2).y0((Context) obj, view, i, f);
                break;
            default:
                lgc lgcVar = (lgc) obj;
                acc G5 = ((odc) obj2).g3.G(i);
                if (G5 != null) {
                    lgcVar.f(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    @Override // ga9
    public final void m(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // pkb
    public final Object n() {
        byte b = this.a;
        Object obj = this.c;
        ba0 ba0Var = (ba0) this.b;
        switch (b) {
            case 20:
                Iterable iterable = (Iterable) obj;
                uv9 uv9Var = (uv9) ba0Var.c;
                uv9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    uv9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(uv9.g(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((uv9) ba0Var.i).e(((Integer) r2.getValue()).intValue(), lg6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        km2 km2Var = (km2) this.b;
        d51 d51Var = (d51) this.c;
        ed4.b("wear-auth: /token delivered to " + ((String) km2Var.e));
        d51Var.setLoading(false);
        y0d.d = null;
        nx0 nx0Var = y0d.c;
        if (nx0Var != null) {
            nx0Var.dismiss();
            y0d.c = null;
        }
    }

    @Override // ga9
    public final boolean r(View view) {
        byte b = this.a;
        return false;
    }

    @Override // b5d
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

    @Override // fd
    public final void u(id idVar, int i) {
        boolean z;
        zm5 zm5Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                mj3 mj3Var = (mj3) obj2;
                mj3Var.getClass();
                idVar.dismiss();
                mj3Var.M0.getDownloadController().j((ArrayList) obj);
                mj3Var.S(false);
                break;
            case 3:
                u5a u5aVar = (u5a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    u5aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    u78 u78Var = new u78((Object) u5aVar, (Object) user, (Object) twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = u78Var;
                    S.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 6:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = qu6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(wec.t0).sendRequest(tL_stickers_deleteStickerSet, new hf2((byte) 9));
                break;
            case 9:
                ((ThemeActivity) obj2).x0((pcb) obj);
                break;
            case 12:
                f0 f0Var = (f0) obj2;
                wrb wrbVar = (wrb) obj;
                f0Var.getClass();
                ef7.s1(wrbVar.F).I4(wrbVar, null, wrbVar == xrb.J, true);
                HashMap hashMap = xrb.H;
                if (wrbVar.b == null) {
                    z = false;
                } else {
                    if (xrb.I == wrbVar) {
                        xrb.t(xrb.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wrbVar == xrb.J) {
                        xrb.J = (wrb) hashMap.get("Dark Blue");
                    }
                    wrbVar.s();
                    xrb.G.remove(wrbVar);
                    hashMap.remove(wrbVar.a);
                    srb srbVar = wrbVar.j0;
                    if (srbVar != null) {
                        srbVar.a();
                    }
                    xrb.F.remove(wrbVar);
                    new File(wrbVar.b).delete();
                    xrb.w1(true, false);
                }
                if (z) {
                    zm5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) zm5Var).W(true, true);
                }
                lq7.e().k(lq7.r4, new Object[0]);
                break;
            case 17:
                ((nbc) obj2).x0((byte[]) obj);
                break;
            case 22:
                noc nocVar = (noc) obj2;
                ((boolean[]) obj)[0] = true;
                nocVar.p0 = 17;
                Intent intent = new Intent(nocVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", nocVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", nocVar.a);
                try {
                    nocVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    ed4.g(th, true);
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
                idVar.dismiss();
                hxc hxcVar = new hxc();
                hxcVar.r = !((Boolean) obj).booleanValue();
                ((nxc) obj2).presentFragment(hxcVar);
                break;
            case 25:
                ((nnc) obj2).run();
                ((nx0) obj).dismiss();
                break;
            case 26:
                c cVar = (c) obj;
                m01 g = idVar.g(i, true, true);
                g.d();
                kxc kxcVar = new kxc((nxc) obj2, g, b2);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.D0(new da1((Object) cVar, (Object) new ux1((Object) cVar, (Object) kxcVar, (byte) 29), true, false, (byte) 3));
                break;
            default:
                n01.r((Activity) obj2, Uri.parse((String) obj), true, false);
                break;
        }
    }

    @Override // ia9
    public final void g() {
    }

    @Override // ia9
    public final void i(float f) {
    }

    @Override // ny8
    public final void j() {
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        kba kbaVar = (kba) this.b;
        TLRPC.Message message = (TLRPC.Message) this.c;
        hl.d3(new o9a(kbaVar, message, message.id, (byte) 1));
    }

    private final void c(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override // ia9
    public final boolean h(float f, float f2, int i, View view) {
        odc odcVar = (odc) this.b;
        mgc mgcVar = (mgc) this.c;
        acc G = odcVar.g3.G(i);
        if (G == null) {
            return false;
        }
        return mgcVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
