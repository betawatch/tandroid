// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.io.Serializable;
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
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class b7a implements vw6, td, QuickAckDelegate, kkc, xj7, rd9, ov2, sd9, po8, z19, td9, job, OnSuccessListener, b9d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b7a(Runnable runnable, TLRPC.StickerSet stickerSet) {
        this.a = (byte) 6;
        this.c = runnable;
        this.b = stickerSet;
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // po8
    public final void a(TLRPC.MessageMedia messageMedia) {
        f1c f1cVar = (f1c) this.b;
        gw1 gw1Var = (gw1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = f1cVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        f1cVar.H.k.media = messageMedia;
        gw1Var.getSendMessagesHelper().s(f1cVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // ov2
    public final void accept(Object obj) {
        emb embVar = (emb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        s63 s63Var = (s63) obj;
        dmb dmbVar = new dmb(s63Var.b, lff.k3(s63Var.a, s63Var.c));
        embVar.c.add(dmbVar);
        long j = s63Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = embVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            embVar.g(dmbVar);
        }
    }

    @Override // vw6
    public final void b(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((uw6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = yx3.c(((uw6) arrayList.get(i)).a);
                    if (yx3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // rd9
    public final void c(float f, float f2, int i, View view) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                jhb jhbVar = (jhb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = jhbVar.M;
                qm6 qm6Var = jhbVar.b;
                dhb dhbVar = jhbVar.y;
                HashMap hashMap = jhbVar.d;
                ArrayList arrayList3 = jhbVar.c;
                ohb ohbVar = jhbVar.a0;
                hy0 hy0Var = ohbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    zgb zgbVar = (zgb) arrayList2.get(i);
                    int i2 = zgbVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            if (i2 == 9) {
                                byte b2 = zgbVar.q;
                                if (b2 != 0) {
                                    byte b3 = 5;
                                    if (b2 != 1) {
                                        if (b2 != 5) {
                                            if (b2 == 6) {
                                                ohbVar.w1 = false;
                                                jhbVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = jhbVar.getContext();
                                            int i4 = ohb.T1;
                                            wd wdVar = new wd(3, ohbVar.H0, context2);
                                            wdVar.t(500L);
                                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                                            getgroupcallstreamrtmpurl.live_story = true;
                                            TLRPC.InputPeer inputPeer = ohbVar.i1;
                                            if (inputPeer == null) {
                                                inputPeer = new TLRPC.TL_inputPeerSelf();
                                            }
                                            getgroupcallstreamrtmpurl.peer = inputPeer;
                                            ConnectionsManager.getInstance(ohbVar.a).sendRequest(getgroupcallstreamrtmpurl, new ju8(jhbVar, wdVar, getgroupcallstreamrtmpurl, (byte) 24));
                                            break;
                                        }
                                    } else {
                                        TLRPC.InputPeer inputPeer2 = ohbVar.i1;
                                        long m = inputPeer2 != null ? ai3.m(inputPeer2) : uic.h(ohbVar.a).e();
                                        int i5 = ohb.T1;
                                        sy5 I = sy5.I(jhbVar, ohbVar.H0, view);
                                        I.b(R.drawable.msg_addfolder, fg6.M0(2131744384, null), new dya(jhbVar, m, b3), false);
                                        I.k();
                                        sy5.e(I, qh7.s1(ohbVar.a).O1().A(m, true), ohbVar.q1, false, null, new iy9(jhbVar, I, (byte) 14));
                                        I.c0();
                                        break;
                                    }
                                } else {
                                    thb thbVar = ohbVar.S1;
                                    if (thbVar != null) {
                                        thbVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof ksb) {
                            ksb ksbVar = (ksb) view;
                            ksbVar.setChecked(!ksbVar.d());
                            zgbVar.k = ksbVar.d();
                            byte b4 = zgbVar.c;
                            if (b4 != 0) {
                                if (b4 != 1) {
                                    if (b4 == 2) {
                                        ohbVar.r1 = ksbVar.d();
                                        jhbVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = ksbVar.d();
                                    ohbVar.t1 = d;
                                    boolean z = ohbVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                    nvb nvbVar = ohbVar.H0;
                                    if (d) {
                                        z31 G = new h41(hy0Var, nvbVar).G(R.raw.msg_story_keep, 4, fg6.M0(z ? 2131744303 : 2131744267, null));
                                        G.j = 5000;
                                        G.k(true);
                                    } else {
                                        z31 G2 = new h41(hy0Var, nvbVar).G(R.raw.fire_on, 4, fg6.M0(z ? 2131744304 : 2131744281, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    }
                                    jhbVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = ksbVar.d();
                                ohbVar.s1 = d2;
                                r11 = ohbVar.D1 == 4 ? (byte) 1 : (byte) 0;
                                nvb nvbVar2 = ohbVar.H0;
                                if (!d2) {
                                    z31 G3 = new h41(hy0Var, nvbVar2).G(R.raw.passcode_lock_close, 4, fg6.M0(r11 != 0 ? 2131744279 : 2131744280, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                    break;
                                } else {
                                    z31 G4 = new h41(hy0Var, nvbVar2).G(R.raw.ic_save_to_gallery, 4, fg6.M0(r11 != 0 ? 2131744265 : 2131744266, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!zgbVar.n || !ohbVar.v1) {
                        byte b5 = zgbVar.i;
                        if (b5 != 1) {
                            if (b5 != 3) {
                                if (b5 != 2) {
                                    if (b5 != 4) {
                                        if (b5 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            ohbVar.D1 = zgbVar.i;
                                            dhbVar.d.a();
                                        } else {
                                            TLRPC.Chat chat = zgbVar.h;
                                            if (chat != null) {
                                                long j = chat.id;
                                                int i6 = ohb.T1;
                                                if (ohbVar.E0(chat) > 200) {
                                                    try {
                                                        jhbVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ohbVar.H0, jhbVar.getContext());
                                                    String M0 = fg6.M0(2131749141, null);
                                                    wd wdVar2 = alertDialog$Builder.a;
                                                    wdVar2.S = M0;
                                                    wdVar2.U = fg6.M0(2131749140, null);
                                                    f10.u(null, 2131747506, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            qm6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    jhbVar.j(true);
                                                } else {
                                                    TLRPC.Chat M02 = qh7.s1(ohbVar.a).M0(Long.valueOf(j));
                                                    TLRPC.ChatFull N0 = qh7.s1(ohbVar.a).N0(j);
                                                    if (N0 == null || (chatParticipants = N0.participants) == null || (arrayList = chatParticipants.participants) == null || arrayList.isEmpty() || N0.participants.participants.size() < N0.participants_count - 1) {
                                                        wd wdVar3 = jhbVar.H;
                                                        if (wdVar3 != null) {
                                                            wdVar3.dismiss();
                                                            jhbVar.H = null;
                                                        }
                                                        jhbVar.I = j;
                                                        wd wdVar4 = new wd(3, ohbVar.H0, jhbVar.getContext());
                                                        jhbVar.H = wdVar4;
                                                        wdVar4.t(50L);
                                                        gk7 a0 = gk7.a0(ohbVar.a);
                                                        a0.a.b(new b89(jhbVar, M02, a0, j));
                                                    } else {
                                                        jhbVar.e(j, N0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(jhbVar.J)) {
                                                        dhbVar.setText("");
                                                        jhbVar.J = null;
                                                        jhbVar.h(false);
                                                    }
                                                }
                                            } else {
                                                TLRPC.User user = zgbVar.g;
                                                if (user != null) {
                                                    if (jhbVar.a == 0) {
                                                        ohbVar.D1 = 0;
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
                                                        qm6Var.k(j2, Boolean.FALSE);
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
                                                        if (!TextUtils.isEmpty(jhbVar.J)) {
                                                            dhbVar.setText("");
                                                            jhbVar.J = null;
                                                            jhbVar.h(false);
                                                        }
                                                        qm6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    jhbVar.j(true);
                                                }
                                            }
                                        }
                                        jhbVar.g(true);
                                        jhbVar.f(true);
                                        dhbVar.M = true;
                                        break;
                                    } else {
                                        if (ohbVar.D1 == 4) {
                                            ohbVar.C1 = 4;
                                            ohbVar.h1.E(1);
                                        }
                                        ohbVar.D1 = 4;
                                        jhbVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (ohbVar.D1 == 2) {
                                        ohbVar.C1 = 2;
                                        ohbVar.h1.E(1);
                                    }
                                    ohbVar.D1 = 2;
                                    jhbVar.g(true);
                                    break;
                                }
                            } else {
                                if (ohbVar.D1 == 3 || (ohbVar.n1.isEmpty() && ohbVar.o1.isEmpty())) {
                                    ohbVar.C1 = 3;
                                    ohbVar.h1.E(1);
                                }
                                ohbVar.D1 = 3;
                                jhbVar.g(true);
                                break;
                            }
                        } else {
                            if (ohbVar.D1 == 1 || ohbVar.C0().isEmpty()) {
                                ohbVar.C1 = 1;
                                ohbVar.h1.E(1);
                            }
                            ohbVar.D1 = 1;
                            jhbVar.g(true);
                            break;
                        }
                    } else {
                        new vgb(context, ohbVar.a, ohbVar.A1, ohbVar.i1, new bhb(jhbVar, r11), ohbVar.H0).show();
                        break;
                    }
                }
                break;
            case 10:
                ((ThemeActivity) obj2).z0((Context) obj, view, i, f);
                break;
            default:
                kkc kkcVar = (kkc) obj;
                yfc G5 = ((mhc) obj2).h3.G(i);
                if (G5 != null) {
                    kkcVar.k(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        d9c d9cVar;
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
                    qvb qvbVar = (qvb) g0Var.e.get(i);
                    if (qvbVar.a >= 100 && !qvbVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = fg6.M0(2131747472, "OpenInEditor");
                        String M02 = fg6.M0(2131745099, "ShareTheme");
                        TLRPC.TL_theme tL_theme = qvbVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (tL_theme == null || !tL_theme.creator) ? null : fg6.M0(2131743740, "ThemeSetUrl"), fg6.M0(2131751444, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        ds5 ds5Var = new ds5(f0Var, qvbVar, g0Var, b2);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.Q = charSequenceArr;
                        wdVar.R = iArr;
                        wdVar.N = ds5Var;
                        themeActivity.showDialog(wdVar);
                        wdVar.o(wdVar.L0.size() - 1, svb.x0(null, svb.q7, false), svb.x0(null, svb.p7, false));
                        break;
                    }
                }
                break;
            default:
                it1 it1Var = (it1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((b8c) ((f8c) obj2).s.c.get(i)).a;
                if (tL_forumTopic != null && (d9cVar = it1Var.a.g2) != null && d9cVar.l(tL_forumTopic, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // job
    public final Object f() {
        byte b = this.a;
        Object obj = this.c;
        eb0 eb0Var = (eb0) this.b;
        switch (b) {
            case 20:
                Iterable iterable = (Iterable) obj;
                fz9 fz9Var = (fz9) eb0Var.c;
                fz9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    fz9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(fz9.g(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((fz9) eb0Var.i).e(((Integer) r2.getValue()).intValue(), ti6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // z19
    public final void g(kw7 kw7Var) {
        o7c o7cVar = (o7c) this.b;
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
        r7c r7cVar = o7cVar.a;
        r7cVar.e.add(Integer.valueOf(tL_forumTopic.id));
        r7cVar.a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xj7
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                oqa oqaVar = (oqa) obj2;
                e eVar = oqaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((ut7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(yt7.L2, Long.valueOf(oqaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().c5(false);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                l7c l7cVar = ((x6c) obj2).b;
                l7cVar.getNotificationCenter().n(l7cVar, 4);
                l7cVar.getNotificationCenter().k(4, new Object[0]);
                l7cVar.finishFragment();
                l7cVar.getNotificationCenter().k(yt7.L2, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                break;
        }
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        npa npaVar = ((oqa) this.b).e2;
        float floatValue = ((Float) number).floatValue();
        float floatValue2 = ((Float) serializable).floatValue();
        float floatValue3 = ((Float) serializable2).floatValue();
        ProfileActivity profileActivity = (ProfileActivity) ((xu4) npaVar).b;
        RectF rectF = ProfileActivity.s7;
        profileActivity.W1((Canvas) obj, (tna) this.c, (RectF) obj2, floatValue, floatValue2, floatValue3);
    }

    @Override // rd9
    public final boolean o0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        vn2 vn2Var = (vn2) this.b;
        g61 g61Var = (g61) this.c;
        if4.b("wear-auth: /token delivered to " + ((String) vn2Var.e));
        g61Var.setLoading(false);
        x4d.d = null;
        qy0 qy0Var = x4d.c;
        if (qy0Var != null) {
            qy0Var.dismiss();
            x4d.c = null;
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        boolean z;
        fp5 fp5Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                f9a f9aVar = (f9a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    f9aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    db8 db8Var = new db8((Object) f9aVar, (Object) user, (Object) twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = db8Var;
                    S.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 6:
                ((Runnable) obj).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = yw6.b0((TLRPC.StickerSet) obj2);
                ConnectionsManager.getInstance(uic.t0).sendRequest(tL_stickers_deleteStickerSet, new sg2((byte) 9));
                break;
            case 9:
                ((ThemeActivity) obj2).y0((geb) obj);
                break;
            case 12:
                f0 f0Var = (f0) obj2;
                rvb rvbVar = (rvb) obj;
                f0Var.getClass();
                qh7.s1(rvbVar.F).J4(rvbVar, null, rvbVar == svb.J, true);
                HashMap hashMap = svb.H;
                if (rvbVar.b == null) {
                    z = false;
                } else {
                    if (svb.I == rvbVar) {
                        svb.t(svb.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (rvbVar == svb.J) {
                        svb.J = (rvb) hashMap.get("Dark Blue");
                    }
                    rvbVar.s();
                    svb.G.remove(rvbVar);
                    hashMap.remove(rvbVar.a);
                    mvb mvbVar = rvbVar.j0;
                    if (mvbVar != null) {
                        mvbVar.a();
                    }
                    svb.F.remove(rvbVar);
                    new File(rvbVar.b).delete();
                    svb.y1(true, false);
                }
                if (z) {
                    fp5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) fp5Var).W(true, true);
                }
                yt7.e().k(yt7.t4, new Object[0]);
                break;
            case 17:
                ((lfc) obj2).y0((byte[]) obj);
                break;
            case 22:
                msc mscVar = (msc) obj2;
                ((boolean[]) obj)[0] = true;
                mscVar.p0 = 17;
                Intent intent = new Intent(mscVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", mscVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", mscVar.a);
                try {
                    mscVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    if4.g(th, true);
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
                wdVar.dismiss();
                d1d d1dVar = new d1d();
                d1dVar.r = !((Boolean) obj).booleanValue();
                ((j1d) obj2).presentFragment(d1dVar);
                break;
            case 25:
                ((pxc) obj2).run();
                ((qy0) obj).dismiss();
                break;
            case 26:
                c cVar = (c) obj;
                p11 j = wdVar.j(i, true, true);
                j.d();
                g1d g1dVar = new g1d((j1d) obj2, j, b2);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.D0(new hb1((Object) cVar, (Object) new yy1((Object) cVar, (Object) g1dVar, (byte) 29), true, false, (byte) 3));
                break;
            default:
                q11.r((Activity) obj2, Uri.parse((String) obj), true, false);
                break;
        }
    }

    @Override // b9d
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

    public /* synthetic */ b7a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // z19
    public final void h() {
    }

    @Override // td9
    public final void j() {
    }

    @Override // td9
    public final void o(float f) {
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        vea veaVar = (vea) this.b;
        TLRPC.Message message = (TLRPC.Message) this.c;
        ul.e3(new ada(veaVar, message, message.id, (byte) 1));
    }

    private final void e(View view, float f, float f2) {
    }

    private final void l(View view, float f, float f2) {
    }

    private final void m(View view, float f, float f2) {
    }

    @Override // td9
    public final boolean c(float f, float f2, int i, View view) {
        mhc mhcVar = (mhc) this.b;
        lkc lkcVar = (lkc) this.c;
        yfc G = mhcVar.h3.G(i);
        if (G == null) {
            return false;
        }
        return lkcVar.h(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
