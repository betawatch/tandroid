// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r38 implements RequestDelegate {
    public final /* synthetic */ u38 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ fyd c;
    public final /* synthetic */ vtc d;
    public final /* synthetic */ vtc e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ cy9 g;
    public final /* synthetic */ cy9 h;
    public final /* synthetic */ cy9 i;
    public final /* synthetic */ ArrayList j;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;
    public final /* synthetic */ Runnable m;
    public final /* synthetic */ vz0 n;
    public final /* synthetic */ p4c o;
    public final /* synthetic */ vz0 p;

    public r38(vz0 vz0Var, u38 u38Var, String str, fyd fydVar, vtc vtcVar, vtc vtcVar2, ArrayList arrayList, cy9 cy9Var, cy9 cy9Var2, cy9 cy9Var3, ArrayList arrayList2, String str2, String str3, Runnable runnable, vz0 vz0Var2, p4c p4cVar) {
        this.p = vz0Var;
        this.a = u38Var;
        this.b = str;
        this.c = fydVar;
        this.d = vtcVar;
        this.e = vtcVar2;
        this.f = arrayList;
        this.g = cy9Var;
        this.h = cy9Var2;
        this.i = cy9Var3;
        this.j = arrayList2;
        this.k = str2;
        this.l = str3;
        this.m = runnable;
        this.n = vz0Var2;
        this.o = p4cVar;
    }

    public final void a(final bvb bvbVar, final ytc ytcVar, final ytc ytcVar2) {
        vz0 vz0Var = this.p;
        final boolean z = vz0Var.b;
        final int i = vz0Var.c;
        final u38 u38Var = this.a;
        final String str = this.b;
        final fyd fydVar = this.c;
        final vtc vtcVar = this.d;
        final vtc vtcVar2 = this.e;
        final ArrayList arrayList = this.f;
        final cy9 cy9Var = this.g;
        final cy9 cy9Var2 = this.h;
        final cy9 cy9Var3 = this.i;
        final ArrayList arrayList2 = this.j;
        final String str2 = this.k;
        final String str3 = this.l;
        final Runnable runnable = this.m;
        pm.h3(new Runnable() { // from class: q38
            @Override // java.lang.Runnable
            public final void run() {
                vtc vtcVar3;
                int i2;
                vz0 vz0Var2 = r38.this.p;
                bvb bvbVar2 = bvbVar;
                String str4 = str;
                if (bvbVar2 != null) {
                    u38 u38Var2 = u38Var;
                    if (u38Var2 != null) {
                        u38Var2.R(bvbVar2.text, str4);
                    }
                    i2 = ((e) ((i48) vz0Var2.e)).currentAccount;
                    sk.c0(i2, bvbVar2, (i48) vz0Var2.e, fydVar, str4);
                    return;
                }
                boolean z2 = z;
                vtc vtcVar4 = vtcVar;
                vtc vtcVar5 = vtcVar2;
                if (!z2) {
                    ((i48) vz0Var2.e).S1(vtcVar5);
                    ((i48) vz0Var2.e).S1(vtcVar4);
                } else if (vtcVar4 != null) {
                    ((i48) vz0Var2.e).S1(vtcVar4);
                } else {
                    ((i48) vz0Var2.e).S1(vtcVar5);
                }
                ytc ytcVar3 = ytcVar;
                if (ytcVar3 != null) {
                    ((i48) vz0Var2.e).H.values.add(ytcVar3);
                }
                ytc ytcVar4 = ytcVar2;
                if (ytcVar4 != null) {
                    ((i48) vz0Var2.e).H.values.add(ytcVar4);
                }
                ArrayList arrayList3 = arrayList;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        cy9 cy9Var4 = (cy9) arrayList3.get(i3);
                        if (cy9Var4.d != null) {
                            int size2 = ytcVar3.files.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                jtc jtcVar = ytcVar3.files.get(i4);
                                if (jtcVar instanceof ktc) {
                                    ktc ktcVar = (ktc) jtcVar;
                                    vtcVar3 = vtcVar5;
                                    if (Utilities.d(cy9Var4.e, ktcVar.secret, 0)) {
                                        vz0Var2.getClass();
                                        vz0.o(cy9Var4, ktcVar);
                                        break;
                                    }
                                } else {
                                    vtcVar3 = vtcVar5;
                                }
                                i4++;
                                vtcVar5 = vtcVar3;
                            }
                        }
                        vtcVar3 = vtcVar5;
                        i3++;
                        vtcVar5 = vtcVar3;
                    }
                }
                vtc vtcVar6 = vtcVar5;
                cy9 cy9Var5 = cy9Var;
                if (cy9Var5 != null && cy9Var5.d != null) {
                    jtc jtcVar2 = ytcVar3.selfie;
                    if (jtcVar2 instanceof ktc) {
                        ktc ktcVar2 = (ktc) jtcVar2;
                        if (Utilities.d(cy9Var5.e, ktcVar2.secret, 0)) {
                            vz0Var2.getClass();
                            vz0.o(cy9Var5, ktcVar2);
                        }
                    }
                }
                cy9 cy9Var6 = cy9Var2;
                if (cy9Var6 != null && cy9Var6.d != null) {
                    jtc jtcVar3 = ytcVar3.front_side;
                    if (jtcVar3 instanceof ktc) {
                        ktc ktcVar3 = (ktc) jtcVar3;
                        if (Utilities.d(cy9Var6.e, ktcVar3.secret, 0)) {
                            vz0Var2.getClass();
                            vz0.o(cy9Var6, ktcVar3);
                        }
                    }
                }
                cy9 cy9Var7 = cy9Var3;
                if (cy9Var7 != null && cy9Var7.d != null) {
                    jtc jtcVar4 = ytcVar3.reverse_side;
                    if (jtcVar4 instanceof ktc) {
                        ktc ktcVar4 = (ktc) jtcVar4;
                        if (Utilities.d(cy9Var7.e, ktcVar4.secret, 0)) {
                            vz0Var2.getClass();
                            vz0.o(cy9Var7, ktcVar4);
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                if (arrayList4 != null && !arrayList4.isEmpty()) {
                    int size3 = arrayList4.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        cy9 cy9Var8 = (cy9) arrayList4.get(i5);
                        if (cy9Var8.d != null) {
                            int size4 = ytcVar3.translation.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size4) {
                                    jtc jtcVar5 = ytcVar3.translation.get(i6);
                                    if (jtcVar5 instanceof ktc) {
                                        ktc ktcVar5 = (ktc) jtcVar5;
                                        if (Utilities.d(cy9Var8.e, ktcVar5.secret, 0)) {
                                            vz0Var2.getClass();
                                            vz0.o(cy9Var8, ktcVar5);
                                            break;
                                        }
                                    }
                                    i6++;
                                }
                            }
                        }
                    }
                }
                ((i48) vz0Var2.e).W1(vtcVar6, str4, str2, vtcVar4, str3, z2, i);
                runnable.run();
            }
        });
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        int i;
        int i2;
        byte b = 5;
        vz0 vz0Var = this.p;
        if (bvbVar != null) {
            boolean equals = bvbVar.text.equals("EMAIL_VERIFICATION_NEEDED");
            String str = this.b;
            if (equals) {
                kyd kydVar = new kyd();
                kydVar.purpose = new ktb((byte) 1);
                kydVar.email = str;
                i2 = ((e) ((i48) vz0Var.e)).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(kydVar, new wo0((Object) this, (Object) this.b, (Object) this.e, (Object) this.n, (Object) this.a, (byte) 13));
                return;
            }
            if (bvbVar.text.equals("PHONE_VERIFICATION_NEEDED")) {
                pm.h3(new uv7(this.a, bvbVar, str, b));
                return;
            }
        } else {
            p4c p4cVar = this.o;
            if (p4cVar != null) {
                fyd fydVar = new fyd();
                fydVar.value = p4cVar;
                i48 i48Var = (i48) vz0Var.e;
                fydVar.secure_secret_id = i48Var.f1;
                i = ((e) i48Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(fydVar, new c87(this, (ytc) tLObject, b));
                return;
            }
        }
        a(bvbVar, (ytc) tLObject, null);
    }
}
