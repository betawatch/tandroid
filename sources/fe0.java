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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class fe0 {
    public static void a(zv1 zv1Var, int i, TLRPC.Chat chat, TLRPC.User user, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2, int i3) {
        qm5 parentLayout;
        if ((chat == null && user == null) || (parentLayout = zv1Var.getParentLayout()) == null) {
            return;
        }
        if (parentLayout.getPulledDialogs() == null) {
            parentLayout.setPulledDialogs(new ArrayList());
        }
        for (ee0 ee0Var : parentLayout.getPulledDialogs()) {
            if (tL_forumTopic != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = ee0Var.e;
                if (tL_forumTopic2 != null && tL_forumTopic2.id == tL_forumTopic.id) {
                    return;
                }
            } else if (ee0Var.f == j) {
                return;
            }
        }
        ee0 ee0Var2 = new ee0();
        ee0Var2.a = zv1.class;
        ee0Var2.b = i;
        ee0Var2.f = j;
        ee0Var2.h = i3;
        ee0Var2.g = i2;
        ee0Var2.c = chat;
        ee0Var2.d = user;
        ee0Var2.e = tL_forumTopic;
        parentLayout.getPulledDialogs().add(ee0Var2);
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
    /* JADX WARN: Type inference failed for: r2v25, types: [android.view.View, df0] */
    /* JADX WARN: Type inference failed for: r8v14, types: [android.graphics.drawable.BitmapDrawable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static m8 b(e eVar, View view, long j, long j2, wqb wqbVar) {
        long j3;
        int i;
        ArrayList arrayList;
        qm5 qm5Var;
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
        qm5 qm5Var2;
        qm5 qm5Var3;
        long j4;
        int i5;
        int i6;
        ArrayList arrayList2;
        float f;
        int L;
        Class<zv1> cls2;
        boolean z3;
        Class<zv1> cls3;
        TLRPC.TL_forumTopic tL_forumTopic;
        boolean z4;
        boolean z5;
        boolean z6;
        Drawable drawable;
        String str;
        ?? r8;
        int i7;
        qm5 parentLayout = eVar.getParentLayout();
        Activity parentActivity = eVar.getParentActivity();
        View fragmentView = eVar.getFragmentView();
        if (parentLayout == null || parentActivity == null || fragmentView == null) {
            return null;
        }
        Class<zv1> cls4 = zv1.class;
        boolean z7 = true;
        if (j2 == 0 || de2.o0(eVar.getCurrentAccount(), j)) {
            j3 = 0;
            i = 2;
            arrayList = new ArrayList();
            qm5 parentLayout2 = eVar.getParentLayout();
            if (parentLayout2 != null) {
                List fragmentStack = parentLayout2.getFragmentStack();
                List pulledDialogs = parentLayout2.getPulledDialogs();
                if (fragmentStack != null) {
                    int size = fragmentStack.size();
                    int i8 = 0;
                    while (i8 < size) {
                        e eVar2 = (e) fragmentStack.get(i8);
                        if (eVar2 instanceof zv1) {
                            zv1 zv1Var = (zv1) eVar2;
                            if (zv1Var.g4 != 0) {
                                z2 = z7;
                                list = fragmentStack;
                                qm5Var2 = parentLayout;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = qm5Var2;
                                size = i5;
                                z7 = z2;
                            } else if (zv1Var.c8()) {
                                list = fragmentStack;
                                qm5Var2 = parentLayout;
                                z2 = z7;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = qm5Var2;
                                size = i5;
                                z7 = z2;
                            } else {
                                chat = zv1Var.e;
                                user2 = zv1Var.i();
                                a = zv1Var.a();
                                z2 = z7;
                                i3 = zv1Var.Sa;
                                i4 = zv1Var.Ta;
                                cls = cls4;
                                list = fragmentStack;
                                qm5Var3 = parentLayout;
                                j4 = a;
                                if (j4 != j || (j == 0 && nec.D(user2))) {
                                    qm5Var2 = qm5Var3;
                                    i5 = size;
                                    i8++;
                                    fragmentStack = list;
                                    parentLayout = qm5Var2;
                                    size = i5;
                                    z7 = z2;
                                } else {
                                    qm5Var2 = qm5Var3;
                                    i5 = size;
                                    while (true) {
                                        if (i6 < arrayList.size()) {
                                            i6 = ((ee0) arrayList.get(i6)).f != j4 ? i6 + 1 : 0;
                                        } else {
                                            ee0 ee0Var = new ee0();
                                            ee0Var.a = cls;
                                            ee0Var.b = i8;
                                            ee0Var.c = chat;
                                            ee0Var.d = user2;
                                            ee0Var.f = j4;
                                            ee0Var.g = i3;
                                            ee0Var.h = i4;
                                            if (chat != null || user2 != null) {
                                                arrayList.add(ee0Var);
                                            }
                                        }
                                    }
                                    i8++;
                                    fragmentStack = list;
                                    parentLayout = qm5Var2;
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
                                qm5Var3 = parentLayout;
                                j4 = a;
                                if (j4 != j) {
                                }
                                qm5Var2 = qm5Var3;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = qm5Var2;
                                size = i5;
                                z7 = z2;
                            }
                            list = fragmentStack;
                            qm5Var2 = parentLayout;
                            i5 = size;
                            i8++;
                            fragmentStack = list;
                            parentLayout = qm5Var2;
                            size = i5;
                            z7 = z2;
                        }
                    }
                }
                qm5Var = parentLayout;
                z = z7;
                if (pulledDialogs != null) {
                    for (int size2 = pulledDialogs.size() - 1; size2 >= 0; size2--) {
                        ee0 ee0Var2 = (ee0) pulledDialogs.get(size2);
                        if (ee0Var2.f != j) {
                            while (true) {
                                if (i2 >= arrayList.size()) {
                                    arrayList.add(ee0Var2);
                                    break;
                                }
                                i2 = ((ee0) arrayList.get(i2)).f != ee0Var2.f ? i2 + 1 : 0;
                            }
                        }
                    }
                }
                Collections.sort(arrayList, new ta((byte) 5));
                arrayList2 = arrayList;
                if (arrayList2.size() > 0) {
                    return null;
                }
                ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 0, wqbVar, parentActivity);
                Rect rect = new Rect();
                eVar.getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert4).mutate().getPadding(rect);
                asb.h(brb.G8, wqbVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                AtomicReference atomicReference = new AtomicReference();
                int size3 = arrayList2.size();
                boolean z8 = false;
                int i9 = 0;
                while (i9 < size3) {
                    boolean z9 = i9 == 0 ? z : false;
                    boolean z10 = i9 == size3 + (-1) ? z : false;
                    ee0 ee0Var3 = (ee0) arrayList2.get(i9);
                    TLRPC.Chat chat2 = ee0Var3.c;
                    TLRPC.User user3 = ee0Var3.d;
                    TLRPC.TL_forumTopic tL_forumTopic2 = ee0Var3.e;
                    ArrayList arrayList3 = arrayList2;
                    ?? frameLayout = new FrameLayout(parentActivity);
                    int i10 = size3;
                    frameLayout.setMinimumWidth(hm.L(200.0f));
                    ?? df0Var = new df0(parentActivity);
                    boolean z11 = z8;
                    if (chat2 != null) {
                        f = 16.0f;
                        if (chat2.forum) {
                            L = hm.L(8.0f);
                            df0Var.setRoundRadius(L);
                            frameLayout.addView(df0Var, dve.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                            TextView textView = new TextView(parentActivity);
                            AtomicReference atomicReference2 = atomicReference;
                            boolean z12 = z;
                            textView.setLines(z12 ? 1 : 0);
                            int i11 = i9;
                            textView.setTextSize(z12 ? 1 : 0, f);
                            asb.X(textView, brb.E8, wqbVar);
                            textView.setEllipsize(TextUtils.TruncateAt.END);
                            frameLayout.addView(textView, dve.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                            rc0 rc0Var = new rc0((wqb) null);
                            rc0Var.p = 0.8f;
                            if (tL_forumTopic2 != null) {
                            }
                            z3 = z9;
                            cls3 = cls2;
                            z5 = false;
                            z6 = true;
                            tL_forumTopic = tL_forumTopic2;
                            z4 = true;
                            frameLayout.setBackground(brb.f0(brb.v0(brb.i6, wqbVar), i, -1));
                            qm5 qm5Var4 = qm5Var;
                            boolean z13 = z4;
                            atomicReference = atomicReference2;
                            frameLayout.setOnClickListener(new ni(atomicReference, ee0Var3, qm5Var4, tL_forumTopic, eVar));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, dve.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                            if (!z5) {
                            }
                            size3 = i10;
                            i9 = i11 + 1;
                            cls4 = cls3;
                            z8 = z6;
                            i = 2;
                            arrayList2 = arrayList3;
                            z = z13 ? 1 : 0;
                            qm5Var = qm5Var4;
                        }
                    } else if (user3 == null) {
                        f = 16.0f;
                        df0Var.setRoundRadius(0);
                        frameLayout.addView(df0Var, dve.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(parentActivity);
                        AtomicReference atomicReference22 = atomicReference;
                        boolean z122 = z;
                        textView2.setLines(z122 ? 1 : 0);
                        int i112 = i9;
                        textView2.setTextSize(z122 ? 1 : 0, f);
                        asb.X(textView2, brb.E8, wqbVar);
                        textView2.setEllipsize(TextUtils.TruncateAt.END);
                        frameLayout.addView(textView2, dve.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                        rc0 rc0Var2 = new rc0((wqb) null);
                        rc0Var2.p = 0.8f;
                        if (tL_forumTopic2 != null) {
                            if (tL_forumTopic2.id == 1) {
                                df0Var.setImageDrawable(up4.d(fragmentView.getContext(), 1.0f, brb.v0(brb.rd, wqbVar), false));
                                cls2 = cls4;
                            } else if (tL_forumTopic2.icon_emoji_id != j3) {
                                cls2 = cls4;
                                df0Var.setAnimatedEmojiDrawable(new wm(10, eVar.getCurrentAccount(), tL_forumTopic2.icon_emoji_id));
                            } else {
                                cls2 = cls4;
                                df0Var.setImageDrawable(up4.f(tL_forumTopic2));
                            }
                            textView2.setText(tL_forumTopic2.title);
                        } else {
                            cls2 = cls4;
                            if (chat2 != null) {
                                eVar.getCurrentAccount();
                                rc0Var2.p(chat2);
                                TLRPC.ChatPhoto chatPhoto = chat2.photo;
                                if (chatPhoto != null && (r8 = chatPhoto.strippedBitmap) != 0) {
                                    rc0Var2 = r8;
                                }
                                eVar.getCurrentAccount();
                                df0Var.n(ep5.a(1, chat2), "50_50", rc0Var2, chat2);
                                textView2.setText(chat2.title);
                            } else {
                                if (user3 != null) {
                                    TLRPC.UserProfilePhoto userProfilePhoto = user3.photo;
                                    if (userProfilePhoto == null || (drawable = userProfilePhoto.strippedBitmap) == null) {
                                        drawable = rc0Var2;
                                    }
                                    z3 = z9;
                                    cls3 = cls2;
                                    if (ee0Var3.a == cls3 && nec.D(user3)) {
                                        str = nd6.M0(2131745597, null);
                                        rc0Var2.f(1);
                                        df0Var.setImageDrawable(rc0Var2);
                                    } else if (nec.B(user3)) {
                                        str = nd6.M0(2131745961, null);
                                        rc0Var2.f(12);
                                        df0Var.setImageDrawable(rc0Var2);
                                    } else {
                                        if (nec.z(user3)) {
                                            str = nd6.M0(2131749050, null);
                                            eVar.getCurrentAccount();
                                            rc0Var2.q(user3);
                                            tL_forumTopic = tL_forumTopic2;
                                            z4 = true;
                                            df0Var.n(ep5.l(eVar.getCurrentAccount(), 1, user3), "50_50", rc0Var2, user3);
                                        } else {
                                            tL_forumTopic = tL_forumTopic2;
                                            z4 = true;
                                            String r = nec.r(user3);
                                            eVar.getCurrentAccount();
                                            rc0Var2.q(user3);
                                            df0Var.n(ep5.l(eVar.getCurrentAccount(), 1, user3), "50_50", drawable, user3);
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
                                    df0Var.setImageDrawable(parentActivity.getDrawable(R.drawable.msg_viewchats).mutate());
                                    df0Var.u(hm.L(24.0f), hm.L(24.0f));
                                    df0Var.setColorFilter(new PorterDuffColorFilter(brb.v0(brb.F8, wqbVar), PorterDuff.Mode.MULTIPLY));
                                    textView2.setText(nd6.M0(2131754262, null));
                                    z5 = true;
                                    z6 = z11;
                                }
                                frameLayout.setBackground(brb.f0(brb.v0(brb.i6, wqbVar), i, -1));
                                qm5 qm5Var42 = qm5Var;
                                boolean z132 = z4;
                                atomicReference = atomicReference22;
                                frameLayout.setOnClickListener(new ni(atomicReference, ee0Var3, qm5Var42, tL_forumTopic, eVar));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, dve.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                                if (!z5) {
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    asb.h(brb.H8, wqbVar, frameLayout2);
                                    frameLayout2.setTag(R.id.fit_width_tag, Integer.valueOf(z132 ? 1 : 0));
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, dve.o(-1, 8));
                                }
                                size3 = i10;
                                i9 = i112 + 1;
                                cls4 = cls3;
                                z8 = z6;
                                i = 2;
                                arrayList2 = arrayList3;
                                z = z132 ? 1 : 0;
                                qm5Var = qm5Var42;
                            }
                        }
                        z3 = z9;
                        cls3 = cls2;
                        z5 = false;
                        z6 = true;
                        tL_forumTopic = tL_forumTopic2;
                        z4 = true;
                        frameLayout.setBackground(brb.f0(brb.v0(brb.i6, wqbVar), i, -1));
                        qm5 qm5Var422 = qm5Var;
                        boolean z1322 = z4;
                        atomicReference = atomicReference22;
                        frameLayout.setOnClickListener(new ni(atomicReference, ee0Var3, qm5Var422, tL_forumTopic, eVar));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, dve.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                        if (!z5) {
                        }
                        size3 = i10;
                        i9 = i112 + 1;
                        cls4 = cls3;
                        z8 = z6;
                        i = 2;
                        arrayList2 = arrayList3;
                        z = z1322 ? 1 : 0;
                        qm5Var = qm5Var422;
                    } else {
                        f = 16.0f;
                    }
                    L = hm.L(f);
                    df0Var.setRoundRadius(L);
                    frameLayout.addView(df0Var, dve.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView22 = new TextView(parentActivity);
                    AtomicReference atomicReference222 = atomicReference;
                    boolean z1222 = z;
                    textView22.setLines(z1222 ? 1 : 0);
                    int i1122 = i9;
                    textView22.setTextSize(z1222 ? 1 : 0, f);
                    asb.X(textView22, brb.E8, wqbVar);
                    textView22.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout.addView(textView22, dve.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                    rc0 rc0Var22 = new rc0((wqb) null);
                    rc0Var22.p = 0.8f;
                    if (tL_forumTopic2 != null) {
                    }
                    z3 = z9;
                    cls3 = cls2;
                    z5 = false;
                    z6 = true;
                    tL_forumTopic = tL_forumTopic2;
                    z4 = true;
                    frameLayout.setBackground(brb.f0(brb.v0(brb.i6, wqbVar), i, -1));
                    qm5 qm5Var4222 = qm5Var;
                    boolean z13222 = z4;
                    atomicReference = atomicReference222;
                    frameLayout.setOnClickListener(new ni(atomicReference, ee0Var3, qm5Var4222, tL_forumTopic, eVar));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, dve.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                    if (!z5) {
                    }
                    size3 = i10;
                    i9 = i1122 + 1;
                    cls4 = cls3;
                    z8 = z6;
                    i = 2;
                    arrayList2 = arrayList3;
                    z = z13222 ? 1 : 0;
                    qm5Var = qm5Var4222;
                }
                boolean z14 = z;
                if (!z8) {
                    return null;
                }
                m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                atomicReference.set(m8Var);
                m8Var.e = z14;
                m8Var.c = (short) 220;
                m8Var.setOutsideTouchable(z14);
                m8Var.setClippingEnabled(z14);
                m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                m8Var.setFocusable(z14);
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
                m8Var.setInputMethodMode(2);
                m8Var.setSoftInputMode(0);
                m8Var.getContentView().setFocusableInTouchMode(z14);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(z14);
                int L2 = hm.L(7.0f) - rect.left;
                if (hm.O1()) {
                    int[] iArr = new int[2];
                    fragmentView.getLocationInWindow(iArr);
                    L2 += iArr[0];
                }
                m8Var.showAtLocation(fragmentView, 51, L2, (view.getBottom() - rect.top) - hm.L(1.0f));
                return m8Var;
            }
        } else {
            arrayList = new ArrayList();
            qm5 parentLayout3 = eVar.getParentLayout();
            j3 = 0;
            if (parentLayout3 == null) {
                i = 2;
            } else {
                List pulledDialogs2 = parentLayout3.getPulledDialogs();
                if (pulledDialogs2 != null) {
                    i7 = -1;
                    i = 2;
                    for (int i12 = 0; i12 < pulledDialogs2.size(); i12++) {
                        ee0 ee0Var4 = (ee0) pulledDialogs2.get(i12);
                        if (ee0Var4.e != null && r5.id != j2) {
                            int i13 = ee0Var4.b;
                            if (i13 >= i7) {
                                i7 = i13;
                            }
                            arrayList.add(ee0Var4);
                        }
                    }
                } else {
                    i = 2;
                    i7 = -1;
                }
                if (parentLayout3.getFragmentStack().size() <= 1 || !(parentLayout3.getFragmentStack().get(parentLayout3.getFragmentStack().size() - 2) instanceof u2c)) {
                    ee0 ee0Var5 = new ee0();
                    arrayList.add(ee0Var5);
                    ee0Var5.b = -1;
                    ee0Var5.a = u2c.class;
                    ee0Var5.c = ye7.t1(eVar.getCurrentAccount()).N0(Long.valueOf(-j));
                } else {
                    ee0 ee0Var6 = new ee0();
                    arrayList.add(ee0Var6);
                    ee0Var6.b = i7 + 1;
                    ee0Var6.a = bl3.class;
                    ee0 ee0Var7 = new ee0();
                    arrayList.add(ee0Var7);
                    ee0Var7.b = -1;
                    ee0Var7.a = u2c.class;
                    ee0Var7.c = ye7.t1(eVar.getCurrentAccount()).N0(Long.valueOf(-j));
                }
                Collections.sort(arrayList, new ta((byte) 6));
            }
        }
        qm5Var = parentLayout;
        z = true;
        arrayList2 = arrayList;
        if (arrayList2.size() > 0) {
        }
    }
}
