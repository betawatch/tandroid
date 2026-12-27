// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class re5 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b b;
    public final /* synthetic */ wid c;

    public /* synthetic */ re5(b bVar, wid widVar, byte b) {
        this.a = b;
        this.b = bVar;
        this.c = widVar;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        wid widVar = this.c;
        b bVar = this.b;
        switch (b) {
            case 0:
                upc upcVar = (upc) obj;
                int i = bVar.n.a;
                bVar.m = -1;
                int i2 = 0;
                bVar.l = false;
                if (upcVar != null) {
                    wp7.w1(i).q4(upcVar.users, false);
                    wp7.w1(i).j4(upcVar.chats, false);
                    int size = upcVar.transactions.size();
                    c.q(upcVar.transactions);
                    ArrayList<TL_wallet.walletTransaction> arrayList = upcVar.transactions;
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
                    String str = upcVar.next_offset;
                    bVar.h = str;
                    if (size < widVar.limit || TextUtils.isEmpty(str)) {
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
                upc upcVar2 = (upc) obj;
                ArrayList arrayList2 = bVar.b;
                c cVar = bVar.n;
                int i3 = cVar.a;
                nd5 nd5Var = cVar.J;
                bVar.k = -1;
                bVar.j = false;
                if (upcVar2 != null) {
                    wp7.w1(i3).q4(upcVar2.users, false);
                    wp7.w1(i3).j4(upcVar2.chats, false);
                    int size3 = upcVar2.transactions.size();
                    c.q(upcVar2.transactions);
                    ArrayList<TL_wallet.walletTransaction> arrayList3 = upcVar2.transactions;
                    int size4 = arrayList3.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size4) {
                            TL_wallet.walletTransaction wallettransaction3 = arrayList3.get(i4);
                            i4++;
                            if (bVar.c(wallettransaction3) != null) {
                                boolean z2 = false;
                                for (int size5 = upcVar2.transactions.size() - 1; size5 >= 0; size5--) {
                                    TL_wallet.walletTransaction wallettransaction4 = upcVar2.transactions.get(size5);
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
                                            an.r(nd5Var);
                                            an.i3(nd5Var, 300L);
                                        }
                                    } else {
                                        arrayList2.add(0, wallettransaction4);
                                        if (c.A0(wallettransaction4)) {
                                            an.r(nd5Var);
                                            an.i3(nd5Var, 300L);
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
                            ArrayList<TL_wallet.walletTransaction> arrayList5 = upcVar2.transactions;
                            int size7 = arrayList5.size();
                            int i6 = 0;
                            while (i6 < size7) {
                                TL_wallet.walletTransaction wallettransaction6 = arrayList5.get(i6);
                                i6++;
                                TL_wallet.walletTransaction wallettransaction7 = wallettransaction6;
                                bVar.e(wallettransaction7);
                                if (z4 && c.A0(wallettransaction7)) {
                                    an.r(nd5Var);
                                    an.i3(nd5Var, 300L);
                                }
                            }
                            arrayList2.clear();
                            arrayList2.addAll(upcVar2.transactions);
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
                            String str2 = upcVar2.next_offset;
                            bVar.h = str2;
                            bVar.i = size3 < widVar.limit || TextUtils.isEmpty(str2);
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
