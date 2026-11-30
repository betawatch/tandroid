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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mh(m8 m8Var, ArrayList arrayList, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, kqb kqbVar) {
        this.a = (byte) 14;
        this.c = m8Var;
        this.d = arrayList;
        this.e = tL_messages_stickerSet;
        this.b = eVar;
        this.f = kqbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:219:0x0643  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Long l;
        Long l2;
        boolean z;
        TLRPC.Chat M0;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        TLRPC.User X1;
        byte b = 4;
        byte b2 = 1;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                e eVar = (e) this.b;
                hj hjVar = (hj) this.c;
                nqb nqbVar = (nqb) this.d;
                oqb oqbVar = (oqb) this.e;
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
                        if (eVar instanceof ftb) {
                            pqb.o();
                            eVar.finishFragment();
                        }
                        if (nqbVar != null) {
                            oqbVar.u(nqbVar.a);
                            pqb.r1(false, false);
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
                ed0 ed0Var = (ed0) this.d;
                vl5 vl5Var = (vl5) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((m8) atomicReference.getAndSet(null)).dismiss();
                }
                if (ed0Var.b >= 0) {
                    if (vl5Var.getFragmentStack() != null && ed0Var.b < vl5Var.getFragmentStack().size()) {
                        e eVar3 = (e) vl5Var.getFragmentStack().get(ed0Var.b);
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
                            for (int size = vl5Var.getFragmentStack().size() - 2; size > ed0Var.b; size--) {
                                ((ActionBarLayout) vl5Var).a0(size);
                            }
                        } else if (vl5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(vl5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = ed0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < vl5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) vl5Var).j(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (vl5Var.getFragmentStack() != null) {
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
                        eVar2.presentFragment(pp4.h(eVar2, ed0Var.c.id, tL_forumTopic2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new cv1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", ed0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (ed0Var.a == k2c.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", ed0Var.c.id);
                    eVar2.presentFragment(new k2c(bundle3), true);
                }
                if (ed0Var.a == dk3.class) {
                    eVar2.presentFragment(new dk3(null), true);
                    break;
                }
                break;
            case 2:
                i71 i71Var = (i71) this.b;
                q71 q71Var = (q71) this.c;
                j71 j71Var = (j71) this.d;
                l99 l99Var = (l99) this.e;
                i71Var.f.c(q71Var, (s71) j71Var, l99Var);
                m8 m8Var = i71Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    break;
                }
                break;
            case 3:
                new d91((Context) this.b, (String) this.c, ((String[]) this.d)[0], (kqb) this.e, (nx0) this.f).show();
                break;
            case 4:
                cv1 cv1Var2 = (cv1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                eq0 eq0Var = (eq0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(cv1Var2.getParentActivity(), null);
                Drawable mutate = cv1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                nrb.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, pqb.G8, cv1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                a8 a8Var = new a8(cv1Var2.getParentActivity(), true, true);
                a8Var.j(sc6.M0(2131743603, null), R.drawable.msg_translate, null);
                a8Var.setOnClickListener(new mh(cv1Var2, str, str2, charSequence, r12, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                m8 m8Var2 = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new lo1(m8Var2, (byte) 0)};
                m8Var2.e = true;
                m8Var2.c = (short) 220;
                m8Var2.setOutsideTouchable(true);
                m8Var2.setClippingEnabled(true);
                m8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                m8Var2.setFocusable(true);
                m8Var2.showAsDropDown(eq0Var, (eq0Var.getWidth() / 2) - gl.M(90.0f), gl.M(-16.0f), 83);
                break;
            case 5:
                cv1 cv1Var3 = (cv1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                i6c.R0(cv1Var3.getParentActivity(), cv1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                d51 d51Var = (d51) this.b;
                boolean[] zArr = (boolean[]) this.c;
                gfc gfcVar = (gfc) this.d;
                String[] strArr = (String[]) this.e;
                nx0 nx0Var = (nx0) this.f;
                if (d51Var.e0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        gfcVar.a(strArr[0]);
                    }
                    nx0Var.dismiss();
                    break;
                }
                break;
            case 7:
                ww2 ww2Var = (ww2) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                frb frbVar = (frb) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                ax2 ax2Var = ww2Var.a;
                if (ax2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ax2Var.T;
                        if (tL_messages_stickerSet == null) {
                            frbVar.requestLayout();
                            linearLayout.requestLayout();
                            frbVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            yw2 yw2Var = ax2Var.l;
                            if (yw2Var != null) {
                                yw2Var.t(tL_messages_stickerSet.set, TextUtils.join("", ax2Var.o));
                            }
                            ax2Var.d();
                            break;
                        }
                    } else {
                        if (ax2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                ax2Var.l.R(TextUtils.join("", ax2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean y = ax2Var.l.y();
                                yw2 yw2Var2 = ax2Var.l;
                                ArrayList arrayList3 = ax2Var.o;
                                if (y) {
                                    yw2Var2.l(TextUtils.join("", arrayList3));
                                } else {
                                    yw2Var2.w(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        ax2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                bh2 bh2Var = (bh2) this.b;
                bh2 bh2Var2 = (bh2) this.c;
                bh2 bh2Var3 = (bh2) this.d;
                qo0 qo0Var = (qo0) this.e;
                nx0 nx0Var2 = (nx0) this.f;
                qo0Var.a(Boolean.valueOf(bh2Var.b()), Boolean.valueOf(bh2Var2.b()), Boolean.valueOf(bh2Var3.b()));
                nx0Var2.dismiss();
                break;
            case 9:
                ei6 ei6Var = (ei6) this.b;
                cr8 cr8Var = (cr8) this.c;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.d;
                String str5 = (String) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                d51 d51Var2 = ei6Var.b;
                if (!d51Var2.R) {
                    d51Var2.setLoading(true);
                    ik3 ik3Var = new ik3(ei6Var, (byte) 24);
                    yc4.b("LoginBilling, querying done purchases...");
                    di0.h().p("inapp", new wg(ei6Var, str5, tL_inputStorePaymentAuthCode, tL_payments_canPurchaseStore, new d75(ei6Var, cr8Var, ik3Var, tL_inputStorePaymentAuthCode, (byte) 20)));
                    break;
                }
                break;
            case 10:
                nx0 nx0Var3 = (nx0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                ms7 ms7Var = (ms7) this.f;
                gv5 I = gv5.I(nx0Var3.c, nx0Var3.J0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (pdc.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new vf7(ms7Var, intValue2, b));
                    }
                }
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-gl.M(8.0f), -gl.M(8.0f));
                I.c0();
                break;
            case 11:
                m88 m88Var = (m88) this.b;
                g63 g63Var = (g63) this.c;
                cfb cfbVar = (cfb) this.d;
                Context context = (Context) this.e;
                k88 k88Var = (k88) this.f;
                l88 l88Var = m88Var.y1;
                ((teb) m88Var.A1).g(true);
                m88Var.c1 = null;
                boolean[] zArr2 = {false};
                if (m88Var.m1) {
                    s8b O1 = ce7.s1(m88Var.m2).O1();
                    if (O1.Q == 0) {
                        O1.R();
                    }
                    ce7.s1(m88Var.m2).O1().T();
                    kr3 kr3Var = ce7.s1(m88Var.m2).O1().w;
                    if (!kr3Var.c && !kr3Var.d) {
                        kr3Var.d = true;
                        gr3 gr3Var = new gr3(kr3Var, b2);
                        rg7 a0 = rg7.a0(kr3Var.a);
                        a0.a.c(new hb7((Object) a0, z3, (Object) gr3Var, (byte) 17));
                    }
                }
                if (!m88Var.m1) {
                    s8b O12 = ce7.s1(m88Var.m2).O1();
                    TL_stories.StoryItem storyItem = l88Var.a;
                    int i3 = O12.a;
                    if (storyItem == null || storyItem.dialogId == pdc.h(i3).e() || ((storyItem.dialogId <= 0 || (X1 = ce7.s1(i3).X1(Long.valueOf(storyItem.dialogId))) == null || !X1.bot || !X1.bot_can_edit) && (storyItem.dialogId >= 0 || (M0 = ce7.s1(i3).M0(Long.valueOf(-storyItem.dialogId))) == null || (!M0.creator && ((!(z2 = storyItem.out) || (tL_chatAdminRights2 = M0.admin_rights) == null || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories)) && (z2 || (tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.edit_stories)))))) {
                        z = false;
                        h88 h88Var = new h88(m88Var, m88Var.getContext(), g63Var, g63Var, cfbVar, l88Var.e, !m88Var.m1 || ((m88Var.n1 || m88Var.A0()) && z), z, context, k88Var, zArr2);
                        m88Var.d1 = h88Var;
                        ImageView imageView = m88Var.g0;
                        int M = gl.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        h88Var.a = true;
                        ((m8) h88Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                h88 h88Var2 = new h88(m88Var, m88Var.getContext(), g63Var, g63Var, cfbVar, l88Var.e, !m88Var.m1 || ((m88Var.n1 || m88Var.A0()) && z), z, context, k88Var, zArr2);
                m88Var.d1 = h88Var2;
                ImageView imageView2 = m88Var.g0;
                int M2 = gl.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                h88Var2.a = true;
                ((m8) h88Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                h88 h88Var3 = (h88) this.b;
                g63 g63Var2 = (g63) this.c;
                Context context2 = (Context) this.d;
                cfb cfbVar2 = (cfb) this.e;
                k88 k88Var2 = (k88) this.f;
                m88 m88Var2 = h88Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -m88Var2.b1;
                    m88Var2.b1 = i4;
                    gl.B3(i4, view, null);
                    mqb.x(null, 2131744319, new e31(m88Var2.M0, g63Var2), null);
                    break;
                } else {
                    Activity X = gl.X(context2);
                    if (X != null) {
                        h88Var3.c = true;
                        h88 h88Var4 = m88Var2.d1;
                        if (h88Var4 != null) {
                            h88Var4.a();
                        }
                        sz6 sz6Var = new sz6(h88Var3, X, cfbVar2, k88Var2, (byte) 18);
                        cfb cfbVar3 = ((teb) m88Var2.A1).d;
                        bfb bfbVar = cfbVar3.A0;
                        if (bfbVar != null) {
                            z3 = bfbVar.release(sz6Var);
                            cfbVar3.A0 = null;
                        }
                        if (!z3) {
                            sz6Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                h88 h88Var5 = (h88) this.b;
                Context context3 = (Context) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                cfb cfbVar4 = (cfb) this.e;
                k88 k88Var3 = (k88) this.f;
                m88 m88Var3 = h88Var5.x;
                File f = m88Var3.y1.f();
                if (f == null || !f.exists()) {
                    m88Var3.V0();
                    break;
                } else {
                    Activity X2 = gl.X(context3);
                    if (X2 != null) {
                        h88Var5.c = true;
                        h88 h88Var6 = m88Var3.d1;
                        if (h88Var6 != null) {
                            h88Var6.a();
                        }
                        xq7 xq7Var = new xq7((Object) h88Var5, (Object) X2, (Object) storyItem2, (Object) cfbVar4, (Object) k88Var3, (byte) 6);
                        cfb cfbVar5 = ((teb) m88Var3.A1).d;
                        bfb bfbVar2 = cfbVar5.A0;
                        if (bfbVar2 != null) {
                            z4 = bfbVar2.release(xq7Var);
                            cfbVar5.A0 = null;
                        }
                        if (!z4) {
                            xq7Var.run();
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
                kqb kqbVar = (kqb) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                m8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    n7b.a(tL_messages_stickerSet2, eVar4, kqbVar);
                    break;
                } else {
                    ((cv1) eVar4).na();
                    ax2.e().T = tL_messages_stickerSet2;
                    break;
                }
            default:
                cs1 cs1Var = (cs1) this.b;
                String str6 = (String) this.c;
                r7c r7cVar = (r7c) this.d;
                String str7 = (String) this.e;
                m8 m8Var4 = (m8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    qc6 qc6Var = sc6.D0().B;
                    HashSet a02 = og9.a0();
                    a02.add(lowerCase);
                    if (a02.size() == 1 && a02.contains(qc6Var.f)) {
                        og9.d0(null, Boolean.FALSE);
                    } else {
                        og9.d0(a02, Boolean.FALSE);
                    }
                    r7c.P = null;
                }
                r7cVar.f();
                r7cVar.J(cs1Var.b, true, false);
                SpannableStringBuilder T2 = gl.T2(cs1Var.r[0] ? sc6.a0(null, null, 2131754349, str7) : sc6.a0(null, null, 2131754348, str7));
                String[] strArr2 = i6c.R1;
                if (T2.length() <= 0) {
                    T2 = null;
                } else {
                    T2.replace(0, 1, (CharSequence) T2.toString().substring(0, 1).toUpperCase());
                }
                e31.b0(cs1Var.c).K(R.raw.msg_translate, T2, sc6.M0(2131745215, null), new l1c(cs1Var, (byte) 4)).j();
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

    public /* synthetic */ mh(AtomicReference atomicReference, ed0 ed0Var, vl5 vl5Var, TLRPC.TL_forumTopic tL_forumTopic, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = ed0Var;
        this.e = vl5Var;
        this.f = tL_forumTopic;
        this.b = eVar;
    }
}
