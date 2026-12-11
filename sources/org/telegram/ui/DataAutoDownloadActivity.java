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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final ts3 E;
    public final ts3 F;
    public final ts3 G;
    public final ts3 H;
    public final ts3 I;
    public boolean J;
    public final String K;
    public final String L;
    public t82 a;
    private int autoDownloadRow;
    public ye9 b;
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
        ts3 ts3Var = us3.q(this.currentAccount).K;
        this.E = ts3Var;
        ts3 ts3Var2 = us3.q(this.currentAccount).L;
        this.F = ts3Var2;
        ts3 ts3Var3 = us3.q(this.currentAccount).M;
        this.G = ts3Var3;
        if (i == 0) {
            this.e = us3.q(this.currentAccount).Q;
            this.H = us3.q(this.currentAccount).N;
            this.I = ts3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = us3.q(i2).R;
            this.H = us3.q(this.currentAccount).O;
            this.I = ts3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = us3.q(i2).S;
        this.H = us3.q(this.currentAccount).P;
        this.I = ts3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.N6));
        hashSet.add(Integer.valueOf(jwb.M6));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.g6));
        hashSet.add(Integer.valueOf(jwb.e6));
        hashSet.add(Integer.valueOf(jwb.f6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(jh6.M0(2131753810, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(jh6.M0(2131753805, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(jh6.M0(2131753808, null));
        }
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 9));
        this.a = new t82(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((he3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new pa6(1, false));
        frameLayout.addView(this.b, b1f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new lv2(this, (byte) 13));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.b, 16, new Class[]{yk5.class, cw7.class, eva.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.O6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.P6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.Q6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.R6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.S6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.T6));
        arrayList.add(new jxb(this.b, 0, new Class[]{cw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.M6));
        arrayList.add(new jxb(this.b, 0, new Class[]{cw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.N6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void o0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ts3 ts3Var = this.E;
        arrayList.add(ts3Var);
        ts3 ts3Var2 = this.F;
        arrayList.add(ts3Var2);
        ts3 ts3Var3 = this.G;
        arrayList.add(ts3Var3);
        ts3 ts3Var4 = this.H;
        if (!ts3Var4.a(ts3Var) && !ts3Var4.a(ts3Var2) && !ts3Var4.a(ts3Var3)) {
            arrayList.add(ts3Var4);
        }
        Collections.sort(arrayList, new j23((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && ts3Var4.a(ts3Var))) {
            this.d = arrayList.indexOf(ts3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && ts3Var4.a(ts3Var2))) {
                this.d = arrayList.indexOf(ts3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && ts3Var4.a(ts3Var3))) {
                    this.d = arrayList.indexOf(ts3Var3);
                } else {
                    this.d = arrayList.indexOf(ts3Var4);
                }
            }
        }
        ye9 ye9Var = this.b;
        if (ye9Var != null) {
            zf9 L = ye9Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof eva) {
                    s0((eva) view);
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
            us3.q(this.currentAccount).w(this.f);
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

    public final void p0(ctb ctbVar, ctb[] ctbVarArr, int i, sr6[] sr6VarArr, ftb[] ftbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            ctbVar.setChecked(!ctbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= ctbVarArr.length) {
                    z = false;
                    break;
                } else if (ctbVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || sr6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            sr6VarArr[0].a(arrayList, z);
            if (sr6VarArr[0].getSize() > 2097152) {
                ftbVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new ni2(animatorSetArr, (byte) 5));
            animatorSetArr[0].setDuration(150L);
            animatorSetArr[0].start();
        }
    }

    public final void q0(ctb[] ctbVarArr, int i, sr6[] sr6VarArr, int i2, ftb[] ftbVarArr, int i3, String str, String str2, xhd xhdVar, View view) {
        int i4 = this.e;
        ts3 ts3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                ts3Var.c(this.E);
            } else if (i4 == 1) {
                ts3Var.c(this.F);
            } else if (i4 == 2) {
                ts3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (ctbVarArr[i5].b.h) {
                int[] iArr = ts3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = ts3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        sr6 sr6Var = sr6VarArr[0];
        if (sr6Var != null) {
            sr6Var.getSize();
            ts3Var.b[i2] = (int) sr6VarArr[0].getSize();
        }
        ftb ftbVar = ftbVarArr[0];
        if (ftbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = ftbVar.e;
            if (i3 == i6) {
                ts3Var.c = r9.h;
            } else {
                ts3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = li7.s1(this.currentAccount).a4.edit();
        edit.putString(str, ts3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            us3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            us3.q(i7).R = this.e;
        } else {
            us3.q(i7).S = this.e;
        }
        edit.commit();
        ((vy0) xhdVar.a).w0.run();
        zf9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        us3.q(this.currentAccount).g();
        this.J = true;
        o0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v17 */
    public final void r0(float f, int i, final View view) {
        ts3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        xhd xhdVar;
        final ftb[] ftbVarArr;
        ?? r15;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        ts3 ts3Var = this.G;
        ts3 ts3Var2 = this.F;
        ts3 ts3Var3 = this.E;
        int i4 = this.f;
        ts3 ts3Var4 = this.H;
        ewb ewbVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    ts3Var4.c(ts3Var3);
                } else if (i5 == 1) {
                    ts3Var4.c(ts3Var2);
                } else if (i5 == 2) {
                    ts3Var4.c(ts3Var);
                }
            }
            ftb ftbVar = (ftb) view;
            boolean z3 = ftbVar.e.h;
            if (z3 || !ts3Var4.g) {
                ts3Var4.g = !ts3Var4.g;
            } else {
                System.arraycopy(this.I.a, 0, ts3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(ts3Var4.g ? jwb.f6 : jwb.e6));
            boolean z4 = !z3;
            ftbVar.b(jwb.x0(null, ts3Var4.g ? jwb.f6 : jwb.e6, false), z4);
            t0();
            boolean z5 = ts3Var4.g;
            t82 t82Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                t82Var.p(i6, 9);
            } else {
                t82Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = li7.s1(this.currentAccount).a4.edit();
            edit.putString(this.K, ts3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                us3.q(i7).Q = this.e;
            } else if (i4 == 1) {
                us3.q(i7).R = this.e;
            } else {
                us3.q(i7).S = this.e;
            }
            edit.commit();
            ftbVar.setChecked(z4);
            us3.q(this.currentAccount).g();
            this.J = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = us3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = us3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = us3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = us3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            cw7 cw7Var = (cw7) view;
            boolean z6 = cw7Var.e.h;
            if (i2 == this.storiesRow || ((jh6.a0 && f <= am.M(76.0f)) || (!jh6.a0 && f >= view.getMeasuredWidth() - am.M(76.0f)))) {
                ts3 ts3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        ts3Var4.c(ts3Var3);
                    } else if (i11 == 1) {
                        ts3Var4.c(ts3Var2);
                    } else if (i11 == 2) {
                        ts3Var4.c(ts3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= ts3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((ts3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = ts3Var4.a;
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
                    ts3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = li7.s1(this.currentAccount).a4.edit();
                edit2.putString(str3, ts3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    us3.q(i14).Q = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        us3.q(i14).R = this.e;
                    } else {
                        us3.q(i14).S = this.e;
                    }
                }
                edit2.commit();
                cw7Var.setChecked(z6 ^ z2);
                ye9 ye9Var = this.b;
                View G = ye9Var.G(view);
                zf9 U = G == null ? null : ye9Var.U(G);
                if (U != null) {
                    this.a.t(U, i2);
                }
                us3.q(this.currentAccount).g();
                this.J = true;
                o0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            xhd xhdVar2 = new xhd(getParentActivity(), null);
            vy0 vy0Var = (vy0) xhdVar2.a;
            vy0Var.t0 = false;
            vy0Var.u0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((vy0) xhdVar2.a).N = linearLayout;
            yk5 yk5Var = new yk5(getParentActivity(), jwb.n5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                yk5Var.setText(jh6.M0(2131753801, null));
            } else if (i2 == this.videosRow) {
                yk5Var.setText(jh6.M0(2131753790, null));
            } else {
                yk5Var.setText(jh6.M0(2131753822, null));
            }
            linearLayout.addView(yk5Var, b1f.c(-2.0f, -1));
            sr6[] sr6VarArr = new sr6[1];
            ftb[] ftbVarArr2 = new ftb[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            ctb[] ctbVarArr = new ctb[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                ctb ctbVar = new ctb(parentActivity);
                boolean z7 = jh6.a0;
                TextView textView = new TextView(parentActivity);
                ctbVar.a = textView;
                hxb.X(textView, jwb.j5, ewbVar);
                zr8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((jh6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                ctbVar.addView(textView, b1f.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                ctbVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                ctbVar.addView(checkBoxSquare, b1f.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                ctbVarArr[i16] = ctbVar;
                if (i16 == 0) {
                    ctbVar.a(jh6.M0(2131753762, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    ctbVar.a(jh6.M0(2131753760, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    ctbVar.a(jh6.M0(2131753761, null), (o.a[2] & i8) != 0, true);
                } else {
                    ctbVar.a(jh6.M0(2131753763, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                ctbVarArr[i16].setBackgroundDrawable(jwb.M0(false));
                ctb ctbVar2 = ctbVarArr[i16];
                ts3 ts3Var6 = o;
                sr6[] sr6VarArr2 = sr6VarArr;
                int i17 = i2;
                ctb[] ctbVarArr2 = ctbVarArr;
                s83 s83Var = new s83(this, ctbVar, ctbVarArr2, i17, sr6VarArr2, ftbVarArr2, animatorSetArr);
                i2 = i17;
                ctbVar2.setOnClickListener(s83Var);
                linearLayout.addView(ctbVarArr2[i16], b1f.c(50.0f, -1));
                i16++;
                sr6VarArr = sr6VarArr2;
                ctbVarArr = ctbVarArr2;
                i15 = 4;
                ewbVar = null;
                animatorSetArr = animatorSetArr;
                o = ts3Var6;
            }
            ts3 ts3Var7 = o;
            final ctb[] ctbVarArr3 = ctbVarArr;
            AnimatorSet[] animatorSetArr2 = animatorSetArr;
            final sr6[] sr6VarArr3 = sr6VarArr;
            if (i2 != this.photosRow) {
                rtb rtbVar = new rtb(getParentActivity());
                u83 u83Var = new u83(this, getParentActivity(), i2, rtbVar, ftbVarArr2, animatorSetArr2);
                ftb[] ftbVarArr3 = ftbVarArr2;
                sr6VarArr3[0] = u83Var;
                u83Var.setSize(ts3Var7.b[x]);
                linearLayout.addView(sr6VarArr3[0], b1f.o(-1, 50));
                View ftbVar2 = new ftb(21, null, getParentActivity(), true);
                ftbVarArr3[0] = ftbVar2;
                linearLayout.addView(ftbVar2, b1f.o(-1, 48));
                ftbVarArr3[0].setOnClickListener(new u81(ftbVarArr3, (byte) 26));
                hxb.h(jwb.a7, null, rtbVar);
                linearLayout.addView(rtbVar, b1f.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    sr6VarArr3[0].setText(jh6.M0(2131753817, null));
                    ftbVarArr3[0].f(jh6.M0(2131753797, null), ts3Var7.c, false);
                    xhdVar = xhdVar2;
                    rtbVar.setText(jh6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, am.j0(ts3Var7.b[x], false, false)));
                    ftbVarArr = ftbVarArr3;
                } else {
                    xhdVar = xhdVar2;
                    sr6VarArr3[0].setText(jh6.M0(2131753818, null));
                    ftbVarArr3[0].f(jh6.M0(2131753799, null), ts3Var7.d, false);
                    rtbVar.setText(jh6.M0(2131753798, null));
                    ftbVarArr = ftbVarArr3;
                }
            } else {
                xhdVar = xhdVar2;
                sr6VarArr3[0] = null;
                ftbVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                hxb.h(jwb.d7, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                ftbVarArr = ftbVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r15 = 0;
                        arrayList = null;
                        sr6VarArr3[0].a(null, false);
                        ftbVarArr[0].e(null, false);
                        break;
                    }
                    if (ctbVarArr3[i18].b.h) {
                        arrayList = null;
                        r15 = 0;
                        break;
                    }
                    i18++;
                }
                if (ts3Var7.b[x] <= 2097152) {
                    ftbVarArr[r15].e(arrayList, r15);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
            linearLayout.addView(frameLayout, b1f.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = jwb.n5;
            hxb.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(am.o());
            textView2.setText(jh6.M0(2131752564, null).toUpperCase());
            textView2.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
            frameLayout.addView(textView2, b1f.e(-2, 36, 51));
            final xhd xhdVar3 = xhdVar;
            textView2.setOnClickListener(new u81(xhdVar3, (byte) 27));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            hxb.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(am.o());
            textView3.setText(jh6.M0(2131745602, null).toUpperCase());
            textView3.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
            frameLayout.addView(textView3, b1f.e(-2, 36, 53));
            final String str5 = str;
            final String str6 = str2;
            final int i20 = i2;
            final int i21 = i8;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: t83
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.q0(ctbVarArr3, i21, sr6VarArr3, x, ftbVarArr, i20, str5, str6, xhdVar3, view);
                }
            });
            showDialog((vy0) xhdVar3.a);
        }
    }

    public final void s0(eva evaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            ts3 ts3Var = (ts3) arrayList.get(i);
            if (ts3Var == this.E) {
                strArr[i] = jh6.M0(2131753819, null);
            } else if (ts3Var == this.F) {
                strArr[i] = jh6.M0(2131753815, null);
            } else if (ts3Var == this.G) {
                strArr[i] = jh6.M0(2131753820, null);
            } else {
                strArr[i] = jh6.M0(2131753826, null);
            }
        }
        evaVar.b(this.d, null, strArr);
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
