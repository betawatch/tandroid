// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fc7 {
    public final Boolean a;
    public final byte b;
    public final long c;
    public final ArrayList e;
    public final SparseBooleanArray g;
    public final boolean i;
    public final boolean j;
    public final /* synthetic */ hc7 k;
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fc7(hc7 hc7Var, Boolean bool, int i, ArrayList arrayList, long j, SparseBooleanArray sparseBooleanArray) {
        LongSparseArray longSparseArray;
        int i2;
        long j2;
        zhc zhcVar;
        dc7 dc7Var;
        this.k = hc7Var;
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
            dc7 dc7Var2 = (dc7) arrayList.get(i3);
            if (i == 0 && sparseBooleanArray == null) {
                this.g.put(dc7Var2.j1(), true);
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            if (i != 1) {
                tL_message.date = ConnectionsManager.getInstance(dc7Var2.K1).getCurrentTime();
            } else {
                tL_message.date = dc7Var2.k.date;
            }
            TLRPC.Message message = dc7Var2.k;
            int i4 = dc7Var2.K1;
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
            boolean booleanValue = bool == null ? dc7Var2.k.out : bool.booleanValue();
            tL_message.out = booleanValue;
            if (booleanValue) {
                llc llcVar = new llc();
                tL_message.from_id = llcVar;
                llcVar.user_id = t9f.h(i4).e();
            }
            tL_message.unread = false;
            TLRPC.Message message2 = dc7Var2.k;
            tL_message.via_bot_id = message2.via_bot_id;
            tL_message.reply_markup = message2.reply_markup;
            tL_message.post = message2.post;
            tL_message.legacy = message2.legacy;
            tL_message.restriction_reason = message2.restriction_reason;
            TLRPC.Message message3 = message2.replyMessage;
            tL_message.replyMessage = message3;
            if (message3 == null && (dc7Var = dc7Var2.C) != null) {
                tL_message.replyMessage = dc7Var.k;
            }
            tL_message.reply_to = message2.reply_to;
            tL_message.invert_media = message2.invert_media;
            if (i == 0) {
                long e = t9f.h(i4).e();
                j2 = 0;
                if (hc7Var.i) {
                    i2 = i4;
                } else {
                    TLRPC.Message message4 = dc7Var2.k;
                    zhcVar = message4.fwd_from;
                    if (zhcVar != null) {
                        if (dc7Var2.h3()) {
                            hc7Var.m = true;
                        } else {
                            hc7Var.h = true;
                        }
                        i2 = i4;
                    } else {
                        i2 = i4;
                        long j3 = message4.from_id.user_id;
                        if (j3 == 0 || message4.dialog_id != e || j3 != e) {
                            zhcVar = new aic();
                            zhcVar.from_id = dc7Var2.k.from_id;
                            if (dc7Var2.h3()) {
                                hc7Var.m = true;
                            } else {
                                hc7Var.h = true;
                            }
                        }
                    }
                    if (zhcVar != null) {
                        tL_message.fwd_from = zhcVar;
                        tL_message.flags |= 4;
                    }
                    if (dc7Var2.p5()) {
                        tL_message.id = dc7Var2.T0();
                        zhc zhcVar2 = tL_message.fwd_from;
                        if (zhcVar2 != null && zhcVar2.from_id != null) {
                            zhcVar2.from_id = (ukc) TLObject.deepCopy(dc7Var2.k.peer_id, new r67((byte) 26));
                            long n = gj3.n(dc7Var2.k.from_id);
                            if (n > 0) {
                                tL_message.via_bot_id = n;
                            }
                        }
                    }
                }
                zhcVar = null;
                if (zhcVar != null) {
                }
                if (dc7Var2.p5()) {
                }
            } else {
                i2 = i4;
                j2 = 0;
            }
            ec7 ec7Var = new ec7(hc7Var, i2, tL_message, i);
            ec7Var.u1 = i == 0;
            ec7Var.t1 = true;
            if (!this.i) {
                ArrayList<TLRPC.MessageEntity> arrayList3 = ec7Var.k.entities;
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
            ec7Var.k.dialog_id = j;
            if (ec7Var.h1() != j2) {
                xb7 xb7Var = (xb7) this.d.get(ec7Var.h1(), null);
                if (xb7Var == null) {
                    xb7Var = new xb7();
                    this.d.put(ec7Var.h1(), xb7Var);
                }
                xb7Var.d.add(ec7Var);
            }
            this.f.add(0, ec7Var);
            if (dc7Var2.g4()) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) dc7Var2.k.media;
                gc7 gc7Var = new gc7();
                gc7Var.poll = tL_messageMediaPoll.poll;
                gc7Var.provider = tL_messageMediaPoll.provider;
                kmc kmcVar = new kmc();
                gc7Var.results = kmcVar;
                int i7 = tL_messageMediaPoll.results.total_voters;
                kmcVar.total_voters = i7;
                gc7Var.a = i7;
                ec7Var.k.media = gc7Var;
                if (dc7Var2.D()) {
                    int size2 = tL_messageMediaPoll.results.results.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        hmc hmcVar = tL_messageMediaPoll.results.results.get(i8);
                        if (hmcVar.chosen) {
                            imc imcVar = new imc();
                            imcVar.chosen = hmcVar.chosen;
                            imcVar.correct = hmcVar.correct;
                            imcVar.flags = hmcVar.flags;
                            imcVar.option = hmcVar.option;
                            imcVar.voters = hmcVar.voters;
                            this.h.add(imcVar);
                            gc7Var.results.results.add(imcVar);
                        } else {
                            gc7Var.results.results.add(hmcVar);
                        }
                    }
                }
            }
            i3 = i5 + 1;
        }
        dc7 dc7Var3 = null;
        int i9 = 0;
        while (true) {
            int size3 = this.d.size();
            longSparseArray = this.d;
            if (i9 >= size3) {
                break;
            }
            ((xb7) longSparseArray.valueAt(i9)).a();
            i9++;
        }
        if (longSparseArray == null || longSparseArray.size() <= 0) {
            if (arrayList.size() == 1) {
                int i10 = ((dc7) arrayList.get(0)).D;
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
        xb7 xb7Var2 = (xb7) this.d.valueAt(0);
        ArrayList arrayList4 = xb7Var2.d;
        if (!arrayList4.isEmpty() && xb7Var2.f.isEmpty()) {
            xb7Var2.a();
        }
        dc7 dc7Var4 = null;
        int i11 = 0;
        while (true) {
            if (i11 >= arrayList4.size()) {
                dc7Var3 = dc7Var4;
                break;
            }
            dc7 dc7Var5 = (dc7) arrayList4.get(i11);
            if (!TextUtils.isEmpty(dc7Var5.z)) {
                if (dc7Var4 != null) {
                    break;
                } else {
                    dc7Var4 = dc7Var5;
                }
            }
            i11++;
        }
        this.j = dc7Var3 != null;
    }

    public final fc7 a(ArrayList arrayList) {
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.size() > 1 || arrayList == null) {
            return null;
        }
        boolean z = false;
        for (int i = 0; i < arrayList2.size(); i++) {
            dc7 dc7Var = (dc7) arrayList2.get(i);
            if (dc7Var != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    dc7 dc7Var2 = (dc7) arrayList.get(i2);
                    if (dc7Var2 != null && dc7Var.j1() == dc7Var2.j1() && dc7.E0(dc7Var.k) == dc7.E0(dc7Var2.k)) {
                        arrayList2.set(i, dc7Var2);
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
        return new fc7(this.k, this.a, this.b, arrayList2, this.c, null);
    }

    public final void b(ArrayList arrayList) {
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                return;
            }
            dc7 dc7Var = (dc7) arrayList2.get(i);
            if (this.g.get(dc7Var.j1(), false)) {
                arrayList.add(dc7Var);
            }
            i++;
        }
    }
}
