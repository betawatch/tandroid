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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final ms3 E;
    public final ms3 F;
    public final ms3 G;
    public final ms3 H;
    public final ms3 I;
    public boolean J;
    public final String K;
    public final String L;
    public q30 a;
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
        ms3 ms3Var = ns3.q(this.currentAccount).K;
        this.E = ms3Var;
        ms3 ms3Var2 = ns3.q(this.currentAccount).L;
        this.F = ms3Var2;
        ms3 ms3Var3 = ns3.q(this.currentAccount).M;
        this.G = ms3Var3;
        if (i == 0) {
            this.e = ns3.q(this.currentAccount).Q;
            this.H = ns3.q(this.currentAccount).N;
            this.I = ms3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = ns3.q(i2).R;
            this.H = ns3.q(this.currentAccount).O;
            this.I = ms3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = ns3.q(i2).S;
        this.H = ns3.q(this.currentAccount).P;
        this.I = ms3Var;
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
            this.simpleActionBar.setTitle(qf6.M0(2131753809, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(qf6.M0(2131753804, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(qf6.M0(2131753807, null));
        }
        so5 so5Var = this.parentLayout;
        if (so5Var != null && ((ActionBarLayout) so5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 8));
        this.a = new q30(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((zd3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new w86(1, false));
        frameLayout.addView(this.b, sye.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ev2(this, (byte) 13));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 16, new Class[]{hj5.class, qt7.class, ssa.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.O6));
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.P6));
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.Q6));
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.R6));
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.S6));
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.T6));
        arrayList.add(new wub(this.b, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.b, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ms3 ms3Var = this.E;
        arrayList.add(ms3Var);
        ms3 ms3Var2 = this.F;
        arrayList.add(ms3Var2);
        ms3 ms3Var3 = this.G;
        arrayList.add(ms3Var3);
        ms3 ms3Var4 = this.H;
        if (!ms3Var4.a(ms3Var) && !ms3Var4.a(ms3Var2) && !ms3Var4.a(ms3Var3)) {
            arrayList.add(ms3Var4);
        }
        Collections.sort(arrayList, new c23((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && ms3Var4.a(ms3Var))) {
            this.d = arrayList.indexOf(ms3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && ms3Var4.a(ms3Var2))) {
                this.d = arrayList.indexOf(ms3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && ms3Var4.a(ms3Var3))) {
                    this.d = arrayList.indexOf(ms3Var3);
                } else {
                    this.d = arrayList.indexOf(ms3Var4);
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

    public final void o0(rqb rqbVar, rqb[] rqbVarArr, int i, wp6[] wp6VarArr, uqb[] uqbVarArr, AnimatorSet[] animatorSetArr, View view) {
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
            if (i != this.videosRow || wp6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            wp6VarArr[0].a(arrayList, z);
            if (wp6VarArr[0].getSize() > 2097152) {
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
            animatorSetArr[0].addListener(new fi2(animatorSetArr, (byte) 5));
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
            ns3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        q30 q30Var = this.a;
        if (q30Var != null) {
            q30Var.f();
        }
    }

    public final void p0(rqb[] rqbVarArr, int i, wp6[] wp6VarArr, int i2, uqb[] uqbVarArr, int i3, String str, String str2, rfd rfdVar, View view) {
        int i4 = this.e;
        ms3 ms3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                ms3Var.c(this.E);
            } else if (i4 == 1) {
                ms3Var.c(this.F);
            } else if (i4 == 2) {
                ms3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (rqbVarArr[i5].b.h) {
                int[] iArr = ms3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = ms3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        wp6 wp6Var = wp6VarArr[0];
        if (wp6Var != null) {
            wp6Var.getSize();
            ms3Var.b[i2] = (int) wp6VarArr[0].getSize();
        }
        uqb uqbVar = uqbVarArr[0];
        if (uqbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = uqbVar.e;
            if (i3 == i6) {
                ms3Var.c = r9.h;
            } else {
                ms3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = ah7.s1(this.currentAccount).a4.edit();
        edit.putString(str, ms3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            ns3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            ns3.q(i7).R = this.e;
        } else {
            ns3.q(i7).S = this.e;
        }
        edit.commit();
        ((ly0) rfdVar.a).w0.run();
        pd9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        ns3.q(this.currentAccount).g();
        this.J = true;
        n0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v17 */
    public final void q0(float f, int i, final View view) {
        ms3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        rfd rfdVar;
        final uqb[] uqbVarArr;
        ?? r15;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        ms3 ms3Var = this.G;
        ms3 ms3Var2 = this.F;
        ms3 ms3Var3 = this.E;
        int i4 = this.f;
        ms3 ms3Var4 = this.H;
        stb stbVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    ms3Var4.c(ms3Var3);
                } else if (i5 == 1) {
                    ms3Var4.c(ms3Var2);
                } else if (i5 == 2) {
                    ms3Var4.c(ms3Var);
                }
            }
            uqb uqbVar = (uqb) view;
            boolean z3 = uqbVar.e.h;
            if (z3 || !ms3Var4.g) {
                ms3Var4.g = !ms3Var4.g;
            } else {
                System.arraycopy(this.I.a, 0, ms3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(ms3Var4.g ? wtb.f6 : wtb.e6));
            boolean z4 = !z3;
            uqbVar.b(wtb.w0(null, ms3Var4.g ? wtb.f6 : wtb.e6, false), z4);
            s0();
            boolean z5 = ms3Var4.g;
            q30 q30Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                q30Var.p(i6, 9);
            } else {
                q30Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = ah7.s1(this.currentAccount).a4.edit();
            edit.putString(this.K, ms3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                ns3.q(i7).Q = this.e;
            } else if (i4 == 1) {
                ns3.q(i7).R = this.e;
            } else {
                ns3.q(i7).S = this.e;
            }
            edit.commit();
            uqbVar.setChecked(z4);
            ns3.q(this.currentAccount).g();
            this.J = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = ns3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = ns3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = ns3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = ns3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            qt7 qt7Var = (qt7) view;
            boolean z6 = qt7Var.e.h;
            if (i2 == this.storiesRow || ((qf6.a0 && f <= pl.M(76.0f)) || (!qf6.a0 && f >= view.getMeasuredWidth() - pl.M(76.0f)))) {
                ms3 ms3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        ms3Var4.c(ms3Var3);
                    } else if (i11 == 1) {
                        ms3Var4.c(ms3Var2);
                    } else if (i11 == 2) {
                        ms3Var4.c(ms3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= ms3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((ms3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = ms3Var4.a;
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
                    ms3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = ah7.s1(this.currentAccount).a4.edit();
                edit2.putString(str3, ms3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    ns3.q(i14).Q = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        ns3.q(i14).R = this.e;
                    } else {
                        ns3.q(i14).S = this.e;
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
                ns3.q(this.currentAccount).g();
                this.J = true;
                n0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            rfd rfdVar2 = new rfd(getParentActivity(), null);
            ly0 ly0Var = (ly0) rfdVar2.a;
            ly0Var.t0 = false;
            ly0Var.u0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((ly0) rfdVar2.a).N = linearLayout;
            hj5 hj5Var = new hj5(getParentActivity(), wtb.n5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                hj5Var.setText(qf6.M0(2131753800, null));
            } else if (i2 == this.videosRow) {
                hj5Var.setText(qf6.M0(2131753789, null));
            } else {
                hj5Var.setText(qf6.M0(2131753821, null));
            }
            linearLayout.addView(hj5Var, sye.c(-2.0f, -1));
            wp6[] wp6VarArr = new wp6[1];
            uqb[] uqbVarArr2 = new uqb[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            rqb[] rqbVarArr = new rqb[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                rqb rqbVar = new rqb(parentActivity);
                boolean z7 = qf6.a0;
                TextView textView = new TextView(parentActivity);
                rqbVar.a = textView;
                uub.X(textView, wtb.j5, stbVar);
                op8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((qf6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                rqbVar.addView(textView, sye.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                rqbVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                rqbVar.addView(checkBoxSquare, sye.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                rqbVarArr[i16] = rqbVar;
                if (i16 == 0) {
                    rqbVar.a(qf6.M0(2131753761, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    rqbVar.a(qf6.M0(2131753759, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    rqbVar.a(qf6.M0(2131753760, null), (o.a[2] & i8) != 0, true);
                } else {
                    rqbVar.a(qf6.M0(2131753762, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                rqbVarArr[i16].setBackgroundDrawable(wtb.L0(false));
                rqb rqbVar2 = rqbVarArr[i16];
                ms3 ms3Var6 = o;
                wp6[] wp6VarArr2 = wp6VarArr;
                int i17 = i2;
                rqb[] rqbVarArr2 = rqbVarArr;
                l83 l83Var = new l83(this, rqbVar, rqbVarArr2, i17, wp6VarArr2, uqbVarArr2, animatorSetArr);
                i2 = i17;
                rqbVar2.setOnClickListener(l83Var);
                linearLayout.addView(rqbVarArr2[i16], sye.c(50.0f, -1));
                i16++;
                wp6VarArr = wp6VarArr2;
                rqbVarArr = rqbVarArr2;
                i15 = 4;
                stbVar = null;
                animatorSetArr = animatorSetArr;
                o = ms3Var6;
            }
            ms3 ms3Var7 = o;
            final rqb[] rqbVarArr3 = rqbVarArr;
            AnimatorSet[] animatorSetArr2 = animatorSetArr;
            final wp6[] wp6VarArr3 = wp6VarArr;
            if (i2 != this.photosRow) {
                grb grbVar = new grb(getParentActivity());
                n83 n83Var = new n83(this, getParentActivity(), i2, grbVar, uqbVarArr2, animatorSetArr2);
                uqb[] uqbVarArr3 = uqbVarArr2;
                wp6VarArr3[0] = n83Var;
                n83Var.setSize(ms3Var7.b[x]);
                linearLayout.addView(wp6VarArr3[0], sye.o(-1, 50));
                View uqbVar2 = new uqb(21, null, getParentActivity(), true);
                uqbVarArr3[0] = uqbVar2;
                linearLayout.addView(uqbVar2, sye.o(-1, 48));
                uqbVarArr3[0].setOnClickListener(new s91(uqbVarArr3, (byte) 25));
                uub.h(wtb.a7, null, grbVar);
                linearLayout.addView(grbVar, sye.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    wp6VarArr3[0].setText(qf6.M0(2131753816, null));
                    uqbVarArr3[0].f(qf6.M0(2131753796, null), ms3Var7.c, false);
                    rfdVar = rfdVar2;
                    grbVar.setText(qf6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, pl.j0(ms3Var7.b[x], false, false)));
                    uqbVarArr = uqbVarArr3;
                } else {
                    rfdVar = rfdVar2;
                    wp6VarArr3[0].setText(qf6.M0(2131753817, null));
                    uqbVarArr3[0].f(qf6.M0(2131753798, null), ms3Var7.d, false);
                    grbVar.setText(qf6.M0(2131753797, null));
                    uqbVarArr = uqbVarArr3;
                }
            } else {
                rfdVar = rfdVar2;
                wp6VarArr3[0] = null;
                uqbVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                uub.h(wtb.d7, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                uqbVarArr = uqbVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r15 = 0;
                        arrayList = null;
                        wp6VarArr3[0].a(null, false);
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
                if (ms3Var7.b[x] <= 2097152) {
                    uqbVarArr[r15].e(arrayList, r15);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
            linearLayout.addView(frameLayout, sye.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = wtb.n5;
            uub.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(pl.o());
            textView2.setText(qf6.M0(2131752562, null).toUpperCase());
            textView2.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
            frameLayout.addView(textView2, sye.e(-2, 36, 51));
            final rfd rfdVar3 = rfdVar;
            textView2.setOnClickListener(new s91(rfdVar3, (byte) 26));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            uub.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(pl.o());
            textView3.setText(qf6.M0(2131745658, null).toUpperCase());
            textView3.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
            frameLayout.addView(textView3, sye.e(-2, 36, 53));
            final String str5 = str;
            final String str6 = str2;
            final int i20 = i2;
            final int i21 = i8;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: m83
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.p0(rqbVarArr3, i21, wp6VarArr3, x, uqbVarArr, i20, str5, str6, rfdVar3, view);
                }
            });
            showDialog((ly0) rfdVar3.a);
        }
    }

    public final void r0(ssa ssaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            ms3 ms3Var = (ms3) arrayList.get(i);
            if (ms3Var == this.E) {
                strArr[i] = qf6.M0(2131753818, null);
            } else if (ms3Var == this.F) {
                strArr[i] = qf6.M0(2131753814, null);
            } else if (ms3Var == this.G) {
                strArr[i] = qf6.M0(2131753819, null);
            } else {
                strArr[i] = qf6.M0(2131753825, null);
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
