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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final nt3 E;
    public final nt3 F;
    public final nt3 G;
    public final nt3 H;
    public final nt3 I;
    public boolean J;
    public final String K;
    public final String L;
    public o82 a;
    private int autoDownloadRow;
    public bi9 b;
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
        nt3 nt3Var = ot3.q(this.currentAccount).K;
        this.E = nt3Var;
        nt3 nt3Var2 = ot3.q(this.currentAccount).L;
        this.F = nt3Var2;
        nt3 nt3Var3 = ot3.q(this.currentAccount).M;
        this.G = nt3Var3;
        if (i == 0) {
            this.e = ot3.q(this.currentAccount).Q;
            this.H = ot3.q(this.currentAccount).N;
            this.I = nt3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = ot3.q(i2).R;
            this.H = ot3.q(this.currentAccount).O;
            this.I = nt3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = ot3.q(i2).S;
        this.H = ot3.q(this.currentAccount).P;
        this.I = nt3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.H6));
        hashSet.add(Integer.valueOf(p0c.G6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.a6));
        hashSet.add(Integer.valueOf(p0c.Y5));
        hashSet.add(Integer.valueOf(p0c.Z5));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(wi6.M0(2131753810, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(wi6.M0(2131753805, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(wi6.M0(2131753808, null));
        }
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 9));
        this.a = new o82(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((qe3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new cc6(1, false));
        frameLayout.addView(this.b, o6f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new uv2(this, (byte) 13));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.b, 16, new Class[]{jm5.class, iy7.class, rya.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.I6));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.J6));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.K6));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.L6));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.M6));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.N6));
        arrayList.add(new t1c(this.b, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.G6));
        arrayList.add(new t1c(this.b, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.H6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        nt3 nt3Var = this.E;
        arrayList.add(nt3Var);
        nt3 nt3Var2 = this.F;
        arrayList.add(nt3Var2);
        nt3 nt3Var3 = this.G;
        arrayList.add(nt3Var3);
        nt3 nt3Var4 = this.H;
        if (!nt3Var4.a(nt3Var) && !nt3Var4.a(nt3Var2) && !nt3Var4.a(nt3Var3)) {
            arrayList.add(nt3Var4);
        }
        Collections.sort(arrayList, new t23((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && nt3Var4.a(nt3Var))) {
            this.d = arrayList.indexOf(nt3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && nt3Var4.a(nt3Var2))) {
                this.d = arrayList.indexOf(nt3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && nt3Var4.a(nt3Var3))) {
                    this.d = arrayList.indexOf(nt3Var3);
                } else {
                    this.d = arrayList.indexOf(nt3Var4);
                }
            }
        }
        bi9 bi9Var = this.b;
        if (bi9Var != null) {
            cj9 N = bi9Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof rya) {
                    s0((rya) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        n0();
        t0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.J) {
            ot3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        o82 o82Var = this.a;
        if (o82Var != null) {
            o82Var.f();
        }
    }

    public final void p0(hxb hxbVar, hxb[] hxbVarArr, int i, ut6[] ut6VarArr, kxb[] kxbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            hxbVar.setChecked(!hxbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= hxbVarArr.length) {
                    z = false;
                    break;
                } else if (hxbVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || ut6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ut6VarArr[0].a(arrayList, z);
            if (ut6VarArr[0].getSize() > 2097152) {
                kxbVarArr[0].e(arrayList, z);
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

    public final void q0(hxb[] hxbVarArr, int i, ut6[] ut6VarArr, int i2, kxb[] kxbVarArr, int i3, String str, String str2, mnd mndVar, View view) {
        int i4 = this.e;
        nt3 nt3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                nt3Var.c(this.E);
            } else if (i4 == 1) {
                nt3Var.c(this.F);
            } else if (i4 == 2) {
                nt3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (hxbVarArr[i5].b.h) {
                int[] iArr = nt3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = nt3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        ut6 ut6Var = ut6VarArr[0];
        if (ut6Var != null) {
            ut6Var.getSize();
            nt3Var.b[i2] = (int) ut6VarArr[0].getSize();
        }
        kxb kxbVar = kxbVarArr[0];
        if (kxbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = kxbVar.e;
            if (i3 == i6) {
                nt3Var.c = r9.h;
            } else {
                nt3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = pk7.u1(this.currentAccount).a4.edit();
        edit.putString(str, nt3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            ot3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            ot3.q(i7).R = this.e;
        } else {
            ot3.q(i7).S = this.e;
        }
        edit.commit();
        ((ry0) mndVar.b).w0.run();
        cj9 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        ot3.q(this.currentAccount).g();
        this.J = true;
        n0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v20 */
    public final void r0(float f, int i, final View view) {
        nt3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        final kxb[] kxbVarArr;
        ?? r12;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        nt3 nt3Var = this.G;
        nt3 nt3Var2 = this.F;
        nt3 nt3Var3 = this.E;
        int i4 = this.f;
        nt3 nt3Var4 = this.H;
        k0c k0cVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    nt3Var4.c(nt3Var3);
                } else if (i5 == 1) {
                    nt3Var4.c(nt3Var2);
                } else if (i5 == 2) {
                    nt3Var4.c(nt3Var);
                }
            }
            kxb kxbVar = (kxb) view;
            boolean z3 = kxbVar.e.h;
            if (z3 || !nt3Var4.g) {
                nt3Var4.g = !nt3Var4.g;
            } else {
                System.arraycopy(this.I.a, 0, nt3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(nt3Var4.g ? p0c.Z5 : p0c.Y5));
            boolean z4 = !z3;
            kxbVar.b(p0c.v0(null, nt3Var4.g ? p0c.Z5 : p0c.Y5, false), z4);
            t0();
            boolean z5 = nt3Var4.g;
            o82 o82Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                o82Var.p(i6, 9);
            } else {
                o82Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = pk7.u1(this.currentAccount).a4.edit();
            edit.putString(this.K, nt3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                ot3.q(i7).Q = this.e;
            } else if (i4 == 1) {
                ot3.q(i7).R = this.e;
            } else {
                ot3.q(i7).S = this.e;
            }
            edit.commit();
            kxbVar.setChecked(z4);
            ot3.q(this.currentAccount).g();
            this.J = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = ot3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = ot3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = ot3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = ot3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            iy7 iy7Var = (iy7) view;
            boolean z6 = iy7Var.e.h;
            if (i2 == this.storiesRow || ((wi6.a0 && f <= bm.M(76.0f)) || (!wi6.a0 && f >= view.getMeasuredWidth() - bm.M(76.0f)))) {
                nt3 nt3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        nt3Var4.c(nt3Var3);
                    } else if (i11 == 1) {
                        nt3Var4.c(nt3Var2);
                    } else if (i11 == 2) {
                        nt3Var4.c(nt3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= nt3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((nt3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = nt3Var4.a;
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
                    nt3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = pk7.u1(this.currentAccount).a4.edit();
                edit2.putString(str3, nt3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    ot3.q(i14).Q = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        ot3.q(i14).R = this.e;
                    } else {
                        ot3.q(i14).S = this.e;
                    }
                }
                edit2.commit();
                iy7Var.setChecked(z6 ^ z2);
                bi9 bi9Var = this.b;
                View I = bi9Var.I(view);
                cj9 W = I == null ? null : bi9Var.W(I);
                if (W != null) {
                    this.a.t(W, i2);
                }
                ot3.q(this.currentAccount).g();
                this.J = true;
                n0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            final mnd mndVar = new mnd(getParentActivity(), (k0c) null);
            Object obj = mndVar.b;
            ry0 ry0Var = (ry0) obj;
            ry0Var.t0 = false;
            ry0Var.u0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((ry0) obj).N = linearLayout;
            jm5 jm5Var = new jm5(getParentActivity(), p0c.h5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                jm5Var.setText(wi6.M0(2131753801, null));
            } else if (i2 == this.videosRow) {
                jm5Var.setText(wi6.M0(2131753790, null));
            } else {
                jm5Var.setText(wi6.M0(2131753822, null));
            }
            linearLayout.addView(jm5Var, o6f.c(-2.0f, -1));
            ut6[] ut6VarArr = new ut6[1];
            kxb[] kxbVarArr2 = new kxb[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            hxb[] hxbVarArr = new hxb[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                hxb hxbVar = new hxb(parentActivity);
                boolean z7 = wi6.a0;
                TextView textView = new TextView(parentActivity);
                hxbVar.a = textView;
                ut6[] ut6VarArr2 = ut6VarArr;
                r1c.X(textView, p0c.d5, k0cVar);
                vu8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((wi6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                hxbVar.addView(textView, o6f.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                hxbVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                hxbVar.addView(checkBoxSquare, o6f.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                hxbVarArr[i16] = hxbVar;
                if (i16 == 0) {
                    hxbVar.a(wi6.M0(2131753762, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    hxbVar.a(wi6.M0(2131753760, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    hxbVar.a(wi6.M0(2131753761, null), (o.a[2] & i8) != 0, true);
                } else {
                    hxbVar.a(wi6.M0(2131753763, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                hxbVarArr[i16].setBackgroundDrawable(p0c.L0(false));
                hxb hxbVar2 = hxbVarArr[i16];
                nt3 nt3Var6 = o;
                int i17 = i2;
                hxb[] hxbVarArr2 = hxbVarArr;
                b93 b93Var = new b93(this, hxbVar, hxbVarArr2, i17, ut6VarArr2, kxbVarArr2, animatorSetArr);
                i2 = i17;
                hxbVar2.setOnClickListener(b93Var);
                linearLayout.addView(hxbVarArr2[i16], o6f.c(50.0f, -1));
                i16++;
                o = nt3Var6;
                hxbVarArr = hxbVarArr2;
                ut6VarArr = ut6VarArr2;
                i15 = 4;
                k0cVar = null;
            }
            nt3 nt3Var7 = o;
            final ut6[] ut6VarArr3 = ut6VarArr;
            final hxb[] hxbVarArr3 = hxbVarArr;
            if (i2 != this.photosRow) {
                wxb wxbVar = new wxb(getParentActivity());
                d93 d93Var = new d93(this, getParentActivity(), i2, wxbVar, kxbVarArr2, animatorSetArr);
                kxb[] kxbVarArr3 = kxbVarArr2;
                ut6VarArr3[0] = d93Var;
                d93Var.setSize(nt3Var7.b[x]);
                linearLayout.addView(ut6VarArr3[0], o6f.o(-1, 50));
                View kxbVar2 = new kxb(21, null, getParentActivity(), true);
                kxbVarArr3[0] = kxbVar2;
                linearLayout.addView(kxbVar2, o6f.o(-1, 48));
                kxbVarArr3[0].setOnClickListener(new u81(kxbVarArr3, (byte) 26));
                r1c.h(p0c.U6, null, wxbVar);
                linearLayout.addView(wxbVar, o6f.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    ut6VarArr3[0].setText(wi6.M0(2131753817, null));
                    kxbVarArr3[0].f(wi6.M0(2131753797, null), nt3Var7.c, false);
                    wxbVar.setText(wi6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, bm.j0(nt3Var7.b[x], false, false)));
                    nt3Var7 = nt3Var7;
                    kxbVarArr = kxbVarArr3;
                } else {
                    ut6VarArr3[0].setText(wi6.M0(2131753818, null));
                    kxbVarArr3[0].f(wi6.M0(2131753799, null), nt3Var7.d, false);
                    wxbVar.setText(wi6.M0(2131753798, null));
                    kxbVarArr = kxbVarArr3;
                }
            } else {
                ut6VarArr3[0] = null;
                kxbVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                r1c.h(p0c.X6, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                kxbVarArr = kxbVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r12 = 0;
                        arrayList = null;
                        ut6VarArr3[0].a(null, false);
                        kxbVarArr[0].e(null, false);
                        break;
                    }
                    if (hxbVarArr3[i18].b.h) {
                        arrayList = null;
                        r12 = 0;
                        break;
                    }
                    i18++;
                }
                if (nt3Var7.b[x] <= 2097152) {
                    kxbVarArr[r12].e(arrayList, r12);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            linearLayout.addView(frameLayout, o6f.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = p0c.h5;
            r1c.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(bm.o());
            textView2.setText(wi6.M0(2131752564, null).toUpperCase());
            textView2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            frameLayout.addView(textView2, o6f.e(-2, 36, 51));
            textView2.setOnClickListener(new u81(mndVar, (byte) 27));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            r1c.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(bm.o());
            textView3.setText(wi6.M0(2131745536, null).toUpperCase());
            textView3.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            frameLayout.addView(textView3, o6f.e(-2, 36, 53));
            final int i20 = i2;
            final int i21 = i8;
            final String str5 = str;
            final String str6 = str2;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: c93
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.q0(hxbVarArr3, i21, ut6VarArr3, x, kxbVarArr, i20, str5, str6, mndVar, view);
                }
            });
            showDialog((ry0) obj);
        }
    }

    public final void s0(rya ryaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            nt3 nt3Var = (nt3) arrayList.get(i);
            if (nt3Var == this.E) {
                strArr[i] = wi6.M0(2131753819, null);
            } else if (nt3Var == this.F) {
                strArr[i] = wi6.M0(2131753815, null);
            } else if (nt3Var == this.G) {
                strArr[i] = wi6.M0(2131753820, null);
            } else {
                strArr[i] = wi6.M0(2131753826, null);
            }
        }
        ryaVar.b(this.d, null, strArr);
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
