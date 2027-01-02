// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ bvb c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ ug1(e61 e61Var, TLObject tLObject, int i, long j, ny0 ny0Var, zxc zxcVar, long j2, boolean z, Context context, ave aveVar, w8d w8dVar, bvb bvbVar) {
        this.n = e61Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = ny0Var;
        this.s = zxcVar;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = aveVar;
        this.y = w8dVar;
        this.c = bvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        opb opbVar;
        e T;
        ArrayList arrayList;
        byte b = this.a;
        Object obj = this.y;
        Object obj2 = this.x;
        long j = this.h;
        Object obj3 = this.w;
        Object obj4 = this.s;
        boolean z = this.e;
        Object obj5 = this.r;
        TLObject tLObject = this.d;
        bvb bvbVar = this.c;
        Object obj6 = this.n;
        switch (b) {
            case 0:
                ny0 ny0Var = (ny0) obj5;
                zxc zxcVar = (zxc) obj4;
                Context context = (Context) obj3;
                ave aveVar = (ave) obj2;
                w8d w8dVar = (w8d) obj;
                ((e61) obj6).setLoading(false);
                if (!(tLObject instanceof hqd)) {
                    if (bvbVar != null) {
                        qm8.v(ny0Var.H, aveVar, bvbVar, false);
                        break;
                    }
                } else {
                    hqd hqdVar = (hqd) tLObject;
                    int i = this.b;
                    nu0 g = nu0.g(i);
                    long j2 = this.f;
                    ku0 d = g.d(j2);
                    int i2 = d.a;
                    rd7.w1(i2).o4(hqdVar.users, false);
                    d.c = 0;
                    d.h = false;
                    d.d = false;
                    ArrayList arrayList2 = d.e;
                    arrayList2.clear();
                    if (d.i != 0) {
                        ConnectionsManager.getInstance(i2).cancelRequest(d.i, true);
                        d.i = 0;
                    }
                    d.g = false;
                    d.c = hqdVar.count;
                    arrayList2.addAll(hqdVar.connected_bots);
                    d.d = hqdVar.connected_bots.isEmpty() || arrayList2.size() >= d.c;
                    d.h = false;
                    jq7.f(i2).k(jq7.S3, Long.valueOf(d.b));
                    d.a();
                    ny0Var.dismiss();
                    int i3 = 0;
                    while (true) {
                        if (i3 < hqdVar.connected_bots.size()) {
                            opbVar = hqdVar.connected_bots.get(i3);
                            if (opbVar.bot_id != zxcVar.bot_id) {
                                i3++;
                            }
                        } else {
                            opbVar = null;
                        }
                    }
                    if ((j != j2 || z) && (T = LaunchActivity.T()) != null && (!(T instanceof gh1) || ((gh1) T).V != j2)) {
                        T.presentFragment(new gh1(j2));
                    }
                    if (opbVar != null) {
                        lu0 e = nu0.g(i).e(j2);
                        long j3 = opbVar.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((zxc) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    jq7.f(e.a).k(jq7.R3, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new d41(gh1.S0(context, i, opbVar, j2, aveVar).H, aveVar).V(Arrays.asList(w8dVar), md6.M0(2131754320, null), md6.M0(2131754321, null), null).j();
                        break;
                    }
                }
                break;
            default:
                k32 k32Var = (k32) obj6;
                l5 l5Var = (l5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = k32Var.T;
                SparseArray sparseArray = k32Var.S;
                ArrayList arrayList8 = k32Var.Q;
                HashMap hashMap = k32Var.U;
                ArrayList arrayList9 = k32Var.P;
                ArrayList arrayList10 = k32Var.R;
                l32 l32Var = k32Var.b0;
                if (this.b == k32Var.X) {
                    k32Var.W = false;
                    y22 y22Var = l32Var.d0;
                    if (bvbVar == null) {
                        z22 z22Var = l32Var.N;
                        y22Var.e(false, true);
                        und undVar = (und) tLObject;
                        k32Var.K = undVar.next_rate;
                        int i5 = l5Var.a;
                        z22 z22Var2 = z22Var;
                        hg7.c0(i5).s1(undVar.users, undVar.chats, true, true);
                        rd7.w1(i5).o4(undVar.users, false);
                        rd7.w1(i5).h4(undVar.chats, false);
                        if (!z) {
                            arrayList10.clear();
                            sparseArray.clear();
                            arrayList7.clear();
                            hashMap.clear();
                        }
                        int i6 = undVar.count;
                        k32Var.O = str;
                        int size = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size) {
                            n57 n57Var = (n57) arrayList4.get(i7);
                            String str2 = n57Var.Y;
                            ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                            ArrayList arrayList12 = arrayList4;
                            if (arrayList11 == null) {
                                arrayList = new ArrayList();
                                hashMap.put(str2, arrayList);
                                arrayList7.add(str2);
                            } else {
                                arrayList = arrayList11;
                            }
                            arrayList.add(n57Var);
                            arrayList10.add(n57Var);
                            sparseArray.put(n57Var.j1(), n57Var);
                            i7++;
                            arrayList4 = arrayList12;
                        }
                        if (arrayList10.size() > i6) {
                            i6 = arrayList10.size();
                        }
                        k32Var.Z = arrayList10.size() >= i6;
                        if (arrayList10.isEmpty()) {
                            if (TextUtils.isEmpty(k32Var.O) && this.f == 0 && j == 0) {
                                coa coaVar = y22Var.d;
                                x76 x76Var = y22Var.e;
                                coaVar.setText(md6.M0(2131745330, null));
                                x76Var.setVisibility(0);
                                x76Var.setText(md6.M0(2131745335, null));
                            } else {
                                coa coaVar2 = y22Var.d;
                                x76 x76Var2 = y22Var.e;
                                coaVar2.setText(md6.M0(2131745329, null));
                                x76Var2.setVisibility(0);
                                x76Var2.setText(md6.M0(2131745336, null));
                            }
                        }
                        if (!z) {
                            arrayList9.clear();
                            if (arrayList5 != null) {
                                arrayList9.addAll(arrayList5);
                            }
                            if (str.length() >= 3 && (md6.M0(2131745430, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= arrayList9.size()) {
                                        arrayList9.add(0, yhf.h(yhf.w0).f());
                                    } else if (!(arrayList9.get(i8) instanceof w8d) || yhf.h(yhf.w0).f().id != ((w8d) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                }
                            }
                            arrayList8.clear();
                            arrayList8.addAll(arrayList6);
                            k32Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(k32Var.O));
                        }
                        int i9 = -1;
                        int i10 = 0;
                        View view = null;
                        while (true) {
                            z22 z22Var3 = z22Var2;
                            if (i10 >= size) {
                                if (view != null) {
                                    z22Var3.removeView(view);
                                }
                                if ((l32Var.b0.getVisibility() == 0 && z22Var3.getChildCount() <= 1) || view != null) {
                                    l32Var.getViewTreeObserver().addOnPreDrawListener(new i32(k32Var, (fl4) view, i9, (byte) 0));
                                }
                                k32Var.f();
                                break;
                            } else {
                                View childAt = z22Var3.getChildAt(i10);
                                if (childAt instanceof fl4) {
                                    i9 = RecyclerView.U(childAt);
                                    view = childAt;
                                }
                                i10++;
                                z22Var2 = z22Var3;
                            }
                        }
                    } else {
                        y22Var.d.setText(md6.M0(2131745329, null));
                        y22Var.e.setVisibility(0);
                        y22Var.e.setText(md6.M0(2131745336, null));
                        y22Var.e(false, true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ug1(k32 k32Var, int i, bvb bvbVar, TLObject tLObject, l5 l5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = k32Var;
        this.b = i;
        this.c = bvbVar;
        this.d = tLObject;
        this.r = l5Var;
        this.e = z;
        this.s = str;
        this.w = arrayList;
        this.f = j;
        this.h = j2;
        this.x = arrayList2;
        this.y = arrayList3;
    }
}
