// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class fa7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ long h;
    public final /* synthetic */ long i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ int n;
    public final /* synthetic */ long o;
    public final /* synthetic */ int p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ int r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ TLMethod u;

    public /* synthetic */ fa7(rd7 rd7Var, long j, int i, int i2, int i3, long j2, int i4, int i5, int i6, int i7, int i8, int i9, int i10, long j3, int i11, boolean z, int i12, boolean z2, boolean z3, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.h = j;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.i = j2;
        this.f = i4;
        this.g = i5;
        this.j = i6;
        this.k = i7;
        this.l = i8;
        this.m = i9;
        this.n = i10;
        this.o = j3;
        this.p = i11;
        this.q = z;
        this.r = i12;
        this.s = z2;
        this.t = z3;
        this.u = tLMethod;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        int i;
        int i2;
        byte b = this.a;
        TLMethod tLMethod = this.u;
        int i3 = this.d;
        switch (b) {
            case 0:
                bce bceVar = (bce) tLMethod;
                rd7 rd7Var = this.b;
                int i4 = this.f;
                if (tLObject != null) {
                    und undVar = (und) tLObject;
                    ArrayList<a9c> arrayList = undVar.messages;
                    long j = this.h;
                    rd7Var.u4(arrayList, j);
                    int size = undVar.messages.size();
                    int i5 = this.c;
                    if (size > i5) {
                        undVar.messages.remove(0);
                    }
                    int i6 = this.e;
                    if (i6 != 0 && !undVar.messages.isEmpty()) {
                        i3 = ((a9c) b50.g(1, undVar.messages)).id;
                        int size2 = undVar.messages.size() - 1;
                        while (true) {
                            if (size2 >= 0) {
                                a9c a9cVar = undVar.messages.get(size2);
                                if (a9cVar.date > i6) {
                                    i3 = a9cVar.id;
                                } else {
                                    size2--;
                                }
                            }
                        }
                    }
                    rd7Var.Z3(undVar, undVar.messages.size(), j, this.i, i5, i3, i6, false, i4, this.g, this.j, this.k, this.l, this.m, false, this.n, this.o, this.p, this.q, this.r, this.s, this.t, null);
                    break;
                } else {
                    pm.h3(new g56(rd7Var, i4, bceVar, bvbVar, (byte) 6));
                    break;
                }
            case 1:
                wbe wbeVar = (wbe) tLMethod;
                rd7 rd7Var2 = this.b;
                int i7 = this.j;
                if (tLObject == null) {
                    pm.h3(new g56(rd7Var2, i7, wbeVar, bvbVar, (byte) 9));
                    break;
                } else {
                    und undVar2 = (und) tLObject;
                    int size3 = undVar2.messages.size();
                    int i8 = this.c;
                    if (size3 > i8) {
                        undVar2.messages.remove(0);
                    }
                    boolean isEmpty = undVar2.messages.isEmpty();
                    int i9 = this.e;
                    int i10 = this.g;
                    if (!isEmpty) {
                        if (i9 == 0) {
                            int i11 = this.f;
                            if (i11 != 0 && i10 == 2 && i3 > 0) {
                                for (int size4 = undVar2.messages.size() - 1; size4 >= 0; size4--) {
                                    a9c a9cVar2 = undVar2.messages.get(size4);
                                    int i12 = a9cVar2.id;
                                    if (i12 > i11 && !a9cVar2.out) {
                                        i2 = i3;
                                        i = i12;
                                        rd7Var2.Z3(undVar2, undVar2.messages.size(), this.h, this.i, i8, i2, i9, false, i7, i, this.k, this.l, this.m, i10, false, this.n, this.o, this.p, this.q, this.r, this.s, this.t, null);
                                        break;
                                    }
                                }
                            }
                        } else {
                            int i13 = ((a9c) b50.g(1, undVar2.messages)).id;
                            int size5 = undVar2.messages.size() - 1;
                            while (true) {
                                if (size5 >= 0) {
                                    a9c a9cVar3 = undVar2.messages.get(size5);
                                    if (a9cVar3.date > i9) {
                                        i3 = a9cVar3.id;
                                    } else {
                                        size5--;
                                    }
                                } else {
                                    i3 = i13;
                                }
                            }
                        }
                    }
                    i = 0;
                    i2 = i3;
                    rd7Var2.Z3(undVar2, undVar2.messages.size(), this.h, this.i, i8, i2, i9, false, i7, i, this.k, this.l, this.m, i10, false, this.n, this.o, this.p, this.q, this.r, this.s, this.t, null);
                }
                break;
            default:
                wae waeVar = (wae) tLMethod;
                rd7 rd7Var3 = this.b;
                int i14 = this.f;
                if (tLObject != null) {
                    und undVar3 = (und) tLObject;
                    ArrayList<a9c> arrayList2 = undVar3.messages;
                    long j2 = this.h;
                    rd7Var3.u4(arrayList2, j2);
                    int size6 = undVar3.messages.size();
                    int i15 = this.c;
                    if (size6 > i15) {
                        undVar3.messages.remove(0);
                    }
                    int i16 = this.e;
                    if (i16 != 0 && !undVar3.messages.isEmpty()) {
                        i3 = ((a9c) b50.g(1, undVar3.messages)).id;
                        int size7 = undVar3.messages.size() - 1;
                        while (true) {
                            if (size7 >= 0) {
                                a9c a9cVar4 = undVar3.messages.get(size7);
                                if (a9cVar4.date > i16) {
                                    i3 = a9cVar4.id;
                                } else {
                                    size7--;
                                }
                            }
                        }
                    }
                    rd7Var3.Z3(undVar3, undVar3.messages.size(), j2, this.i, i15, i3, i16, false, i14, this.g, this.j, this.k, this.l, this.m, false, this.n, this.o, this.p, this.q, this.r, this.s, this.t, null);
                    break;
                } else {
                    pm.h3(new g56(rd7Var3, i14, waeVar, bvbVar, (byte) 8));
                    break;
                }
        }
    }

    public /* synthetic */ fa7(rd7 rd7Var, int i, int i2, int i3, int i4, int i5, long j, long j2, int i6, int i7, int i8, int i9, int i10, long j3, int i11, boolean z, int i12, boolean z2, boolean z3, wbe wbeVar) {
        this.a = (byte) 1;
        this.b = rd7Var;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = j;
        this.i = j2;
        this.j = i6;
        this.k = i7;
        this.l = i8;
        this.m = i9;
        this.n = i10;
        this.o = j3;
        this.p = i11;
        this.q = z;
        this.r = i12;
        this.s = z2;
        this.t = z3;
        this.u = wbeVar;
    }
}
