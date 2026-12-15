// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class db7 {
    public final Boolean a;
    public final byte b;
    public final long c;
    public final ArrayList e;
    public final SparseBooleanArray g;
    public final boolean i;
    public final boolean j;
    public final /* synthetic */ fb7 k;
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public db7(fb7 fb7Var, Boolean bool, int i, ArrayList arrayList, long j, SparseBooleanArray sparseBooleanArray) {
        LongSparseArray longSparseArray;
        int i2;
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        bb7 bb7Var;
        this.k = fb7Var;
        this.g = new SparseBooleanArray();
        this.a = bool;
        this.b = i;
        this.c = j;
        this.e = arrayList;
        if (sparseBooleanArray != null) {
            this.g = sparseBooleanArray;
        }
        int i3 = 0;
        while (i3 < arrayList.size()) {
            bb7 bb7Var2 = (bb7) arrayList.get(i3);
            if (i == 0 && sparseBooleanArray == null) {
                this.g.put(bb7Var2.f1(), true);
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            if (i != 1) {
                tL_message.date = ConnectionsManager.getInstance(bb7Var2.K1).getCurrentTime();
            } else {
                tL_message.date = bb7Var2.k.date;
            }
            TLRPC.Message message = bb7Var2.k;
            int i4 = bb7Var2.K1;
            tL_message.id = message.id;
            int i5 = i3;
            tL_message.grouped_id = message.grouped_id;
            tL_message.peer_id = message.peer_id;
            tL_message.from_id = message.from_id;
            tL_message.message = message.message;
            tL_message.rich_message = message.rich_message;
            tL_message.media = message.media;
            tL_message.action = message.action;
            tL_message.edit_date = 0;
            ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
            if (arrayList2 != null) {
                tL_message.entities.addAll(arrayList2);
            }
            boolean booleanValue = bool == null ? bb7Var2.k.out : bool.booleanValue();
            tL_message.out = booleanValue;
            if (booleanValue) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                tL_peerUser.user_id = glc.h(i4).e();
            }
            tL_message.unread = false;
            TLRPC.Message message2 = bb7Var2.k;
            tL_message.via_bot_id = message2.via_bot_id;
            tL_message.reply_markup = message2.reply_markup;
            tL_message.post = message2.post;
            tL_message.legacy = message2.legacy;
            tL_message.restriction_reason = message2.restriction_reason;
            TLRPC.Message message3 = message2.replyMessage;
            tL_message.replyMessage = message3;
            if (message3 == null && (bb7Var = bb7Var2.C) != null) {
                tL_message.replyMessage = bb7Var.k;
            }
            tL_message.reply_to = message2.reply_to;
            tL_message.invert_media = message2.invert_media;
            if (i == 0) {
                long e = glc.h(i4).e();
                j2 = 0;
                if (fb7Var.i) {
                    i2 = i4;
                } else {
                    TLRPC.Message message4 = bb7Var2.k;
                    messageFwdHeader = message4.fwd_from;
                    if (messageFwdHeader != null) {
                        if (bb7Var2.V2()) {
                            fb7Var.m = true;
                        } else {
                            fb7Var.h = true;
                        }
                        i2 = i4;
                    } else {
                        i2 = i4;
                        long j3 = message4.from_id.user_id;
                        if (j3 == 0 || message4.dialog_id != e || j3 != e) {
                            messageFwdHeader = new TLRPC.TL_messageFwdHeader();
                            messageFwdHeader.from_id = bb7Var2.k.from_id;
                            if (bb7Var2.V2()) {
                                fb7Var.m = true;
                            } else {
                                fb7Var.h = true;
                            }
                        }
                    }
                    if (messageFwdHeader != null) {
                        tL_message.fwd_from = messageFwdHeader;
                        tL_message.flags |= 4;
                    }
                    if (bb7Var2.d5()) {
                        tL_message.id = bb7Var2.Q0();
                        TLRPC.MessageFwdHeader messageFwdHeader2 = tL_message.fwd_from;
                        if (messageFwdHeader2 != null && messageFwdHeader2.from_id != null) {
                            messageFwdHeader2.from_id = (TLRPC.Peer) TLObject.deepCopy(bb7Var2.k.peer_id, new j57((byte) 22));
                            long n = si3.n(bb7Var2.k.from_id);
                            if (n > 0) {
                                tL_message.via_bot_id = n;
                            }
                        }
                    }
                }
                messageFwdHeader = null;
                if (messageFwdHeader != null) {
                }
                if (bb7Var2.d5()) {
                }
            } else {
                i2 = i4;
                j2 = 0;
            }
            cb7 cb7Var = new cb7(fb7Var, i2, tL_message, i);
            cb7Var.u1 = i == 0;
            cb7Var.t1 = true;
            if (!this.i) {
                ArrayList<TLRPC.MessageEntity> arrayList3 = cb7Var.k.entities;
                int size = arrayList3.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        break;
                    }
                    TLRPC.MessageEntity messageEntity = arrayList3.get(i6);
                    i6++;
                    if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                        this.i = true;
                        break;
                    }
                }
            }
            cb7Var.k.dialog_id = j;
            if (cb7Var.d1() != j2) {
                wa7 wa7Var = (wa7) this.d.get(cb7Var.d1(), null);
                if (wa7Var == null) {
                    wa7Var = new wa7();
                    this.d.put(cb7Var.d1(), wa7Var);
                }
                wa7Var.d.add(cb7Var);
            }
            this.f.add(0, cb7Var);
            if (bb7Var2.U3()) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) bb7Var2.k.media;
                eb7 eb7Var = new eb7();
                eb7Var.poll = tL_messageMediaPoll.poll;
                eb7Var.provider = tL_messageMediaPoll.provider;
                TLRPC.TL_pollResults tL_pollResults = new TLRPC.TL_pollResults();
                eb7Var.results = tL_pollResults;
                int i7 = tL_messageMediaPoll.results.total_voters;
                tL_pollResults.total_voters = i7;
                eb7Var.a = i7;
                cb7Var.k.media = eb7Var;
                if (bb7Var2.C()) {
                    int size2 = tL_messageMediaPoll.results.results.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i8);
                        if (pollAnswerVoters.chosen) {
                            TLRPC.PollAnswerVoters pollAnswerVoters2 = new TLRPC.PollAnswerVoters();
                            pollAnswerVoters2.chosen = pollAnswerVoters.chosen;
                            pollAnswerVoters2.correct = pollAnswerVoters.correct;
                            pollAnswerVoters2.flags = pollAnswerVoters.flags;
                            pollAnswerVoters2.option = pollAnswerVoters.option;
                            pollAnswerVoters2.voters = pollAnswerVoters.voters;
                            this.h.add(pollAnswerVoters2);
                            eb7Var.results.results.add(pollAnswerVoters2);
                        } else {
                            eb7Var.results.results.add(pollAnswerVoters);
                        }
                    }
                }
            }
            i3 = i5 + 1;
        }
        bb7 bb7Var3 = null;
        int i9 = 0;
        while (true) {
            int size3 = this.d.size();
            longSparseArray = this.d;
            if (i9 >= size3) {
                break;
            }
            ((wa7) longSparseArray.valueAt(i9)).a();
            i9++;
        }
        if (longSparseArray == null || longSparseArray.size() <= 0) {
            if (arrayList.size() == 1) {
                int i10 = ((bb7) arrayList.get(0)).D;
                if (i10 == 0 || i10 == 19) {
                    this.j = !TextUtils.isEmpty(r1.v);
                    return;
                } else {
                    this.j = !TextUtils.isEmpty(r1.z);
                    return;
                }
            }
            return;
        }
        wa7 wa7Var2 = (wa7) this.d.valueAt(0);
        ArrayList arrayList4 = wa7Var2.d;
        if (!arrayList4.isEmpty() && wa7Var2.f.isEmpty()) {
            wa7Var2.a();
        }
        bb7 bb7Var4 = null;
        int i11 = 0;
        while (true) {
            if (i11 >= arrayList4.size()) {
                bb7Var3 = bb7Var4;
                break;
            }
            bb7 bb7Var5 = (bb7) arrayList4.get(i11);
            if (!TextUtils.isEmpty(bb7Var5.z)) {
                if (bb7Var4 != null) {
                    break;
                } else {
                    bb7Var4 = bb7Var5;
                }
            }
            i11++;
        }
        this.j = bb7Var3 != null;
    }

    public final db7 a(ArrayList arrayList) {
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.size() > 1 || arrayList == null) {
            return null;
        }
        boolean z = false;
        for (int i = 0; i < arrayList2.size(); i++) {
            bb7 bb7Var = (bb7) arrayList2.get(i);
            if (bb7Var != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    bb7 bb7Var2 = (bb7) arrayList.get(i2);
                    if (bb7Var2 != null && bb7Var.f1() == bb7Var2.f1() && bb7.B0(bb7Var.k) == bb7.B0(bb7Var2.k)) {
                        arrayList2.set(i, bb7Var2);
                        z = true;
                        break;
                    }
                    i2++;
                }
            }
        }
        if (!z) {
            return null;
        }
        return new db7(this.k, this.a, this.b, arrayList2, this.c, null);
    }

    public final void b(ArrayList arrayList) {
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                return;
            }
            bb7 bb7Var = (bb7) arrayList2.get(i);
            if (this.g.get(bb7Var.f1(), false)) {
                arrayList.add(bb7Var);
            }
            i++;
        }
    }
}
