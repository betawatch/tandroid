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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ aj(o8 o8Var, ArrayList arrayList, jpd jpdVar, e eVar, ave aveVar) {
        this.a = (byte) 14;
        this.c = o8Var;
        this.d = arrayList;
        this.e = jpdVar;
        this.b = eVar;
        this.f = aveVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x0635  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Long l;
        Long l2;
        long j;
        boolean z;
        jlb O0;
        boolean z2;
        klb klbVar;
        klb klbVar2;
        w8d b2;
        byte b = 1;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                e eVar = (e) this.b;
                rk rkVar = (rk) this.c;
                cve cveVar = (cve) this.d;
                dve dveVar = (dve) this.e;
                bf bfVar = (bf) this.f;
                if (eVar.getParentActivity() != null) {
                    if (rkVar.length() == 0) {
                        Vibrator vibrator = (Vibrator) a.b.getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        pm.E3(rkVar);
                        break;
                    } else {
                        if (eVar instanceof oxe) {
                            eve.o();
                            eVar.finishFragment();
                        }
                        if (cveVar != null) {
                            dveVar.u(cveVar.a);
                            eve.s1(false, false);
                            Utilities.g.b(new ng(rkVar, bfVar, eVar, z3 ? (byte) 1 : (byte) 0));
                            break;
                        } else {
                            sk.b0(rkVar, bfVar, eVar);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.c;
                xe0 xe0Var = (xe0) this.d;
                hm5 hm5Var = (hm5) this.e;
                xvb xvbVar = (xvb) this.f;
                e eVar2 = (e) this.b;
                if (atomicReference.get() != null) {
                    ((o8) atomicReference.getAndSet(null)).dismiss();
                }
                if (xe0Var.b >= 0) {
                    if (hm5Var.getFragmentStack() != null && xe0Var.b < hm5Var.getFragmentStack().size()) {
                        e eVar3 = (e) hm5Var.getFragmentStack().get(xe0Var.b);
                        if (eVar3 instanceof ku1) {
                            ku1 ku1Var = (ku1) eVar3;
                            l2 = Long.valueOf(ku1Var.a());
                            l = Long.valueOf(ku1Var.b());
                        } else if (eVar3 instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar3;
                            l2 = Long.valueOf(profileActivity.a());
                            l = Long.valueOf(profileActivity.j1);
                        }
                        if ((l2 == null && l2.longValue() != xe0Var.f) || !(xvbVar == null || l == null || xvbVar.id == l.longValue())) {
                            for (int size = hm5Var.getFragmentStack().size() - 2; size > xe0Var.b; size--) {
                                ((ActionBarLayout) hm5Var).a0(size);
                            }
                        } else if (hm5Var.getFragmentStack() != null) {
                            ArrayList arrayList = new ArrayList(hm5Var.getFragmentStack());
                            int size2 = arrayList.size() - 2;
                            while (true) {
                                int i = xe0Var.b;
                                if (size2 > i) {
                                    ((e) arrayList.get(size2)).removeSelfFromStack();
                                    size2--;
                                } else if (i < hm5Var.getFragmentStack().size()) {
                                    ((ActionBarLayout) hm5Var).k(true, false);
                                    break;
                                }
                            }
                        }
                    }
                    l = null;
                    l2 = null;
                    if (l2 == null) {
                    }
                    if (hm5Var.getFragmentStack() != null) {
                    }
                }
                Class cls = xe0Var.a;
                if (cls == ku1.class) {
                    Bundle bundle = new Bundle();
                    jlb jlbVar = xe0Var.c;
                    if (jlbVar != null) {
                        bundle.putLong("chat_id", jlbVar.id);
                    } else {
                        w8d w8dVar = xe0Var.d;
                        if (w8dVar != null) {
                            bundle.putLong("user_id", w8dVar.id);
                        }
                    }
                    bundle.putInt("dialog_folder_id", xe0Var.g);
                    bundle.putInt("dialog_filter_id", xe0Var.h);
                    xvb xvbVar2 = xe0Var.e;
                    if (xvbVar2 != null) {
                        eVar2.presentFragment(dp4.g(eVar2, xe0Var.c.id, xvbVar2, 0, bundle), true);
                    } else {
                        eVar2.presentFragment(new ku1(bundle), true);
                    }
                } else if (cls == ProfileActivity.class) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", xe0Var.f);
                    eVar2.presentFragment(new ProfileActivity(bundle2, null), true);
                }
                if (xe0Var.a == n6f.class) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("chat_id", xe0Var.c.id);
                    eVar2.presentFragment(new n6f(bundle3), true);
                }
                if (xe0Var.a == dk3.class) {
                    eVar2.presentFragment(new dk3(null), true);
                    break;
                }
                break;
            case 2:
                j81 j81Var = (j81) this.b;
                r81 r81Var = (r81) this.c;
                k81 k81Var = (k81) this.d;
                a89 a89Var = (a89) this.e;
                j81Var.f.c(r81Var, (t81) k81Var, a89Var);
                o8 o8Var = j81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 3:
                new v((Context) this.b, (String) this.c, ((String[]) this.d)[0], (ave) this.e, (ny0) this.f, (byte) 1).show();
                break;
            case 4:
                ku1 ku1Var2 = (ku1) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                pr0 pr0Var = (pr0) this.f;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ku1Var2.getParentActivity(), null);
                Drawable mutate = ku1Var2.getParentActivity().getDrawable(R.drawable.popup_fixed_alert4).mutate();
                fwe.x(actionBarPopupWindow$ActionBarPopupWindowLayout, mutate, eve.A8, ku1Var2.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                c8 c8Var = new c8(ku1Var2.getParentActivity(), true, true);
                c8Var.k(md6.M0(2131743307, null), R.drawable.msg_translate, null);
                c8Var.setOnClickListener(new aj(ku1Var2, str, str2, charSequence, r11, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                o8 o8Var2 = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                Runnable[] runnableArr = {new bp1(o8Var2, (byte) 0)};
                o8Var2.e = true;
                o8Var2.c = (short) 220;
                o8Var2.setOutsideTouchable(true);
                o8Var2.setClippingEnabled(true);
                o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var2.setFocusable(true);
                o8Var2.showAsDropDown(pr0Var, (pr0Var.getWidth() / 2) - pm.M(90.0f), pm.M(-16.0f), 83);
                break;
            case 5:
                ku1 ku1Var3 = (ku1) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                CharSequence charSequence2 = (CharSequence) this.e;
                Runnable[] runnableArr2 = (Runnable[]) this.f;
                qaf.R0(ku1Var3.getParentActivity(), ku1Var3, str3, str4, charSequence2, null, null);
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 6:
                e61 e61Var = (e61) this.b;
                boolean[] zArr = (boolean[]) this.c;
                xjf xjfVar = (xjf) this.d;
                String[] strArr = (String[]) this.e;
                ny0 ny0Var = (ny0) this.f;
                if (e61Var.h0) {
                    if (!zArr[0]) {
                        zArr[0] = true;
                        xjfVar.a(strArr[0]);
                    }
                    ny0Var.dismiss();
                    break;
                }
                break;
            case 7:
                o1 o1Var = (o1) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                tve tveVar = (tve) this.d;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.f;
                aw2 aw2Var = (aw2) o1Var.b;
                if (aw2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList2.get(intValue)).intValue() == 2) {
                        jpd jpdVar = aw2Var.T;
                        if (jpdVar == null) {
                            tveVar.requestLayout();
                            linearLayout.requestLayout();
                            tveVar.getAdapter().f();
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack().e(1);
                            break;
                        } else {
                            yv2 yv2Var = aw2Var.l;
                            if (yv2Var != null) {
                                yv2Var.m1(jpdVar.set, TextUtils.join("", aw2Var.o));
                            }
                            aw2Var.d();
                            break;
                        }
                    } else {
                        if (aw2Var.l != null) {
                            if (((Integer) arrayList2.get(intValue)).intValue() == 1) {
                                aw2Var.l.R2(TextUtils.join("", aw2Var.o));
                            } else if (((Integer) arrayList2.get(intValue)).intValue() == 0) {
                                boolean c1 = aw2Var.l.c1();
                                yv2 yv2Var2 = aw2Var.l;
                                ArrayList arrayList3 = aw2Var.o;
                                if (c1) {
                                    yv2Var2.Y(TextUtils.join("", arrayList3));
                                } else {
                                    yv2Var2.V0(TextUtils.join("", arrayList3));
                                }
                            }
                        }
                        aw2Var.d();
                        break;
                    }
                }
                break;
            case 8:
                gg2 gg2Var = (gg2) this.b;
                gg2 gg2Var2 = (gg2) this.c;
                gg2 gg2Var3 = (gg2) this.d;
                bq0 bq0Var = (bq0) this.e;
                ny0 ny0Var2 = (ny0) this.f;
                bq0Var.a(Boolean.valueOf(gg2Var.b()), Boolean.valueOf(gg2Var2.b()), Boolean.valueOf(gg2Var3.b()));
                ny0Var2.dismiss();
                break;
            case 9:
                zi6 zi6Var = (zi6) this.b;
                wq8 wq8Var = (wq8) this.c;
                s5c s5cVar = (s5c) this.d;
                String str5 = (String) this.e;
                xge xgeVar = (xge) this.f;
                e61 e61Var2 = zi6Var.b;
                if (!e61Var2.U) {
                    e61Var2.setLoading(true);
                    ik3 ik3Var = new ik3(zi6Var, (byte) 26);
                    xc4.b("LoginBilling, querying done purchases...");
                    vj0.h().p("inapp", new ti(zi6Var, str5, s5cVar, xgeVar, new x95((Object) zi6Var, (Object) wq8Var, (Object) ik3Var, (Object) s5cVar, (byte) 20)));
                    break;
                }
                break;
            case 10:
                ny0 ny0Var3 = (ny0) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                int[] iArr = (int[]) this.e;
                pt7 pt7Var = (pt7) this.f;
                uv5 I = uv5.I(ny0Var3.c, ny0Var3.K0, frameLayout);
                int size3 = arrayList4.size();
                int i2 = 0;
                while (i2 < size3) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    int intValue2 = ((Integer) obj).intValue();
                    if (yhf.h(intValue2).f() != null) {
                        I.d(intValue2, iArr[0] == intValue2, new ff7(pt7Var, intValue2, (byte) 6));
                    }
                }
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-pm.M(8.0f), -pm.M(8.0f));
                I.c0();
                break;
            case 11:
                f98 f98Var = (f98) this.b;
                e53 e53Var = (e53) this.c;
                v9b v9bVar = (v9b) this.d;
                Context context = (Context) this.e;
                d98 d98Var = (d98) this.f;
                e98 e98Var = f98Var.s1;
                ((n9b) f98Var.u1).g(true);
                f98Var.W0 = null;
                boolean[] zArr2 = {false};
                if (f98Var.g1) {
                    o3b S1 = rd7.w1(f98Var.g2).S1();
                    j = 0;
                    if (S1.Q == 0) {
                        S1.R();
                    }
                    rd7.w1(f98Var.g2).S1().T();
                    rr3 rr3Var = rd7.w1(f98Var.g2).S1().w;
                    if (!rr3Var.c && !rr3Var.d) {
                        rr3Var.d = true;
                        nr3 nr3Var = new nr3(rr3Var, b);
                        hg7 c0 = hg7.c0(rr3Var.a);
                        c0.a.b(new xa7((Object) c0, z3, (Object) nr3Var, (byte) 18));
                    }
                } else {
                    j = 0;
                }
                if (!f98Var.g1) {
                    o3b S12 = rd7.w1(f98Var.g2).S1();
                    i0d i0dVar = e98Var.a;
                    int i3 = S12.a;
                    if (i0dVar == null || i0dVar.dialogId == yhf.h(i3).e() || ((i0dVar.dialogId <= j || (b2 = rd7.w1(i3).b2(Long.valueOf(i0dVar.dialogId))) == null || !b2.bot || !b2.bot_can_edit) && (i0dVar.dialogId >= j || (O0 = rd7.w1(i3).O0(Long.valueOf(-i0dVar.dialogId))) == null || (!O0.creator && ((!(z2 = i0dVar.out) || (klbVar2 = O0.admin_rights) == null || (!klbVar2.post_stories && !klbVar2.edit_stories)) && (z2 || (klbVar = O0.admin_rights) == null || !klbVar.edit_stories)))))) {
                        z = false;
                        a98 a98Var = new a98(f98Var, f98Var.getContext(), e53Var, e53Var, v9bVar, e98Var.e, !f98Var.g1 || ((f98Var.h1 || f98Var.u0()) && z), z, context, d98Var, zArr2);
                        f98Var.X0 = a98Var;
                        ImageView imageView = f98Var.a0;
                        int M = pm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                        a98Var.a = true;
                        ((o8) a98Var.b).showAsDropDown(imageView, 0, M);
                        break;
                    }
                }
                z = true;
                a98 a98Var2 = new a98(f98Var, f98Var.getContext(), e53Var, e53Var, v9bVar, e98Var.e, !f98Var.g1 || ((f98Var.h1 || f98Var.u0()) && z), z, context, d98Var, zArr2);
                f98Var.X0 = a98Var2;
                ImageView imageView2 = f98Var.a0;
                int M2 = pm.M(6.0f) + (-org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
                a98Var2.a = true;
                ((o8) a98Var2.b).showAsDropDown(imageView2, 0, M2);
                break;
            case 12:
                a98 a98Var3 = (a98) this.b;
                e53 e53Var2 = (e53) this.c;
                Context context2 = (Context) this.d;
                v9b v9bVar2 = (v9b) this.e;
                d98 d98Var2 = (d98) this.f;
                f98 f98Var2 = a98Var3.x;
                if (view.getAlpha() < 1.0f) {
                    int i4 = -f98Var2.V0;
                    f98Var2.V0 = i4;
                    pm.F3(i4, view, null);
                    dja.u(null, 2131744052, new d41(f98Var2.G0, e53Var2), null);
                    break;
                } else {
                    Activity X = pm.X(context2);
                    if (X != null) {
                        a98Var3.c = true;
                        a98 a98Var4 = f98Var2.X0;
                        if (a98Var4 != null) {
                            a98Var4.a();
                        }
                        az6 az6Var = new az6(a98Var3, X, v9bVar2, d98Var2, (byte) 19);
                        v9b v9bVar3 = ((n9b) f98Var2.u1).d;
                        u9b u9bVar = v9bVar3.D0;
                        if (u9bVar != null) {
                            z3 = u9bVar.release(az6Var);
                            v9bVar3.D0 = null;
                        }
                        if (!z3) {
                            az6Var.run();
                            break;
                        }
                    }
                }
                break;
            case 13:
                a98 a98Var5 = (a98) this.b;
                Context context3 = (Context) this.c;
                i0d i0dVar2 = (i0d) this.d;
                v9b v9bVar4 = (v9b) this.e;
                d98 d98Var3 = (d98) this.f;
                f98 f98Var3 = a98Var5.x;
                File f = f98Var3.s1.f();
                if (f == null || !f.exists()) {
                    f98Var3.P0();
                    break;
                } else {
                    Activity X2 = pm.X(context3);
                    if (X2 != null) {
                        a98Var5.c = true;
                        a98 a98Var6 = f98Var3.X0;
                        if (a98Var6 != null) {
                            a98Var6.a();
                        }
                        wf7 wf7Var = new wf7(a98Var5, X2, i0dVar2, v9bVar4, d98Var3, (byte) 8);
                        v9b v9bVar5 = ((n9b) f98Var3.u1).d;
                        u9b u9bVar2 = v9bVar5.D0;
                        if (u9bVar2 != null) {
                            z4 = u9bVar2.release(wf7Var);
                            v9bVar5.D0 = null;
                        }
                        if (!z4) {
                            wf7Var.run();
                            break;
                        }
                    }
                }
                break;
            case 14:
                o8 o8Var3 = (o8) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                jpd jpdVar2 = (jpd) this.e;
                e eVar4 = (e) this.b;
                ave aveVar = (ave) this.f;
                int intValue3 = ((Integer) view.getTag()).intValue();
                o8Var3.d(true);
                if (((Integer) arrayList5.get(intValue3)).intValue() == 1) {
                    hbi.a(jpdVar2, eVar4, aveVar);
                    break;
                } else {
                    ((ku1) eVar4).ya();
                    aw2.e().T = jpdVar2;
                    break;
                }
            default:
                zr1 zr1Var = (zr1) this.b;
                String str6 = (String) this.c;
                fcf fcfVar = (fcf) this.d;
                String str7 = (String) this.e;
                o8 o8Var4 = (o8) this.f;
                if (str6 != null) {
                    String lowerCase = str6.toLowerCase();
                    jd6 jd6Var = md6.D0().B;
                    HashSet i0 = re9.i0();
                    i0.add(lowerCase);
                    if (i0.size() == 1 && i0.contains(jd6Var.f)) {
                        re9.l0(null, Boolean.FALSE);
                    } else {
                        re9.l0(i0, Boolean.FALSE);
                    }
                    fcf.Y = null;
                }
                fcfVar.i();
                fcfVar.T(zr1Var.b, true, false);
                d41.b0(zr1Var.c).K(R.raw.msg_translate, qaf.A0(pm.X2(zr1Var.r[0] ? md6.a0(null, null, 2131754349, str7) : md6.a0(null, null, 2131754348, str7))), md6.M0(2131745018, null), new t9f(zr1Var, (byte) 4)).j();
                o8Var4.d(true);
                break;
        }
    }

    public /* synthetic */ aj(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ aj(AtomicReference atomicReference, xe0 xe0Var, hm5 hm5Var, xvb xvbVar, e eVar) {
        this.a = (byte) 1;
        this.c = atomicReference;
        this.d = xe0Var;
        this.e = hm5Var;
        this.f = xvbVar;
        this.b = eVar;
    }
}
