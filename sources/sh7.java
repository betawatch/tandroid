// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sh7 {
    public final Boolean a;
    public final byte b;
    public final long c;
    public final ArrayList e;
    public final SparseBooleanArray g;
    public final boolean i;
    public final boolean j;
    public final /* synthetic */ uh7 k;
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sh7(uh7 uh7Var, Boolean bool, int i, ArrayList arrayList, long j, SparseBooleanArray sparseBooleanArray) {
        LongSparseArray longSparseArray;
        int i2;
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        qh7 qh7Var;
        this.k = uh7Var;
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
            qh7 qh7Var2 = (qh7) arrayList.get(i3);
            if (i == 0 && sparseBooleanArray == null) {
                this.g.put(qh7Var2.i1(), true);
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            if (i != 1) {
                tL_message.date = ConnectionsManager.getInstance(qh7Var2.K1).getCurrentTime();
            } else {
                tL_message.date = qh7Var2.k.date;
            }
            TLRPC.Message message = qh7Var2.k;
            int i4 = qh7Var2.K1;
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
            boolean booleanValue = bool == null ? qh7Var2.k.out : bool.booleanValue();
            tL_message.out = booleanValue;
            if (booleanValue) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                tL_peerUser.user_id = yuc.h(i4).e();
            }
            tL_message.unread = false;
            TLRPC.Message message2 = qh7Var2.k;
            tL_message.via_bot_id = message2.via_bot_id;
            tL_message.reply_markup = message2.reply_markup;
            tL_message.post = message2.post;
            tL_message.legacy = message2.legacy;
            tL_message.restriction_reason = message2.restriction_reason;
            TLRPC.Message message3 = message2.replyMessage;
            tL_message.replyMessage = message3;
            if (message3 == null && (qh7Var = qh7Var2.C) != null) {
                tL_message.replyMessage = qh7Var.k;
            }
            tL_message.reply_to = message2.reply_to;
            tL_message.invert_media = message2.invert_media;
            if (i == 0) {
                long e = yuc.h(i4).e();
                j2 = 0;
                if (uh7Var.i) {
                    i2 = i4;
                } else {
                    TLRPC.Message message4 = qh7Var2.k;
                    messageFwdHeader = message4.fwd_from;
                    if (messageFwdHeader != null) {
                        if (qh7Var2.f3()) {
                            uh7Var.m = true;
                        } else {
                            uh7Var.h = true;
                        }
                        i2 = i4;
                    } else {
                        i2 = i4;
                        long j3 = message4.from_id.user_id;
                        if (j3 == 0 || message4.dialog_id != e || j3 != e) {
                            messageFwdHeader = new TLRPC.TL_messageFwdHeader();
                            messageFwdHeader.from_id = qh7Var2.k.from_id;
                            if (qh7Var2.f3()) {
                                uh7Var.m = true;
                            } else {
                                uh7Var.h = true;
                            }
                        }
                    }
                    if (messageFwdHeader != null) {
                        tL_message.fwd_from = messageFwdHeader;
                        tL_message.flags |= 4;
                    }
                    if (qh7Var2.n5()) {
                        tL_message.id = qh7Var2.T0();
                        TLRPC.MessageFwdHeader messageFwdHeader2 = tL_message.fwd_from;
                        if (messageFwdHeader2 != null && messageFwdHeader2.from_id != null) {
                            messageFwdHeader2.from_id = (TLRPC.Peer) TLObject.deepCopy(qh7Var2.k.peer_id, new zb7((byte) 26));
                            long n = im3.n(qh7Var2.k.from_id);
                            if (n > 0) {
                                tL_message.via_bot_id = n;
                            }
                        }
                    }
                }
                messageFwdHeader = null;
                if (messageFwdHeader != null) {
                }
                if (qh7Var2.n5()) {
                }
            } else {
                i2 = i4;
                j2 = 0;
            }
            rh7 rh7Var = new rh7(uh7Var, i2, tL_message, i);
            rh7Var.u1 = i == 0;
            rh7Var.t1 = true;
            if (!this.i) {
                ArrayList<TLRPC.MessageEntity> arrayList3 = rh7Var.k.entities;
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
            rh7Var.k.dialog_id = j;
            if (rh7Var.g1() != j2) {
                lh7 lh7Var = (lh7) this.d.get(rh7Var.g1(), null);
                if (lh7Var == null) {
                    lh7Var = new lh7();
                    this.d.put(rh7Var.g1(), lh7Var);
                }
                lh7Var.d.add(rh7Var);
            }
            this.f.add(0, rh7Var);
            if (qh7Var2.e4()) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) qh7Var2.k.media;
                th7 th7Var = new th7();
                th7Var.poll = tL_messageMediaPoll.poll;
                th7Var.provider = tL_messageMediaPoll.provider;
                TLRPC.TL_pollResults tL_pollResults = new TLRPC.TL_pollResults();
                th7Var.results = tL_pollResults;
                int i7 = tL_messageMediaPoll.results.total_voters;
                tL_pollResults.total_voters = i7;
                th7Var.a = i7;
                rh7Var.k.media = th7Var;
                if (qh7Var2.D()) {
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
                            th7Var.results.results.add(pollAnswerVoters2);
                        } else {
                            th7Var.results.results.add(pollAnswerVoters);
                        }
                    }
                }
            }
            i3 = i5 + 1;
        }
        qh7 qh7Var3 = null;
        int i9 = 0;
        while (true) {
            int size3 = this.d.size();
            longSparseArray = this.d;
            if (i9 >= size3) {
                break;
            }
            ((lh7) longSparseArray.valueAt(i9)).a();
            i9++;
        }
        if (longSparseArray == null || longSparseArray.size() <= 0) {
            if (arrayList.size() == 1) {
                int i10 = ((qh7) arrayList.get(0)).D;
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
        lh7 lh7Var2 = (lh7) this.d.valueAt(0);
        ArrayList arrayList4 = lh7Var2.d;
        if (!arrayList4.isEmpty() && lh7Var2.f.isEmpty()) {
            lh7Var2.a();
        }
        qh7 qh7Var4 = null;
        int i11 = 0;
        while (true) {
            if (i11 >= arrayList4.size()) {
                qh7Var3 = qh7Var4;
                break;
            }
            qh7 qh7Var5 = (qh7) arrayList4.get(i11);
            if (!TextUtils.isEmpty(qh7Var5.z)) {
                if (qh7Var4 != null) {
                    break;
                } else {
                    qh7Var4 = qh7Var5;
                }
            }
            i11++;
        }
        this.j = qh7Var3 != null;
    }

    public final sh7 a(ArrayList arrayList) {
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.size() > 1 || arrayList == null) {
            return null;
        }
        boolean z = false;
        for (int i = 0; i < arrayList2.size(); i++) {
            qh7 qh7Var = (qh7) arrayList2.get(i);
            if (qh7Var != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    qh7 qh7Var2 = (qh7) arrayList.get(i2);
                    if (qh7Var2 != null && qh7Var.i1() == qh7Var2.i1() && qh7.E0(qh7Var.k) == qh7.E0(qh7Var2.k)) {
                        arrayList2.set(i, qh7Var2);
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
        return new sh7(this.k, this.a, this.b, arrayList2, this.c, null);
    }

    public final void b(ArrayList arrayList) {
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                return;
            }
            qh7 qh7Var = (qh7) arrayList2.get(i);
            if (this.g.get(qh7Var.i1(), false)) {
                arrayList.add(qh7Var);
            }
            i++;
        }
    }
}
