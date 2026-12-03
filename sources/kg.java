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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kg(y70 y70Var, Context context, int i, stb stbVar, x70 x70Var) {
        this.a = (byte) 3;
        this.c = y70Var;
        this.d = context;
        this.e = stbVar;
        this.b = x70Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        float f;
        float f2;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        float f3;
        float f4;
        byte b = 3;
        byte b2 = 2;
        Object[] objArr = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bj bjVar = (bj) this.c;
                cj cjVar = (cj) this.d;
                f09 f09Var = (f09) this.e;
                rfd rfdVar = (rfd) this.b;
                f09Var.a.n0(bjVar.getValue() + 1, (cjVar.getValue() + 1) * 60, f09Var.b);
                ((ly0) rfdVar.a).w0.run();
                break;
            case 1:
                int[] iArr = (int[]) this.c;
                yi yiVar = (yi) this.d;
                pj pjVar = (pj) this.e;
                rfd rfdVar2 = (rfd) this.b;
                pjVar.y(iArr[yiVar.getValue()], 0, true);
                ((ly0) rfdVar2.a).w0.run();
                break;
            case 2:
                int[] iArr2 = (int[]) this.c;
                ej ejVar = (ej) this.d;
                pj pjVar2 = (pj) this.e;
                rfd rfdVar3 = (rfd) this.b;
                pjVar2.y(iArr2[ejVar.getValue()] * 60, 0, true);
                ((ly0) rfdVar3.a).w0.run();
                break;
            case 3:
                y70 y70Var = (y70) this.c;
                Context context = (Context) this.d;
                stb stbVar = (stb) this.e;
                x70 x70Var = (x70) this.b;
                y70Var.m();
                rj.k(context, stbVar, new m0(x70Var, (byte) 26));
                break;
            case 4:
                lp0 lp0Var = (lp0) this.c;
                cw1 cw1Var = (cw1) this.d;
                u87 u87Var = (u87) this.e;
                String str = (String) this.b;
                cw1Var.Y9(u87Var, false, false);
                l11.t(lp0Var.getContext(), Uri.parse(str), true, false, false, null, null, false, ah7.s1(ygc.t0).n4.K2.f, false, false);
                break;
            case 5:
                String[] strArr = (String[]) this.c;
                mu0 mu0Var = (mu0) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                b61 b61Var = (b61) this.b;
                strArr[0] = mu0Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    lu0 lu0Var = (lu0) obj;
                    lu0Var.b.a(TextUtils.equals(lu0Var.a, strArr[0]), true);
                }
                b61Var.setEnabled(strArr[0] != null);
                break;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                gv0 gv0Var = (gv0) this.d;
                String[] strArr2 = (String[]) this.e;
                ly0 ly0Var = (ly0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    gv0Var.a(strArr2[0]);
                }
                ly0Var.dismiss();
                break;
            case 7:
                ly0 ly0Var2 = (ly0) this.c;
                stb stbVar2 = (stb) this.d;
                ImageView imageView = (ImageView) this.e;
                eu euVar = (eu) this.b;
                dy5 I = dy5.I(ly0Var2.c, stbVar2, imageView);
                I.b(R.drawable.menu_link_revoke, qf6.M0(2131749223, null), euVar, false);
                I.j0 = true;
                I.d0(0.0f, -pl.M(6.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                v97 v97Var = (v97) this.e;
                ua7 ua7Var = (ua7) this.b;
                int i3 = ChatActivityEnterView.Y7;
                chatActivityEnterView.o7 = !chatActivityEnterView.o7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((u87) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.o7;
                }
                v97Var.a(!chatActivityEnterView.o7, true);
                if (!arrayList2.isEmpty()) {
                    ua7Var.d((u87) arrayList2.get(0));
                }
                ua7Var.n(!chatActivityEnterView.o7);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                p87 p87Var = (p87) this.d;
                u87 u87Var2 = (u87) this.e;
                ua7 ua7Var2 = (ua7) this.b;
                int i5 = ChatActivityEnterView.Y7;
                if (p87Var != null) {
                    ArrayList arrayList3 = p87Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((u87) obj2).k.invert_media = chatActivityEnterView2.o7;
                    }
                    p87Var.a();
                } else {
                    u87Var2.k.invert_media = chatActivityEnterView2.o7;
                }
                chatActivityEnterView2.v0();
                ua7Var2.f(true);
                chatActivityEnterView2.o7 = false;
                break;
            case 10:
                x22 x22Var = (x22) this.c;
                Context context2 = (Context) this.d;
                a8 a8Var = (a8) this.e;
                stb stbVar3 = (stb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    f5b.k1(context2, chatAttachAlertPhotoLayout.getStarsPrice(), true, new hg2((Object) x22Var, (Object) a8Var, (byte) 9), stbVar3);
                    break;
                }
                break;
            case 11:
                h96 h96Var = (h96) this.c;
                Context context3 = (Context) this.d;
                ly0 ly0Var3 = (ly0) this.e;
                e eVar = (e) this.b;
                float[] fArr = h96Var.J;
                FrameLayout frameLayout = h96Var.n;
                if (h96Var.s == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context3, null);
                    if (!h96Var.y && h96Var.H) {
                        a8 a8Var2 = new a8(context3, true, false);
                        a8Var2.j(qf6.M0(2131751292, null), R.drawable.msg_edit, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, sye.o(-1, 48));
                        a8Var2.setOnClickListener(new b96(h96Var, b3));
                    }
                    a8 a8Var3 = new a8(context3, true, false);
                    a8Var3.j(qf6.M0(2131750425, null), R.drawable.msg_qrcode, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, sye.o(-1, 48));
                    a8Var3.setOnClickListener(new b96(h96Var, b2));
                    if (!h96Var.G) {
                        a8 a8Var4 = new a8(context3, false, true);
                        a8Var4.j(qf6.M0(2131745735, null), R.drawable.msg_delete, null);
                        int i7 = wtb.p7;
                        a8Var4.d(wtb.w0(null, i7, false), wtb.w0(null, i7, false));
                        a8Var4.setOnClickListener(new b96(h96Var, b));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var4, sye.o(-1, 48));
                    }
                    FrameLayout overlayContainerView = ly0Var3 == null ? eVar.getParentLayout().getOverlayContainerView() : ly0Var3.c;
                    if (overlayContainerView != null) {
                        h96.a(frameLayout, overlayContainerView, fArr);
                        float f5 = fArr[1];
                        z81 z81Var = new z81(h96Var, context3, overlayContainerView, (byte) 12);
                        gb gbVar = new gb(z81Var, (byte) 6);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(gbVar);
                        overlayContainerView.addView(z81Var, sye.c(-1.0f, -1));
                        z81Var.setAlpha(0.0f);
                        z81Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        h96Var.s = m8Var;
                        m8Var.setOnDismissListener(new tg4(h96Var, z81Var, overlayContainerView, gbVar, (byte) 1));
                        h96Var.s.setOutsideTouchable(true);
                        h96Var.s.setFocusable(true);
                        h96Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        h96Var.s.setAnimationStyle(R.style.PopupContextAnimation);
                        h96Var.s.setInputMethodMode(2);
                        h96Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new a96(h96Var, b2));
                        if (pl.Q1()) {
                            f = f5 + overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        } else {
                            f = f5;
                            f2 = 0.0f;
                        }
                        h96Var.s.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - pl.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        break;
                    }
                }
                break;
            case 12:
                bl6 bl6Var = (bl6) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.b;
                dy5 K = dy5.K(bl6Var.w, bl6Var.a);
                K.b(R.drawable.msg_help, qf6.M0(2131745192, null), new aa5(bl6Var, str2, str3, str4, (byte) 19), false);
                K.Y(5);
                K.c0();
                break;
            case 13:
                ib8 ib8Var = (ib8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                hib hibVar = (hib) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                ob8 ob8Var = ib8Var.x;
                ib8 ib8Var2 = ob8Var.n1;
                if (ib8Var2 != null) {
                    ib8Var2.a();
                }
                storyItem.dialogId = ob8Var.v1;
                storyItem.messageId = storyItem.id;
                u87 u87Var3 = new u87(ob8Var.w2, storyItem);
                u87Var3.r0(false);
                hibVar.L(new hb8(chat.id, u87Var3, false));
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                TLRPC.EmojiStatus emojiStatus = (TLRPC.EmojiStatus) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                pt1 pt1Var = (pt1) this.b;
                RectF rectF = ProfileActivity.a7;
                profileActivity.K2(emojiStatus, user, pt1Var);
                break;
            case 15:
                oz8 oz8Var = (oz8) this.c;
                t2b t2bVar = (t2b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                iic iicVar = (iic) this.b;
                ArrayList i8 = t2bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 >= i8.size()) {
                        savedStarGift = null;
                        i = -1;
                    } else if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == oz8Var.h1) {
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
                    ArrayList arrayList4 = t2bVar.l;
                    arrayList4.removeAll(i8);
                    if (t2bVar.e && !t2bVar.c) {
                        Collections.sort(arrayList4, new ysa((byte) 3));
                    }
                    arrayList4.addAll(0, i8);
                    es7.f(t2bVar.a).k(es7.H3, Long.valueOf(t2bVar.b), t2bVar);
                    t2bVar.q();
                    oz8Var.dismiss();
                    ((c41) iicVar.run()).I(R.raw.ic_pin, qf6.a0(null, null, 2131749981, q0b.o1(savedStarGift2.gift)), qf6.a0(null, null, 2131749982, q0b.o1(savedStarGift.gift))).j();
                    break;
                }
                break;
            case 16:
                sh5 sh5Var = (sh5) this.c;
                y0 y0Var = (y0) this.d;
                dy5 J = dy5.J(sh5Var.c, (stb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(pl.M(12.0f), pl.M(-32.0f));
                y0Var.a(J);
                break;
            case 17:
                ((VideoAds) this.c).lambda$show$7((dy5) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                break;
            case 18:
                Activity activity = (Activity) this.c;
                stb stbVar4 = (stb) this.d;
                jmc jmcVar = (jmc) this.e;
                ly0 ly0Var4 = (ly0) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar4, activity);
                alertDialog$Builder.a.S = qf6.M0(2131742773, null);
                alertDialog$Builder.a.U = qf6.M0(2131742774, null);
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.j(qf6.M0(2131751555, null), new k2a(jmcVar, ly0Var4, (byte) 25));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 19:
                b61 b61Var2 = (b61) this.c;
                qic qicVar = (qic) this.d;
                ly0 ly0Var5 = (ly0) this.e;
                stb stbVar5 = (stb) this.b;
                b61Var2.setLoading(true);
                qicVar.a(new ovc(b61Var2, ly0Var5, stbVar5, b3));
                break;
            case 20:
                szc szcVar = (szc) this.c;
                stb stbVar6 = (stb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                stb stbVar7 = szcVar.a;
                if (!TextUtils.isEmpty(szcVar.s) && szcVar.r != null) {
                    qd[] qdVarArr = new qd[1];
                    LinearLayout linearLayout = new LinearLayout(szcVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
                    TLRPC.User user2 = szcVar.r;
                    if (user2 != null) {
                        String l = mhc.l(user2);
                        f4 = 12.0f;
                        f3 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(szcVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                        bf0 bf0Var = new bf0(szcVar.getContext());
                        bf0Var.setRoundRadius(pl.M(15.0f));
                        pc0 pc0Var = new pc0((stb) null);
                        pc0Var.q(szcVar.r);
                        bf0Var.g(szcVar.r, pc0Var);
                        linearLayout2.addView(bf0Var, sye.r(30, 30, 16));
                        TextView textView = new TextView(szcVar.getContext());
                        int i10 = wtb.G6;
                        uub.X(textView, i10, stbVar6);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(qf6.a0(null, null, 2131742506, l));
                        textView.setTypeface(pl.o());
                        textView.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                        linearLayout2.addView(textView, sye.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, sye.r(-1, -2, 55));
                        oa6 oa6Var = new oa6(szcVar.getContext(), null);
                        uub.X(oa6Var, i10, stbVar6);
                        uub.G(oa6Var, wtb.Xc, stbVar6);
                        oa6Var.setTextSize(1, 16.0f);
                        oa6Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                        oa6Var.setText(pl.P2(qf6.a0(null, null, 2131742834, mhc.r(szcVar.r)), -1, 0, new qzc(qdVarArr, runnable, objArr == true ? 1 : 0), null));
                        linearLayout.addView(oa6Var, sye.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f3 = 4.0f;
                        f4 = 12.0f;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(szcVar.getContext());
                    frameLayout2.setPadding(pl.M(f3), 0, pl.M(f3), 0);
                    TextView textView2 = new TextView(szcVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    uub.X(textView2, wtb.G6, stbVar6);
                    textView2.setText(hzc.a0(szcVar.s));
                    textView2.setPadding(pl.M(10.0f), pl.M(f4), pl.M(10.0f), pl.M(f4));
                    textView2.setTypeface(pl.p1("fonts/rmono.ttf"));
                    int i11 = wtb.a7;
                    int v0 = wtb.v0(i11, stbVar7);
                    int v02 = wtb.v0(i11, stbVar7);
                    int i12 = wtb.i6;
                    fg0 Z = wtb.Z(v0, wtb.v(v02, wtb.v0(i12, stbVar7)), 10, 10);
                    qub M = uub.M(i11);
                    qub p = uub.p(i11, i12);
                    textView2.setBackground(Z);
                    uub.j(textView2, Z, M, p, stbVar6);
                    textView2.setGravity(17);
                    frameLayout2.addView(textView2, sye.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout2, sye.t(-1, -2, 55, 0, 14, 0, 0));
                    d5f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new vz4(szcVar, qdVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, stbVar6, szcVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(qf6.M0(2131747545, null), null);
                    qdVarArr[0] = alertDialog$Builder2.o();
                    break;
                }
                break;
            default:
                b61 b61Var3 = (b61) this.c;
                pw9 pw9Var = (pw9) this.d;
                mp7 mp7Var = (mp7) this.e;
                stb stbVar8 = (stb) this.b;
                if (!b61Var3.R) {
                    b61Var3.setLoading(true);
                    pw9Var.a(new cr7((Object) b61Var3, (Object) mp7Var, (Object) stbVar8, (byte) 19));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ kg(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
