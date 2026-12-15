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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final kt3 E;
    public final kt3 F;
    public final kt3 G;
    public final kt3 H;
    public final kt3 I;
    public boolean J;
    public final String K;
    public final String L;
    public t82 a;
    private int autoDownloadRow;
    public eg9 b;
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
        kt3 kt3Var = lt3.q(this.currentAccount).K;
        this.E = kt3Var;
        kt3 kt3Var2 = lt3.q(this.currentAccount).L;
        this.F = kt3Var2;
        kt3 kt3Var3 = lt3.q(this.currentAccount).M;
        this.G = kt3Var3;
        if (i == 0) {
            this.e = lt3.q(this.currentAccount).Q;
            this.H = lt3.q(this.currentAccount).N;
            this.I = kt3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = lt3.q(i2).R;
            this.H = lt3.q(this.currentAccount).O;
            this.I = kt3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = lt3.q(i2).S;
        this.H = lt3.q(this.currentAccount).P;
        this.I = kt3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.s6));
        hashSet.add(Integer.valueOf(eyb.H6));
        hashSet.add(Integer.valueOf(eyb.G6));
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.a6));
        hashSet.add(Integer.valueOf(eyb.Y5));
        hashSet.add(Integer.valueOf(eyb.Z5));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(ii6.M0(2131753810, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(ii6.M0(2131753805, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(ii6.M0(2131753808, null));
        }
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 9));
        this.a = new t82(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        eg9 eg9Var = new eg9(context, null);
        this.b = eg9Var;
        eg9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((ve3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new ob6(1, false));
        frameLayout.addView(this.b, j3f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ow2(this, (byte) 12));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final eg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.b, 16, new Class[]{wl5.class, dx7.class, qwa.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.I6));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.J6));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.K6));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.L6));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.M6));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.N6));
        arrayList.add(new izb(this.b, 0, new Class[]{dx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.G6));
        arrayList.add(new izb(this.b, 0, new Class[]{dx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.H6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void o0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        kt3 kt3Var = this.E;
        arrayList.add(kt3Var);
        kt3 kt3Var2 = this.F;
        arrayList.add(kt3Var2);
        kt3 kt3Var3 = this.G;
        arrayList.add(kt3Var3);
        kt3 kt3Var4 = this.H;
        if (!kt3Var4.a(kt3Var) && !kt3Var4.a(kt3Var2) && !kt3Var4.a(kt3Var3)) {
            arrayList.add(kt3Var4);
        }
        Collections.sort(arrayList, new v23((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && kt3Var4.a(kt3Var))) {
            this.d = arrayList.indexOf(kt3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && kt3Var4.a(kt3Var2))) {
                this.d = arrayList.indexOf(kt3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && kt3Var4.a(kt3Var3))) {
                    this.d = arrayList.indexOf(kt3Var3);
                } else {
                    this.d = arrayList.indexOf(kt3Var4);
                }
            }
        }
        eg9 eg9Var = this.b;
        if (eg9Var != null) {
            fh9 M = eg9Var.M(this.usageProgressRow);
            if (M != null) {
                View view = M.a;
                if (view instanceof qwa) {
                    s0((qwa) view);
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
            lt3.q(this.currentAccount).w(this.f);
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

    public final void p0(zub zubVar, zub[] zubVarArr, int i, ps6[] ps6VarArr, cvb[] cvbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            zubVar.setChecked(!zubVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= zubVarArr.length) {
                    z = false;
                    break;
                } else if (zubVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || ps6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ps6VarArr[0].a(arrayList, z);
            if (ps6VarArr[0].getSize() > 2097152) {
                cvbVarArr[0].e(arrayList, z);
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

    public final void q0(zub[] zubVarArr, int i, ps6[] ps6VarArr, int i2, cvb[] cvbVarArr, int i3, String str, String str2, ckd ckdVar, View view) {
        int i4 = this.e;
        kt3 kt3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                kt3Var.c(this.E);
            } else if (i4 == 1) {
                kt3Var.c(this.F);
            } else if (i4 == 2) {
                kt3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (zubVarArr[i5].b.h) {
                int[] iArr = kt3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = kt3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        ps6 ps6Var = ps6VarArr[0];
        if (ps6Var != null) {
            ps6Var.getSize();
            kt3Var.b[i2] = (int) ps6VarArr[0].getSize();
        }
        cvb cvbVar = cvbVarArr[0];
        if (cvbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = cvbVar.e;
            if (i3 == i6) {
                kt3Var.c = r9.h;
            } else {
                kt3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = mj7.s1(this.currentAccount).a4.edit();
        edit.putString(str, kt3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            lt3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            lt3.q(i7).R = this.e;
        } else {
            lt3.q(i7).S = this.e;
        }
        edit.commit();
        ((vy0) ckdVar.a).w0.run();
        fh9 I = this.b.I(view);
        if (I != null) {
            this.h = true;
            this.a.t(I, i3);
            this.h = false;
        }
        lt3.q(this.currentAccount).g();
        this.J = true;
        o0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v20 */
    public final void r0(float f, int i, final View view) {
        kt3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        final cvb[] cvbVarArr;
        ?? r12;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        kt3 kt3Var = this.G;
        kt3 kt3Var2 = this.F;
        kt3 kt3Var3 = this.E;
        int i4 = this.f;
        kt3 kt3Var4 = this.H;
        ayb aybVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    kt3Var4.c(kt3Var3);
                } else if (i5 == 1) {
                    kt3Var4.c(kt3Var2);
                } else if (i5 == 2) {
                    kt3Var4.c(kt3Var);
                }
            }
            cvb cvbVar = (cvb) view;
            boolean z3 = cvbVar.e.h;
            if (z3 || !kt3Var4.g) {
                kt3Var4.g = !kt3Var4.g;
            } else {
                System.arraycopy(this.I.a, 0, kt3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(kt3Var4.g ? eyb.Z5 : eyb.Y5));
            boolean z4 = !z3;
            cvbVar.b(eyb.v0(null, kt3Var4.g ? eyb.Z5 : eyb.Y5, false), z4);
            t0();
            boolean z5 = kt3Var4.g;
            t82 t82Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                t82Var.p(i6, 9);
            } else {
                t82Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = mj7.s1(this.currentAccount).a4.edit();
            edit.putString(this.K, kt3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                lt3.q(i7).Q = this.e;
            } else if (i4 == 1) {
                lt3.q(i7).R = this.e;
            } else {
                lt3.q(i7).S = this.e;
            }
            edit.commit();
            cvbVar.setChecked(z4);
            lt3.q(this.currentAccount).g();
            this.J = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = lt3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = lt3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = lt3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = lt3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            dx7 dx7Var = (dx7) view;
            boolean z6 = dx7Var.e.h;
            if (i2 == this.storiesRow || ((ii6.a0 && f <= bm.M(76.0f)) || (!ii6.a0 && f >= view.getMeasuredWidth() - bm.M(76.0f)))) {
                kt3 kt3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        kt3Var4.c(kt3Var3);
                    } else if (i11 == 1) {
                        kt3Var4.c(kt3Var2);
                    } else if (i11 == 2) {
                        kt3Var4.c(kt3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= kt3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((kt3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = kt3Var4.a;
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
                    kt3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = mj7.s1(this.currentAccount).a4.edit();
                edit2.putString(str3, kt3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    lt3.q(i14).Q = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        lt3.q(i14).R = this.e;
                    } else {
                        lt3.q(i14).S = this.e;
                    }
                }
                edit2.commit();
                dx7Var.setChecked(z6 ^ z2);
                eg9 eg9Var = this.b;
                View H = eg9Var.H(view);
                fh9 V = H == null ? null : eg9Var.V(H);
                if (V != null) {
                    this.a.t(V, i2);
                }
                lt3.q(this.currentAccount).g();
                this.J = true;
                o0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            final ckd ckdVar = new ckd(getParentActivity(), (ayb) null);
            Object obj = ckdVar.a;
            vy0 vy0Var = (vy0) obj;
            vy0Var.t0 = false;
            vy0Var.u0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((vy0) obj).N = linearLayout;
            wl5 wl5Var = new wl5(getParentActivity(), eyb.h5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                wl5Var.setText(ii6.M0(2131753801, null));
            } else if (i2 == this.videosRow) {
                wl5Var.setText(ii6.M0(2131753790, null));
            } else {
                wl5Var.setText(ii6.M0(2131753822, null));
            }
            linearLayout.addView(wl5Var, j3f.c(-2.0f, -1));
            ps6[] ps6VarArr = new ps6[1];
            cvb[] cvbVarArr2 = new cvb[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            zub[] zubVarArr = new zub[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                zub zubVar = new zub(parentActivity);
                boolean z7 = ii6.a0;
                TextView textView = new TextView(parentActivity);
                zubVar.a = textView;
                ps6[] ps6VarArr2 = ps6VarArr;
                gzb.X(textView, eyb.d5, aybVar);
                dt8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((ii6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                zubVar.addView(textView, j3f.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                zubVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                zubVar.addView(checkBoxSquare, j3f.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                zubVarArr[i16] = zubVar;
                if (i16 == 0) {
                    zubVar.a(ii6.M0(2131753762, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    zubVar.a(ii6.M0(2131753760, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    zubVar.a(ii6.M0(2131753761, null), (o.a[2] & i8) != 0, true);
                } else {
                    zubVar.a(ii6.M0(2131753763, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                zubVarArr[i16].setBackgroundDrawable(eyb.K0(false));
                zub zubVar2 = zubVarArr[i16];
                kt3 kt3Var6 = o;
                int i17 = i2;
                zub[] zubVarArr2 = zubVarArr;
                g93 g93Var = new g93(this, zubVar, zubVarArr2, i17, ps6VarArr2, cvbVarArr2, animatorSetArr);
                i2 = i17;
                zubVar2.setOnClickListener(g93Var);
                linearLayout.addView(zubVarArr2[i16], j3f.c(50.0f, -1));
                i16++;
                o = kt3Var6;
                zubVarArr = zubVarArr2;
                ps6VarArr = ps6VarArr2;
                i15 = 4;
                aybVar = null;
            }
            kt3 kt3Var7 = o;
            final ps6[] ps6VarArr3 = ps6VarArr;
            final zub[] zubVarArr3 = zubVarArr;
            if (i2 != this.photosRow) {
                ovb ovbVar = new ovb(getParentActivity());
                i93 i93Var = new i93(this, getParentActivity(), i2, ovbVar, cvbVarArr2, animatorSetArr);
                cvb[] cvbVarArr3 = cvbVarArr2;
                ps6VarArr3[0] = i93Var;
                i93Var.setSize(kt3Var7.b[x]);
                linearLayout.addView(ps6VarArr3[0], j3f.o(-1, 50));
                View cvbVar2 = new cvb(21, null, getParentActivity(), true);
                cvbVarArr3[0] = cvbVar2;
                linearLayout.addView(cvbVar2, j3f.o(-1, 48));
                cvbVarArr3[0].setOnClickListener(new x81(cvbVarArr3, (byte) 26));
                gzb.h(eyb.U6, null, ovbVar);
                linearLayout.addView(ovbVar, j3f.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    ps6VarArr3[0].setText(ii6.M0(2131753817, null));
                    cvbVarArr3[0].f(ii6.M0(2131753797, null), kt3Var7.c, false);
                    ovbVar.setText(ii6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, bm.j0(kt3Var7.b[x], false, false)));
                    kt3Var7 = kt3Var7;
                    cvbVarArr = cvbVarArr3;
                } else {
                    ps6VarArr3[0].setText(ii6.M0(2131753818, null));
                    cvbVarArr3[0].f(ii6.M0(2131753799, null), kt3Var7.d, false);
                    ovbVar.setText(ii6.M0(2131753798, null));
                    cvbVarArr = cvbVarArr3;
                }
            } else {
                ps6VarArr3[0] = null;
                cvbVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                gzb.h(eyb.X6, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                cvbVarArr = cvbVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r12 = 0;
                        arrayList = null;
                        ps6VarArr3[0].a(null, false);
                        cvbVarArr[0].e(null, false);
                        break;
                    }
                    if (zubVarArr3[i18].b.h) {
                        arrayList = null;
                        r12 = 0;
                        break;
                    }
                    i18++;
                }
                if (kt3Var7.b[x] <= 2097152) {
                    cvbVarArr[r12].e(arrayList, r12);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            linearLayout.addView(frameLayout, j3f.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = eyb.h5;
            gzb.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(bm.o());
            textView2.setText(ii6.M0(2131752564, null).toUpperCase());
            textView2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            frameLayout.addView(textView2, j3f.e(-2, 36, 51));
            textView2.setOnClickListener(new x81(ckdVar, (byte) 27));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            gzb.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(bm.o());
            textView3.setText(ii6.M0(2131745586, null).toUpperCase());
            textView3.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            frameLayout.addView(textView3, j3f.e(-2, 36, 53));
            final int i20 = i2;
            final int i21 = i8;
            final String str5 = str;
            final String str6 = str2;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: h93
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.q0(zubVarArr3, i21, ps6VarArr3, x, cvbVarArr, i20, str5, str6, ckdVar, view);
                }
            });
            showDialog((vy0) obj);
        }
    }

    public final void s0(qwa qwaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            kt3 kt3Var = (kt3) arrayList.get(i);
            if (kt3Var == this.E) {
                strArr[i] = ii6.M0(2131753819, null);
            } else if (kt3Var == this.F) {
                strArr[i] = ii6.M0(2131753815, null);
            } else if (kt3Var == this.G) {
                strArr[i] = ii6.M0(2131753820, null);
            } else {
                strArr[i] = ii6.M0(2131753826, null);
            }
        }
        qwaVar.b(this.d, null, strArr);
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
