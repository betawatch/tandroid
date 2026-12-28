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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class ef0 {
    public static void a(yv1 yv1Var, int i, tub tubVar, qzc qzcVar, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2, int i3) {
        jr5 parentLayout;
        if ((tubVar == null && qzcVar == null) || (parentLayout = yv1Var.getParentLayout()) == null) {
            return;
        }
        if (parentLayout.getPulledDialogs() == null) {
            parentLayout.setPulledDialogs(new ArrayList());
        }
        for (df0 df0Var : parentLayout.getPulledDialogs()) {
            if (tL_forumTopic != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = df0Var.e;
                if (tL_forumTopic2 != null && tL_forumTopic2.id == tL_forumTopic.id) {
                    return;
                }
            } else if (df0Var.f == j) {
                return;
            }
        }
        df0 df0Var2 = new df0();
        df0Var2.a = yv1.class;
        df0Var2.b = i;
        df0Var2.f = j;
        df0Var2.h = i3;
        df0Var2.g = i2;
        df0Var2.c = tubVar;
        df0Var2.d = qzcVar;
        df0Var2.e = tL_forumTopic;
        parentLayout.getPulledDialogs().add(df0Var2);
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
    /* JADX WARN: Type inference failed for: r2v25, types: [android.view.View, cg0] */
    /* JADX WARN: Type inference failed for: r8v14, types: [android.graphics.drawable.BitmapDrawable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static m8 b(e eVar, View view, long j, long j2, wie wieVar) {
        long j3;
        int i;
        ArrayList arrayList;
        jr5 jr5Var;
        boolean z;
        int i2;
        boolean z2;
        tub tubVar;
        qzc qzcVar;
        long a;
        Class cls;
        qzc qzcVar2;
        int i3;
        int i4;
        List list;
        jr5 jr5Var2;
        jr5 jr5Var3;
        long j4;
        int i5;
        int i6;
        ArrayList arrayList2;
        float f;
        int M;
        Class<yv1> cls2;
        boolean z3;
        Class<yv1> cls3;
        TLRPC.TL_forumTopic tL_forumTopic;
        boolean z4;
        boolean z5;
        boolean z6;
        Drawable drawable;
        String str;
        ?? r8;
        int i7;
        jr5 parentLayout = eVar.getParentLayout();
        Activity parentActivity = eVar.getParentActivity();
        View fragmentView = eVar.getFragmentView();
        if (parentLayout == null || parentActivity == null || fragmentView == null) {
            return null;
        }
        Class<yv1> cls4 = yv1.class;
        boolean z7 = true;
        if (j2 == 0 || pe2.o0(eVar.getCurrentAccount(), j)) {
            j3 = 0;
            i = 2;
            arrayList = new ArrayList();
            jr5 parentLayout2 = eVar.getParentLayout();
            if (parentLayout2 != null) {
                List fragmentStack = parentLayout2.getFragmentStack();
                List pulledDialogs = parentLayout2.getPulledDialogs();
                if (fragmentStack != null) {
                    int size = fragmentStack.size();
                    int i8 = 0;
                    while (i8 < size) {
                        e eVar2 = (e) fragmentStack.get(i8);
                        if (eVar2 instanceof yv1) {
                            yv1 yv1Var = (yv1) eVar2;
                            if (yv1Var.k4 != 0) {
                                z2 = z7;
                                list = fragmentStack;
                                jr5Var2 = parentLayout;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = jr5Var2;
                                size = i5;
                                z7 = z2;
                            } else if (yv1Var.m8()) {
                                list = fragmentStack;
                                jr5Var2 = parentLayout;
                                z2 = z7;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = jr5Var2;
                                size = i5;
                                z7 = z2;
                            } else {
                                tubVar = yv1Var.e;
                                qzcVar2 = yv1Var.i();
                                a = yv1Var.a();
                                z2 = z7;
                                i3 = yv1Var.db;
                                i4 = yv1Var.eb;
                                cls = cls4;
                                list = fragmentStack;
                                jr5Var3 = parentLayout;
                                j4 = a;
                                if (j4 != j || (j == 0 && n6f.D(qzcVar2))) {
                                    jr5Var2 = jr5Var3;
                                    i5 = size;
                                    i8++;
                                    fragmentStack = list;
                                    parentLayout = jr5Var2;
                                    size = i5;
                                    z7 = z2;
                                } else {
                                    jr5Var2 = jr5Var3;
                                    i5 = size;
                                    while (true) {
                                        if (i6 < arrayList.size()) {
                                            i6 = ((df0) arrayList.get(i6)).f != j4 ? i6 + 1 : 0;
                                        } else {
                                            df0 df0Var = new df0();
                                            df0Var.a = cls;
                                            df0Var.b = i8;
                                            df0Var.c = tubVar;
                                            df0Var.d = qzcVar2;
                                            df0Var.f = j4;
                                            df0Var.g = i3;
                                            df0Var.h = i4;
                                            if (tubVar != null || qzcVar2 != null) {
                                                arrayList.add(df0Var);
                                            }
                                        }
                                    }
                                    i8++;
                                    fragmentStack = list;
                                    parentLayout = jr5Var2;
                                    size = i5;
                                    z7 = z2;
                                }
                            }
                        } else {
                            z2 = z7;
                            if (eVar2 instanceof ProfileActivity) {
                                ProfileActivity profileActivity = (ProfileActivity) eVar2;
                                tubVar = profileActivity.I2;
                                try {
                                    qzcVar = profileActivity.z2.user;
                                } catch (Exception unused) {
                                    qzcVar = null;
                                }
                                a = profileActivity.a();
                                cls = ProfileActivity.class;
                                qzcVar2 = qzcVar;
                                i3 = 0;
                                i4 = 0;
                                list = fragmentStack;
                                jr5Var3 = parentLayout;
                                j4 = a;
                                if (j4 != j) {
                                }
                                jr5Var2 = jr5Var3;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = jr5Var2;
                                size = i5;
                                z7 = z2;
                            }
                            list = fragmentStack;
                            jr5Var2 = parentLayout;
                            i5 = size;
                            i8++;
                            fragmentStack = list;
                            parentLayout = jr5Var2;
                            size = i5;
                            z7 = z2;
                        }
                    }
                }
                jr5Var = parentLayout;
                z = z7;
                if (pulledDialogs != null) {
                    for (int size2 = pulledDialogs.size() - 1; size2 >= 0; size2--) {
                        df0 df0Var2 = (df0) pulledDialogs.get(size2);
                        if (df0Var2.f != j) {
                            while (true) {
                                if (i2 >= arrayList.size()) {
                                    arrayList.add(df0Var2);
                                    break;
                                }
                                i2 = ((df0) arrayList.get(i2)).f != df0Var2.f ? i2 + 1 : 0;
                            }
                        }
                    }
                }
                Collections.sort(arrayList, new ua((byte) 5));
                arrayList2 = arrayList;
                if (arrayList2.size() > 0) {
                    return null;
                }
                ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 0, wieVar, parentActivity);
                Rect rect = new Rect();
                eVar.getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert4).mutate().getPadding(rect);
                cke.h(aje.A8, wieVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                AtomicReference atomicReference = new AtomicReference();
                int size3 = arrayList2.size();
                boolean z8 = false;
                int i9 = 0;
                while (i9 < size3) {
                    boolean z9 = i9 == 0 ? z : false;
                    boolean z10 = i9 == size3 + (-1) ? z : false;
                    df0 df0Var3 = (df0) arrayList2.get(i9);
                    tub tubVar2 = df0Var3.c;
                    qzc qzcVar3 = df0Var3.d;
                    TLRPC.TL_forumTopic tL_forumTopic2 = df0Var3.e;
                    ArrayList arrayList3 = arrayList2;
                    ?? frameLayout = new FrameLayout(parentActivity);
                    int i10 = size3;
                    frameLayout.setMinimumWidth(nm.M(200.0f));
                    ?? cg0Var = new cg0(parentActivity);
                    boolean z11 = z8;
                    if (tubVar2 != null) {
                        f = 16.0f;
                        if (tubVar2.forum) {
                            M = nm.M(8.0f);
                            cg0Var.setRoundRadius(M);
                            frameLayout.addView(cg0Var, nqh.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                            TextView textView = new TextView(parentActivity);
                            AtomicReference atomicReference2 = atomicReference;
                            boolean z12 = z;
                            textView.setLines(z12 ? 1 : 0);
                            int i11 = i9;
                            textView.setTextSize(z12 ? 1 : 0, f);
                            cke.X(textView, aje.y8, wieVar);
                            textView.setEllipsize(TextUtils.TruncateAt.END);
                            frameLayout.addView(textView, nqh.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                            sd0 sd0Var = new sd0((wie) null);
                            sd0Var.p = 0.8f;
                            if (tL_forumTopic2 != null) {
                            }
                            z3 = z9;
                            cls3 = cls2;
                            z5 = false;
                            z6 = true;
                            tL_forumTopic = tL_forumTopic2;
                            z4 = true;
                            frameLayout.setBackground(aje.d0(aje.u0(aje.c6, wieVar), i, -1));
                            jr5 jr5Var4 = jr5Var;
                            boolean z13 = z4;
                            atomicReference = atomicReference2;
                            frameLayout.setOnClickListener(new yi(atomicReference, df0Var3, jr5Var4, tL_forumTopic, eVar));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, nqh.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                            if (!z5) {
                            }
                            size3 = i10;
                            i9 = i11 + 1;
                            cls4 = cls3;
                            z8 = z6;
                            i = 2;
                            arrayList2 = arrayList3;
                            z = z13 ? 1 : 0;
                            jr5Var = jr5Var4;
                        }
                    } else if (qzcVar3 == null) {
                        f = 16.0f;
                        cg0Var.setRoundRadius(0);
                        frameLayout.addView(cg0Var, nqh.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(parentActivity);
                        AtomicReference atomicReference22 = atomicReference;
                        boolean z122 = z;
                        textView2.setLines(z122 ? 1 : 0);
                        int i112 = i9;
                        textView2.setTextSize(z122 ? 1 : 0, f);
                        cke.X(textView2, aje.y8, wieVar);
                        textView2.setEllipsize(TextUtils.TruncateAt.END);
                        frameLayout.addView(textView2, nqh.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                        sd0 sd0Var2 = new sd0((wie) null);
                        sd0Var2.p = 0.8f;
                        if (tL_forumTopic2 != null) {
                            if (tL_forumTopic2.id == 1) {
                                cg0Var.setImageDrawable(kt4.c(fragmentView.getContext(), 1.0f, aje.u0(aje.ld, wieVar), false));
                                cls2 = cls4;
                            } else if (tL_forumTopic2.icon_emoji_id != j3) {
                                cls2 = cls4;
                                cg0Var.setAnimatedEmojiDrawable(new cn(10, eVar.getCurrentAccount(), tL_forumTopic2.icon_emoji_id));
                            } else {
                                cls2 = cls4;
                                cg0Var.setImageDrawable(kt4.e(tL_forumTopic2));
                            }
                            textView2.setText(tL_forumTopic2.title);
                        } else {
                            cls2 = cls4;
                            if (tubVar2 != null) {
                                eVar.getCurrentAccount();
                                sd0Var2.o(tubVar2);
                                TLRPC.ChatPhoto chatPhoto = tubVar2.photo;
                                if (chatPhoto != null && (r8 = chatPhoto.strippedBitmap) != 0) {
                                    sd0Var2 = r8;
                                }
                                eVar.getCurrentAccount();
                                cg0Var.m(yt5.a(1, tubVar2), "50_50", sd0Var2, tubVar2);
                                textView2.setText(tubVar2.title);
                            } else {
                                if (qzcVar3 != null) {
                                    TLRPC.UserProfilePhoto userProfilePhoto = qzcVar3.photo;
                                    if (userProfilePhoto == null || (drawable = userProfilePhoto.strippedBitmap) == null) {
                                        drawable = sd0Var2;
                                    }
                                    z3 = z9;
                                    cls3 = cls2;
                                    if (df0Var3.a == cls3 && n6f.D(qzcVar3)) {
                                        str = ki6.M0(2131745463, null);
                                        sd0Var2.f(1);
                                        cg0Var.setImageDrawable(sd0Var2);
                                    } else if (n6f.B(qzcVar3)) {
                                        str = ki6.M0(2131745828, null);
                                        sd0Var2.f(12);
                                        cg0Var.setImageDrawable(sd0Var2);
                                    } else {
                                        if (n6f.z(qzcVar3)) {
                                            str = ki6.M0(2131748970, null);
                                            eVar.getCurrentAccount();
                                            sd0Var2.p(qzcVar3);
                                            tL_forumTopic = tL_forumTopic2;
                                            z4 = true;
                                            cg0Var.m(yt5.l(eVar.getCurrentAccount(), 1, qzcVar3), "50_50", sd0Var2, qzcVar3);
                                        } else {
                                            tL_forumTopic = tL_forumTopic2;
                                            z4 = true;
                                            String r = n6f.r(qzcVar3);
                                            eVar.getCurrentAccount();
                                            sd0Var2.p(qzcVar3);
                                            cg0Var.m(yt5.l(eVar.getCurrentAccount(), 1, qzcVar3), "50_50", drawable, qzcVar3);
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
                                    cg0Var.setImageDrawable(parentActivity.getDrawable(R.drawable.msg_viewchats).mutate());
                                    cg0Var.u(nm.M(24.0f), nm.M(24.0f));
                                    cg0Var.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.z8, wieVar), PorterDuff.Mode.MULTIPLY));
                                    textView2.setText(ki6.M0(2131754254, null));
                                    z5 = true;
                                    z6 = z11;
                                }
                                frameLayout.setBackground(aje.d0(aje.u0(aje.c6, wieVar), i, -1));
                                jr5 jr5Var42 = jr5Var;
                                boolean z132 = z4;
                                atomicReference = atomicReference22;
                                frameLayout.setOnClickListener(new yi(atomicReference, df0Var3, jr5Var42, tL_forumTopic, eVar));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, nqh.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                                if (!z5) {
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    cke.h(aje.B8, wieVar, frameLayout2);
                                    frameLayout2.setTag(R.id.fit_width_tag, Integer.valueOf(z132 ? 1 : 0));
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, nqh.o(-1, 8));
                                }
                                size3 = i10;
                                i9 = i112 + 1;
                                cls4 = cls3;
                                z8 = z6;
                                i = 2;
                                arrayList2 = arrayList3;
                                z = z132 ? 1 : 0;
                                jr5Var = jr5Var42;
                            }
                        }
                        z3 = z9;
                        cls3 = cls2;
                        z5 = false;
                        z6 = true;
                        tL_forumTopic = tL_forumTopic2;
                        z4 = true;
                        frameLayout.setBackground(aje.d0(aje.u0(aje.c6, wieVar), i, -1));
                        jr5 jr5Var422 = jr5Var;
                        boolean z1322 = z4;
                        atomicReference = atomicReference22;
                        frameLayout.setOnClickListener(new yi(atomicReference, df0Var3, jr5Var422, tL_forumTopic, eVar));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, nqh.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                        if (!z5) {
                        }
                        size3 = i10;
                        i9 = i112 + 1;
                        cls4 = cls3;
                        z8 = z6;
                        i = 2;
                        arrayList2 = arrayList3;
                        z = z1322 ? 1 : 0;
                        jr5Var = jr5Var422;
                    } else {
                        f = 16.0f;
                    }
                    M = nm.M(f);
                    cg0Var.setRoundRadius(M);
                    frameLayout.addView(cg0Var, nqh.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView22 = new TextView(parentActivity);
                    AtomicReference atomicReference222 = atomicReference;
                    boolean z1222 = z;
                    textView22.setLines(z1222 ? 1 : 0);
                    int i1122 = i9;
                    textView22.setTextSize(z1222 ? 1 : 0, f);
                    cke.X(textView22, aje.y8, wieVar);
                    textView22.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout.addView(textView22, nqh.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                    sd0 sd0Var22 = new sd0((wie) null);
                    sd0Var22.p = 0.8f;
                    if (tL_forumTopic2 != null) {
                    }
                    z3 = z9;
                    cls3 = cls2;
                    z5 = false;
                    z6 = true;
                    tL_forumTopic = tL_forumTopic2;
                    z4 = true;
                    frameLayout.setBackground(aje.d0(aje.u0(aje.c6, wieVar), i, -1));
                    jr5 jr5Var4222 = jr5Var;
                    boolean z13222 = z4;
                    atomicReference = atomicReference222;
                    frameLayout.setOnClickListener(new yi(atomicReference, df0Var3, jr5Var4222, tL_forumTopic, eVar));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, nqh.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                    if (!z5) {
                    }
                    size3 = i10;
                    i9 = i1122 + 1;
                    cls4 = cls3;
                    z8 = z6;
                    i = 2;
                    arrayList2 = arrayList3;
                    z = z13222 ? 1 : 0;
                    jr5Var = jr5Var4222;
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
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                m8Var.setInputMethodMode(2);
                m8Var.setSoftInputMode(0);
                m8Var.getContentView().setFocusableInTouchMode(z14);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(z14);
                int M2 = nm.M(7.0f) - rect.left;
                if (nm.S1()) {
                    int[] iArr = new int[2];
                    fragmentView.getLocationInWindow(iArr);
                    M2 += iArr[0];
                }
                m8Var.showAtLocation(fragmentView, 51, M2, (view.getBottom() - rect.top) - nm.M(1.0f));
                return m8Var;
            }
        } else {
            arrayList = new ArrayList();
            jr5 parentLayout3 = eVar.getParentLayout();
            j3 = 0;
            if (parentLayout3 == null) {
                i = 2;
            } else {
                List pulledDialogs2 = parentLayout3.getPulledDialogs();
                if (pulledDialogs2 != null) {
                    i7 = -1;
                    i = 2;
                    for (int i12 = 0; i12 < pulledDialogs2.size(); i12++) {
                        df0 df0Var4 = (df0) pulledDialogs2.get(i12);
                        if (df0Var4.e != null && r5.id != j2) {
                            int i13 = df0Var4.b;
                            if (i13 >= i7) {
                                i7 = i13;
                            }
                            arrayList.add(df0Var4);
                        }
                    }
                } else {
                    i = 2;
                    i7 = -1;
                }
                if (parentLayout3.getFragmentStack().size() <= 1 || !(parentLayout3.getFragmentStack().get(parentLayout3.getFragmentStack().size() - 2) instanceof uue)) {
                    df0 df0Var5 = new df0();
                    arrayList.add(df0Var5);
                    df0Var5.b = -1;
                    df0Var5.a = uue.class;
                    df0Var5.c = gj7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j));
                } else {
                    df0 df0Var6 = new df0();
                    arrayList.add(df0Var6);
                    df0Var6.b = i7 + 1;
                    df0Var6.a = zm3.class;
                    df0 df0Var7 = new df0();
                    arrayList.add(df0Var7);
                    df0Var7.b = -1;
                    df0Var7.a = uue.class;
                    df0Var7.c = gj7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j));
                }
                Collections.sort(arrayList, new ua((byte) 6));
            }
        }
        jr5Var = parentLayout;
        z = true;
        arrayList2 = arrayList;
        if (arrayList2.size() > 0) {
        }
    }
}
