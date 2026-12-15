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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final ht3 E;
    public final ht3 F;
    public final ht3 G;
    public final ht3 H;
    public final ht3 I;
    public boolean J;
    public final String K;
    public final String L;
    public t82 a;
    private int autoDownloadRow;
    public ag9 b;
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
        ht3 ht3Var = it3.q(this.currentAccount).K;
        this.E = ht3Var;
        ht3 ht3Var2 = it3.q(this.currentAccount).L;
        this.F = ht3Var2;
        ht3 ht3Var3 = it3.q(this.currentAccount).M;
        this.G = ht3Var3;
        if (i == 0) {
            this.e = it3.q(this.currentAccount).Q;
            this.H = it3.q(this.currentAccount).N;
            this.I = ht3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = it3.q(i2).R;
            this.H = it3.q(this.currentAccount).O;
            this.I = ht3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = it3.q(i2).S;
        this.H = it3.q(this.currentAccount).P;
        this.I = ht3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.s6));
        hashSet.add(Integer.valueOf(vxb.H6));
        hashSet.add(Integer.valueOf(vxb.G6));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.a6));
        hashSet.add(Integer.valueOf(vxb.Y5));
        hashSet.add(Integer.valueOf(vxb.Z5));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(fi6.M0(2131753810, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(fi6.M0(2131753805, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(fi6.M0(2131753808, null));
        }
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 9));
        this.a = new t82(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ag9 ag9Var = new ag9(context, null);
        this.b = ag9Var;
        ag9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((ve3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new lb6(1, false));
        frameLayout.addView(this.b, x2f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ow2(this, (byte) 12));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.b, 16, new Class[]{tl5.class, zw7.class, mwa.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.I6));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.J6));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.K6));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.L6));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.M6));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.N6));
        arrayList.add(new zyb(this.b, 0, new Class[]{zw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.G6));
        arrayList.add(new zyb(this.b, 0, new Class[]{zw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.H6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void o0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ht3 ht3Var = this.E;
        arrayList.add(ht3Var);
        ht3 ht3Var2 = this.F;
        arrayList.add(ht3Var2);
        ht3 ht3Var3 = this.G;
        arrayList.add(ht3Var3);
        ht3 ht3Var4 = this.H;
        if (!ht3Var4.a(ht3Var) && !ht3Var4.a(ht3Var2) && !ht3Var4.a(ht3Var3)) {
            arrayList.add(ht3Var4);
        }
        Collections.sort(arrayList, new v23((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && ht3Var4.a(ht3Var))) {
            this.d = arrayList.indexOf(ht3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && ht3Var4.a(ht3Var2))) {
                this.d = arrayList.indexOf(ht3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && ht3Var4.a(ht3Var3))) {
                    this.d = arrayList.indexOf(ht3Var3);
                } else {
                    this.d = arrayList.indexOf(ht3Var4);
                }
            }
        }
        ag9 ag9Var = this.b;
        if (ag9Var != null) {
            bh9 M = ag9Var.M(this.usageProgressRow);
            if (M != null) {
                View view = M.a;
                if (view instanceof mwa) {
                    s0((mwa) view);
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
            it3.q(this.currentAccount).w(this.f);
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

    public final void p0(qub qubVar, qub[] qubVarArr, int i, ms6[] ms6VarArr, tub[] tubVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            qubVar.setChecked(!qubVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= qubVarArr.length) {
                    z = false;
                    break;
                } else if (qubVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || ms6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ms6VarArr[0].a(arrayList, z);
            if (ms6VarArr[0].getSize() > 2097152) {
                tubVarArr[0].e(arrayList, z);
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

    public final void q0(qub[] qubVarArr, int i, ms6[] ms6VarArr, int i2, tub[] tubVarArr, int i3, String str, String str2, rjd rjdVar, View view) {
        int i4 = this.e;
        ht3 ht3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                ht3Var.c(this.E);
            } else if (i4 == 1) {
                ht3Var.c(this.F);
            } else if (i4 == 2) {
                ht3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (qubVarArr[i5].b.h) {
                int[] iArr = ht3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = ht3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        ms6 ms6Var = ms6VarArr[0];
        if (ms6Var != null) {
            ms6Var.getSize();
            ht3Var.b[i2] = (int) ms6VarArr[0].getSize();
        }
        tub tubVar = tubVarArr[0];
        if (tubVar != null) {
            int i6 = this.videosRow;
            Switch r9 = tubVar.e;
            if (i3 == i6) {
                ht3Var.c = r9.h;
            } else {
                ht3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = ij7.s1(this.currentAccount).a4.edit();
        edit.putString(str, ht3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            it3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            it3.q(i7).R = this.e;
        } else {
            it3.q(i7).S = this.e;
        }
        edit.commit();
        ((vy0) rjdVar.a).w0.run();
        bh9 I = this.b.I(view);
        if (I != null) {
            this.h = true;
            this.a.t(I, i3);
            this.h = false;
        }
        it3.q(this.currentAccount).g();
        this.J = true;
        o0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v20 */
    public final void r0(float f, int i, final View view) {
        ht3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        final tub[] tubVarArr;
        ?? r12;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        ht3 ht3Var = this.G;
        ht3 ht3Var2 = this.F;
        ht3 ht3Var3 = this.E;
        int i4 = this.f;
        ht3 ht3Var4 = this.H;
        rxb rxbVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    ht3Var4.c(ht3Var3);
                } else if (i5 == 1) {
                    ht3Var4.c(ht3Var2);
                } else if (i5 == 2) {
                    ht3Var4.c(ht3Var);
                }
            }
            tub tubVar = (tub) view;
            boolean z3 = tubVar.e.h;
            if (z3 || !ht3Var4.g) {
                ht3Var4.g = !ht3Var4.g;
            } else {
                System.arraycopy(this.I.a, 0, ht3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(ht3Var4.g ? vxb.Z5 : vxb.Y5));
            boolean z4 = !z3;
            tubVar.b(vxb.v0(null, ht3Var4.g ? vxb.Z5 : vxb.Y5, false), z4);
            t0();
            boolean z5 = ht3Var4.g;
            t82 t82Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                t82Var.p(i6, 9);
            } else {
                t82Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = ij7.s1(this.currentAccount).a4.edit();
            edit.putString(this.K, ht3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                it3.q(i7).Q = this.e;
            } else if (i4 == 1) {
                it3.q(i7).R = this.e;
            } else {
                it3.q(i7).S = this.e;
            }
            edit.commit();
            tubVar.setChecked(z4);
            it3.q(this.currentAccount).g();
            this.J = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = it3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = it3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = it3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = it3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            zw7 zw7Var = (zw7) view;
            boolean z6 = zw7Var.e.h;
            if (i2 == this.storiesRow || ((fi6.a0 && f <= bm.M(76.0f)) || (!fi6.a0 && f >= view.getMeasuredWidth() - bm.M(76.0f)))) {
                ht3 ht3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        ht3Var4.c(ht3Var3);
                    } else if (i11 == 1) {
                        ht3Var4.c(ht3Var2);
                    } else if (i11 == 2) {
                        ht3Var4.c(ht3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= ht3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((ht3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = ht3Var4.a;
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
                    ht3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = ij7.s1(this.currentAccount).a4.edit();
                edit2.putString(str3, ht3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    it3.q(i14).Q = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        it3.q(i14).R = this.e;
                    } else {
                        it3.q(i14).S = this.e;
                    }
                }
                edit2.commit();
                zw7Var.setChecked(z6 ^ z2);
                ag9 ag9Var = this.b;
                View H = ag9Var.H(view);
                bh9 V = H == null ? null : ag9Var.V(H);
                if (V != null) {
                    this.a.t(V, i2);
                }
                it3.q(this.currentAccount).g();
                this.J = true;
                o0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            final rjd rjdVar = new rjd(getParentActivity(), (rxb) null);
            Object obj = rjdVar.a;
            vy0 vy0Var = (vy0) obj;
            vy0Var.t0 = false;
            vy0Var.u0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((vy0) obj).N = linearLayout;
            tl5 tl5Var = new tl5(getParentActivity(), vxb.h5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                tl5Var.setText(fi6.M0(2131753801, null));
            } else if (i2 == this.videosRow) {
                tl5Var.setText(fi6.M0(2131753790, null));
            } else {
                tl5Var.setText(fi6.M0(2131753822, null));
            }
            linearLayout.addView(tl5Var, x2f.c(-2.0f, -1));
            ms6[] ms6VarArr = new ms6[1];
            tub[] tubVarArr2 = new tub[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            qub[] qubVarArr = new qub[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                qub qubVar = new qub(parentActivity);
                boolean z7 = fi6.a0;
                TextView textView = new TextView(parentActivity);
                qubVar.a = textView;
                ms6[] ms6VarArr2 = ms6VarArr;
                xyb.X(textView, vxb.d5, rxbVar);
                zs8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((fi6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                qubVar.addView(textView, x2f.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                qubVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                qubVar.addView(checkBoxSquare, x2f.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                qubVarArr[i16] = qubVar;
                if (i16 == 0) {
                    qubVar.a(fi6.M0(2131753762, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    qubVar.a(fi6.M0(2131753760, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    qubVar.a(fi6.M0(2131753761, null), (o.a[2] & i8) != 0, true);
                } else {
                    qubVar.a(fi6.M0(2131753763, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                qubVarArr[i16].setBackgroundDrawable(vxb.K0(false));
                qub qubVar2 = qubVarArr[i16];
                ht3 ht3Var6 = o;
                int i17 = i2;
                qub[] qubVarArr2 = qubVarArr;
                g93 g93Var = new g93(this, qubVar, qubVarArr2, i17, ms6VarArr2, tubVarArr2, animatorSetArr);
                i2 = i17;
                qubVar2.setOnClickListener(g93Var);
                linearLayout.addView(qubVarArr2[i16], x2f.c(50.0f, -1));
                i16++;
                o = ht3Var6;
                qubVarArr = qubVarArr2;
                ms6VarArr = ms6VarArr2;
                i15 = 4;
                rxbVar = null;
            }
            ht3 ht3Var7 = o;
            final ms6[] ms6VarArr3 = ms6VarArr;
            final qub[] qubVarArr3 = qubVarArr;
            if (i2 != this.photosRow) {
                fvb fvbVar = new fvb(getParentActivity());
                i93 i93Var = new i93(this, getParentActivity(), i2, fvbVar, tubVarArr2, animatorSetArr);
                tub[] tubVarArr3 = tubVarArr2;
                ms6VarArr3[0] = i93Var;
                i93Var.setSize(ht3Var7.b[x]);
                linearLayout.addView(ms6VarArr3[0], x2f.o(-1, 50));
                View tubVar2 = new tub(21, null, getParentActivity(), true);
                tubVarArr3[0] = tubVar2;
                linearLayout.addView(tubVar2, x2f.o(-1, 48));
                tubVarArr3[0].setOnClickListener(new x81(tubVarArr3, (byte) 26));
                xyb.h(vxb.U6, null, fvbVar);
                linearLayout.addView(fvbVar, x2f.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    ms6VarArr3[0].setText(fi6.M0(2131753817, null));
                    tubVarArr3[0].f(fi6.M0(2131753797, null), ht3Var7.c, false);
                    fvbVar.setText(fi6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, bm.j0(ht3Var7.b[x], false, false)));
                    ht3Var7 = ht3Var7;
                    tubVarArr = tubVarArr3;
                } else {
                    ms6VarArr3[0].setText(fi6.M0(2131753818, null));
                    tubVarArr3[0].f(fi6.M0(2131753799, null), ht3Var7.d, false);
                    fvbVar.setText(fi6.M0(2131753798, null));
                    tubVarArr = tubVarArr3;
                }
            } else {
                ms6VarArr3[0] = null;
                tubVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                xyb.h(vxb.X6, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                tubVarArr = tubVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r12 = 0;
                        arrayList = null;
                        ms6VarArr3[0].a(null, false);
                        tubVarArr[0].e(null, false);
                        break;
                    }
                    if (qubVarArr3[i18].b.h) {
                        arrayList = null;
                        r12 = 0;
                        break;
                    }
                    i18++;
                }
                if (ht3Var7.b[x] <= 2097152) {
                    tubVarArr[r12].e(arrayList, r12);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            linearLayout.addView(frameLayout, x2f.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = vxb.h5;
            xyb.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(bm.o());
            textView2.setText(fi6.M0(2131752564, null).toUpperCase());
            textView2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            frameLayout.addView(textView2, x2f.e(-2, 36, 51));
            textView2.setOnClickListener(new x81(rjdVar, (byte) 27));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            xyb.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(bm.o());
            textView3.setText(fi6.M0(2131745586, null).toUpperCase());
            textView3.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            frameLayout.addView(textView3, x2f.e(-2, 36, 53));
            final int i20 = i2;
            final int i21 = i8;
            final String str5 = str;
            final String str6 = str2;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: h93
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.q0(qubVarArr3, i21, ms6VarArr3, x, tubVarArr, i20, str5, str6, rjdVar, view);
                }
            });
            showDialog((vy0) obj);
        }
    }

    public final void s0(mwa mwaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            ht3 ht3Var = (ht3) arrayList.get(i);
            if (ht3Var == this.E) {
                strArr[i] = fi6.M0(2131753819, null);
            } else if (ht3Var == this.F) {
                strArr[i] = fi6.M0(2131753815, null);
            } else if (ht3Var == this.G) {
                strArr[i] = fi6.M0(2131753820, null);
            } else {
                strArr[i] = fi6.M0(2131753826, null);
            }
        }
        mwaVar.b(this.d, null, strArr);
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
