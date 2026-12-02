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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final ls3 E;
    public final ls3 F;
    public final ls3 G;
    public final ls3 H;
    public final ls3 I;
    public boolean J;
    public final String K;
    public final String L;
    public p30 a;
    private int autoDownloadRow;
    public mc9 b;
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
        ls3 ls3Var = ms3.q(this.currentAccount).K;
        this.E = ls3Var;
        ls3 ls3Var2 = ms3.q(this.currentAccount).L;
        this.F = ls3Var2;
        ls3 ls3Var3 = ms3.q(this.currentAccount).M;
        this.G = ls3Var3;
        if (i == 0) {
            this.e = ms3.q(this.currentAccount).Q;
            this.H = ms3.q(this.currentAccount).N;
            this.I = ls3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = ms3.q(i2).R;
            this.H = ms3.q(this.currentAccount).O;
            this.I = ls3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = ms3.q(i2).S;
        this.H = ms3.q(this.currentAccount).P;
        this.I = ls3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.y6));
        hashSet.add(Integer.valueOf(xtb.N6));
        hashSet.add(Integer.valueOf(xtb.M6));
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.g6));
        hashSet.add(Integer.valueOf(xtb.e6));
        hashSet.add(Integer.valueOf(xtb.f6));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        byte b = 2;
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(pf6.M0(2131753809, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(pf6.M0(2131753804, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(pf6.M0(2131753807, null));
        }
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null && ((ActionBarLayout) ro5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 8));
        this.a = new p30(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((yd3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new v86(1, false));
        frameLayout.addView(this.b, tye.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new dv2(this, (byte) 13));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.b, 16, new Class[]{gj5.class, qt7.class, ssa.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.d6));
        arrayList.add(new xub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.O6));
        arrayList.add(new xub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.P6));
        arrayList.add(new xub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.Q6));
        arrayList.add(new xub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.R6));
        arrayList.add(new xub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.S6));
        arrayList.add(new xub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.T6));
        arrayList.add(new xub(this.b, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.M6));
        arrayList.add(new xub(this.b, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.N6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ls3 ls3Var = this.E;
        arrayList.add(ls3Var);
        ls3 ls3Var2 = this.F;
        arrayList.add(ls3Var2);
        ls3 ls3Var3 = this.G;
        arrayList.add(ls3Var3);
        ls3 ls3Var4 = this.H;
        if (!ls3Var4.a(ls3Var) && !ls3Var4.a(ls3Var2) && !ls3Var4.a(ls3Var3)) {
            arrayList.add(ls3Var4);
        }
        Collections.sort(arrayList, new b23((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && ls3Var4.a(ls3Var))) {
            this.d = arrayList.indexOf(ls3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && ls3Var4.a(ls3Var2))) {
                this.d = arrayList.indexOf(ls3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && ls3Var4.a(ls3Var3))) {
                    this.d = arrayList.indexOf(ls3Var3);
                } else {
                    this.d = arrayList.indexOf(ls3Var4);
                }
            }
        }
        mc9 mc9Var = this.b;
        if (mc9Var != null) {
            pd9 L = mc9Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof ssa) {
                    r0((ssa) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void o0(rqb rqbVar, rqb[] rqbVarArr, int i, vp6[] vp6VarArr, uqb[] uqbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            rqbVar.setChecked(!rqbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= rqbVarArr.length) {
                    z = false;
                    break;
                } else if (rqbVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || vp6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            vp6VarArr[0].a(arrayList, z);
            if (vp6VarArr[0].getSize() > 2097152) {
                uqbVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new ei2(animatorSetArr, (byte) 5));
            animatorSetArr[0].setDuration(150L);
            animatorSetArr[0].start();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        n0();
        s0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.J) {
            ms3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        p30 p30Var = this.a;
        if (p30Var != null) {
            p30Var.f();
        }
    }

    public final void p0(rqb[] rqbVarArr, int i, vp6[] vp6VarArr, int i2, uqb[] uqbVarArr, int i3, String str, String str2, sfd sfdVar, View view) {
        int i4 = this.e;
        ls3 ls3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                ls3Var.c(this.E);
            } else if (i4 == 1) {
                ls3Var.c(this.F);
            } else if (i4 == 2) {
                ls3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (rqbVarArr[i5].b.h) {
                int[] iArr = ls3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = ls3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        vp6 vp6Var = vp6VarArr[0];
        if (vp6Var != null) {
            vp6Var.getSize();
            ls3Var.b[i2] = (int) vp6VarArr[0].getSize();
        }
        uqb uqbVar = uqbVarArr[0];
        if (uqbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = uqbVar.e;
            if (i3 == i6) {
                ls3Var.c = r9.h;
            } else {
                ls3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = zg7.s1(this.currentAccount).Y3.edit();
        edit.putString(str, ls3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            ms3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            ms3.q(i7).R = this.e;
        } else {
            ms3.q(i7).S = this.e;
        }
        edit.commit();
        ((ky0) sfdVar.a).w0.run();
        pd9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        ms3.q(this.currentAccount).g();
        this.J = true;
        n0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v17 */
    public final void q0(float f, int i, final View view) {
        ls3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        sfd sfdVar;
        final uqb[] uqbVarArr;
        ?? r15;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        ls3 ls3Var = this.G;
        ls3 ls3Var2 = this.F;
        ls3 ls3Var3 = this.E;
        int i4 = this.f;
        ls3 ls3Var4 = this.H;
        stb stbVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    ls3Var4.c(ls3Var3);
                } else if (i5 == 1) {
                    ls3Var4.c(ls3Var2);
                } else if (i5 == 2) {
                    ls3Var4.c(ls3Var);
                }
            }
            uqb uqbVar = (uqb) view;
            boolean z3 = uqbVar.e.h;
            if (z3 || !ls3Var4.g) {
                ls3Var4.g = !ls3Var4.g;
            } else {
                System.arraycopy(this.I.a, 0, ls3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(ls3Var4.g ? xtb.f6 : xtb.e6));
            boolean z4 = !z3;
            uqbVar.b(xtb.w0(null, ls3Var4.g ? xtb.f6 : xtb.e6, false), z4);
            s0();
            boolean z5 = ls3Var4.g;
            p30 p30Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                p30Var.p(i6, 9);
            } else {
                p30Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = zg7.s1(this.currentAccount).Y3.edit();
            edit.putString(this.K, ls3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                ms3.q(i7).Q = this.e;
            } else if (i4 == 1) {
                ms3.q(i7).R = this.e;
            } else {
                ms3.q(i7).S = this.e;
            }
            edit.commit();
            uqbVar.setChecked(z4);
            ms3.q(this.currentAccount).g();
            this.J = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = ms3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = ms3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = ms3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = ms3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            qt7 qt7Var = (qt7) view;
            boolean z6 = qt7Var.e.h;
            if (i2 == this.storiesRow || ((pf6.a0 && f <= ol.M(76.0f)) || (!pf6.a0 && f >= view.getMeasuredWidth() - ol.M(76.0f)))) {
                ls3 ls3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        ls3Var4.c(ls3Var3);
                    } else if (i11 == 1) {
                        ls3Var4.c(ls3Var2);
                    } else if (i11 == 2) {
                        ls3Var4.c(ls3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= ls3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((ls3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = ls3Var4.a;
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
                    ls3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = zg7.s1(this.currentAccount).Y3.edit();
                edit2.putString(str3, ls3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    ms3.q(i14).Q = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        ms3.q(i14).R = this.e;
                    } else {
                        ms3.q(i14).S = this.e;
                    }
                }
                edit2.commit();
                qt7Var.setChecked(z6 ^ z2);
                mc9 mc9Var = this.b;
                View G = mc9Var.G(view);
                pd9 U = G == null ? null : mc9Var.U(G);
                if (U != null) {
                    this.a.t(U, i2);
                }
                ms3.q(this.currentAccount).g();
                this.J = true;
                n0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            sfd sfdVar2 = new sfd(getParentActivity(), null);
            ky0 ky0Var = (ky0) sfdVar2.a;
            ky0Var.t0 = false;
            ky0Var.u0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((ky0) sfdVar2.a).N = linearLayout;
            gj5 gj5Var = new gj5(getParentActivity(), xtb.n5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                gj5Var.setText(pf6.M0(2131753800, null));
            } else if (i2 == this.videosRow) {
                gj5Var.setText(pf6.M0(2131753789, null));
            } else {
                gj5Var.setText(pf6.M0(2131753821, null));
            }
            linearLayout.addView(gj5Var, tye.c(-2.0f, -1));
            vp6[] vp6VarArr = new vp6[1];
            uqb[] uqbVarArr2 = new uqb[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            rqb[] rqbVarArr = new rqb[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                rqb rqbVar = new rqb(parentActivity);
                boolean z7 = pf6.a0;
                TextView textView = new TextView(parentActivity);
                rqbVar.a = textView;
                vub.X(textView, xtb.j5, stbVar);
                op8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((pf6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                rqbVar.addView(textView, tye.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                rqbVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                rqbVar.addView(checkBoxSquare, tye.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                rqbVarArr[i16] = rqbVar;
                if (i16 == 0) {
                    rqbVar.a(pf6.M0(2131753761, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    rqbVar.a(pf6.M0(2131753759, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    rqbVar.a(pf6.M0(2131753760, null), (o.a[2] & i8) != 0, true);
                } else {
                    rqbVar.a(pf6.M0(2131753762, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                rqbVarArr[i16].setBackgroundDrawable(xtb.L0(false));
                rqb rqbVar2 = rqbVarArr[i16];
                ls3 ls3Var6 = o;
                vp6[] vp6VarArr2 = vp6VarArr;
                int i17 = i2;
                rqb[] rqbVarArr2 = rqbVarArr;
                k83 k83Var = new k83(this, rqbVar, rqbVarArr2, i17, vp6VarArr2, uqbVarArr2, animatorSetArr);
                i2 = i17;
                rqbVar2.setOnClickListener(k83Var);
                linearLayout.addView(rqbVarArr2[i16], tye.c(50.0f, -1));
                i16++;
                vp6VarArr = vp6VarArr2;
                rqbVarArr = rqbVarArr2;
                i15 = 4;
                stbVar = null;
                animatorSetArr = animatorSetArr;
                o = ls3Var6;
            }
            ls3 ls3Var7 = o;
            final rqb[] rqbVarArr3 = rqbVarArr;
            AnimatorSet[] animatorSetArr2 = animatorSetArr;
            final vp6[] vp6VarArr3 = vp6VarArr;
            if (i2 != this.photosRow) {
                grb grbVar = new grb(getParentActivity());
                m83 m83Var = new m83(this, getParentActivity(), i2, grbVar, uqbVarArr2, animatorSetArr2);
                uqb[] uqbVarArr3 = uqbVarArr2;
                vp6VarArr3[0] = m83Var;
                m83Var.setSize(ls3Var7.b[x]);
                linearLayout.addView(vp6VarArr3[0], tye.o(-1, 50));
                View uqbVar2 = new uqb(21, null, getParentActivity(), true);
                uqbVarArr3[0] = uqbVar2;
                linearLayout.addView(uqbVar2, tye.o(-1, 48));
                uqbVarArr3[0].setOnClickListener(new r91(uqbVarArr3, (byte) 25));
                vub.h(xtb.a7, null, grbVar);
                linearLayout.addView(grbVar, tye.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    vp6VarArr3[0].setText(pf6.M0(2131753816, null));
                    uqbVarArr3[0].f(pf6.M0(2131753796, null), ls3Var7.c, false);
                    sfdVar = sfdVar2;
                    grbVar.setText(pf6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, ol.j0(ls3Var7.b[x], false, false)));
                    uqbVarArr = uqbVarArr3;
                } else {
                    sfdVar = sfdVar2;
                    vp6VarArr3[0].setText(pf6.M0(2131753817, null));
                    uqbVarArr3[0].f(pf6.M0(2131753798, null), ls3Var7.d, false);
                    grbVar.setText(pf6.M0(2131753797, null));
                    uqbVarArr = uqbVarArr3;
                }
            } else {
                sfdVar = sfdVar2;
                vp6VarArr3[0] = null;
                uqbVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                vub.h(xtb.d7, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                uqbVarArr = uqbVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r15 = 0;
                        arrayList = null;
                        vp6VarArr3[0].a(null, false);
                        uqbVarArr[0].e(null, false);
                        break;
                    }
                    if (rqbVarArr3[i18].b.h) {
                        arrayList = null;
                        r15 = 0;
                        break;
                    }
                    i18++;
                }
                if (ls3Var7.b[x] <= 2097152) {
                    uqbVarArr[r15].e(arrayList, r15);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
            linearLayout.addView(frameLayout, tye.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = xtb.n5;
            vub.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(ol.o());
            textView2.setText(pf6.M0(2131752562, null).toUpperCase());
            textView2.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
            frameLayout.addView(textView2, tye.e(-2, 36, 51));
            final sfd sfdVar3 = sfdVar;
            textView2.setOnClickListener(new r91(sfdVar3, (byte) 26));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            vub.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(ol.o());
            textView3.setText(pf6.M0(2131745661, null).toUpperCase());
            textView3.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
            frameLayout.addView(textView3, tye.e(-2, 36, 53));
            final String str5 = str;
            final String str6 = str2;
            final int i20 = i2;
            final int i21 = i8;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: l83
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.p0(rqbVarArr3, i21, vp6VarArr3, x, uqbVarArr, i20, str5, str6, sfdVar3, view);
                }
            });
            showDialog((ky0) sfdVar3.a);
        }
    }

    public final void r0(ssa ssaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            ls3 ls3Var = (ls3) arrayList.get(i);
            if (ls3Var == this.E) {
                strArr[i] = pf6.M0(2131753818, null);
            } else if (ls3Var == this.F) {
                strArr[i] = pf6.M0(2131753814, null);
            } else if (ls3Var == this.G) {
                strArr[i] = pf6.M0(2131753819, null);
            } else {
                strArr[i] = pf6.M0(2131753825, null);
            }
        }
        ssaVar.b(this.d, null, strArr);
    }

    public final void s0() {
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
