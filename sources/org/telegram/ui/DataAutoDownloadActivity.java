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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final xq3 E;
    public final xq3 F;
    public final xq3 G;
    public final xq3 H;
    public final xq3 I;
    public boolean J;
    public final String K;
    public final String L;
    public s20 a;
    private int autoDownloadRow;
    public ra9 b;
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
        xq3 xq3Var = yq3.q(this.currentAccount).K;
        this.E = xq3Var;
        xq3 xq3Var2 = yq3.q(this.currentAccount).L;
        this.F = xq3Var2;
        xq3 xq3Var3 = yq3.q(this.currentAccount).M;
        this.G = xq3Var3;
        if (i == 0) {
            this.e = yq3.q(this.currentAccount).Q;
            this.H = yq3.q(this.currentAccount).N;
            this.I = xq3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = yq3.q(i2).R;
            this.H = yq3.q(this.currentAccount).O;
            this.I = xq3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = yq3.q(i2).S;
        this.H = yq3.q(this.currentAccount).P;
        this.I = xq3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.N6));
        hashSet.add(Integer.valueOf(xrb.M6));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.g6));
        hashSet.add(Integer.valueOf(xrb.e6));
        hashSet.add(Integer.valueOf(xrb.f6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        byte b = 2;
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(xd6.M0(2131753809, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(xd6.M0(2131753804, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(xd6.M0(2131753807, null));
        }
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 9));
        this.a = new s20(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ra9 ra9Var = new ra9(context, null);
        this.b = ra9Var;
        ra9Var.u1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((lc3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new e76(1, false));
        frameLayout.addView(this.b, rwe.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new hu2(this, (byte) 12));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.b, 16, new Class[]{oh5.class, wr7.class, uqa.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.O6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.P6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.Q6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.R6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.S6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.T6));
        arrayList.add(new xsb(this.b, 0, new Class[]{wr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.M6));
        arrayList.add(new xsb(this.b, 0, new Class[]{wr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.N6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        xq3 xq3Var = this.E;
        arrayList.add(xq3Var);
        xq3 xq3Var2 = this.F;
        arrayList.add(xq3Var2);
        xq3 xq3Var3 = this.G;
        arrayList.add(xq3Var3);
        xq3 xq3Var4 = this.H;
        if (!xq3Var4.a(xq3Var) && !xq3Var4.a(xq3Var2) && !xq3Var4.a(xq3Var3)) {
            arrayList.add(xq3Var4);
        }
        Collections.sort(arrayList, new p03((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && xq3Var4.a(xq3Var))) {
            this.d = arrayList.indexOf(xq3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && xq3Var4.a(xq3Var2))) {
                this.d = arrayList.indexOf(xq3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && xq3Var4.a(xq3Var3))) {
                    this.d = arrayList.indexOf(xq3Var3);
                } else {
                    this.d = arrayList.indexOf(xq3Var4);
                }
            }
        }
        ra9 ra9Var = this.b;
        if (ra9Var != null) {
            ub9 L = ra9Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof uqa) {
                    q0((uqa) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void n0(qob qobVar, qob[] qobVarArr, int i, eo6[] eo6VarArr, tob[] tobVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            qobVar.setChecked(!qobVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= qobVarArr.length) {
                    z = false;
                    break;
                } else if (qobVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || eo6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            eo6VarArr[0].a(arrayList, z);
            if (eo6VarArr[0].getSize() > 2097152) {
                tobVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new mn2(animatorSetArr, (byte) 3));
            animatorSetArr[0].setDuration(150L);
            animatorSetArr[0].start();
        }
    }

    public final void o0(qob[] qobVarArr, int i, eo6[] eo6VarArr, int i2, tob[] tobVarArr, int i3, String str, String str2, pdd pddVar, View view) {
        int i4 = this.e;
        xq3 xq3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                xq3Var.c(this.E);
            } else if (i4 == 1) {
                xq3Var.c(this.F);
            } else if (i4 == 2) {
                xq3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (qobVarArr[i5].b.h) {
                int[] iArr = xq3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = xq3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        eo6 eo6Var = eo6VarArr[0];
        if (eo6Var != null) {
            eo6Var.getSize();
            xq3Var.b[i2] = (int) eo6VarArr[0].getSize();
        }
        tob tobVar = tobVarArr[0];
        if (tobVar != null) {
            int i6 = this.videosRow;
            Switch r9 = tobVar.e;
            if (i3 == i6) {
                xq3Var.c = r9.h;
            } else {
                xq3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = ef7.s1(this.currentAccount).Y3.edit();
        edit.putString(str, xq3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            yq3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            yq3.q(i7).R = this.e;
        } else {
            yq3.q(i7).S = this.e;
        }
        edit.commit();
        ((nx0) pddVar.b).y0.run();
        ub9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        yq3.q(this.currentAccount).g();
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
            yq3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        s20 s20Var = this.a;
        if (s20Var != null) {
            s20Var.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v20 */
    public final void p0(float f, int i, final View view) {
        xq3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        final tob[] tobVarArr;
        ?? r12;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        xq3 xq3Var = this.G;
        xq3 xq3Var2 = this.F;
        xq3 xq3Var3 = this.E;
        int i4 = this.f;
        xq3 xq3Var4 = this.H;
        trb trbVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    xq3Var4.c(xq3Var3);
                } else if (i5 == 1) {
                    xq3Var4.c(xq3Var2);
                } else if (i5 == 2) {
                    xq3Var4.c(xq3Var);
                }
            }
            tob tobVar = (tob) view;
            boolean z3 = tobVar.e.h;
            if (z3 || !xq3Var4.g) {
                xq3Var4.g = !xq3Var4.g;
            } else {
                System.arraycopy(this.I.a, 0, xq3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(xq3Var4.g ? xrb.f6 : xrb.e6));
            boolean z4 = !z3;
            tobVar.b(xrb.w0(null, xq3Var4.g ? xrb.f6 : xrb.e6, false), z4);
            r0();
            boolean z5 = xq3Var4.g;
            s20 s20Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                s20Var.p(i6, 9);
            } else {
                s20Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = ef7.s1(this.currentAccount).Y3.edit();
            edit.putString(this.K, xq3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                yq3.q(i7).Q = this.e;
            } else if (i4 == 1) {
                yq3.q(i7).R = this.e;
            } else {
                yq3.q(i7).S = this.e;
            }
            edit.commit();
            tobVar.setChecked(z4);
            yq3.q(this.currentAccount).g();
            this.J = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = yq3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = yq3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = yq3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = yq3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            wr7 wr7Var = (wr7) view;
            boolean z6 = wr7Var.e.h;
            if (i2 == this.storiesRow || ((xd6.a0 && f <= hl.M(76.0f)) || (!xd6.a0 && f >= view.getMeasuredWidth() - hl.M(76.0f)))) {
                xq3 xq3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        xq3Var4.c(xq3Var3);
                    } else if (i11 == 1) {
                        xq3Var4.c(xq3Var2);
                    } else if (i11 == 2) {
                        xq3Var4.c(xq3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= xq3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((xq3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = xq3Var4.a;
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
                    xq3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = ef7.s1(this.currentAccount).Y3.edit();
                edit2.putString(str3, xq3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    yq3.q(i14).Q = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        yq3.q(i14).R = this.e;
                    } else {
                        yq3.q(i14).S = this.e;
                    }
                }
                edit2.commit();
                wr7Var.setChecked(z6 ^ z2);
                ra9 ra9Var = this.b;
                View G = ra9Var.G(view);
                ub9 U = G == null ? null : ra9Var.U(G);
                if (U != null) {
                    this.a.t(U, i2);
                }
                yq3.q(this.currentAccount).g();
                this.J = true;
                m0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            final pdd pddVar = new pdd(getParentActivity(), (trb) null);
            Object obj = pddVar.b;
            nx0 nx0Var = (nx0) obj;
            nx0Var.v0 = false;
            nx0Var.w0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((nx0) obj).O = linearLayout;
            oh5 oh5Var = new oh5(getParentActivity(), xrb.n5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                oh5Var.setText(xd6.M0(2131753800, null));
            } else if (i2 == this.videosRow) {
                oh5Var.setText(xd6.M0(2131753789, null));
            } else {
                oh5Var.setText(xd6.M0(2131753821, null));
            }
            linearLayout.addView(oh5Var, rwe.c(-2.0f, -1));
            eo6[] eo6VarArr = new eo6[1];
            tob[] tobVarArr2 = new tob[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            qob[] qobVarArr = new qob[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                qob qobVar = new qob(parentActivity);
                boolean z7 = xd6.a0;
                TextView textView = new TextView(parentActivity);
                qobVar.a = textView;
                eo6[] eo6VarArr2 = eo6VarArr;
                vsb.X(textView, xrb.j5, trbVar);
                tn8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((xd6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                qobVar.addView(textView, rwe.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                qobVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                qobVar.addView(checkBoxSquare, rwe.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                qobVarArr[i16] = qobVar;
                if (i16 == 0) {
                    qobVar.a(xd6.M0(2131753761, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    qobVar.a(xd6.M0(2131753759, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    qobVar.a(xd6.M0(2131753760, null), (o.a[2] & i8) != 0, true);
                } else {
                    qobVar.a(xd6.M0(2131753762, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                qobVarArr[i16].setBackgroundDrawable(xrb.L0(false));
                qob qobVar2 = qobVarArr[i16];
                xq3 xq3Var6 = o;
                int i17 = i2;
                qob[] qobVarArr2 = qobVarArr;
                x63 x63Var = new x63(this, qobVar, qobVarArr2, i17, eo6VarArr2, tobVarArr2, animatorSetArr);
                i2 = i17;
                qobVar2.setOnClickListener(x63Var);
                linearLayout.addView(qobVarArr2[i16], rwe.c(50.0f, -1));
                i16++;
                o = xq3Var6;
                qobVarArr = qobVarArr2;
                eo6VarArr = eo6VarArr2;
                i15 = 4;
                trbVar = null;
            }
            xq3 xq3Var7 = o;
            final eo6[] eo6VarArr3 = eo6VarArr;
            final qob[] qobVarArr3 = qobVarArr;
            if (i2 != this.photosRow) {
                fpb fpbVar = new fpb(getParentActivity());
                z63 z63Var = new z63(this, getParentActivity(), i2, fpbVar, tobVarArr2, animatorSetArr);
                tob[] tobVarArr3 = tobVarArr2;
                eo6VarArr3[0] = z63Var;
                z63Var.setSize(xq3Var7.b[x]);
                linearLayout.addView(eo6VarArr3[0], rwe.o(-1, 50));
                View tobVar2 = new tob(21, null, getParentActivity(), true);
                tobVarArr3[0] = tobVar2;
                linearLayout.addView(tobVar2, rwe.o(-1, 48));
                tobVarArr3[0].setOnClickListener(new t81(tobVarArr3, (byte) 25));
                vsb.h(xrb.a7, null, fpbVar);
                linearLayout.addView(fpbVar, rwe.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    eo6VarArr3[0].setText(xd6.M0(2131753816, null));
                    tobVarArr3[0].f(xd6.M0(2131753796, null), xq3Var7.c, false);
                    fpbVar.setText(xd6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, hl.j0(xq3Var7.b[x], false, false)));
                    xq3Var7 = xq3Var7;
                    tobVarArr = tobVarArr3;
                } else {
                    eo6VarArr3[0].setText(xd6.M0(2131753817, null));
                    tobVarArr3[0].f(xd6.M0(2131753798, null), xq3Var7.d, false);
                    fpbVar.setText(xd6.M0(2131753797, null));
                    tobVarArr = tobVarArr3;
                }
            } else {
                eo6VarArr3[0] = null;
                tobVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                vsb.h(xrb.d7, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                tobVarArr = tobVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r12 = 0;
                        arrayList = null;
                        eo6VarArr3[0].a(null, false);
                        tobVarArr[0].e(null, false);
                        break;
                    }
                    if (qobVarArr3[i18].b.h) {
                        arrayList = null;
                        r12 = 0;
                        break;
                    }
                    i18++;
                }
                if (xq3Var7.b[x] <= 2097152) {
                    tobVarArr[r12].e(arrayList, r12);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
            linearLayout.addView(frameLayout, rwe.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = xrb.n5;
            vsb.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(hl.o());
            textView2.setText(xd6.M0(2131752562, null).toUpperCase());
            textView2.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
            frameLayout.addView(textView2, rwe.e(-2, 36, 51));
            textView2.setOnClickListener(new t81(pddVar, (byte) 26));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            vsb.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(hl.o());
            textView3.setText(xd6.M0(2131745666, null).toUpperCase());
            textView3.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
            frameLayout.addView(textView3, rwe.e(-2, 36, 53));
            final int i20 = i2;
            final int i21 = i8;
            final String str5 = str;
            final String str6 = str2;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: y63
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.o0(qobVarArr3, i21, eo6VarArr3, x, tobVarArr, i20, str5, str6, pddVar, view);
                }
            });
            showDialog((nx0) obj);
        }
    }

    public final void q0(uqa uqaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            xq3 xq3Var = (xq3) arrayList.get(i);
            if (xq3Var == this.E) {
                strArr[i] = xd6.M0(2131753818, null);
            } else if (xq3Var == this.F) {
                strArr[i] = xd6.M0(2131753814, null);
            } else if (xq3Var == this.G) {
                strArr[i] = xd6.M0(2131753819, null);
            } else {
                strArr[i] = xd6.M0(2131753825, null);
            }
        }
        uqaVar.b(this.d, null, strArr);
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
