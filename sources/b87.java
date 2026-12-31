// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b87 {
    public final Boolean a;
    public final byte b;
    public final long c;
    public final ArrayList e;
    public final SparseBooleanArray g;
    public final boolean i;
    public final boolean j;
    public final /* synthetic */ d87 k;
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b87(d87 d87Var, Boolean bool, int i, ArrayList arrayList, long j, SparseBooleanArray sparseBooleanArray) {
        LongSparseArray longSparseArray;
        int i2;
        long j2;
        jfc jfcVar;
        z77 z77Var;
        this.k = d87Var;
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
            z77 z77Var2 = (z77) arrayList.get(i3);
            if (i == 0 && sparseBooleanArray == null) {
                this.g.put(z77Var2.j1(), true);
            }
            thc thcVar = new thc();
            if (i != 1) {
                thcVar.date = ConnectionsManager.getInstance(z77Var2.K1).getCurrentTime();
            } else {
                thcVar.date = z77Var2.k.date;
            }
            fac facVar = z77Var2.k;
            int i4 = z77Var2.K1;
            thcVar.id = facVar.id;
            int i5 = i3;
            thcVar.grouped_id = facVar.grouped_id;
            thcVar.peer_id = facVar.peer_id;
            thcVar.from_id = facVar.from_id;
            thcVar.message = facVar.message;
            thcVar.rich_message = facVar.rich_message;
            thcVar.media = facVar.media;
            thcVar.action = facVar.action;
            thcVar.edit_date = 0;
            ArrayList<fec> arrayList2 = facVar.entities;
            if (arrayList2 != null) {
                thcVar.entities.addAll(arrayList2);
            }
            boolean booleanValue = bool == null ? z77Var2.k.out : bool.booleanValue();
            thcVar.out = booleanValue;
            if (booleanValue) {
                wnc wncVar = new wnc();
                thcVar.from_id = wncVar;
                wncVar.user_id = zhf.h(i4).e();
            }
            thcVar.unread = false;
            fac facVar2 = z77Var2.k;
            thcVar.via_bot_id = facVar2.via_bot_id;
            thcVar.reply_markup = facVar2.reply_markup;
            thcVar.post = facVar2.post;
            thcVar.legacy = facVar2.legacy;
            thcVar.restriction_reason = facVar2.restriction_reason;
            fac facVar3 = facVar2.replyMessage;
            thcVar.replyMessage = facVar3;
            if (facVar3 == null && (z77Var = z77Var2.C) != null) {
                thcVar.replyMessage = z77Var.k;
            }
            thcVar.reply_to = facVar2.reply_to;
            thcVar.invert_media = facVar2.invert_media;
            if (i == 0) {
                long e = zhf.h(i4).e();
                j2 = 0;
                if (d87Var.i) {
                    i2 = i4;
                } else {
                    fac facVar4 = z77Var2.k;
                    jfcVar = facVar4.fwd_from;
                    if (jfcVar != null) {
                        if (z77Var2.h3()) {
                            d87Var.m = true;
                        } else {
                            d87Var.h = true;
                        }
                        i2 = i4;
                    } else {
                        i2 = i4;
                        long j3 = facVar4.from_id.user_id;
                        if (j3 == 0 || facVar4.dialog_id != e || j3 != e) {
                            jfcVar = new kfc();
                            jfcVar.from_id = z77Var2.k.from_id;
                            if (z77Var2.h3()) {
                                d87Var.m = true;
                            } else {
                                d87Var.h = true;
                            }
                        }
                    }
                    if (jfcVar != null) {
                        thcVar.fwd_from = jfcVar;
                        thcVar.flags |= 4;
                    }
                    if (z77Var2.p5()) {
                        thcVar.id = z77Var2.T0();
                        jfc jfcVar2 = thcVar.fwd_from;
                        if (jfcVar2 != null && jfcVar2.from_id != null) {
                            jfcVar2.from_id = (bnc) TLObject.deepCopy(z77Var2.k.peer_id, new u27((byte) 26));
                            long n = nth.n(z77Var2.k.from_id);
                            if (n > 0) {
                                thcVar.via_bot_id = n;
                            }
                        }
                    }
                }
                jfcVar = null;
                if (jfcVar != null) {
                }
                if (z77Var2.p5()) {
                }
            } else {
                i2 = i4;
                j2 = 0;
            }
            a87 a87Var = new a87(d87Var, i2, thcVar, i);
            a87Var.u1 = i == 0;
            a87Var.t1 = true;
            if (!this.i) {
                ArrayList<fec> arrayList3 = a87Var.k.entities;
                int size = arrayList3.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        break;
                    }
                    fec fecVar = arrayList3.get(i6);
                    i6++;
                    if (fecVar instanceof zec) {
                        this.i = true;
                        break;
                    }
                }
            }
            a87Var.k.dialog_id = j;
            if (a87Var.h1() != j2) {
                u77 u77Var = (u77) this.d.get(a87Var.h1(), null);
                if (u77Var == null) {
                    u77Var = new u77();
                    this.d.put(a87Var.h1(), u77Var);
                }
                u77Var.d.add(a87Var);
            }
            this.f.add(0, a87Var);
            if (z77Var2.g4()) {
                hgc hgcVar = (hgc) z77Var2.k.media;
                c87 c87Var = new c87();
                c87Var.poll = hgcVar.poll;
                c87Var.provider = hgcVar.provider;
                bpc bpcVar = new bpc();
                c87Var.results = bpcVar;
                int i7 = hgcVar.results.total_voters;
                bpcVar.total_voters = i7;
                c87Var.a = i7;
                a87Var.k.media = c87Var;
                if (z77Var2.D()) {
                    int size2 = hgcVar.results.results.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        uoc uocVar = hgcVar.results.results.get(i8);
                        if (uocVar.chosen) {
                            voc vocVar = new voc();
                            vocVar.chosen = uocVar.chosen;
                            vocVar.correct = uocVar.correct;
                            vocVar.flags = uocVar.flags;
                            vocVar.option = uocVar.option;
                            vocVar.voters = uocVar.voters;
                            this.h.add(vocVar);
                            c87Var.results.results.add(vocVar);
                        } else {
                            c87Var.results.results.add(uocVar);
                        }
                    }
                }
            }
            i3 = i5 + 1;
        }
        z77 z77Var3 = null;
        int i9 = 0;
        while (true) {
            int size3 = this.d.size();
            longSparseArray = this.d;
            if (i9 >= size3) {
                break;
            }
            ((u77) longSparseArray.valueAt(i9)).a();
            i9++;
        }
        if (longSparseArray == null || longSparseArray.size() <= 0) {
            if (arrayList.size() == 1) {
                int i10 = ((z77) arrayList.get(0)).D;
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
        u77 u77Var2 = (u77) this.d.valueAt(0);
        ArrayList arrayList4 = u77Var2.d;
        if (!arrayList4.isEmpty() && u77Var2.f.isEmpty()) {
            u77Var2.a();
        }
        z77 z77Var4 = null;
        int i11 = 0;
        while (true) {
            if (i11 >= arrayList4.size()) {
                z77Var3 = z77Var4;
                break;
            }
            z77 z77Var5 = (z77) arrayList4.get(i11);
            if (!TextUtils.isEmpty(z77Var5.z)) {
                if (z77Var4 != null) {
                    break;
                } else {
                    z77Var4 = z77Var5;
                }
            }
            i11++;
        }
        this.j = z77Var3 != null;
    }

    public final b87 a(ArrayList arrayList) {
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.size() > 1 || arrayList == null) {
            return null;
        }
        boolean z = false;
        for (int i = 0; i < arrayList2.size(); i++) {
            z77 z77Var = (z77) arrayList2.get(i);
            if (z77Var != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    z77 z77Var2 = (z77) arrayList.get(i2);
                    if (z77Var2 != null && z77Var.j1() == z77Var2.j1() && z77.E0(z77Var.k) == z77.E0(z77Var2.k)) {
                        arrayList2.set(i, z77Var2);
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
        return new b87(this.k, this.a, this.b, arrayList2, this.c, null);
    }

    public final void b(ArrayList arrayList) {
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                return;
            }
            z77 z77Var = (z77) arrayList2.get(i);
            if (this.g.get(z77Var.j1(), false)) {
                arrayList.add(z77Var);
            }
            i++;
        }
    }
}
