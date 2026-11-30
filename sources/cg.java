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
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cg(a70 a70Var, Context context, int i, trb trbVar, z60 z60Var) {
        this.a = (byte) 3;
        this.c = a70Var;
        this.d = context;
        this.e = trbVar;
        this.b = z60Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        float f;
        float f2;
        TL_stars.SavedStarGift savedStarGift;
        float f3;
        float f4;
        byte b = 25;
        byte b2 = 2;
        int i = -1;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                ti tiVar = (ti) this.c;
                ui uiVar = (ui) this.d;
                jy8 jy8Var = (jy8) this.e;
                pdd pddVar = (pdd) this.b;
                jy8Var.a.m0(tiVar.getValue() + 1, (uiVar.getValue() + 1) * 60, jy8Var.b);
                ((nx0) pddVar.b).y0.run();
                break;
            case 1:
                int[] iArr = (int[]) this.c;
                qi qiVar = (qi) this.d;
                hj hjVar = (hj) this.e;
                pdd pddVar2 = (pdd) this.b;
                hjVar.y(iArr[qiVar.getValue()], 0, true);
                ((nx0) pddVar2.b).y0.run();
                break;
            case 2:
                int[] iArr2 = (int[]) this.c;
                wi wiVar = (wi) this.d;
                hj hjVar2 = (hj) this.e;
                pdd pddVar3 = (pdd) this.b;
                hjVar2.y(iArr2[wiVar.getValue()] * 60, 0, true);
                ((nx0) pddVar3.b).y0.run();
                break;
            case 3:
                a70 a70Var = (a70) this.c;
                Context context = (Context) this.d;
                trb trbVar = (trb) this.e;
                z60 z60Var = (z60) this.b;
                a70Var.m();
                jj.k(context, trbVar, new m0(z60Var, b));
                break;
            case 4:
                no0 no0Var = (no0) this.c;
                cv1 cv1Var = (cv1) this.d;
                a77 a77Var = (a77) this.e;
                String str = (String) this.b;
                cv1Var.X9(a77Var, false, false);
                n01.t(no0Var.getContext(), Uri.parse(str), true, false, false, null, null, false, ef7.s1(wec.t0).l4.J2.f, false, false);
                break;
            case 5:
                String[] strArr = (String[]) this.c;
                nt0 nt0Var = (nt0) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                d51 d51Var = (d51) this.b;
                strArr[0] = nt0Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    mt0 mt0Var = (mt0) obj;
                    mt0Var.b.a(TextUtils.equals(mt0Var.a, strArr[0]), true);
                }
                d51Var.setEnabled(strArr[0] != null);
                break;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                hu0 hu0Var = (hu0) this.d;
                String[] strArr2 = (String[]) this.e;
                nx0 nx0Var = (nx0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    hu0Var.a(strArr2[0]);
                }
                nx0Var.dismiss();
                break;
            case 7:
                nx0 nx0Var2 = (nx0) this.c;
                trb trbVar2 = (trb) this.d;
                ImageView imageView = (ImageView) this.e;
                rt rtVar = (rt) this.b;
                jw5 I = jw5.I(nx0Var2.c, trbVar2, imageView);
                I.b(R.drawable.menu_link_revoke, xd6.M0(2131749223, null), rtVar, false);
                I.j0 = true;
                I.d0(0.0f, -hl.M(6.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                a87 a87Var = (a87) this.e;
                z87 z87Var = (z87) this.b;
                int i3 = ChatActivityEnterView.X7;
                chatActivityEnterView.n7 = !chatActivityEnterView.n7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((a77) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.n7;
                }
                a87Var.a(!chatActivityEnterView.n7, true);
                if (!arrayList2.isEmpty()) {
                    z87Var.d((a77) arrayList2.get(0));
                }
                z87Var.n(!chatActivityEnterView.n7);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                v67 v67Var = (v67) this.d;
                a77 a77Var2 = (a77) this.e;
                z87 z87Var2 = (z87) this.b;
                int i5 = ChatActivityEnterView.X7;
                if (v67Var != null) {
                    ArrayList arrayList3 = v67Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((a77) obj2).k.invert_media = chatActivityEnterView2.n7;
                    }
                    v67Var.a();
                } else {
                    a77Var2.k.invert_media = chatActivityEnterView2.n7;
                }
                chatActivityEnterView2.w0();
                z87Var2.f(true);
                chatActivityEnterView2.n7 = false;
                break;
            case 10:
                s12 s12Var = (s12) this.c;
                Context context2 = (Context) this.d;
                a8 a8Var = (a8) this.e;
                trb trbVar3 = (trb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                if (chatAttachAlertPhotoLayout != null) {
                    h3b.j1(context2, chatAttachAlertPhotoLayout.getStarsPrice(), true, new af2((Object) s12Var, (Object) a8Var, (byte) 9), trbVar3);
                    break;
                }
                break;
            case 11:
                p76 p76Var = (p76) this.c;
                Context context3 = (Context) this.d;
                nx0 nx0Var3 = (nx0) this.e;
                e eVar = (e) this.b;
                float[] fArr = p76Var.J;
                FrameLayout frameLayout = p76Var.n;
                if (p76Var.s == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context3, null);
                    if (!p76Var.y && p76Var.H) {
                        a8 a8Var2 = new a8(context3, true, false);
                        a8Var2.j(xd6.M0(2131751292, null), R.drawable.msg_edit, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, rwe.o(-1, 48));
                        a8Var2.setOnClickListener(new j76(p76Var, b3));
                    }
                    a8 a8Var3 = new a8(context3, true, false);
                    a8Var3.j(xd6.M0(2131750425, null), R.drawable.msg_qrcode, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, rwe.o(-1, 48));
                    a8Var3.setOnClickListener(new j76(p76Var, b2));
                    if (!p76Var.G) {
                        a8 a8Var4 = new a8(context3, false, true);
                        a8Var4.j(xd6.M0(2131745742, null), R.drawable.msg_delete, null);
                        int i7 = xrb.p7;
                        a8Var4.d(xrb.w0(null, i7, false), xrb.w0(null, i7, false));
                        a8Var4.setOnClickListener(new j76(p76Var, (byte) 3));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var4, rwe.o(-1, 48));
                    }
                    FrameLayout overlayContainerView = nx0Var3 == null ? eVar.getParentLayout().getOverlayContainerView() : nx0Var3.c;
                    if (overlayContainerView != null) {
                        p76.a(frameLayout, overlayContainerView, fArr);
                        float f5 = fArr[1];
                        b81 b81Var = new b81(p76Var, context3, overlayContainerView, (byte) 12);
                        gb gbVar = new gb(b81Var, (byte) 6);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(gbVar);
                        overlayContainerView.addView(b81Var, rwe.c(-1.0f, -1));
                        b81Var.setAlpha(0.0f);
                        b81Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        p76Var.s = m8Var;
                        m8Var.setOnDismissListener(new cf4(p76Var, b81Var, overlayContainerView, gbVar, (byte) 1));
                        p76Var.s.setOutsideTouchable(true);
                        p76Var.s.setFocusable(true);
                        p76Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        p76Var.s.setAnimationStyle(R.style.PopupContextAnimation);
                        p76Var.s.setInputMethodMode(2);
                        p76Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new i76(p76Var, b2));
                        if (hl.P1()) {
                            f = f5 + overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        } else {
                            f = f5;
                            f2 = 0.0f;
                        }
                        p76Var.s.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - hl.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        break;
                    }
                }
                break;
            case 12:
                jj6 jj6Var = (jj6) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.b;
                jw5 K = jw5.K(jj6Var.w, jj6Var.a);
                K.b(R.drawable.msg_help, xd6.M0(2131745199, null), new h85(jj6Var, str2, str3, str4, (byte) 19), false);
                K.Y(5);
                K.c0();
                break;
            case 13:
                o98 o98Var = (o98) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                jgb jgbVar = (jgb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                t98 t98Var = o98Var.x;
                o98 o98Var2 = t98Var.j1;
                if (o98Var2 != null) {
                    o98Var2.a();
                }
                storyItem.dialogId = t98Var.r1;
                storyItem.messageId = storyItem.id;
                a77 a77Var3 = new a77(t98Var.s2, storyItem);
                a77Var3.r0(false);
                jgbVar.L(new n98(chat.id, a77Var3, false));
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                TLRPC.EmojiStatus emojiStatus = (TLRPC.EmojiStatus) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                ps1 ps1Var = (ps1) this.b;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.J2(emojiStatus, user, ps1Var);
                break;
            case 15:
                sx8 sx8Var = (sx8) this.c;
                v0b v0bVar = (v0b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                fgc fgcVar = (fgc) this.b;
                ArrayList i8 = v0bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 >= i8.size()) {
                        savedStarGift = null;
                    } else if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == sx8Var.l1) {
                        savedStarGift = (TL_stars.SavedStarGift) i8.get(i9);
                        i = i9;
                    } else {
                        i9++;
                    }
                }
                if (savedStarGift != null) {
                    savedStarGift.pinned_to_top = false;
                    i8.set(i, savedStarGift2);
                    savedStarGift2.pinned_to_top = true;
                    ArrayList arrayList4 = v0bVar.l;
                    arrayList4.removeAll(i8);
                    if (v0bVar.e && !v0bVar.c) {
                        Collections.sort(arrayList4, new ara((byte) 3));
                    }
                    arrayList4.addAll(0, i8);
                    lq7.f(v0bVar.a).k(lq7.H3, Long.valueOf(v0bVar.b), v0bVar);
                    v0bVar.p();
                    sx8Var.dismiss();
                    ((e31) fgcVar.run()).I(R.raw.ic_pin, xd6.a0(null, null, 2131749981, sya.u1(savedStarGift2.gift)), xd6.a0(null, null, 2131749982, sya.u1(savedStarGift.gift))).j();
                    break;
                }
                break;
            case 16:
                zf5 zf5Var = (zf5) this.c;
                y0 y0Var = (y0) this.d;
                jw5 J = jw5.J(zf5Var.c, (trb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(hl.M(12.0f), hl.M(-32.0f));
                y0Var.a(J);
                break;
            case 17:
                ((VideoAds) this.c).lambda$show$7((jw5) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                break;
            case 18:
                Activity activity = (Activity) this.c;
                trb trbVar4 = (trb) this.d;
                nnc nncVar = (nnc) this.e;
                nx0 nx0Var4 = (nx0) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar4, activity);
                alertDialog$Builder.a.S = xd6.M0(2131742781, null);
                alertDialog$Builder.a.U = xd6.M0(2131742782, null);
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.j(xd6.M0(2131751555, null), new r0a(nncVar, nx0Var4, b));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 19:
                d51 d51Var2 = (d51) this.c;
                ngc ngcVar = (ngc) this.d;
                nx0 nx0Var5 = (nx0) this.e;
                trb trbVar5 = (trb) this.b;
                d51Var2.setLoading(true);
                ngcVar.a(new otc(d51Var2, nx0Var5, trbVar5, b3));
                break;
            case 20:
                rxc rxcVar = (rxc) this.c;
                trb trbVar6 = (trb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                trb trbVar7 = rxcVar.a;
                if (!TextUtils.isEmpty(rxcVar.s) && rxcVar.r != null) {
                    id[] idVarArr = new id[1];
                    LinearLayout linearLayout = new LinearLayout(rxcVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
                    TLRPC.User user2 = rxcVar.r;
                    if (user2 != null) {
                        String l = jfc.l(user2);
                        f4 = 12.0f;
                        f3 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(rxcVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
                        de0 de0Var = new de0(rxcVar.getContext());
                        de0Var.setRoundRadius(hl.M(15.0f));
                        rb0 rb0Var = new rb0((trb) null);
                        rb0Var.q(rxcVar.r);
                        de0Var.g(rxcVar.r, rb0Var);
                        linearLayout2.addView(de0Var, rwe.r(30, 30, 16));
                        TextView textView = new TextView(rxcVar.getContext());
                        int i10 = xrb.G6;
                        vsb.X(textView, i10, trbVar6);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(xd6.a0(null, null, 2131742514, l));
                        textView.setTypeface(hl.o());
                        textView.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
                        linearLayout2.addView(textView, rwe.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, rwe.r(-1, -2, 55));
                        v86 v86Var = new v86(rxcVar.getContext(), null);
                        vsb.X(v86Var, i10, trbVar6);
                        vsb.G(v86Var, xrb.Xc, trbVar6);
                        v86Var.setTextSize(1, 16.0f);
                        v86Var.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
                        v86Var.setText(hl.O2(xd6.a0(null, null, 2131742842, jfc.r(rxcVar.r)), -1, 0, new nnc(idVarArr, runnable, (byte) 29), null));
                        linearLayout.addView(v86Var, rwe.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f3 = 4.0f;
                        f4 = 12.0f;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(rxcVar.getContext());
                    frameLayout2.setPadding(hl.M(f3), 0, hl.M(f3), 0);
                    TextView textView2 = new TextView(rxcVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    vsb.X(textView2, xrb.G6, trbVar6);
                    textView2.setText(hxc.Z(rxcVar.s));
                    textView2.setPadding(hl.M(10.0f), hl.M(f4), hl.M(10.0f), hl.M(f4));
                    textView2.setTypeface(hl.o1("fonts/rmono.ttf"));
                    int i11 = xrb.a7;
                    int v0 = xrb.v0(i11, trbVar7);
                    int v02 = xrb.v0(i11, trbVar7);
                    int i12 = xrb.i6;
                    hf0 Z = xrb.Z(v0, xrb.v(v02, xrb.v0(i12, trbVar7)), 10, 10);
                    rsb M = vsb.M(i11);
                    rsb p = vsb.p(i11, i12);
                    textView2.setBackground(Z);
                    vsb.j(textView2, Z, M, p, trbVar6);
                    textView2.setGravity(17);
                    frameLayout2.addView(textView2, rwe.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout2, rwe.t(-1, -2, 55, 0, 14, 0, 0));
                    c3f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new dy4(rxcVar, idVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, trbVar6, rxcVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(xd6.M0(2131747550, null), null);
                    idVarArr[0] = alertDialog$Builder2.o();
                    break;
                }
                break;
            default:
                d51 d51Var3 = (d51) this.c;
                wu9 wu9Var = (wu9) this.d;
                wn7 wn7Var = (wn7) this.e;
                trb trbVar8 = (trb) this.b;
                if (!d51Var3.R) {
                    d51Var3.setLoading(true);
                    wu9Var.a(new jp7((Object) d51Var3, (Object) wn7Var, (Object) trbVar8, (byte) 19));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cg(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
