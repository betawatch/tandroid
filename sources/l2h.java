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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class l2h {
    public static void a(wu1 wu1Var, int i, iqb iqbVar, s8d s8dVar, fyb fybVar, long j, int i2, int i3) {
        fo5 parentLayout;
        if ((iqbVar == null && s8dVar == null) || (parentLayout = wu1Var.getParentLayout()) == null) {
            return;
        }
        if (parentLayout.getPulledDialogs() == null) {
            parentLayout.setPulledDialogs(new ArrayList());
        }
        for (ye0 ye0Var : parentLayout.getPulledDialogs()) {
            if (fybVar != null) {
                fyb fybVar2 = ye0Var.e;
                if (fybVar2 != null && fybVar2.id == fybVar.id) {
                    return;
                }
            } else if (ye0Var.f == j) {
                return;
            }
        }
        ye0 ye0Var2 = new ye0();
        ye0Var2.a = wu1.class;
        ye0Var2.b = i;
        ye0Var2.f = j;
        ye0Var2.h = i3;
        ye0Var2.g = i2;
        ye0Var2.c = iqbVar;
        ye0Var2.d = s8dVar;
        ye0Var2.e = fybVar;
        parentLayout.getPulledDialogs().add(ye0Var2);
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
    /* JADX WARN: Type inference failed for: r2v25, types: [android.view.View, wf0] */
    /* JADX WARN: Type inference failed for: r8v14, types: [android.graphics.drawable.BitmapDrawable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static o8 b(e eVar, View view, long j, long j2, wue wueVar) {
        long j3;
        int i;
        ArrayList arrayList;
        fo5 fo5Var;
        boolean z;
        int i2;
        boolean z2;
        iqb iqbVar;
        s8d s8dVar;
        long a;
        Class cls;
        s8d s8dVar2;
        int i3;
        int i4;
        List list;
        fo5 fo5Var2;
        fo5 fo5Var3;
        long j4;
        int i5;
        int i6;
        ArrayList arrayList2;
        float f;
        int M;
        Class<wu1> cls2;
        boolean z3;
        Class<wu1> cls3;
        fyb fybVar;
        boolean z4;
        boolean z5;
        boolean z6;
        Drawable drawable;
        String str;
        ?? r8;
        int i7;
        fo5 parentLayout = eVar.getParentLayout();
        Activity parentActivity = eVar.getParentActivity();
        View fragmentView = eVar.getFragmentView();
        if (parentLayout == null || parentActivity == null || fragmentView == null) {
            return null;
        }
        Class<wu1> cls4 = wu1.class;
        boolean z7 = true;
        if (j2 == 0 || gd2.o0(eVar.getCurrentAccount(), j)) {
            j3 = 0;
            i = 2;
            arrayList = new ArrayList();
            fo5 parentLayout2 = eVar.getParentLayout();
            if (parentLayout2 != null) {
                List fragmentStack = parentLayout2.getFragmentStack();
                List pulledDialogs = parentLayout2.getPulledDialogs();
                if (fragmentStack != null) {
                    int size = fragmentStack.size();
                    int i8 = 0;
                    while (i8 < size) {
                        e eVar2 = (e) fragmentStack.get(i8);
                        if (eVar2 instanceof wu1) {
                            wu1 wu1Var = (wu1) eVar2;
                            if (wu1Var.k4 != 0) {
                                z2 = z7;
                                list = fragmentStack;
                                fo5Var2 = parentLayout;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = fo5Var2;
                                size = i5;
                                z7 = z2;
                            } else if (wu1Var.m8()) {
                                list = fragmentStack;
                                fo5Var2 = parentLayout;
                                z2 = z7;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = fo5Var2;
                                size = i5;
                                z7 = z2;
                            } else {
                                iqbVar = wu1Var.e;
                                s8dVar2 = wu1Var.h();
                                a = wu1Var.a();
                                z2 = z7;
                                i3 = wu1Var.db;
                                i4 = wu1Var.eb;
                                cls = cls4;
                                list = fragmentStack;
                                fo5Var3 = parentLayout;
                                j4 = a;
                                if (j4 != j || (j == 0 && iif.D(s8dVar2))) {
                                    fo5Var2 = fo5Var3;
                                    i5 = size;
                                    i8++;
                                    fragmentStack = list;
                                    parentLayout = fo5Var2;
                                    size = i5;
                                    z7 = z2;
                                } else {
                                    fo5Var2 = fo5Var3;
                                    i5 = size;
                                    while (true) {
                                        if (i6 < arrayList.size()) {
                                            i6 = ((ye0) arrayList.get(i6)).f != j4 ? i6 + 1 : 0;
                                        } else {
                                            ye0 ye0Var = new ye0();
                                            ye0Var.a = cls;
                                            ye0Var.b = i8;
                                            ye0Var.c = iqbVar;
                                            ye0Var.d = s8dVar2;
                                            ye0Var.f = j4;
                                            ye0Var.g = i3;
                                            ye0Var.h = i4;
                                            if (iqbVar != null || s8dVar2 != null) {
                                                arrayList.add(ye0Var);
                                            }
                                        }
                                    }
                                    i8++;
                                    fragmentStack = list;
                                    parentLayout = fo5Var2;
                                    size = i5;
                                    z7 = z2;
                                }
                            }
                        } else {
                            z2 = z7;
                            if (eVar2 instanceof ProfileActivity) {
                                ProfileActivity profileActivity = (ProfileActivity) eVar2;
                                iqbVar = profileActivity.I2;
                                try {
                                    s8dVar = profileActivity.z2.user;
                                } catch (Exception unused) {
                                    s8dVar = null;
                                }
                                a = profileActivity.a();
                                cls = ProfileActivity.class;
                                s8dVar2 = s8dVar;
                                i3 = 0;
                                i4 = 0;
                                list = fragmentStack;
                                fo5Var3 = parentLayout;
                                j4 = a;
                                if (j4 != j) {
                                }
                                fo5Var2 = fo5Var3;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = fo5Var2;
                                size = i5;
                                z7 = z2;
                            }
                            list = fragmentStack;
                            fo5Var2 = parentLayout;
                            i5 = size;
                            i8++;
                            fragmentStack = list;
                            parentLayout = fo5Var2;
                            size = i5;
                            z7 = z2;
                        }
                    }
                }
                fo5Var = parentLayout;
                z = z7;
                if (pulledDialogs != null) {
                    for (int size2 = pulledDialogs.size() - 1; size2 >= 0; size2--) {
                        ye0 ye0Var2 = (ye0) pulledDialogs.get(size2);
                        if (ye0Var2.f != j) {
                            while (true) {
                                if (i2 >= arrayList.size()) {
                                    arrayList.add(ye0Var2);
                                    break;
                                }
                                i2 = ((ye0) arrayList.get(i2)).f != ye0Var2.f ? i2 + 1 : 0;
                            }
                        }
                    }
                }
                Collections.sort(arrayList, new wa((byte) 5));
                arrayList2 = arrayList;
                if (arrayList2.size() > 0) {
                    return null;
                }
                ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 0, wueVar, parentActivity);
                Rect rect = new Rect();
                eVar.getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert4).mutate().getPadding(rect);
                bwe.h(ave.A8, wueVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                AtomicReference atomicReference = new AtomicReference();
                int size3 = arrayList2.size();
                boolean z8 = false;
                int i9 = 0;
                while (i9 < size3) {
                    boolean z9 = i9 == 0 ? z : false;
                    boolean z10 = i9 == size3 + (-1) ? z : false;
                    ye0 ye0Var3 = (ye0) arrayList2.get(i9);
                    iqb iqbVar2 = ye0Var3.c;
                    s8d s8dVar3 = ye0Var3.d;
                    fyb fybVar2 = ye0Var3.e;
                    ArrayList arrayList3 = arrayList2;
                    ?? frameLayout = new FrameLayout(parentActivity);
                    int i10 = size3;
                    frameLayout.setMinimumWidth(pm.M(200.0f));
                    ?? wf0Var = new wf0(parentActivity);
                    boolean z11 = z8;
                    if (iqbVar2 != null) {
                        f = 16.0f;
                        if (iqbVar2.forum) {
                            M = pm.M(8.0f);
                            wf0Var.setRoundRadius(M);
                            frameLayout.addView(wf0Var, g2i.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                            TextView textView = new TextView(parentActivity);
                            AtomicReference atomicReference2 = atomicReference;
                            boolean z12 = z;
                            textView.setLines(z12 ? 1 : 0);
                            int i11 = i9;
                            textView.setTextSize(z12 ? 1 : 0, f);
                            bwe.X(textView, ave.y8, wueVar);
                            textView.setEllipsize(TextUtils.TruncateAt.END);
                            frameLayout.addView(textView, g2i.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                            nd0 nd0Var = new nd0((wue) null);
                            nd0Var.p = 0.8f;
                            if (fybVar2 != null) {
                            }
                            z3 = z9;
                            cls3 = cls2;
                            z5 = false;
                            z6 = true;
                            fybVar = fybVar2;
                            z4 = true;
                            frameLayout.setBackground(ave.d0(ave.u0(ave.c6, wueVar), i, -1));
                            fo5 fo5Var4 = fo5Var;
                            boolean z13 = z4;
                            atomicReference = atomicReference2;
                            frameLayout.setOnClickListener(new bj(atomicReference, ye0Var3, fo5Var4, fybVar, eVar));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, g2i.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                            if (!z5) {
                            }
                            size3 = i10;
                            i9 = i11 + 1;
                            cls4 = cls3;
                            z8 = z6;
                            i = 2;
                            arrayList2 = arrayList3;
                            z = z13 ? 1 : 0;
                            fo5Var = fo5Var4;
                        }
                    } else if (s8dVar3 == null) {
                        f = 16.0f;
                        wf0Var.setRoundRadius(0);
                        frameLayout.addView(wf0Var, g2i.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(parentActivity);
                        AtomicReference atomicReference22 = atomicReference;
                        boolean z122 = z;
                        textView2.setLines(z122 ? 1 : 0);
                        int i112 = i9;
                        textView2.setTextSize(z122 ? 1 : 0, f);
                        bwe.X(textView2, ave.y8, wueVar);
                        textView2.setEllipsize(TextUtils.TruncateAt.END);
                        frameLayout.addView(textView2, g2i.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                        nd0 nd0Var2 = new nd0((wue) null);
                        nd0Var2.p = 0.8f;
                        if (fybVar2 != null) {
                            if (fybVar2.id == 1) {
                                wf0Var.setImageDrawable(xq4.c(fragmentView.getContext(), 1.0f, ave.u0(ave.ld, wueVar), false));
                                cls2 = cls4;
                            } else if (fybVar2.icon_emoji_id != j3) {
                                cls2 = cls4;
                                wf0Var.setAnimatedEmojiDrawable(new en(10, eVar.getCurrentAccount(), fybVar2.icon_emoji_id));
                            } else {
                                cls2 = cls4;
                                wf0Var.setImageDrawable(xq4.e(fybVar2));
                            }
                            textView2.setText(fybVar2.title);
                        } else {
                            cls2 = cls4;
                            if (iqbVar2 != null) {
                                eVar.getCurrentAccount();
                                nd0Var2.o(iqbVar2);
                                wsb wsbVar = iqbVar2.photo;
                                if (wsbVar != null && (r8 = wsbVar.strippedBitmap) != 0) {
                                    nd0Var2 = r8;
                                }
                                eVar.getCurrentAccount();
                                wf0Var.n(tq5.a(1, iqbVar2), "50_50", nd0Var2, iqbVar2);
                                textView2.setText(iqbVar2.title);
                            } else {
                                if (s8dVar3 != null) {
                                    q9d q9dVar = s8dVar3.photo;
                                    if (q9dVar == null || (drawable = q9dVar.strippedBitmap) == null) {
                                        drawable = nd0Var2;
                                    }
                                    z3 = z9;
                                    cls3 = cls2;
                                    if (ye0Var3.a == cls3 && iif.D(s8dVar3)) {
                                        str = rf6.M0(2131745430, null);
                                        nd0Var2.f(1);
                                        wf0Var.setImageDrawable(nd0Var2);
                                    } else if (iif.B(s8dVar3)) {
                                        str = rf6.M0(2131745795, null);
                                        nd0Var2.f(12);
                                        wf0Var.setImageDrawable(nd0Var2);
                                    } else {
                                        if (iif.z(s8dVar3)) {
                                            str = rf6.M0(2131748970, null);
                                            eVar.getCurrentAccount();
                                            nd0Var2.p(s8dVar3);
                                            fybVar = fybVar2;
                                            z4 = true;
                                            wf0Var.n(tq5.l(eVar.getCurrentAccount(), 1, s8dVar3), "50_50", nd0Var2, s8dVar3);
                                        } else {
                                            fybVar = fybVar2;
                                            z4 = true;
                                            String r = iif.r(s8dVar3);
                                            eVar.getCurrentAccount();
                                            nd0Var2.p(s8dVar3);
                                            wf0Var.n(tq5.l(eVar.getCurrentAccount(), 1, s8dVar3), "50_50", drawable, s8dVar3);
                                            str = r;
                                        }
                                        textView2.setText(str);
                                        z6 = z4;
                                        z5 = false;
                                    }
                                    fybVar = fybVar2;
                                    z4 = true;
                                    textView2.setText(str);
                                    z6 = z4;
                                    z5 = false;
                                } else {
                                    z3 = z9;
                                    cls3 = cls2;
                                    fybVar = fybVar2;
                                    z4 = true;
                                    wf0Var.setImageDrawable(parentActivity.getDrawable(R.drawable.msg_viewchats).mutate());
                                    wf0Var.u(pm.M(24.0f), pm.M(24.0f));
                                    wf0Var.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.z8, wueVar), PorterDuff.Mode.MULTIPLY));
                                    textView2.setText(rf6.M0(2131754254, null));
                                    z5 = true;
                                    z6 = z11;
                                }
                                frameLayout.setBackground(ave.d0(ave.u0(ave.c6, wueVar), i, -1));
                                fo5 fo5Var42 = fo5Var;
                                boolean z132 = z4;
                                atomicReference = atomicReference22;
                                frameLayout.setOnClickListener(new bj(atomicReference, ye0Var3, fo5Var42, fybVar, eVar));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, g2i.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                                if (!z5) {
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    bwe.h(ave.B8, wueVar, frameLayout2);
                                    frameLayout2.setTag(R.id.fit_width_tag, Integer.valueOf(z132 ? 1 : 0));
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, g2i.o(-1, 8));
                                }
                                size3 = i10;
                                i9 = i112 + 1;
                                cls4 = cls3;
                                z8 = z6;
                                i = 2;
                                arrayList2 = arrayList3;
                                z = z132 ? 1 : 0;
                                fo5Var = fo5Var42;
                            }
                        }
                        z3 = z9;
                        cls3 = cls2;
                        z5 = false;
                        z6 = true;
                        fybVar = fybVar2;
                        z4 = true;
                        frameLayout.setBackground(ave.d0(ave.u0(ave.c6, wueVar), i, -1));
                        fo5 fo5Var422 = fo5Var;
                        boolean z1322 = z4;
                        atomicReference = atomicReference22;
                        frameLayout.setOnClickListener(new bj(atomicReference, ye0Var3, fo5Var422, fybVar, eVar));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, g2i.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                        if (!z5) {
                        }
                        size3 = i10;
                        i9 = i112 + 1;
                        cls4 = cls3;
                        z8 = z6;
                        i = 2;
                        arrayList2 = arrayList3;
                        z = z1322 ? 1 : 0;
                        fo5Var = fo5Var422;
                    } else {
                        f = 16.0f;
                    }
                    M = pm.M(f);
                    wf0Var.setRoundRadius(M);
                    frameLayout.addView(wf0Var, g2i.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView22 = new TextView(parentActivity);
                    AtomicReference atomicReference222 = atomicReference;
                    boolean z1222 = z;
                    textView22.setLines(z1222 ? 1 : 0);
                    int i1122 = i9;
                    textView22.setTextSize(z1222 ? 1 : 0, f);
                    bwe.X(textView22, ave.y8, wueVar);
                    textView22.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout.addView(textView22, g2i.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                    nd0 nd0Var22 = new nd0((wue) null);
                    nd0Var22.p = 0.8f;
                    if (fybVar2 != null) {
                    }
                    z3 = z9;
                    cls3 = cls2;
                    z5 = false;
                    z6 = true;
                    fybVar = fybVar2;
                    z4 = true;
                    frameLayout.setBackground(ave.d0(ave.u0(ave.c6, wueVar), i, -1));
                    fo5 fo5Var4222 = fo5Var;
                    boolean z13222 = z4;
                    atomicReference = atomicReference222;
                    frameLayout.setOnClickListener(new bj(atomicReference, ye0Var3, fo5Var4222, fybVar, eVar));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, g2i.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                    if (!z5) {
                    }
                    size3 = i10;
                    i9 = i1122 + 1;
                    cls4 = cls3;
                    z8 = z6;
                    i = 2;
                    arrayList2 = arrayList3;
                    z = z13222 ? 1 : 0;
                    fo5Var = fo5Var4222;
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
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                o8Var.setInputMethodMode(2);
                o8Var.setSoftInputMode(0);
                o8Var.getContentView().setFocusableInTouchMode(z14);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(z14);
                int M2 = pm.M(7.0f) - rect.left;
                if (pm.S1()) {
                    int[] iArr = new int[2];
                    fragmentView.getLocationInWindow(iArr);
                    M2 += iArr[0];
                }
                o8Var.showAtLocation(fragmentView, 51, M2, (view.getBottom() - rect.top) - pm.M(1.0f));
                return o8Var;
            }
        } else {
            arrayList = new ArrayList();
            fo5 parentLayout3 = eVar.getParentLayout();
            j3 = 0;
            if (parentLayout3 == null) {
                i = 2;
            } else {
                List pulledDialogs2 = parentLayout3.getPulledDialogs();
                if (pulledDialogs2 != null) {
                    i7 = -1;
                    i = 2;
                    for (int i12 = 0; i12 < pulledDialogs2.size(); i12++) {
                        ye0 ye0Var4 = (ye0) pulledDialogs2.get(i12);
                        if (ye0Var4.e != null && r5.id != j2) {
                            int i13 = ye0Var4.b;
                            if (i13 >= i7) {
                                i7 = i13;
                            }
                            arrayList.add(ye0Var4);
                        }
                    }
                } else {
                    i = 2;
                    i7 = -1;
                }
                if (parentLayout3.getFragmentStack().size() <= 1 || !(parentLayout3.getFragmentStack().get(parentLayout3.getFragmentStack().size() - 2) instanceof l6f)) {
                    ye0 ye0Var5 = new ye0();
                    arrayList.add(ye0Var5);
                    ye0Var5.b = -1;
                    ye0Var5.a = l6f.class;
                    ye0Var5.c = gg7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j));
                } else {
                    ye0 ye0Var6 = new ye0();
                    arrayList.add(ye0Var6);
                    ye0Var6.b = i7 + 1;
                    ye0Var6.a = jl3.class;
                    ye0 ye0Var7 = new ye0();
                    arrayList.add(ye0Var7);
                    ye0Var7.b = -1;
                    ye0Var7.a = l6f.class;
                    ye0Var7.c = gg7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j));
                }
                Collections.sort(arrayList, new wa((byte) 6));
            }
        }
        fo5Var = parentLayout;
        z = true;
        arrayList2 = arrayList;
        if (arrayList2.size() > 0) {
        }
    }
}
