// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ th(c90 c90Var, Context context, int i, wie wieVar, b90 b90Var) {
        this.a = (byte) 3;
        this.c = c90Var;
        this.d = context;
        this.e = wieVar;
        this.b = b90Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        float f;
        dmc dmcVar;
        float f2;
        int i = -1;
        final byte b = 2;
        char c = 1;
        char c2 = 1;
        final byte b2 = 0;
        switch (this.a) {
            case 0:
                dk dkVar = (dk) this.c;
                ek ekVar = (ek) this.d;
                n39 n39Var = (n39) this.e;
                i75 i75Var = (i75) this.b;
                n39Var.a.v0(dkVar.getValue() + 1, (ekVar.getValue() + 1) * 60, n39Var.b);
                ((dz0) i75Var.b).z0.run();
                break;
            case 1:
                int[] iArr = (int[]) this.c;
                ak akVar = (ak) this.d;
                ok okVar = (ok) this.e;
                i75 i75Var2 = (i75) this.b;
                okVar.C(iArr[akVar.getValue()], 0, true);
                ((dz0) i75Var2.b).z0.run();
                break;
            case 2:
                int[] iArr2 = (int[]) this.c;
                fk fkVar = (fk) this.d;
                ok okVar2 = (ok) this.e;
                i75 i75Var3 = (i75) this.b;
                okVar2.C(iArr2[fkVar.getValue()] * 60, 0, true);
                ((dz0) i75Var3.b).z0.run();
                break;
            case 3:
                c90 c90Var = (c90) this.c;
                Context context = (Context) this.d;
                wie wieVar = (wie) this.e;
                b90 b90Var = (b90) this.b;
                c90Var.t();
                qk.k(context, wieVar, new l0(b90Var, (byte) 28));
                break;
            case 4:
                jq0 jq0Var = (jq0) this.c;
                yv1 yv1Var = (yv1) this.d;
                xa7 xa7Var = (xa7) this.e;
                String str = (String) this.b;
                yv1Var.ja(xa7Var, false, false);
                e21.t(jq0Var.getContext(), Uri.parse(str), true, false, false, null, null, false, gj7.w1(b6f.w0).r4.Q2.f, false, false);
                break;
            case 5:
                String[] strArr = (String[]) this.c;
                ev0 ev0Var = (ev0) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                v61 v61Var = (v61) this.b;
                strArr[0] = ev0Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    dv0 dv0Var = (dv0) obj;
                    dv0Var.b.a(TextUtils.equals(dv0Var.a, strArr[0]), true);
                }
                v61Var.setEnabled(strArr[0] != null);
                break;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                yv0 yv0Var = (yv0) this.d;
                String[] strArr2 = (String[]) this.e;
                dz0 dz0Var = (dz0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    yv0Var.a(strArr2[0]);
                }
                dz0Var.dismiss();
                break;
            case 7:
                dz0 dz0Var2 = (dz0) this.c;
                wie wieVar2 = (wie) this.d;
                ImageView imageView = (ImageView) this.e;
                bv bvVar = (bv) this.b;
                g16 I = g16.I(dz0Var2.c, wieVar2, imageView);
                I.b(R.drawable.menu_link_revoke, ki6.M0(2131749119, null), bvVar, false);
                I.q0 = true;
                I.d0(0.0f, -nm.M(6.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                vb7 vb7Var = (vb7) this.e;
                vc7 vc7Var = (vc7) this.b;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.F8 = !chatActivityEnterView.F8;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ((xa7) arrayList2.get(i3)).k.invert_media = chatActivityEnterView.F8;
                }
                vb7Var.a(!chatActivityEnterView.F8, true);
                if (!arrayList2.isEmpty()) {
                    vc7Var.d((xa7) arrayList2.get(0));
                }
                vc7Var.n(!chatActivityEnterView.F8);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                ra7 ra7Var = (ra7) this.d;
                xa7 xa7Var2 = (xa7) this.e;
                vc7 vc7Var2 = (vc7) this.b;
                float f4 = ChatActivityEnterView.s9;
                if (ra7Var != null) {
                    ArrayList arrayList3 = ra7Var.d;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ((xa7) obj2).k.invert_media = chatActivityEnterView2.F8;
                    }
                    ra7Var.a();
                } else {
                    xa7Var2.k.invert_media = chatActivityEnterView2.F8;
                }
                chatActivityEnterView2.x0();
                vc7Var2.f(true);
                chatActivityEnterView2.F8 = false;
                break;
            case 10:
                v22 v22Var = (v22) this.c;
                Context context2 = (Context) this.d;
                a8 a8Var = (a8) this.e;
                wie wieVar3 = (wie) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    s7b.s1(context2, chatAttachAlertPhotoLayout.getStarsPrice(), true, new jg2((Object) v22Var, (Object) a8Var, (byte) 10), wieVar3);
                    break;
                }
                break;
            case 11:
                final fc6 fc6Var = (fc6) this.c;
                dz0 dz0Var3 = (dz0) this.d;
                e eVar = (e) this.e;
                Context context3 = (Context) this.b;
                float[] fArr = fc6Var.M;
                FrameLayout frameLayout = fc6Var.n;
                ImageView imageView2 = fc6Var.d;
                if (fc6Var.s == null) {
                    if (dz0Var3 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        g16 K = g16.K(eVar, imageView2);
                        K.l(R.drawable.msg_edit, ki6.M0(2131751258, null), new Runnable() { // from class: ac6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                fc6 fc6Var2 = fc6Var;
                                switch (b3) {
                                    case 0:
                                        fc6Var2.r.c();
                                        break;
                                    case 1:
                                        fc6Var2.g();
                                        break;
                                    default:
                                        fc6Var2.d();
                                        break;
                                }
                            }
                        }, !fc6Var.y && fc6Var.K);
                        String M0 = ki6.M0(2131750352, null);
                        final char c3 = c == true ? 1 : 0;
                        K.b(R.drawable.msg_qrcode, M0, new Runnable() { // from class: ac6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c3;
                                fc6 fc6Var2 = fc6Var;
                                switch (b3) {
                                    case 0:
                                        fc6Var2.r.c();
                                        break;
                                    case 1:
                                        fc6Var2.g();
                                        break;
                                    default:
                                        fc6Var2.d();
                                        break;
                                }
                            }
                        }, false);
                        K.m(R.drawable.msg_delete, new Runnable() { // from class: ac6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                fc6 fc6Var2 = fc6Var;
                                switch (b3) {
                                    case 0:
                                        fc6Var2.r.c();
                                        break;
                                    case 1:
                                        fc6Var2.g();
                                        break;
                                    default:
                                        fc6Var2.d();
                                        break;
                                }
                            }
                        }, ki6.M0(2131745584, null), !fc6Var.J, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView2, K, true, -nm.M(8.0f), nm.M(8.0f));
                        break;
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context3, null);
                        if (!fc6Var.y && fc6Var.K) {
                            a8 a8Var2 = new a8(context3, true, false);
                            a8Var2.k(ki6.M0(2131751258, null), R.drawable.msg_edit, null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, nqh.o(-1, 48));
                            a8Var2.setOnClickListener(new xb6(fc6Var, (byte) 0));
                        }
                        a8 a8Var3 = new a8(context3, true, false);
                        a8Var3.k(ki6.M0(2131750352, null), R.drawable.msg_qrcode, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, nqh.o(-1, 48));
                        a8Var3.setOnClickListener(new xb6(fc6Var, (byte) 1));
                        if (!fc6Var.J) {
                            a8 a8Var4 = new a8(context3, false, true);
                            a8Var4.k(ki6.M0(2131745584, null), R.drawable.msg_delete, null);
                            int i5 = aje.j7;
                            a8Var4.d(aje.v0(null, i5, false), aje.v0(null, i5, false));
                            a8Var4.setOnClickListener(new xb6(fc6Var, (byte) 2));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var4, nqh.o(-1, 48));
                        }
                        FrameLayout overlayContainerView = dz0Var3 == null ? eVar.getParentLayout().getOverlayContainerView() : dz0Var3.c;
                        if (overlayContainerView != null) {
                            fc6.a(frameLayout, overlayContainerView, fArr);
                            float f5 = fArr[1];
                            t91 t91Var = new t91((Object) fc6Var, context3, (Object) overlayContainerView, (byte) 11);
                            hb hbVar = new hb(t91Var, (byte) 5);
                            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(hbVar);
                            overlayContainerView.addView(t91Var, nqh.c(-1.0f, -1));
                            t91Var.setAlpha(0.0f);
                            t91Var.animate().alpha(1.0f).setDuration(150L);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                            m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                            fc6Var.s = m8Var;
                            m8Var.setOnDismissListener(new ui4(fc6Var, t91Var, overlayContainerView, hbVar, (byte) 1));
                            fc6Var.s.setOutsideTouchable(true);
                            fc6Var.s.setFocusable(true);
                            fc6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                            fc6Var.s.setAnimationStyle(R.style.PopupContextAnimation);
                            fc6Var.s.setInputMethodMode(2);
                            fc6Var.s.setSoftInputMode(0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new yb6(fc6Var, b2));
                            if (nm.S1()) {
                                f5 += overlayContainerView.getPaddingTop();
                                f = 0.0f - overlayContainerView.getPaddingLeft();
                            } else {
                                f = 0.0f;
                            }
                            fc6Var.s.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - nm.M(16.0f)) + f), (int) (overlayContainerView.getY() + f5 + frameLayout.getMeasuredHeight()));
                            break;
                        }
                    }
                }
                break;
            case 12:
                zn6 zn6Var = (zn6) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.b;
                g16 K2 = g16.K(zn6Var.w, zn6Var.a);
                K2.b(R.drawable.msg_help, ki6.M0(2131745035, null), new ke5((Object) zn6Var, str2, (Serializable) str3, (Object) str4, (byte) 18), false);
                K2.Y(5);
                K2.c0();
                break;
            case 13:
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                HashSet hashSet = (HashSet) this.e;
                qea qeaVar = (qea) this.b;
                if (!TextUtils.equals(str5, str6)) {
                    if (!hashSet.remove(str5)) {
                        hashSet.add(str5);
                    }
                    qeaVar.run();
                    break;
                }
                break;
            case 14:
                we8 we8Var = (we8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                qkb qkbVar = (qkb) this.e;
                tub tubVar = (tub) this.b;
                bf8 bf8Var = we8Var.x;
                we8 we8Var2 = bf8Var.X0;
                if (we8Var2 != null) {
                    we8Var2.a();
                }
                storyItem.dialogId = bf8Var.f1;
                storyItem.messageId = storyItem.id;
                xa7 xa7Var3 = new xa7(bf8Var.g2, storyItem);
                xa7Var3.s0(false);
                qkbVar.L(new ve8(tubVar.id, xa7Var3, false));
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                TLRPC.EmojiStatus emojiStatus = (TLRPC.EmojiStatus) this.d;
                qzc qzcVar = (qzc) this.e;
                pt1 pt1Var = (pt1) this.b;
                RectF rectF = ProfileActivity.o7;
                profileActivity.g3(emojiStatus, qzcVar, pt1Var);
                break;
            case 16:
                s29 s29Var = (s29) this.c;
                f5b f5bVar = (f5b) this.d;
                dmc dmcVar2 = (dmc) this.e;
                v7f v7fVar = (v7f) this.b;
                ArrayList i6 = f5bVar.i();
                int i7 = 0;
                while (true) {
                    if (i7 >= i6.size()) {
                        dmcVar = null;
                    } else if (((dmc) i6.get(i7)).gift.id == s29Var.k1) {
                        dmcVar = (dmc) i6.get(i7);
                        i = i7;
                    } else {
                        i7++;
                    }
                }
                if (dmcVar != null) {
                    dmcVar.pinned_to_top = false;
                    i6.set(i, dmcVar2);
                    dmcVar2.pinned_to_top = true;
                    ArrayList arrayList4 = f5bVar.l;
                    arrayList4.removeAll(i6);
                    if (f5bVar.e && !f5bVar.c) {
                        Collections.sort(arrayList4, new v5a((byte) 13));
                    }
                    arrayList4.addAll(0, i6);
                    yv7.f(f5bVar.a).k(yv7.M3, Long.valueOf(f5bVar.b), f5bVar);
                    f5bVar.q();
                    s29Var.dismiss();
                    ((u41) v7fVar.run()).I(R.raw.ic_pin, ki6.a0(null, null, 2131749908, c3b.s1(dmcVar2.gift)), ki6.a0(null, null, 2131749909, c3b.s1(dmcVar.gift))).j();
                    break;
                }
                break;
            case 17:
                lk5 lk5Var = (lk5) this.c;
                x0 x0Var = (x0) this.d;
                g16 J = g16.J(lk5Var.c, (wie) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(nm.M(12.0f), nm.M(-32.0f));
                x0Var.a(J);
                break;
            case 18:
                ((VideoAds) this.c).lambda$show$7((g16) this.d, (bpc) this.e, (Context) this.b, view);
                break;
            case 19:
                Activity activity = (Activity) this.c;
                wie wieVar4 = (wie) this.d;
                qkf qkfVar = (qkf) this.e;
                dz0 dz0Var4 = (dz0) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar4, activity);
                alertDialog$Builder.a.V = ki6.M0(2131742581, null);
                alertDialog$Builder.a.X = ki6.M0(2131742582, null);
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.j(ki6.M0(2131751521, null), new vhf(qkfVar, dz0Var4, b));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 20:
                v61 v61Var2 = (v61) this.c;
                d8f d8fVar = (d8f) this.d;
                dz0 dz0Var5 = (dz0) this.e;
                wie wieVar5 = (wie) this.b;
                v61Var2.setLoading(true);
                d8fVar.a(new rmf(v61Var2, dz0Var5, wieVar5, c2 == true ? 1 : 0));
                break;
            case 21:
                wqf wqfVar = (wqf) this.c;
                wie wieVar6 = (wie) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                wie wieVar7 = wqfVar.a;
                if (!TextUtils.isEmpty(wqfVar.s) && wqfVar.r != null) {
                    ze[] zeVarArr = new ze[1];
                    LinearLayout linearLayout = new LinearLayout(wqfVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                    qzc qzcVar2 = wqfVar.r;
                    if (qzcVar2 != null) {
                        String l = n6f.l(qzcVar2);
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(wqfVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                        cg0 cg0Var = new cg0(wqfVar.getContext());
                        cg0Var.setRoundRadius(nm.M(15.0f));
                        sd0 sd0Var = new sd0((wie) null);
                        sd0Var.p(wqfVar.r);
                        cg0Var.g(wqfVar.r, sd0Var);
                        linearLayout2.addView(cg0Var, nqh.r(30, 30, 16));
                        TextView textView = new TextView(wqfVar.getContext());
                        int i8 = aje.A6;
                        cke.X(textView, i8, wieVar6);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(ki6.a0(null, null, 2131742310, l));
                        textView.setTypeface(nm.o());
                        textView.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                        linearLayout2.addView(textView, nqh.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, nqh.r(-1, -2, 55));
                        kd6 kd6Var = new kd6(wqfVar.getContext(), null);
                        cke.X(kd6Var, i8, wieVar6);
                        cke.G(kd6Var, aje.Rc, wieVar6);
                        kd6Var.setTextSize(1, 16.0f);
                        kd6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                        kd6Var.setText(nm.S2(ki6.a0(null, null, 2131742643, n6f.r(wqfVar.r)), -1, 0, new qkf(zeVarArr, runnable, (byte) 21), null));
                        linearLayout.addView(kd6Var, nqh.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(wqfVar.getContext());
                    frameLayout2.setPadding(nm.M(f2), 0, nm.M(f2), 0);
                    TextView textView2 = new TextView(wqfVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    cke.X(textView2, aje.A6, wieVar6);
                    textView2.setText(lqf.i0(wqfVar.s));
                    textView2.setPadding(nm.M(10.0f), nm.M(12.0f), nm.M(10.0f), nm.M(12.0f));
                    textView2.setTypeface(nm.r1("fonts/rmono.ttf"));
                    int i9 = aje.U6;
                    int u0 = aje.u0(i9, wieVar7);
                    int u02 = aje.u0(i9, wieVar7);
                    int i10 = aje.c6;
                    wu9 X = aje.X(u0, aje.s(u02, aje.u0(i10, wieVar7)), 10, 10);
                    yje M = cke.M(i9);
                    yje p = cke.p(i9, i10);
                    textView2.setBackground(X);
                    cke.j(textView2, X, M, p, wieVar6);
                    textView2.setGravity(17);
                    frameLayout2.addView(textView2, nqh.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout2, nqh.t(-1, -2, 55, 0, 14, 0, 0));
                    cxh.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new k35(wqfVar, zeVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wieVar6, wqfVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(ki6.M0(2131747396, null), null);
                    zeVarArr[0] = alertDialog$Builder2.o();
                    break;
                }
                break;
            default:
                v61 v61Var3 = (v61) this.c;
                kqf kqfVar = (kqf) this.d;
                fs7 fs7Var = (fs7) this.e;
                wie wieVar8 = (wie) this.b;
                if (!v61Var3.U) {
                    v61Var3.setLoading(true);
                    kqfVar.a(new bg7((Object) v61Var3, (Object) fs7Var, (Object) wieVar8, (byte) 23));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ th(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
