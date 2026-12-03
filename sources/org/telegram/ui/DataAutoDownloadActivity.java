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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
    public lc9 b;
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
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.N6));
        hashSet.add(Integer.valueOf(wtb.M6));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.g6));
        hashSet.add(Integer.valueOf(wtb.e6));
        hashSet.add(Integer.valueOf(wtb.f6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        byte b = 2;
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(of6.M0(2131753809, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(of6.M0(2131753804, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(of6.M0(2131753807, null));
        }
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 8));
        this.a = new p30(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        lc9 lc9Var = new lc9(context, null);
        this.b = lc9Var;
        lc9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((yd3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new u86(1, false));
        frameLayout.addView(this.b, sye.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new dv2(this, (byte) 13));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 16, new Class[]{fj5.class, pt7.class, rsa.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.O6));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.P6));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.Q6));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.R6));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.S6));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.T6));
        arrayList.add(new wub(this.b, 0, new Class[]{pt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.b, 0, new Class[]{pt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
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
        lc9 lc9Var = this.b;
        if (lc9Var != null) {
            od9 L = lc9Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof rsa) {
                    r0((rsa) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void o0(qqb qqbVar, qqb[] qqbVarArr, int i, up6[] up6VarArr, tqb[] tqbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            qqbVar.setChecked(!qqbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= qqbVarArr.length) {
                    z = false;
                    break;
                } else if (qqbVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || up6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            up6VarArr[0].a(arrayList, z);
            if (up6VarArr[0].getSize() > 2097152) {
                tqbVarArr[0].e(arrayList, z);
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

    public final void p0(qqb[] qqbVarArr, int i, up6[] up6VarArr, int i2, tqb[] tqbVarArr, int i3, String str, String str2, rfd rfdVar, View view) {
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
            if (qqbVarArr[i5].b.h) {
                int[] iArr = ls3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = ls3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        up6 up6Var = up6VarArr[0];
        if (up6Var != null) {
            up6Var.getSize();
            ls3Var.b[i2] = (int) up6VarArr[0].getSize();
        }
        tqb tqbVar = tqbVarArr[0];
        if (tqbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = tqbVar.e;
            if (i3 == i6) {
                ls3Var.c = r9.h;
            } else {
                ls3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = yg7.s1(this.currentAccount).Y3.edit();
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
        ((ky0) rfdVar.a).w0.run();
        od9 H = this.b.H(view);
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
        rfd rfdVar;
        final tqb[] tqbVarArr;
        ?? r15;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        ls3 ls3Var = this.G;
        ls3 ls3Var2 = this.F;
        ls3 ls3Var3 = this.E;
        int i4 = this.f;
        ls3 ls3Var4 = this.H;
        rtb rtbVar = null;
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
            tqb tqbVar = (tqb) view;
            boolean z3 = tqbVar.e.h;
            if (z3 || !ls3Var4.g) {
                ls3Var4.g = !ls3Var4.g;
            } else {
                System.arraycopy(this.I.a, 0, ls3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(ls3Var4.g ? wtb.f6 : wtb.e6));
            boolean z4 = !z3;
            tqbVar.b(wtb.w0(null, ls3Var4.g ? wtb.f6 : wtb.e6, false), z4);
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
            SharedPreferences.Editor edit = yg7.s1(this.currentAccount).Y3.edit();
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
            tqbVar.setChecked(z4);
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
            pt7 pt7Var = (pt7) view;
            boolean z6 = pt7Var.e.h;
            if (i2 == this.storiesRow || ((of6.a0 && f <= ol.M(76.0f)) || (!of6.a0 && f >= view.getMeasuredWidth() - ol.M(76.0f)))) {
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
                SharedPreferences.Editor edit2 = yg7.s1(this.currentAccount).Y3.edit();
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
                pt7Var.setChecked(z6 ^ z2);
                lc9 lc9Var = this.b;
                View G = lc9Var.G(view);
                od9 U = G == null ? null : lc9Var.U(G);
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
            rfd rfdVar2 = new rfd(getParentActivity(), null);
            ky0 ky0Var = (ky0) rfdVar2.a;
            ky0Var.t0 = false;
            ky0Var.u0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((ky0) rfdVar2.a).N = linearLayout;
            fj5 fj5Var = new fj5(getParentActivity(), wtb.n5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                fj5Var.setText(of6.M0(2131753800, null));
            } else if (i2 == this.videosRow) {
                fj5Var.setText(of6.M0(2131753789, null));
            } else {
                fj5Var.setText(of6.M0(2131753821, null));
            }
            linearLayout.addView(fj5Var, sye.c(-2.0f, -1));
            up6[] up6VarArr = new up6[1];
            tqb[] tqbVarArr2 = new tqb[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            qqb[] qqbVarArr = new qqb[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                qqb qqbVar = new qqb(parentActivity);
                boolean z7 = of6.a0;
                TextView textView = new TextView(parentActivity);
                qqbVar.a = textView;
                uub.X(textView, wtb.j5, rtbVar);
                np8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((of6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                qqbVar.addView(textView, sye.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                qqbVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                qqbVar.addView(checkBoxSquare, sye.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                qqbVarArr[i16] = qqbVar;
                if (i16 == 0) {
                    qqbVar.a(of6.M0(2131753761, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    qqbVar.a(of6.M0(2131753759, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    qqbVar.a(of6.M0(2131753760, null), (o.a[2] & i8) != 0, true);
                } else {
                    qqbVar.a(of6.M0(2131753762, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                qqbVarArr[i16].setBackgroundDrawable(wtb.L0(false));
                qqb qqbVar2 = qqbVarArr[i16];
                ls3 ls3Var6 = o;
                up6[] up6VarArr2 = up6VarArr;
                int i17 = i2;
                qqb[] qqbVarArr2 = qqbVarArr;
                k83 k83Var = new k83(this, qqbVar, qqbVarArr2, i17, up6VarArr2, tqbVarArr2, animatorSetArr);
                i2 = i17;
                qqbVar2.setOnClickListener(k83Var);
                linearLayout.addView(qqbVarArr2[i16], sye.c(50.0f, -1));
                i16++;
                up6VarArr = up6VarArr2;
                qqbVarArr = qqbVarArr2;
                i15 = 4;
                rtbVar = null;
                animatorSetArr = animatorSetArr;
                o = ls3Var6;
            }
            ls3 ls3Var7 = o;
            final qqb[] qqbVarArr3 = qqbVarArr;
            AnimatorSet[] animatorSetArr2 = animatorSetArr;
            final up6[] up6VarArr3 = up6VarArr;
            if (i2 != this.photosRow) {
                frb frbVar = new frb(getParentActivity());
                m83 m83Var = new m83(this, getParentActivity(), i2, frbVar, tqbVarArr2, animatorSetArr2);
                tqb[] tqbVarArr3 = tqbVarArr2;
                up6VarArr3[0] = m83Var;
                m83Var.setSize(ls3Var7.b[x]);
                linearLayout.addView(up6VarArr3[0], sye.o(-1, 50));
                View tqbVar2 = new tqb(21, null, getParentActivity(), true);
                tqbVarArr3[0] = tqbVar2;
                linearLayout.addView(tqbVar2, sye.o(-1, 48));
                tqbVarArr3[0].setOnClickListener(new r91(tqbVarArr3, (byte) 25));
                uub.h(wtb.a7, null, frbVar);
                linearLayout.addView(frbVar, sye.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    up6VarArr3[0].setText(of6.M0(2131753816, null));
                    tqbVarArr3[0].f(of6.M0(2131753796, null), ls3Var7.c, false);
                    rfdVar = rfdVar2;
                    frbVar.setText(of6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, ol.j0(ls3Var7.b[x], false, false)));
                    tqbVarArr = tqbVarArr3;
                } else {
                    rfdVar = rfdVar2;
                    up6VarArr3[0].setText(of6.M0(2131753817, null));
                    tqbVarArr3[0].f(of6.M0(2131753798, null), ls3Var7.d, false);
                    frbVar.setText(of6.M0(2131753797, null));
                    tqbVarArr = tqbVarArr3;
                }
            } else {
                rfdVar = rfdVar2;
                up6VarArr3[0] = null;
                tqbVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                uub.h(wtb.d7, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                tqbVarArr = tqbVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r15 = 0;
                        arrayList = null;
                        up6VarArr3[0].a(null, false);
                        tqbVarArr[0].e(null, false);
                        break;
                    }
                    if (qqbVarArr3[i18].b.h) {
                        arrayList = null;
                        r15 = 0;
                        break;
                    }
                    i18++;
                }
                if (ls3Var7.b[x] <= 2097152) {
                    tqbVarArr[r15].e(arrayList, r15);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
            linearLayout.addView(frameLayout, sye.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = wtb.n5;
            uub.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(ol.o());
            textView2.setText(of6.M0(2131752562, null).toUpperCase());
            textView2.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
            frameLayout.addView(textView2, sye.e(-2, 36, 51));
            final rfd rfdVar3 = rfdVar;
            textView2.setOnClickListener(new r91(rfdVar3, (byte) 26));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            uub.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(ol.o());
            textView3.setText(of6.M0(2131745661, null).toUpperCase());
            textView3.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
            frameLayout.addView(textView3, sye.e(-2, 36, 53));
            final String str5 = str;
            final String str6 = str2;
            final int i20 = i2;
            final int i21 = i8;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: l83
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.p0(qqbVarArr3, i21, up6VarArr3, x, tqbVarArr, i20, str5, str6, rfdVar3, view);
                }
            });
            showDialog((ky0) rfdVar3.a);
        }
    }

    public final void r0(rsa rsaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            ls3 ls3Var = (ls3) arrayList.get(i);
            if (ls3Var == this.E) {
                strArr[i] = of6.M0(2131753818, null);
            } else if (ls3Var == this.F) {
                strArr[i] = of6.M0(2131753814, null);
            } else if (ls3Var == this.G) {
                strArr[i] = of6.M0(2131753819, null);
            } else {
                strArr[i] = of6.M0(2131753825, null);
            }
        }
        rsaVar.b(this.d, null, strArr);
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
