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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dh(Object obj, int i, Object obj2, Object obj3, byte b) {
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
                r48 r48Var = (r48) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = wp7.w1(aee.w0).c4.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                r48Var.run();
                break;
            case 1:
                ((ti1) obj3).a1(i, (ArrayList) obj2, (Integer) obj);
                break;
            case 2:
                c cVar = (c) obj3;
                final tse tseVar = (tse) obj2;
                ArrayList arrayList = tseVar.b;
                ut8 ut8Var = (ut8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                final int i2 = 0;
                while (i2 < arrayList.size()) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    boolean z = i2 == tseVar.c;
                    c93 c93Var = mt3.M0;
                    arrayList2.add(new m7(context, charSequence, null, this.b, z));
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    arrayList3.add(new Runnable() { // from class: x02
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = objArr2;
                            int i3 = i2;
                            tse tseVar2 = tseVar;
                            switch (b3) {
                                case 0:
                                    tseVar2.d.a(Integer.valueOf(i3));
                                    break;
                                default:
                                    tseVar2.d.a(Integer.valueOf(i3));
                                    break;
                            }
                        }
                    });
                    i2++;
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ut8Var.s;
                Activity activity = ut8Var.a;
                bqd bqdVar = ut8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 0, bqdVar, activity);
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, oo6.M0(2131753710, null), false, ut8Var.r).setOnClickListener(new nw6(ut8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(activity, bqdVar), hyg.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    Runnable runnable = (Runnable) arrayList3.get(i3);
                    view2.setBackground(fqd.d0(fqd.q1(0.12f, fqd.u0(fqd.y8, bqdVar)), 2, -1));
                    view2.setMinimumWidth(an.M(220.0f));
                    view2.setOnClickListener(new tt8(ut8Var, runnable, (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, hyg.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                break;
            case 3:
                c cVar2 = (c) obj3;
                final tse tseVar2 = (tse) obj2;
                ArrayList arrayList4 = tseVar2.b;
                s65 s65Var = (s65) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                final int i4 = 0;
                while (i4 < arrayList4.size()) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    boolean z2 = i4 == tseVar2.c;
                    c93 c93Var2 = mt3.M0;
                    arrayList5.add(new m7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() { // from class: x02
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            int i32 = i4;
                            tse tseVar22 = tseVar2;
                            switch (b3) {
                                case 0:
                                    tseVar22.d.a(Integer.valueOf(i32));
                                    break;
                                default:
                                    tseVar22.d.a(Integer.valueOf(i32));
                                    break;
                            }
                        }
                    });
                    i4++;
                }
                s65Var.h(arrayList5, arrayList6);
                break;
            case 4:
                nl5 nl5Var = (nl5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) nl5Var.S2.d.f(hh7.F1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    nl5Var.n1(groupCallParticipant, hh7.F1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    rk5 rk5Var = nl5Var.T4;
                    if (rk5Var != null) {
                        rk5Var.dismiss();
                        break;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        nl5Var.P0(true);
                        break;
                    }
                }
                break;
            case 5:
                y71 y71Var = (y71) obj3;
                Context context3 = (Context) obj2;
                d01 d01Var = (d01) obj;
                if (!y71Var.U) {
                    y71Var.setLoading(true);
                    int i5 = this.b;
                    ff8.a(context3, i5, new e((Object) y71Var, (Object) context3, (Object) d01Var, i5, (byte) 8));
                    break;
                }
                break;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.o7;
                ((o8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    an.g(str);
                    if (i == profileActivity.S3) {
                        w51.b0(profileActivity).i(oo6.M0(2131752704, null)).j();
                    } else {
                        w51.b0(profileActivity).i(oo6.M0(2131752636, null)).j();
                    }
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            default:
                h2e h2eVar = (h2e) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                wp7 messagesController = h2eVar.getMessagesController();
                long j = -h2eVar.a;
                if (messagesController.t2(j, tL_forumTopic.id, null)) {
                    h2eVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    h2eVar.finishPreviewFragment();
                    if (w51.a(h2eVar)) {
                        w51.z(h2eVar, 4, 0, h2eVar.getResourceProvider()).j();
                        break;
                    }
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dh(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ dh(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
