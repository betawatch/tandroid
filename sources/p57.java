// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p57 {
    public final Boolean a;
    public final byte b;
    public final long c;
    public final ArrayList e;
    public final SparseBooleanArray g;
    public final boolean i;
    public final boolean j;
    public final /* synthetic */ r57 k;
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p57(r57 r57Var, Boolean bool, int i, ArrayList arrayList, long j, SparseBooleanArray sparseBooleanArray) {
        LongSparseArray longSparseArray;
        int i2;
        long j2;
        cec cecVar;
        n57 n57Var;
        this.k = r57Var;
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
            n57 n57Var2 = (n57) arrayList.get(i3);
            if (i == 0 && sparseBooleanArray == null) {
                this.g.put(n57Var2.j1(), true);
            }
            lgc lgcVar = new lgc();
            if (i != 1) {
                lgcVar.date = ConnectionsManager.getInstance(n57Var2.K1).getCurrentTime();
            } else {
                lgcVar.date = n57Var2.k.date;
            }
            a9c a9cVar = n57Var2.k;
            int i4 = n57Var2.K1;
            lgcVar.id = a9cVar.id;
            int i5 = i3;
            lgcVar.grouped_id = a9cVar.grouped_id;
            lgcVar.peer_id = a9cVar.peer_id;
            lgcVar.from_id = a9cVar.from_id;
            lgcVar.message = a9cVar.message;
            lgcVar.rich_message = a9cVar.rich_message;
            lgcVar.media = a9cVar.media;
            lgcVar.action = a9cVar.action;
            lgcVar.edit_date = 0;
            ArrayList<wcc> arrayList2 = a9cVar.entities;
            if (arrayList2 != null) {
                lgcVar.entities.addAll(arrayList2);
            }
            boolean booleanValue = bool == null ? n57Var2.k.out : bool.booleanValue();
            lgcVar.out = booleanValue;
            if (booleanValue) {
                umc umcVar = new umc();
                lgcVar.from_id = umcVar;
                umcVar.user_id = yhf.h(i4).e();
            }
            lgcVar.unread = false;
            a9c a9cVar2 = n57Var2.k;
            lgcVar.via_bot_id = a9cVar2.via_bot_id;
            lgcVar.reply_markup = a9cVar2.reply_markup;
            lgcVar.post = a9cVar2.post;
            lgcVar.legacy = a9cVar2.legacy;
            lgcVar.restriction_reason = a9cVar2.restriction_reason;
            a9c a9cVar3 = a9cVar2.replyMessage;
            lgcVar.replyMessage = a9cVar3;
            if (a9cVar3 == null && (n57Var = n57Var2.C) != null) {
                lgcVar.replyMessage = n57Var.k;
            }
            lgcVar.reply_to = a9cVar2.reply_to;
            lgcVar.invert_media = a9cVar2.invert_media;
            if (i == 0) {
                long e = yhf.h(i4).e();
                j2 = 0;
                if (r57Var.i) {
                    i2 = i4;
                } else {
                    a9c a9cVar4 = n57Var2.k;
                    cecVar = a9cVar4.fwd_from;
                    if (cecVar != null) {
                        if (n57Var2.h3()) {
                            r57Var.m = true;
                        } else {
                            r57Var.h = true;
                        }
                        i2 = i4;
                    } else {
                        i2 = i4;
                        long j3 = a9cVar4.from_id.user_id;
                        if (j3 == 0 || a9cVar4.dialog_id != e || j3 != e) {
                            cecVar = new dec();
                            cecVar.from_id = n57Var2.k.from_id;
                            if (n57Var2.h3()) {
                                r57Var.m = true;
                            } else {
                                r57Var.h = true;
                            }
                        }
                    }
                    if (cecVar != null) {
                        lgcVar.fwd_from = cecVar;
                        lgcVar.flags |= 4;
                    }
                    if (n57Var2.p5()) {
                        lgcVar.id = n57Var2.T0();
                        cec cecVar2 = lgcVar.fwd_from;
                        if (cecVar2 != null && cecVar2.from_id != null) {
                            cecVar2.from_id = (ylc) TLObject.deepCopy(n57Var2.k.peer_id, new m07((byte) 26));
                            long n = pth.n(n57Var2.k.from_id);
                            if (n > 0) {
                                lgcVar.via_bot_id = n;
                            }
                        }
                    }
                }
                cecVar = null;
                if (cecVar != null) {
                }
                if (n57Var2.p5()) {
                }
            } else {
                i2 = i4;
                j2 = 0;
            }
            o57 o57Var = new o57(r57Var, i2, lgcVar, i);
            o57Var.u1 = i == 0;
            o57Var.t1 = true;
            if (!this.i) {
                ArrayList<wcc> arrayList3 = o57Var.k.entities;
                int size = arrayList3.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        break;
                    }
                    wcc wccVar = arrayList3.get(i6);
                    i6++;
                    if (wccVar instanceof sdc) {
                        this.i = true;
                        break;
                    }
                }
            }
            o57Var.k.dialog_id = j;
            if (o57Var.h1() != j2) {
                i57 i57Var = (i57) this.d.get(o57Var.h1(), null);
                if (i57Var == null) {
                    i57Var = new i57();
                    this.d.put(o57Var.h1(), i57Var);
                }
                i57Var.d.add(o57Var);
            }
            this.f.add(0, o57Var);
            if (n57Var2.g4()) {
                bfc bfcVar = (bfc) n57Var2.k.media;
                q57 q57Var = new q57();
                q57Var.poll = bfcVar.poll;
                q57Var.provider = bfcVar.provider;
                joc jocVar = new joc();
                q57Var.results = jocVar;
                int i7 = bfcVar.results.total_voters;
                jocVar.total_voters = i7;
                q57Var.a = i7;
                o57Var.k.media = q57Var;
                if (n57Var2.D()) {
                    int size2 = bfcVar.results.results.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        coc cocVar = bfcVar.results.results.get(i8);
                        if (cocVar.chosen) {
                            doc docVar = new doc();
                            docVar.chosen = cocVar.chosen;
                            docVar.correct = cocVar.correct;
                            docVar.flags = cocVar.flags;
                            docVar.option = cocVar.option;
                            docVar.voters = cocVar.voters;
                            this.h.add(docVar);
                            q57Var.results.results.add(docVar);
                        } else {
                            q57Var.results.results.add(cocVar);
                        }
                    }
                }
            }
            i3 = i5 + 1;
        }
        n57 n57Var3 = null;
        int i9 = 0;
        while (true) {
            int size3 = this.d.size();
            longSparseArray = this.d;
            if (i9 >= size3) {
                break;
            }
            ((i57) longSparseArray.valueAt(i9)).a();
            i9++;
        }
        if (longSparseArray == null || longSparseArray.size() <= 0) {
            if (arrayList.size() == 1) {
                int i10 = ((n57) arrayList.get(0)).D;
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
        i57 i57Var2 = (i57) this.d.valueAt(0);
        ArrayList arrayList4 = i57Var2.d;
        if (!arrayList4.isEmpty() && i57Var2.f.isEmpty()) {
            i57Var2.a();
        }
        n57 n57Var4 = null;
        int i11 = 0;
        while (true) {
            if (i11 >= arrayList4.size()) {
                n57Var3 = n57Var4;
                break;
            }
            n57 n57Var5 = (n57) arrayList4.get(i11);
            if (!TextUtils.isEmpty(n57Var5.z)) {
                if (n57Var4 != null) {
                    break;
                } else {
                    n57Var4 = n57Var5;
                }
            }
            i11++;
        }
        this.j = n57Var3 != null;
    }

    public final p57 a(ArrayList arrayList) {
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.size() > 1 || arrayList == null) {
            return null;
        }
        boolean z = false;
        for (int i = 0; i < arrayList2.size(); i++) {
            n57 n57Var = (n57) arrayList2.get(i);
            if (n57Var != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    n57 n57Var2 = (n57) arrayList.get(i2);
                    if (n57Var2 != null && n57Var.j1() == n57Var2.j1() && n57.E0(n57Var.k) == n57.E0(n57Var2.k)) {
                        arrayList2.set(i, n57Var2);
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
        return new p57(this.k, this.a, this.b, arrayList2, this.c, null);
    }

    public final void b(ArrayList arrayList) {
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                return;
            }
            n57 n57Var = (n57) arrayList2.get(i);
            if (this.g.get(n57Var.j1(), false)) {
                arrayList.add(n57Var);
            }
            i++;
        }
    }
}
