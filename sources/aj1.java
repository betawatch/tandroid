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
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj1 implements Runnable {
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

    public /* synthetic */ aj1(y71 y71Var, TLObject tLObject, int i, long j, d01 d01Var, TL_payments.starRefProgram starrefprogram, long j2, boolean z, Context context, bqd bqdVar, TLRPC.User user, TLRPC.TL_error tL_error) {
        this.n = y71Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = d01Var;
        this.s = starrefprogram;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = bqdVar;
        this.y = user;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c1c c1cVar;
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
                d01 d01Var = (d01) obj5;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj4;
                Context context = (Context) obj3;
                bqd bqdVar = (bqd) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ((y71) obj6).setLoading(false);
                if (!(tLObject instanceof tmc)) {
                    if (tL_error != null) {
                        g09.v(d01Var.H, bqdVar, tL_error, false);
                        break;
                    }
                } else {
                    tmc tmcVar = (tmc) tLObject;
                    int i = this.b;
                    bw0 g = bw0.g(i);
                    long j2 = this.f;
                    yv0 d = g.d(j2);
                    int i2 = d.a;
                    wp7.w1(i2).q4(tmcVar.users, false);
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
                    d.c = tmcVar.count;
                    arrayList2.addAll(tmcVar.connected_bots);
                    d.d = tmcVar.connected_bots.isEmpty() || arrayList2.size() >= d.c;
                    d.h = false;
                    q28.f(i2).k(q28.S3, Long.valueOf(d.b));
                    d.a();
                    d01Var.dismiss();
                    int i3 = 0;
                    while (true) {
                        if (i3 < tmcVar.connected_bots.size()) {
                            c1cVar = tmcVar.connected_bots.get(i3);
                            if (c1cVar.bot_id != starrefprogram.bot_id) {
                                i3++;
                            }
                        } else {
                            c1cVar = null;
                        }
                    }
                    if ((j != j2 || z) && (T = LaunchActivity.T()) != null && (!(T instanceof kj1) || ((kj1) T).V != j2)) {
                        T.presentFragment(new kj1(j2));
                    }
                    if (c1cVar != null) {
                        zv0 e = bw0.g(i).e(j2);
                        long j3 = c1cVar.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((TL_payments.starRefProgram) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    q28.f(e.a).k(q28.R3, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new w51(kj1.S0(context, i, c1cVar, j2, bqdVar).H, bqdVar).V(Arrays.asList(user), oo6.M0(2131754320, null), oo6.M0(2131754321, null), null).j();
                        break;
                    }
                }
                break;
            default:
                x62 x62Var = (x62) obj6;
                k5 k5Var = (k5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = x62Var.T;
                SparseArray sparseArray = x62Var.S;
                ArrayList arrayList8 = x62Var.Q;
                HashMap hashMap = x62Var.U;
                ArrayList arrayList9 = x62Var.P;
                ArrayList arrayList10 = x62Var.R;
                y62 y62Var = x62Var.b0;
                if (this.b == x62Var.X) {
                    x62Var.W = false;
                    l62 l62Var = y62Var.d0;
                    if (tL_error == null) {
                        m62 m62Var = y62Var.N;
                        l62Var.e(false, true);
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        x62Var.K = messages_messages.next_rate;
                        int i5 = k5Var.a;
                        m62 m62Var2 = m62Var;
                        ms7.b0(i5).r1(messages_messages.users, messages_messages.chats, true, true);
                        wp7.w1(i5).q4(messages_messages.users, false);
                        wp7.w1(i5).j4(messages_messages.chats, false);
                        if (!z) {
                            arrayList10.clear();
                            sparseArray.clear();
                            arrayList7.clear();
                            hashMap.clear();
                        }
                        int i6 = messages_messages.count;
                        x62Var.O = str;
                        int size = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size) {
                            hh7 hh7Var = (hh7) arrayList4.get(i7);
                            String str2 = hh7Var.Y;
                            ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                            ArrayList arrayList12 = arrayList4;
                            if (arrayList11 == null) {
                                arrayList = new ArrayList();
                                hashMap.put(str2, arrayList);
                                arrayList7.add(str2);
                            } else {
                                arrayList = arrayList11;
                            }
                            arrayList.add(hh7Var);
                            arrayList10.add(hh7Var);
                            sparseArray.put(hh7Var.i1(), hh7Var);
                            i7++;
                            arrayList4 = arrayList12;
                        }
                        if (arrayList10.size() > i6) {
                            i6 = arrayList10.size();
                        }
                        x62Var.Z = arrayList10.size() >= i6;
                        if (arrayList10.isEmpty()) {
                            if (TextUtils.isEmpty(x62Var.O) && this.f == 0 && j == 0) {
                                y7b y7bVar = l62Var.d;
                                nj6 nj6Var = l62Var.e;
                                y7bVar.setText(oo6.M0(2131745363, null));
                                nj6Var.setVisibility(0);
                                nj6Var.setText(oo6.M0(2131745368, null));
                            } else {
                                y7b y7bVar2 = l62Var.d;
                                nj6 nj6Var2 = l62Var.e;
                                y7bVar2.setText(oo6.M0(2131745362, null));
                                nj6Var2.setVisibility(0);
                                nj6Var2.setText(oo6.M0(2131745369, null));
                            }
                        }
                        if (!z) {
                            arrayList9.clear();
                            if (arrayList5 != null) {
                                arrayList9.addAll(arrayList5);
                            }
                            if (str.length() >= 3 && (oo6.M0(2131745463, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= arrayList9.size()) {
                                        arrayList9.add(0, aee.h(aee.w0).f());
                                    } else if (!(arrayList9.get(i8) instanceof TLRPC.User) || aee.h(aee.w0).f().id != ((TLRPC.User) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                }
                            }
                            arrayList8.clear();
                            arrayList8.addAll(arrayList6);
                            x62Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(x62Var.O));
                        }
                        int i9 = -1;
                        int i10 = 0;
                        View view = null;
                        while (true) {
                            m62 m62Var3 = m62Var2;
                            if (i10 >= size) {
                                if (view != null) {
                                    m62Var3.removeView(view);
                                }
                                if ((y62Var.b0.getVisibility() == 0 && m62Var3.getChildCount() <= 1) || view != null) {
                                    y62Var.getViewTreeObserver().addOnPreDrawListener(new v62(x62Var, (ht4) view, i9, (byte) 0));
                                }
                                x62Var.f();
                                break;
                            } else {
                                View childAt = m62Var3.getChildAt(i10);
                                if (childAt instanceof ht4) {
                                    i9 = RecyclerView.U(childAt);
                                    view = childAt;
                                }
                                i10++;
                                m62Var2 = m62Var3;
                            }
                        }
                    } else {
                        l62Var.d.setText(oo6.M0(2131745362, null));
                        l62Var.e.setVisibility(0);
                        l62Var.e.setText(oo6.M0(2131745369, null));
                        l62Var.e(false, true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ aj1(x62 x62Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, k5 k5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = x62Var;
        this.b = i;
        this.c = tL_error;
        this.d = tLObject;
        this.r = k5Var;
        this.e = z;
        this.s = str;
        this.w = arrayList;
        this.f = j;
        this.h = j2;
        this.x = arrayList2;
        this.y = arrayList3;
    }
}
