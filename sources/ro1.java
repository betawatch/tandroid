// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;

    public /* synthetic */ ro1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        eu1 eu1Var;
        View sendButton;
        View sendButton2;
        byte b = this.a;
        byte b2 = 1;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                if (rx1Var.getUserConfig().p()) {
                    rx1Var.Wc = null;
                    rx1Var.Sd(true);
                    x51.b0(rx1Var).c(qo6.M0(2131754481, null)).j();
                    rx1Var.getMessagesController().o0(true);
                    break;
                } else {
                    rx1Var.showDialog(new w19((e) rx1Var, 3, true));
                    break;
                }
            case 1:
                rx1Var.e0.u1();
                break;
            case 2:
                ArrayList arrayList = rx1Var.R6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((vh7) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                rx1Var.I6 = 0;
                rx1Var.getMessagesController().B3(rx1Var.q6, rx1Var.c());
                rx1Var.J6 = true;
                rx1Var.Bc(false);
                o8 o8Var = rx1Var.p9;
                if (o8Var != null) {
                    o8Var.dismiss();
                    break;
                }
                break;
            case 3:
                ArrayList arrayList2 = rx1Var.R6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((vh7) arrayList2.get(i2)).v5();
                }
                rx1Var.E1 = 0;
                rx1Var.Cd(true);
                rx1Var.getMessagesController().G3(rx1Var.q6, rx1Var.c());
                o8 o8Var2 = rx1Var.p9;
                if (o8Var2 != null) {
                    o8Var2.dismiss();
                    break;
                }
                break;
            case 4:
                ArrayList arrayList3 = rx1Var.R6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((vh7) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                rx1Var.F1 = 0;
                rx1Var.Bd(true);
                rx1Var.getMessagesController().F3(rx1Var.q6, rx1Var.c());
                o8 o8Var3 = rx1Var.p9;
                if (o8Var3 != null) {
                    o8Var3.dismiss();
                    break;
                }
                break;
            case 5:
                rx1Var.l5();
                break;
            case 6:
                hu1 hu1Var = rx1Var.Q8;
                if (hu1Var != null && hu1Var.getParent() != null) {
                    rx1Var.E0.n1();
                    rx1Var.S8.setDrawingReady(false);
                    rx1Var.Q8.setTag(null);
                    rx1Var.q1.removeView(rx1Var.Q8);
                    break;
                }
                break;
            case 7:
                rx1Var.W4(false, false, false);
                break;
            case 8:
                rx1Var.W4(false, true, false);
                break;
            case 9:
                rx1Var.W4(true, false, false);
                break;
            case 10:
                rx1Var.resumeDelayedFragmentAnimation();
                zr1 zr1Var = rx1Var.Fa;
                an.r(zr1Var);
                zr1Var.run();
                rx1Var.getNotificationCenter().o();
                break;
            case 11:
                int childCount = rx1Var.E0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = rx1Var.E0.getChildAt(i4);
                    if (childAt instanceof wf2) {
                        wf2 wf2Var = (wf2) childAt;
                        if (wf2Var.getMessageObject().D == 4) {
                            wf2Var.N1();
                        }
                    }
                }
                break;
            case 12:
                TLRPC.UserFull userFull = rx1Var.z8;
                rx1Var.Tb(userFull != null ? userFull.theme : null);
                break;
            case 13:
                if (rx1Var.getParentActivity() != null && rx1Var.fragmentView != null && (eu1Var = rx1Var.e0) != null && (sendButton = eu1Var.getSendButton()) != null && rx1Var.e0.getEditField() != null && rx1Var.e0.getEditField().getText().length() >= 5) {
                    boolean z = pxa.a;
                    SharedPreferences.Editor edit = kq7.g1().edit();
                    pxa.J = System.currentTimeMillis();
                    int i5 = pxa.I + 1;
                    pxa.I = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", pxa.J);
                    edit.apply();
                    if (rx1Var.z2 == null) {
                        ns5 D4 = rx1Var.D4(280.0f, 3, -1, true);
                        rx1Var.z2 = D4;
                        D4.y0 = 0.0f;
                        D4.z0 = an.M(56.0f) / 2.0f;
                        rx1Var.z2.v(qo6.M0(2131745409, null));
                    }
                    rx1Var.z2.A(sendButton, true);
                    rx1Var.A2 = true;
                    break;
                }
                break;
            case 14:
                rx1Var.V4 = null;
                rx1Var.W7();
                rx1Var.Y7();
                break;
            case 15:
                rx1Var.U9 = false;
                rx1Var.M7(true);
                break;
            case 16:
                if (rx1Var.getParentActivity() != null && rx1Var.fragmentView != null && rx1Var.e0 != null && rx1Var.ob == null && rx1Var.getMessagesController().Q1(rx1Var.a()) <= 0 && (sendButton2 = rx1Var.e0.getSendButton()) != null && rx1Var.e0.getEditField() != null && rx1Var.e0.getEditField().getText().length() != 0) {
                    boolean z2 = pxa.a;
                    SharedPreferences.Editor edit2 = kq7.g1().edit();
                    pxa.L = System.currentTimeMillis();
                    int i6 = pxa.K + 1;
                    pxa.K = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", pxa.L);
                    edit2.apply();
                    if (rx1Var.B2 == null) {
                        ns5 D42 = rx1Var.D4(280.0f, 3, -1, true);
                        rx1Var.B2 = D42;
                        D42.y0 = 0.0f;
                        D42.v(qo6.M0(2131745411, null));
                    }
                    rx1Var.B2.A(sendButton2, true);
                    rx1Var.C2 = true;
                    break;
                }
                break;
            case 17:
                rx1Var.N7 = null;
                s sVar = rx1Var.u3;
                if (sVar != null) {
                    n36 cameraContainer = sVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, (Property<n36, Float>) View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, (Property<n36, Float>) View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, (Property<n36, Float>) property, 0.0f), ObjectAnimator.ofFloat(rx1Var.u3.getButtonsLayout(), (Property<View, Float>) property, 0.0f), ObjectAnimator.ofInt(rx1Var.u3.getPaint(), sp.b, 0), ObjectAnimator.ofFloat(rx1Var.u3.getMuteImageView(), (Property<View, Float>) property, 0.0f));
                    animatorSet.addListener(new yr1(rx1Var, b2));
                    animatorSet.start();
                    break;
                }
                break;
            case 18:
                if (rx1Var.Fb) {
                    rx1Var.Fb = false;
                    if (rx1Var.I0 != null && !rx1Var.isFinishing()) {
                        rx1Var.fd(true);
                        break;
                    }
                }
                break;
            case 19:
                ArrayList arrayList4 = rx1Var.R6;
                rx1Var.Rc = System.currentTimeMillis();
                if (rx1Var.E0 != null && rx1Var.H0 != null) {
                    int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i8 = TLObject.FLAG_31;
                    for (int i9 = 0; i9 < rx1Var.E0.getChildCount(); i9++) {
                        View childAt2 = rx1Var.E0.getChildAt(i9);
                        if (childAt2 instanceof wf2) {
                            wf2 wf2Var2 = (wf2) childAt2;
                            if (wf2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < wf2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int i1 = ((vh7) wf2Var2.getCurrentMessagesGroup().d.get(i10)).i1();
                                    i7 = Math.min(i7, i1);
                                    i8 = Math.max(i8, i1);
                                }
                            } else if (wf2Var2.getMessageObject() != null) {
                                int i12 = wf2Var2.getMessageObject().i1();
                                i7 = Math.min(i7, i12);
                                i8 = Math.max(i8, i12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            vh7 vh7Var = (vh7) arrayList4.get(i11);
                            qh7 qh7Var = (qh7) rx1Var.U6.f(vh7Var.g1());
                            if (qh7Var != null) {
                                ArrayList arrayList6 = qh7Var.d;
                                if (!arrayList5.contains(Long.valueOf(qh7Var.a))) {
                                    for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                                        vh7 vh7Var2 = (vh7) arrayList6.get(i13);
                                        if (vh7Var2 != null) {
                                            int i14 = vh7Var2.i1();
                                            rx1Var.getMessagesController().o4.h(vh7Var2, i14 >= i7 + (-7) && i14 <= i8 + 7, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(qh7Var.a));
                                }
                            } else {
                                int i15 = vh7Var.i1();
                                rx1Var.getMessagesController().o4.h(vh7Var, i15 >= i7 + (-7) && i15 <= i8 + 7, false);
                            }
                        }
                    }
                }
                if (rx1Var.e5 > 0 && rx1Var.c5 != null) {
                    rx1Var.getMessagesController().o4.h((vh7) rx1Var.c5.get(Integer.valueOf(rx1Var.e5)), true, false);
                }
                rx1Var.Xd();
                break;
            case 20:
                an.F2(rx1Var.c1);
                break;
            case 21:
                rx1Var.K7();
                rx1Var.zd(0, true);
                break;
            case 22:
                rx1Var.F6(false, true, 0.0f);
                break;
            case 23:
                rx1Var.sa();
                break;
            case 24:
                eu1 eu1Var2 = rx1Var.e0;
                if (eu1Var2 != null) {
                    eu1Var2.U0(true);
                    break;
                }
                break;
            case 25:
                rx1Var.F6(false, true, 0.0f);
                break;
            case 26:
                rx1Var.H9();
                break;
            case 27:
                rx1Var.F6(false, true, 0.0f);
                break;
            case 28:
                rx1Var.finishFragment();
                break;
            default:
                an.F2(rx1Var.e1);
                break;
        }
    }
}
