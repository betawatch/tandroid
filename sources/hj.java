// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hj(o8 o8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, krd krdVar) {
        this.a = (byte) 14;
        this.c = o8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = krdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x0631  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Long l;
        Long l2;
        long j;
        boolean z;
        TLRPC.Chat O0;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        TLRPC.User b2;
        boolean z3 = false;
        boolean z4 = false;
        byte b = 1;
        switch (this.a) {
            case 0:
                e eVar = (e) this.b;
                cl clVar = (cl) this.c;
                mrd mrdVar = (mrd) this.d;
                nrd nrdVar = (nrd) this.e;
                df dfVar = (df) this.f;
                if (eVar.getParentActivity() != null) {
                    if (clVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        an.E3(clVar);
                        break;
                    } else {
                        if (eVar instanceof jud) {
                            ord.o();
                            eVar.finishFragment();
                        }
                        if (mrdVar != null) {
                            nrdVar.u(mrdVar.a);
                            ord.s1(false, false);
                            Utilities.g.b(new mg(clVar, dfVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            dl.b0(clVar, dfVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                wf0 wf0Var = (wf0) this.d;
                yw5 yw5Var = (yw5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((o8) atomicReference.getAndSet(null)).dismiss();
                }
                if (wf0Var.b >= 0) {
                    if (yw5Var.getFragmentStack() != null && wf0Var.b < yw5Var.getFragmentStack().size()) {
                        e eVar3 = (e) yw5Var.getFragmentStack().get(wf0Var.b);
                        if (eVar3 instanceof rx1) {
                            rx1 rx1Var = (rx1) eVar3;
                            l2 = Long.valueOf(rx1Var.a());
                            l = Long.valueOf(rx1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.j1);
                        }
                        if ((l2 == null && l2.longValue() != wf0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = yw5Var.getFragmentStack().size() - 2; size > wf0Var.b; size--) {
                                ((ActionBarLayout) yw5Var).a0(size);
                            }
                        } else if (yw5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(yw5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = wf0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < yw5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) yw5Var).k(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (yw5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = wf0Var.a;
                if (cls == rx1.class) {
                    Bundle bundle = new Bundle();
                    TLRPC.Chat chat = wf0Var.c;
                    if (chat != null) {
                        bundle.putLong("chat_id", chat.id);
                    } else {
                        TLRPC.User user = wf0Var.d;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", wf0Var.g);
                    bundle.putInt("dialog_filter_id", wf0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = wf0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(jx4.g(eVar2, wf0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new rx1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", wf0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (wf0Var.a == u3e.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", wf0Var.c.id);
                    eVar2.presentFragment(new u3e(bundle3), true);
                }
                if (wf0Var.a == zp3.class) {
                    eVar2.presentFragment(new zp3(null), true);
                    break;
                }
                break;
            case 2:
                fa1 fa1Var = (fa1) this.b;
                na1 na1Var = (na1) this.c;
                ga1 ga1Var = (ga1) this.d;
                oo9 oo9Var = (oo9) this.e;
                fa1Var.f.c(na1Var, (pa1) ga1Var, oo9Var);
                o8 o8Var = fa1Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 3:
                new zb1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (krd) this.e, (d01) this.f).show();
                break;
            case 4:
                rx1 rx1Var2 = (rx1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                ys0 ys0Var = (ys0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(rx1Var2.getParentActivity(), null);
                Drawable mutate = rx1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                qsd.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, ord.A8, rx1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                c8 c8Var = new c8(rx1Var2.getParentActivity(), true, true);
                c8Var.k(qo6.M0(2131743405, null), R.drawable.msg_translate, null);
                c8Var.setOnClickListener(new hj(rx1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                o8 o8Var2 = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new gr1(o8Var2, (byte) 0)};
                o8Var2.e = true;
                o8Var2.c = (short) 220;
                o8Var2.setOutsideTouchable(true);
                o8Var2.setClippingEnabled(true);
                o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var2.setFocusable(true);
                o8Var2.showAsDropDown(ys0Var, (ys0Var.getWidth() / 2) - an.M(90.0f), an.M(-16.0f), 83);
                break;
            case 5:
                rx1 rx1Var3 = (rx1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                a8e.N0(rx1Var3.getParentActivity(), rx1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                z71 z71Var = (z71) this.b;
                boolean[] zArr = (boolean[]) this.c;
                qhe qheVar = (qhe) this.d;
                String[] strArr = (String[]) this.e;
                d01 d01Var = (d01) this.f;
                if (z71Var.h0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        qheVar.a(strArr[0]);
                    }
                    d01Var.dismiss();
                    break;
                }
                break;
            case 7:
                d13 d13Var = (d13) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                esd esdVar = (esd) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                h13 h13Var = d13Var.a;
                if (h13Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = h13Var.T;
                        if (tL_messages_stickerSet == null) {
                            esdVar.requestLayout();
                            linearLayout.requestLayout();
                            esdVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            f13 f13Var = h13Var.l;
                            if (f13Var != null) {
                                f13Var.y(tL_messages_stickerSet.set, TextUtils.join("", h13Var.o));
                            }
                            h13Var.d();
                            break;
                        }
                    } else {
                        if (h13Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                h13Var.l.W(TextUtils.join("", h13Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean E = h13Var.l.E();
                                f13 f13Var2 = h13Var.l;
                                ArrayList arrayList3 = h13Var.o;
                                if (E) {
                                    f13Var2.p(TextUtils.join("", arrayList3));
                                } else {
                                    f13Var2.B(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        h13Var.d();
                        break;
                    }
                }
                break;
            case 8:
                al2 al2Var = (al2) this.b;
                al2 al2Var2 = (al2) this.c;
                al2 al2Var3 = (al2) this.d;
                kr0 kr0Var = (kr0) this.e;
                d01 d01Var2 = (d01) this.f;
                kr0Var.a(Boolean.valueOf(al2Var.b()), Boolean.valueOf(al2Var2.b()), Boolean.valueOf(al2Var3.b()));
                d01Var2.dismiss();
                break;
            case 9:
                hu6 hu6Var = (hu6) this.b;
                w59 w59Var = (w59) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                tcd tcdVar = (tcd) this.f;
                z71 z71Var2 = hu6Var.b;
                if (!z71Var2.U) {
                    z71Var2.setLoading(true);
                    eq3 eq3Var = new eq3(hu6Var, (byte) 26);
                    mk4.b("LoginBilling, querying done purchases...");
                    vk0.h().p("inapp", new ri(hu6Var, str5, tL_inputStorePaymentAuthCode, tcdVar, new oi5((Object) hu6Var, (Object) w59Var, (Object) eq3Var, (Object) tL_inputStorePaymentAuthCode, (byte) 19)));
                    break;
                }
                break;
            case 10:
                d01 d01Var3 = (d01) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                l68 l68Var = (l68) this.f;
                y66 I = y66.I(d01Var3.c, d01Var3.K0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (mfe.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new xr7(l68Var, intValue2, (byte) 6));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-an.M(8.0f), -an.M(8.0f));
                I.c0();
                break;
            case 11:
                fn8 fn8Var = (fn8) this.b;
                ua3 ua3Var = (ua3) this.c;
                ewb ewbVar = (ewb) this.d;
                Context context = (Context) this.e;
                dn8 dn8Var = (dn8) this.f;
                en8 en8Var = fn8Var.s1;
                ((vvb) fn8Var.u1).g(true);
                fn8Var.W0 = null;
                boolean[] zArr2 = {false};
                if (fn8Var.g1) {
                    npb S1 = kq7.w1(fn8Var.g2).S1();
                    j = 0;
                    if (S1.Q == 0) {
                        S1.R();
                    }
                    kq7.w1(fn8Var.g2).S1().T();
                    rx3 rx3Var = kq7.w1(fn8Var.g2).S1().w;
                    if (!rx3Var.c && !rx3Var.d) {
                        rx3Var.d = true;
                        nx3 nx3Var = new nx3(rx3Var, b);
                        at7 b0 = at7.b0(rx3Var.a);
                        b0.a.b(new pn7((Object) b0, z3, (Object) nx3Var, (byte) 18));
                    }
                } else {
                    j = 0;
                }
                if (!fn8Var.g1) {
                    npb S12 = kq7.w1(fn8Var.g2).S1();
                    TL_stories.StoryItem storyItem = en8Var.a;
                    int i3 = S12.a;
                    if (storyItem == null || storyItem.dialogId == mfe.h(i3).e() || ((storyItem.dialogId <= j || (b2 = kq7.w1(i3).b2(Long.valueOf(storyItem.dialogId))) == null || !b2.bot || !b2.bot_can_edit) && (storyItem.dialogId >= j || (O0 = kq7.w1(i3).O0(Long.valueOf(-storyItem.dialogId))) == null || (!O0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = O0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        an8 an8Var = new an8(fn8Var, fn8Var.getContext(), ua3Var, ua3Var, ewbVar, en8Var.e, !fn8Var.g1 || ((fn8Var.h1 || fn8Var.u0()) && z), z, context, dn8Var, zArr2);
                        fn8Var.X0 = an8Var;
                        ImageView imageView = fn8Var.a0;
                        int M = an.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        an8Var.a = true;
                        ((o8) an8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                an8 an8Var2 = new an8(fn8Var, fn8Var.getContext(), ua3Var, ua3Var, ewbVar, en8Var.e, !fn8Var.g1 || ((fn8Var.h1 || fn8Var.u0()) && z), z, context, dn8Var, zArr2);
                fn8Var.X0 = an8Var2;
                ImageView imageView2 = fn8Var.a0;
                int M2 = an.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                an8Var2.a = true;
                ((o8) an8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                an8 an8Var3 = (an8) this.b;
                ua3 ua3Var2 = (ua3) this.c;
                Context context2 = (Context) this.d;
                ewb ewbVar2 = (ewb) this.e;
                dn8 dn8Var2 = (dn8) this.f;
                fn8 fn8Var2 = an8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -fn8Var2.V0;
                    fn8Var2.V0 = i4;
                    an.F3(i4, view, null);
                    ayb.v(null, 2131744123, new x51(fn8Var2.G0, ua3Var2), null);
                    break;
                } else {
                    Activity X = an.X(context2);
                    if (X != null) {
                        an8Var3.c = true;
                        an8 an8Var4 = fn8Var2.X0;
                        if (an8Var4 != null) {
                            an8Var4.a();
                        }
                        qb7 qb7Var = new qb7(an8Var3, X, ewbVar2, dn8Var2, (byte) 18);
                        ewb ewbVar3 = ((vvb) fn8Var2.u1).d;
                        dwb dwbVar = ewbVar3.D0;
                        if (dwbVar != null) {
                            z3 = dwbVar.release(qb7Var);
                            ewbVar3.D0 = null;
                        }
                        if (!z3) {
                            qb7Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                an8 an8Var5 = (an8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                ewb ewbVar4 = (ewb) this.e;
                dn8 dn8Var3 = (dn8) this.f;
                fn8 fn8Var3 = an8Var5.x;
                File f = fn8Var3.s1.f();
                if (f == null || !f.exists()) {
                    fn8Var3.P0();
                    break;
                } else {
                    Activity X2 = an.X(context3);
                    if (X2 != null) {
                        an8Var5.c = true;
                        an8 an8Var6 = fn8Var3.X0;
                        if (an8Var6 != null) {
                            an8Var6.a();
                        }
                        qs7 qs7Var = new qs7(an8Var5, X2, storyItem2, ewbVar4, dn8Var3, (byte) 8);
                        ewb ewbVar5 = ((vvb) fn8Var3.u1).d;
                        dwb dwbVar2 = ewbVar5.D0;
                        if (dwbVar2 != null) {
                            z4 = dwbVar2.release(qs7Var);
                            ewbVar5.D0 = null;
                        }
                        if (!z4) {
                            qs7Var.run();
                            break;
                        }
                    }
                }
                break;
            case 14:
                o8 o8Var3 = (o8) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.e;
                e eVar4 = (e) this.b;
                krd krdVar = (krd) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                o8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    gob.a(tL_messages_stickerSet2, eVar4, krdVar);
                    break;
                } else {
                    ((rx1) eVar4).ya();
                    h13.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                qu1 qu1Var = (qu1) this.b;
                String str6 = (String) this.c;
                l9e l9eVar = (l9e) this.d;
                String str7 = (String) this.e;
                o8 o8Var4 = (o8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    no6 no6Var = qo6.D0().B;
                    HashSet k0 = mv9.k0();
                    k0.add(lowerCase);
                    if (k0.size() == 1 && k0.contains(no6Var.f)) {
                        mv9.n0(null, Boolean.FALSE);
                    } else {
                        mv9.n0(k0, Boolean.FALSE);
                    }
                    l9e.U = null;
                }
                l9eVar.g();
                l9eVar.L(qu1Var.b, true, false);
                x51.b0(qu1Var.c).K(R.raw.msg_translate, a8e.A0(an.X2(qu1Var.r[0] ? qo6.a0(null, null, 2131754349, str7) : qo6.a0(null, null, 2131754348, str7))), qo6.M0(2131745051, null), new g8e(qu1Var, (byte) 1)).j();
                o8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ hj(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ hj(AtomicReference atomicReference, wf0 wf0Var, yw5 yw5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = wf0Var;
        this.e = yw5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
