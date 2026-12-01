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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final sr3 E;
    public final sr3 F;
    public final sr3 G;
    public final sr3 H;
    public final sr3 I;
    public boolean J;
    public final String K;
    public final String L;
    public c30 a;
    private int autoDownloadRow;
    public tb9 b;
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
        sr3 sr3Var = tr3.q(this.currentAccount).K;
        this.E = sr3Var;
        sr3 sr3Var2 = tr3.q(this.currentAccount).L;
        this.F = sr3Var2;
        sr3 sr3Var3 = tr3.q(this.currentAccount).M;
        this.G = sr3Var3;
        if (i == 0) {
            this.e = tr3.q(this.currentAccount).Q;
            this.H = tr3.q(this.currentAccount).N;
            this.I = sr3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = tr3.q(i2).R;
            this.H = tr3.q(this.currentAccount).O;
            this.I = sr3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = tr3.q(i2).S;
        this.H = tr3.q(this.currentAccount).P;
        this.I = sr3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.N6));
        hashSet.add(Integer.valueOf(ctb.M6));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.g6));
        hashSet.add(Integer.valueOf(ctb.e6));
        hashSet.add(Integer.valueOf(ctb.f6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        byte b = 2;
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(ve6.M0(2131753809, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(ve6.M0(2131753804, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(ve6.M0(2131753807, null));
        }
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 8));
        this.a = new c30(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        tb9 tb9Var = new tb9(context, null);
        this.b = tb9Var;
        tb9Var.x1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((fd3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new b86(1, false));
        frameLayout.addView(this.b, uxe.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ku2(this, (byte) 13));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.b, 16, new Class[]{mi5.class, zs7.class, yra.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        arrayList.add(new cub(this.b, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.O6));
        arrayList.add(new cub(this.b, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.P6));
        arrayList.add(new cub(this.b, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.Q6));
        arrayList.add(new cub(this.b, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.R6));
        arrayList.add(new cub(this.b, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.S6));
        arrayList.add(new cub(this.b, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.T6));
        arrayList.add(new cub(this.b, 0, new Class[]{zs7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.M6));
        arrayList.add(new cub(this.b, 0, new Class[]{zs7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.N6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        sr3 sr3Var = this.E;
        arrayList.add(sr3Var);
        sr3 sr3Var2 = this.F;
        arrayList.add(sr3Var2);
        sr3 sr3Var3 = this.G;
        arrayList.add(sr3Var3);
        sr3 sr3Var4 = this.H;
        if (!sr3Var4.a(sr3Var) && !sr3Var4.a(sr3Var2) && !sr3Var4.a(sr3Var3)) {
            arrayList.add(sr3Var4);
        }
        Collections.sort(arrayList, new i13((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && sr3Var4.a(sr3Var))) {
            this.d = arrayList.indexOf(sr3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && sr3Var4.a(sr3Var2))) {
                this.d = arrayList.indexOf(sr3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && sr3Var4.a(sr3Var3))) {
                    this.d = arrayList.indexOf(sr3Var3);
                } else {
                    this.d = arrayList.indexOf(sr3Var4);
                }
            }
        }
        tb9 tb9Var = this.b;
        if (tb9Var != null) {
            yc9 L = tb9Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof yra) {
                    q0((yra) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void n0(wpb wpbVar, wpb[] wpbVarArr, int i, cp6[] cp6VarArr, zpb[] zpbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            wpbVar.setChecked(!wpbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= wpbVarArr.length) {
                    z = false;
                    break;
                } else if (wpbVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || cp6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            cp6VarArr[0].a(arrayList, z);
            if (cp6VarArr[0].getSize() > 2097152) {
                zpbVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new rh2(animatorSetArr, (byte) 5));
            animatorSetArr[0].setDuration(150L);
            animatorSetArr[0].start();
        }
    }

    public final void o0(wpb[] wpbVarArr, int i, cp6[] cp6VarArr, int i2, zpb[] zpbVarArr, int i3, String str, String str2, red redVar, View view) {
        int i4 = this.e;
        sr3 sr3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                sr3Var.c(this.E);
            } else if (i4 == 1) {
                sr3Var.c(this.F);
            } else if (i4 == 2) {
                sr3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (wpbVarArr[i5].b.h) {
                int[] iArr = sr3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = sr3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        cp6 cp6Var = cp6VarArr[0];
        if (cp6Var != null) {
            cp6Var.getSize();
            sr3Var.b[i2] = (int) cp6VarArr[0].getSize();
        }
        zpb zpbVar = zpbVarArr[0];
        if (zpbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = zpbVar.e;
            if (i3 == i6) {
                sr3Var.c = r9.h;
            } else {
                sr3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = fg7.s1(this.currentAccount).Y3.edit();
        edit.putString(str, sr3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            tr3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            tr3.q(i7).R = this.e;
        } else {
            tr3.q(i7).S = this.e;
        }
        edit.commit();
        ((yx0) redVar.a).w0.run();
        yc9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        tr3.q(this.currentAccount).g();
        this.J = true;
        m0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        m0();
        r0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.J) {
            tr3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        c30 c30Var = this.a;
        if (c30Var != null) {
            c30Var.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v17 */
    public final void p0(float f, int i, final View view) {
        sr3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        red redVar;
        final zpb[] zpbVarArr;
        ?? r15;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        sr3 sr3Var = this.G;
        sr3 sr3Var2 = this.F;
        sr3 sr3Var3 = this.E;
        int i4 = this.f;
        sr3 sr3Var4 = this.H;
        ysb ysbVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    sr3Var4.c(sr3Var3);
                } else if (i5 == 1) {
                    sr3Var4.c(sr3Var2);
                } else if (i5 == 2) {
                    sr3Var4.c(sr3Var);
                }
            }
            zpb zpbVar = (zpb) view;
            boolean z3 = zpbVar.e.h;
            if (z3 || !sr3Var4.g) {
                sr3Var4.g = !sr3Var4.g;
            } else {
                System.arraycopy(this.I.a, 0, sr3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(sr3Var4.g ? ctb.f6 : ctb.e6));
            boolean z4 = !z3;
            zpbVar.b(ctb.w0(null, sr3Var4.g ? ctb.f6 : ctb.e6, false), z4);
            r0();
            boolean z5 = sr3Var4.g;
            c30 c30Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                c30Var.p(i6, 9);
            } else {
                c30Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = fg7.s1(this.currentAccount).Y3.edit();
            edit.putString(this.K, sr3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                tr3.q(i7).Q = this.e;
            } else if (i4 == 1) {
                tr3.q(i7).R = this.e;
            } else {
                tr3.q(i7).S = this.e;
            }
            edit.commit();
            zpbVar.setChecked(z4);
            tr3.q(this.currentAccount).g();
            this.J = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = tr3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = tr3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = tr3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = tr3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            zs7 zs7Var = (zs7) view;
            boolean z6 = zs7Var.e.h;
            if (i2 == this.storiesRow || ((ve6.a0 && f <= gl.M(76.0f)) || (!ve6.a0 && f >= view.getMeasuredWidth() - gl.M(76.0f)))) {
                sr3 sr3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        sr3Var4.c(sr3Var3);
                    } else if (i11 == 1) {
                        sr3Var4.c(sr3Var2);
                    } else if (i11 == 2) {
                        sr3Var4.c(sr3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= sr3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((sr3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = sr3Var4.a;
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
                    sr3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = fg7.s1(this.currentAccount).Y3.edit();
                edit2.putString(str3, sr3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    tr3.q(i14).Q = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        tr3.q(i14).R = this.e;
                    } else {
                        tr3.q(i14).S = this.e;
                    }
                }
                edit2.commit();
                zs7Var.setChecked(z6 ^ z2);
                tb9 tb9Var = this.b;
                View G = tb9Var.G(view);
                yc9 U = G == null ? null : tb9Var.U(G);
                if (U != null) {
                    this.a.t(U, i2);
                }
                tr3.q(this.currentAccount).g();
                this.J = true;
                m0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            red redVar2 = new red(getParentActivity(), null);
            yx0 yx0Var = (yx0) redVar2.a;
            yx0Var.t0 = false;
            yx0Var.u0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((yx0) redVar2.a).N = linearLayout;
            mi5 mi5Var = new mi5(getParentActivity(), ctb.n5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                mi5Var.setText(ve6.M0(2131753800, null));
            } else if (i2 == this.videosRow) {
                mi5Var.setText(ve6.M0(2131753789, null));
            } else {
                mi5Var.setText(ve6.M0(2131753821, null));
            }
            linearLayout.addView(mi5Var, uxe.c(-2.0f, -1));
            cp6[] cp6VarArr = new cp6[1];
            zpb[] zpbVarArr2 = new zpb[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            wpb[] wpbVarArr = new wpb[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                wpb wpbVar = new wpb(parentActivity);
                boolean z7 = ve6.a0;
                TextView textView = new TextView(parentActivity);
                wpbVar.a = textView;
                aub.X(textView, ctb.j5, ysbVar);
                yo8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((ve6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                wpbVar.addView(textView, uxe.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                wpbVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                wpbVar.addView(checkBoxSquare, uxe.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                wpbVarArr[i16] = wpbVar;
                if (i16 == 0) {
                    wpbVar.a(ve6.M0(2131753761, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    wpbVar.a(ve6.M0(2131753759, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    wpbVar.a(ve6.M0(2131753760, null), (o.a[2] & i8) != 0, true);
                } else {
                    wpbVar.a(ve6.M0(2131753762, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                wpbVarArr[i16].setBackgroundDrawable(ctb.L0(false));
                wpb wpbVar2 = wpbVarArr[i16];
                sr3 sr3Var6 = o;
                cp6[] cp6VarArr2 = cp6VarArr;
                int i17 = i2;
                wpb[] wpbVarArr2 = wpbVarArr;
                r73 r73Var = new r73(this, wpbVar, wpbVarArr2, i17, cp6VarArr2, zpbVarArr2, animatorSetArr);
                i2 = i17;
                wpbVar2.setOnClickListener(r73Var);
                linearLayout.addView(wpbVarArr2[i16], uxe.c(50.0f, -1));
                i16++;
                cp6VarArr = cp6VarArr2;
                wpbVarArr = wpbVarArr2;
                i15 = 4;
                ysbVar = null;
                animatorSetArr = animatorSetArr;
                o = sr3Var6;
            }
            sr3 sr3Var7 = o;
            final wpb[] wpbVarArr3 = wpbVarArr;
            AnimatorSet[] animatorSetArr2 = animatorSetArr;
            final cp6[] cp6VarArr3 = cp6VarArr;
            if (i2 != this.photosRow) {
                lqb lqbVar = new lqb(getParentActivity());
                t73 t73Var = new t73(this, getParentActivity(), i2, lqbVar, zpbVarArr2, animatorSetArr2);
                zpb[] zpbVarArr3 = zpbVarArr2;
                cp6VarArr3[0] = t73Var;
                t73Var.setSize(sr3Var7.b[x]);
                linearLayout.addView(cp6VarArr3[0], uxe.o(-1, 50));
                View zpbVar2 = new zpb(21, null, getParentActivity(), true);
                zpbVarArr3[0] = zpbVar2;
                linearLayout.addView(zpbVar2, uxe.o(-1, 48));
                zpbVarArr3[0].setOnClickListener(new f91(zpbVarArr3, (byte) 25));
                aub.h(ctb.a7, null, lqbVar);
                linearLayout.addView(lqbVar, uxe.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    cp6VarArr3[0].setText(ve6.M0(2131753816, null));
                    zpbVarArr3[0].f(ve6.M0(2131753796, null), sr3Var7.c, false);
                    redVar = redVar2;
                    lqbVar.setText(ve6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, gl.j0(sr3Var7.b[x], false, false)));
                    zpbVarArr = zpbVarArr3;
                } else {
                    redVar = redVar2;
                    cp6VarArr3[0].setText(ve6.M0(2131753817, null));
                    zpbVarArr3[0].f(ve6.M0(2131753798, null), sr3Var7.d, false);
                    lqbVar.setText(ve6.M0(2131753797, null));
                    zpbVarArr = zpbVarArr3;
                }
            } else {
                redVar = redVar2;
                cp6VarArr3[0] = null;
                zpbVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                aub.h(ctb.d7, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                zpbVarArr = zpbVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r15 = 0;
                        arrayList = null;
                        cp6VarArr3[0].a(null, false);
                        zpbVarArr[0].e(null, false);
                        break;
                    }
                    if (wpbVarArr3[i18].b.h) {
                        arrayList = null;
                        r15 = 0;
                        break;
                    }
                    i18++;
                }
                if (sr3Var7.b[x] <= 2097152) {
                    zpbVarArr[r15].e(arrayList, r15);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            linearLayout.addView(frameLayout, uxe.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = ctb.n5;
            aub.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(gl.o());
            textView2.setText(ve6.M0(2131752562, null).toUpperCase());
            textView2.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
            frameLayout.addView(textView2, uxe.e(-2, 36, 51));
            final red redVar3 = redVar;
            textView2.setOnClickListener(new f91(redVar3, (byte) 26));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            aub.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(gl.o());
            textView3.setText(ve6.M0(2131745666, null).toUpperCase());
            textView3.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
            frameLayout.addView(textView3, uxe.e(-2, 36, 53));
            final String str5 = str;
            final String str6 = str2;
            final int i20 = i2;
            final int i21 = i8;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: s73
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.o0(wpbVarArr3, i21, cp6VarArr3, x, zpbVarArr, i20, str5, str6, redVar3, view);
                }
            });
            showDialog((yx0) redVar3.a);
        }
    }

    public final void q0(yra yraVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            sr3 sr3Var = (sr3) arrayList.get(i);
            if (sr3Var == this.E) {
                strArr[i] = ve6.M0(2131753818, null);
            } else if (sr3Var == this.F) {
                strArr[i] = ve6.M0(2131753814, null);
            } else if (sr3Var == this.G) {
                strArr[i] = ve6.M0(2131753819, null);
            } else {
                strArr[i] = ve6.M0(2131753825, null);
            }
        }
        yraVar.b(this.d, null, strArr);
    }

    public final void r0() {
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
