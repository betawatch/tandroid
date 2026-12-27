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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ qo1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        du1 du1Var;
        View sendButton;
        View sendButton2;
        byte b = this.a;
        byte b2 = 1;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                if (qx1Var.getUserConfig().p()) {
                    qx1Var.Wc = null;
                    qx1Var.Sd(true);
                    w51.b0(qx1Var).c(oo6.M0(2131754481, null)).j();
                    qx1Var.getMessagesController().o0(true);
                    break;
                } else {
                    qx1Var.showDialog(new w09((e) qx1Var, 3, true));
                    break;
                }
            case 1:
                qx1Var.e0.u1();
                break;
            case 2:
                ArrayList arrayList = qx1Var.R6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((hh7) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                qx1Var.I6 = 0;
                qx1Var.getMessagesController().B3(qx1Var.q6, qx1Var.c());
                qx1Var.J6 = true;
                qx1Var.Bc(false);
                o8 o8Var = qx1Var.p9;
                if (o8Var != null) {
                    o8Var.dismiss();
                    break;
                }
                break;
            case 3:
                ArrayList arrayList2 = qx1Var.R6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((hh7) arrayList2.get(i2)).v5();
                }
                qx1Var.E1 = 0;
                qx1Var.Cd(true);
                qx1Var.getMessagesController().G3(qx1Var.q6, qx1Var.c());
                o8 o8Var2 = qx1Var.p9;
                if (o8Var2 != null) {
                    o8Var2.dismiss();
                    break;
                }
                break;
            case 4:
                ArrayList arrayList3 = qx1Var.R6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((hh7) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                qx1Var.F1 = 0;
                qx1Var.Bd(true);
                qx1Var.getMessagesController().F3(qx1Var.q6, qx1Var.c());
                o8 o8Var3 = qx1Var.p9;
                if (o8Var3 != null) {
                    o8Var3.dismiss();
                    break;
                }
                break;
            case 5:
                qx1Var.l5();
                break;
            case 6:
                gu1 gu1Var = qx1Var.Q8;
                if (gu1Var != null && gu1Var.getParent() != null) {
                    qx1Var.E0.n1();
                    qx1Var.S8.setDrawingReady(false);
                    qx1Var.Q8.setTag(null);
                    qx1Var.q1.removeView(qx1Var.Q8);
                    break;
                }
                break;
            case 7:
                qx1Var.W4(false, false, false);
                break;
            case 8:
                qx1Var.W4(false, true, false);
                break;
            case 9:
                qx1Var.W4(true, false, false);
                break;
            case 10:
                qx1Var.resumeDelayedFragmentAnimation();
                yr1 yr1Var = qx1Var.Fa;
                an.r(yr1Var);
                yr1Var.run();
                qx1Var.getNotificationCenter().o();
                break;
            case 11:
                int childCount = qx1Var.E0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = qx1Var.E0.getChildAt(i4);
                    if (childAt instanceof vf2) {
                        vf2 vf2Var = (vf2) childAt;
                        if (vf2Var.getMessageObject().D == 4) {
                            vf2Var.N1();
                        }
                    }
                }
                break;
            case 12:
                TLRPC.UserFull userFull = qx1Var.z8;
                qx1Var.Tb(userFull != null ? userFull.theme : null);
                break;
            case 13:
                if (qx1Var.getParentActivity() != null && qx1Var.fragmentView != null && (du1Var = qx1Var.e0) != null && (sendButton = du1Var.getSendButton()) != null && qx1Var.e0.getEditField() != null && qx1Var.e0.getEditField().getText().length() >= 5) {
                    boolean z = pwa.a;
                    SharedPreferences.Editor edit = wp7.g1().edit();
                    pwa.J = System.currentTimeMillis();
                    int i5 = pwa.I + 1;
                    pwa.I = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", pwa.J);
                    edit.apply();
                    if (qx1Var.z2 == null) {
                        ls5 D4 = qx1Var.D4(280.0f, 3, -1, true);
                        qx1Var.z2 = D4;
                        D4.y0 = 0.0f;
                        D4.z0 = an.M(56.0f) / 2.0f;
                        qx1Var.z2.v(oo6.M0(2131745409, null));
                    }
                    qx1Var.z2.A(sendButton, true);
                    qx1Var.A2 = true;
                    break;
                }
                break;
            case 14:
                qx1Var.V4 = null;
                qx1Var.W7();
                qx1Var.Y7();
                break;
            case 15:
                qx1Var.U9 = false;
                qx1Var.M7(true);
                break;
            case 16:
                if (qx1Var.getParentActivity() != null && qx1Var.fragmentView != null && qx1Var.e0 != null && qx1Var.ob == null && qx1Var.getMessagesController().Q1(qx1Var.a()) <= 0 && (sendButton2 = qx1Var.e0.getSendButton()) != null && qx1Var.e0.getEditField() != null && qx1Var.e0.getEditField().getText().length() != 0) {
                    boolean z2 = pwa.a;
                    SharedPreferences.Editor edit2 = wp7.g1().edit();
                    pwa.L = System.currentTimeMillis();
                    int i6 = pwa.K + 1;
                    pwa.K = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", pwa.L);
                    edit2.apply();
                    if (qx1Var.B2 == null) {
                        ls5 D42 = qx1Var.D4(280.0f, 3, -1, true);
                        qx1Var.B2 = D42;
                        D42.y0 = 0.0f;
                        D42.v(oo6.M0(2131745411, null));
                    }
                    qx1Var.B2.A(sendButton2, true);
                    qx1Var.C2 = true;
                    break;
                }
                break;
            case 17:
                qx1Var.N7 = null;
                s sVar = qx1Var.u3;
                if (sVar != null) {
                    l36 cameraContainer = sVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, (Property<l36, Float>) View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, (Property<l36, Float>) View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, (Property<l36, Float>) property, 0.0f), ObjectAnimator.ofFloat(qx1Var.u3.getButtonsLayout(), (Property<View, Float>) property, 0.0f), ObjectAnimator.ofInt(qx1Var.u3.getPaint(), sp.b, 0), ObjectAnimator.ofFloat(qx1Var.u3.getMuteImageView(), (Property<View, Float>) property, 0.0f));
                    animatorSet.addListener(new xr1(qx1Var, b2));
                    animatorSet.start();
                    break;
                }
                break;
            case 18:
                if (qx1Var.Fb) {
                    qx1Var.Fb = false;
                    if (qx1Var.I0 != null && !qx1Var.isFinishing()) {
                        qx1Var.fd(true);
                        break;
                    }
                }
                break;
            case 19:
                ArrayList arrayList4 = qx1Var.R6;
                qx1Var.Rc = System.currentTimeMillis();
                if (qx1Var.E0 != null && qx1Var.H0 != null) {
                    int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i8 = TLObject.FLAG_31;
                    for (int i9 = 0; i9 < qx1Var.E0.getChildCount(); i9++) {
                        View childAt2 = qx1Var.E0.getChildAt(i9);
                        if (childAt2 instanceof vf2) {
                            vf2 vf2Var2 = (vf2) childAt2;
                            if (vf2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < vf2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int i1 = ((hh7) vf2Var2.getCurrentMessagesGroup().d.get(i10)).i1();
                                    i7 = Math.min(i7, i1);
                                    i8 = Math.max(i8, i1);
                                }
                            } else if (vf2Var2.getMessageObject() != null) {
                                int i12 = vf2Var2.getMessageObject().i1();
                                i7 = Math.min(i7, i12);
                                i8 = Math.max(i8, i12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            hh7 hh7Var = (hh7) arrayList4.get(i11);
                            ch7 ch7Var = (ch7) qx1Var.U6.f(hh7Var.g1());
                            if (ch7Var != null) {
                                ArrayList arrayList6 = ch7Var.d;
                                if (!arrayList5.contains(Long.valueOf(ch7Var.a))) {
                                    for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                                        hh7 hh7Var2 = (hh7) arrayList6.get(i13);
                                        if (hh7Var2 != null) {
                                            int i14 = hh7Var2.i1();
                                            qx1Var.getMessagesController().o4.h(hh7Var2, i14 >= i7 + (-7) && i14 <= i8 + 7, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(ch7Var.a));
                                }
                            } else {
                                int i15 = hh7Var.i1();
                                qx1Var.getMessagesController().o4.h(hh7Var, i15 >= i7 + (-7) && i15 <= i8 + 7, false);
                            }
                        }
                    }
                }
                if (qx1Var.e5 > 0 && qx1Var.c5 != null) {
                    qx1Var.getMessagesController().o4.h((hh7) qx1Var.c5.get(Integer.valueOf(qx1Var.e5)), true, false);
                }
                qx1Var.Xd();
                break;
            case 20:
                an.F2(qx1Var.c1);
                break;
            case 21:
                qx1Var.K7();
                qx1Var.zd(0, true);
                break;
            case 22:
                qx1Var.F6(false, true, 0.0f);
                break;
            case 23:
                qx1Var.sa();
                break;
            case 24:
                du1 du1Var2 = qx1Var.e0;
                if (du1Var2 != null) {
                    du1Var2.U0(true);
                    break;
                }
                break;
            case 25:
                qx1Var.F6(false, true, 0.0f);
                break;
            case 26:
                qx1Var.H9();
                break;
            case 27:
                qx1Var.F6(false, true, 0.0f);
                break;
            case 28:
                qx1Var.finishFragment();
                break;
            default:
                an.F2(qx1Var.e1);
                break;
        }
    }
}
