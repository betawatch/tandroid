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
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ij(o8 o8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, h8c h8cVar) {
        this.a = (byte) 14;
        this.c = o8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = h8cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x0630  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Long l;
        Long l2;
        long j;
        boolean z;
        TLRPC.Chat N0;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        TLRPC.User a2;
        boolean z3 = false;
        boolean z4 = false;
        byte b = 1;
        switch (this.a) {
            case 0:
                e eVar = (e) this.b;
                dl dlVar = (dl) this.c;
                j8c j8cVar = (j8c) this.d;
                k8c k8cVar = (k8c) this.e;
                ef efVar = (ef) this.f;
                if (eVar.getParentActivity() != null) {
                    if (dlVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        cn.D3(dlVar);
                        break;
                    } else {
                        if (eVar instanceof hbc) {
                            l8c.o();
                            eVar.finishFragment();
                        }
                        if (j8cVar != null) {
                            k8cVar.u(j8cVar.a);
                            l8c.s1(false, false);
                            Utilities.g.b(new ng(dlVar, efVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            el.b0(dlVar, efVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                yf0 yf0Var = (yf0) this.d;
                hx5 hx5Var = (hx5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((o8) atomicReference.getAndSet(null)).dismiss();
                }
                if (yf0Var.b >= 0) {
                    if (hx5Var.getFragmentStack() != null && yf0Var.b < hx5Var.getFragmentStack().size()) {
                        e eVar3 = (e) hx5Var.getFragmentStack().get(yf0Var.b);
                        if (eVar3 instanceof yx1) {
                            yx1 yx1Var = (yx1) eVar3;
                            l2 = Long.valueOf(yx1Var.a());
                            l = Long.valueOf(yx1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.j1);
                        }
                        if ((l2 == null && l2.longValue() != yf0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = hx5Var.getFragmentStack().size() - 2; size > yf0Var.b; size--) {
                                ((ActionBarLayout) hx5Var).a0(size);
                            }
                        } else if (hx5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(hx5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = yf0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < hx5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) hx5Var).k(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (hx5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = yf0Var.a;
                if (cls == yx1.class) {
                    Bundle bundle = new Bundle();
                    TLRPC.Chat chat = yf0Var.c;
                    if (chat != null) {
                        bundle.putLong("chat_id", chat.id);
                    } else {
                        TLRPC.User user = yf0Var.d;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", yf0Var.g);
                    bundle.putInt("dialog_filter_id", yf0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = yf0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(px4.g(eVar2, yf0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new yx1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", yf0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (yf0Var.a == qkc.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", yf0Var.c.id);
                    eVar2.presentFragment(new qkc(bundle3), true);
                }
                if (yf0Var.a == gq3.class) {
                    eVar2.presentFragment(new gq3(null), true);
                    break;
                }
                break;
            case 2:
                la1 la1Var = (la1) this.b;
                ta1 ta1Var = (ta1) this.c;
                ma1 ma1Var = (ma1) this.d;
                uo9 uo9Var = (uo9) this.e;
                la1Var.f.c(ta1Var, (va1) ma1Var, uo9Var);
                o8 o8Var = la1Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 3:
                new fc1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (h8c) this.e, (i01) this.f).show();
                break;
            case 4:
                yx1 yx1Var2 = (yx1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                dt0 dt0Var = (dt0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(yx1Var2.getParentActivity(), null);
                Drawable mutate = yx1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                n9c.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, l8c.A8, yx1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                c8 c8Var = new c8(yx1Var2.getParentActivity(), true, true);
                c8Var.k(xo6.M0(2131743402, null), R.drawable.msg_translate, null);
                c8Var.setOnClickListener(new ij(yx1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                o8 o8Var2 = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new mr1(o8Var2, (byte) 0)};
                o8Var2.e = true;
                o8Var2.c = (short) 220;
                o8Var2.setOutsideTouchable(true);
                o8Var2.setClippingEnabled(true);
                o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var2.setFocusable(true);
                o8Var2.showAsDropDown(dt0Var, (dt0Var.getWidth() / 2) - cn.M(90.0f), cn.M(-16.0f), 83);
                break;
            case 5:
                yx1 yx1Var3 = (yx1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                voc.N0(yx1Var3.getParentActivity(), yx1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                f81 f81Var = (f81) this.b;
                boolean[] zArr = (boolean[]) this.c;
                kyc kycVar = (kyc) this.d;
                String[] strArr = (String[]) this.e;
                i01 i01Var = (i01) this.f;
                if (f81Var.h0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        kycVar.a(strArr[0]);
                    }
                    i01Var.dismiss();
                    break;
                }
                break;
            case 7:
                l13 l13Var = (l13) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                b9c b9cVar = (b9c) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                p13 p13Var = l13Var.a;
                if (p13Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p13Var.T;
                        if (tL_messages_stickerSet == null) {
                            b9cVar.requestLayout();
                            linearLayout.requestLayout();
                            b9cVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            n13 n13Var = p13Var.l;
                            if (n13Var != null) {
                                n13Var.x(tL_messages_stickerSet.set, TextUtils.join("", p13Var.o));
                            }
                            p13Var.d();
                            break;
                        }
                    } else {
                        if (p13Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                p13Var.l.V(TextUtils.join("", p13Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean D = p13Var.l.D();
                                n13 n13Var2 = p13Var.l;
                                ArrayList arrayList3 = p13Var.o;
                                if (D) {
                                    n13Var2.q(TextUtils.join("", arrayList3));
                                } else {
                                    n13Var2.A(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        p13Var.d();
                        break;
                    }
                }
                break;
            case 8:
                jl2 jl2Var = (jl2) this.b;
                jl2 jl2Var2 = (jl2) this.c;
                jl2 jl2Var3 = (jl2) this.d;
                pr0 pr0Var = (pr0) this.e;
                i01 i01Var2 = (i01) this.f;
                pr0Var.a(Boolean.valueOf(jl2Var.b()), Boolean.valueOf(jl2Var2.b()), Boolean.valueOf(jl2Var3.b()));
                i01Var2.dismiss();
                break;
            case 9:
                nu6 nu6Var = (nu6) this.b;
                b69 b69Var = (b69) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) this.f;
                f81 f81Var2 = nu6Var.b;
                if (!f81Var2.U) {
                    f81Var2.setLoading(true);
                    lq3 lq3Var = new lq3(nu6Var, (byte) 25);
                    tk4.b("LoginBilling, querying done purchases...");
                    yk0.h().p("inapp", new si(nu6Var, str5, tL_inputStorePaymentAuthCode, tLMethod_payments_canPurchaseStore, new xi5((Object) nu6Var, (Object) b69Var, (Object) lq3Var, (Object) tL_inputStorePaymentAuthCode, (byte) 19)));
                    break;
                }
                break;
            case 10:
                i01 i01Var3 = (i01) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                q68 q68Var = (q68) this.f;
                g76 I = g76.I(i01Var3.c, i01Var3.K0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (hwc.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new ds7(q68Var, intValue2, (byte) 6));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-cn.M(8.0f), -cn.M(8.0f));
                I.c0();
                break;
            case 11:
                jn8 jn8Var = (jn8) this.b;
                cb3 cb3Var = (cb3) this.c;
                lwb lwbVar = (lwb) this.d;
                Context context = (Context) this.e;
                hn8 hn8Var = (hn8) this.f;
                in8 in8Var = jn8Var.s1;
                ((cwb) jn8Var.u1).g(true);
                jn8Var.W0 = null;
                boolean[] zArr2 = {false};
                if (jn8Var.g1) {
                    upb R1 = pq7.v1(jn8Var.g2).R1();
                    j = 0;
                    if (R1.Q == 0) {
                        R1.R();
                    }
                    pq7.v1(jn8Var.g2).R1().T();
                    xx3 xx3Var = pq7.v1(jn8Var.g2).R1().w;
                    if (!xx3Var.c && !xx3Var.d) {
                        xx3Var.d = true;
                        tx3 tx3Var = new tx3(xx3Var, b);
                        et7 a0 = et7.a0(xx3Var.a);
                        a0.a.b(new xn7((Object) a0, z3, (Object) tx3Var, (byte) 18));
                    }
                } else {
                    j = 0;
                }
                if (!jn8Var.g1) {
                    upb R12 = pq7.v1(jn8Var.g2).R1();
                    TL_stories.StoryItem storyItem = in8Var.a;
                    int i3 = R12.a;
                    if (storyItem == null || storyItem.dialogId == hwc.h(i3).e() || ((storyItem.dialogId <= j || (a2 = pq7.v1(i3).a2(Long.valueOf(storyItem.dialogId))) == null || !a2.bot || !a2.bot_can_edit) && (storyItem.dialogId >= j || (N0 = pq7.v1(i3).N0(Long.valueOf(-storyItem.dialogId))) == null || (!N0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = N0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = N0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        en8 en8Var = new en8(jn8Var, jn8Var.getContext(), cb3Var, cb3Var, lwbVar, in8Var.e, !jn8Var.g1 || ((jn8Var.h1 || jn8Var.u0()) && z), z, context, hn8Var, zArr2);
                        jn8Var.X0 = en8Var;
                        ImageView imageView = jn8Var.a0;
                        int M = cn.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        en8Var.a = true;
                        ((o8) en8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                en8 en8Var2 = new en8(jn8Var, jn8Var.getContext(), cb3Var, cb3Var, lwbVar, in8Var.e, !jn8Var.g1 || ((jn8Var.h1 || jn8Var.u0()) && z), z, context, hn8Var, zArr2);
                jn8Var.X0 = en8Var2;
                ImageView imageView2 = jn8Var.a0;
                int M2 = cn.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                en8Var2.a = true;
                ((o8) en8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                en8 en8Var3 = (en8) this.b;
                cb3 cb3Var2 = (cb3) this.c;
                Context context2 = (Context) this.d;
                lwb lwbVar2 = (lwb) this.e;
                hn8 hn8Var2 = (hn8) this.f;
                jn8 jn8Var2 = en8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -jn8Var2.V0;
                    jn8Var2.V0 = i4;
                    cn.E3(i4, view, null);
                    xyb.v(null, 2131744120, new d61(jn8Var2.G0, cb3Var2), null);
                    break;
                } else {
                    Activity X = cn.X(context2);
                    if (X != null) {
                        en8Var3.c = true;
                        en8 en8Var4 = jn8Var2.X0;
                        if (en8Var4 != null) {
                            en8Var4.a();
                        }
                        yb7 yb7Var = new yb7(en8Var3, X, lwbVar2, hn8Var2, (byte) 18);
                        lwb lwbVar3 = ((cwb) jn8Var2.u1).d;
                        kwb kwbVar = lwbVar3.D0;
                        if (kwbVar != null) {
                            z3 = kwbVar.release(yb7Var);
                            lwbVar3.D0 = null;
                        }
                        if (!z3) {
                            yb7Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                en8 en8Var5 = (en8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                lwb lwbVar4 = (lwb) this.e;
                hn8 hn8Var3 = (hn8) this.f;
                jn8 jn8Var3 = en8Var5.x;
                File f = jn8Var3.s1.f();
                if (f == null || !f.exists()) {
                    jn8Var3.P0();
                    break;
                } else {
                    Activity X2 = cn.X(context3);
                    if (X2 != null) {
                        en8Var5.c = true;
                        en8 en8Var6 = jn8Var3.X0;
                        if (en8Var6 != null) {
                            en8Var6.a();
                        }
                        tz7 tz7Var = new tz7((Object) en8Var5, (Object) X2, (Object) storyItem2, (Object) lwbVar4, (Object) hn8Var3, (byte) 7);
                        lwb lwbVar5 = ((cwb) jn8Var3.u1).d;
                        kwb kwbVar2 = lwbVar5.D0;
                        if (kwbVar2 != null) {
                            z4 = kwbVar2.release(tz7Var);
                            lwbVar5.D0 = null;
                        }
                        if (!z4) {
                            tz7Var.run();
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
                h8c h8cVar = (h8c) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                o8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    nob.a(tL_messages_stickerSet2, eVar4, h8cVar);
                    break;
                } else {
                    ((yx1) eVar4).ua();
                    p13.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                xu1 xu1Var = (xu1) this.b;
                String str6 = (String) this.c;
                hqc hqcVar = (hqc) this.d;
                String str7 = (String) this.e;
                o8 o8Var4 = (o8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    uo6 uo6Var = xo6.D0().B;
                    HashSet j0 = rv9.j0();
                    j0.add(lowerCase);
                    if (j0.size() == 1 && j0.contains(uo6Var.f)) {
                        rv9.m0(null, Boolean.FALSE);
                    } else {
                        rv9.m0(j0, Boolean.FALSE);
                    }
                    hqc.T = null;
                }
                hqcVar.g();
                hqcVar.K(xu1Var.b, true, false);
                d61.b0(xu1Var.c).K(R.raw.msg_translate, voc.A0(cn.W2(xu1Var.r[0] ? xo6.a0(null, null, 2131754349, str7) : xo6.a0(null, null, 2131754348, str7))), xo6.M0(2131745048, null), new bpc(xu1Var, (byte) 1)).j();
                o8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ ij(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ ij(AtomicReference atomicReference, yf0 yf0Var, hx5 hx5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = yf0Var;
        this.e = hx5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
