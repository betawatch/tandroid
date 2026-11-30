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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nh(m8 m8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, trb trbVar) {
        this.a = (byte) 14;
        this.c = m8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = trbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x0645  */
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
                ij ijVar = (ij) this.c;
                vrb vrbVar = (vrb) this.d;
                wrb wrbVar = (wrb) this.e;
                id idVar = (id) this.f;
                if (eVar.getParentActivity() != null) {
                    if (ijVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        hl.A3(ijVar);
                        break;
                    } else {
                        if (eVar instanceof nub) {
                            xrb.o();
                            eVar.finishFragment();
                        }
                        if (vrbVar != null) {
                            wrbVar.u(vrbVar.a);
                            xrb.r1(false, false);
                            Utilities.g.c(new re(ijVar, idVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            jj.b0(ijVar, idVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                ed0 ed0Var = (ed0) this.d;
                zm5 zm5Var = (zm5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((m8) atomicReference.getAndSet(null)).dismiss();
                }
                if (ed0Var.b >= 0) {
                    if (zm5Var.getFragmentStack() != null && ed0Var.b < zm5Var.getFragmentStack().size()) {
                        e eVar3 = (e) zm5Var.getFragmentStack().get(ed0Var.b);
                        if (eVar3 instanceof cv1) {
                            cv1 cv1Var = (cv1) eVar3;
                            l2 = Long.valueOf(cv1Var.a());
                            l = Long.valueOf(cv1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.g1);
                        }
                        if ((l2 == null && l2.longValue() != ed0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = zm5Var.getFragmentStack().size() - 2; size > ed0Var.b; size--) {
                                ((ActionBarLayout) zm5Var).a0(size);
                            }
                        } else if (zm5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(zm5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = ed0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < zm5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) zm5Var).j(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (zm5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = ed0Var.a;
                if (cls == cv1.class) {
                    Bundle bundle = new Bundle();
                    TLRPC.Chat chat = ed0Var.c;
                    if (chat != null) {
                        bundle.putLong("chat_id", chat.id);
                    } else {
                        TLRPC.User user = ed0Var.d;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", ed0Var.g);
                    bundle.putInt("dialog_filter_id", ed0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = ed0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(up4.h(eVar2, ed0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new cv1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", ed0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (ed0Var.a == r3c.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", ed0Var.c.id);
                    eVar2.presentFragment(new r3c(bundle3), true);
                }
                if (ed0Var.a == gk3.class) {
                    eVar2.presentFragment(new gk3(null), true);
                    break;
                }
                break;
            case 2:
                i71 i71Var = (i71) this.b;
                q71 q71Var = (q71) this.c;
                j71 j71Var = (j71) this.d;
                ra9 ra9Var = (ra9) this.e;
                i71Var.f.c(q71Var, (s71) j71Var, ra9Var);
                m8 m8Var = i71Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    break;
                }
                break;
            case 3:
                new d91((Context) this.b, (String) this.c, ((String[]) this.d)[0], (trb) this.e, (nx0) this.f).show();
                break;
            case 4:
                cv1 cv1Var2 = (cv1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                eq0 eq0Var = (eq0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(cv1Var2.getParentActivity(), null);
                Drawable mutate = cv1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                vsb.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, xrb.G8, cv1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                a8 a8Var = new a8(cv1Var2.getParentActivity(), true, true);
                a8Var.j(xd6.M0(2131743603, null), R.drawable.msg_translate, null);
                a8Var.setOnClickListener(new nh(cv1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                m8 m8Var2 = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new lo1(m8Var2, (byte) 0)};
                m8Var2.e = true;
                m8Var2.c = (short) 220;
                m8Var2.setOutsideTouchable(true);
                m8Var2.setClippingEnabled(true);
                m8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                m8Var2.setFocusable(true);
                m8Var2.showAsDropDown(eq0Var, (eq0Var.getWidth() / 2) - hl.M(90.0f), hl.M(-16.0f), 83);
                break;
            case 5:
                cv1 cv1Var3 = (cv1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                p7c.R0(cv1Var3.getParentActivity(), cv1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                d51 d51Var = (d51) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ngc ngcVar = (ngc) this.d;
                String[] strArr = (String[]) this.e;
                nx0 nx0Var = (nx0) this.f;
                if (d51Var.e0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        ngcVar.a(strArr[0]);
                    }
                    nx0Var.dismiss();
                    break;
                }
                break;
            case 7:
                yw2 yw2Var = (yw2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                nsb nsbVar = (nsb) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                cx2 cx2Var = yw2Var.a;
                if (cx2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = cx2Var.T;
                        if (tL_messages_stickerSet == null) {
                            nsbVar.requestLayout();
                            linearLayout.requestLayout();
                            nsbVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            ax2 ax2Var = cx2Var.l;
                            if (ax2Var != null) {
                                ax2Var.t(tL_messages_stickerSet.set, TextUtils.join("", cx2Var.o));
                            }
                            cx2Var.d();
                            break;
                        }
                    } else {
                        if (cx2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                cx2Var.l.S(TextUtils.join("", cx2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean y = cx2Var.l.y();
                                ax2 ax2Var2 = cx2Var.l;
                                ArrayList arrayList3 = cx2Var.o;
                                if (y) {
                                    ax2Var2.l(TextUtils.join("", arrayList3));
                                } else {
                                    ax2Var2.w(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        cx2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                ch2 ch2Var = (ch2) this.b;
                ch2 ch2Var2 = (ch2) this.c;
                ch2 ch2Var3 = (ch2) this.d;
                qo0 qo0Var = (qo0) this.e;
                nx0 nx0Var2 = (nx0) this.f;
                qo0Var.a(Boolean.valueOf(ch2Var.b()), Boolean.valueOf(ch2Var2.b()), Boolean.valueOf(ch2Var3.b()));
                nx0Var2.dismiss();
                break;
            case 9:
                jj6 jj6Var = (jj6) this.b;
                ls8 ls8Var = (ls8) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                d51 d51Var2 = jj6Var.b;
                if (!d51Var2.R) {
                    d51Var2.setLoading(true);
                    lk3 lk3Var = new lk3(jj6Var, (byte) 24);
                    ed4.b("LoginBilling, querying done purchases...");
                    di0.h().p("inapp", new xg(jj6Var, str5, tL_inputStorePaymentAuthCode, tL_payments_canPurchaseStore, new h85(jj6Var, ls8Var, lk3Var, tL_inputStorePaymentAuthCode, (byte) 20)));
                    break;
                }
                break;
            case 10:
                nx0 nx0Var3 = (nx0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                ut7 ut7Var = (ut7) this.f;
                jw5 I = jw5.I(nx0Var3.c, nx0Var3.J0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (true) {
                    byte b2 = 3;
                    if (i2 >= size3) {
                        I.t = false;
                        I.j0 = true;
                        I.s = (short) 0;
                        I.i = (byte) 3;
                        I.d0(-hl.M(8.0f), -hl.M(8.0f));
                        I.c0();
                        break;
                    } else {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        int intValue2 = ((Integer) obj).intValue();
                        if (wec.h(intValue2).f() != null) {
                            I.d(intValue2, iArr[0] == intValue2, new yg7(ut7Var, intValue2, b2));
                        }
                    }
                }
            case 11:
                t98 t98Var = (t98) this.b;
                j63 j63Var = (j63) this.c;
                jgb jgbVar = (jgb) this.d;
                Context context = (Context) this.e;
                r98 r98Var = (r98) this.f;
                s98 s98Var = t98Var.E1;
                ((agb) t98Var.G1).g(true);
                t98Var.i1 = null;
                boolean[] zArr2 = {false};
                if (t98Var.s1) {
                    z9b O1 = ef7.s1(t98Var.s2).O1();
                    j = 0;
                    if (O1.Q == 0) {
                        O1.R();
                    }
                    ef7.s1(t98Var.s2).O1().T();
                    nr3 nr3Var = ef7.s1(t98Var.s2).O1().w;
                    if (!nr3Var.c && !nr3Var.d) {
                        nr3Var.d = true;
                        jr3 jr3Var = new jr3(nr3Var, b);
                        uh7 a0 = uh7.a0(nr3Var.a);
                        a0.a.c(new jc7((Object) a0, z3, (Object) jr3Var, (byte) 17));
                    }
                } else {
                    j = 0;
                }
                if (!t98Var.s1) {
                    z9b O12 = ef7.s1(t98Var.s2).O1();
                    TL_stories.StoryItem storyItem = s98Var.a;
                    int i3 = O12.a;
                    if (storyItem == null || storyItem.dialogId == wec.h(i3).e() || ((storyItem.dialogId <= j || (X1 = ef7.s1(i3).X1(Long.valueOf(storyItem.dialogId))) == null || !X1.bot || !X1.bot_can_edit) && (storyItem.dialogId >= j || (M0 = ef7.s1(i3).M0(Long.valueOf(-storyItem.dialogId))) == null || (!M0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = M0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        o98 o98Var = new o98(t98Var, t98Var.getContext(), j63Var, j63Var, jgbVar, s98Var.e, !t98Var.s1 || ((t98Var.t1 || t98Var.A0()) && z), z, context, r98Var, zArr2);
                        t98Var.j1 = o98Var;
                        ImageView imageView = t98Var.m0;
                        int M = hl.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        o98Var.a = true;
                        ((m8) o98Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                o98 o98Var2 = new o98(t98Var, t98Var.getContext(), j63Var, j63Var, jgbVar, s98Var.e, !t98Var.s1 || ((t98Var.t1 || t98Var.A0()) && z), z, context, r98Var, zArr2);
                t98Var.j1 = o98Var2;
                ImageView imageView2 = t98Var.m0;
                int M2 = hl.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                o98Var2.a = true;
                ((m8) o98Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                o98 o98Var3 = (o98) this.b;
                j63 j63Var2 = (j63) this.c;
                Context context2 = (Context) this.d;
                jgb jgbVar2 = (jgb) this.e;
                r98 r98Var2 = (r98) this.f;
                t98 t98Var2 = o98Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -t98Var2.h1;
                    t98Var2.h1 = i4;
                    hl.B3(i4, view, null);
                    irb.y(null, 2131744319, new e31(t98Var2.S0, j63Var2), null);
                    break;
                } else {
                    Activity X = hl.X(context2);
                    if (X != null) {
                        o98Var3.c = true;
                        o98 o98Var4 = t98Var2.j1;
                        if (o98Var4 != null) {
                            o98Var4.a();
                        }
                        t07 t07Var = new t07(o98Var3, X, jgbVar2, r98Var2, (byte) 18);
                        jgb jgbVar3 = ((agb) t98Var2.G1).d;
                        igb igbVar = jgbVar3.A0;
                        if (igbVar != null) {
                            z3 = igbVar.release(t07Var);
                            jgbVar3.A0 = null;
                        }
                        if (!z3) {
                            t07Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                o98 o98Var5 = (o98) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                jgb jgbVar4 = (jgb) this.e;
                r98 r98Var3 = (r98) this.f;
                t98 t98Var3 = o98Var5.x;
                File f = t98Var3.E1.f();
                if (f == null || !f.exists()) {
                    t98Var3.V0();
                    break;
                } else {
                    Activity X2 = hl.X(context3);
                    if (X2 != null) {
                        o98Var5.c = true;
                        o98 o98Var6 = t98Var3.j1;
                        if (o98Var6 != null) {
                            o98Var6.a();
                        }
                        fs7 fs7Var = new fs7(o98Var5, X2, storyItem2, jgbVar4, r98Var3, (byte) 6);
                        jgb jgbVar5 = ((agb) t98Var3.G1).d;
                        igb igbVar2 = jgbVar5.A0;
                        if (igbVar2 != null) {
                            z4 = igbVar2.release(fs7Var);
                            jgbVar5.A0 = null;
                        }
                        if (!z4) {
                            fs7Var.run();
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
                trb trbVar = (trb) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                m8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    u8b.a(tL_messages_stickerSet2, eVar4, trbVar);
                    break;
                } else {
                    ((cv1) eVar4).ma();
                    cx2.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                cs1 cs1Var = (cs1) this.b;
                String str6 = (String) this.c;
                y8c y8cVar = (y8c) this.d;
                String str7 = (String) this.e;
                m8 m8Var4 = (m8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    ud6 ud6Var = xd6.D0().B;
                    HashSet b0 = vh9.b0();
                    b0.add(lowerCase);
                    if (b0.size() == 1 && b0.contains(ud6Var.f)) {
                        vh9.e0(null, Boolean.FALSE);
                    } else {
                        vh9.e0(b0, Boolean.FALSE);
                    }
                    y8c.P = null;
                }
                y8cVar.f();
                y8cVar.J(cs1Var.b, true, false);
                SpannableStringBuilder T2 = hl.T2(cs1Var.r[0] ? xd6.a0(null, null, 2131754349, str7) : xd6.a0(null, null, 2131754348, str7));
                String[] strArr2 = p7c.R1;
                if (T2.length() <= 0) {
                    T2 = null;
                } else {
                    T2.replace(0, 1, (CharSequence) T2.toString().substring(0, 1).toUpperCase());
                }
                e31.b0(cs1Var.c).K(R.raw.msg_translate, T2, xd6.M0(2131745215, null), new y1c(cs1Var, (byte) 6)).j();
                m8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ nh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ nh(AtomicReference atomicReference, ed0 ed0Var, zm5 zm5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = ed0Var;
        this.e = zm5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
