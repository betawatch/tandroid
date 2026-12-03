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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jg(x70 x70Var, Context context, int i, rtb rtbVar, w70 w70Var) {
        this.a = (byte) 3;
        this.c = x70Var;
        this.d = context;
        this.e = rtbVar;
        this.b = w70Var;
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
                aj ajVar = (aj) this.c;
                bj bjVar = (bj) this.d;
                d09 d09Var = (d09) this.e;
                rfd rfdVar = (rfd) this.b;
                d09Var.a.n0(ajVar.getValue() + 1, (bjVar.getValue() + 1) * 60, d09Var.b);
                ((ky0) rfdVar.a).w0.run();
                break;
            case 1:
                int[] iArr = (int[]) this.c;
                xi xiVar = (xi) this.d;
                oj ojVar = (oj) this.e;
                rfd rfdVar2 = (rfd) this.b;
                ojVar.y(iArr[xiVar.getValue()], 0, true);
                ((ky0) rfdVar2.a).w0.run();
                break;
            case 2:
                int[] iArr2 = (int[]) this.c;
                dj djVar = (dj) this.d;
                oj ojVar2 = (oj) this.e;
                rfd rfdVar3 = (rfd) this.b;
                ojVar2.y(iArr2[djVar.getValue()] * 60, 0, true);
                ((ky0) rfdVar3.a).w0.run();
                break;
            case 3:
                x70 x70Var = (x70) this.c;
                Context context = (Context) this.d;
                rtb rtbVar = (rtb) this.e;
                w70 w70Var = (w70) this.b;
                x70Var.m();
                qj.k(context, rtbVar, new m0(w70Var, (byte) 26));
                break;
            case 4:
                kp0 kp0Var = (kp0) this.c;
                bw1 bw1Var = (bw1) this.d;
                s87 s87Var = (s87) this.e;
                String str = (String) this.b;
                bw1Var.Y9(s87Var, false, false);
                k11.t(kp0Var.getContext(), Uri.parse(str), true, false, false, null, null, false, yg7.s1(xgc.t0).l4.K2.f, false, false);
                break;
            case 5:
                String[] strArr = (String[]) this.c;
                lu0 lu0Var = (lu0) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                a61 a61Var = (a61) this.b;
                strArr[0] = lu0Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ku0 ku0Var = (ku0) obj;
                    ku0Var.b.a(TextUtils.equals(ku0Var.a, strArr[0]), true);
                }
                a61Var.setEnabled(strArr[0] != null);
                break;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                fv0 fv0Var = (fv0) this.d;
                String[] strArr2 = (String[]) this.e;
                ky0 ky0Var = (ky0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    fv0Var.a(strArr2[0]);
                }
                ky0Var.dismiss();
                break;
            case 7:
                ky0 ky0Var2 = (ky0) this.c;
                rtb rtbVar2 = (rtb) this.d;
                ImageView imageView = (ImageView) this.e;
                du duVar = (du) this.b;
                by5 I = by5.I(ky0Var2.c, rtbVar2, imageView);
                I.b(R.drawable.menu_link_revoke, of6.M0(2131749223, null), duVar, false);
                I.j0 = true;
                I.d0(0.0f, -ol.M(6.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                t97 t97Var = (t97) this.e;
                sa7 sa7Var = (sa7) this.b;
                int i3 = ChatActivityEnterView.Y7;
                chatActivityEnterView.o7 = !chatActivityEnterView.o7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((s87) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.o7;
                }
                t97Var.a(!chatActivityEnterView.o7, true);
                if (!arrayList2.isEmpty()) {
                    sa7Var.d((s87) arrayList2.get(0));
                }
                sa7Var.n(!chatActivityEnterView.o7);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                n87 n87Var = (n87) this.d;
                s87 s87Var2 = (s87) this.e;
                sa7 sa7Var2 = (sa7) this.b;
                int i5 = ChatActivityEnterView.Y7;
                if (n87Var != null) {
                    ArrayList arrayList3 = n87Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((s87) obj2).k.invert_media = chatActivityEnterView2.o7;
                    }
                    n87Var.a();
                } else {
                    s87Var2.k.invert_media = chatActivityEnterView2.o7;
                }
                chatActivityEnterView2.w0();
                sa7Var2.f(true);
                chatActivityEnterView2.o7 = false;
                break;
            case 10:
                w22 w22Var = (w22) this.c;
                Context context2 = (Context) this.d;
                a8 a8Var = (a8) this.e;
                rtb rtbVar3 = (rtb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    e5b.k1(context2, chatAttachAlertPhotoLayout.getStarsPrice(), true, new gg2((Object) w22Var, (Object) a8Var, (byte) 9), rtbVar3);
                    break;
                }
                break;
            case 11:
                f96 f96Var = (f96) this.c;
                Context context3 = (Context) this.d;
                ky0 ky0Var3 = (ky0) this.e;
                e eVar = (e) this.b;
                float[] fArr = f96Var.J;
                FrameLayout frameLayout = f96Var.n;
                if (f96Var.s == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context3, null);
                    if (!f96Var.y && f96Var.H) {
                        a8 a8Var2 = new a8(context3, true, false);
                        a8Var2.j(of6.M0(2131751292, null), R.drawable.msg_edit, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, sye.o(-1, 48));
                        a8Var2.setOnClickListener(new z86(f96Var, b3));
                    }
                    a8 a8Var3 = new a8(context3, true, false);
                    a8Var3.j(of6.M0(2131750425, null), R.drawable.msg_qrcode, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, sye.o(-1, 48));
                    a8Var3.setOnClickListener(new z86(f96Var, b2));
                    if (!f96Var.G) {
                        a8 a8Var4 = new a8(context3, false, true);
                        a8Var4.j(of6.M0(2131745737, null), R.drawable.msg_delete, null);
                        int i7 = wtb.p7;
                        a8Var4.d(wtb.w0(null, i7, false), wtb.w0(null, i7, false));
                        a8Var4.setOnClickListener(new z86(f96Var, b));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var4, sye.o(-1, 48));
                    }
                    FrameLayout overlayContainerView = ky0Var3 == null ? eVar.getParentLayout().getOverlayContainerView() : ky0Var3.c;
                    if (overlayContainerView != null) {
                        f96.a(frameLayout, overlayContainerView, fArr);
                        float f5 = fArr[1];
                        y81 y81Var = new y81(f96Var, context3, overlayContainerView, (byte) 12);
                        gb gbVar = new gb(y81Var, (byte) 6);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(gbVar);
                        overlayContainerView.addView(y81Var, sye.c(-1.0f, -1));
                        y81Var.setAlpha(0.0f);
                        y81Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        f96Var.s = m8Var;
                        m8Var.setOnDismissListener(new sg4(f96Var, y81Var, overlayContainerView, gbVar, (byte) 1));
                        f96Var.s.setOutsideTouchable(true);
                        f96Var.s.setFocusable(true);
                        f96Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        f96Var.s.setAnimationStyle(R.style.PopupContextAnimation);
                        f96Var.s.setInputMethodMode(2);
                        f96Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new y86(f96Var, b2));
                        if (ol.P1()) {
                            f = f5 + overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        } else {
                            f = f5;
                            f2 = 0.0f;
                        }
                        f96Var.s.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - ol.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        break;
                    }
                }
                break;
            case 12:
                zk6 zk6Var = (zk6) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.b;
                by5 K = by5.K(zk6Var.w, zk6Var.a);
                K.b(R.drawable.msg_help, of6.M0(2131745194, null), new y95(zk6Var, str2, str3, str4, (byte) 19), false);
                K.Y(5);
                K.c0();
                break;
            case 13:
                hb8 hb8Var = (hb8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                gib gibVar = (gib) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                nb8 nb8Var = hb8Var.x;
                hb8 hb8Var2 = nb8Var.n1;
                if (hb8Var2 != null) {
                    hb8Var2.a();
                }
                storyItem.dialogId = nb8Var.v1;
                storyItem.messageId = storyItem.id;
                s87 s87Var3 = new s87(nb8Var.w2, storyItem);
                s87Var3.r0(false);
                gibVar.L(new gb8(chat.id, s87Var3, false));
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                TLRPC.EmojiStatus emojiStatus = (TLRPC.EmojiStatus) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                ot1 ot1Var = (ot1) this.b;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.K2(emojiStatus, user, ot1Var);
                break;
            case 15:
                mz8 mz8Var = (mz8) this.c;
                s2b s2bVar = (s2b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                hic hicVar = (hic) this.b;
                ArrayList i8 = s2bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 >= i8.size()) {
                        savedStarGift = null;
                        i = -1;
                    } else if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == mz8Var.h1) {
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
                    ArrayList arrayList4 = s2bVar.l;
                    arrayList4.removeAll(i8);
                    if (s2bVar.e && !s2bVar.c) {
                        Collections.sort(arrayList4, new xsa((byte) 3));
                    }
                    arrayList4.addAll(0, i8);
                    ds7.f(s2bVar.a).k(ds7.H3, Long.valueOf(s2bVar.b), s2bVar);
                    s2bVar.p();
                    mz8Var.dismiss();
                    ((b41) hicVar.run()).I(R.raw.ic_pin, of6.a0(null, null, 2131749981, p0b.o1(savedStarGift2.gift)), of6.a0(null, null, 2131749982, p0b.o1(savedStarGift.gift))).j();
                    break;
                }
                break;
            case 16:
                qh5 qh5Var = (qh5) this.c;
                y0 y0Var = (y0) this.d;
                by5 J = by5.J(qh5Var.c, (rtb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(ol.M(12.0f), ol.M(-32.0f));
                y0Var.a(J);
                break;
            case 17:
                ((VideoAds) this.c).lambda$show$7((by5) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                break;
            case 18:
                Activity activity = (Activity) this.c;
                rtb rtbVar4 = (rtb) this.d;
                imc imcVar = (imc) this.e;
                ky0 ky0Var4 = (ky0) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar4, activity);
                alertDialog$Builder.a.S = of6.M0(2131742775, null);
                alertDialog$Builder.a.U = of6.M0(2131742776, null);
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                alertDialog$Builder.j(of6.M0(2131751555, null), new j2a(imcVar, ky0Var4, (byte) 25));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 19:
                a61 a61Var2 = (a61) this.c;
                pic picVar = (pic) this.d;
                ky0 ky0Var5 = (ky0) this.e;
                rtb rtbVar5 = (rtb) this.b;
                a61Var2.setLoading(true);
                picVar.a(new nvc(a61Var2, ky0Var5, rtbVar5, b3));
                break;
            case 20:
                rzc rzcVar = (rzc) this.c;
                rtb rtbVar6 = (rtb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                rtb rtbVar7 = rzcVar.a;
                if (!TextUtils.isEmpty(rzcVar.s) && rzcVar.r != null) {
                    pd[] pdVarArr = new pd[1];
                    LinearLayout linearLayout = new LinearLayout(rzcVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
                    TLRPC.User user2 = rzcVar.r;
                    if (user2 != null) {
                        String l = lhc.l(user2);
                        f4 = 12.0f;
                        f3 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(rzcVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                        af0 af0Var = new af0(rzcVar.getContext());
                        af0Var.setRoundRadius(ol.M(15.0f));
                        oc0 oc0Var = new oc0((rtb) null);
                        oc0Var.q(rzcVar.r);
                        af0Var.g(rzcVar.r, oc0Var);
                        linearLayout2.addView(af0Var, sye.r(30, 30, 16));
                        TextView textView = new TextView(rzcVar.getContext());
                        int i10 = wtb.G6;
                        uub.X(textView, i10, rtbVar6);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(of6.a0(null, null, 2131742508, l));
                        textView.setTypeface(ol.o());
                        textView.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                        linearLayout2.addView(textView, sye.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, sye.r(-1, -2, 55));
                        ma6 ma6Var = new ma6(rzcVar.getContext(), null);
                        uub.X(ma6Var, i10, rtbVar6);
                        uub.G(ma6Var, wtb.Xc, rtbVar6);
                        ma6Var.setTextSize(1, 16.0f);
                        ma6Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                        ma6Var.setText(ol.O2(of6.a0(null, null, 2131742836, lhc.r(rzcVar.r)), -1, 0, new pzc(pdVarArr, runnable, objArr == true ? 1 : 0), null));
                        linearLayout.addView(ma6Var, sye.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f3 = 4.0f;
                        f4 = 12.0f;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(rzcVar.getContext());
                    frameLayout2.setPadding(ol.M(f3), 0, ol.M(f3), 0);
                    TextView textView2 = new TextView(rzcVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    uub.X(textView2, wtb.G6, rtbVar6);
                    textView2.setText(gzc.a0(rzcVar.s));
                    textView2.setPadding(ol.M(10.0f), ol.M(f4), ol.M(10.0f), ol.M(f4));
                    textView2.setTypeface(ol.o1("fonts/rmono.ttf"));
                    int i11 = wtb.a7;
                    int v0 = wtb.v0(i11, rtbVar7);
                    int v02 = wtb.v0(i11, rtbVar7);
                    int i12 = wtb.i6;
                    eg0 Z = wtb.Z(v0, wtb.v(v02, wtb.v0(i12, rtbVar7)), 10, 10);
                    qub M = uub.M(i11);
                    qub p = uub.p(i11, i12);
                    textView2.setBackground(Z);
                    uub.j(textView2, Z, M, p, rtbVar6);
                    textView2.setGravity(17);
                    frameLayout2.addView(textView2, sye.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout2, sye.t(-1, -2, 55, 0, 14, 0, 0));
                    d5f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new tz4(rzcVar, pdVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, rtbVar6, rzcVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(of6.M0(2131747545, null), null);
                    pdVarArr[0] = alertDialog$Builder2.o();
                    break;
                }
                break;
            default:
                a61 a61Var3 = (a61) this.c;
                ow9 ow9Var = (ow9) this.d;
                lp7 lp7Var = (lp7) this.e;
                rtb rtbVar8 = (rtb) this.b;
                if (!a61Var3.R) {
                    a61Var3.setLoading(true);
                    ow9Var.a(new br7((Object) a61Var3, (Object) lp7Var, (Object) rtbVar8, (byte) 19));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jg(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
