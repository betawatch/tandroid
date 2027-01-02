// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class a65 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b b;
    public final /* synthetic */ eoe c;

    public /* synthetic */ a65(b bVar, eoe eoeVar, byte b) {
        this.a = b;
        this.b = bVar;
        this.c = eoeVar;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        eoe eoeVar = this.c;
        b bVar = this.b;
        switch (b) {
            case 0:
                mvd mvdVar = (mvd) obj;
                int i = bVar.n.a;
                bVar.m = -1;
                int i2 = 0;
                bVar.l = false;
                if (mvdVar != null) {
                    rd7.w1(i).o4(mvdVar.users, false);
                    rd7.w1(i).h4(mvdVar.chats, false);
                    int size = mvdVar.transactions.size();
                    c.q(mvdVar.transactions);
                    ArrayList<TL_wallet.walletTransaction> arrayList = mvdVar.transactions;
                    int size2 = arrayList.size();
                    while (i2 < size2) {
                        TL_wallet.walletTransaction wallettransaction = arrayList.get(i2);
                        i2++;
                        TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
                        if (wallettransaction2 != null) {
                            TL_wallet.walletTransaction c = bVar.c(wallettransaction2);
                            bVar.e(wallettransaction2);
                            if (c != null) {
                                c.set(wallettransaction2);
                                if (!TextUtils.equals(c.id, wallettransaction2.id)) {
                                    c.id = wallettransaction2.id;
                                }
                            } else {
                                bVar.b.add(wallettransaction2);
                            }
                        }
                    }
                    String str = mvdVar.next_offset;
                    bVar.h = str;
                    if (size < eoeVar.limit || TextUtils.isEmpty(str)) {
                        bVar.i = true;
                    }
                } else {
                    bVar.i = true;
                }
                bVar.l();
                bVar.j();
                break;
            default:
                HashMap hashMap = bVar.f;
                HashSet hashSet = bVar.d;
                mvd mvdVar2 = (mvd) obj;
                ArrayList arrayList2 = bVar.b;
                c cVar = bVar.n;
                int i3 = cVar.a;
                v45 v45Var = cVar.J;
                bVar.k = -1;
                bVar.j = false;
                if (mvdVar2 != null) {
                    rd7.w1(i3).o4(mvdVar2.users, false);
                    rd7.w1(i3).h4(mvdVar2.chats, false);
                    int size3 = mvdVar2.transactions.size();
                    c.q(mvdVar2.transactions);
                    ArrayList<TL_wallet.walletTransaction> arrayList3 = mvdVar2.transactions;
                    int size4 = arrayList3.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size4) {
                            TL_wallet.walletTransaction wallettransaction3 = arrayList3.get(i4);
                            i4++;
                            if (bVar.c(wallettransaction3) != null) {
                                boolean z2 = false;
                                for (int size5 = mvdVar2.transactions.size() - 1; size5 >= 0; size5--) {
                                    TL_wallet.walletTransaction wallettransaction4 = mvdVar2.transactions.get(size5);
                                    TL_wallet.walletTransaction c2 = bVar.c(wallettransaction4);
                                    bVar.e(wallettransaction4);
                                    if (c2 != null) {
                                        boolean A0 = c.A0(c2);
                                        boolean z3 = c2.set(wallettransaction4);
                                        if (!TextUtils.equals(c2.id, wallettransaction4.id)) {
                                            c2.id = wallettransaction4.id;
                                            z3 = true;
                                        }
                                        if (z3) {
                                            z2 = true;
                                        }
                                        if (!A0 && c.A0(c2)) {
                                            pm.r(v45Var);
                                            pm.i3(v45Var, 300L);
                                        }
                                    } else {
                                        arrayList2.add(0, wallettransaction4);
                                        if (c.A0(wallettransaction4)) {
                                            pm.r(v45Var);
                                            pm.i3(v45Var, 300L);
                                        }
                                        z2 = true;
                                    }
                                }
                                z = z2;
                            }
                        } else {
                            boolean z4 = !arrayList2.isEmpty() || bVar.i;
                            boolean z5 = bVar.l;
                            if (z5) {
                                bVar.a();
                            }
                            ArrayList arrayList4 = new ArrayList();
                            int size6 = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size6) {
                                Object obj3 = arrayList2.get(i5);
                                i5++;
                                TL_wallet.walletTransaction wallettransaction5 = (TL_wallet.walletTransaction) obj3;
                                Iterator it = hashSet.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    } else if (hashMap.get((String) it.next()) == wallettransaction5) {
                                        arrayList4.add(wallettransaction5);
                                    }
                                }
                            }
                            ArrayList<TL_wallet.walletTransaction> arrayList5 = mvdVar2.transactions;
                            int size7 = arrayList5.size();
                            int i6 = 0;
                            while (i6 < size7) {
                                TL_wallet.walletTransaction wallettransaction6 = arrayList5.get(i6);
                                i6++;
                                TL_wallet.walletTransaction wallettransaction7 = wallettransaction6;
                                bVar.e(wallettransaction7);
                                if (z4 && c.A0(wallettransaction7)) {
                                    pm.r(v45Var);
                                    pm.i3(v45Var, 300L);
                                }
                            }
                            arrayList2.clear();
                            arrayList2.addAll(mvdVar2.transactions);
                            int size8 = arrayList4.size();
                            int i7 = 0;
                            while (i7 < size8) {
                                Object obj4 = arrayList4.get(i7);
                                i7++;
                                TL_wallet.walletTransaction wallettransaction8 = (TL_wallet.walletTransaction) obj4;
                                Iterator it2 = hashSet.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    } else if (hashMap.get((String) it2.next()) == wallettransaction8) {
                                        bVar.g(wallettransaction8);
                                    }
                                }
                            }
                            String str2 = mvdVar2.next_offset;
                            bVar.h = str2;
                            bVar.i = size3 < eoeVar.limit || TextUtils.isEmpty(str2);
                            if (z5) {
                                bVar.i();
                            }
                            z = true;
                        }
                    }
                } else {
                    z = false;
                }
                if (z) {
                    bVar.l();
                    bVar.j();
                    break;
                }
                break;
        }
    }
}
