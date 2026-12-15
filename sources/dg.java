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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                vx7 vx7Var = (vx7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = oj7.s1(ilc.t0).Z3.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.J0.run();
                vx7Var.run();
                break;
            case 1:
                ((ih1) obj3).T0(i, (ArrayList) obj2, (Integer) obj);
                break;
            case 2:
                c cVar = (c) obj3;
                final fyc fycVar = (fyc) obj2;
                ArrayList arrayList = fycVar.b;
                wm8 wm8Var = (wm8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                final int i2 = 0;
                while (i2 < arrayList.size()) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    boolean z = i2 == fycVar.c;
                    f73 f73Var = zp3.J0;
                    arrayList2.add(new m7(context, charSequence, null, this.b, z));
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    arrayList3.add(new Runnable() { // from class: jz1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = objArr2;
                            int i3 = i2;
                            fyc fycVar2 = fycVar;
                            switch (b3) {
                                case 0:
                                    fycVar2.d.a(Integer.valueOf(i3));
                                    break;
                                default:
                                    fycVar2.d.a(Integer.valueOf(i3));
                                    break;
                            }
                        }
                    });
                    i2++;
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = wm8Var.s;
                Activity activity = wm8Var.a;
                cyb cybVar = wm8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 0, cybVar, activity);
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, ki6.M0(2131753742, null), false, wm8Var.r).setOnClickListener(new gc7(wm8Var, (byte) 22));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(activity, cybVar), l3f.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    Runnable runnable = (Runnable) arrayList3.get(i3);
                    view2.setBackground(gyb.c0(gyb.p1(0.12f, gyb.u0(gyb.y8, cybVar)), 2, -1));
                    view2.setMinimumWidth(bm.M(220.0f));
                    view2.setOnClickListener(new vm8(wm8Var, runnable, (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, l3f.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                break;
            case 3:
                c cVar2 = (c) obj3;
                final fyc fycVar2 = (fyc) obj2;
                ArrayList arrayList4 = fycVar2.b;
                r15 r15Var = (r15) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                final int i4 = 0;
                while (i4 < arrayList4.size()) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    boolean z2 = i4 == fycVar2.c;
                    f73 f73Var2 = zp3.J0;
                    arrayList5.add(new m7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() { // from class: jz1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            int i32 = i4;
                            fyc fycVar22 = fycVar2;
                            switch (b3) {
                                case 0:
                                    fycVar22.d.a(Integer.valueOf(i32));
                                    break;
                                default:
                                    fycVar22.d.a(Integer.valueOf(i32));
                                    break;
                            }
                        }
                    });
                    i4++;
                }
                r15Var.h(arrayList5, arrayList6);
                break;
            case 4:
                xf5 xf5Var = (xf5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) xf5Var.P2.d.f(db7.C1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    xf5Var.m1(groupCallParticipant, db7.C1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    bf5 bf5Var = xf5Var.Q4;
                    if (bf5Var != null) {
                        bf5Var.dismiss();
                        break;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        xf5Var.O0(true);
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
                    h88.a(context3, i5, new f((Object) o61Var, (Object) context3, (Object) vy0Var, i5, (byte) 8));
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
                        m41.b0(profileActivity).i(ki6.M0(2131752736, null)).j();
                    } else {
                        m41.b0(profileActivity).i(ki6.M0(2131752668, null)).j();
                    }
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            default:
                dac dacVar = (dac) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                oj7 messagesController = dacVar.getMessagesController();
                long j = -dacVar.a;
                if (messagesController.p2(j, tL_forumTopic.id, null)) {
                    dacVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    dacVar.finishPreviewFragment();
                    if (m41.a(dacVar)) {
                        m41.z(dacVar, 4, 0, dacVar.getResourceProvider()).j();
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
