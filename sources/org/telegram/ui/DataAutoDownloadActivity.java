package org.telegram.ui;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.DataAutoDownloadActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final jt3 E;
    public final jt3 F;
    public final jt3 G;
    public final jt3 H;
    public final jt3 I;
    public boolean J;
    public final String K;
    public final String L;
    public t82 a;
    private int autoDownloadRow;
    public dg9 b;
    public final ArrayList c;
    public int d;
    public int e;
    public final int f;
    private int filesRow;
    public boolean h;
    public boolean n;
    private int photosRow;
    public int r;
    public int s;
    private int storiesRow;
    private int usageProgressRow;
    private int videosRow;
    public int w;
    public int x;
    public int y;

    public DataAutoDownloadActivity(int i) {
        super(null);
        this.c = new ArrayList();
        this.d = 1;
        this.f = i;
        jt3 jt3Var = kt3.q(this.currentAccount).K;
        this.E = jt3Var;
        jt3 jt3Var2 = kt3.q(this.currentAccount).L;
        this.F = jt3Var2;
        jt3 jt3Var3 = kt3.q(this.currentAccount).M;
        this.G = jt3Var3;
        if (i == 0) {
            this.e = kt3.q(this.currentAccount).Q;
            this.H = kt3.q(this.currentAccount).N;
            this.I = jt3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = kt3.q(i2).R;
            this.H = kt3.q(this.currentAccount).O;
            this.I = jt3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = kt3.q(i2).S;
        this.H = kt3.q(this.currentAccount).P;
        this.I = jt3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.s6));
        hashSet.add(Integer.valueOf(cyb.H6));
        hashSet.add(Integer.valueOf(cyb.G6));
        hashSet.add(Integer.valueOf(cyb.v6));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.a6));
        hashSet.add(Integer.valueOf(cyb.Y5));
        hashSet.add(Integer.valueOf(cyb.Z5));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(hi6.M0(2131753810, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(hi6.M0(2131753805, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(hi6.M0(2131753808, null));
        }
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && ((ActionBarLayout) fr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 9));
        this.a = new t82(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        dg9 dg9Var = new dg9(context, null);
        this.b = dg9Var;
        dg9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((ve3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new nb6(1, false));
        frameLayout.addView(this.b, h3f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ow2(this, (byte) 12));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.b, 16, new Class[]{vl5.class, cx7.class, pwa.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.X5));
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.I6));
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.J6));
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.K6));
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.L6));
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.M6));
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.N6));
        arrayList.add(new gzb(this.b, 0, new Class[]{cx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.G6));
        arrayList.add(new gzb(this.b, 0, new Class[]{cx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.H6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void o0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        jt3 jt3Var = this.E;
        arrayList.add(jt3Var);
        jt3 jt3Var2 = this.F;
        arrayList.add(jt3Var2);
        jt3 jt3Var3 = this.G;
        arrayList.add(jt3Var3);
        jt3 jt3Var4 = this.H;
        if (!jt3Var4.a(jt3Var) && !jt3Var4.a(jt3Var2) && !jt3Var4.a(jt3Var3)) {
            arrayList.add(jt3Var4);
        }
        Collections.sort(arrayList, new v23((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && jt3Var4.a(jt3Var))) {
            this.d = arrayList.indexOf(jt3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && jt3Var4.a(jt3Var2))) {
                this.d = arrayList.indexOf(jt3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && jt3Var4.a(jt3Var3))) {
                    this.d = arrayList.indexOf(jt3Var3);
                } else {
                    this.d = arrayList.indexOf(jt3Var4);
                }
            }
        }
        dg9 dg9Var = this.b;
        if (dg9Var != null) {
            eh9 M = dg9Var.M(this.usageProgressRow);
            if (M != null) {
                View view = M.a;
                if (view instanceof pwa) {
                    s0((pwa) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        o0();
        t0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.J) {
            kt3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.a;
        if (t82Var != null) {
            t82Var.f();
        }
    }

    public final void p0(xub xubVar, xub[] xubVarArr, int i, os6[] os6VarArr, avb[] avbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            xubVar.setChecked(!xubVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= xubVarArr.length) {
                    z = false;
                    break;
                } else if (xubVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || os6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            os6VarArr[0].a(arrayList, z);
            if (os6VarArr[0].getSize() > 2097152) {
                avbVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new zi2(animatorSetArr, (byte) 5));
            animatorSetArr[0].setDuration(150L);
            animatorSetArr[0].start();
        }
    }

    public final void q0(xub[] xubVarArr, int i, os6[] os6VarArr, int i2, avb[] avbVarArr, int i3, String str, String str2, akd akdVar, View view) {
        int i4 = this.e;
        jt3 jt3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                jt3Var.c(this.E);
            } else if (i4 == 1) {
                jt3Var.c(this.F);
            } else if (i4 == 2) {
                jt3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (xubVarArr[i5].b.h) {
                int[] iArr = jt3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = jt3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        os6 os6Var = os6VarArr[0];
        if (os6Var != null) {
            os6Var.getSize();
            jt3Var.b[i2] = (int) os6VarArr[0].getSize();
        }
        avb avbVar = avbVarArr[0];
        if (avbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = avbVar.e;
            if (i3 == i6) {
                jt3Var.c = r9.h;
            } else {
                jt3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = lj7.s1(this.currentAccount).a4.edit();
        edit.putString(str, jt3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            kt3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            kt3.q(i7).R = this.e;
        } else {
            kt3.q(i7).S = this.e;
        }
        edit.commit();
        ((vy0) akdVar.a).w0.run();
        eh9 I = this.b.I(view);
        if (I != null) {
            this.h = true;
            this.a.t(I, i3);
            this.h = false;
        }
        kt3.q(this.currentAccount).g();
        this.J = true;
        o0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v20 */
    public final void r0(float f, int i, final View view) {
        jt3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        final avb[] avbVarArr;
        ?? r12;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        jt3 jt3Var = this.G;
        jt3 jt3Var2 = this.F;
        jt3 jt3Var3 = this.E;
        int i4 = this.f;
        jt3 jt3Var4 = this.H;
        yxb yxbVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    jt3Var4.c(jt3Var3);
                } else if (i5 == 1) {
                    jt3Var4.c(jt3Var2);
                } else if (i5 == 2) {
                    jt3Var4.c(jt3Var);
                }
            }
            avb avbVar = (avb) view;
            boolean z3 = avbVar.e.h;
            if (z3 || !jt3Var4.g) {
                jt3Var4.g = !jt3Var4.g;
            } else {
                System.arraycopy(this.I.a, 0, jt3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(jt3Var4.g ? cyb.Z5 : cyb.Y5));
            boolean z4 = !z3;
            avbVar.b(cyb.v0(null, jt3Var4.g ? cyb.Z5 : cyb.Y5, false), z4);
            t0();
            boolean z5 = jt3Var4.g;
            t82 t82Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                t82Var.p(i6, 9);
            } else {
                t82Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = lj7.s1(this.currentAccount).a4.edit();
            edit.putString(this.K, jt3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                kt3.q(i7).Q = this.e;
            } else if (i4 == 1) {
                kt3.q(i7).R = this.e;
            } else {
                kt3.q(i7).S = this.e;
            }
            edit.commit();
            avbVar.setChecked(z4);
            kt3.q(this.currentAccount).g();
            this.J = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = kt3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = kt3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = kt3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = kt3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            cx7 cx7Var = (cx7) view;
            boolean z6 = cx7Var.e.h;
            if (i2 == this.storiesRow || ((hi6.a0 && f <= bm.M(76.0f)) || (!hi6.a0 && f >= view.getMeasuredWidth() - bm.M(76.0f)))) {
                jt3 jt3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        jt3Var4.c(jt3Var3);
                    } else if (i11 == 1) {
                        jt3Var4.c(jt3Var2);
                    } else if (i11 == 2) {
                        jt3Var4.c(jt3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= jt3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((jt3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = jt3Var4.a;
                        if (i13 >= iArr.length) {
                            break;
                        }
                        if (z6) {
                            iArr[i13] = iArr[i13] & (~i10);
                        } else if (!z) {
                            iArr[i13] = iArr[i13] | i10;
                        }
                        i13++;
                    }
                } else {
                    jt3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = lj7.s1(this.currentAccount).a4.edit();
                edit2.putString(str3, jt3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    kt3.q(i14).Q = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        kt3.q(i14).R = this.e;
                    } else {
                        kt3.q(i14).S = this.e;
                    }
                }
                edit2.commit();
                cx7Var.setChecked(z6 ^ z2);
                dg9 dg9Var = this.b;
                View H = dg9Var.H(view);
                eh9 V = H == null ? null : dg9Var.V(H);
                if (V != null) {
                    this.a.t(V, i2);
                }
                kt3.q(this.currentAccount).g();
                this.J = true;
                o0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            final akd akdVar = new akd(getParentActivity(), (yxb) null);
            Object obj = akdVar.a;
            vy0 vy0Var = (vy0) obj;
            vy0Var.t0 = false;
            vy0Var.u0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((vy0) obj).N = linearLayout;
            vl5 vl5Var = new vl5(getParentActivity(), cyb.h5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                vl5Var.setText(hi6.M0(2131753801, null));
            } else if (i2 == this.videosRow) {
                vl5Var.setText(hi6.M0(2131753790, null));
            } else {
                vl5Var.setText(hi6.M0(2131753822, null));
            }
            linearLayout.addView(vl5Var, h3f.c(-2.0f, -1));
            os6[] os6VarArr = new os6[1];
            avb[] avbVarArr2 = new avb[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            xub[] xubVarArr = new xub[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                xub xubVar = new xub(parentActivity);
                boolean z7 = hi6.a0;
                TextView textView = new TextView(parentActivity);
                xubVar.a = textView;
                os6[] os6VarArr2 = os6VarArr;
                ezb.X(textView, cyb.d5, yxbVar);
                ct8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((hi6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                xubVar.addView(textView, h3f.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                xubVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                xubVar.addView(checkBoxSquare, h3f.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                xubVarArr[i16] = xubVar;
                if (i16 == 0) {
                    xubVar.a(hi6.M0(2131753762, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    xubVar.a(hi6.M0(2131753760, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    xubVar.a(hi6.M0(2131753761, null), (o.a[2] & i8) != 0, true);
                } else {
                    xubVar.a(hi6.M0(2131753763, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                xubVarArr[i16].setBackgroundDrawable(cyb.K0(false));
                xub xubVar2 = xubVarArr[i16];
                jt3 jt3Var6 = o;
                int i17 = i2;
                xub[] xubVarArr2 = xubVarArr;
                g93 g93Var = new g93(this, xubVar, xubVarArr2, i17, os6VarArr2, avbVarArr2, animatorSetArr);
                i2 = i17;
                xubVar2.setOnClickListener(g93Var);
                linearLayout.addView(xubVarArr2[i16], h3f.c(50.0f, -1));
                i16++;
                o = jt3Var6;
                xubVarArr = xubVarArr2;
                os6VarArr = os6VarArr2;
                i15 = 4;
                yxbVar = null;
            }
            jt3 jt3Var7 = o;
            final os6[] os6VarArr3 = os6VarArr;
            final xub[] xubVarArr3 = xubVarArr;
            if (i2 != this.photosRow) {
                mvb mvbVar = new mvb(getParentActivity());
                i93 i93Var = new i93(this, getParentActivity(), i2, mvbVar, avbVarArr2, animatorSetArr);
                avb[] avbVarArr3 = avbVarArr2;
                os6VarArr3[0] = i93Var;
                i93Var.setSize(jt3Var7.b[x]);
                linearLayout.addView(os6VarArr3[0], h3f.o(-1, 50));
                View avbVar2 = new avb(21, null, getParentActivity(), true);
                avbVarArr3[0] = avbVar2;
                linearLayout.addView(avbVar2, h3f.o(-1, 48));
                avbVarArr3[0].setOnClickListener(new x81(avbVarArr3, (byte) 26));
                ezb.h(cyb.U6, null, mvbVar);
                linearLayout.addView(mvbVar, h3f.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    os6VarArr3[0].setText(hi6.M0(2131753817, null));
                    avbVarArr3[0].f(hi6.M0(2131753797, null), jt3Var7.c, false);
                    mvbVar.setText(hi6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, bm.j0(jt3Var7.b[x], false, false)));
                    jt3Var7 = jt3Var7;
                    avbVarArr = avbVarArr3;
                } else {
                    os6VarArr3[0].setText(hi6.M0(2131753818, null));
                    avbVarArr3[0].f(hi6.M0(2131753799, null), jt3Var7.d, false);
                    mvbVar.setText(hi6.M0(2131753798, null));
                    avbVarArr = avbVarArr3;
                }
            } else {
                os6VarArr3[0] = null;
                avbVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                ezb.h(cyb.X6, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                avbVarArr = avbVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r12 = 0;
                        arrayList = null;
                        os6VarArr3[0].a(null, false);
                        avbVarArr[0].e(null, false);
                        break;
                    }
                    if (xubVarArr3[i18].b.h) {
                        arrayList = null;
                        r12 = 0;
                        break;
                    }
                    i18++;
                }
                if (jt3Var7.b[x] <= 2097152) {
                    avbVarArr[r12].e(arrayList, r12);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            linearLayout.addView(frameLayout, h3f.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = cyb.h5;
            ezb.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(bm.o());
            textView2.setText(hi6.M0(2131752564, null).toUpperCase());
            textView2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            frameLayout.addView(textView2, h3f.e(-2, 36, 51));
            textView2.setOnClickListener(new x81(akdVar, (byte) 27));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            ezb.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(bm.o());
            textView3.setText(hi6.M0(2131745586, null).toUpperCase());
            textView3.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            frameLayout.addView(textView3, h3f.e(-2, 36, 53));
            final int i20 = i2;
            final int i21 = i8;
            final String str5 = str;
            final String str6 = str2;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: h93
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.q0(xubVarArr3, i21, os6VarArr3, x, avbVarArr, i20, str5, str6, akdVar, view);
                }
            });
            showDialog((vy0) obj);
        }
    }

    public final void s0(pwa pwaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            jt3 jt3Var = (jt3) arrayList.get(i);
            if (jt3Var == this.E) {
                strArr[i] = hi6.M0(2131753819, null);
            } else if (jt3Var == this.F) {
                strArr[i] = hi6.M0(2131753815, null);
            } else if (jt3Var == this.G) {
                strArr[i] = hi6.M0(2131753820, null);
            } else {
                strArr[i] = hi6.M0(2131753826, null);
            }
        }
        pwaVar.b(this.d, null, strArr);
    }

    public final void t0() {
        this.autoDownloadRow = 0;
        this.y = 2;
        this.n = true;
        if (!this.H.g) {
            this.r = -1;
            this.usageProgressRow = -1;
            this.s = -1;
            this.w = -1;
            this.photosRow = -1;
            this.videosRow = -1;
            this.filesRow = -1;
            this.storiesRow = -1;
            this.x = -1;
            return;
        }
        this.r = 2;
        this.usageProgressRow = 3;
        this.s = 4;
        this.w = 5;
        this.photosRow = 6;
        this.videosRow = 7;
        this.filesRow = 8;
        this.storiesRow = 9;
        this.y = 11;
        this.x = 10;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
