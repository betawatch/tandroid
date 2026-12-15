// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dg(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object[] objArr = 0;
        int i = this.b;
        final byte b2 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                int[] iArr = (int[]) obj3;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) obj2;
                px7 px7Var = (px7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = ij7.s1(wkc.t0).Z3.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.J0.run();
                px7Var.run();
                break;
            case 1:
                ((ih1) obj3).T0(i, (ArrayList) obj2, (Integer) obj);
                break;
            case 2:
                c cVar = (c) obj3;
                final txc txcVar = (txc) obj2;
                ArrayList arrayList = txcVar.b;
                qm8 qm8Var = (qm8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                final int i2 = 0;
                while (i2 < arrayList.size()) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    boolean z = i2 == txcVar.c;
                    f73 f73Var = xp3.J0;
                    arrayList2.add(new m7(context, charSequence, null, this.b, z));
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    arrayList3.add(new Runnable() { // from class: jz1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = objArr2;
                            int i3 = i2;
                            txc txcVar2 = txcVar;
                            switch (b3) {
                                case 0:
                                    txcVar2.d.a(Integer.valueOf(i3));
                                    break;
                                default:
                                    txcVar2.d.a(Integer.valueOf(i3));
                                    break;
                            }
                        }
                    });
                    i2++;
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = qm8Var.s;
                Activity activity = qm8Var.a;
                rxb rxbVar = qm8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 0, rxbVar, activity);
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, fi6.M0(2131753742, null), false, qm8Var.r).setOnClickListener(new zb7(qm8Var, (byte) 22));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(activity, rxbVar), x2f.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    Runnable runnable = (Runnable) arrayList3.get(i3);
                    view2.setBackground(vxb.c0(vxb.p1(0.12f, vxb.u0(vxb.y8, rxbVar)), 2, -1));
                    view2.setMinimumWidth(bm.M(220.0f));
                    view2.setOnClickListener(new pm8(qm8Var, runnable, (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, x2f.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                break;
            case 3:
                c cVar2 = (c) obj3;
                final txc txcVar2 = (txc) obj2;
                ArrayList arrayList4 = txcVar2.b;
                m15 m15Var = (m15) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                final int i4 = 0;
                while (i4 < arrayList4.size()) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    boolean z2 = i4 == txcVar2.c;
                    f73 f73Var2 = xp3.J0;
                    arrayList5.add(new m7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() { // from class: jz1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            int i32 = i4;
                            txc txcVar22 = txcVar2;
                            switch (b3) {
                                case 0:
                                    txcVar22.d.a(Integer.valueOf(i32));
                                    break;
                                default:
                                    txcVar22.d.a(Integer.valueOf(i32));
                                    break;
                            }
                        }
                    });
                    i4++;
                }
                m15Var.h(arrayList5, arrayList6);
                break;
            case 4:
                sf5 sf5Var = (sf5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) sf5Var.P2.d.f(xa7.C1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    sf5Var.m1(groupCallParticipant, xa7.C1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    we5 we5Var = sf5Var.Q4;
                    if (we5Var != null) {
                        we5Var.dismiss();
                        break;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        sf5Var.O0(true);
                        break;
                    }
                }
                break;
            case 5:
                o61 o61Var = (o61) obj3;
                Context context3 = (Context) obj2;
                vy0 vy0Var = (vy0) obj;
                if (!o61Var.R) {
                    o61Var.setLoading(true);
                    int i5 = this.b;
                    b88.a(context3, i5, new f((Object) o61Var, (Object) context3, (Object) vy0Var, i5, (byte) 8));
                    break;
                }
                break;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.s7;
                ((o8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    bm.g(str);
                    if (i == profileActivity.P3) {
                        m41.b0(profileActivity).i(fi6.M0(2131752736, null)).j();
                    } else {
                        m41.b0(profileActivity).i(fi6.M0(2131752668, null)).j();
                    }
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                s9c s9cVar = (s9c) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                ij7 messagesController = s9cVar.getMessagesController();
                long j = -s9cVar.a;
                if (messagesController.p2(j, tL_forumTopic.id, null)) {
                    s9cVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    s9cVar.finishPreviewFragment();
                    if (m41.a(s9cVar)) {
                        m41.z(s9cVar, 4, 0, s9cVar.getResourceProvider()).j();
                        break;
                    }
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dg(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ dg(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
