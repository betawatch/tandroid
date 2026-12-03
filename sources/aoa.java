// default package

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class aoa implements gd2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ stb b;
    public final /* synthetic */ coa c;

    public aoa(coa coaVar, int i, stb stbVar) {
        this.c = coaVar;
        this.a = i;
        this.b = stbVar;
    }

    public static TLRPC.TL_message a(TLRPC.Message message) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = message.id;
        tL_message.from_id = message.from_id;
        tL_message.from_boosts_applied = message.from_boosts_applied;
        tL_message.peer_id = message.peer_id;
        tL_message.saved_peer_id = message.saved_peer_id;
        tL_message.date = message.date;
        tL_message.expire_date = message.expire_date;
        tL_message.action = message.action;
        tL_message.message = message.message;
        tL_message.flags = message.flags;
        tL_message.flags2 = message.flags2;
        tL_message.mentioned = message.mentioned;
        tL_message.media_unread = message.media_unread;
        tL_message.out = message.out;
        tL_message.unread = message.unread;
        tL_message.entities = message.entities;
        tL_message.via_bot_name = message.via_bot_name;
        tL_message.reply_markup = message.reply_markup;
        tL_message.views = message.views;
        tL_message.forwards = message.forwards;
        tL_message.replies = message.replies;
        tL_message.edit_date = message.edit_date;
        tL_message.silent = message.silent;
        tL_message.post = message.post;
        tL_message.from_scheduled = message.from_scheduled;
        tL_message.legacy = message.legacy;
        tL_message.edit_hide = message.edit_hide;
        tL_message.pinned = message.pinned;
        tL_message.fwd_from = message.fwd_from;
        tL_message.via_bot_id = message.via_bot_id;
        tL_message.via_business_bot_id = message.via_business_bot_id;
        tL_message.reply_to = message.reply_to;
        tL_message.post_author = message.post_author;
        tL_message.grouped_id = message.grouped_id;
        tL_message.reactions = message.reactions;
        tL_message.restriction_reason = message.restriction_reason;
        tL_message.ttl_period = message.ttl_period;
        tL_message.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
        tL_message.effect = message.effect;
        tL_message.noforwards = message.noforwards;
        tL_message.invert_media = message.invert_media;
        tL_message.offline = message.offline;
        tL_message.factcheck = message.factcheck;
        tL_message.send_state = message.send_state;
        tL_message.fwd_msg_id = message.fwd_msg_id;
        tL_message.params = message.params;
        tL_message.random_id = message.random_id;
        tL_message.local_id = message.local_id;
        tL_message.dialog_id = message.dialog_id;
        tL_message.ttl = message.ttl;
        tL_message.destroyTime = message.destroyTime;
        tL_message.destroyTimeMillis = message.destroyTimeMillis;
        tL_message.layer = message.layer;
        tL_message.seq_in = message.seq_in;
        tL_message.seq_out = message.seq_out;
        tL_message.with_my_score = message.with_my_score;
        tL_message.replyMessage = message.replyMessage;
        tL_message.reqId = message.reqId;
        tL_message.realId = message.realId;
        tL_message.stickerVerified = message.stickerVerified;
        tL_message.isThreadMessage = message.isThreadMessage;
        tL_message.voiceTranscription = message.voiceTranscription;
        tL_message.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
        tL_message.voiceTranscriptionRated = message.voiceTranscriptionRated;
        tL_message.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
        tL_message.voiceTranscriptionForce = message.voiceTranscriptionForce;
        tL_message.voiceTranscriptionId = message.voiceTranscriptionId;
        tL_message.premiumEffectWasPlayed = message.premiumEffectWasPlayed;
        tL_message.originalLanguage = message.originalLanguage;
        tL_message.translatedToLanguage = message.translatedToLanguage;
        tL_message.translatedText = message.translatedText;
        tL_message.replyStory = message.replyStory;
        tL_message.quick_reply_shortcut = message.quick_reply_shortcut;
        return tL_message;
    }

    @Override // gd2
    public final boolean A1(pm pmVar) {
        return false;
    }

    @Override // gd2
    public final boolean E(md2 md2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // gd2
    public final boolean G0(md2 md2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // gd2
    public final ij8 J1() {
        return null;
    }

    @Override // gd2
    public final boolean K() {
        return false;
    }

    @Override // gd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // gd2
    public final boolean M() {
        return false;
    }

    @Override // gd2
    public final String M0(md2 md2Var) {
        return null;
    }

    @Override // gd2
    public final int N() {
        return 0;
    }

    @Override // gd2
    public final int P(md2 md2Var) {
        return 0;
    }

    @Override // gd2
    public final boolean P0(md2 md2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // gd2
    public final boolean R1(u87 u87Var) {
        return true;
    }

    @Override // gd2
    public final lw1 S() {
        return null;
    }

    @Override // gd2
    public final boolean V1(md2 md2Var, TLRPC.User user) {
        return false;
    }

    @Override // gd2
    public final boolean W1(md2 md2Var) {
        return false;
    }

    @Override // gd2
    public final boolean Z() {
        return false;
    }

    @Override // gd2
    public final CharacterStyle a0(md2 md2Var) {
        return null;
    }

    @Override // gd2
    public final boolean b() {
        return true;
    }

    @Override // gd2
    public final void b1(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
        dda.B(this.a).v0(md2Var.getMessageObject(), arrayList, null);
    }

    @Override // gd2
    public final boolean c0() {
        return true;
    }

    @Override // gd2
    public final boolean g() {
        return true;
    }

    @Override // gd2
    public final boolean i1() {
        return false;
    }

    @Override // gd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // gd2
    public final /* synthetic */ boolean j1(u87 u87Var) {
        return dq1.a(u87Var);
    }

    @Override // gd2
    public final boolean j2(md2 md2Var, u87 u87Var) {
        return false;
    }

    @Override // gd2
    public final boolean k0(md2 md2Var, boolean z) {
        return false;
    }

    @Override // gd2
    public final boolean k1(md2 md2Var, int i) {
        return false;
    }

    @Override // gd2
    public final asb l2() {
        return null;
    }

    @Override // gd2
    public final boolean o0(md2 md2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // gd2
    public final void p(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        TLRPC.Document document;
        TLRPC.PollResults pollResults;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Document document2;
        TLRPC.Document document3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        uoa uoaVar = this.c.s;
        u87 messageObject = md2Var.getMessageObject();
        TLRPC.MessageMedia n1 = u87.n1(messageObject);
        if (messageMedia == null || messageObject == null || !(n1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        stb stbVar = this.b;
        int i4 = this.a;
        if (geoPoint != null) {
            if (pl.J1(uoaVar.y1)) {
                una unaVar = new una(3);
                unaVar.setResourceProvider(stbVar);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = ah7.s1(i4).y1(uoaVar.m1);
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                unaVar.V0 = false;
                unaVar.G0(new u87(ygc.t0, tL_message, false, false));
                uoaVar.y1.presentFragment(unaVar);
                return;
            }
            return;
        }
        if (u87.O2(messageMedia.document)) {
            py2.e().m(uoaVar.y1.getParentActivity());
            py2.e().l(new vna(this, tL_messageMediaPoll, pollAnswer, md2Var));
            py2 e = py2.e();
            TLRPC.Document document4 = messageMedia.document;
            e.j(document4, null, "", null, null, u87.I2(document4) ? 2 : 0, false, md2Var.getMessageObject(), this.b, es7.d3);
            return;
        }
        TLRPC.Message message2 = messageObject.k;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || u87.K4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList2.size() : -1;
            TLRPC.TL_message a = a(message2);
            a.media = messageMedia3;
            arrayList2.add(new wna(i4, a, false, true));
            arrayList.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || u87.K4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList2.size();
            }
            TLRPC.TL_message a2 = a(message2);
            a2.media = messageMedia2;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            a2.message = pollResults2.solution;
            a2.entities = pollResults2.solution_entities;
            arrayList2.add(new xna(i4, a2, false, true));
            arrayList.add(-3);
        }
        int i5 = i4;
        yyb.b(tL_messageMediaPoll.poll, ygc.h(i4).e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList3 = poll.shuffled_answers;
        if (arrayList3 == null) {
            arrayList3 = poll.answers;
        }
        int i6 = 0;
        while (i6 < arrayList3.size()) {
            TLRPC.PollAnswer pollAnswer2 = arrayList3.get(i6);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || u87.K4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i2 = arrayList2.size();
                }
                TLRPC.TL_message a3 = a(message2);
                a3.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                a3.message = tL_textWithEntities2.text;
                a3.entities = tL_textWithEntities2.entities;
                i3 = i5;
                message = message2;
                arrayList2.add(new yna(i3, a3, false, true));
                arrayList.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            } else {
                int i7 = i5;
                message = message2;
                i3 = i7;
            }
            i6++;
            message2 = message;
            i5 = i3;
        }
        if (i2 <= -1 || arrayList2.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList;
        PhotoViewer.r0().T1(null, uoaVar.y1, stbVar);
        PhotoViewer.r0().n1(arrayList2, i2, uoaVar.m1, 0L, 0L, new zna(this));
    }

    @Override // gd2
    public final void q1(md2 md2Var, int i) {
        if (i == 80) {
            e eVar = this.c.s.y1;
            u87 messageObject = md2Var.getMessageObject();
            dn dnVar = bo8.H1;
            if (eVar == null || eVar.getParentActivity() == null) {
                return;
            }
            eVar.showDialog(new bo8(eVar.getContext(), eVar.getCurrentAccount(), messageObject, eVar.getResourceProvider()));
        }
    }

    @Override // gd2
    public final boolean s0(md2 md2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // gd2
    public final String u(long j) {
        return null;
    }

    @Override // gd2
    public final void u1(md2 md2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(md2Var.getContext(), str);
    }

    @Override // gd2
    public final boolean w0(md2 md2Var) {
        return false;
    }

    @Override // gd2
    public final boolean w1() {
        return false;
    }

    @Override // gd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // gd2
    public final void A(md2 md2Var) {
    }

    @Override // gd2
    public final void C0(md2 md2Var) {
    }

    @Override // gd2
    public final void G(md2 md2Var) {
    }

    @Override // gd2
    public final void G1(md2 md2Var) {
    }

    @Override // gd2
    public final void I1(md2 md2Var) {
    }

    @Override // gd2
    public final void J0(md2 md2Var) {
    }

    @Override // gd2
    public final void N0(md2 md2Var) {
    }

    @Override // gd2
    public final void N1(md2 md2Var) {
    }

    @Override // gd2
    public final void O(md2 md2Var) {
    }

    @Override // gd2
    public final void Q(md2 md2Var) {
    }

    @Override // gd2
    public final void Q0() {
    }

    @Override // gd2
    public final void T(u87 u87Var) {
    }

    @Override // gd2
    public final void T0(md2 md2Var) {
    }

    @Override // gd2
    public final void X0(md2 md2Var) {
    }

    @Override // gd2
    public final void Y(int i) {
    }

    @Override // gd2
    public final void Z0(md2 md2Var) {
    }

    @Override // gd2
    public final void d() {
    }

    @Override // gd2
    public final void d0(u87 u87Var) {
    }

    @Override // gd2
    public final void d2() {
    }

    @Override // gd2
    public final void e2(md2 md2Var) {
    }

    @Override // gd2
    public final void g0(String str) {
    }

    @Override // gd2
    public final void h() {
    }

    @Override // gd2
    public final void h1(md2 md2Var) {
    }

    @Override // gd2
    public final void j0(md2 md2Var) {
    }

    @Override // gd2
    public final void k2() {
    }

    @Override // gd2
    public final void l(md2 md2Var) {
    }

    @Override // gd2
    public final void m2(md2 md2Var) {
    }

    @Override // gd2
    public final void n1(r87 r87Var) {
    }

    @Override // gd2
    public final void r() {
    }

    @Override // gd2
    public final void r0() {
    }

    @Override // gd2
    public final void v1(md2 md2Var) {
    }

    @Override // gd2
    public final void z1() {
    }

    @Override // gd2
    public final void A0(md2 md2Var, boolean z) {
    }

    @Override // gd2
    public final void I0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gd2
    public final void K1(String str, String str2) {
    }

    @Override // gd2
    public final void M1(md2 md2Var, r88 r88Var) {
    }

    @Override // gd2
    public final void U(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // gd2
    public final void U1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // gd2
    public final void h0(md2 md2Var, int i) {
    }

    @Override // gd2
    public final void l0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gd2
    public final void l1(md2 md2Var, boolean z) {
    }

    @Override // gd2
    public final void u0(md2 md2Var, long j) {
    }

    @Override // gd2
    public final void y1(md2 md2Var, gr0 gr0Var) {
    }

    @Override // gd2
    public final void F(md2 md2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // gd2
    public final void F1(md2 md2Var, TLObject tLObject, boolean z) {
    }

    @Override // gd2
    public final void K0(md2 md2Var, float f, float f2) {
    }

    @Override // gd2
    public final void L(md2 md2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // gd2
    public final void a2(md2 md2Var, float f, float f2) {
    }

    @Override // gd2
    public final void f1(md2 md2Var, float f, float f2) {
    }

    @Override // gd2
    public final void h2(md2 md2Var, boolean z, boolean z2) {
    }

    @Override // gd2
    public final void n0(md2 md2Var, int i, int i2) {
    }

    @Override // gd2
    public final void r1(md2 md2Var, boolean z, boolean z2) {
    }

    @Override // gd2
    public final void v(md2 md2Var, float f, float f2) {
    }

    @Override // gd2
    public final void W(md2 md2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // gd2
    public final void q0(md2 md2Var, float f, float f2, boolean z) {
    }

    @Override // gd2
    public final void z(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // gd2
    public final void H(md2 md2Var, int i, float f, float f2, boolean z) {
    }

    @Override // gd2
    public final void U0(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // gd2
    public final void T1(md2 md2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // gd2
    public final void t1(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
