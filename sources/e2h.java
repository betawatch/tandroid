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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class e2h {
    public static void a(ku1 ku1Var, int i, jlb jlbVar, w8d w8dVar, xvb xvbVar, long j, int i2, int i3) {
        hm5 parentLayout;
        if ((jlbVar == null && w8dVar == null) || (parentLayout = ku1Var.getParentLayout()) == null) {
            return;
        }
        if (parentLayout.getPulledDialogs() == null) {
            parentLayout.setPulledDialogs(new ArrayList());
        }
        for (xe0 xe0Var : parentLayout.getPulledDialogs()) {
            if (xvbVar != null) {
                xvb xvbVar2 = xe0Var.e;
                if (xvbVar2 != null && xvbVar2.id == xvbVar.id) {
                    return;
                }
            } else if (xe0Var.f == j) {
                return;
            }
        }
        xe0 xe0Var2 = new xe0();
        xe0Var2.a = ku1.class;
        xe0Var2.b = i;
        xe0Var2.f = j;
        xe0Var2.h = i3;
        xe0Var2.g = i2;
        xe0Var2.c = jlbVar;
        xe0Var2.d = w8dVar;
        xe0Var2.e = xvbVar;
        parentLayout.getPulledDialogs().add(xe0Var2);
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
    /* JADX WARN: Type inference failed for: r2v25, types: [android.view.View, vf0] */
    /* JADX WARN: Type inference failed for: r8v14, types: [android.graphics.drawable.BitmapDrawable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static o8 b(e eVar, View view, long j, long j2, ave aveVar) {
        long j3;
        int i;
        ArrayList arrayList;
        hm5 hm5Var;
        boolean z;
        int i2;
        boolean z2;
        jlb jlbVar;
        w8d w8dVar;
        long a;
        Class cls;
        w8d w8dVar2;
        int i3;
        int i4;
        List list;
        hm5 hm5Var2;
        hm5 hm5Var3;
        long j4;
        int i5;
        int i6;
        ArrayList arrayList2;
        float f;
        int M;
        Class<ku1> cls2;
        boolean z3;
        Class<ku1> cls3;
        xvb xvbVar;
        boolean z4;
        boolean z5;
        boolean z6;
        Drawable drawable;
        String str;
        ?? r8;
        int i7;
        hm5 parentLayout = eVar.getParentLayout();
        Activity parentActivity = eVar.getParentActivity();
        View fragmentView = eVar.getFragmentView();
        if (parentLayout == null || parentActivity == null || fragmentView == null) {
            return null;
        }
        Class<ku1> cls4 = ku1.class;
        boolean z7 = true;
        if (j2 == 0 || lc2.o0(eVar.getCurrentAccount(), j)) {
            j3 = 0;
            i = 2;
            arrayList = new ArrayList();
            hm5 parentLayout2 = eVar.getParentLayout();
            if (parentLayout2 != null) {
                List fragmentStack = parentLayout2.getFragmentStack();
                List pulledDialogs = parentLayout2.getPulledDialogs();
                if (fragmentStack != null) {
                    int size = fragmentStack.size();
                    int i8 = 0;
                    while (i8 < size) {
                        e eVar2 = (e) fragmentStack.get(i8);
                        if (eVar2 instanceof ku1) {
                            ku1 ku1Var = (ku1) eVar2;
                            if (ku1Var.k4 != 0) {
                                z2 = z7;
                                list = fragmentStack;
                                hm5Var2 = parentLayout;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = hm5Var2;
                                size = i5;
                                z7 = z2;
                            } else if (ku1Var.m8()) {
                                list = fragmentStack;
                                hm5Var2 = parentLayout;
                                z2 = z7;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = hm5Var2;
                                size = i5;
                                z7 = z2;
                            } else {
                                jlbVar = ku1Var.e;
                                w8dVar2 = ku1Var.l();
                                a = ku1Var.a();
                                z2 = z7;
                                i3 = ku1Var.db;
                                i4 = ku1Var.eb;
                                cls = cls4;
                                list = fragmentStack;
                                hm5Var3 = parentLayout;
                                j4 = a;
                                if (j4 != j || (j == 0 && hif.D(w8dVar2))) {
                                    hm5Var2 = hm5Var3;
                                    i5 = size;
                                    i8++;
                                    fragmentStack = list;
                                    parentLayout = hm5Var2;
                                    size = i5;
                                    z7 = z2;
                                } else {
                                    hm5Var2 = hm5Var3;
                                    i5 = size;
                                    while (true) {
                                        if (i6 < arrayList.size()) {
                                            i6 = ((xe0) arrayList.get(i6)).f != j4 ? i6 + 1 : 0;
                                        } else {
                                            xe0 xe0Var = new xe0();
                                            xe0Var.a = cls;
                                            xe0Var.b = i8;
                                            xe0Var.c = jlbVar;
                                            xe0Var.d = w8dVar2;
                                            xe0Var.f = j4;
                                            xe0Var.g = i3;
                                            xe0Var.h = i4;
                                            if (jlbVar != null || w8dVar2 != null) {
                                                arrayList.add(xe0Var);
                                            }
                                        }
                                    }
                                    i8++;
                                    fragmentStack = list;
                                    parentLayout = hm5Var2;
                                    size = i5;
                                    z7 = z2;
                                }
                            }
                        } else {
                            z2 = z7;
                            if (eVar2 instanceof ProfileActivity) {
                                ProfileActivity profileActivity = (ProfileActivity) eVar2;
                                jlbVar = profileActivity.I2;
                                try {
                                    w8dVar = profileActivity.z2.user;
                                } catch (Exception unused) {
                                    w8dVar = null;
                                }
                                a = profileActivity.a();
                                cls = ProfileActivity.class;
                                w8dVar2 = w8dVar;
                                i3 = 0;
                                i4 = 0;
                                list = fragmentStack;
                                hm5Var3 = parentLayout;
                                j4 = a;
                                if (j4 != j) {
                                }
                                hm5Var2 = hm5Var3;
                                i5 = size;
                                i8++;
                                fragmentStack = list;
                                parentLayout = hm5Var2;
                                size = i5;
                                z7 = z2;
                            }
                            list = fragmentStack;
                            hm5Var2 = parentLayout;
                            i5 = size;
                            i8++;
                            fragmentStack = list;
                            parentLayout = hm5Var2;
                            size = i5;
                            z7 = z2;
                        }
                    }
                }
                hm5Var = parentLayout;
                z = z7;
                if (pulledDialogs != null) {
                    for (int size2 = pulledDialogs.size() - 1; size2 >= 0; size2--) {
                        xe0 xe0Var2 = (xe0) pulledDialogs.get(size2);
                        if (xe0Var2.f != j) {
                            while (true) {
                                if (i2 >= arrayList.size()) {
                                    arrayList.add(xe0Var2);
                                    break;
                                }
                                i2 = ((xe0) arrayList.get(i2)).f != xe0Var2.f ? i2 + 1 : 0;
                            }
                        }
                    }
                }
                Collections.sort(arrayList, new wa((byte) 5));
                arrayList2 = arrayList;
                if (arrayList2.size() > 0) {
                    return null;
                }
                ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 0, aveVar, parentActivity);
                Rect rect = new Rect();
                eVar.getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert4).mutate().getPadding(rect);
                fwe.h(eve.A8, aveVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                AtomicReference atomicReference = new AtomicReference();
                int size3 = arrayList2.size();
                boolean z8 = false;
                int i9 = 0;
                while (i9 < size3) {
                    boolean z9 = i9 == 0 ? z : false;
                    boolean z10 = i9 == size3 + (-1) ? z : false;
                    xe0 xe0Var3 = (xe0) arrayList2.get(i9);
                    jlb jlbVar2 = xe0Var3.c;
                    w8d w8dVar3 = xe0Var3.d;
                    xvb xvbVar2 = xe0Var3.e;
                    ArrayList arrayList3 = arrayList2;
                    ?? frameLayout = new FrameLayout(parentActivity);
                    int i10 = size3;
                    frameLayout.setMinimumWidth(pm.M(200.0f));
                    ?? vf0Var = new vf0(parentActivity);
                    boolean z11 = z8;
                    if (jlbVar2 != null) {
                        f = 16.0f;
                        if (jlbVar2.forum) {
                            M = pm.M(8.0f);
                            vf0Var.setRoundRadius(M);
                            frameLayout.addView(vf0Var, f2i.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                            TextView textView = new TextView(parentActivity);
                            AtomicReference atomicReference2 = atomicReference;
                            boolean z12 = z;
                            textView.setLines(z12 ? 1 : 0);
                            int i11 = i9;
                            textView.setTextSize(z12 ? 1 : 0, f);
                            fwe.X(textView, eve.y8, aveVar);
                            textView.setEllipsize(TextUtils.TruncateAt.END);
                            frameLayout.addView(textView, f2i.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                            md0 md0Var = new md0((ave) null);
                            md0Var.p = 0.8f;
                            if (xvbVar2 != null) {
                            }
                            z3 = z9;
                            cls3 = cls2;
                            z5 = false;
                            z6 = true;
                            xvbVar = xvbVar2;
                            z4 = true;
                            frameLayout.setBackground(eve.d0(eve.u0(eve.c6, aveVar), i, -1));
                            hm5 hm5Var4 = hm5Var;
                            boolean z13 = z4;
                            atomicReference = atomicReference2;
                            frameLayout.setOnClickListener(new aj(atomicReference, xe0Var3, hm5Var4, xvbVar, eVar));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, f2i.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                            if (!z5) {
                            }
                            size3 = i10;
                            i9 = i11 + 1;
                            cls4 = cls3;
                            z8 = z6;
                            i = 2;
                            arrayList2 = arrayList3;
                            z = z13 ? 1 : 0;
                            hm5Var = hm5Var4;
                        }
                    } else if (w8dVar3 == null) {
                        f = 16.0f;
                        vf0Var.setRoundRadius(0);
                        frameLayout.addView(vf0Var, f2i.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(parentActivity);
                        AtomicReference atomicReference22 = atomicReference;
                        boolean z122 = z;
                        textView2.setLines(z122 ? 1 : 0);
                        int i112 = i9;
                        textView2.setTextSize(z122 ? 1 : 0, f);
                        fwe.X(textView2, eve.y8, aveVar);
                        textView2.setEllipsize(TextUtils.TruncateAt.END);
                        frameLayout.addView(textView2, f2i.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                        md0 md0Var2 = new md0((ave) null);
                        md0Var2.p = 0.8f;
                        if (xvbVar2 != null) {
                            if (xvbVar2.id == 1) {
                                vf0Var.setImageDrawable(dp4.c(fragmentView.getContext(), 1.0f, eve.u0(eve.ld, aveVar), false));
                                cls2 = cls4;
                            } else if (xvbVar2.icon_emoji_id != j3) {
                                cls2 = cls4;
                                vf0Var.setAnimatedEmojiDrawable(new en(10, eVar.getCurrentAccount(), xvbVar2.icon_emoji_id));
                            } else {
                                cls2 = cls4;
                                vf0Var.setImageDrawable(dp4.e(xvbVar2));
                            }
                            textView2.setText(xvbVar2.title);
                        } else {
                            cls2 = cls4;
                            if (jlbVar2 != null) {
                                eVar.getCurrentAccount();
                                md0Var2.o(jlbVar2);
                                cob cobVar = jlbVar2.photo;
                                if (cobVar != null && (r8 = cobVar.strippedBitmap) != 0) {
                                    md0Var2 = r8;
                                }
                                eVar.getCurrentAccount();
                                vf0Var.m(vo5.a(1, jlbVar2), "50_50", md0Var2, jlbVar2);
                                textView2.setText(jlbVar2.title);
                            } else {
                                if (w8dVar3 != null) {
                                    u9d u9dVar = w8dVar3.photo;
                                    if (u9dVar == null || (drawable = u9dVar.strippedBitmap) == null) {
                                        drawable = md0Var2;
                                    }
                                    z3 = z9;
                                    cls3 = cls2;
                                    if (xe0Var3.a == cls3 && hif.D(w8dVar3)) {
                                        str = md6.M0(2131745430, null);
                                        md0Var2.f(1);
                                        vf0Var.setImageDrawable(md0Var2);
                                    } else if (hif.B(w8dVar3)) {
                                        str = md6.M0(2131745795, null);
                                        md0Var2.f(12);
                                        vf0Var.setImageDrawable(md0Var2);
                                    } else {
                                        if (hif.z(w8dVar3)) {
                                            str = md6.M0(2131748970, null);
                                            eVar.getCurrentAccount();
                                            md0Var2.p(w8dVar3);
                                            xvbVar = xvbVar2;
                                            z4 = true;
                                            vf0Var.m(vo5.l(eVar.getCurrentAccount(), 1, w8dVar3), "50_50", md0Var2, w8dVar3);
                                        } else {
                                            xvbVar = xvbVar2;
                                            z4 = true;
                                            String r = hif.r(w8dVar3);
                                            eVar.getCurrentAccount();
                                            md0Var2.p(w8dVar3);
                                            vf0Var.m(vo5.l(eVar.getCurrentAccount(), 1, w8dVar3), "50_50", drawable, w8dVar3);
                                            str = r;
                                        }
                                        textView2.setText(str);
                                        z6 = z4;
                                        z5 = false;
                                    }
                                    xvbVar = xvbVar2;
                                    z4 = true;
                                    textView2.setText(str);
                                    z6 = z4;
                                    z5 = false;
                                } else {
                                    z3 = z9;
                                    cls3 = cls2;
                                    xvbVar = xvbVar2;
                                    z4 = true;
                                    vf0Var.setImageDrawable(parentActivity.getDrawable(R.drawable.msg_viewchats).mutate());
                                    vf0Var.u(pm.M(24.0f), pm.M(24.0f));
                                    vf0Var.setColorFilter(new PorterDuffColorFilter(eve.u0(eve.z8, aveVar), PorterDuff.Mode.MULTIPLY));
                                    textView2.setText(md6.M0(2131754254, null));
                                    z5 = true;
                                    z6 = z11;
                                }
                                frameLayout.setBackground(eve.d0(eve.u0(eve.c6, aveVar), i, -1));
                                hm5 hm5Var42 = hm5Var;
                                boolean z132 = z4;
                                atomicReference = atomicReference22;
                                frameLayout.setOnClickListener(new aj(atomicReference, xe0Var3, hm5Var42, xvbVar, eVar));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, f2i.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                                if (!z5) {
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    fwe.h(eve.B8, aveVar, frameLayout2);
                                    frameLayout2.setTag(R.id.fit_width_tag, Integer.valueOf(z132 ? 1 : 0));
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, f2i.o(-1, 8));
                                }
                                size3 = i10;
                                i9 = i112 + 1;
                                cls4 = cls3;
                                z8 = z6;
                                i = 2;
                                arrayList2 = arrayList3;
                                z = z132 ? 1 : 0;
                                hm5Var = hm5Var42;
                            }
                        }
                        z3 = z9;
                        cls3 = cls2;
                        z5 = false;
                        z6 = true;
                        xvbVar = xvbVar2;
                        z4 = true;
                        frameLayout.setBackground(eve.d0(eve.u0(eve.c6, aveVar), i, -1));
                        hm5 hm5Var422 = hm5Var;
                        boolean z1322 = z4;
                        atomicReference = atomicReference22;
                        frameLayout.setOnClickListener(new aj(atomicReference, xe0Var3, hm5Var422, xvbVar, eVar));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, f2i.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                        if (!z5) {
                        }
                        size3 = i10;
                        i9 = i112 + 1;
                        cls4 = cls3;
                        z8 = z6;
                        i = 2;
                        arrayList2 = arrayList3;
                        z = z1322 ? 1 : 0;
                        hm5Var = hm5Var422;
                    } else {
                        f = 16.0f;
                    }
                    M = pm.M(f);
                    vf0Var.setRoundRadius(M);
                    frameLayout.addView(vf0Var, f2i.i(32.0f, 32.0f, 8388627, 8.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView22 = new TextView(parentActivity);
                    AtomicReference atomicReference222 = atomicReference;
                    boolean z1222 = z;
                    textView22.setLines(z1222 ? 1 : 0);
                    int i1122 = i9;
                    textView22.setTextSize(z1222 ? 1 : 0, f);
                    fwe.X(textView22, eve.y8, aveVar);
                    textView22.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout.addView(textView22, f2i.i(-1.0f, -2.0f, 8388627, 52.0f, 0.0f, 8.0f, 0.0f));
                    md0 md0Var22 = new md0((ave) null);
                    md0Var22.p = 0.8f;
                    if (xvbVar2 != null) {
                    }
                    z3 = z9;
                    cls3 = cls2;
                    z5 = false;
                    z6 = true;
                    xvbVar = xvbVar2;
                    z4 = true;
                    frameLayout.setBackground(eve.d0(eve.u0(eve.c6, aveVar), i, -1));
                    hm5 hm5Var4222 = hm5Var;
                    boolean z13222 = z4;
                    atomicReference = atomicReference222;
                    frameLayout.setOnClickListener(new aj(atomicReference, xe0Var3, hm5Var4222, xvbVar, eVar));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, f2i.q(-1, 44, 0.0f, 0, 0, !z3 ? 3 : 0, 0, !z10 ? 3 : 0));
                    if (!z5) {
                    }
                    size3 = i10;
                    i9 = i1122 + 1;
                    cls4 = cls3;
                    z8 = z6;
                    i = 2;
                    arrayList2 = arrayList3;
                    z = z13222 ? 1 : 0;
                    hm5Var = hm5Var4222;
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
            hm5 parentLayout3 = eVar.getParentLayout();
            j3 = 0;
            if (parentLayout3 == null) {
                i = 2;
            } else {
                List pulledDialogs2 = parentLayout3.getPulledDialogs();
                if (pulledDialogs2 != null) {
                    i7 = -1;
                    i = 2;
                    for (int i12 = 0; i12 < pulledDialogs2.size(); i12++) {
                        xe0 xe0Var4 = (xe0) pulledDialogs2.get(i12);
                        if (xe0Var4.e != null && r5.id != j2) {
                            int i13 = xe0Var4.b;
                            if (i13 >= i7) {
                                i7 = i13;
                            }
                            arrayList.add(xe0Var4);
                        }
                    }
                } else {
                    i = 2;
                    i7 = -1;
                }
                if (parentLayout3.getFragmentStack().size() <= 1 || !(parentLayout3.getFragmentStack().get(parentLayout3.getFragmentStack().size() - 2) instanceof n6f)) {
                    xe0 xe0Var5 = new xe0();
                    arrayList.add(xe0Var5);
                    xe0Var5.b = -1;
                    xe0Var5.a = n6f.class;
                    xe0Var5.c = rd7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j));
                } else {
                    xe0 xe0Var6 = new xe0();
                    arrayList.add(xe0Var6);
                    xe0Var6.b = i7 + 1;
                    xe0Var6.a = dk3.class;
                    xe0 xe0Var7 = new xe0();
                    arrayList.add(xe0Var7);
                    xe0Var7.b = -1;
                    xe0Var7.a = n6f.class;
                    xe0Var7.c = rd7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j));
                }
                Collections.sort(arrayList, new wa((byte) 6));
            }
        }
        hm5Var = parentLayout;
        z = true;
        arrayList2 = arrayList;
        if (arrayList2.size() > 0) {
        }
    }
}
