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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mh(m8 m8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, atb atbVar) {
        this.a = (byte) 14;
        this.c = m8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = atbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x0646  */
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
                hj hjVar = (hj) this.c;
                ctb ctbVar = (ctb) this.d;
                dtb dtbVar = (dtb) this.e;
                hd hdVar = (hd) this.f;
                if (eVar.getParentActivity() != null) {
                    if (hjVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        gl.A3(hjVar);
                        break;
                    } else {
                        if (eVar instanceof uvb) {
                            etb.o();
                            eVar.finishFragment();
                        }
                        if (ctbVar != null) {
                            dtbVar.u(ctbVar.a);
                            etb.r1(false, false);
                            Utilities.g.c(new qe(hjVar, hdVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            ij.b0(hjVar, hdVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                od0 od0Var = (od0) this.d;
                wn5 wn5Var = (wn5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((m8) atomicReference.getAndSet(null)).dismiss();
                }
                if (od0Var.b >= 0) {
                    if (wn5Var.getFragmentStack() != null && od0Var.b < wn5Var.getFragmentStack().size()) {
                        e eVar3 = (e) wn5Var.getFragmentStack().get(od0Var.b);
                        if (eVar3 instanceof ov1) {
                            ov1 ov1Var = (ov1) eVar3;
                            l2 = Long.valueOf(ov1Var.a());
                            l = Long.valueOf(ov1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.g1);
                        }
                        if ((l2 == null && l2.longValue() != od0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = wn5Var.getFragmentStack().size() - 2; size > od0Var.b; size--) {
                                ((ActionBarLayout) wn5Var).a0(size);
                            }
                        } else if (wn5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(wn5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = od0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < wn5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) wn5Var).j(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (wn5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = od0Var.a;
                if (cls == ov1.class) {
                    Bundle bundle = new Bundle();
                    TLRPC.Chat chat = od0Var.c;
                    if (chat != null) {
                        bundle.putLong("chat_id", chat.id);
                    } else {
                        TLRPC.User user = od0Var.d;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", od0Var.g);
                    bundle.putInt("dialog_filter_id", od0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = od0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(qq4.h(eVar2, od0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new ov1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", od0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (od0Var.a == y4c.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", od0Var.c.id);
                    eVar2.presentFragment(new y4c(bundle3), true);
                }
                if (od0Var.a == yk3.class) {
                    eVar2.presentFragment(new yk3(null), true);
                    break;
                }
                break;
            case 2:
                t71 t71Var = (t71) this.b;
                b81 b81Var = (b81) this.c;
                u71 u71Var = (u71) this.d;
                ub9 ub9Var = (ub9) this.e;
                t71Var.f.c(b81Var, (d81) u71Var, ub9Var);
                m8 m8Var = t71Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    break;
                }
                break;
            case 3:
                new p91((Context) this.b, (String) this.c, ((String[]) this.d)[0], (atb) this.e, (yx0) this.f).show();
                break;
            case 4:
                ov1 ov1Var2 = (ov1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                pq0 pq0Var = (pq0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ov1Var2.getParentActivity(), null);
                Drawable mutate = ov1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                cub.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, etb.G8, ov1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                a8 a8Var = new a8(ov1Var2.getParentActivity(), true, true);
                a8Var.j(ue6.M0(2131743598, null), R.drawable.msg_translate, null);
                a8Var.setOnClickListener(new mh(ov1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                m8 m8Var2 = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new xo1(m8Var2, (byte) 0)};
                m8Var2.e = true;
                m8Var2.c = (short) 220;
                m8Var2.setOutsideTouchable(true);
                m8Var2.setClippingEnabled(true);
                m8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                m8Var2.setFocusable(true);
                m8Var2.showAsDropDown(pq0Var, (pq0Var.getWidth() / 2) - gl.M(90.0f), gl.M(-16.0f), 83);
                break;
            case 5:
                ov1 ov1Var3 = (ov1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                w8c.L0(ov1Var3.getParentActivity(), ov1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                o51 o51Var = (o51) this.b;
                boolean[] zArr = (boolean[]) this.c;
                vhc vhcVar = (vhc) this.d;
                String[] strArr = (String[]) this.e;
                yx0 yx0Var = (yx0) this.f;
                if (o51Var.e0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        vhcVar.a(strArr[0]);
                    }
                    yx0Var.dismiss();
                    break;
                }
                break;
            case 7:
                rx2 rx2Var = (rx2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                utb utbVar = (utb) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                vx2 vx2Var = rx2Var.a;
                if (vx2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = vx2Var.T;
                        if (tL_messages_stickerSet == null) {
                            utbVar.requestLayout();
                            linearLayout.requestLayout();
                            utbVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            tx2 tx2Var = vx2Var.l;
                            if (tx2Var != null) {
                                tx2Var.s(tL_messages_stickerSet.set, TextUtils.join("", vx2Var.o));
                            }
                            vx2Var.d();
                            break;
                        }
                    } else {
                        if (vx2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                vx2Var.l.S(TextUtils.join("", vx2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean y = vx2Var.l.y();
                                tx2 tx2Var2 = vx2Var.l;
                                ArrayList arrayList3 = vx2Var.o;
                                if (y) {
                                    tx2Var2.l(TextUtils.join("", arrayList3));
                                } else {
                                    tx2Var2.w(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        vx2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                vh2 vh2Var = (vh2) this.b;
                vh2 vh2Var2 = (vh2) this.c;
                vh2 vh2Var3 = (vh2) this.d;
                bp0 bp0Var = (bp0) this.e;
                yx0 yx0Var2 = (yx0) this.f;
                bp0Var.a(Boolean.valueOf(vh2Var.b()), Boolean.valueOf(vh2Var2.b()), Boolean.valueOf(vh2Var3.b()));
                yx0Var2.dismiss();
                break;
            case 9:
                fk6 fk6Var = (fk6) this.b;
                pt8 pt8Var = (pt8) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                o51 o51Var2 = fk6Var.b;
                if (!o51Var2.R) {
                    o51Var2.setLoading(true);
                    dl3 dl3Var = new dl3(fk6Var, (byte) 24);
                    zd4.b("LoginBilling, querying done purchases...");
                    ni0.h().p("inapp", new wg(fk6Var, str5, tL_inputStorePaymentAuthCode, tL_payments_canPurchaseStore, new e95(fk6Var, pt8Var, dl3Var, tL_inputStorePaymentAuthCode, (byte) 20)));
                    break;
                }
                break;
            case 10:
                yx0 yx0Var3 = (yx0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                zu7 zu7Var = (zu7) this.f;
                hx5 I = hx5.I(yx0Var3.c, yx0Var3.H0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (true) {
                    byte b2 = 3;
                    if (i2 >= size3) {
                        I.t = false;
                        I.j0 = true;
                        I.s = (short) 0;
                        I.i = (byte) 3;
                        I.d0(-gl.M(8.0f), -gl.M(8.0f));
                        I.c0();
                        break;
                    } else {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        int intValue2 = ((Integer) obj).intValue();
                        if (dgc.h(intValue2).f() != null) {
                            I.d(intValue2, iArr[0] == intValue2, new xh7(zu7Var, intValue2, b2));
                        }
                    }
                }
            case 11:
                ya8 ya8Var = (ya8) this.b;
                d73 d73Var = (d73) this.c;
                ohb ohbVar = (ohb) this.d;
                Context context = (Context) this.e;
                wa8 wa8Var = (wa8) this.f;
                xa8 xa8Var = ya8Var.E1;
                ((fhb) ya8Var.G1).g(true);
                ya8Var.i1 = null;
                boolean[] zArr2 = {false};
                if (ya8Var.s1) {
                    ebb O1 = fg7.s1(ya8Var.s2).O1();
                    j = 0;
                    if (O1.Q == 0) {
                        O1.R();
                    }
                    fg7.s1(ya8Var.s2).O1().T();
                    hs3 hs3Var = fg7.s1(ya8Var.s2).O1().w;
                    if (!hs3Var.c && !hs3Var.d) {
                        hs3Var.d = true;
                        ds3 ds3Var = new ds3(hs3Var, b);
                        vi7 a0 = vi7.a0(hs3Var.a);
                        a0.a.c(new kd7((Object) a0, z3, (Object) ds3Var, (byte) 17));
                    }
                } else {
                    j = 0;
                }
                if (!ya8Var.s1) {
                    ebb O12 = fg7.s1(ya8Var.s2).O1();
                    TL_stories.StoryItem storyItem = xa8Var.a;
                    int i3 = O12.a;
                    if (storyItem == null || storyItem.dialogId == dgc.h(i3).e() || ((storyItem.dialogId <= j || (X1 = fg7.s1(i3).X1(Long.valueOf(storyItem.dialogId))) == null || !X1.bot || !X1.bot_can_edit) && (storyItem.dialogId >= j || (M0 = fg7.s1(i3).M0(Long.valueOf(-storyItem.dialogId))) == null || (!M0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = M0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        sa8 sa8Var = new sa8(ya8Var, ya8Var.getContext(), d73Var, d73Var, ohbVar, xa8Var.e, !ya8Var.s1 || ((ya8Var.t1 || ya8Var.A0()) && z), z, context, wa8Var, zArr2);
                        ya8Var.j1 = sa8Var;
                        ImageView imageView = ya8Var.m0;
                        int M = gl.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        sa8Var.a = true;
                        ((m8) sa8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                sa8 sa8Var2 = new sa8(ya8Var, ya8Var.getContext(), d73Var, d73Var, ohbVar, xa8Var.e, !ya8Var.s1 || ((ya8Var.t1 || ya8Var.A0()) && z), z, context, wa8Var, zArr2);
                ya8Var.j1 = sa8Var2;
                ImageView imageView2 = ya8Var.m0;
                int M2 = gl.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                sa8Var2.a = true;
                ((m8) sa8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                sa8 sa8Var3 = (sa8) this.b;
                d73 d73Var2 = (d73) this.c;
                Context context2 = (Context) this.d;
                ohb ohbVar2 = (ohb) this.e;
                wa8 wa8Var2 = (wa8) this.f;
                ya8 ya8Var2 = sa8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -ya8Var2.h1;
                    ya8Var2.h1 = i4;
                    gl.B3(i4, view, null);
                    psb.y(null, 2131744314, new p31(ya8Var2.S0, d73Var2), null);
                    break;
                } else {
                    Activity X = gl.X(context2);
                    if (X != null) {
                        sa8Var3.c = true;
                        sa8 sa8Var4 = ya8Var2.j1;
                        if (sa8Var4 != null) {
                            sa8Var4.a();
                        }
                        r17 r17Var = new r17(sa8Var3, X, ohbVar2, wa8Var2, (byte) 18);
                        ohb ohbVar3 = ((fhb) ya8Var2.G1).d;
                        nhb nhbVar = ohbVar3.A0;
                        if (nhbVar != null) {
                            z3 = nhbVar.release(r17Var);
                            ohbVar3.A0 = null;
                        }
                        if (!z3) {
                            r17Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                sa8 sa8Var5 = (sa8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                ohb ohbVar4 = (ohb) this.e;
                wa8 wa8Var3 = (wa8) this.f;
                ya8 ya8Var3 = sa8Var5.x;
                File f = ya8Var3.E1.f();
                if (f == null || !f.exists()) {
                    ya8Var3.V0();
                    break;
                } else {
                    Activity X2 = gl.X(context3);
                    if (X2 != null) {
                        sa8Var5.c = true;
                        sa8 sa8Var6 = ya8Var3.j1;
                        if (sa8Var6 != null) {
                            sa8Var6.a();
                        }
                        jt7 jt7Var = new jt7(sa8Var5, X2, storyItem2, ohbVar4, wa8Var3, (byte) 6);
                        ohb ohbVar5 = ((fhb) ya8Var3.G1).d;
                        nhb nhbVar2 = ohbVar5.A0;
                        if (nhbVar2 != null) {
                            z4 = nhbVar2.release(jt7Var);
                            ohbVar5.A0 = null;
                        }
                        if (!z4) {
                            jt7Var.run();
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
                atb atbVar = (atb) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                m8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    z9b.a(tL_messages_stickerSet2, eVar4, atbVar);
                    break;
                } else {
                    ((ov1) eVar4).na();
                    vx2.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                ns1 ns1Var = (ns1) this.b;
                String str6 = (String) this.c;
                gac gacVar = (gac) this.d;
                String str7 = (String) this.e;
                m8 m8Var4 = (m8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    re6 re6Var = ue6.D0().B;
                    HashSet c0 = zi9.c0();
                    c0.add(lowerCase);
                    if (c0.size() == 1 && c0.contains(re6Var.f)) {
                        zi9.f0(null, Boolean.FALSE);
                    } else {
                        zi9.f0(c0, Boolean.FALSE);
                    }
                    gac.P = null;
                }
                gacVar.f();
                gacVar.J(ns1Var.b, true, false);
                SpannableStringBuilder T2 = gl.T2(ns1Var.r[0] ? ue6.a0(null, null, 2131754349, str7) : ue6.a0(null, null, 2131754348, str7));
                String[] strArr2 = w8c.N1;
                if (T2.length() <= 0) {
                    T2 = null;
                } else {
                    T2.replace(0, 1, (CharSequence) T2.toString().substring(0, 1).toUpperCase());
                }
                p31.b0(ns1Var.c).K(R.raw.msg_translate, T2, ue6.M0(2131745210, null), new hxb(ns1Var, (byte) 10)).j();
                m8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ mh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ mh(AtomicReference atomicReference, od0 od0Var, wn5 wn5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = od0Var;
        this.e = wn5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
