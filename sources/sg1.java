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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg1 implements Runnable {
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

    public /* synthetic */ sg1(o51 o51Var, TLObject tLObject, int i, long j, yx0 yx0Var, TL_payments.starRefProgram starrefprogram, long j2, boolean z, Context context, atb atbVar, TLRPC.User user, TLRPC.TL_error tL_error) {
        this.n = o51Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = yx0Var;
        this.s = starrefprogram;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = atbVar;
        this.y = user;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TL_payments.connectedBotStarRef connectedbotstarref;
        e S;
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
                yx0 yx0Var = (yx0) obj5;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj4;
                Context context = (Context) obj3;
                atb atbVar = (atb) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ((o51) obj6).setLoading(false);
                if (!(tLObject instanceof TL_payments.connectedStarRefBots)) {
                    if (tL_error != null) {
                        zo8.u(yx0Var.E, atbVar, tL_error, false);
                        break;
                    }
                } else {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    int i = this.b;
                    wt0 g = wt0.g(i);
                    long j2 = this.f;
                    tt0 d = g.d(j2);
                    int i2 = d.a;
                    fg7.s1(i2).j4(connectedstarrefbots.users, false);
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
                    d.c = connectedstarrefbots.count;
                    arrayList2.addAll(connectedstarrefbots.connected_bots);
                    d.d = connectedstarrefbots.connected_bots.isEmpty() || arrayList2.size() >= d.c;
                    d.h = false;
                    or7.f(i2).k(or7.N3, Long.valueOf(d.b));
                    d.a();
                    yx0Var.dismiss();
                    int i3 = 0;
                    while (true) {
                        if (i3 < connectedstarrefbots.connected_bots.size()) {
                            connectedbotstarref = connectedstarrefbots.connected_bots.get(i3);
                            if (connectedbotstarref.bot_id != starrefprogram.bot_id) {
                                i3++;
                            }
                        } else {
                            connectedbotstarref = null;
                        }
                    }
                    if ((j != j2 || z) && (S = LaunchActivity.S()) != null && (!(S instanceof bh1) || ((bh1) S).S != j2)) {
                        S.presentFragment(new bh1(j2));
                    }
                    if (connectedbotstarref != null) {
                        ut0 e = wt0.g(i).e(j2);
                        long j3 = connectedbotstarref.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((TL_payments.starRefProgram) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    or7.f(e.a).k(or7.M3, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new p31(bh1.K0(context, i, connectedbotstarref, j2, atbVar).E, atbVar).V(Arrays.asList(user), ue6.M0(2131754320, null), ue6.M0(2131754321, null), null).j();
                        break;
                    }
                }
                break;
            default:
                o42 o42Var = (o42) obj6;
                k5 k5Var = (k5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = o42Var.Q;
                SparseArray sparseArray = o42Var.P;
                ArrayList arrayList8 = o42Var.N;
                HashMap hashMap = o42Var.R;
                ArrayList arrayList9 = o42Var.M;
                ArrayList arrayList10 = o42Var.O;
                p42 p42Var = o42Var.Y;
                if (this.b == o42Var.U) {
                    o42Var.T = false;
                    c42 c42Var = p42Var.a0;
                    if (tL_error == null) {
                        d42 d42Var = p42Var.K;
                        c42Var.e(false, true);
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        o42Var.H = messages_messages.next_rate;
                        int i5 = k5Var.a;
                        d42 d42Var2 = d42Var;
                        vi7.a0(i5).n1(messages_messages.users, messages_messages.chats, true, true);
                        fg7.s1(i5).j4(messages_messages.users, false);
                        fg7.s1(i5).c4(messages_messages.chats, false);
                        if (!z) {
                            arrayList10.clear();
                            sparseArray.clear();
                            arrayList7.clear();
                            hashMap.clear();
                        }
                        int i6 = messages_messages.count;
                        o42Var.L = str;
                        int size = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size) {
                            z77 z77Var = (z77) arrayList4.get(i7);
                            String str2 = z77Var.Y;
                            ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                            ArrayList arrayList12 = arrayList4;
                            if (arrayList11 == null) {
                                arrayList = new ArrayList();
                                hashMap.put(str2, arrayList);
                                arrayList7.add(str2);
                            } else {
                                arrayList = arrayList11;
                            }
                            arrayList.add(z77Var);
                            arrayList10.add(z77Var);
                            sparseArray.put(z77Var.e1(), z77Var);
                            i7++;
                            arrayList4 = arrayList12;
                        }
                        if (arrayList10.size() > i6) {
                            i6 = arrayList10.size();
                        }
                        o42Var.W = arrayList10.size() >= i6;
                        if (arrayList10.isEmpty()) {
                            if (TextUtils.isEmpty(o42Var.L) && this.f == 0 && j == 0) {
                                sua suaVar = c42Var.d;
                                t96 t96Var = c42Var.e;
                                suaVar.setText(ue6.M0(2131745516, null));
                                t96Var.setVisibility(0);
                                t96Var.setText(ue6.M0(2131745521, null));
                            } else {
                                sua suaVar2 = c42Var.d;
                                t96 t96Var2 = c42Var.e;
                                suaVar2.setText(ue6.M0(2131745515, null));
                                t96Var2.setVisibility(0);
                                t96Var2.setText(ue6.M0(2131745522, null));
                            }
                        }
                        if (!z) {
                            arrayList9.clear();
                            if (arrayList5 != null) {
                                arrayList9.addAll(arrayList5);
                            }
                            if (str.length() >= 3 && (ue6.M0(2131745616, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= arrayList9.size()) {
                                        arrayList9.add(0, dgc.h(dgc.t0).f());
                                    } else if (!(arrayList9.get(i8) instanceof TLRPC.User) || dgc.h(dgc.t0).f().id != ((TLRPC.User) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                }
                            }
                            arrayList8.clear();
                            arrayList8.addAll(arrayList6);
                            o42Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(o42Var.L));
                        }
                        int i9 = -1;
                        int i10 = 0;
                        View view = null;
                        while (true) {
                            d42 d42Var3 = d42Var2;
                            if (i10 >= size) {
                                if (view != null) {
                                    d42Var3.removeView(view);
                                }
                                if ((p42Var.V.getVisibility() == 0 && d42Var3.getChildCount() <= 1) || view != null) {
                                    p42Var.getViewTreeObserver().addOnPreDrawListener(new m42(o42Var, (rm4) view, i9, (byte) 0));
                                }
                                o42Var.f();
                                break;
                            } else {
                                View childAt = d42Var3.getChildAt(i10);
                                if (childAt instanceof rm4) {
                                    i9 = RecyclerView.S(childAt);
                                    view = childAt;
                                }
                                i10++;
                                d42Var2 = d42Var3;
                            }
                        }
                    } else {
                        c42Var.d.setText(ue6.M0(2131745515, null));
                        c42Var.e.setVisibility(0);
                        c42Var.e.setText(ue6.M0(2131745522, null));
                        c42Var.e(false, true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ sg1(o42 o42Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, k5 k5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = o42Var;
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
