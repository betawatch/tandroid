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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh1 implements Runnable {
    public final /* synthetic */ byte a = 0;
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

    public /* synthetic */ eh1(c61 c61Var, TLObject tLObject, int i, long j, my0 my0Var, TL_payments.starRefProgram starrefprogram, long j2, boolean z, Context context, wqb wqbVar, TLRPC.User user, TLRPC.TL_error tL_error) {
        this.n = c61Var;
        this.d = tLObject;
        this.b = i;
        this.f = j;
        this.r = my0Var;
        this.s = starrefprogram;
        this.h = j2;
        this.e = z;
        this.w = context;
        this.x = wqbVar;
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
                my0 my0Var = (my0) obj5;
                TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj4;
                Context context = (Context) obj3;
                wqb wqbVar = (wqb) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ((c61) obj6).setLoading(false);
                if (!(tLObject instanceof TL_payments.connectedStarRefBots)) {
                    if (tL_error != null) {
                        um8.u(my0Var.F, wqbVar, tL_error, false);
                        break;
                    }
                } else {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    int i = this.b;
                    ku0 g = ku0.g(i);
                    long j2 = this.f;
                    hu0 d = g.d(j2);
                    int i2 = d.a;
                    ye7.t1(i2).k4(connectedstarrefbots.users, false);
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
                    op7.f(i2).k(op7.N3, Long.valueOf(d.b));
                    d.a();
                    my0Var.dismiss();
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
                    if ((j != j2 || z) && (S = LaunchActivity.S()) != null && (!(S instanceof nh1) || ((nh1) S).S != j2)) {
                        S.presentFragment(new nh1(j2));
                    }
                    if (connectedbotstarref != null) {
                        iu0 e = ku0.g(i).e(j2);
                        long j3 = connectedbotstarref.bot_id;
                        ArrayList arrayList3 = e.e;
                        int i4 = 0;
                        while (true) {
                            if (i4 < arrayList3.size()) {
                                if (((TL_payments.starRefProgram) arrayList3.get(i4)).bot_id == j3) {
                                    arrayList3.remove(i4);
                                    e.c--;
                                    op7.f(e.a).k(op7.M3, Long.valueOf(e.b));
                                } else {
                                    i4++;
                                }
                            }
                        }
                        new d41(nh1.K0(context, i, connectedbotstarref, j2, wqbVar).F, wqbVar).V(Arrays.asList(user), nd6.M0(2131754328, null), nd6.M0(2131754329, null), null).j();
                        break;
                    }
                }
                break;
            default:
                u42 u42Var = (u42) obj6;
                k5 k5Var = (k5) obj5;
                String str = (String) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = u42Var.Q;
                SparseArray sparseArray = u42Var.P;
                ArrayList arrayList8 = u42Var.N;
                HashMap hashMap = u42Var.R;
                ArrayList arrayList9 = u42Var.M;
                ArrayList arrayList10 = u42Var.O;
                v42 v42Var = u42Var.Y;
                if (this.b == u42Var.U) {
                    u42Var.T = false;
                    i42 i42Var = v42Var.M;
                    if (tL_error == null) {
                        j42 j42Var = v42Var.r;
                        i42Var.e(false, true);
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        u42Var.H = messages_messages.next_rate;
                        int i5 = k5Var.a;
                        j42 j42Var2 = j42Var;
                        nh7.a0(i5).n1(messages_messages.users, messages_messages.chats, true, true);
                        ye7.t1(i5).k4(messages_messages.users, false);
                        ye7.t1(i5).d4(messages_messages.chats, false);
                        if (!z) {
                            arrayList10.clear();
                            sparseArray.clear();
                            arrayList7.clear();
                            hashMap.clear();
                        }
                        int i6 = messages_messages.count;
                        u42Var.L = str;
                        int size = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size) {
                            s67 s67Var = (s67) arrayList4.get(i7);
                            String str2 = s67Var.Y;
                            ArrayList arrayList11 = (ArrayList) hashMap.get(str2);
                            ArrayList arrayList12 = arrayList4;
                            if (arrayList11 == null) {
                                arrayList = new ArrayList();
                                hashMap.put(str2, arrayList);
                                arrayList7.add(str2);
                            } else {
                                arrayList = arrayList11;
                            }
                            arrayList.add(s67Var);
                            arrayList10.add(s67Var);
                            sparseArray.put(s67Var.e1(), s67Var);
                            i7++;
                            arrayList4 = arrayList12;
                        }
                        if (arrayList10.size() > i6) {
                            i6 = arrayList10.size();
                        }
                        u42Var.W = arrayList10.size() >= i6;
                        if (arrayList10.isEmpty()) {
                            if (TextUtils.isEmpty(u42Var.L) && this.f == 0 && j == 0) {
                                osa osaVar = i42Var.d;
                                n86 n86Var = i42Var.e;
                                osaVar.setText(nd6.M0(2131745497, null));
                                n86Var.setVisibility(0);
                                n86Var.setText(nd6.M0(2131745502, null));
                            } else {
                                osa osaVar2 = i42Var.d;
                                n86 n86Var2 = i42Var.e;
                                osaVar2.setText(nd6.M0(2131745496, null));
                                n86Var2.setVisibility(0);
                                n86Var2.setText(nd6.M0(2131745503, null));
                            }
                        }
                        if (!z) {
                            arrayList9.clear();
                            if (arrayList5 != null) {
                                arrayList9.addAll(arrayList5);
                            }
                            if (str.length() >= 3 && (nd6.M0(2131745597, null).toLowerCase().startsWith(str) || "saved messages".startsWith(str))) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= arrayList9.size()) {
                                        arrayList9.add(0, aec.h(aec.t0).f());
                                    } else if (!(arrayList9.get(i8) instanceof TLRPC.User) || aec.h(aec.t0).f().id != ((TLRPC.User) arrayList9.get(i8)).id) {
                                        i8++;
                                    }
                                }
                            }
                            arrayList8.clear();
                            arrayList8.addAll(arrayList6);
                            u42Var.a0(arrayList9, arrayList8, TextUtils.isEmpty(u42Var.L));
                        }
                        int i9 = -1;
                        int i10 = 0;
                        View view = null;
                        while (true) {
                            j42 j42Var3 = j42Var2;
                            if (i10 >= size) {
                                if (view != null) {
                                    j42Var3.removeView(view);
                                }
                                if ((v42Var.K.getVisibility() == 0 && j42Var3.getChildCount() <= 1) || view != null) {
                                    v42Var.getViewTreeObserver().addOnPreDrawListener(new s42(u42Var, (xl4) view, i9, (byte) 0));
                                }
                                u42Var.f();
                                break;
                            } else {
                                View childAt = j42Var3.getChildAt(i10);
                                if (childAt instanceof xl4) {
                                    i9 = RecyclerView.S(childAt);
                                    view = childAt;
                                }
                                i10++;
                                j42Var2 = j42Var3;
                            }
                        }
                    } else {
                        i42Var.d.setText(nd6.M0(2131745496, null));
                        i42Var.e.setVisibility(0);
                        i42Var.e.setText(nd6.M0(2131745503, null));
                        i42Var.e(false, true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ eh1(u42 u42Var, int i, TLRPC.TL_error tL_error, TLObject tLObject, k5 k5Var, boolean z, String str, ArrayList arrayList, long j, long j2, ArrayList arrayList2, ArrayList arrayList3) {
        this.n = u42Var;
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
