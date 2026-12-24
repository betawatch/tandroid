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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hi(o8 o8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, k0c k0cVar) {
        this.a = (byte) 14;
        this.c = o8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = k0cVar;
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
        TLRPC.User Z1;
        byte b = 1;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                e eVar = (e) this.b;
                ck ckVar = (ck) this.c;
                n0c n0cVar = (n0c) this.d;
                o0c o0cVar = (o0c) this.e;
                de deVar = (de) this.f;
                if (eVar.getParentActivity() != null) {
                    if (ckVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        bm.D3(ckVar);
                        break;
                    } else {
                        if (eVar instanceof k3c) {
                            p0c.o();
                            eVar.finishFragment();
                        }
                        if (n0cVar != null) {
                            o0cVar.u(n0cVar.a);
                            p0c.r1(false, false);
                            Utilities.g.b(new mf(ckVar, deVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            dk.b0(ckVar, deVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                ne0 ne0Var = (ne0) this.d;
                tr5 tr5Var = (tr5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((o8) atomicReference.getAndSet(null)).dismiss();
                }
                if (ne0Var.b >= 0) {
                    if (tr5Var.getFragmentStack() != null && ne0Var.b < tr5Var.getFragmentStack().size()) {
                        e eVar3 = (e) tr5Var.getFragmentStack().get(ne0Var.b);
                        if (eVar3 instanceof zv1) {
                            zv1 zv1Var = (zv1) eVar3;
                            l2 = Long.valueOf(zv1Var.a());
                            l = Long.valueOf(zv1Var.c());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.g1);
                        }
                        if ((l2 == null && l2.longValue() != ne0Var.f) || !(tL_forumTopic == null || l == null || tL_forumTopic.id == l.longValue())) {
                            for (int size = tr5Var.getFragmentStack().size() - 2; size > ne0Var.b; size--) {
                                ((ActionBarLayout) tr5Var).Z(size);
                            }
                        } else if (tr5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(tr5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = ne0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < tr5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) tr5Var).j(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (tr5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = ne0Var.a;
                if (cls == zv1.class) {
                    Bundle bundle = new Bundle();
                    TLRPC.Chat chat = ne0Var.c;
                    if (chat != null) {
                        bundle.putLong("chat_id", chat.id);
                    } else {
                        TLRPC.User user = ne0Var.d;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", ne0Var.g);
                    bundle.putInt("dialog_filter_id", ne0Var.h);
                    TLRPC.TL_forumTopic tL_forumTopic2 = ne0Var.e;
                    if (tL_forumTopic2 != null) {
                        eVar2.presentFragment(ps4.g(eVar2, ne0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new zv1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", ne0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (ne0Var.a == scc.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", ne0Var.c.id);
                    eVar2.presentFragment(new scc(bundle3), true);
                }
                if (ne0Var.a == om3.class) {
                    eVar2.presentFragment(new om3(null), true);
                    break;
                }
                break;
            case 2:
                q81 q81Var = (q81) this.b;
                z81 z81Var = (z81) this.c;
                r81 r81Var = (r81) this.d;
                bi9 bi9Var = (bi9) this.e;
                q81Var.f.c(z81Var, (b91) r81Var, bi9Var);
                o8 o8Var = q81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 3:
                new ma1((Context) this.b, (String) this.c, ((String[]) this.d)[0], (k0c) this.e, (ry0) this.f).show();
                break;
            case 4:
                zv1 zv1Var2 = (zv1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                lr0 lr0Var = (lr0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(zv1Var2.getParentActivity(), null);
                Drawable mutate = zv1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                r1c.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, p0c.A8, zv1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                c8 c8Var = new c8(zv1Var2.getParentActivity(), true, true);
                c8Var.k(wi6.M0(2131743433, null), R.drawable.msg_translate, null);
                c8Var.setOnClickListener(new hi(zv1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                o8 o8Var2 = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new qp1(o8Var2, (byte) 0)};
                o8Var2.e = true;
                o8Var2.c = (short) 220;
                o8Var2.setOutsideTouchable(true);
                o8Var2.setClippingEnabled(true);
                o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var2.setFocusable(true);
                o8Var2.showAsDropDown(lr0Var, (lr0Var.getWidth() / 2) - bm.M(90.0f), bm.M(-16.0f), 83);
                break;
            case 5:
                zv1 zv1Var3 = (zv1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                qgc.N0(zv1Var3.getParentActivity(), zv1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                l61 l61Var = (l61) this.b;
                boolean[] zArr = (boolean[]) this.c;
                cqc cqcVar = (cqc) this.d;
                String[] strArr = (String[]) this.e;
                ry0 ry0Var = (ry0) this.f;
                if (l61Var.e0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        cqcVar.a(strArr[0]);
                    }
                    ry0Var.dismiss();
                    break;
                }
                break;
            case 7:
                bz2 bz2Var = (bz2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                f1c f1cVar = (f1c) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                fz2 fz2Var = bz2Var.a;
                if (fz2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = fz2Var.T;
                        if (tL_messages_stickerSet == null) {
                            f1cVar.requestLayout();
                            linearLayout.requestLayout();
                            f1cVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            dz2 dz2Var = fz2Var.l;
                            if (dz2Var != null) {
                                dz2Var.t(tL_messages_stickerSet.set, TextUtils.join("", fz2Var.o));
                            }
                            fz2Var.d();
                            break;
                        }
                    } else {
                        if (fz2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                fz2Var.l.S(TextUtils.join("", fz2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean z5 = fz2Var.l.z();
                                dz2 dz2Var2 = fz2Var.l;
                                ArrayList arrayList3 = fz2Var.o;
                                if (z5) {
                                    dz2Var2.m(TextUtils.join("", arrayList3));
                                } else {
                                    dz2Var2.w(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        fz2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                dj2 dj2Var = (dj2) this.b;
                dj2 dj2Var2 = (dj2) this.c;
                dj2 dj2Var3 = (dj2) this.d;
                xp0 xp0Var = (xp0) this.e;
                ry0 ry0Var2 = (ry0) this.f;
                xp0Var.a(Boolean.valueOf(dj2Var.b()), Boolean.valueOf(dj2Var2.b()), Boolean.valueOf(dj2Var3.b()));
                ry0Var2.dismiss();
                break;
            case 9:
                ko6 ko6Var = (ko6) this.b;
                jz8 jz8Var = (jz8) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) this.f;
                l61 l61Var2 = ko6Var.b;
                if (!l61Var2.R) {
                    l61Var2.setLoading(true);
                    zh3 zh3Var = new zh3(ko6Var, (byte) 26);
                    zf4.b("LoginBilling, querying done purchases...");
                    mj0.h().p("inapp", new rh(ko6Var, str5, tL_inputStorePaymentAuthCode, tLMethod_payments_canPurchaseStore, new hd5((Object) ko6Var, (Object) jz8Var, (Object) zh3Var, (Object) tL_inputStorePaymentAuthCode, (byte) 19)));
                    break;
                }
                break;
            case 10:
                ry0 ry0Var3 = (ry0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                e08 e08Var = (e08) this.f;
                g16 I = g16.I(ry0Var3.c, ry0Var3.H0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (znc.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new cm7(e08Var, intValue2, (byte) 6));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-bm.M(8.0f), -bm.M(8.0f));
                I.c0();
                break;
            case 11:
                vg8 vg8Var = (vg8) this.b;
                n83 n83Var = (n83) this.c;
                qob qobVar = (qob) this.d;
                Context context = (Context) this.e;
                tg8 tg8Var = (tg8) this.f;
                ug8 ug8Var = vg8Var.p1;
                ((hob) vg8Var.r1).g(true);
                vg8Var.T0 = null;
                boolean[] zArr2 = {false};
                if (vg8Var.d1) {
                    yhb Q1 = pk7.u1(vg8Var.d2).Q1();
                    j = 0;
                    if (Q1.Q == 0) {
                        Q1.R();
                    }
                    pk7.u1(vg8Var.d2).Q1().T();
                    du3 du3Var = pk7.u1(vg8Var.d2).Q1().w;
                    if (!du3Var.c && !du3Var.d) {
                        du3Var.d = true;
                        zt3 zt3Var = new zt3(du3Var, b);
                        en7 a0 = en7.a0(du3Var.a);
                        a0.a.b(new vh7((Object) a0, z3, (Object) zt3Var, (byte) 17));
                    }
                } else {
                    j = 0;
                }
                if (!vg8Var.d1) {
                    yhb Q12 = pk7.u1(vg8Var.d2).Q1();
                    TL_stories.StoryItem storyItem = ug8Var.a;
                    int i3 = Q12.a;
                    if (storyItem == null || storyItem.dialogId == znc.h(i3).e() || ((storyItem.dialogId <= j || (Z1 = pk7.u1(i3).Z1(Long.valueOf(storyItem.dialogId))) == null || !Z1.bot || !Z1.bot_can_edit) && (storyItem.dialogId >= j || (M0 = pk7.u1(i3).M0(Long.valueOf(-storyItem.dialogId))) == null || (!M0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = M0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        qg8 qg8Var = new qg8(vg8Var, vg8Var.getContext(), n83Var, n83Var, qobVar, ug8Var.e, !vg8Var.d1 || ((vg8Var.e1 || vg8Var.u0()) && z), z, context, tg8Var, zArr2);
                        vg8Var.U0 = qg8Var;
                        ImageView imageView = vg8Var.U;
                        int M = bm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        qg8Var.a = true;
                        ((o8) qg8Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                qg8 qg8Var2 = new qg8(vg8Var, vg8Var.getContext(), n83Var, n83Var, qobVar, ug8Var.e, !vg8Var.d1 || ((vg8Var.e1 || vg8Var.u0()) && z), z, context, tg8Var, zArr2);
                vg8Var.U0 = qg8Var2;
                ImageView imageView2 = vg8Var.U;
                int M2 = bm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                qg8Var2.a = true;
                ((o8) qg8Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                qg8 qg8Var3 = (qg8) this.b;
                n83 n83Var2 = (n83) this.c;
                Context context2 = (Context) this.d;
                qob qobVar2 = (qob) this.e;
                tg8 tg8Var2 = (tg8) this.f;
                vg8 vg8Var2 = qg8Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -vg8Var2.S0;
                    vg8Var2.S0 = i4;
                    bm.E3(i4, view, null);
                    m0c.x(null, 2131744151, new j41(vg8Var2.D0, n83Var2), null);
                    break;
                } else {
                    Activity X = bm.X(context2);
                    if (X != null) {
                        qg8Var3.c = true;
                        qg8 qg8Var4 = vg8Var2.U0;
                        if (qg8Var4 != null) {
                            qg8Var4.a();
                        }
                        h67 h67Var = new h67(qg8Var3, X, qobVar2, tg8Var2, (byte) 17);
                        qob qobVar3 = ((hob) vg8Var2.r1).d;
                        pob pobVar = qobVar3.A0;
                        if (pobVar != null) {
                            z3 = pobVar.release(h67Var);
                            qobVar3.A0 = null;
                        }
                        if (!z3) {
                            h67Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                qg8 qg8Var5 = (qg8) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                qob qobVar4 = (qob) this.e;
                tg8 tg8Var3 = (tg8) this.f;
                vg8 vg8Var3 = qg8Var5.x;
                File f = vg8Var3.p1.f();
                if (f == null || !f.exists()) {
                    vg8Var3.P0();
                    break;
                } else {
                    Activity X2 = bm.X(context3);
                    if (X2 != null) {
                        qg8Var5.c = true;
                        qg8 qg8Var6 = vg8Var3.U0;
                        if (qg8Var6 != null) {
                            qg8Var6.a();
                        }
                        ht7 ht7Var = new ht7((Object) qg8Var5, (Object) X2, (Object) storyItem2, (Object) qobVar4, (Object) tg8Var3, (byte) 7);
                        qob qobVar5 = ((hob) vg8Var3.r1).d;
                        pob pobVar2 = qobVar5.A0;
                        if (pobVar2 != null) {
                            z4 = pobVar2.release(ht7Var);
                            qobVar5.A0 = null;
                        }
                        if (!z4) {
                            ht7Var.run();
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
                k0c k0cVar = (k0c) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                o8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    sgb.a(tL_messages_stickerSet2, eVar4, k0cVar);
                    break;
                } else {
                    ((zv1) eVar4).ma();
                    fz2.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                bt1 bt1Var = (bt1) this.b;
                String str6 = (String) this.c;
                aic aicVar = (aic) this.d;
                String str7 = (String) this.e;
                o8 o8Var4 = (o8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    ti6 ti6Var = wi6.D0().B;
                    HashSet c0 = yo9.c0();
                    c0.add(lowerCase);
                    if (c0.size() == 1 && c0.contains(ti6Var.f)) {
                        yo9.f0(null, Boolean.FALSE);
                    } else {
                        yo9.f0(c0, Boolean.FALSE);
                    }
                    aic.Q = null;
                }
                aicVar.g();
                aicVar.K(bt1Var.b, true, false);
                j41.b0(bt1Var.c).K(R.raw.msg_translate, qgc.A0(bm.W2(bt1Var.r[0] ? wi6.a0(null, null, 2131754349, str7) : wi6.a0(null, null, 2131754348, str7))), wi6.M0(2131745079, null), new eyb(bt1Var, (byte) 19)).j();
                o8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ hi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ hi(AtomicReference atomicReference, ne0 ne0Var, tr5 tr5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = ne0Var;
        this.e = tr5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
