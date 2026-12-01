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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bg(k70 k70Var, Context context, int i, ysb ysbVar, j70 j70Var) {
        this.a = (byte) 3;
        this.c = k70Var;
        this.d = context;
        this.e = ysbVar;
        this.b = j70Var;
    }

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
        byte b3 = 1;
        switch (this.a) {
            case 0:
                si siVar = (si) this.c;
                ti tiVar = (ti) this.d;
                mz8 mz8Var = (mz8) this.e;
                red redVar = (red) this.b;
                mz8Var.a.m0(siVar.getValue() + 1, (tiVar.getValue() + 1) * 60, mz8Var.b);
                ((yx0) redVar.a).w0.run();
                break;
            case 1:
                int[] iArr = (int[]) this.c;
                pi piVar = (pi) this.d;
                gj gjVar = (gj) this.e;
                red redVar2 = (red) this.b;
                gjVar.y(iArr[piVar.getValue()], 0, true);
                ((yx0) redVar2.a).w0.run();
                break;
            case 2:
                int[] iArr2 = (int[]) this.c;
                vi viVar = (vi) this.d;
                gj gjVar2 = (gj) this.e;
                red redVar3 = (red) this.b;
                gjVar2.y(iArr2[viVar.getValue()] * 60, 0, true);
                ((yx0) redVar3.a).w0.run();
                break;
            case 3:
                k70 k70Var = (k70) this.c;
                Context context = (Context) this.d;
                ysb ysbVar = (ysb) this.e;
                j70 j70Var = (j70) this.b;
                k70Var.m();
                ij.k(context, ysbVar, new m0(j70Var, (byte) 26));
                break;
            case 4:
                yo0 yo0Var = (yo0) this.c;
                ov1 ov1Var = (ov1) this.d;
                a87 a87Var = (a87) this.e;
                String str = (String) this.b;
                ov1Var.X9(a87Var, false, false);
                y01.t(yo0Var.getContext(), Uri.parse(str), true, false, false, null, null, false, fg7.s1(bgc.t0).l4.J2.f, false, false);
                break;
            case 5:
                String[] strArr = (String[]) this.c;
                zt0 zt0Var = (zt0) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                o51 o51Var = (o51) this.b;
                strArr[0] = zt0Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    yt0 yt0Var = (yt0) obj;
                    yt0Var.b.a(TextUtils.equals(yt0Var.a, strArr[0]), true);
                }
                o51Var.setEnabled(strArr[0] != null);
                break;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                tu0 tu0Var = (tu0) this.d;
                String[] strArr2 = (String[]) this.e;
                yx0 yx0Var = (yx0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    tu0Var.a(strArr2[0]);
                }
                yx0Var.dismiss();
                break;
            case 7:
                yx0 yx0Var2 = (yx0) this.c;
                ysb ysbVar2 = (ysb) this.d;
                ImageView imageView = (ImageView) this.e;
                qt qtVar = (qt) this.b;
                ix5 I = ix5.I(yx0Var2.c, ysbVar2, imageView);
                I.b(R.drawable.menu_link_revoke, ve6.M0(2131749223, null), qtVar, false);
                I.j0 = true;
                I.d0(0.0f, -gl.M(6.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                b97 b97Var = (b97) this.e;
                aa7 aa7Var = (aa7) this.b;
                int i3 = ChatActivityEnterView.X7;
                chatActivityEnterView.n7 = !chatActivityEnterView.n7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((a87) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.n7;
                }
                b97Var.a(!chatActivityEnterView.n7, true);
                if (!arrayList2.isEmpty()) {
                    aa7Var.d((a87) arrayList2.get(0));
                }
                aa7Var.n(!chatActivityEnterView.n7);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                v77 v77Var = (v77) this.d;
                a87 a87Var2 = (a87) this.e;
                aa7 aa7Var2 = (aa7) this.b;
                int i5 = ChatActivityEnterView.X7;
                if (v77Var != null) {
                    ArrayList arrayList3 = v77Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((a87) obj2).k.invert_media = chatActivityEnterView2.n7;
                    }
                    v77Var.a();
                } else {
                    a87Var2.k.invert_media = chatActivityEnterView2.n7;
                }
                chatActivityEnterView2.w0();
                aa7Var2.f(true);
                chatActivityEnterView2.n7 = false;
                break;
            case 10:
                j22 j22Var = (j22) this.c;
                Context context2 = (Context) this.d;
                a8 a8Var = (a8) this.e;
                ysb ysbVar3 = (ysb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    l4b.j1(context2, chatAttachAlertPhotoLayout.getStarsPrice(), true, new tf2((Object) j22Var, (Object) a8Var, (byte) 9), ysbVar3);
                    break;
                }
                break;
            case 11:
                m86 m86Var = (m86) this.c;
                Context context3 = (Context) this.d;
                yx0 yx0Var3 = (yx0) this.e;
                e eVar = (e) this.b;
                float[] fArr = m86Var.J;
                FrameLayout frameLayout = m86Var.n;
                if (m86Var.s == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context3, null);
                    if (!m86Var.y && m86Var.H) {
                        a8 a8Var2 = new a8(context3, true, false);
                        a8Var2.j(ve6.M0(2131751292, null), R.drawable.msg_edit, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, uxe.o(-1, 48));
                        a8Var2.setOnClickListener(new g86(m86Var, b3));
                    }
                    a8 a8Var3 = new a8(context3, true, false);
                    a8Var3.j(ve6.M0(2131750425, null), R.drawable.msg_qrcode, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, uxe.o(-1, 48));
                    a8Var3.setOnClickListener(new g86(m86Var, b2));
                    if (!m86Var.G) {
                        a8 a8Var4 = new a8(context3, false, true);
                        a8Var4.j(ve6.M0(2131745742, null), R.drawable.msg_delete, null);
                        int i7 = ctb.p7;
                        a8Var4.d(ctb.w0(null, i7, false), ctb.w0(null, i7, false));
                        a8Var4.setOnClickListener(new g86(m86Var, b));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var4, uxe.o(-1, 48));
                    }
                    FrameLayout overlayContainerView = yx0Var3 == null ? eVar.getParentLayout().getOverlayContainerView() : yx0Var3.c;
                    if (overlayContainerView != null) {
                        m86.a(frameLayout, overlayContainerView, fArr);
                        float f5 = fArr[1];
                        m81 m81Var = new m81(m86Var, context3, overlayContainerView, (byte) 12);
                        fb fbVar = new fb(m81Var, (byte) 6);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(fbVar);
                        overlayContainerView.addView(m81Var, uxe.c(-1.0f, -1));
                        m81Var.setAlpha(0.0f);
                        m81Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        m86Var.s = m8Var;
                        m8Var.setOnDismissListener(new yf4(m86Var, m81Var, overlayContainerView, fbVar, (byte) 1));
                        m86Var.s.setOutsideTouchable(true);
                        m86Var.s.setFocusable(true);
                        m86Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        m86Var.s.setAnimationStyle(R.style.PopupContextAnimation);
                        m86Var.s.setInputMethodMode(2);
                        m86Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new f86(m86Var, b2));
                        if (gl.P1()) {
                            f = f5 + overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        } else {
                            f = f5;
                            f2 = 0.0f;
                        }
                        m86Var.s.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - gl.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        break;
                    }
                }
                break;
            case 12:
                gk6 gk6Var = (gk6) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.b;
                ix5 K = ix5.K(gk6Var.w, gk6Var.a);
                K.b(R.drawable.msg_help, ve6.M0(2131745199, null), new f95(gk6Var, str2, str3, str4, (byte) 19), false);
                K.Y(5);
                K.c0();
                break;
            case 13:
                ra8 ra8Var = (ra8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                nhb nhbVar = (nhb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                xa8 xa8Var = ra8Var.x;
                ra8 ra8Var2 = xa8Var.j1;
                if (ra8Var2 != null) {
                    ra8Var2.a();
                }
                storyItem.dialogId = xa8Var.r1;
                storyItem.messageId = storyItem.id;
                a87 a87Var3 = new a87(xa8Var.s2, storyItem);
                a87Var3.r0(false);
                nhbVar.L(new qa8(chat.id, a87Var3, false));
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                TLRPC.EmojiStatus emojiStatus = (TLRPC.EmojiStatus) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                bt1 bt1Var = (bt1) this.b;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.J2(emojiStatus, user, bt1Var);
                break;
            case 15:
                vy8 vy8Var = (vy8) this.c;
                z1b z1bVar = (z1b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                khc khcVar = (khc) this.b;
                ArrayList i8 = z1bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 >= i8.size()) {
                        savedStarGift = null;
                        i = -1;
                    } else if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == vy8Var.h1) {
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
                    ArrayList arrayList4 = z1bVar.l;
                    arrayList4.removeAll(i8);
                    if (z1bVar.e && !z1bVar.c) {
                        Collections.sort(arrayList4, new esa((byte) 3));
                    }
                    arrayList4.addAll(0, i8);
                    nr7.f(z1bVar.a).k(nr7.H3, Long.valueOf(z1bVar.b), z1bVar);
                    z1bVar.p();
                    vy8Var.dismiss();
                    ((p31) khcVar.run()).I(R.raw.ic_pin, ve6.a0(null, null, 2131749981, wza.o1(savedStarGift2.gift)), ve6.a0(null, null, 2131749982, wza.o1(savedStarGift.gift))).j();
                    break;
                }
                break;
            case 16:
                xg5 xg5Var = (xg5) this.c;
                y0 y0Var = (y0) this.d;
                ix5 J = ix5.J(xg5Var.c, (ysb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(gl.M(12.0f), gl.M(-32.0f));
                y0Var.a(J);
                break;
            case 17:
                ((VideoAds) this.c).lambda$show$7((ix5) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                break;
            case 18:
                Activity activity = (Activity) this.c;
                ysb ysbVar4 = (ysb) this.d;
                roc rocVar = (roc) this.e;
                yx0 yx0Var4 = (yx0) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar4, activity);
                alertDialog$Builder.a.S = ve6.M0(2131742781, null);
                alertDialog$Builder.a.U = ve6.M0(2131742782, null);
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                alertDialog$Builder.j(ve6.M0(2131751555, null), new t1a(rocVar, yx0Var4, (byte) 25));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 19:
                o51 o51Var2 = (o51) this.c;
                shc shcVar = (shc) this.d;
                yx0 yx0Var5 = (yx0) this.e;
                ysb ysbVar5 = (ysb) this.b;
                o51Var2.setLoading(true);
                shcVar.a(new ruc(o51Var2, yx0Var5, ysbVar5, b3));
                break;
            case 20:
                vyc vycVar = (vyc) this.c;
                ysb ysbVar6 = (ysb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                ysb ysbVar7 = vycVar.a;
                if (!TextUtils.isEmpty(vycVar.s) && vycVar.r != null) {
                    hd[] hdVarArr = new hd[1];
                    LinearLayout linearLayout = new LinearLayout(vycVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                    TLRPC.User user2 = vycVar.r;
                    if (user2 != null) {
                        String l = ogc.l(user2);
                        f4 = 12.0f;
                        f3 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(vycVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                        ne0 ne0Var = new ne0(vycVar.getContext());
                        ne0Var.setRoundRadius(gl.M(15.0f));
                        bc0 bc0Var = new bc0((ysb) null);
                        bc0Var.q(vycVar.r);
                        ne0Var.g(vycVar.r, bc0Var);
                        linearLayout2.addView(ne0Var, uxe.r(30, 30, 16));
                        TextView textView = new TextView(vycVar.getContext());
                        int i10 = ctb.G6;
                        aub.X(textView, i10, ysbVar6);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(ve6.a0(null, null, 2131742514, l));
                        textView.setTypeface(gl.o());
                        textView.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                        linearLayout2.addView(textView, uxe.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, uxe.r(-1, -2, 55));
                        t96 t96Var = new t96(vycVar.getContext(), null);
                        aub.X(t96Var, i10, ysbVar6);
                        aub.G(t96Var, ctb.Xc, ysbVar6);
                        t96Var.setTextSize(1, 16.0f);
                        t96Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                        t96Var.setText(gl.O2(ve6.a0(null, null, 2131742842, ogc.r(vycVar.r)), -1, 0, new roc(hdVarArr, runnable, (byte) 29), null));
                        linearLayout.addView(t96Var, uxe.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f3 = 4.0f;
                        f4 = 12.0f;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(vycVar.getContext());
                    frameLayout2.setPadding(gl.M(f3), 0, gl.M(f3), 0);
                    TextView textView2 = new TextView(vycVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    aub.X(textView2, ctb.G6, ysbVar6);
                    textView2.setText(lyc.Z(vycVar.s));
                    textView2.setPadding(gl.M(10.0f), gl.M(f4), gl.M(10.0f), gl.M(f4));
                    textView2.setTypeface(gl.o1("fonts/rmono.ttf"));
                    int i11 = ctb.a7;
                    int v0 = ctb.v0(i11, ysbVar7);
                    int v02 = ctb.v0(i11, ysbVar7);
                    int i12 = ctb.i6;
                    rf0 Z = ctb.Z(v0, ctb.v(v02, ctb.v0(i12, ysbVar7)), 10, 10);
                    wtb M = aub.M(i11);
                    wtb p = aub.p(i11, i12);
                    textView2.setBackground(Z);
                    aub.j(textView2, Z, M, p, ysbVar6);
                    textView2.setGravity(17);
                    frameLayout2.addView(textView2, uxe.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout2, uxe.t(-1, -2, 55, 0, 14, 0, 0));
                    f4f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new az4(vycVar, hdVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ysbVar6, vycVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(ve6.M0(2131747550, null), null);
                    hdVarArr[0] = alertDialog$Builder2.o();
                    break;
                }
                break;
            default:
                o51 o51Var3 = (o51) this.c;
                yv9 yv9Var = (yv9) this.d;
                wo7 wo7Var = (wo7) this.e;
                ysb ysbVar8 = (ysb) this.b;
                if (!o51Var3.R) {
                    o51Var3.setLoading(true);
                    yv9Var.a(new lq7((Object) o51Var3, (Object) wo7Var, (Object) ysbVar8, (byte) 19));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ bg(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
