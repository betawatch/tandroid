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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class ne0 {
    public static void a(kw1 kw1Var, int i, TLRPC.Chat chat, TLRPC.User user, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2, int i3) {
        jq5 parentLayout;
        if ((chat == null && user == null) || (parentLayout = kw1Var.getParentLayout()) == null) {
            return;
        }
        if (parentLayout.getPulledDialogs() == null) {
            parentLayout.setPulledDialogs(new ArrayList());
        }
        for (me0 me0Var : parentLayout.getPulledDialogs()) {
            if (tL_forumTopic != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = me0Var.e;
                if (tL_forumTopic2 != null && tL_forumTopic2.id == tL_forumTopic.id) {
                    return;
                }
            } else if (me0Var.f == j) {
                return;
            }
        }
        me0 me0Var2 = new me0();
        me0Var2.a = kw1.class;
        me0Var2.b = i;
        me0Var2.f = j;
        me0Var2.h = i3;
        me0Var2.g = i2;
        me0Var2.c = chat;
        me0Var2.d = user;
        me0Var2.e = tL_forumTopic;
        parentLayout.getPulledDialogs().add(me0Var2);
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
    /* JADX WARN: Type inference failed for: r2v25, types: [android.view.View, lf0] */
    /* JADX WARN: Type inference failed for: r8v14, types: [android.graphics.drawable.BitmapDrawable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static o8 b(e eVar, View view, long j, long j2, iwb iwbVar) {
        long j3;
        int i;
        ArrayList arrayList;
        jq5 jq5Var;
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
        jq5 jq5Var2;
        jq5 jq5Var3;
        long j4;
        int i5;
        int i6;
        ArrayList arrayList2;
        float f;
        int M;
        Class<kw1> cls2;
        boolean z3;
        Class<kw1> cls3;
        TLRPC.TL_forumTopic tL_forumTopic;
        boolean z4;
        boolean z5;
        boolean z6;
        Drawable drawable;
        String str;
        ?? r8;
        int i7;
        jq5 parentLayout = eVar.getParentLayout();
        Activity parentActivity = eVar.getParentActivity();
        View fragmentView = eVar.getFragmentView();
        if (parentLayout == null || parentActivity == null || fragmentView == null) {
            return null;
        }
        Class<kw1> cls4 = kw1.class;
        boolean z7 = true;
        if (j2 == 0 || we2.o0(eVar.getCurrentAccount(), j)) {
            j3 = 0;
            i = 2;
            arrayList = new ArrayList();
            jq5 parentLayout2 = eVar.getParentLayout();
            if (parentLayout2 != null) {
                List fragmentStack = parentLayout2.getFragmentStack();
                List pulledDialogs = parentLayout2.getPulledDialogs();
                if (fragmentStack != null) {
                    int size = fragmentStack.size();
                    int i8 = 0;
                    while (i8 < size) {
                        e eVar2 = (e) fragmentStack.get(i8);
                        if (eVar2 instanceof kw1) {
                            kw1 kw1Var = (kw1) eVar2;
                            if (kw1Var.g4 != 0) {
                                z2 = z7;
                                list = fragmentStack;
                                jq5Var2 = parentLayout;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = jq5Var2;
                                size = i5;
                                z7 = z2;
                            } else if (kw1Var.b8()) {
                                list = fragmentStack;
                                jq5Var2 = parentLayout;
                                z2 = z7;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = jq5Var2;
                                size = i5;
                                z7 = z2;
                            } else {
                                chat = kw1Var.e;
                                user2 = kw1Var.i();
                                a = kw1Var.a();
                                z2 = z7;
                                i3 = kw1Var.Ta;
                                i4 = kw1Var.Ua;
                                cls = cls4;
                                list = fragmentStack;
                                jq5Var3 = parentLayout;
                                j4 = a;
                                if (j4 != j || (j == 0 && bkc.D(user2))) {
                                    jq5Var2 = jq5Var3;
                                    i5 = size;
                                    i8++;
                                    fragmentStack = list;
                                    parentLayout = jq5Var2;
                                    size = i5;
                                    z7 = z2;
                                } else {
                                    jq5Var2 = jq5Var3;
                                    i5 = size;
                                    while (true) {
                                        if (i6 < arrayList.size()) {
                                            i6 = ((me0) arrayList.get(i6)).f != j4 ? i6 + 1 : 0;
                                        } else {
                                            me0 me0Var = new me0();
                                            me0Var.a = cls;
                                            me0Var.b = i8;
                                            me0Var.c = chat;
                                            me0Var.d = user2;
                                            me0Var.f = j4;
                                            me0Var.g = i3;
                                            me0Var.h = i4;
                                            if (chat != null || user2 != null) {
                                                arrayList.add(me0Var);
                                            }
                                        }
                                    }
                                    i8++;
                                    fragmentStack = list;
                                    parentLayout = jq5Var2;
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
                                jq5Var3 = parentLayout;
                                j4 = a;
                                if (j4 != j) {
                                }
                                jq5Var2 = jq5Var3;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = jq5Var2;
                                size = i5;
                                z7 = z2;
                            }
                            list = fragmentStack;
                            jq5Var2 = parentLayout;
                            i5 = size;
                            i8++;
                            fragmentStack = list;
                            parentLayout = jq5Var2;
                            size = i5;
                            z7 = z2;
                        }
                    }
                }
                jq5Var = parentLayout;
                z = z7;
                if (pulledDialogs != null) {
                    for (int size2 = pulledDialogs.size() - 1; size2 >= 0; size2--) {
                        me0 me0Var2 = (me0) pulledDialogs.get(size2);
                        if (me0Var2.f != j) {
                            while (true) {
                                if (i2 >= arrayList.size()) {
                                    arrayList.add(me0Var2);
                                    break;
                                }
                                i2 = ((me0) arrayList.get(i2)).f != me0Var2.f ? i2 + 1 : 0;
                            }
                        }
                    }
                }
                Collections.sort(arrayList, new wa((byte) 5));
                arrayList2 = arrayList;
                if (arrayList2.size() > 0) {
                    return null;
                }
                ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 0, iwbVar, parentActivity);
                Rect rect = new Rect();
                eVar.getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert4).mutate().getPadding(rect);
                lxb.h(nwb.G8, iwbVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                AtomicReference atomicReference = new AtomicReference();
                int size3 = arrayList2.size();
                boolean z8 = false;
                int i9 = 0;
                while (i9 < size3) {
                    boolean z9 = i9 == 0 ? z : false;
                    boolean z10 = i9 == size3 + (-1) ? z : false;
                    me0 me0Var3 = (me0) arrayList2.get(i9);
                    TLRPC.Chat chat2 = me0Var3.c;
                    TLRPC.User user3 = me0Var3.d;
                    TLRPC.TL_forumTopic tL_forumTopic2 = me0Var3.e;
                    ArrayList arrayList3 = arrayList2;
                    ?? frameLayout = new FrameLayout(parentActivity);
                    int i10 = size3;
                    frameLayout.setMinimumWidth(bm.M(200.0f));
                    ?? lf0Var = new lf0(parentActivity);
                    boolean z11 = z8;
                    if (chat2 != null) {
                        f = 16.0f;
                        if (chat2.forum) {
                            M = bm.M(8.0f);
                            lf0Var.setRoundRadius(M);
                            frameLayout.addView(lf0Var, k1f.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                            TextView textView = new TextView(parentActivity);
                            AtomicReference atomicReference2 = atomicReference;
                            boolean z12 = z;
                            textView.setLines(z12 ? 1 : 0);
                            int i11 = i9;
                            textView.setTextSize(z12 ? 1 : 0, f);
                            lxb.X(textView, nwb.E8, iwbVar);
                            textView.setEllipsize(TextUtils.TruncateAt.END);
                            frameLayout.addView(textView, k1f.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                            zc0 zc0Var = new zc0((iwb) null);
                            zc0Var.p = 0.8f;
                            if (tL_forumTopic2 != null) {
                            }
                            z3 = z9;
                            cls3 = cls2;
                            z5 = false;
                            z6 = true;
                            tL_forumTopic = tL_forumTopic2;
                            z4 = true;
                            frameLayout.setBackground(nwb.f0(nwb.w0(nwb.i6, iwbVar), i, -1));
                            jq5 jq5Var4 = jq5Var;
                            boolean z13 = z4;
                            atomicReference = atomicReference2;
                            frameLayout.setOnClickListener(new hi(atomicReference, me0Var3, jq5Var4, tL_forumTopic, eVar));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, k1f.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                            if (!z5) {
                            }
                            size3 = i10;
                            i9 = i11 + 1;
                            cls4 = cls3;
                            z8 = z6;
                            i = 2;
                            arrayList2 = arrayList3;
                            z = z13 ? 1 : 0;
                            jq5Var = jq5Var4;
                        }
                    } else if (user3 == null) {
                        f = 16.0f;
                        lf0Var.setRoundRadius(0);
                        frameLayout.addView(lf0Var, k1f.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(parentActivity);
                        AtomicReference atomicReference22 = atomicReference;
                        boolean z122 = z;
                        textView2.setLines(z122 ? 1 : 0);
                        int i112 = i9;
                        textView2.setTextSize(z122 ? 1 : 0, f);
                        lxb.X(textView2, nwb.E8, iwbVar);
                        textView2.setEllipsize(TextUtils.TruncateAt.END);
                        frameLayout.addView(textView2, k1f.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                        zc0 zc0Var2 = new zc0((iwb) null);
                        zc0Var2.p = 0.8f;
                        if (tL_forumTopic2 != null) {
                            if (tL_forumTopic2.id == 1) {
                                lf0Var.setImageDrawable(bs4.d(fragmentView.getContext(), 1.0f, nwb.w0(nwb.rd, iwbVar), false));
                                cls2 = cls4;
                            } else if (tL_forumTopic2.icon_emoji_id != j3) {
                                cls2 = cls4;
                                lf0Var.setAnimatedEmojiDrawable(new qm(10, eVar.getCurrentAccount(), tL_forumTopic2.icon_emoji_id));
                            } else {
                                cls2 = cls4;
                                lf0Var.setImageDrawable(bs4.f(tL_forumTopic2));
                            }
                            textView2.setText(tL_forumTopic2.title);
                        } else {
                            cls2 = cls4;
                            if (chat2 != null) {
                                eVar.getCurrentAccount();
                                zc0Var2.p(chat2);
                                TLRPC.ChatPhoto chatPhoto = chat2.photo;
                                if (chatPhoto != null && (r8 = chatPhoto.strippedBitmap) != 0) {
                                    zc0Var2 = r8;
                                }
                                eVar.getCurrentAccount();
                                lf0Var.n(ws5.a(1, chat2), "50_50", zc0Var2, chat2);
                                textView2.setText(chat2.title);
                            } else {
                                if (user3 != null) {
                                    TLRPC.UserProfilePhoto userProfilePhoto = user3.photo;
                                    if (userProfilePhoto == null || (drawable = userProfilePhoto.strippedBitmap) == null) {
                                        drawable = zc0Var2;
                                    }
                                    z3 = z9;
                                    cls3 = cls2;
                                    if (me0Var3.a == cls3 && bkc.D(user3)) {
                                        str = kh6.M0(2131745565, null);
                                        zc0Var2.f(1);
                                        lf0Var.setImageDrawable(zc0Var2);
                                    } else if (bkc.B(user3)) {
                                        str = kh6.M0(2131745930, null);
                                        zc0Var2.f(12);
                                        lf0Var.setImageDrawable(zc0Var2);
                                    } else {
                                        if (bkc.z(user3)) {
                                            str = kh6.M0(2131749066, null);
                                            eVar.getCurrentAccount();
                                            zc0Var2.q(user3);
                                            tL_forumTopic = tL_forumTopic2;
                                            z4 = true;
                                            lf0Var.n(ws5.l(eVar.getCurrentAccount(), 1, user3), "50_50", zc0Var2, user3);
                                        } else {
                                            tL_forumTopic = tL_forumTopic2;
                                            z4 = true;
                                            String r = bkc.r(user3);
                                            eVar.getCurrentAccount();
                                            zc0Var2.q(user3);
                                            lf0Var.n(ws5.l(eVar.getCurrentAccount(), 1, user3), "50_50", drawable, user3);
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
                                    lf0Var.setImageDrawable(parentActivity.getDrawable(R.drawable.msg_viewchats).mutate());
                                    lf0Var.u(bm.M(24.0f), bm.M(24.0f));
                                    lf0Var.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.F8, iwbVar), PorterDuff.Mode.MULTIPLY));
                                    textView2.setText(kh6.M0(2131754286, null));
                                    z5 = true;
                                    z6 = z11;
                                }
                                frameLayout.setBackground(nwb.f0(nwb.w0(nwb.i6, iwbVar), i, -1));
                                jq5 jq5Var42 = jq5Var;
                                boolean z132 = z4;
                                atomicReference = atomicReference22;
                                frameLayout.setOnClickListener(new hi(atomicReference, me0Var3, jq5Var42, tL_forumTopic, eVar));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, k1f.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                                if (!z5) {
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    lxb.h(nwb.H8, iwbVar, frameLayout2);
                                    frameLayout2.setTag(R.id.fit_width_tag, Integer.valueOf(z132 ? 1 : 0));
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, k1f.o(-1, 8));
                                }
                                size3 = i10;
                                i9 = i112 + 1;
                                cls4 = cls3;
                                z8 = z6;
                                i = 2;
                                arrayList2 = arrayList3;
                                z = z132 ? 1 : 0;
                                jq5Var = jq5Var42;
                            }
                        }
                        z3 = z9;
                        cls3 = cls2;
                        z5 = false;
                        z6 = true;
                        tL_forumTopic = tL_forumTopic2;
                        z4 = true;
                        frameLayout.setBackground(nwb.f0(nwb.w0(nwb.i6, iwbVar), i, -1));
                        jq5 jq5Var422 = jq5Var;
                        boolean z1322 = z4;
                        atomicReference = atomicReference22;
                        frameLayout.setOnClickListener(new hi(atomicReference, me0Var3, jq5Var422, tL_forumTopic, eVar));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, k1f.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                        if (!z5) {
                        }
                        size3 = i10;
                        i9 = i112 + 1;
                        cls4 = cls3;
                        z8 = z6;
                        i = 2;
                        arrayList2 = arrayList3;
                        z = z1322 ? 1 : 0;
                        jq5Var = jq5Var422;
                    } else {
                        f = 16.0f;
                    }
                    M = bm.M(f);
                    lf0Var.setRoundRadius(M);
                    frameLayout.addView(lf0Var, k1f.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView22 = new TextView(parentActivity);
                    AtomicReference atomicReference222 = atomicReference;
                    boolean z1222 = z;
                    textView22.setLines(z1222 ? 1 : 0);
                    int i1122 = i9;
                    textView22.setTextSize(z1222 ? 1 : 0, f);
                    lxb.X(textView22, nwb.E8, iwbVar);
                    textView22.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout.addView(textView22, k1f.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                    zc0 zc0Var22 = new zc0((iwb) null);
                    zc0Var22.p = 0.8f;
                    if (tL_forumTopic2 != null) {
                    }
                    z3 = z9;
                    cls3 = cls2;
                    z5 = false;
                    z6 = true;
                    tL_forumTopic = tL_forumTopic2;
                    z4 = true;
                    frameLayout.setBackground(nwb.f0(nwb.w0(nwb.i6, iwbVar), i, -1));
                    jq5 jq5Var4222 = jq5Var;
                    boolean z13222 = z4;
                    atomicReference = atomicReference222;
                    frameLayout.setOnClickListener(new hi(atomicReference, me0Var3, jq5Var4222, tL_forumTopic, eVar));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, k1f.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                    if (!z5) {
                    }
                    size3 = i10;
                    i9 = i1122 + 1;
                    cls4 = cls3;
                    z8 = z6;
                    i = 2;
                    arrayList2 = arrayList3;
                    z = z13222 ? 1 : 0;
                    jq5Var = jq5Var4222;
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
            jq5 parentLayout3 = eVar.getParentLayout();
            j3 = 0;
            if (parentLayout3 == null) {
                i = 2;
            } else {
                List pulledDialogs2 = parentLayout3.getPulledDialogs();
                if (pulledDialogs2 != null) {
                    i7 = -1;
                    i = 2;
                    for (int i12 = 0; i12 < pulledDialogs2.size(); i12++) {
                        me0 me0Var4 = (me0) pulledDialogs2.get(i12);
                        if (me0Var4.e != null && r5.id != j2) {
                            int i13 = me0Var4.b;
                            if (i13 >= i7) {
                                i7 = i13;
                            }
                            arrayList.add(me0Var4);
                        }
                    }
                } else {
                    i = 2;
                    i7 = -1;
                }
                if (parentLayout3.getFragmentStack().size() <= 1 || !(parentLayout3.getFragmentStack().get(parentLayout3.getFragmentStack().size() - 2) instanceof f8c)) {
                    me0 me0Var5 = new me0();
                    arrayList.add(me0Var5);
                    me0Var5.b = -1;
                    me0Var5.a = f8c.class;
                    me0Var5.c = xi7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                } else {
                    me0 me0Var6 = new me0();
                    arrayList.add(me0Var6);
                    me0Var6.b = i7 + 1;
                    me0Var6.a = bm3.class;
                    me0 me0Var7 = new me0();
                    arrayList.add(me0Var7);
                    me0Var7.b = -1;
                    me0Var7.a = f8c.class;
                    me0Var7.c = xi7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                }
                Collections.sort(arrayList, new wa((byte) 6));
            }
        }
        jq5Var = parentLayout;
        z = true;
        arrayList2 = arrayList;
        if (arrayList2.size() > 0) {
        }
    }
}
