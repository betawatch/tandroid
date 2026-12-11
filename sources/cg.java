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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cg(Object obj, int i, Object obj2, Object obj3, byte b) {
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
                sw7 sw7Var = (sw7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = li7.s1(djc.t0).Z3.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.J0.run();
                sw7Var.run();
                break;
            case 1:
                ((fh1) obj3).T0(i, (ArrayList) obj2, (Integer) obj);
                break;
            case 2:
                c cVar = (c) obj3;
                final awc awcVar = (awc) obj2;
                ArrayList arrayList = awcVar.b;
                ql8 ql8Var = (ql8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                final int i2 = 0;
                while (i2 < arrayList.size()) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    boolean z = i2 == awcVar.c;
                    r63 r63Var = kp3.J0;
                    arrayList2.add(new m7(context, charSequence, null, this.b, z));
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    arrayList3.add(new Runnable() { // from class: kz1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = objArr2;
                            int i3 = i2;
                            awc awcVar2 = awcVar;
                            switch (b3) {
                                case 0:
                                    awcVar2.d.a(Integer.valueOf(i3));
                                    break;
                                default:
                                    awcVar2.d.a(Integer.valueOf(i3));
                                    break;
                            }
                        }
                    });
                    i2++;
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ql8Var.s;
                Activity activity = ql8Var.a;
                ewb ewbVar = ql8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 0, ewbVar, activity);
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, jh6.M0(2131753742, null), false, ql8Var.r).setOnClickListener(new fb7(ql8Var, (byte) 22));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(activity, ewbVar), b1f.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    Runnable runnable = (Runnable) arrayList3.get(i3);
                    view2.setBackground(jwb.f0(jwb.r1(0.12f, jwb.w0(jwb.E8, ewbVar)), 2, -1));
                    view2.setMinimumWidth(am.M(220.0f));
                    view2.setOnClickListener(new pl8(ql8Var, runnable, (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, b1f.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                break;
            case 3:
                c cVar2 = (c) obj3;
                final awc awcVar2 = (awc) obj2;
                ArrayList arrayList4 = awcVar2.b;
                w05 w05Var = (w05) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                final int i4 = 0;
                while (i4 < arrayList4.size()) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    boolean z2 = i4 == awcVar2.c;
                    r63 r63Var2 = kp3.J0;
                    arrayList5.add(new m7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() { // from class: kz1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            int i32 = i4;
                            awc awcVar22 = awcVar2;
                            switch (b3) {
                                case 0:
                                    awcVar22.d.a(Integer.valueOf(i32));
                                    break;
                                default:
                                    awcVar22.d.a(Integer.valueOf(i32));
                                    break;
                            }
                        }
                    });
                    i4++;
                }
                w05Var.h(arrayList5, arrayList6);
                break;
            case 4:
                xe5 xe5Var = (xe5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) xe5Var.P2.d.f(ca7.C1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    xe5Var.m1(groupCallParticipant, ca7.C1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    be5 be5Var = xe5Var.Q4;
                    if (be5Var != null) {
                        be5Var.dismiss();
                        break;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        xe5Var.O0(true);
                        break;
                    }
                }
                break;
            case 5:
                l61 l61Var = (l61) obj3;
                Context context3 = (Context) obj2;
                vy0 vy0Var = (vy0) obj;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    int i5 = this.b;
                    a78.a(context3, i5, new f((Object) l61Var, (Object) context3, (Object) vy0Var, i5, (byte) 8));
                    break;
                }
                break;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.s7;
                ((o8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    am.g(str);
                    if (i == profileActivity.P3) {
                        m41.b0(profileActivity).i(jh6.M0(2131752736, null)).j();
                    } else {
                        m41.b0(profileActivity).i(jh6.M0(2131752668, null)).j();
                    }
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            default:
                z7c z7cVar = (z7c) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                li7 messagesController = z7cVar.getMessagesController();
                long j = -z7cVar.a;
                if (messagesController.p2(j, tL_forumTopic.id, null)) {
                    z7cVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    z7cVar.finishPreviewFragment();
                    if (m41.a(z7cVar)) {
                        m41.z(z7cVar, 4, 0, z7cVar.getResourceProvider()).j();
                        break;
                    }
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cg(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ cg(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
