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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j2a implements md, dw6, QuickAckDelegate, fj7, ac9, kv2, bc9, an8, h09, cc9, nmb, OnSuccessListener, d7d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j2a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ac9
    public final void J(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // an8
    public final void a(TLRPC.MessageMedia messageMedia) {
        izb izbVar = (izb) this.b;
        bw1 bw1Var = (bw1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = izbVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        izbVar.H.k.media = messageMedia;
        bw1Var.getSendMessagesHelper().s(izbVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // kv2
    public final void accept(Object obj) {
        ikb ikbVar = (ikb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        o63 o63Var = (o63) obj;
        hkb hkbVar = new hkb(o63Var.b, qdf.l3(o63Var.a, o63Var.c));
        ikbVar.c.add(hkbVar);
        long j = o63Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = ikbVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            ikbVar.g(hkbVar);
        }
    }

    @Override // dw6
    public final void b(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((cw6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = sx3.c(((cw6) arrayList.get(i)).a);
                    if (sx3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        i7c i7cVar;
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
                    utb utbVar = (utb) g0Var.e.get(i);
                    if (utbVar.a >= 100 && !utbVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = of6.M0(2131747511, "OpenInEditor");
                        String M02 = of6.M0(2131745141, "ShareTheme");
                        TLRPC.TL_theme tL_theme = utbVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (tL_theme == null || !tL_theme.creator) ? null : of6.M0(2131743784, "ThemeSetUrl"), of6.M0(2131751443, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        nr5 nr5Var = new nr5(f0Var, utbVar, g0Var, b2);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.Q = charSequenceArr;
                        pdVar.R = iArr;
                        pdVar.N = nr5Var;
                        themeActivity.showDialog(pdVar);
                        pdVar.l(pdVar.O0.size() - 1, wtb.w0(null, wtb.q7, false), wtb.w0(null, wtb.p7, false));
                        break;
                    }
                }
                break;
            default:
                ct1 ct1Var = (ct1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((g6c) ((k6c) obj2).s.c.get(i)).a;
                if (tL_forumTopic != null && (i7cVar = ct1Var.a.g2) != null && i7cVar.l(tL_forumTopic, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // h09
    public final void e(su7 su7Var) {
        t5c t5cVar = (t5c) this.b;
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
        w5c w5cVar = t5cVar.a;
        w5cVar.e.add(Integer.valueOf(tL_forumTopic.id));
        w5cVar.a0();
    }

    @Override // ac9
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // ac9
    public final void h(float f, float f2, int i, View view) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                mfb mfbVar = (mfb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = mfbVar.M;
                zl6 zl6Var = mfbVar.b;
                ffb ffbVar = mfbVar.y;
                HashMap hashMap = mfbVar.d;
                ArrayList arrayList3 = mfbVar.c;
                rfb rfbVar = mfbVar.a0;
                by0 by0Var = rfbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    bfb bfbVar = (bfb) arrayList2.get(i);
                    int i2 = bfbVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            if (i2 == 9) {
                                byte b2 = bfbVar.q;
                                if (b2 != 0) {
                                    byte b3 = 5;
                                    if (b2 != 1) {
                                        if (b2 != 5) {
                                            if (b2 == 6) {
                                                rfbVar.w1 = false;
                                                mfbVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = mfbVar.getContext();
                                            int i4 = rfb.T1;
                                            pd pdVar = new pd(3, rfbVar.H0, context2);
                                            pdVar.q(500L);
                                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                                            getgroupcallstreamrtmpurl.live_story = true;
                                            TLRPC.InputPeer inputPeer = rfbVar.i1;
                                            if (inputPeer == null) {
                                                inputPeer = new TLRPC.TL_inputPeerSelf();
                                            }
                                            getgroupcallstreamrtmpurl.peer = inputPeer;
                                            ConnectionsManager.getInstance(rfbVar.a).sendRequest(getgroupcallstreamrtmpurl, new ss8(mfbVar, pdVar, getgroupcallstreamrtmpurl, (byte) 23));
                                            break;
                                        }
                                    } else {
                                        TLRPC.InputPeer inputPeer2 = rfbVar.i1;
                                        long m = inputPeer2 != null ? uh3.m(inputPeer2) : xgc.h(rfbVar.a).e();
                                        int i5 = rfb.T1;
                                        by5 I = by5.I(mfbVar, rfbVar.H0, view);
                                        I.b(R.drawable.msg_addfolder, of6.M0(2131744428, null), new gwa(mfbVar, m, b3), false);
                                        I.k();
                                        by5.e(I, yg7.s1(rfbVar.a).O1().A(m, true), rfbVar.q1, false, null, new ow9(mfbVar, I, (byte) 14));
                                        I.c0();
                                        break;
                                    }
                                } else {
                                    wfb wfbVar = rfbVar.S1;
                                    if (wfbVar != null) {
                                        wfbVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof pqb) {
                            pqb pqbVar = (pqb) view;
                            pqbVar.setChecked(!pqbVar.d());
                            bfbVar.k = pqbVar.d();
                            byte b4 = bfbVar.c;
                            if (b4 != 0) {
                                if (b4 != 1) {
                                    if (b4 == 2) {
                                        rfbVar.r1 = pqbVar.d();
                                        mfbVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = pqbVar.d();
                                    rfbVar.t1 = d;
                                    boolean z = rfbVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                    rtb rtbVar = rfbVar.H0;
                                    if (d) {
                                        t31 G = new b41(by0Var, rtbVar).G(R.raw.msg_story_keep, 4, of6.M0(z ? 2131744347 : 2131744311, null));
                                        G.j = 5000;
                                        G.k(true);
                                    } else {
                                        t31 G2 = new b41(by0Var, rtbVar).G(R.raw.fire_on, 4, of6.M0(z ? 2131744348 : 2131744325, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    }
                                    mfbVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = pqbVar.d();
                                rfbVar.s1 = d2;
                                r11 = rfbVar.D1 == 4 ? (byte) 1 : (byte) 0;
                                rtb rtbVar2 = rfbVar.H0;
                                if (!d2) {
                                    t31 G3 = new b41(by0Var, rtbVar2).G(R.raw.passcode_lock_close, 4, of6.M0(r11 != 0 ? 2131744323 : 2131744324, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                    break;
                                } else {
                                    t31 G4 = new b41(by0Var, rtbVar2).G(R.raw.ic_save_to_gallery, 4, of6.M0(r11 != 0 ? 2131744309 : 2131744310, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!bfbVar.n || !rfbVar.v1) {
                        byte b5 = bfbVar.i;
                        if (b5 != 1) {
                            if (b5 != 3) {
                                if (b5 != 2) {
                                    if (b5 != 4) {
                                        if (b5 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            rfbVar.D1 = bfbVar.i;
                                            ffbVar.d.a();
                                        } else {
                                            TLRPC.Chat chat = bfbVar.h;
                                            if (chat != null) {
                                                long j = chat.id;
                                                int i6 = rfb.T1;
                                                if (rfbVar.E0(chat) > 200) {
                                                    try {
                                                        mfbVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rfbVar.H0, mfbVar.getContext());
                                                    String M0 = of6.M0(2131749140, null);
                                                    pd pdVar2 = alertDialog$Builder.a;
                                                    pdVar2.S = M0;
                                                    pdVar2.U = of6.M0(2131749139, null);
                                                    z00.u(null, 2131747545, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            zl6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    mfbVar.j(true);
                                                } else {
                                                    TLRPC.Chat M02 = yg7.s1(rfbVar.a).M0(Long.valueOf(j));
                                                    TLRPC.ChatFull N0 = yg7.s1(rfbVar.a).N0(j);
                                                    if (N0 == null || (chatParticipants = N0.participants) == null || (arrayList = chatParticipants.participants) == null || arrayList.isEmpty() || N0.participants.participants.size() < N0.participants_count - 1) {
                                                        pd pdVar3 = mfbVar.H;
                                                        if (pdVar3 != null) {
                                                            pdVar3.dismiss();
                                                            mfbVar.H = null;
                                                        }
                                                        mfbVar.I = j;
                                                        pd pdVar4 = new pd(3, rfbVar.H0, mfbVar.getContext());
                                                        mfbVar.H = pdVar4;
                                                        pdVar4.q(50L);
                                                        oj7 a0 = oj7.a0(rfbVar.a);
                                                        a0.a.c(new i69(mfbVar, M02, a0, j));
                                                    } else {
                                                        mfbVar.e(j, N0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(mfbVar.J)) {
                                                        ffbVar.setText("");
                                                        mfbVar.J = null;
                                                        mfbVar.h(false);
                                                    }
                                                }
                                            } else {
                                                TLRPC.User user = bfbVar.g;
                                                if (user != null) {
                                                    if (mfbVar.a == 0) {
                                                        rfbVar.D1 = 0;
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
                                                        zl6Var.k(j2, Boolean.FALSE);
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
                                                        if (!TextUtils.isEmpty(mfbVar.J)) {
                                                            ffbVar.setText("");
                                                            mfbVar.J = null;
                                                            mfbVar.h(false);
                                                        }
                                                        zl6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    mfbVar.j(true);
                                                }
                                            }
                                        }
                                        mfbVar.g(true);
                                        mfbVar.f(true);
                                        ffbVar.M = true;
                                        break;
                                    } else {
                                        if (rfbVar.D1 == 4) {
                                            rfbVar.C1 = 4;
                                            rfbVar.h1.D(1);
                                        }
                                        rfbVar.D1 = 4;
                                        mfbVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (rfbVar.D1 == 2) {
                                        rfbVar.C1 = 2;
                                        rfbVar.h1.D(1);
                                    }
                                    rfbVar.D1 = 2;
                                    mfbVar.g(true);
                                    break;
                                }
                            } else {
                                if (rfbVar.D1 == 3 || (rfbVar.n1.isEmpty() && rfbVar.o1.isEmpty())) {
                                    rfbVar.C1 = 3;
                                    rfbVar.h1.D(1);
                                }
                                rfbVar.D1 = 3;
                                mfbVar.g(true);
                                break;
                            }
                        } else {
                            if (rfbVar.D1 == 1 || rfbVar.C0().isEmpty()) {
                                rfbVar.C1 = 1;
                                rfbVar.h1.D(1);
                            }
                            rfbVar.D1 = 1;
                            mfbVar.g(true);
                            break;
                        }
                    } else {
                        new xeb(context, rfbVar.a, rfbVar.A1, rfbVar.i1, new dfb(mfbVar, r11), rfbVar.H0).show();
                        break;
                    }
                }
                break;
            case 10:
                ((ThemeActivity) obj2).z0((Context) obj, view, i, f);
                break;
            default:
                nic nicVar = (nic) obj;
                bec G5 = ((pfc) obj2).g3.G(i);
                if (G5 != null) {
                    nicVar.f(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fj7
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                toa toaVar = (toa) obj2;
                e eVar = toaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((zr7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(ds7.J2, Long.valueOf(toaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().a5(false);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                q5c q5cVar = ((b5c) obj2).b;
                q5cVar.getNotificationCenter().n(q5cVar, 4);
                q5cVar.getNotificationCenter().k(4, new Object[0]);
                q5cVar.finishFragment();
                q5cVar.getNotificationCenter().k(ds7.J2, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                break;
        }
    }

    @Override // nmb
    public final Object m() {
        byte b = this.a;
        Object obj = this.c;
        ya0 ya0Var = (ya0) this.b;
        switch (b) {
            case 20:
                Iterable iterable = (Iterable) obj;
                mx9 mx9Var = (mx9) ya0Var.c;
                mx9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    mx9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(mx9.g(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((mx9) ya0Var.i).e(((Integer) r2.getValue()).intValue(), ci6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        boolean z;
        qo5 qo5Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yk3 yk3Var = (yk3) obj2;
                yk3Var.getClass();
                pdVar.dismiss();
                yk3Var.M0.getDownloadController().j((ArrayList) obj);
                yk3Var.Q(false);
                break;
            case 3:
                m7a m7aVar = (m7a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    m7aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    n98 n98Var = new n98((Object) m7aVar, (Object) user, (Object) twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = n98Var;
                    S.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 6:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = gw6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(xgc.t0).sendRequest(tL_stickers_deleteStickerSet, new ng2((byte) 9));
                break;
            case 9:
                ((ThemeActivity) obj2).y0((heb) obj);
                break;
            case 12:
                f0 f0Var = (f0) obj2;
                vtb vtbVar = (vtb) obj;
                f0Var.getClass();
                yg7.s1(vtbVar.F).H4(vtbVar, null, vtbVar == wtb.J, true);
                HashMap hashMap = wtb.H;
                if (vtbVar.b == null) {
                    z = false;
                } else {
                    if (wtb.I == vtbVar) {
                        wtb.t(wtb.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (vtbVar == wtb.J) {
                        wtb.J = (vtb) hashMap.get("Dark Blue");
                    }
                    vtbVar.s();
                    wtb.G.remove(vtbVar);
                    hashMap.remove(vtbVar.a);
                    qtb qtbVar = vtbVar.j0;
                    if (qtbVar != null) {
                        qtbVar.a();
                    }
                    wtb.F.remove(vtbVar);
                    new File(vtbVar.b).delete();
                    wtb.w1(true, false);
                }
                if (z) {
                    qo5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) qo5Var).W(true, true);
                }
                ds7.e().k(ds7.r4, new Object[0]);
                break;
            case 17:
                ((odc) obj2).y0((byte[]) obj);
                break;
            case 22:
                pqc pqcVar = (pqc) obj2;
                ((boolean[]) obj)[0] = true;
                pqcVar.p0 = 17;
                Intent intent = new Intent(pqcVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", pqcVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", pqcVar.a);
                try {
                    pqcVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    ue4.g(th, true);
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
                pdVar.dismiss();
                gzc gzcVar = new gzc();
                gzcVar.r = !((Boolean) obj).booleanValue();
                ((mzc) obj2).presentFragment(gzcVar);
                break;
            case 25:
                ((imc) obj2).run();
                ((ky0) obj).dismiss();
                break;
            case 26:
                c cVar = (c) obj;
                j11 g = pdVar.g(i, true, true);
                g.d();
                jzc jzcVar = new jzc((mzc) obj2, g, b2);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.D0(new bb1((Object) cVar, (Object) new ty1((Object) cVar, (Object) jzcVar, (byte) 29), true, false, (byte) 3));
                break;
            default:
                k11.r((Activity) obj2, Uri.parse((String) obj), true, false);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        rn2 rn2Var = (rn2) this.b;
        a61 a61Var = (a61) this.c;
        ue4.b("wear-auth: /token delivered to " + ((String) rn2Var.e));
        a61Var.setLoading(false);
        a3d.d = null;
        ky0 ky0Var = a3d.c;
        if (ky0Var != null) {
            ky0Var.dismiss();
            a3d.c = null;
        }
    }

    @Override // d7d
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

    @Override // h09
    public final void f() {
    }

    @Override // cc9
    public final void g() {
    }

    @Override // cc9
    public final void l(float f) {
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        cda cdaVar = (cda) this.b;
        TLRPC.Message message = (TLRPC.Message) this.c;
        ol.d3(new gba(cdaVar, message, message.id, (byte) 1));
    }

    private final void d(View view, float f, float f2) {
    }

    private final void j(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override // cc9
    public final boolean h(float f, float f2, int i, View view) {
        pfc pfcVar = (pfc) this.b;
        oic oicVar = (oic) this.c;
        bec G = pfcVar.g3.G(i);
        if (G == null) {
            return false;
        }
        return oicVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
