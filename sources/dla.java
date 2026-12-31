// default package

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dla implements ac2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ wue b;
    public final /* synthetic */ ela c;

    public dla(ela elaVar, int i, wue wueVar) {
        this.c = elaVar;
        this.a = i;
        this.b = wueVar;
    }

    public static thc a(fac facVar) {
        thc thcVar = new thc();
        thcVar.id = facVar.id;
        thcVar.from_id = facVar.from_id;
        thcVar.from_boosts_applied = facVar.from_boosts_applied;
        thcVar.peer_id = facVar.peer_id;
        thcVar.saved_peer_id = facVar.saved_peer_id;
        thcVar.date = facVar.date;
        thcVar.expire_date = facVar.expire_date;
        thcVar.action = facVar.action;
        thcVar.message = facVar.message;
        thcVar.flags = facVar.flags;
        thcVar.flags2 = facVar.flags2;
        thcVar.mentioned = facVar.mentioned;
        thcVar.media_unread = facVar.media_unread;
        thcVar.out = facVar.out;
        thcVar.unread = facVar.unread;
        thcVar.entities = facVar.entities;
        thcVar.via_bot_name = facVar.via_bot_name;
        thcVar.reply_markup = facVar.reply_markup;
        thcVar.views = facVar.views;
        thcVar.forwards = facVar.forwards;
        thcVar.replies = facVar.replies;
        thcVar.edit_date = facVar.edit_date;
        thcVar.silent = facVar.silent;
        thcVar.post = facVar.post;
        thcVar.from_scheduled = facVar.from_scheduled;
        thcVar.legacy = facVar.legacy;
        thcVar.edit_hide = facVar.edit_hide;
        thcVar.pinned = facVar.pinned;
        thcVar.fwd_from = facVar.fwd_from;
        thcVar.via_bot_id = facVar.via_bot_id;
        thcVar.via_business_bot_id = facVar.via_business_bot_id;
        thcVar.reply_to = facVar.reply_to;
        thcVar.post_author = facVar.post_author;
        thcVar.grouped_id = facVar.grouped_id;
        thcVar.reactions = facVar.reactions;
        thcVar.restriction_reason = facVar.restriction_reason;
        thcVar.ttl_period = facVar.ttl_period;
        thcVar.quick_reply_shortcut_id = facVar.quick_reply_shortcut_id;
        thcVar.effect = facVar.effect;
        thcVar.noforwards = facVar.noforwards;
        thcVar.invert_media = facVar.invert_media;
        thcVar.offline = facVar.offline;
        thcVar.factcheck = facVar.factcheck;
        thcVar.send_state = facVar.send_state;
        thcVar.fwd_msg_id = facVar.fwd_msg_id;
        thcVar.params = facVar.params;
        thcVar.random_id = facVar.random_id;
        thcVar.local_id = facVar.local_id;
        thcVar.dialog_id = facVar.dialog_id;
        thcVar.ttl = facVar.ttl;
        thcVar.destroyTime = facVar.destroyTime;
        thcVar.destroyTimeMillis = facVar.destroyTimeMillis;
        thcVar.layer = facVar.layer;
        thcVar.seq_in = facVar.seq_in;
        thcVar.seq_out = facVar.seq_out;
        thcVar.with_my_score = facVar.with_my_score;
        thcVar.replyMessage = facVar.replyMessage;
        thcVar.reqId = facVar.reqId;
        thcVar.realId = facVar.realId;
        thcVar.stickerVerified = facVar.stickerVerified;
        thcVar.isThreadMessage = facVar.isThreadMessage;
        thcVar.voiceTranscription = facVar.voiceTranscription;
        thcVar.voiceTranscriptionOpen = facVar.voiceTranscriptionOpen;
        thcVar.voiceTranscriptionRated = facVar.voiceTranscriptionRated;
        thcVar.voiceTranscriptionFinal = facVar.voiceTranscriptionFinal;
        thcVar.voiceTranscriptionForce = facVar.voiceTranscriptionForce;
        thcVar.voiceTranscriptionId = facVar.voiceTranscriptionId;
        thcVar.premiumEffectWasPlayed = facVar.premiumEffectWasPlayed;
        thcVar.originalLanguage = facVar.originalLanguage;
        thcVar.translatedToLanguage = facVar.translatedToLanguage;
        thcVar.translatedText = facVar.translatedText;
        thcVar.replyStory = facVar.replyStory;
        thcVar.quick_reply_shortcut = facVar.quick_reply_shortcut;
        return thcVar;
    }

    @Override // ac2
    public final boolean B0(long j) {
        return false;
    }

    @Override // ac2
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override // ac2
    public final boolean H() {
        return false;
    }

    @Override // ac2
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override // ac2
    public final boolean K() {
        return false;
    }

    @Override // ac2
    public final mj8 L1() {
        return null;
    }

    @Override // ac2
    public final int M() {
        return 0;
    }

    @Override // ac2
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
        int i2;
        TLRPC.Document document;
        apc apcVar;
        mfc mfcVar2;
        TLRPC.Document document2;
        TLRPC.Document document3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        tla tlaVar = this.c.s;
        z77 messageObject = hc2Var.getMessageObject();
        mfc r1 = z77.r1(messageObject);
        if (mfcVar == null || messageObject == null || !(r1 instanceof hgc)) {
            return;
        }
        hgc hgcVar = (hgc) r1;
        lyb lybVar = mfcVar.geo;
        wue wueVar = this.b;
        int i3 = -1;
        int i4 = this.a;
        if (lybVar != null) {
            if (pm.L1(tlaVar.k1)) {
                bw8 bw8Var = new bw8(3, (byte) 1);
                bw8Var.setResourceProvider(wueVar);
                thc thcVar = new thc();
                thcVar.local_id = -1;
                thcVar.peer_id = gg7.w1(i4).C1(tlaVar.c1);
                xfc xfcVar = new xfc();
                xfcVar.geo = mfcVar.geo;
                String str = mfcVar.address;
                if (str == null) {
                    str = (tocVar == null || (tL_textWithEntities = tocVar.text) == null) ? "" : tL_textWithEntities.text;
                }
                xfcVar.address = str;
                thcVar.media = xfcVar;
                bw8Var.Y0 = false;
                bw8Var.O0(new z77(zhf.w0, thcVar, false, false));
                tlaVar.k1.presentFragment(bw8Var);
                return;
            }
            return;
        }
        if (z77.Z2(mfcVar.document)) {
            zw2.e().m(tlaVar.k1.getParentActivity());
            zw2.e().l(new bla(this, hgcVar, tocVar, hc2Var));
            zw2 e = zw2.e();
            TLRPC.Document document4 = mfcVar.document;
            e.j(document4, null, "", null, null, z77.T2(document4) ? 2 : 0, false, hc2Var.getMessageObject(), this.b, ws7.d3);
            return;
        }
        fac facVar = messageObject.k;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        mfc mfcVar3 = hgcVar.attached_media;
        if (mfcVar3 != null && mfcVar3.geo == null && ((document3 = mfcVar3.document) == null || z77.Y4(document3))) {
            i2 = mfcVar3 == mfcVar ? arrayList2.size() : -1;
            thc a = a(facVar);
            a.media = mfcVar3;
            arrayList2.add(new ps0(i4, (fac) a, false, true, (byte) 6));
            arrayList.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (apcVar = hgcVar.results) != null && (mfcVar2 = apcVar.solution_media) != null && mfcVar2.geo == null && ((document2 = mfcVar2.document) == null || z77.Y4(document2))) {
            if (mfcVar2 == mfcVar) {
                i2 = arrayList2.size();
            }
            thc a2 = a(facVar);
            a2.media = mfcVar2;
            apc apcVar2 = hgcVar.results;
            a2.message = apcVar2.solution;
            a2.entities = apcVar2.solution_entities;
            arrayList2.add(new ps0(i4, (fac) a2, false, true, (byte) 7));
            arrayList.add(-3);
        }
        d0f.b(hgcVar.poll, zhf.h(i4).e());
        soc socVar = hgcVar.poll;
        ArrayList<toc> arrayList3 = socVar.shuffled_answers;
        if (arrayList3 == null) {
            arrayList3 = socVar.answers;
        }
        int i5 = i2;
        int i6 = 0;
        while (i6 < arrayList3.size()) {
            toc tocVar2 = arrayList3.get(i6);
            mfc mfcVar4 = tocVar2.media;
            if (mfcVar4 != null && mfcVar4.geo == null && ((document = mfcVar4.document) == null || z77.Y4(document))) {
                if (tocVar2.unshuffled_index == i) {
                    i5 = arrayList2.size();
                }
                int i7 = i5;
                thc a3 = a(facVar);
                a3.media = mfcVar4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = tocVar2.text;
                a3.message = tL_textWithEntities2.text;
                a3.entities = tL_textWithEntities2.entities;
                arrayList2.add(new ps0(i4, (fac) a3, false, true, (byte) 8));
                arrayList.add(Integer.valueOf(tocVar2.unshuffled_index));
                i5 = i7;
            }
            i6++;
            i3 = -1;
        }
        if (i5 <= i3 || arrayList2.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList;
        PhotoViewer.q0().U1(null, tlaVar.k1, wueVar);
        PhotoViewer.q0().o1(arrayList2, i5, tlaVar.c1, 0L, 0L, new cla(this));
    }

    @Override // ac2
    public final boolean N1(long j) {
        return false;
    }

    @Override // ac2
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override // ac2
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override // ac2
    public final fv1 R() {
        return null;
    }

    @Override // ac2
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override // ac2
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override // ac2
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override // ac2
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override // ac2
    public final boolean X() {
        return false;
    }

    @Override // ac2
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override // ac2
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
        hba.B(this.a).v0(hc2Var.getMessageObject(), arrayList, null);
    }

    @Override // ac2
    public final boolean b0() {
        return true;
    }

    @Override // ac2
    public final boolean c() {
        return true;
    }

    @Override // ac2
    public final boolean d2(int i) {
        return false;
    }

    @Override // ac2
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    @Override // ac2
    public final boolean h1() {
        return false;
    }

    @Override // ac2, tl1
    public final boolean i() {
        return true;
    }

    @Override // ac2
    public final /* synthetic */ boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override // ac2
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override // ac2
    public final bte j2() {
        return null;
    }

    @Override // ac2
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override // ac2
    public final void q1(hc2 hc2Var, int i) {
        if (i == 80) {
            e eVar = this.c.s.k1;
            z77 messageObject = hc2Var.getMessageObject();
            eo eoVar = do8.K1;
            if (eVar == null || eVar.getParentActivity() == null) {
                return;
            }
            eVar.showDialog(new do8(eVar.getContext(), eVar.getCurrentAccount(), messageObject, eVar.getResourceProvider()));
        }
    }

    @Override // ac2
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override // ac2
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override // ac2
    public final String u(long j) {
        return null;
    }

    @Override // ac2
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override // ac2
    public final int x0() {
        return 0;
    }

    @Override // ac2
    public final boolean y1() {
        return false;
    }

    @Override // ac2
    public final void E1() {
    }

    @Override // ac2
    public final void W0() {
    }

    @Override // ac2
    public final void Z1() {
    }

    @Override // ac2
    public final void i2() {
    }

    @Override // ac2
    public final void m() {
    }

    @Override // ac2
    public final void s() {
    }

    @Override // ac2
    public final void s0() {
    }

    @Override // ac2
    public final void A(hc2 hc2Var) {
    }

    @Override // ac2
    public final void D(hc2 hc2Var) {
    }

    @Override // ac2
    public final void F0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void J1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void K1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void S(z77 z77Var) {
    }

    @Override // ac2
    public final void U0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void W(int i) {
    }

    @Override // ac2
    public final void X0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Y0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Z0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void a2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void d0(z77 z77Var) {
    }

    @Override // ac2
    public final void e0(String str) {
    }

    @Override // ac2
    public final void e1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void i0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void k2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void n1(w77 w77Var) {
    }

    @Override // ac2
    public final void q(hc2 hc2Var) {
    }

    @Override // ac2
    public final void w1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override // ac2
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ac2
    public final void M1(String str, String str2) {
    }

    @Override // ac2
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // ac2
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override // ac2
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ac2
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override // ac2
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override // ac2
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override // ac2
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // ac2
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override // ac2
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // ac2
    public final void P0(hc2 hc2Var, float f, float f2) {
    }

    @Override // ac2
    public final void X1(hc2 hc2Var, float f, float f2) {
    }

    @Override // ac2
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void d1(hc2 hc2Var, float f, float f2) {
    }

    @Override // ac2
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override // ac2
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void w(hc2 hc2Var, float f, float f2) {
    }

    @Override // ac2
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f, float f2) {
    }

    @Override // ac2
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override // ac2
    public final void r0(hc2 hc2Var, float f, float f2, boolean z) {
    }

    @Override // ac2
    public final void G(hc2 hc2Var, int i, float f, float f2, boolean z) {
    }

    @Override // ac2
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f, float f2) {
    }

    @Override // ac2
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f, float f2, boolean z) {
    }

    @Override // ac2
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
