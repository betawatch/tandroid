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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gi(o8 o8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, ewb ewbVar) {
        this.a = (byte) 14;
        this.c = o8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = ewbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x0632  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Long l;
        Long l2;
        long j;
        boolean z;
        TLRPC.Chat M0;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        TLRPC.User X1;
        byte b = 1;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                e eVar = (e) this.b;
                bk bkVar = (bk) this.c;
                hwb hwbVar = (hwb) this.d;
                iwb iwbVar = (iwb) this.e;
                ce ceVar = (ce) this.f;
                if (eVar.getParentActivity() != null) {
                    if (bkVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        am.C3(bkVar);
                        break;
                    } else {
                        if (eVar instanceof zyb) {
                            jwb.o();
                            eVar.finishFragment();
                        }
                        if (hwbVar != null) {
                            iwbVar.u(hwbVar.a);
                            jwb.t1(false, false);
                            Utilities.g.b(new lf(bkVar, ceVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            ck.b0(bkVar, ceVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                me0 me0Var = (me0) this.d;
                iq5 iq5Var = (iq5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((o8) atomicReference.getAndSet(null)).dismiss();
                }
                if (me0Var.b >= 0) {
                    if (iq5Var.getFragmentStack() != null && me0Var.b < iq5Var.getFragmentStack().size()) {
                        e eVar3 = (e) iq5Var.getFragmentStack().get(me0Var.b);
                        if (eVar3 instanceof hw1) {
                            hw1 hw1Var = (hw1) eVar3;
                            l2 = Long.valueOf(hw1Var.a());
                            l = Long.valueOf(hw1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.g1);
                        }
                        if ((l2 == null && l2.longValue() != me0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = iq5Var.getFragmentStack().size() - 2; size > me0Var.b; size--) {
                                ((ActionBarLayout) iq5Var).Z(size);
                            }
                        } else if (iq5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(iq5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = me0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < iq5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) iq5Var).j(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (iq5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = me0Var.a;
                if (cls == hw1.class) {
                    Bundle bundle = new Bundle();
                    TLRPC.Chat chat = me0Var.c;
                    if (chat != null) {
                        bundle.putLong("chat_id", chat.id);
                    } else {
                        TLRPC.User user = me0Var.d;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", me0Var.g);
                    bundle.putInt("dialog_filter_id", me0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = me0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(zr4.h(eVar2, me0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new hw1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", me0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (me0Var.a == z7c.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", me0Var.c.id);
                    eVar2.presentFragment(new z7c(bundle3), true);
                }
                if (me0Var.a == am3.class) {
                    eVar2.presentFragment(new am3(null), true);
                    break;
                }
                break;
            case 2:
                q81 q81Var = (q81) this.b;
                z81 z81Var = (z81) this.c;
                r81 r81Var = (r81) this.d;
                ye9 ye9Var = (ye9) this.e;
                q81Var.f.c(z81Var, (b91) r81Var, ye9Var);
                o8 o8Var = q81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 3:
                new ma1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (ewb) this.e, (vy0) this.f).show();
                break;
            case 4:
                hw1 hw1Var2 = (hw1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                nr0 nr0Var = (nr0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(hw1Var2.getParentActivity(), null);
                Drawable mutate = hw1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                hxb.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, jwb.G8, hw1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                c8 c8Var = new c8(hw1Var2.getParentActivity(), true, true);
                c8Var.k(jh6.M0(2131743530, null), R.drawable.msg_translate, null);
                c8Var.setOnClickListener(new gi(hw1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                o8 o8Var2 = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new up1(o8Var2, (byte) 0)};
                o8Var2.e = true;
                o8Var2.c = (short) 220;
                o8Var2.setOutsideTouchable(true);
                o8Var2.setClippingEnabled(true);
                o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var2.setFocusable(true);
                o8Var2.showAsDropDown(nr0Var, (nr0Var.getWidth() / 2) - am.M(90.0f), am.M(-16.0f), 83);
                break;
            case 5:
                hw1 hw1Var3 = (hw1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                xbc.M0(hw1Var3.getParentActivity(), hw1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                l61 l61Var = (l61) this.b;
                boolean[] zArr = (boolean[]) this.c;
                xkc xkcVar = (xkc) this.d;
                String[] strArr = (String[]) this.e;
                vy0 vy0Var = (vy0) this.f;
                if (l61Var.e0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        xkcVar.a(strArr[0]);
                    }
                    vy0Var.dismiss();
                    break;
                }
                break;
            case 7:
                ry2 ry2Var = (ry2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                zwb zwbVar = (zwb) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                vy2 vy2Var = ry2Var.a;
                if (vy2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = vy2Var.T;
                        if (tL_messages_stickerSet == null) {
                            zwbVar.requestLayout();
                            linearLayout.requestLayout();
                            zwbVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            ty2 ty2Var = vy2Var.l;
                            if (ty2Var != null) {
                                ty2Var.s(tL_messages_stickerSet.set, TextUtils.join("", vy2Var.o));
                            }
                            vy2Var.d();
                            break;
                        }
                    } else {
                        if (vy2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                vy2Var.l.S(TextUtils.join("", vy2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean y = vy2Var.l.y();
                                ty2 ty2Var2 = vy2Var.l;
                                ArrayList arrayList3 = vy2Var.o;
                                if (y) {
                                    ty2Var2.l(TextUtils.join("", arrayList3));
                                } else {
                                    ty2Var2.v(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        vy2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                ri2 ri2Var = (ri2) this.b;
                ri2 ri2Var2 = (ri2) this.c;
                ri2 ri2Var3 = (ri2) this.d;
                zp0 zp0Var = (zp0) this.e;
                vy0 vy0Var2 = (vy0) this.f;
                zp0Var.a(Boolean.valueOf(ri2Var.b()), Boolean.valueOf(ri2Var2.b()), Boolean.valueOf(ri2Var3.b()));
                vy0Var2.dismiss();
                break;
            case 9:
                wm6 wm6Var = (wm6) this.b;
                ow8 ow8Var = (ow8) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                l61 l61Var2 = wm6Var.b;
                if (!l61Var2.R) {
                    l61Var2.setLoading(true);
                    fm3 fm3Var = new fm3(wm6Var, (byte) 24);
                    lf4.b("LoginBilling, querying done purchases...");
                    mj0.h().p("inapp", new qh(wm6Var, str5, tL_inputStorePaymentAuthCode, tL_payments_canPurchaseStore, new tb5(wm6Var, ow8Var, fm3Var, tL_inputStorePaymentAuthCode, (byte) 20)));
                    break;
                }
                break;
            case 10:
                vy0 vy0Var3 = (vy0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                xx7 xx7Var = (xx7) this.f;
                uz5 I = uz5.I(vy0Var3.c, vy0Var3.H0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (djc.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new jh7(xx7Var, intValue2, (byte) 7));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-am.M(8.0f), -am.M(8.0f));
                I.c0();
                break;
            case 11:
                zd8 zd8Var = (zd8) this.b;
                e83 e83Var = (e83) this.c;
                ukb ukbVar = (ukb) this.d;
                Context context = (Context) this.e;
                xd8 xd8Var = (xd8) this.f;
                yd8 yd8Var = zd8Var.o1;
                ((lkb) zd8Var.q1).g(true);
                zd8Var.S0 = null;
                boolean[] zArr2 = {false};
                if (zd8Var.c1) {
                    meb O1 = li7.s1(zd8Var.c2).O1();
                    j = 0;
                    if (O1.Q == 0) {
                        O1.R();
                    }
                    li7.s1(zd8Var.c2).O1().T();
                    jt3 jt3Var = li7.s1(zd8Var.c2).O1().w;
                    if (!jt3Var.c && !jt3Var.d) {
                        jt3Var.d = true;
                        ft3 ft3Var = new ft3(jt3Var, b);
                        zk7 a0 = zk7.a0(jt3Var.a);
                        a0.a.b(new pf7((Object) a0, z3, (Object) ft3Var, (byte) 17));
                    }
                } else {
                    j = 0;
                }
                if (!zd8Var.c1) {
                    meb O12 = li7.s1(zd8Var.c2).O1();
                    TL_stories.StoryItem storyItem = yd8Var.a;
                    int i3 = O12.a;
                    if (storyItem == null || storyItem.dialogId == djc.h(i3).e() || ((storyItem.dialogId <= j || (X1 = li7.s1(i3).X1(Long.valueOf(storyItem.dialogId))) == null || !X1.bot || !X1.bot_can_edit) && (storyItem.dialogId >= j || (M0 = li7.s1(i3).M0(Long.valueOf(-storyItem.dialogId))) == null || (!M0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = M0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        ud8 ud8Var = new ud8(zd8Var, zd8Var.getContext(), e83Var, e83Var, ukbVar, yd8Var.e, !zd8Var.c1 || ((zd8Var.d1 || zd8Var.u0()) && z), z, context, xd8Var, zArr2);
                        zd8Var.T0 = ud8Var;
                        ImageView imageView = zd8Var.T;
                        int M = am.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        ud8Var.a = true;
                        ((o8) ud8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                ud8 ud8Var2 = new ud8(zd8Var, zd8Var.getContext(), e83Var, e83Var, ukbVar, yd8Var.e, !zd8Var.c1 || ((zd8Var.d1 || zd8Var.u0()) && z), z, context, xd8Var, zArr2);
                zd8Var.T0 = ud8Var2;
                ImageView imageView2 = zd8Var.T;
                int M2 = am.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                ud8Var2.a = true;
                ((o8) ud8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                ud8 ud8Var3 = (ud8) this.b;
                e83 e83Var2 = (e83) this.c;
                Context context2 = (Context) this.d;
                ukb ukbVar2 = (ukb) this.e;
                xd8 xd8Var2 = (xd8) this.f;
                zd8 zd8Var2 = ud8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -zd8Var2.R0;
                    zd8Var2.R0 = i4;
                    am.D3(i4, view, null);
                    gwb.x(null, 2131744246, new m41(zd8Var2.C0, e83Var2), null);
                    break;
                } else {
                    Activity X = am.X(context2);
                    if (X != null) {
                        ud8Var3.c = true;
                        ud8 ud8Var4 = zd8Var2.T0;
                        if (ud8Var4 != null) {
                            ud8Var4.a();
                        }
                        u37 u37Var = new u37(ud8Var3, X, ukbVar2, xd8Var2, (byte) 18);
                        ukb ukbVar3 = ((lkb) zd8Var2.q1).d;
                        tkb tkbVar = ukbVar3.A0;
                        if (tkbVar != null) {
                            z3 = tkbVar.release(u37Var);
                            ukbVar3.A0 = null;
                        }
                        if (!z3) {
                            u37Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                ud8 ud8Var5 = (ud8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                ukb ukbVar4 = (ukb) this.e;
                xd8 xd8Var3 = (xd8) this.f;
                zd8 zd8Var3 = ud8Var5.x;
                File f = zd8Var3.o1.f();
                if (f == null || !f.exists()) {
                    zd8Var3.P0();
                    break;
                } else {
                    Activity X2 = am.X(context3);
                    if (X2 != null) {
                        ud8Var5.c = true;
                        ud8 ud8Var6 = zd8Var3.T0;
                        if (ud8Var6 != null) {
                            ud8Var6.a();
                        }
                        w78 w78Var = new w78((Object) ud8Var5, (Object) X2, (Object) storyItem2, (Object) ukbVar4, (Object) xd8Var3, (byte) 5);
                        ukb ukbVar5 = ((lkb) zd8Var3.q1).d;
                        tkb tkbVar2 = ukbVar5.A0;
                        if (tkbVar2 != null) {
                            z4 = tkbVar2.release(w78Var);
                            ukbVar5.A0 = null;
                        }
                        if (!z4) {
                            w78Var.run();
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
                ewb ewbVar = (ewb) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                o8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    fdb.a(tL_messages_stickerSet2, eVar4, ewbVar);
                    break;
                } else {
                    ((hw1) eVar4).oa();
                    vy2.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                it1 it1Var = (it1) this.b;
                String str6 = (String) this.c;
                hdc hdcVar = (hdc) this.d;
                String str7 = (String) this.e;
                o8 o8Var4 = (o8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    gh6 gh6Var = jh6.D0().B;
                    HashSet d0 = sl9.d0();
                    d0.add(lowerCase);
                    if (d0.size() == 1 && d0.contains(gh6Var.f)) {
                        sl9.g0(null, Boolean.FALSE);
                    } else {
                        sl9.g0(d0, Boolean.FALSE);
                    }
                    hdc.Q = null;
                }
                hdcVar.g();
                hdcVar.K(it1Var.b, true, false);
                m41.b0(it1Var.c).K(R.raw.msg_translate, xbc.z0(am.V2(it1Var.r[0] ? jh6.a0(null, null, 2131754349, str7) : jh6.a0(null, null, 2131754348, str7))), jh6.M0(2131745145, null), new hub(it1Var, (byte) 18)).j();
                o8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ gi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ gi(AtomicReference atomicReference, me0 me0Var, iq5 iq5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = me0Var;
        this.e = iq5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
