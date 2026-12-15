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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class asa implements sd2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ cyb b;
    public final /* synthetic */ csa c;

    public asa(csa csaVar, int i, cyb cybVar) {
        this.c = csaVar;
        this.a = i;
        this.b = cybVar;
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

    @Override // sd2
    public final /* synthetic */ boolean A1(db7 db7Var) {
        return ds1.a(db7Var);
    }

    @Override // sd2
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override // sd2
    public final kwb B2() {
        return null;
    }

    @Override // sd2
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // sd2
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // sd2
    public final void G1(yd2 yd2Var, int i) {
        if (i == 80) {
            e eVar = this.c.s.y1;
            db7 messageObject = yd2Var.getMessageObject();
            pn pnVar = sr8.H1;
            if (eVar == null || eVar.getParentActivity() == null) {
                return;
            }
            eVar.showDialog(new sr8(eVar.getContext(), eVar.getCurrentAccount(), messageObject, eVar.getResourceProvider()));
        }
    }

    @Override // sd2
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    @Override // sd2
    public final int I0() {
        return 0;
    }

    @Override // sd2
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    @Override // sd2
    public final boolean M1() {
        return false;
    }

    @Override // sd2
    public final boolean N0(long j) {
        return false;
    }

    @Override // sd2
    public final boolean P() {
        return false;
    }

    @Override // sd2
    public final boolean R() {
        return false;
    }

    @Override // sd2
    public final boolean S1(bn bnVar) {
        return false;
    }

    @Override // sd2
    public final int W() {
        return 0;
    }

    @Override // sd2
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sd2
    public final int Y(yd2 yd2Var) {
        return 0;
    }

    @Override // sd2
    public final an8 Y1() {
        return null;
    }

    @Override // sd2
    public final qw1 a0() {
        return null;
    }

    @Override // sd2
    public final boolean b() {
        return true;
    }

    @Override // sd2
    public final boolean b2(long j) {
        return false;
    }

    @Override // sd2
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override // sd2
    public final boolean f0() {
        return false;
    }

    @Override // sd2
    public final boolean f2(db7 db7Var) {
        return true;
    }

    @Override // sd2
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override // sd2
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sd2
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override // sd2
    public final boolean k0() {
        return true;
    }

    @Override // sd2
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    @Override // sd2
    public final boolean m() {
        return true;
    }

    @Override // sd2
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        TLRPC.Document document;
        TLRPC.PollResults pollResults;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Document document2;
        TLRPC.Document document3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        tsa tsaVar = this.c.s;
        db7 messageObject = yd2Var.getMessageObject();
        TLRPC.MessageMedia n1 = db7.n1(messageObject);
        if (messageMedia == null || messageObject == null || !(n1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        cyb cybVar = this.b;
        int i4 = this.a;
        if (geoPoint != null) {
            if (bm.K1(tsaVar.y1)) {
                ura uraVar = new ura(3);
                uraVar.setResourceProvider(cybVar);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = oj7.s1(i4).y1(tsaVar.m1);
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                uraVar.V0 = false;
                uraVar.H0(new db7(ilc.t0, tL_message, false, false));
                tsaVar.y1.presentFragment(uraVar);
                return;
            }
            return;
        }
        if (db7.P2(messageMedia.document)) {
            iz2.e().m(tsaVar.y1.getParentActivity());
            iz2.e().l(new vra(this, tL_messageMediaPoll, pollAnswer, yd2Var));
            iz2 e = iz2.e();
            TLRPC.Document document4 = messageMedia.document;
            e.j(document4, null, "", null, null, db7.J2(document4) ? 2 : 0, false, yd2Var.getMessageObject(), this.b, uv7.d3);
            return;
        }
        TLRPC.Message message2 = messageObject.k;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || db7.M4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList2.size() : -1;
            TLRPC.TL_message a = a(message2);
            a.media = messageMedia3;
            arrayList2.add(new wra(i4, a, false, true));
            arrayList.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || db7.M4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList2.size();
            }
            TLRPC.TL_message a2 = a(message2);
            a2.media = messageMedia2;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            a2.message = pollResults2.solution;
            a2.entities = pollResults2.solution_entities;
            arrayList2.add(new xra(i4, a2, false, true));
            arrayList.add(-3);
        }
        int i5 = i4;
        n3c.b(tL_messageMediaPoll.poll, ilc.h(i4).e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList3 = poll.shuffled_answers;
        if (arrayList3 == null) {
            arrayList3 = poll.answers;
        }
        int i6 = 0;
        while (i6 < arrayList3.size()) {
            TLRPC.PollAnswer pollAnswer2 = arrayList3.get(i6);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || db7.M4(document))) {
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
                arrayList2.add(new yra(i3, a3, false, true));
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
        PhotoViewer.r0().T1(null, tsaVar.y1, cybVar);
        PhotoViewer.r0().n1(arrayList2, i2, tsaVar.m1, 0L, 0L, new zra(this));
    }

    @Override // sd2
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
        tga.B(this.a).v0(yd2Var.getMessageObject(), arrayList, null);
    }

    @Override // sd2
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override // sd2
    public final boolean w2(int i) {
        return false;
    }

    @Override // sd2
    public final String x(long j) {
        return null;
    }

    @Override // sd2
    public final boolean y2(yd2 yd2Var, db7 db7Var) {
        return false;
    }

    @Override // sd2
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // sd2
    public final boolean z1() {
        return false;
    }

    @Override // sd2
    public final void D0() {
    }

    @Override // sd2
    public final void E(yd2 yd2Var) {
    }

    @Override // sd2
    public final void E1(ab7 ab7Var) {
    }

    @Override // sd2
    public final void E2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void K(yd2 yd2Var) {
    }

    @Override // sd2
    public final void L1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void Q1() {
    }

    @Override // sd2
    public final void R0(yd2 yd2Var) {
    }

    @Override // sd2
    public final void W1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void X(yd2 yd2Var) {
    }

    @Override // sd2
    public final void X1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void Z(yd2 yd2Var) {
    }

    @Override // sd2
    public final void a1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void b0(db7 db7Var) {
    }

    @Override // sd2
    public final void d2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void e0(int i) {
    }

    @Override // sd2
    public final void f1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void k1() {
    }

    @Override // sd2
    public final void l0(db7 db7Var) {
    }

    @Override // sd2
    public final void n0(String str) {
    }

    @Override // sd2
    public final void n1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void p1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void q() {
    }

    @Override // sd2
    public final void r(yd2 yd2Var) {
    }

    @Override // sd2
    public final void s1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void s2() {
    }

    @Override // sd2
    public final void t0(yd2 yd2Var) {
    }

    @Override // sd2
    public final void t2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void u() {
    }

    @Override // sd2
    public final void y1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void z2() {
    }

    @Override // sd2
    public final void D1(yd2 yd2Var, boolean z) {
    }

    @Override // sd2
    public final void G0(yd2 yd2Var, long j) {
    }

    @Override // sd2
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
    }

    @Override // sd2
    public final void Q0(yd2 yd2Var, boolean z) {
    }

    @Override // sd2
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sd2
    public final void a2(String str, String str2) {
    }

    @Override // sd2
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // sd2
    public final void c2(yd2 yd2Var, kc8 kc8Var) {
    }

    @Override // sd2
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // sd2
    public final void o0(yd2 yd2Var, int i) {
    }

    @Override // sd2
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sd2
    public final void B(yd2 yd2Var, float f, float f2) {
    }

    @Override // sd2
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // sd2
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // sd2
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // sd2
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override // sd2
    public final void b1(yd2 yd2Var, float f, float f2) {
    }

    @Override // sd2
    public final void q2(yd2 yd2Var, float f, float f2) {
    }

    @Override // sd2
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // sd2
    public final void w1(yd2 yd2Var, float f, float f2) {
    }

    @Override // sd2
    public final void y0(yd2 yd2Var, int i, int i2) {
    }

    @Override // sd2
    public final void C0(yd2 yd2Var, float f, float f2, boolean z) {
    }

    @Override // sd2
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // sd2
    public final void d0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // sd2
    public final void N(yd2 yd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // sd2
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // sd2
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // sd2
    public final void I1(db7 db7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
