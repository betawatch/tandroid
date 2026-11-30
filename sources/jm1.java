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
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ jm1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        pr1 pr1Var;
        View sendButton;
        View sendButton2;
        byte b = this.a;
        Object[] objArr = 0;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = cv1Var.M6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((a77) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                cv1Var.D6 = 0;
                cv1Var.getMessagesController().w3(cv1Var.l6, cv1Var.c());
                cv1Var.E6 = true;
                cv1Var.lc(false);
                m8 m8Var = cv1Var.i9;
                if (m8Var != null) {
                    m8Var.dismiss();
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = cv1Var.M6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((a77) arrayList2.get(i2)).g5();
                }
                cv1Var.A1 = 0;
                cv1Var.id(true);
                cv1Var.getMessagesController().B3(cv1Var.l6, cv1Var.c());
                m8 m8Var2 = cv1Var.i9;
                if (m8Var2 != null) {
                    m8Var2.dismiss();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList3 = cv1Var.M6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((a77) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                cv1Var.B1 = 0;
                cv1Var.hd(true);
                cv1Var.getMessagesController().A3(cv1Var.l6, cv1Var.c());
                m8 m8Var3 = cv1Var.i9;
                if (m8Var3 != null) {
                    m8Var3.dismiss();
                    break;
                }
                break;
            case 3:
                cv1Var.a0.o1();
                break;
            case 4:
                cv1Var.d5();
                break;
            case 5:
                cv1Var.O4(false, false, false);
                break;
            case 6:
                cv1Var.O4(false, true, false);
                break;
            case 7:
                cv1Var.O4(true, false, false);
                break;
            case 8:
                int childCount = cv1Var.A0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = cv1Var.A0.getChildAt(i4);
                    if (childAt instanceof fc2) {
                        fc2 fc2Var = (fc2) childAt;
                        if (fc2Var.getMessageObject().D == 4) {
                            fc2Var.J1();
                        }
                    }
                }
                break;
            case 9:
                sr1 sr1Var = cv1Var.K8;
                if (sr1Var != null && sr1Var.getParent() != null) {
                    cv1Var.A0.k1();
                    cv1Var.M8.setDrawingReady(false);
                    cv1Var.K8.setTag(null);
                    cv1Var.m1.removeView(cv1Var.K8);
                    break;
                }
                break;
            case 10:
                hl.C2(cv1Var.Y0);
                break;
            case 11:
                TLRPC.UserFull userFull = cv1Var.t8;
                cv1Var.Gb(userFull != null ? userFull.theme : null);
                break;
            case 12:
                cv1Var.Q4 = null;
                cv1Var.M7();
                cv1Var.O7();
                break;
            case 13:
                cv1Var.resumeDelayedFragmentAnimation();
                xr1 xr1Var = cv1Var.va;
                hl.r(xr1Var);
                xr1Var.run();
                cv1Var.getNotificationCenter().o();
                break;
            case 14:
                if (cv1Var.getParentActivity() != null && cv1Var.fragmentView != null && (pr1Var = cv1Var.a0) != null && (sendButton = pr1Var.getSendButton()) != null && cv1Var.a0.getEditField() != null && cv1Var.a0.getEditField().getText().length() >= 5) {
                    boolean z = qia.a;
                    SharedPreferences.Editor edit = ef7.e1().edit();
                    qia.K = System.currentTimeMillis();
                    int i5 = qia.J + 1;
                    qia.J = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", qia.K);
                    edit.apply();
                    if (cv1Var.v2 == null) {
                        ni5 w4 = cv1Var.w4(280.0f, 3, -1, true);
                        cv1Var.v2 = w4;
                        w4.v0 = 0.0f;
                        w4.w0 = hl.M(56.0f) / 2.0f;
                        cv1Var.v2.u(xd6.M0(2131745567, null));
                    }
                    cv1Var.v2.y(sendButton, true);
                    cv1Var.w2 = true;
                    break;
                }
                break;
            case 15:
                cv1Var.N9 = false;
                cv1Var.C7(true);
                break;
            case 16:
                cv1Var.I7 = null;
                r rVar = cv1Var.q3;
                if (rVar != null) {
                    ct5 cameraContainer = rVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, (Property<ct5, Float>) View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, (Property<ct5, Float>) View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, (Property<ct5, Float>) property, 0.0f), ObjectAnimator.ofFloat(cv1Var.q3.getButtonsLayout(), (Property<View, Float>) property, 0.0f), ObjectAnimator.ofInt(cv1Var.q3.getPaint(), sn.b, 0), ObjectAnimator.ofFloat(cv1Var.q3.getMuteImageView(), (Property<View, Float>) property, 0.0f));
                    animatorSet.addListener(new bq1(cv1Var, objArr == true ? 1 : 0));
                    animatorSet.start();
                    break;
                }
                break;
            case 17:
                if (cv1Var.getParentActivity() != null && cv1Var.fragmentView != null && cv1Var.a0 != null && cv1Var.eb == null && cv1Var.getMessagesController().M1(cv1Var.a()) <= 0 && (sendButton2 = cv1Var.a0.getSendButton()) != null && cv1Var.a0.getEditField() != null && cv1Var.a0.getEditField().getText().length() != 0) {
                    boolean z2 = qia.a;
                    SharedPreferences.Editor edit2 = ef7.e1().edit();
                    qia.M = System.currentTimeMillis();
                    int i6 = qia.L + 1;
                    qia.L = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", qia.M);
                    edit2.apply();
                    if (cv1Var.x2 == null) {
                        ni5 w42 = cv1Var.w4(280.0f, 3, -1, true);
                        cv1Var.x2 = w42;
                        w42.v0 = 0.0f;
                        w42.u(xd6.M0(2131745569, null));
                    }
                    cv1Var.x2.y(sendButton2, true);
                    cv1Var.y2 = true;
                    break;
                }
                break;
            case 18:
                ArrayList arrayList4 = cv1Var.M6;
                cv1Var.Ac = System.currentTimeMillis();
                if (cv1Var.A0 != null && cv1Var.D0 != null) {
                    int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i8 = TLObject.FLAG_31;
                    for (int i9 = 0; i9 < cv1Var.A0.getChildCount(); i9++) {
                        View childAt2 = cv1Var.A0.getChildAt(i9);
                        if (childAt2 instanceof fc2) {
                            fc2 fc2Var2 = (fc2) childAt2;
                            if (fc2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < fc2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int e1 = ((a77) fc2Var2.getCurrentMessagesGroup().d.get(i10)).e1();
                                    i7 = Math.min(i7, e1);
                                    i8 = Math.max(i8, e1);
                                }
                            } else if (fc2Var2.getMessageObject() != null) {
                                int e12 = fc2Var2.getMessageObject().e1();
                                i7 = Math.min(i7, e12);
                                i8 = Math.max(i8, e12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            a77 a77Var = (a77) arrayList4.get(i11);
                            v67 v67Var = (v67) cv1Var.P6.f(a77Var.c1());
                            if (v67Var != null) {
                                ArrayList arrayList6 = v67Var.d;
                                if (!arrayList5.contains(Long.valueOf(v67Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        a77 a77Var2 = (a77) arrayList6.get(i12);
                                        if (a77Var2 != null) {
                                            int e13 = a77Var2.e1();
                                            cv1Var.getMessagesController().j4.g(a77Var2, e13 >= i7 + (-7) && e13 <= i8 + 7, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(v67Var.a));
                                }
                            } else {
                                int e14 = a77Var.e1();
                                cv1Var.getMessagesController().j4.g(a77Var, e14 >= i7 + (-7) && e14 <= i8 + 7, false);
                            }
                        }
                    }
                }
                if (cv1Var.Z4 > 0 && cv1Var.X4 != null) {
                    cv1Var.getMessagesController().j4.g((a77) cv1Var.X4.get(Integer.valueOf(cv1Var.Z4)), true, false);
                }
                cv1Var.Dd();
                break;
            case 19:
                cv1Var.A7();
                cv1Var.fd(0, true);
                break;
            case 20:
                cv1Var.x6(false, true, 0.0f);
                break;
            case 21:
                cv1Var.ga();
                break;
            case 22:
                pr1 pr1Var2 = cv1Var.a0;
                if (pr1Var2 != null) {
                    pr1Var2.R0(true);
                    break;
                }
                break;
            case 23:
                cv1Var.x6(false, true, 0.0f);
                break;
            case 24:
                cv1Var.v9();
                break;
            case 25:
                cv1Var.x6(false, true, 0.0f);
                break;
            case 26:
                hl.C2(cv1Var.a1);
                break;
            case 27:
                cv1Var.Pa = null;
                cv1Var.Oa = -1;
                View view = cv1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    break;
                }
                break;
            case 28:
                cv1Var.y9();
                break;
            default:
                cv1Var.y1.d(true);
                break;
        }
    }
}
