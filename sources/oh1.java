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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.TL_error c;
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

    public /* synthetic */ oh1(v61 v61Var, TLObject tLObject, int i, long j, dz0 dz0Var, kqc kqcVar, long j2, boolean z, Context context, wie wieVar, qzc qzcVar, TLRPC.TL_error tL_error) {
        this.n = v61Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = dz0Var;
        this.s = kqcVar;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = wieVar;
        this.y = qzcVar;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qxb qxbVar;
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
        TLRPC.TL_error tL_error = this.c;
        Object obj6 = this.n;
        switch (b) {
            case 0:
                dz0 dz0Var = (dz0) obj5;
                kqc kqcVar = (kqc) obj4;
                Context context = (Context) obj3;
                wie wieVar = (wie) obj2;
                qzc qzcVar = (qzc) obj;
                ((v61) obj6).setLoading(false);
                if (!(tLObject instanceof ted)) {
                    if (tL_error != null) {
                        vs8.v(dz0Var.H, wieVar, tL_error, false);
                        break;
                    }
                } else {
                    ted tedVar = (ted) tLObject;
                    int i = this.b;
                    bv0 g = bv0.g(i);
                    long j2 = this.f;
                    yu0 d = g.d(j2);
                    int i2 = d.a;
                    gj7.w1(i2).q4(tedVar.users, false);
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
                    d.c = tedVar.count;
                    arrayList2.addAll(tedVar.connected_bots);
                    d.d = tedVar.connected_bots.isEmpty() || arrayList2.size() >= d.c;
                    d.h = false;
                    yv7.f(i2).k(yv7.S3, Long.valueOf(d.b));
                    d.a();
                    dz0Var.dismiss();
                    int i3 = 0;
                    while (true) {
                        if (i3 < tedVar.connected_bots.size()) {
                            qxbVar = tedVar.connected_bots.get(i3);
                            if (qxbVar.bot_id != kqcVar.bot_id) {
                                i3++;
                            }
                        } else {
                            qxbVar = null;
                        }
                    }
                    if ((j != j2 || z) && (T = LaunchActivity.T()) != null && (!(T instanceof ai1) || ((ai1) T).V != j2)) {
                        T.presentFragment(new ai1(j2));
                    }
                    if (qxbVar != null) {
                        zu0 e = bv0.g(i).e(j2);
                        long j3 = qxbVar.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((kqc) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    yv7.f(e.a).k(yv7.R3, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new u41(ai1.S0(context, i, qxbVar, j2, wieVar).H, wieVar).V(Arrays.asList(qzcVar), ki6.M0(2131754320, null), ki6.M0(2131754321, null), null).j();
                        break;
                    }
                }
                break;
            default:
                a52 a52Var = (a52) obj6;
                j5 j5Var = (j5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = a52Var.T;
                SparseArray sparseArray = a52Var.S;
                ArrayList arrayList8 = a52Var.Q;
                HashMap hashMap = a52Var.U;
                ArrayList arrayList9 = a52Var.P;
                ArrayList arrayList10 = a52Var.R;
                b52 b52Var = a52Var.b0;
                if (this.b == a52Var.X) {
                    a52Var.W = false;
                    o42 o42Var = b52Var.d0;
                    if (tL_error == null) {
                        p42 p42Var = b52Var.N;
                        o42Var.e(false, true);
                        pcd pcdVar = (pcd) tLObject;
                        a52Var.K = pcdVar.next_rate;
                        int i5 = j5Var.a;
                        p42 p42Var2 = p42Var;
                        xl7.b0(i5).r1(pcdVar.users, pcdVar.chats, true, true);
                        gj7.w1(i5).q4(pcdVar.users, false);
                        gj7.w1(i5).j4(pcdVar.chats, false);
                        if (!z) {
                            arrayList10.clear();
                            sparseArray.clear();
                            arrayList7.clear();
                            hashMap.clear();
                        }
                        int i6 = pcdVar.count;
                        a52Var.O = str;
                        int size = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size) {
                            xa7 xa7Var = (xa7) arrayList4.get(i7);
                            String str2 = xa7Var.Y;
                            ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                            ArrayList arrayList12 = arrayList4;
                            if (arrayList11 == null) {
                                arrayList = new ArrayList();
                                hashMap.put(str2, arrayList);
                                arrayList7.add(str2);
                            } else {
                                arrayList = arrayList11;
                            }
                            arrayList.add(xa7Var);
                            arrayList10.add(xa7Var);
                            sparseArray.put(xa7Var.j1(), xa7Var);
                            i7++;
                            arrayList4 = arrayList12;
                        }
                        if (arrayList10.size() > i6) {
                            i6 = arrayList10.size();
                        }
                        a52Var.Z = arrayList10.size() >= i6;
                        if (arrayList10.isEmpty()) {
                            if (TextUtils.isEmpty(a52Var.O) && this.f == 0 && j == 0) {
                                vxa vxaVar = o42Var.d;
                                kd6 kd6Var = o42Var.e;
                                vxaVar.setText(ki6.M0(2131745363, null));
                                kd6Var.setVisibility(0);
                                kd6Var.setText(ki6.M0(2131745368, null));
                            } else {
                                vxa vxaVar2 = o42Var.d;
                                kd6 kd6Var2 = o42Var.e;
                                vxaVar2.setText(ki6.M0(2131745362, null));
                                kd6Var2.setVisibility(0);
                                kd6Var2.setText(ki6.M0(2131745369, null));
                            }
                        }
                        if (!z) {
                            arrayList9.clear();
                            if (arrayList5 != null) {
                                arrayList9.addAll(arrayList5);
                            }
                            if (str.length() >= 3 && (ki6.M0(2131745463, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= arrayList9.size()) {
                                        arrayList9.add(0, b6f.h(b6f.w0).f());
                                    } else if (!(arrayList9.get(i8) instanceof qzc) || b6f.h(b6f.w0).f().id != ((qzc) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                }
                            }
                            arrayList8.clear();
                            arrayList8.addAll(arrayList6);
                            a52Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(a52Var.O));
                        }
                        int i9 = -1;
                        int i10 = 0;
                        View view = null;
                        while (true) {
                            p42 p42Var3 = p42Var2;
                            if (i10 >= size) {
                                if (view != null) {
                                    p42Var3.removeView(view);
                                }
                                if ((b52Var.b0.getVisibility() == 0 && p42Var3.getChildCount() <= 1) || view != null) {
                                    b52Var.getViewTreeObserver().addOnPreDrawListener(new y42(a52Var, (kp4) view, i9, (byte) 0));
                                }
                                a52Var.f();
                                break;
                            } else {
                                View childAt = p42Var3.getChildAt(i10);
                                if (childAt instanceof kp4) {
                                    i9 = RecyclerView.U(childAt);
                                    view = childAt;
                                }
                                i10++;
                                p42Var2 = p42Var3;
                            }
                        }
                    } else {
                        o42Var.d.setText(ki6.M0(2131745362, null));
                        o42Var.e.setVisibility(0);
                        o42Var.e.setText(ki6.M0(2131745369, null));
                        o42Var.e(false, true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ oh1(a52 a52Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, j5 j5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = a52Var;
        this.b = i;
        this.c = tL_error;
        this.d = tLObject;
        this.r = j5Var;
        this.e = z;
        this.s = str;
        this.w = arrayList;
        this.f = j;
        this.h = j2;
        this.x = arrayList2;
        this.y = arrayList3;
    }
}
