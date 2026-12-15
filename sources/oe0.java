// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class oe0 {
    public static void a(gw1 gw1Var, int i, TLRPC.Chat chat, TLRPC.User user, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2, int i3) {
        fr5 parentLayout;
        if ((chat == null && user == null) || (parentLayout = gw1Var.getParentLayout()) == null) {
            return;
        }
        if (parentLayout.getPulledDialogs() == null) {
            parentLayout.setPulledDialogs(new ArrayList());
        }
        for (ne0 ne0Var : parentLayout.getPulledDialogs()) {
            if (tL_forumTopic != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = ne0Var.e;
                if (tL_forumTopic2 != null && tL_forumTopic2.id == tL_forumTopic.id) {
                    return;
                }
            } else if (ne0Var.f == j) {
                return;
            }
        }
        ne0 ne0Var2 = new ne0();
        ne0Var2.a = gw1.class;
        ne0Var2.b = i;
        ne0Var2.f = j;
        ne0Var2.h = i3;
        ne0Var2.g = i2;
        ne0Var2.c = chat;
        ne0Var2.d = user;
        ne0Var2.e = tL_forumTopic;
        parentLayout.getPulledDialogs().add(ne0Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0481 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v12, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.view.View, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r2v25, types: [android.view.View, mf0] */
    /* JADX WARN: Type inference failed for: r8v14, types: [android.graphics.drawable.BitmapDrawable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static o8 b(e eVar, View view, long j, long j2, yxb yxbVar) {
        long j3;
        int i;
        ArrayList arrayList;
        fr5 fr5Var;
        boolean z;
        int i2;
        boolean z2;
        TLRPC.Chat chat;
        TLRPC.User user;
        long a;
        Class cls;
        TLRPC.User user2;
        int i3;
        int i4;
        List list;
        fr5 fr5Var2;
        fr5 fr5Var3;
        long j4;
        int i5;
        int i6;
        ArrayList arrayList2;
        float f;
        int M;
        Class<gw1> cls2;
        boolean z3;
        Class<gw1> cls3;
        TLRPC.TL_forumTopic tL_forumTopic;
        boolean z4;
        boolean z5;
        boolean z6;
        Drawable drawable;
        String str;
        ?? r8;
        int i7;
        fr5 parentLayout = eVar.getParentLayout();
        Activity parentActivity = eVar.getParentActivity();
        View fragmentView = eVar.getFragmentView();
        if (parentLayout == null || parentActivity == null || fragmentView == null) {
            return null;
        }
        Class<gw1> cls4 = gw1.class;
        boolean z7 = true;
        if (j2 == 0 || bf2.o0(eVar.getCurrentAccount(), j)) {
            j3 = 0;
            i = 2;
            arrayList = new ArrayList();
            fr5 parentLayout2 = eVar.getParentLayout();
            if (parentLayout2 != null) {
                List fragmentStack = parentLayout2.getFragmentStack();
                List pulledDialogs = parentLayout2.getPulledDialogs();
                if (fragmentStack != null) {
                    int size = fragmentStack.size();
                    int i8 = 0;
                    while (i8 < size) {
                        e eVar2 = (e) fragmentStack.get(i8);
                        if (eVar2 instanceof gw1) {
                            gw1 gw1Var = (gw1) eVar2;
                            if (gw1Var.g4 != 0) {
                                z2 = z7;
                                list = fragmentStack;
                                fr5Var2 = parentLayout;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = fr5Var2;
                                size = i5;
                                z7 = z2;
                            } else if (gw1Var.Y7()) {
                                list = fragmentStack;
                                fr5Var2 = parentLayout;
                                z2 = z7;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = fr5Var2;
                                size = i5;
                                z7 = z2;
                            } else {
                                chat = gw1Var.e;
                                user2 = gw1Var.h();
                                a = gw1Var.a();
                                z2 = z7;
                                i3 = gw1Var.Wa;
                                i4 = gw1Var.Xa;
                                cls = cls4;
                                list = fragmentStack;
                                fr5Var3 = parentLayout;
                                j4 = a;
                                if (j4 != j || (j == 0 && rlc.D(user2))) {
                                    fr5Var2 = fr5Var3;
                                    i5 = size;
                                    i8++;
                                    fragmentStack = list;
                                    parentLayout = fr5Var2;
                                    size = i5;
                                    z7 = z2;
                                } else {
                                    fr5Var2 = fr5Var3;
                                    i5 = size;
                                    while (true) {
                                        if (i6 < arrayList.size()) {
                                            i6 = ((ne0) arrayList.get(i6)).f != j4 ? i6 + 1 : 0;
                                        } else {
                                            ne0 ne0Var = new ne0();
                                            ne0Var.a = cls;
                                            ne0Var.b = i8;
                                            ne0Var.c = chat;
                                            ne0Var.d = user2;
                                            ne0Var.f = j4;
                                            ne0Var.g = i3;
                                            ne0Var.h = i4;
                                            if (chat != null || user2 != null) {
                                                arrayList.add(ne0Var);
                                            }
                                        }
                                    }
                                    i8++;
                                    fragmentStack = list;
                                    parentLayout = fr5Var2;
                                    size = i5;
                                    z7 = z2;
                                }
                            }
                        } else {
                            z2 = z7;
                            if (eVar2 instanceof ProfileActivity) {
                                ProfileActivity profileActivity = (ProfileActivity) eVar2;
                                chat = profileActivity.F2;
                                try {
                                    user = profileActivity.w2.user;
                                } catch (Exception unused) {
                                    user = null;
                                }
                                a = profileActivity.a();
                                cls = ProfileActivity.class;
                                user2 = user;
                                i3 = 0;
                                i4 = 0;
                                list = fragmentStack;
                                fr5Var3 = parentLayout;
                                j4 = a;
                                if (j4 != j) {
                                }
                                fr5Var2 = fr5Var3;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = fr5Var2;
                                size = i5;
                                z7 = z2;
                            }
                            list = fragmentStack;
                            fr5Var2 = parentLayout;
                            i5 = size;
                            i8++;
                            fragmentStack = list;
                            parentLayout = fr5Var2;
                            size = i5;
                            z7 = z2;
                        }
                    }
                }
                fr5Var = parentLayout;
                z = z7;
                if (pulledDialogs != null) {
                    for (int size2 = pulledDialogs.size() - 1; size2 >= 0; size2--) {
                        ne0 ne0Var2 = (ne0) pulledDialogs.get(size2);
                        if (ne0Var2.f != j) {
                            while (true) {
                                if (i2 >= arrayList.size()) {
                                    arrayList.add(ne0Var2);
                                    break;
                                }
                                i2 = ((ne0) arrayList.get(i2)).f != ne0Var2.f ? i2 + 1 : 0;
                            }
                        }
                    }
                }
                Collections.sort(arrayList, new wa((byte) 5));
                arrayList2 = arrayList;
                if (arrayList2.size() > 0) {
                    return null;
                }
                ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 0, yxbVar, parentActivity);
                Rect rect = new Rect();
                eVar.getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert4).mutate().getPadding(rect);
                ezb.h(cyb.A8, yxbVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                AtomicReference atomicReference = new AtomicReference();
                int size3 = arrayList2.size();
                boolean z8 = false;
                int i9 = 0;
                while (i9 < size3) {
                    boolean z9 = i9 == 0 ? z : false;
                    boolean z10 = i9 == size3 + (-1) ? z : false;
                    ne0 ne0Var3 = (ne0) arrayList2.get(i9);
                    TLRPC.Chat chat2 = ne0Var3.c;
                    TLRPC.User user3 = ne0Var3.d;
                    TLRPC.TL_forumTopic tL_forumTopic2 = ne0Var3.e;
                    ArrayList arrayList3 = arrayList2;
                    ?? frameLayout = new FrameLayout(parentActivity);
                    int i10 = size3;
                    frameLayout.setMinimumWidth(bm.M(200.0f));
                    ?? mf0Var = new mf0(parentActivity);
                    boolean z11 = z8;
                    if (chat2 != null) {
                        f = 16.0f;
                        if (chat2.forum) {
                            M = bm.M(8.0f);
                            mf0Var.setRoundRadius(M);
                            frameLayout.addView(mf0Var, h3f.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                            TextView textView = new TextView(parentActivity);
                            AtomicReference atomicReference2 = atomicReference;
                            boolean z12 = z;
                            textView.setLines(z12 ? 1 : 0);
                            int i11 = i9;
                            textView.setTextSize(z12 ? 1 : 0, f);
                            ezb.X(textView, cyb.y8, yxbVar);
                            textView.setEllipsize(TextUtils.TruncateAt.END);
                            frameLayout.addView(textView, h3f.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                            ad0 ad0Var = new ad0((yxb) null);
                            ad0Var.p = 0.8f;
                            if (tL_forumTopic2 != null) {
                            }
                            z3 = z9;
                            cls3 = cls2;
                            z5 = false;
                            z6 = true;
                            tL_forumTopic = tL_forumTopic2;
                            z4 = true;
                            frameLayout.setBackground(cyb.c0(cyb.u0(cyb.c6, yxbVar), i, -1));
                            fr5 fr5Var4 = fr5Var;
                            boolean z13 = z4;
                            atomicReference = atomicReference2;
                            frameLayout.setOnClickListener(new hi(atomicReference, ne0Var3, fr5Var4, tL_forumTopic, eVar));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, h3f.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                            if (!z5) {
                            }
                            size3 = i10;
                            i9 = i11 + 1;
                            cls4 = cls3;
                            z8 = z6;
                            i = 2;
                            arrayList2 = arrayList3;
                            z = z13 ? 1 : 0;
                            fr5Var = fr5Var4;
                        }
                    } else if (user3 == null) {
                        f = 16.0f;
                        mf0Var.setRoundRadius(0);
                        frameLayout.addView(mf0Var, h3f.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(parentActivity);
                        AtomicReference atomicReference22 = atomicReference;
                        boolean z122 = z;
                        textView2.setLines(z122 ? 1 : 0);
                        int i112 = i9;
                        textView2.setTextSize(z122 ? 1 : 0, f);
                        ezb.X(textView2, cyb.y8, yxbVar);
                        textView2.setEllipsize(TextUtils.TruncateAt.END);
                        frameLayout.addView(textView2, h3f.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                        ad0 ad0Var2 = new ad0((yxb) null);
                        ad0Var2.p = 0.8f;
                        if (tL_forumTopic2 != null) {
                            if (tL_forumTopic2.id == 1) {
                                mf0Var.setImageDrawable(os4.c(fragmentView.getContext(), 1.0f, cyb.u0(cyb.ld, yxbVar), false));
                                cls2 = cls4;
                            } else if (tL_forumTopic2.icon_emoji_id != j3) {
                                cls2 = cls4;
                                mf0Var.setAnimatedEmojiDrawable(new qm(10, eVar.getCurrentAccount(), tL_forumTopic2.icon_emoji_id));
                            } else {
                                cls2 = cls4;
                                mf0Var.setImageDrawable(os4.e(tL_forumTopic2));
                            }
                            textView2.setText(tL_forumTopic2.title);
                        } else {
                            cls2 = cls4;
                            if (chat2 != null) {
                                eVar.getCurrentAccount();
                                ad0Var2.p(chat2);
                                TLRPC.ChatPhoto chatPhoto = chat2.photo;
                                if (chatPhoto != null && (r8 = chatPhoto.strippedBitmap) != 0) {
                                    ad0Var2 = r8;
                                }
                                eVar.getCurrentAccount();
                                mf0Var.n(st5.a(1, chat2), "50_50", ad0Var2, chat2);
                                textView2.setText(chat2.title);
                            } else {
                                if (user3 != null) {
                                    TLRPC.UserProfilePhoto userProfilePhoto = user3.photo;
                                    if (userProfilePhoto == null || (drawable = userProfilePhoto.strippedBitmap) == null) {
                                        drawable = ad0Var2;
                                    }
                                    z3 = z9;
                                    cls3 = cls2;
                                    if (ne0Var3.a == cls3 && rlc.D(user3)) {
                                        str = hi6.M0(2131745541, null);
                                        ad0Var2.f(1);
                                        mf0Var.setImageDrawable(ad0Var2);
                                    } else if (rlc.B(user3)) {
                                        str = hi6.M0(2131745906, null);
                                        ad0Var2.f(12);
                                        mf0Var.setImageDrawable(ad0Var2);
                                    } else {
                                        if (rlc.z(user3)) {
                                            str = hi6.M0(2131749049, null);
                                            eVar.getCurrentAccount();
                                            ad0Var2.q(user3);
                                            tL_forumTopic = tL_forumTopic2;
                                            z4 = true;
                                            mf0Var.n(st5.l(eVar.getCurrentAccount(), 1, user3), "50_50", ad0Var2, user3);
                                        } else {
                                            tL_forumTopic = tL_forumTopic2;
                                            z4 = true;
                                            String r = rlc.r(user3);
                                            eVar.getCurrentAccount();
                                            ad0Var2.q(user3);
                                            mf0Var.n(st5.l(eVar.getCurrentAccount(), 1, user3), "50_50", drawable, user3);
                                            str = r;
                                        }
                                        textView2.setText(str);
                                        z6 = z4;
                                        z5 = false;
                                    }
                                    tL_forumTopic = tL_forumTopic2;
                                    z4 = true;
                                    textView2.setText(str);
                                    z6 = z4;
                                    z5 = false;
                                } else {
                                    z3 = z9;
                                    cls3 = cls2;
                                    tL_forumTopic = tL_forumTopic2;
                                    z4 = true;
                                    mf0Var.setImageDrawable(parentActivity.getDrawable(R.drawable.msg_viewchats).mutate());
                                    mf0Var.u(bm.M(24.0f), bm.M(24.0f));
                                    mf0Var.setColorFilter(new PorterDuffColorFilter(cyb.u0(cyb.z8, yxbVar), PorterDuff.Mode.MULTIPLY));
                                    textView2.setText(hi6.M0(2131754286, null));
                                    z5 = true;
                                    z6 = z11;
                                }
                                frameLayout.setBackground(cyb.c0(cyb.u0(cyb.c6, yxbVar), i, -1));
                                fr5 fr5Var42 = fr5Var;
                                boolean z132 = z4;
                                atomicReference = atomicReference22;
                                frameLayout.setOnClickListener(new hi(atomicReference, ne0Var3, fr5Var42, tL_forumTopic, eVar));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, h3f.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                                if (!z5) {
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    ezb.h(cyb.B8, yxbVar, frameLayout2);
                                    frameLayout2.setTag(R.id.fit_width_tag, Integer.valueOf(z132 ? 1 : 0));
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, h3f.o(-1, 8));
                                }
                                size3 = i10;
                                i9 = i112 + 1;
                                cls4 = cls3;
                                z8 = z6;
                                i = 2;
                                arrayList2 = arrayList3;
                                z = z132 ? 1 : 0;
                                fr5Var = fr5Var42;
                            }
                        }
                        z3 = z9;
                        cls3 = cls2;
                        z5 = false;
                        z6 = true;
                        tL_forumTopic = tL_forumTopic2;
                        z4 = true;
                        frameLayout.setBackground(cyb.c0(cyb.u0(cyb.c6, yxbVar), i, -1));
                        fr5 fr5Var422 = fr5Var;
                        boolean z1322 = z4;
                        atomicReference = atomicReference22;
                        frameLayout.setOnClickListener(new hi(atomicReference, ne0Var3, fr5Var422, tL_forumTopic, eVar));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, h3f.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                        if (!z5) {
                        }
                        size3 = i10;
                        i9 = i112 + 1;
                        cls4 = cls3;
                        z8 = z6;
                        i = 2;
                        arrayList2 = arrayList3;
                        z = z1322 ? 1 : 0;
                        fr5Var = fr5Var422;
                    } else {
                        f = 16.0f;
                    }
                    M = bm.M(f);
                    mf0Var.setRoundRadius(M);
                    frameLayout.addView(mf0Var, h3f.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView22 = new TextView(parentActivity);
                    AtomicReference atomicReference222 = atomicReference;
                    boolean z1222 = z;
                    textView22.setLines(z1222 ? 1 : 0);
                    int i1122 = i9;
                    textView22.setTextSize(z1222 ? 1 : 0, f);
                    ezb.X(textView22, cyb.y8, yxbVar);
                    textView22.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout.addView(textView22, h3f.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                    ad0 ad0Var22 = new ad0((yxb) null);
                    ad0Var22.p = 0.8f;
                    if (tL_forumTopic2 != null) {
                    }
                    z3 = z9;
                    cls3 = cls2;
                    z5 = false;
                    z6 = true;
                    tL_forumTopic = tL_forumTopic2;
                    z4 = true;
                    frameLayout.setBackground(cyb.c0(cyb.u0(cyb.c6, yxbVar), i, -1));
                    fr5 fr5Var4222 = fr5Var;
                    boolean z13222 = z4;
                    atomicReference = atomicReference222;
                    frameLayout.setOnClickListener(new hi(atomicReference, ne0Var3, fr5Var4222, tL_forumTopic, eVar));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, h3f.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                    if (!z5) {
                    }
                    size3 = i10;
                    i9 = i1122 + 1;
                    cls4 = cls3;
                    z8 = z6;
                    i = 2;
                    arrayList2 = arrayList3;
                    z = z13222 ? 1 : 0;
                    fr5Var = fr5Var4222;
                }
                boolean z14 = z;
                if (!z8) {
                    return null;
                }
                o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                atomicReference.set(o8Var);
                o8Var.e = z14;
                o8Var.c = (short) 220;
                o8Var.setOutsideTouchable(z14);
                o8Var.setClippingEnabled(z14);
                o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var.setFocusable(z14);
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                o8Var.setInputMethodMode(2);
                o8Var.setSoftInputMode(0);
                o8Var.getContentView().setFocusableInTouchMode(z14);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(z14);
                int M2 = bm.M(7.0f) - rect.left;
                if (bm.R1()) {
                    int[] iArr = new int[2];
                    fragmentView.getLocationInWindow(iArr);
                    M2 += iArr[0];
                }
                o8Var.showAtLocation(fragmentView, 51, M2, (view.getBottom() - rect.top) - bm.M(1.0f));
                return o8Var;
            }
        } else {
            arrayList = new ArrayList();
            fr5 parentLayout3 = eVar.getParentLayout();
            j3 = 0;
            if (parentLayout3 == null) {
                i = 2;
            } else {
                List pulledDialogs2 = parentLayout3.getPulledDialogs();
                if (pulledDialogs2 != null) {
                    i7 = -1;
                    i = 2;
                    for (int i12 = 0; i12 < pulledDialogs2.size(); i12++) {
                        ne0 ne0Var4 = (ne0) pulledDialogs2.get(i12);
                        if (ne0Var4.e != null && r5.id != j2) {
                            int i13 = ne0Var4.b;
                            if (i13 >= i7) {
                                i7 = i13;
                            }
                            arrayList.add(ne0Var4);
                        }
                    }
                } else {
                    i = 2;
                    i7 = -1;
                }
                if (parentLayout3.getFragmentStack().size() <= 1 || !(parentLayout3.getFragmentStack().get(parentLayout3.getFragmentStack().size() - 2) instanceof z9c)) {
                    ne0 ne0Var5 = new ne0();
                    arrayList.add(ne0Var5);
                    ne0Var5.b = -1;
                    ne0Var5.a = z9c.class;
                    ne0Var5.c = lj7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                } else {
                    ne0 ne0Var6 = new ne0();
                    arrayList.add(ne0Var6);
                    ne0Var6.b = i7 + 1;
                    ne0Var6.a = om3.class;
                    ne0 ne0Var7 = new ne0();
                    arrayList.add(ne0Var7);
                    ne0Var7.b = -1;
                    ne0Var7.a = z9c.class;
                    ne0Var7.c = lj7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                }
                Collections.sort(arrayList, new wa((byte) 6));
            }
        }
        fr5Var = parentLayout;
        z = true;
        arrayList2 = arrayList;
        if (arrayList2.size() > 0) {
        }
    }
}
