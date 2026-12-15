// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cb7 {
    public final Boolean a;
    public final byte b;
    public final long c;
    public final ArrayList e;
    public final SparseBooleanArray g;
    public final boolean i;
    public final boolean j;
    public final /* synthetic */ eb7 k;
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cb7(eb7 eb7Var, Boolean bool, int i, ArrayList arrayList, long j, SparseBooleanArray sparseBooleanArray) {
        LongSparseArray longSparseArray;
        int i2;
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        ab7 ab7Var;
        this.k = eb7Var;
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
            ab7 ab7Var2 = (ab7) arrayList.get(i3);
            if (i == 0 && sparseBooleanArray == null) {
                this.g.put(ab7Var2.f1(), true);
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            if (i != 1) {
                tL_message.date = ConnectionsManager.getInstance(ab7Var2.K1).getCurrentTime();
            } else {
                tL_message.date = ab7Var2.k.date;
            }
            TLRPC.Message message = ab7Var2.k;
            int i4 = ab7Var2.K1;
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
            boolean booleanValue = bool == null ? ab7Var2.k.out : bool.booleanValue();
            tL_message.out = booleanValue;
            if (booleanValue) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                tL_peerUser.user_id = dlc.h(i4).e();
            }
            tL_message.unread = false;
            TLRPC.Message message2 = ab7Var2.k;
            tL_message.via_bot_id = message2.via_bot_id;
            tL_message.reply_markup = message2.reply_markup;
            tL_message.post = message2.post;
            tL_message.legacy = message2.legacy;
            tL_message.restriction_reason = message2.restriction_reason;
            TLRPC.Message message3 = message2.replyMessage;
            tL_message.replyMessage = message3;
            if (message3 == null && (ab7Var = ab7Var2.C) != null) {
                tL_message.replyMessage = ab7Var.k;
            }
            tL_message.reply_to = message2.reply_to;
            tL_message.invert_media = message2.invert_media;
            if (i == 0) {
                long e = dlc.h(i4).e();
                j2 = 0;
                if (eb7Var.i) {
                    i2 = i4;
                } else {
                    TLRPC.Message message4 = ab7Var2.k;
                    messageFwdHeader = message4.fwd_from;
                    if (messageFwdHeader != null) {
                        if (ab7Var2.V2()) {
                            eb7Var.m = true;
                        } else {
                            eb7Var.h = true;
                        }
                        i2 = i4;
                    } else {
                        i2 = i4;
                        long j3 = message4.from_id.user_id;
                        if (j3 == 0 || message4.dialog_id != e || j3 != e) {
                            messageFwdHeader = new TLRPC.TL_messageFwdHeader();
                            messageFwdHeader.from_id = ab7Var2.k.from_id;
                            if (ab7Var2.V2()) {
                                eb7Var.m = true;
                            } else {
                                eb7Var.h = true;
                            }
                        }
                    }
                    if (messageFwdHeader != null) {
                        tL_message.fwd_from = messageFwdHeader;
                        tL_message.flags |= 4;
                    }
                    if (ab7Var2.d5()) {
                        tL_message.id = ab7Var2.Q0();
                        TLRPC.MessageFwdHeader messageFwdHeader2 = tL_message.fwd_from;
                        if (messageFwdHeader2 != null && messageFwdHeader2.from_id != null) {
                            messageFwdHeader2.from_id = (TLRPC.Peer) TLObject.deepCopy(ab7Var2.k.peer_id, new i57((byte) 22));
                            long n = si3.n(ab7Var2.k.from_id);
                            if (n > 0) {
                                tL_message.via_bot_id = n;
                            }
                        }
                    }
                }
                messageFwdHeader = null;
                if (messageFwdHeader != null) {
                }
                if (ab7Var2.d5()) {
                }
            } else {
                i2 = i4;
                j2 = 0;
            }
            bb7 bb7Var = new bb7(eb7Var, i2, tL_message, i);
            bb7Var.u1 = i == 0;
            bb7Var.t1 = true;
            if (!this.i) {
                ArrayList<TLRPC.MessageEntity> arrayList3 = bb7Var.k.entities;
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
            bb7Var.k.dialog_id = j;
            if (bb7Var.d1() != j2) {
                va7 va7Var = (va7) this.d.get(bb7Var.d1(), null);
                if (va7Var == null) {
                    va7Var = new va7();
                    this.d.put(bb7Var.d1(), va7Var);
                }
                va7Var.d.add(bb7Var);
            }
            this.f.add(0, bb7Var);
            if (ab7Var2.U3()) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) ab7Var2.k.media;
                db7 db7Var = new db7();
                db7Var.poll = tL_messageMediaPoll.poll;
                db7Var.provider = tL_messageMediaPoll.provider;
                TLRPC.TL_pollResults tL_pollResults = new TLRPC.TL_pollResults();
                db7Var.results = tL_pollResults;
                int i7 = tL_messageMediaPoll.results.total_voters;
                tL_pollResults.total_voters = i7;
                db7Var.a = i7;
                bb7Var.k.media = db7Var;
                if (ab7Var2.C()) {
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
                            db7Var.results.results.add(pollAnswerVoters2);
                        } else {
                            db7Var.results.results.add(pollAnswerVoters);
                        }
                    }
                }
            }
            i3 = i5 + 1;
        }
        ab7 ab7Var3 = null;
        int i9 = 0;
        while (true) {
            int size3 = this.d.size();
            longSparseArray = this.d;
            if (i9 >= size3) {
                break;
            }
            ((va7) longSparseArray.valueAt(i9)).a();
            i9++;
        }
        if (longSparseArray == null || longSparseArray.size() <= 0) {
            if (arrayList.size() == 1) {
                int i10 = ((ab7) arrayList.get(0)).D;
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
        va7 va7Var2 = (va7) this.d.valueAt(0);
        ArrayList arrayList4 = va7Var2.d;
        if (!arrayList4.isEmpty() && va7Var2.f.isEmpty()) {
            va7Var2.a();
        }
        ab7 ab7Var4 = null;
        int i11 = 0;
        while (true) {
            if (i11 >= arrayList4.size()) {
                ab7Var3 = ab7Var4;
                break;
            }
            ab7 ab7Var5 = (ab7) arrayList4.get(i11);
            if (!TextUtils.isEmpty(ab7Var5.z)) {
                if (ab7Var4 != null) {
                    break;
                } else {
                    ab7Var4 = ab7Var5;
                }
            }
            i11++;
        }
        this.j = ab7Var3 != null;
    }

    public final cb7 a(ArrayList arrayList) {
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.size() > 1 || arrayList == null) {
            return null;
        }
        boolean z = false;
        for (int i = 0; i < arrayList2.size(); i++) {
            ab7 ab7Var = (ab7) arrayList2.get(i);
            if (ab7Var != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    ab7 ab7Var2 = (ab7) arrayList.get(i2);
                    if (ab7Var2 != null && ab7Var.f1() == ab7Var2.f1() && ab7.B0(ab7Var.k) == ab7.B0(ab7Var2.k)) {
                        arrayList2.set(i, ab7Var2);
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
        return new cb7(this.k, this.a, this.b, arrayList2, this.c, null);
    }

    public final void b(ArrayList arrayList) {
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                return;
            }
            ab7 ab7Var = (ab7) arrayList2.get(i);
            if (this.g.get(ab7Var.f1(), false)) {
                arrayList.add(ab7Var);
            }
            i++;
        }
    }
}
