// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ uh(m8 m8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, stb stbVar) {
        this.a = (byte) 14;
        this.c = m8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = stbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:220:0x0647  */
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
                pj pjVar = (pj) this.c;
                vtb vtbVar = (vtb) this.d;
                wtb wtbVar = (wtb) this.e;
                pd pdVar = (pd) this.f;
                if (eVar.getParentActivity() != null) {
                    if (pjVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        ol.A3(pjVar);
                        break;
                    } else {
                        if (eVar instanceof nwb) {
                            xtb.o();
                            eVar.finishFragment();
                        }
                        if (vtbVar != null) {
                            wtbVar.u(vtbVar.a);
                            xtb.r1(false, false);
                            Utilities.g.c(new ye(pjVar, pdVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            qj.b0(pjVar, pdVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                be0 be0Var = (be0) this.d;
                ro5 ro5Var = (ro5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((m8) atomicReference.getAndSet(null)).dismiss();
                }
                if (be0Var.b >= 0) {
                    if (ro5Var.getFragmentStack() != null && be0Var.b < ro5Var.getFragmentStack().size()) {
                        e eVar3 = (e) ro5Var.getFragmentStack().get(be0Var.b);
                        if (eVar3 instanceof bw1) {
                            bw1 bw1Var = (bw1) eVar3;
                            l2 = Long.valueOf(bw1Var.a());
                            l = Long.valueOf(bw1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.g1);
                        }
                        if ((l2 == null && l2.longValue() != be0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = ro5Var.getFragmentStack().size() - 2; size > be0Var.b; size--) {
                                ((ActionBarLayout) ro5Var).a0(size);
                            }
                        } else if (ro5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(ro5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = be0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < ro5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) ro5Var).j(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (ro5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = be0Var.a;
                if (cls == bw1.class) {
                    Bundle bundle = new Bundle();
                    TLRPC.Chat chat = be0Var.c;
                    if (chat != null) {
                        bundle.putLong("chat_id", chat.id);
                    } else {
                        TLRPC.User user = be0Var.d;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", be0Var.g);
                    bundle.putInt("dialog_filter_id", be0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = be0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(kr4.h(eVar2, be0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new bw1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", be0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (be0Var.a == r5c.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", be0Var.c.id);
                    eVar2.presentFragment(new r5c(bundle3), true);
                }
                if (be0Var.a == rl3.class) {
                    eVar2.presentFragment(new rl3(null), true);
                    break;
                }
                break;
            case 2:
                f81 f81Var = (f81) this.b;
                n81 n81Var = (n81) this.c;
                g81 g81Var = (g81) this.d;
                mc9 mc9Var = (mc9) this.e;
                f81Var.f.c(n81Var, (p81) g81Var, mc9Var);
                m8 m8Var = f81Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    break;
                }
                break;
            case 3:
                new ba1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (stb) this.e, (ky0) this.f).show();
                break;
            case 4:
                bw1 bw1Var2 = (bw1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                br0 br0Var = (br0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(bw1Var2.getParentActivity(), null);
                Drawable mutate = bw1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                vub.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, xtb.G8, bw1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                a8 a8Var = new a8(bw1Var2.getParentActivity(), true, true);
                a8Var.j(pf6.M0(2131743597, null), R.drawable.msg_translate, null);
                a8Var.setOnClickListener(new uh(bw1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                m8 m8Var2 = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new kp1(m8Var2, (byte) 0)};
                m8Var2.e = true;
                m8Var2.c = (short) 220;
                m8Var2.setOutsideTouchable(true);
                m8Var2.setClippingEnabled(true);
                m8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                m8Var2.setFocusable(true);
                m8Var2.showAsDropDown(br0Var, (br0Var.getWidth() / 2) - ol.M(90.0f), ol.M(-16.0f), 83);
                break;
            case 5:
                bw1 bw1Var3 = (bw1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                p9c.L0(bw1Var3.getParentActivity(), bw1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                a61 a61Var = (a61) this.b;
                boolean[] zArr = (boolean[]) this.c;
                qic qicVar = (qic) this.d;
                String[] strArr = (String[]) this.e;
                ky0 ky0Var = (ky0) this.f;
                if (a61Var.e0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        qicVar.a(strArr[0]);
                    }
                    ky0Var.dismiss();
                    break;
                }
                break;
            case 7:
                ky2 ky2Var = (ky2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                nub nubVar = (nub) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                oy2 oy2Var = ky2Var.a;
                if (oy2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = oy2Var.T;
                        if (tL_messages_stickerSet == null) {
                            nubVar.requestLayout();
                            linearLayout.requestLayout();
                            nubVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            my2 my2Var = oy2Var.l;
                            if (my2Var != null) {
                                my2Var.s(tL_messages_stickerSet.set, TextUtils.join("", oy2Var.o));
                            }
                            oy2Var.d();
                            break;
                        }
                    } else {
                        if (oy2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                oy2Var.l.S(TextUtils.join("", oy2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean y = oy2Var.l.y();
                                my2 my2Var2 = oy2Var.l;
                                ArrayList arrayList3 = oy2Var.o;
                                if (y) {
                                    my2Var2.l(TextUtils.join("", arrayList3));
                                } else {
                                    my2Var2.v(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        oy2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                ii2 ii2Var = (ii2) this.b;
                ii2 ii2Var2 = (ii2) this.c;
                ii2 ii2Var3 = (ii2) this.d;
                np0 np0Var = (np0) this.e;
                ky0 ky0Var2 = (ky0) this.f;
                np0Var.a(Boolean.valueOf(ii2Var.b()), Boolean.valueOf(ii2Var2.b()), Boolean.valueOf(ii2Var3.b()));
                ky0Var2.dismiss();
                break;
            case 9:
                al6 al6Var = (al6) this.b;
                gu8 gu8Var = (gu8) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                a61 a61Var2 = al6Var.b;
                if (!a61Var2.R) {
                    a61Var2.setLoading(true);
                    wl3 wl3Var = new wl3(al6Var, (byte) 24);
                    ve4.b("LoginBilling, querying done purchases...");
                    aj0.h().p("inapp", new eh(al6Var, str5, tL_inputStorePaymentAuthCode, tL_payments_canPurchaseStore, new z95(al6Var, gu8Var, wl3Var, tL_inputStorePaymentAuthCode, (byte) 20)));
                    break;
                }
                break;
            case 10:
                ky0 ky0Var3 = (ky0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                pv7 pv7Var = (pv7) this.f;
                cy5 I = cy5.I(ky0Var3.c, ky0Var3.H0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (ygc.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new ni7((Object) pv7Var, intValue2, (byte) 4));
                    }
                }
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-ol.M(8.0f), -ol.M(8.0f));
                I.c0();
                break;
            case 11:
                ob8 ob8Var = (ob8) this.b;
                w73 w73Var = (w73) this.c;
                hib hibVar = (hib) this.d;
                Context context = (Context) this.e;
                mb8 mb8Var = (mb8) this.f;
                nb8 nb8Var = ob8Var.I1;
                ((yhb) ob8Var.K1).g(true);
                ob8Var.m1 = null;
                boolean[] zArr2 = {false};
                if (ob8Var.w1) {
                    xbb O1 = zg7.s1(ob8Var.w2).O1();
                    j = 0;
                    if (O1.Q == 0) {
                        O1.R();
                    }
                    zg7.s1(ob8Var.w2).O1().T();
                    bt3 bt3Var = zg7.s1(ob8Var.w2).O1().w;
                    if (!bt3Var.c && !bt3Var.d) {
                        bt3Var.d = true;
                        xs3 xs3Var = new xs3(bt3Var, b);
                        pj7 a0 = pj7.a0(bt3Var.a);
                        a0.a.c(new de7((Object) a0, z3, (Object) xs3Var, (byte) 17));
                    }
                } else {
                    j = 0;
                }
                if (!ob8Var.w1) {
                    xbb O12 = zg7.s1(ob8Var.w2).O1();
                    TL_stories.StoryItem storyItem = nb8Var.a;
                    int i3 = O12.a;
                    if (storyItem == null || storyItem.dialogId == ygc.h(i3).e() || ((storyItem.dialogId <= j || (X1 = zg7.s1(i3).X1(Long.valueOf(storyItem.dialogId))) == null || !X1.bot || !X1.bot_can_edit) && (storyItem.dialogId >= j || (M0 = zg7.s1(i3).M0(Long.valueOf(-storyItem.dialogId))) == null || (!M0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = M0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        ib8 ib8Var = new ib8(ob8Var, ob8Var.getContext(), w73Var, w73Var, hibVar, nb8Var.e, !ob8Var.w1 || ((ob8Var.x1 || ob8Var.C0()) && z), z, context, mb8Var, zArr2);
                        ob8Var.n1 = ib8Var;
                        ImageView imageView = ob8Var.q0;
                        int M = ol.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        ib8Var.a = true;
                        ((m8) ib8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                ib8 ib8Var2 = new ib8(ob8Var, ob8Var.getContext(), w73Var, w73Var, hibVar, nb8Var.e, !ob8Var.w1 || ((ob8Var.x1 || ob8Var.C0()) && z), z, context, mb8Var, zArr2);
                ob8Var.n1 = ib8Var2;
                ImageView imageView2 = ob8Var.q0;
                int M2 = ol.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                ib8Var2.a = true;
                ((m8) ib8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                ib8 ib8Var3 = (ib8) this.b;
                w73 w73Var2 = (w73) this.c;
                Context context2 = (Context) this.d;
                hib hibVar2 = (hib) this.e;
                mb8 mb8Var2 = (mb8) this.f;
                ob8 ob8Var2 = ib8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -ob8Var2.l1;
                    ob8Var2.l1 = i4;
                    ol.B3(i4, view, null);
                    utb.x(null, 2131744313, new b41(ob8Var2.W0, w73Var2), null);
                    break;
                } else {
                    Activity X = ol.X(context2);
                    if (X != null) {
                        ib8Var3.c = true;
                        ib8 ib8Var4 = ob8Var2.n1;
                        if (ib8Var4 != null) {
                            ib8Var4.a();
                        }
                        l27 l27Var = new l27(ib8Var3, X, hibVar2, mb8Var2, (byte) 18);
                        hib hibVar3 = ((yhb) ob8Var2.K1).d;
                        gib gibVar = hibVar3.A0;
                        if (gibVar != null) {
                            z3 = gibVar.release(l27Var);
                            hibVar3.A0 = null;
                        }
                        if (!z3) {
                            l27Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                ib8 ib8Var5 = (ib8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                hib hibVar4 = (hib) this.e;
                mb8 mb8Var3 = (mb8) this.f;
                ob8 ob8Var3 = ib8Var5.x;
                File f = ob8Var3.I1.f();
                if (f == null || !f.exists()) {
                    ob8Var3.X0();
                    break;
                } else {
                    Activity X2 = ol.X(context3);
                    if (X2 != null) {
                        ib8Var5.c = true;
                        ib8 ib8Var6 = ob8Var3.n1;
                        if (ib8Var6 != null) {
                            ib8Var6.a();
                        }
                        zt7 zt7Var = new zt7(ib8Var5, X2, storyItem2, hibVar4, mb8Var3, (byte) 6);
                        hib hibVar5 = ((yhb) ob8Var3.K1).d;
                        gib gibVar2 = hibVar5.A0;
                        if (gibVar2 != null) {
                            z4 = gibVar2.release(zt7Var);
                            hibVar5.A0 = null;
                        }
                        if (!z4) {
                            zt7Var.run();
                            break;
                        }
                    }
                }
                break;
            case 14:
                m8 m8Var3 = (m8) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.e;
                e eVar4 = (e) this.b;
                stb stbVar = (stb) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                m8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    sab.a(tL_messages_stickerSet2, eVar4, stbVar);
                    break;
                } else {
                    ((bw1) eVar4).na();
                    oy2.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                at1 at1Var = (at1) this.b;
                String str6 = (String) this.c;
                zac zacVar = (zac) this.d;
                String str7 = (String) this.e;
                m8 m8Var4 = (m8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    mf6 mf6Var = pf6.D0().B;
                    HashSet c0 = pj9.c0();
                    c0.add(lowerCase);
                    if (c0.size() == 1 && c0.contains(mf6Var.f)) {
                        pj9.f0(null, Boolean.FALSE);
                    } else {
                        pj9.f0(c0, Boolean.FALSE);
                    }
                    zac.P = null;
                }
                zacVar.f();
                zacVar.J(at1Var.b, true, false);
                SpannableStringBuilder T2 = ol.T2(at1Var.r[0] ? pf6.a0(null, null, 2131754349, str7) : pf6.a0(null, null, 2131754348, str7));
                String[] strArr2 = p9c.N1;
                if (T2.length() <= 0) {
                    T2 = null;
                } else {
                    T2.replace(0, 1, (CharSequence) T2.toString().substring(0, 1).toUpperCase());
                }
                b41.b0(at1Var.c).K(R.raw.msg_translate, T2, pf6.M0(2131745210, null), new dyb(at1Var, (byte) 8)).j();
                m8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ uh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ uh(AtomicReference atomicReference, be0 be0Var, ro5 ro5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = be0Var;
        this.e = ro5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
