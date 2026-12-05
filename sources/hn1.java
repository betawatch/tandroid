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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ hn1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ns1 ns1Var;
        View sendButton;
        View sendButton2;
        byte b = this.a;
        Object[] objArr = 0;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.a0.n1();
                break;
            case 1:
                ArrayList arrayList = bw1Var.M6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((e97) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                bw1Var.D6 = 0;
                bw1Var.getMessagesController().w3(bw1Var.l6, bw1Var.c());
                bw1Var.E6 = true;
                bw1Var.mc(false);
                n8 n8Var = bw1Var.i9;
                if (n8Var != null) {
                    n8Var.dismiss();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList2 = bw1Var.M6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((e97) arrayList2.get(i2)).i5();
                }
                bw1Var.A1 = 0;
                bw1Var.kd(true);
                bw1Var.getMessagesController().B3(bw1Var.l6, bw1Var.c());
                n8 n8Var2 = bw1Var.i9;
                if (n8Var2 != null) {
                    n8Var2.dismiss();
                    break;
                }
                break;
            case 3:
                ArrayList arrayList3 = bw1Var.M6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((e97) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                bw1Var.B1 = 0;
                bw1Var.jd(true);
                bw1Var.getMessagesController().A3(bw1Var.l6, bw1Var.c());
                n8 n8Var3 = bw1Var.i9;
                if (n8Var3 != null) {
                    n8Var3.dismiss();
                    break;
                }
                break;
            case 4:
                bw1Var.e5();
                break;
            case 5:
                qs1 qs1Var = bw1Var.K8;
                if (qs1Var != null && qs1Var.getParent() != null) {
                    bw1Var.A0.l1();
                    bw1Var.M8.setDrawingReady(false);
                    bw1Var.K8.setTag(null);
                    bw1Var.m1.removeView(bw1Var.K8);
                    break;
                }
                break;
            case 6:
                bw1Var.P4(false, false, false);
                break;
            case 7:
                bw1Var.P4(false, true, false);
                break;
            case 8:
                bw1Var.P4(true, false, false);
                break;
            case 9:
                bw1Var.resumeDelayedFragmentAnimation();
                vs1 vs1Var = bw1Var.va;
                pl.r(vs1Var);
                vs1Var.run();
                bw1Var.getNotificationCenter().o();
                break;
            case 10:
                int childCount = bw1Var.A0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = bw1Var.A0.getChildAt(i4);
                    if (childAt instanceof ld2) {
                        ld2 ld2Var = (ld2) childAt;
                        if (ld2Var.getMessageObject().D == 4) {
                            ld2Var.J1();
                        }
                    }
                }
                break;
            case 11:
                TLRPC.UserFull userFull = bw1Var.t8;
                bw1Var.Ib(userFull != null ? userFull.theme : null);
                break;
            case 12:
                if (bw1Var.getParentActivity() != null && bw1Var.fragmentView != null && (ns1Var = bw1Var.a0) != null && (sendButton = ns1Var.getSendButton()) != null && bw1Var.a0.getEditField() != null && bw1Var.a0.getEditField().getText().length() >= 5) {
                    boolean z = tla.a;
                    SharedPreferences.Editor edit = kh7.e1().edit();
                    tla.J = System.currentTimeMillis();
                    int i5 = tla.I + 1;
                    tla.I = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", tla.J);
                    edit.apply();
                    if (bw1Var.v2 == null) {
                        ok5 x4 = bw1Var.x4(280.0f, 3, -1, true);
                        bw1Var.v2 = x4;
                        x4.v0 = 0.0f;
                        x4.w0 = pl.M(56.0f) / 2.0f;
                        bw1Var.v2.u(ag6.M0(2131745519, null));
                    }
                    bw1Var.v2.y(sendButton, true);
                    bw1Var.w2 = true;
                    break;
                }
                break;
            case 13:
                bw1Var.Q4 = null;
                bw1Var.N7();
                bw1Var.P7();
                break;
            case 14:
                bw1Var.N9 = false;
                bw1Var.D7(true);
                break;
            case 15:
                if (bw1Var.getParentActivity() != null && bw1Var.fragmentView != null && bw1Var.a0 != null && bw1Var.eb == null && bw1Var.getMessagesController().M1(bw1Var.a()) <= 0 && (sendButton2 = bw1Var.a0.getSendButton()) != null && bw1Var.a0.getEditField() != null && bw1Var.a0.getEditField().getText().length() != 0) {
                    boolean z2 = tla.a;
                    SharedPreferences.Editor edit2 = kh7.e1().edit();
                    tla.L = System.currentTimeMillis();
                    int i6 = tla.K + 1;
                    tla.K = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", tla.L);
                    edit2.apply();
                    if (bw1Var.x2 == null) {
                        ok5 x42 = bw1Var.x4(280.0f, 3, -1, true);
                        bw1Var.x2 = x42;
                        x42.v0 = 0.0f;
                        x42.u(ag6.M0(2131745521, null));
                    }
                    bw1Var.x2.y(sendButton2, true);
                    bw1Var.y2 = true;
                    break;
                }
                break;
            case 16:
                bw1Var.I7 = null;
                r rVar = bw1Var.q3;
                if (rVar != null) {
                    dv5 cameraContainer = rVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, (Property<dv5, Float>) View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, (Property<dv5, Float>) View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, (Property<dv5, Float>) property, 0.0f), ObjectAnimator.ofFloat(bw1Var.q3.getButtonsLayout(), (Property<View, Float>) property, 0.0f), ObjectAnimator.ofInt(bw1Var.q3.getPaint(), go.b, 0), ObjectAnimator.ofFloat(bw1Var.q3.getMuteImageView(), (Property<View, Float>) property, 0.0f));
                    animatorSet.addListener(new ar1(bw1Var, objArr == true ? 1 : 0));
                    animatorSet.start();
                    break;
                }
                break;
            case 17:
                if (bw1Var.vb) {
                    bw1Var.vb = false;
                    if (bw1Var.E0 != null && !bw1Var.isFinishing()) {
                        bw1Var.Pc(true);
                        break;
                    }
                }
                break;
            case 18:
                ArrayList arrayList4 = bw1Var.M6;
                bw1Var.Fc = System.currentTimeMillis();
                if (bw1Var.A0 != null && bw1Var.D0 != null) {
                    int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i8 = TLObject.FLAG_31;
                    for (int i9 = 0; i9 < bw1Var.A0.getChildCount(); i9++) {
                        View childAt2 = bw1Var.A0.getChildAt(i9);
                        if (childAt2 instanceof ld2) {
                            ld2 ld2Var2 = (ld2) childAt2;
                            if (ld2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < ld2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int f1 = ((e97) ld2Var2.getCurrentMessagesGroup().d.get(i10)).f1();
                                    i7 = Math.min(i7, f1);
                                    i8 = Math.max(i8, f1);
                                }
                            } else if (ld2Var2.getMessageObject() != null) {
                                int f12 = ld2Var2.getMessageObject().f1();
                                i7 = Math.min(i7, f12);
                                i8 = Math.max(i8, f12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            e97 e97Var = (e97) arrayList4.get(i11);
                            z87 z87Var = (z87) bw1Var.P6.f(e97Var.d1());
                            if (z87Var != null) {
                                ArrayList arrayList6 = z87Var.d;
                                if (!arrayList5.contains(Long.valueOf(z87Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        e97 e97Var2 = (e97) arrayList6.get(i12);
                                        if (e97Var2 != null) {
                                            int f13 = e97Var2.f1();
                                            bw1Var.getMessagesController().l4.h(e97Var2, f13 >= i7 + (-7) && f13 <= i8 + 7, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(z87Var.a));
                                }
                            } else {
                                int f14 = e97Var.f1();
                                bw1Var.getMessagesController().l4.h(e97Var, f14 >= i7 + (-7) && f14 <= i8 + 7, false);
                            }
                        }
                    }
                }
                if (bw1Var.Z4 > 0 && bw1Var.X4 != null) {
                    bw1Var.getMessagesController().l4.h((e97) bw1Var.X4.get(Integer.valueOf(bw1Var.Z4)), true, false);
                }
                bw1Var.Fd();
                break;
            case 19:
                pl.D2(bw1Var.Y0);
                break;
            case 20:
                bw1Var.B7();
                bw1Var.hd(0, true);
                break;
            case 21:
                bw1Var.y6(false, true, 0.0f);
                break;
            case 22:
                bw1Var.ha();
                break;
            case 23:
                ns1 ns1Var2 = bw1Var.a0;
                if (ns1Var2 != null) {
                    ns1Var2.Q0(true);
                    break;
                }
                break;
            case 24:
                bw1Var.y6(false, true, 0.0f);
                break;
            case 25:
                bw1Var.w9();
                break;
            case 26:
                bw1Var.y6(false, true, 0.0f);
                break;
            case 27:
                bw1Var.finishFragment();
                break;
            case 28:
                pl.D2(bw1Var.a1);
                break;
            default:
                bw1Var.Pa = null;
                bw1Var.Oa = -1;
                View view = bw1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    break;
                }
                break;
        }
    }
}
