// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tpa implements nt7 {
    public boolean E;
    public final ofa F;
    public boolean f;
    public boolean h;
    public final qpa[] n;
    public final long r;
    public final long s;
    public long w;
    public final e x;
    public int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public int[] b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] e = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final ArrayList y = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public tpa(e eVar) {
        TLRPC.ChatFull N0;
        this.x = eVar;
        final byte b = 0;
        final byte b2 = 1;
        if (eVar instanceof l02) {
            l02 l02Var = (l02) eVar;
            long a = l02Var.a();
            this.r = a;
            this.w = l02Var.N();
            this.s = l02Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().F1().f(a, new fkc(this) { // from class: spa
                    public final /* synthetic */ tpa b;

                    {
                        this.b = this;
                    }

                    @Override // fkc
                    public final void a(Object obj) {
                        byte b3 = b;
                        int i = 0;
                        tpa tpaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList = tpaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                tpaVar.f = booleanValue;
                                tpaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i < size) {
                                        ((upa) arrayList.get(i)).R();
                                        i++;
                                    }
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList2 = tpaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                tpaVar.f = booleanValue2;
                                tpaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i < size2) {
                                        ((upa) arrayList2.get(i)).R();
                                        i++;
                                    }
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
        } else if (eVar instanceof ProfileActivity) {
            ProfileActivity profileActivity = (ProfileActivity) eVar;
            if (profileActivity.h1) {
                this.r = profileActivity.getUserConfig().e();
                this.s = profileActivity.a();
            } else {
                long a2 = profileActivity.a();
                this.r = a2;
                this.s = profileActivity.g1;
                TLRPC.ChatFull chatFull = profileActivity.v2;
                if (chatFull != null) {
                    c(chatFull);
                }
                if (a2 != eVar.getUserConfig().e()) {
                    eVar.getMessagesController().F1().f(a2, new fkc(this) { // from class: spa
                        public final /* synthetic */ tpa b;

                        {
                            this.b = this;
                        }

                        @Override // fkc
                        public final void a(Object obj) {
                            byte b3 = b2;
                            int i = 0;
                            tpa tpaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b3) {
                                case 0:
                                    ArrayList arrayList = tpaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    tpaVar.f = booleanValue;
                                    tpaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i < size) {
                                            ((upa) arrayList.get(i)).R();
                                            i++;
                                        }
                                        break;
                                    }
                                    break;
                                default:
                                    ArrayList arrayList2 = tpaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    tpaVar.f = booleanValue2;
                                    tpaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i < size2) {
                                            ((upa) arrayList2.get(i)).R();
                                            i++;
                                        }
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                }
            }
        } else if (eVar instanceof pq6) {
            this.r = ((pq6) eVar).e;
        } else if (eVar instanceof rl3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && uh3.y(this.r) && (N0 = eVar.getMessagesController().N0(-this.r)) != null) {
            long j = N0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new qpa[9];
        int i = 0;
        while (true) {
            qpa[] qpaVarArr = this.n;
            if (i >= qpaVarArr.length) {
                break;
            }
            qpaVarArr[i] = new qpa();
            this.n[i].j[0] = uh3.B(this.r) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
            this.n[i].j[1] = Integer.MAX_VALUE;
            i++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.F = null;
            return;
        }
        rt7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        ofa ofaVar = new ofa(notificationCenter, this);
        ofaVar.b(rt7.Z);
        ofaVar.b(rt7.Y);
        ofaVar.b(1);
        ofaVar.b(rt7.J);
        ofaVar.b(rt7.X);
        ofaVar.b(rt7.v);
        ofaVar.b(rt7.o0);
        ofaVar.b(rt7.V);
        ofaVar.b(rt7.a2);
        ofaVar.b(rt7.C5);
        ofaVar.b(rt7.j3);
        this.F = ofaVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            sw6 mediaDataController = eVar.getMediaDataController();
            long j = this.s;
            mediaDataController.g0(this.r, eVar.getClassGuid(), j);
            if (this.w != 0) {
                eVar.getMediaDataController().g0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    public final void b(e eVar) {
        if (eVar == this.x) {
            this.y.clear();
            ofa ofaVar = this.F;
            if (ofaVar != null) {
                ofaVar.a();
            }
        }
    }

    public final void c(TLRPC.ChatFull chatFull) {
        e eVar = this.x;
        if (eVar == null || chatFull == null) {
            return;
        }
        long j = chatFull.migrated_from_chat_id;
        if (j == 0 || this.w != 0) {
            return;
        }
        this.w = -j;
        eVar.getMediaDataController().g0(this.w, eVar.getClassGuid(), this.s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f7  */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [int] */
    @Override // nt7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int h0;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z2 = true;
        boolean z3 = false;
        int i12 = 0;
        if (i == rt7.Z) {
            long longValue = ((Long) objArr[0]).longValue();
            long longValue2 = ((Long) objArr[1]).longValue();
            if (this.s == longValue2) {
                long j = this.r;
                if (longValue == j || longValue == this.w) {
                    int[] iArr = (int[]) objArr[2];
                    if (longValue == j) {
                        this.a = iArr;
                    } else {
                        this.b = iArr;
                    }
                    for (int i13 = 0; i13 < iArr.length; i13++) {
                        int i14 = this.a[i13];
                        if (i14 < 0 || (i11 = this.b[i13]) < 0) {
                            int[] iArr2 = this.c;
                            if (i14 >= 0) {
                                iArr2[i13] = i14;
                            } else {
                                iArr2[i13] = Math.max(this.b[i13], 0);
                            }
                        } else {
                            this.c[i13] = i14 + i11;
                        }
                        if (longValue == this.r && this.c[i13] != 0 && this.d[i13] != this.a[i13]) {
                            if (i13 == 0) {
                                byte b = this.n[0].q;
                                if (b == 1) {
                                    i10 = 6;
                                } else if (b == 2) {
                                    i10 = 7;
                                }
                                this.x.getMediaDataController().Q0(longValue, this.d[i13] == -1 ? 30 : 20, 0, 0, i10, longValue2, 1, this.x.getClassGuid(), this.n[i13].p, null, null);
                                this.d[i13] = this.a[i13];
                            }
                            i10 = i13;
                            this.x.getMediaDataController().Q0(longValue, this.d[i13] == -1 ? 30 : 20, 0, 0, i10, longValue2, 1, this.x.getClassGuid(), this.n[i13].p, null, null);
                            this.d[i13] = this.a[i13];
                        } else if (longValue == this.w && this.c[i13] != 0 && this.e[i13] != this.b[i13]) {
                            qpa[] qpaVarArr = this.n;
                            if (qpaVarArr[i13].i[0]) {
                                if (i13 == 0) {
                                    byte b2 = qpaVarArr[0].q;
                                    if (b2 == 1) {
                                        i9 = 6;
                                    } else if (b2 == 2) {
                                        i9 = 7;
                                    }
                                    this.x.getMediaDataController().Q0(longValue, this.e[i13] == -1 ? 30 : 20, 0, 0, i9, longValue2, 1, this.x.getClassGuid(), this.n[i13].p, null, null);
                                    this.e[i13] = this.b[i13];
                                }
                                i9 = i13;
                                this.x.getMediaDataController().Q0(longValue, this.e[i13] == -1 ? 30 : 20, 0, 0, i9, longValue2, 1, this.x.getClassGuid(), this.n[i13].p, null, null);
                                this.e[i13] = this.b[i13];
                            }
                        }
                    }
                    this.E = true;
                    int size = this.y.size();
                    for (int i15 = 0; i15 < size; i15++) {
                        ((upa) this.y.get(i15)).R();
                    }
                    return;
                }
                return;
            }
            return;
        }
        byte b3 = 4;
        if (i == rt7.Y) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if ((longValue3 == this.r || longValue3 == this.w) && this.s == longValue4) {
                int intValue = ((Integer) objArr[4]).intValue();
                int intValue2 = ((Integer) objArr[2]).intValue();
                if (longValue3 == this.r) {
                    this.a[intValue] = intValue2;
                } else {
                    this.b[intValue] = intValue2;
                }
                int i16 = this.a[intValue];
                if (i16 < 0 || (i8 = this.b[intValue]) < 0) {
                    int[] iArr3 = this.c;
                    if (i16 >= 0) {
                        iArr3[intValue] = i16;
                    } else {
                        iArr3[intValue] = Math.max(this.b[intValue], 0);
                    }
                } else {
                    this.c[intValue] = i16 + i8;
                }
                int size2 = this.y.size();
                for (int i17 = 0; i17 < size2; i17++) {
                    ((upa) this.y.get(i17)).R();
                }
                return;
            }
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            long longValue5 = ((Long) objArr[0]).longValue();
            if (longValue5 == this.r) {
                i7 = 0;
            } else if (longValue5 != this.w) {
                return;
            } else {
                i7 = 1;
            }
            boolean B = uh3.B(longValue5);
            ArrayList arrayList = (ArrayList) objArr[1];
            e eVar = this.x;
            int currentAccount = eVar != null ? eVar.getCurrentAccount() : -1;
            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                e97 e97Var = (e97) arrayList.get(i18);
                if (!e97.d3(e97Var.k)) {
                    long j2 = this.s;
                    if ((j2 == 0 || j2 == e97.c2(currentAccount, e97Var.k, true, false)) && e97.o1(e97Var.k) != null && !e97Var.n5() && (h0 = sw6.h0(e97Var.k)) != -1 && ((h0 != 0 || this.n[0].q != 2 || e97.L4(e97Var.k)) && (h0 != 0 || this.n[0].q != 1 || !e97.L4(e97Var.k)))) {
                        qpa qpaVar = this.n[h0];
                        if (qpaVar.l) {
                            qpaVar.a(e97Var, i7, true, B);
                        }
                        if (this.s == 0) {
                            int[] iArr4 = this.n[h0].f;
                            iArr4[i7] = iArr4[i7] + 1;
                        }
                        if (i7 == 0) {
                            for (int i19 = 0; i19 < this.n[h0].e.size(); i19++) {
                                ((bpa) this.n[h0].e.get(i19)).b++;
                            }
                        }
                    }
                }
            }
            a();
            return;
        }
        if (i != rt7.J) {
            if (i == rt7.X) {
                long longValue6 = ((Long) objArr[0]).longValue();
                if (((Integer) objArr[3]).intValue() == this.x.getClassGuid()) {
                    int intValue3 = ((Integer) objArr[4]).intValue();
                    ArrayList arrayList2 = (ArrayList) objArr[2];
                    boolean B2 = uh3.B(longValue6);
                    int i20 = longValue6 == this.r ? 0 : 1;
                    if (intValue3 != 0 && intValue3 != 6 && intValue3 != 7) {
                        i5 = intValue3;
                    } else if (intValue3 != this.n[0].q) {
                        return;
                    } else {
                        i5 = 0;
                    }
                    if (i5 != 0 && i5 != 1 && i5 != 2 && i5 != 4) {
                        this.n[i5].f[i20] = ((Integer) objArr[1]).intValue();
                    }
                    this.n[i5].i[i20] = ((Boolean) objArr[5]).booleanValue();
                    for (int i21 = 0; i21 < arrayList2.size(); i21++) {
                        this.n[i5].a((e97) arrayList2.get(i21), i20, false, B2);
                    }
                    if (i20 != 0 || !this.n[i5].i[0] || this.w == 0 || (i6 = this.b[i5]) <= 0 || this.e[i5] == i6) {
                        return;
                    }
                    this.x.getMediaDataController().Q0(this.w, 30, 0, 0, intValue3, this.s, 1, this.x.getClassGuid(), this.n[i5].p, null, null);
                    this.e[i5] = this.b[i5];
                    return;
                }
                return;
            }
            if (i == rt7.v) {
                if (((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                long longValue7 = ((Long) objArr[1]).longValue();
                TLRPC.Chat M0 = uh3.y(this.r) ? this.x.getMessagesController().M0(Long.valueOf(-this.r)) : null;
                if (ne2.T(M0)) {
                    if ((longValue7 != 0 || this.w == 0) && longValue7 != M0.id) {
                        return;
                    }
                } else if (longValue7 != 0) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                e eVar2 = this.x;
                int currentAccount2 = eVar2 != null ? eVar2.getCurrentAccount() : -1;
                int size3 = arrayList3.size();
                int i22 = 0;
                boolean z4 = false;
                while (i22 < size3) {
                    int i23 = 0;
                    boolean z5 = z4;
                    while (true) {
                        qpa[] qpaVarArr2 = this.n;
                        if (i23 < qpaVarArr2.length) {
                            e97 b4 = qpaVarArr2[i23].b(((Integer) arrayList3.get(i22)).intValue(), 0);
                            if (b4 != null) {
                                if (e97.B0(b4.k) == this.r && (this.s == 0 || e97.c2(currentAccount2, b4.k, true, false) == this.s)) {
                                    int[] iArr5 = this.a;
                                    int i24 = iArr5[i23];
                                    if (i24 > 0) {
                                        iArr5[i23] = i24 - 1;
                                    }
                                } else {
                                    int[] iArr6 = this.b;
                                    int i25 = iArr6[i23];
                                    if (i25 > 0) {
                                        iArr6[i23] = i25 - 1;
                                    }
                                }
                                z5 = true;
                            }
                            i23++;
                            z5 = z5;
                        }
                    }
                    i22++;
                    z4 = z5;
                }
                if (z4) {
                    int i26 = 0;
                    while (true) {
                        int[] iArr7 = this.a;
                        if (i26 >= iArr7.length) {
                            break;
                        }
                        int i27 = iArr7[i26];
                        if (i27 < 0 || (i4 = this.b[i26]) < 0) {
                            int[] iArr8 = this.c;
                            if (i27 >= 0) {
                                iArr8[i26] = i27;
                            } else {
                                iArr8[i26] = Math.max(this.b[i26], 0);
                            }
                        } else {
                            this.c[i26] = i27 + i4;
                        }
                        i26++;
                    }
                    int size4 = this.y.size();
                    for (int i28 = 0; i28 < size4; i28++) {
                        ((upa) this.y.get(i28)).R();
                    }
                }
                a();
                return;
            }
            if (i != rt7.o0) {
                if (i == rt7.V) {
                    TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
                    long j3 = this.r;
                    if (j3 >= 0 || chatFull.id != (-j3)) {
                        return;
                    }
                    c(chatFull);
                    return;
                }
                if (i == rt7.a2) {
                    ArrayList arrayList4 = new ArrayList();
                    int i29 = 0;
                    while (true) {
                        qpa[] qpaVarArr3 = this.n;
                        if (i29 >= qpaVarArr3.length) {
                            break;
                        }
                        arrayList4.addAll(qpaVarArr3[i29].a);
                        i29++;
                    }
                    String str = (String) objArr[0];
                    if (str != null) {
                        Utilities.e.b(new wq(arrayList4, str, i2, b3));
                        return;
                    }
                    return;
                }
                if (i == rt7.j3) {
                    e eVar3 = this.x;
                    if (eVar3 != null) {
                        e0a F1 = eVar3.getMessagesController().F1();
                        long j4 = this.r;
                        ArrayList arrayList5 = F1.j;
                        for (int i30 = 0; i30 < arrayList5.size(); i30++) {
                            if (((d0a) arrayList5.get(i30)).a == j4) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    if (!this.h || this.f == z) {
                        return;
                    }
                    this.f = z;
                    int size5 = this.y.size();
                    for (int i31 = 0; i31 < size5; i31++) {
                        ((upa) this.y.get(i31)).R();
                    }
                    return;
                }
                return;
            }
            long longValue8 = ((Long) objArr[0]).longValue();
            if (longValue8 == this.r) {
                i3 = 0;
            } else if (longValue8 != this.w) {
                return;
            } else {
                i3 = 1;
            }
            ArrayList arrayList6 = (ArrayList) objArr[1];
            e eVar4 = this.x;
            int currentAccount3 = eVar4 != null ? eVar4.getCurrentAccount() : -1;
            int size6 = arrayList6.size();
            int i32 = 0;
            while (i32 < size6) {
                e97 e97Var2 = (e97) arrayList6.get(i32);
                int f1 = e97Var2.f1();
                long c2 = e97.c2(currentAccount3, e97Var2.k, z2, z3);
                int h02 = sw6.h0(e97Var2.k);
                boolean z6 = z3;
                long j5 = this.s;
                if (j5 == 0 || c2 == j5) {
                    ?? r7 = z6;
                    while (true) {
                        qpa[] qpaVarArr4 = this.n;
                        if (r7 >= qpaVarArr4.length) {
                            break;
                        }
                        e97 e97Var3 = (e97) qpaVarArr4[r7].b[i3].get(f1);
                        if (e97Var3 != null) {
                            int h03 = sw6.h0(e97Var2.k);
                            if (h02 == -1 || h03 != h02) {
                                this.n[r7].b(f1, i3);
                                if (i3 == 0) {
                                    int[] iArr9 = this.a;
                                    int i33 = iArr9[r7];
                                    if (i33 > 0) {
                                        iArr9[r7] = i33 - 1;
                                    }
                                } else {
                                    int[] iArr10 = this.b;
                                    int i34 = iArr10[r7];
                                    if (i34 > 0) {
                                        iArr10[r7] = i34 - 1;
                                    }
                                }
                            } else {
                                int indexOf = this.n[r7].a.indexOf(e97Var3);
                                if (indexOf >= 0) {
                                    this.n[r7].b[i3].put(f1, e97Var2);
                                    this.n[r7].a.set(indexOf, e97Var2);
                                }
                            }
                        } else {
                            r7++;
                        }
                    }
                }
                i32++;
                z3 = z6;
                z2 = true;
            }
            return;
        }
        if (((Boolean) objArr[6]).booleanValue()) {
            return;
        }
        Integer num = (Integer) objArr[0];
        Integer num2 = (Integer) objArr[1];
        Long l = (Long) objArr[3];
        if (l.longValue() != this.r && l.longValue() != this.w) {
            return;
        }
        int i35 = l.longValue() == this.r ? 0 : 1;
        while (true) {
            qpa[] qpaVarArr5 = this.n;
            if (i12 >= qpaVarArr5.length) {
                return;
            }
            qpaVarArr5[i12].f(i35, num.intValue(), num2.intValue());
            i12++;
        }
    }
}
