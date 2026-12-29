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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class th implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ th(c90 c90Var, Context context, int i, ule uleVar, b90 b90Var) {
        this.a = (byte) 3;
        this.c = c90Var;
        this.d = context;
        this.e = uleVar;
        this.b = b90Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        float f;
        voc vocVar;
        int i;
        float f2;
        final byte b = 2;
        char c = 1;
        char c2 = 1;
        final byte b2 = 0;
        switch (this.a) {
            case 0:
                dk dkVar = (dk) this.c;
                ek ekVar = (ek) this.d;
                f59 f59Var = (f59) this.e;
                j75 j75Var = (j75) this.b;
                f59Var.a.v0(dkVar.getValue() + 1, (ekVar.getValue() + 1) * 60, f59Var.b);
                ((dz0) j75Var.b).z0.run();
                break;
            case 1:
                int[] iArr = (int[]) this.c;
                ak akVar = (ak) this.d;
                ok okVar = (ok) this.e;
                j75 j75Var2 = (j75) this.b;
                okVar.C(iArr[akVar.getValue()], 0, true);
                ((dz0) j75Var2.b).z0.run();
                break;
            case 2:
                int[] iArr2 = (int[]) this.c;
                fk fkVar = (fk) this.d;
                ok okVar2 = (ok) this.e;
                j75 j75Var3 = (j75) this.b;
                okVar2.C(iArr2[fkVar.getValue()] * 60, 0, true);
                ((dz0) j75Var3.b).z0.run();
                break;
            case 3:
                c90 c90Var = (c90) this.c;
                Context context = (Context) this.d;
                ule uleVar = (ule) this.e;
                b90 b90Var = (b90) this.b;
                c90Var.t();
                qk.k(context, uleVar, new l0(b90Var, (byte) 28));
                break;
            case 4:
                jq0 jq0Var = (jq0) this.c;
                yv1 yv1Var = (yv1) this.d;
                dc7 dc7Var = (dc7) this.e;
                String str = (String) this.b;
                yv1Var.ja(dc7Var, false, false);
                f21.t(jq0Var.getContext(), Uri.parse(str), true, false, false, null, null, false, mk7.w1(t9f.w0).r4.S2.f, false, false);
                break;
            case 5:
                String[] strArr = (String[]) this.c;
                ev0 ev0Var = (ev0) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                w61 w61Var = (w61) this.b;
                strArr[0] = ev0Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    dv0 dv0Var = (dv0) obj;
                    dv0Var.b.a(TextUtils.equals(dv0Var.a, strArr[0]), true);
                }
                w61Var.setEnabled(strArr[0] != null);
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
                ule uleVar2 = (ule) this.d;
                ImageView imageView = (ImageView) this.e;
                bv bvVar = (bv) this.b;
                h16 I = h16.I(dz0Var2.c, uleVar2, imageView);
                I.b(R.drawable.menu_link_revoke, fj6.M0(2131749119, null), bvVar, false);
                I.q0 = true;
                I.d0(0.0f, -nm.M(6.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                bd7 bd7Var = (bd7) this.e;
                be7 be7Var = (be7) this.b;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.F8 = !chatActivityEnterView.F8;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ((dc7) arrayList2.get(i3)).k.invert_media = chatActivityEnterView.F8;
                }
                bd7Var.a(!chatActivityEnterView.F8, true);
                if (!arrayList2.isEmpty()) {
                    be7Var.d((dc7) arrayList2.get(0));
                }
                be7Var.n(!chatActivityEnterView.F8);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                xb7 xb7Var = (xb7) this.d;
                dc7 dc7Var2 = (dc7) this.e;
                be7 be7Var2 = (be7) this.b;
                float f4 = ChatActivityEnterView.s9;
                if (xb7Var != null) {
                    ArrayList arrayList3 = xb7Var.d;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ((dc7) obj2).k.invert_media = chatActivityEnterView2.F8;
                    }
                    xb7Var.a();
                } else {
                    dc7Var2.k.invert_media = chatActivityEnterView2.F8;
                }
                chatActivityEnterView2.x0();
                be7Var2.f(true);
                chatActivityEnterView2.F8 = false;
                break;
            case 10:
                w22 w22Var = (w22) this.c;
                Context context2 = (Context) this.d;
                a8 a8Var = (a8) this.e;
                ule uleVar3 = (ule) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    l9b.s1(context2, chatAttachAlertPhotoLayout.getStarsPrice(), true, new kg2((Object) w22Var, (Object) a8Var, (byte) 10), uleVar3);
                    break;
                }
                break;
            case 11:
                final jc6 jc6Var = (jc6) this.c;
                dz0 dz0Var3 = (dz0) this.d;
                e eVar = (e) this.e;
                Context context3 = (Context) this.b;
                float[] fArr = jc6Var.M;
                FrameLayout frameLayout = jc6Var.n;
                ImageView imageView2 = jc6Var.d;
                if (jc6Var.s == null) {
                    if (dz0Var3 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        h16 K = h16.K(eVar, imageView2);
                        K.l(R.drawable.msg_edit, fj6.M0(2131751258, null), new Runnable() { // from class: ec6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                jc6 jc6Var2 = jc6Var;
                                switch (b3) {
                                    case 0:
                                        jc6Var2.r.c();
                                        break;
                                    case 1:
                                        jc6Var2.g();
                                        break;
                                    default:
                                        jc6Var2.d();
                                        break;
                                }
                            }
                        }, !jc6Var.y && jc6Var.K);
                        String M0 = fj6.M0(2131750352, null);
                        final char c3 = c == true ? 1 : 0;
                        K.b(R.drawable.msg_qrcode, M0, new Runnable() { // from class: ec6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c3;
                                jc6 jc6Var2 = jc6Var;
                                switch (b3) {
                                    case 0:
                                        jc6Var2.r.c();
                                        break;
                                    case 1:
                                        jc6Var2.g();
                                        break;
                                    default:
                                        jc6Var2.d();
                                        break;
                                }
                            }
                        }, false);
                        K.m(R.drawable.msg_delete, new Runnable() { // from class: ec6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                jc6 jc6Var2 = jc6Var;
                                switch (b3) {
                                    case 0:
                                        jc6Var2.r.c();
                                        break;
                                    case 1:
                                        jc6Var2.g();
                                        break;
                                    default:
                                        jc6Var2.d();
                                        break;
                                }
                            }
                        }, fj6.M0(2131745551, null), !jc6Var.J, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView2, K, true, -nm.M(8.0f), nm.M(8.0f));
                        break;
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context3, null);
                        if (!jc6Var.y && jc6Var.K) {
                            a8 a8Var2 = new a8(context3, true, false);
                            a8Var2.k(fj6.M0(2131751258, null), R.drawable.msg_edit, null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, euh.o(-1, 48));
                            a8Var2.setOnClickListener(new bc6(jc6Var, (byte) 0));
                        }
                        a8 a8Var3 = new a8(context3, true, false);
                        a8Var3.k(fj6.M0(2131750352, null), R.drawable.msg_qrcode, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, euh.o(-1, 48));
                        a8Var3.setOnClickListener(new bc6(jc6Var, (byte) 1));
                        if (!jc6Var.J) {
                            a8 a8Var4 = new a8(context3, false, true);
                            a8Var4.k(fj6.M0(2131745551, null), R.drawable.msg_delete, null);
                            int i5 = yle.j7;
                            a8Var4.d(yle.v0(null, i5, false), yle.v0(null, i5, false));
                            a8Var4.setOnClickListener(new bc6(jc6Var, (byte) 2));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var4, euh.o(-1, 48));
                        }
                        FrameLayout overlayContainerView = dz0Var3 == null ? eVar.getParentLayout().getOverlayContainerView() : dz0Var3.c;
                        if (overlayContainerView != null) {
                            jc6.a(frameLayout, overlayContainerView, fArr);
                            float f5 = fArr[1];
                            u91 u91Var = new u91((Object) jc6Var, context3, (Object) overlayContainerView, (byte) 11);
                            hb hbVar = new hb(u91Var, (byte) 5);
                            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(hbVar);
                            overlayContainerView.addView(u91Var, euh.c(-1.0f, -1));
                            u91Var.setAlpha(0.0f);
                            u91Var.animate().alpha(1.0f).setDuration(150L);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                            m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                            jc6Var.s = m8Var;
                            m8Var.setOnDismissListener(new vi4(jc6Var, u91Var, overlayContainerView, hbVar, (byte) 1));
                            jc6Var.s.setOutsideTouchable(true);
                            jc6Var.s.setFocusable(true);
                            jc6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                            jc6Var.s.setAnimationStyle(R.style.PopupContextAnimation);
                            jc6Var.s.setInputMethodMode(2);
                            jc6Var.s.setSoftInputMode(0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new cc6(jc6Var, b2));
                            if (nm.S1()) {
                                f5 += overlayContainerView.getPaddingTop();
                                f = 0.0f - overlayContainerView.getPaddingLeft();
                            } else {
                                f = 0.0f;
                            }
                            jc6Var.s.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - nm.M(16.0f)) + f), (int) (overlayContainerView.getY() + f5 + frameLayout.getMeasuredHeight()));
                            break;
                        }
                    }
                }
                break;
            case 12:
                uo6 uo6Var = (uo6) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.b;
                h16 K2 = h16.K(uo6Var.w, uo6Var.a);
                K2.b(R.drawable.msg_help, fj6.M0(2131745002, null), new me5((Object) uo6Var, str2, (Serializable) str3, (Object) str4, (byte) 19), false);
                K2.Y(5);
                K2.c0();
                break;
            case 13:
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                HashSet hashSet = (HashSet) this.e;
                jga jgaVar = (jga) this.b;
                if (!TextUtils.equals(str5, str6)) {
                    if (!hashSet.remove(str5)) {
                        hashSet.add(str5);
                    }
                    jgaVar.run();
                    break;
                }
                break;
            case 14:
                og8 og8Var = (og8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                lmb lmbVar = (lmb) this.e;
                bxb bxbVar = (bxb) this.b;
                tg8 tg8Var = og8Var.x;
                og8 og8Var2 = tg8Var.X0;
                if (og8Var2 != null) {
                    og8Var2.a();
                }
                storyItem.dialogId = tg8Var.f1;
                storyItem.messageId = storyItem.id;
                dc7 dc7Var3 = new dc7(tg8Var.g2, storyItem);
                dc7Var3.s0(false);
                lmbVar.L(new ng8(bxbVar.id, dc7Var3, false));
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                TLRPC.EmojiStatus emojiStatus = (TLRPC.EmojiStatus) this.d;
                k2d k2dVar = (k2d) this.e;
                rt1 rt1Var = (rt1) this.b;
                RectF rectF = ProfileActivity.o7;
                profileActivity.g3(emojiStatus, k2dVar, rt1Var);
                break;
            case 16:
                k49 k49Var = (k49) this.c;
                y6b y6bVar = (y6b) this.d;
                voc vocVar2 = (voc) this.e;
                mbf mbfVar = (mbf) this.b;
                ArrayList i6 = y6bVar.i();
                int i7 = 0;
                while (true) {
                    if (i7 >= i6.size()) {
                        vocVar = null;
                        i = -1;
                    } else if (((voc) i6.get(i7)).gift.id == k49Var.k1) {
                        vocVar = (voc) i6.get(i7);
                        i = i7;
                    } else {
                        i7++;
                    }
                }
                if (vocVar != null) {
                    vocVar.pinned_to_top = false;
                    i6.set(i, vocVar2);
                    vocVar2.pinned_to_top = true;
                    ArrayList arrayList4 = y6bVar.l;
                    arrayList4.removeAll(i6);
                    if (y6bVar.e && !y6bVar.c) {
                        Collections.sort(arrayList4, new k3a((byte) 16));
                    }
                    arrayList4.addAll(0, i6);
                    ex7.f(y6bVar.a).k(ex7.M3, Long.valueOf(y6bVar.b), y6bVar);
                    y6bVar.q();
                    k49Var.dismiss();
                    ((v41) mbfVar.run()).I(R.raw.ic_pin, fj6.a0(null, null, 2131749908, v4b.s1(vocVar2.gift)), fj6.a0(null, null, 2131749909, v4b.s1(vocVar.gift))).j();
                    break;
                }
                break;
            case 17:
                nk5 nk5Var = (nk5) this.c;
                x0 x0Var = (x0) this.d;
                h16 J = h16.J(nk5Var.c, (ule) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(nm.M(12.0f), nm.M(-32.0f));
                x0Var.a(J);
                break;
            case 18:
                e2f e2fVar = (e2f) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                String str7 = (String) this.e;
                String str8 = (String) this.b;
                h2f h2fVar = e2fVar.r;
                g2f g2fVar = h2fVar.G1;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                if (!TextUtils.equals(str7, str8)) {
                    View view2 = g2fVar.d;
                    if (view2 == h2fVar.x1 || view2 == h2fVar.r1) {
                        h2fVar.u1 = h2fVar.t1;
                    }
                    a2f a2fVar = e2fVar.f;
                    h2fVar.t1 = str8;
                    a2fVar.setText(h2f.B0(h2f.H0(str8, null, null)));
                    g2fVar.D(h2fVar.p1 != null ? h2fVar.q1 : h2fVar.w1);
                    h2f.P0(h2fVar.t1);
                    h2fVar.U0();
                    break;
                }
                break;
            case 19:
                ((VideoAds) this.c).lambda$show$7((h16) this.d, (trc) this.e, (Context) this.b, view);
                break;
            case 20:
                Activity activity = (Activity) this.c;
                ule uleVar4 = (ule) this.d;
                lkf lkfVar = (lkf) this.e;
                dz0 dz0Var4 = (dz0) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar4, activity);
                alertDialog$Builder.a.V = fj6.M0(2131742546, null);
                alertDialog$Builder.a.X = fj6.M0(2131742547, null);
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.j(fj6.M0(2131751521, null), new wkf(lkfVar, dz0Var4, (byte) 3));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 21:
                w61 w61Var2 = (w61) this.c;
                ubf ubfVar = (ubf) this.d;
                dz0 dz0Var5 = (dz0) this.e;
                ule uleVar5 = (ule) this.b;
                w61Var2.setLoading(true);
                ubfVar.a(new lqf(w61Var2, dz0Var5, uleVar5, c2 == true ? 1 : 0));
                break;
            case 22:
                puf pufVar = (puf) this.c;
                ule uleVar6 = (ule) this.d;
                Runnable runnable2 = (Runnable) this.e;
                Runnable runnable3 = (Runnable) this.b;
                ule uleVar7 = pufVar.a;
                if (!TextUtils.isEmpty(pufVar.s) && pufVar.r != null) {
                    ze[] zeVarArr = new ze[1];
                    LinearLayout linearLayout = new LinearLayout(pufVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                    k2d k2dVar2 = pufVar.r;
                    if (k2dVar2 != null) {
                        String l = faf.l(k2dVar2);
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(pufVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                        cg0 cg0Var = new cg0(pufVar.getContext());
                        cg0Var.setRoundRadius(nm.M(15.0f));
                        sd0 sd0Var = new sd0((ule) null);
                        sd0Var.p(pufVar.r);
                        cg0Var.g(pufVar.r, sd0Var);
                        linearLayout2.addView(cg0Var, euh.r(30, 30, 16));
                        TextView textView = new TextView(pufVar.getContext());
                        int i8 = yle.A6;
                        ane.X(textView, i8, uleVar6);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(fj6.a0(null, null, 2131742275, l));
                        textView.setTypeface(nm.o());
                        textView.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                        linearLayout2.addView(textView, euh.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, euh.r(-1, -2, 55));
                        od6 od6Var = new od6(pufVar.getContext(), null);
                        ane.X(od6Var, i8, uleVar6);
                        ane.G(od6Var, yle.Rc, uleVar6);
                        od6Var.setTextSize(1, 16.0f);
                        od6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                        od6Var.setText(nm.S2(fj6.a0(null, null, 2131742608, faf.r(pufVar.r)), -1, 0, new lkf(zeVarArr, runnable2, (byte) 28), null));
                        linearLayout.addView(od6Var, euh.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(pufVar.getContext());
                    frameLayout2.setPadding(nm.M(f2), 0, nm.M(f2), 0);
                    TextView textView2 = new TextView(pufVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    ane.X(textView2, yle.A6, uleVar6);
                    textView2.setText(euf.i0(pufVar.s));
                    textView2.setPadding(nm.M(10.0f), nm.M(12.0f), nm.M(10.0f), nm.M(12.0f));
                    textView2.setTypeface(nm.r1("fonts/rmono.ttf"));
                    int i9 = yle.U6;
                    int u0 = yle.u0(i9, uleVar7);
                    int u02 = yle.u0(i9, uleVar7);
                    int i10 = yle.c6;
                    qw9 X = yle.X(u0, yle.s(u02, yle.u0(i10, uleVar7)), 10, 10);
                    wme M = ane.M(i9);
                    wme p = ane.p(i9, i10);
                    textView2.setBackground(X);
                    ane.j(textView2, X, M, p, uleVar6);
                    textView2.setGravity(17);
                    frameLayout2.addView(textView2, euh.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout2, euh.t(-1, -2, 55, 0, 14, 0, 0));
                    u0i.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new l35(pufVar, zeVarArr, runnable3, (byte) 27));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, uleVar6, pufVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(fj6.M0(2131747363, null), null);
                    zeVarArr[0] = alertDialog$Builder2.o();
                    break;
                }
                break;
            default:
                w61 w61Var3 = (w61) this.c;
                duf dufVar = (duf) this.d;
                kt7 kt7Var = (kt7) this.e;
                ule uleVar8 = (ule) this.b;
                if (!w61Var3.U) {
                    w61Var3.setLoading(true);
                    dufVar.a(new wy6((Object) w61Var3, (Object) kt7Var, (Object) uleVar8, (byte) 26));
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
