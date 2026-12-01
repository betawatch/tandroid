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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final rr3 E;
    public final rr3 F;
    public final rr3 G;
    public final rr3 H;
    public final rr3 I;
    public boolean J;
    public final String K;
    public final String L;
    public c30 a;
    private int autoDownloadRow;
    public ub9 b;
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
        rr3 rr3Var = sr3.q(this.currentAccount).K;
        this.E = rr3Var;
        rr3 rr3Var2 = sr3.q(this.currentAccount).L;
        this.F = rr3Var2;
        rr3 rr3Var3 = sr3.q(this.currentAccount).M;
        this.G = rr3Var3;
        if (i == 0) {
            this.e = sr3.q(this.currentAccount).Q;
            this.H = sr3.q(this.currentAccount).N;
            this.I = rr3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = sr3.q(i2).R;
            this.H = sr3.q(this.currentAccount).O;
            this.I = rr3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = sr3.q(i2).S;
        this.H = sr3.q(this.currentAccount).P;
        this.I = rr3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.N6));
        hashSet.add(Integer.valueOf(etb.M6));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.g6));
        hashSet.add(Integer.valueOf(etb.e6));
        hashSet.add(Integer.valueOf(etb.f6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        byte b = 2;
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(ue6.M0(2131753809, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(ue6.M0(2131753804, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(ue6.M0(2131753807, null));
        }
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 8));
        this.a = new c30(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ub9 ub9Var = new ub9(context, null);
        this.b = ub9Var;
        ub9Var.x1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((fd3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new a86(1, false));
        frameLayout.addView(this.b, vxe.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ku2(this, (byte) 13));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.b, 16, new Class[]{li5.class, at7.class, zra.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.O6));
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.P6));
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.Q6));
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.R6));
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.S6));
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.T6));
        arrayList.add(new eub(this.b, 0, new Class[]{at7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.M6));
        arrayList.add(new eub(this.b, 0, new Class[]{at7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.N6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        rr3 rr3Var = this.E;
        arrayList.add(rr3Var);
        rr3 rr3Var2 = this.F;
        arrayList.add(rr3Var2);
        rr3 rr3Var3 = this.G;
        arrayList.add(rr3Var3);
        rr3 rr3Var4 = this.H;
        if (!rr3Var4.a(rr3Var) && !rr3Var4.a(rr3Var2) && !rr3Var4.a(rr3Var3)) {
            arrayList.add(rr3Var4);
        }
        Collections.sort(arrayList, new i13((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && rr3Var4.a(rr3Var))) {
            this.d = arrayList.indexOf(rr3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && rr3Var4.a(rr3Var2))) {
                this.d = arrayList.indexOf(rr3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && rr3Var4.a(rr3Var3))) {
                    this.d = arrayList.indexOf(rr3Var3);
                } else {
                    this.d = arrayList.indexOf(rr3Var4);
                }
            }
        }
        ub9 ub9Var = this.b;
        if (ub9Var != null) {
            zc9 L = ub9Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof zra) {
                    r0((zra) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void o0(ypb ypbVar, ypb[] ypbVarArr, int i, bp6[] bp6VarArr, bqb[] bqbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            ypbVar.setChecked(!ypbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= ypbVarArr.length) {
                    z = false;
                    break;
                } else if (ypbVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || bp6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            bp6VarArr[0].a(arrayList, z);
            if (bp6VarArr[0].getSize() > 2097152) {
                bqbVarArr[0].e(arrayList, z);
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
            sr3.q(this.currentAccount).w(this.f);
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

    public final void p0(ypb[] ypbVarArr, int i, bp6[] bp6VarArr, int i2, bqb[] bqbVarArr, int i3, String str, String str2, sed sedVar, View view) {
        int i4 = this.e;
        rr3 rr3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                rr3Var.c(this.E);
            } else if (i4 == 1) {
                rr3Var.c(this.F);
            } else if (i4 == 2) {
                rr3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (ypbVarArr[i5].b.h) {
                int[] iArr = rr3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = rr3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        bp6 bp6Var = bp6VarArr[0];
        if (bp6Var != null) {
            bp6Var.getSize();
            rr3Var.b[i2] = (int) bp6VarArr[0].getSize();
        }
        bqb bqbVar = bqbVarArr[0];
        if (bqbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = bqbVar.e;
            if (i3 == i6) {
                rr3Var.c = r9.h;
            } else {
                rr3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = fg7.s1(this.currentAccount).Y3.edit();
        edit.putString(str, rr3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            sr3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            sr3.q(i7).R = this.e;
        } else {
            sr3.q(i7).S = this.e;
        }
        edit.commit();
        ((yx0) sedVar.a).w0.run();
        zc9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        sr3.q(this.currentAccount).g();
        this.J = true;
        n0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v17 */
    public final void q0(float f, int i, final View view) {
        rr3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        sed sedVar;
        final bqb[] bqbVarArr;
        ?? r15;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        rr3 rr3Var = this.G;
        rr3 rr3Var2 = this.F;
        rr3 rr3Var3 = this.E;
        int i4 = this.f;
        rr3 rr3Var4 = this.H;
        atb atbVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    rr3Var4.c(rr3Var3);
                } else if (i5 == 1) {
                    rr3Var4.c(rr3Var2);
                } else if (i5 == 2) {
                    rr3Var4.c(rr3Var);
                }
            }
            bqb bqbVar = (bqb) view;
            boolean z3 = bqbVar.e.h;
            if (z3 || !rr3Var4.g) {
                rr3Var4.g = !rr3Var4.g;
            } else {
                System.arraycopy(this.I.a, 0, rr3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(rr3Var4.g ? etb.f6 : etb.e6));
            boolean z4 = !z3;
            bqbVar.b(etb.w0(null, rr3Var4.g ? etb.f6 : etb.e6, false), z4);
            s0();
            boolean z5 = rr3Var4.g;
            c30 c30Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                c30Var.p(i6, 9);
            } else {
                c30Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = fg7.s1(this.currentAccount).Y3.edit();
            edit.putString(this.K, rr3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                sr3.q(i7).Q = this.e;
            } else if (i4 == 1) {
                sr3.q(i7).R = this.e;
            } else {
                sr3.q(i7).S = this.e;
            }
            edit.commit();
            bqbVar.setChecked(z4);
            sr3.q(this.currentAccount).g();
            this.J = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = sr3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = sr3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = sr3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = sr3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            at7 at7Var = (at7) view;
            boolean z6 = at7Var.e.h;
            if (i2 == this.storiesRow || ((ue6.a0 && f <= gl.M(76.0f)) || (!ue6.a0 && f >= view.getMeasuredWidth() - gl.M(76.0f)))) {
                rr3 rr3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        rr3Var4.c(rr3Var3);
                    } else if (i11 == 1) {
                        rr3Var4.c(rr3Var2);
                    } else if (i11 == 2) {
                        rr3Var4.c(rr3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= rr3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((rr3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = rr3Var4.a;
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
                    rr3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = fg7.s1(this.currentAccount).Y3.edit();
                edit2.putString(str3, rr3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    sr3.q(i14).Q = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        sr3.q(i14).R = this.e;
                    } else {
                        sr3.q(i14).S = this.e;
                    }
                }
                edit2.commit();
                at7Var.setChecked(z6 ^ z2);
                ub9 ub9Var = this.b;
                View G = ub9Var.G(view);
                zc9 U = G == null ? null : ub9Var.U(G);
                if (U != null) {
                    this.a.t(U, i2);
                }
                sr3.q(this.currentAccount).g();
                this.J = true;
                n0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            sed sedVar2 = new sed(getParentActivity(), null);
            yx0 yx0Var = (yx0) sedVar2.a;
            yx0Var.t0 = false;
            yx0Var.u0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((yx0) sedVar2.a).N = linearLayout;
            li5 li5Var = new li5(getParentActivity(), etb.n5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                li5Var.setText(ue6.M0(2131753800, null));
            } else if (i2 == this.videosRow) {
                li5Var.setText(ue6.M0(2131753789, null));
            } else {
                li5Var.setText(ue6.M0(2131753821, null));
            }
            linearLayout.addView(li5Var, vxe.c(-2.0f, -1));
            bp6[] bp6VarArr = new bp6[1];
            bqb[] bqbVarArr2 = new bqb[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            ypb[] ypbVarArr = new ypb[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                ypb ypbVar = new ypb(parentActivity);
                boolean z7 = ue6.a0;
                TextView textView = new TextView(parentActivity);
                ypbVar.a = textView;
                cub.X(textView, etb.j5, atbVar);
                zo8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((ue6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                ypbVar.addView(textView, vxe.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                ypbVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                ypbVar.addView(checkBoxSquare, vxe.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                ypbVarArr[i16] = ypbVar;
                if (i16 == 0) {
                    ypbVar.a(ue6.M0(2131753761, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    ypbVar.a(ue6.M0(2131753759, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    ypbVar.a(ue6.M0(2131753760, null), (o.a[2] & i8) != 0, true);
                } else {
                    ypbVar.a(ue6.M0(2131753762, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                ypbVarArr[i16].setBackgroundDrawable(etb.L0(false));
                ypb ypbVar2 = ypbVarArr[i16];
                rr3 rr3Var6 = o;
                bp6[] bp6VarArr2 = bp6VarArr;
                int i17 = i2;
                ypb[] ypbVarArr2 = ypbVarArr;
                r73 r73Var = new r73(this, ypbVar, ypbVarArr2, i17, bp6VarArr2, bqbVarArr2, animatorSetArr);
                i2 = i17;
                ypbVar2.setOnClickListener(r73Var);
                linearLayout.addView(ypbVarArr2[i16], vxe.c(50.0f, -1));
                i16++;
                bp6VarArr = bp6VarArr2;
                ypbVarArr = ypbVarArr2;
                i15 = 4;
                atbVar = null;
                animatorSetArr = animatorSetArr;
                o = rr3Var6;
            }
            rr3 rr3Var7 = o;
            final ypb[] ypbVarArr3 = ypbVarArr;
            AnimatorSet[] animatorSetArr2 = animatorSetArr;
            final bp6[] bp6VarArr3 = bp6VarArr;
            if (i2 != this.photosRow) {
                nqb nqbVar = new nqb(getParentActivity());
                t73 t73Var = new t73(this, getParentActivity(), i2, nqbVar, bqbVarArr2, animatorSetArr2);
                bqb[] bqbVarArr3 = bqbVarArr2;
                bp6VarArr3[0] = t73Var;
                t73Var.setSize(rr3Var7.b[x]);
                linearLayout.addView(bp6VarArr3[0], vxe.o(-1, 50));
                View bqbVar2 = new bqb(21, null, getParentActivity(), true);
                bqbVarArr3[0] = bqbVar2;
                linearLayout.addView(bqbVar2, vxe.o(-1, 48));
                bqbVarArr3[0].setOnClickListener(new f91(bqbVarArr3, (byte) 25));
                cub.h(etb.a7, null, nqbVar);
                linearLayout.addView(nqbVar, vxe.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    bp6VarArr3[0].setText(ue6.M0(2131753816, null));
                    bqbVarArr3[0].f(ue6.M0(2131753796, null), rr3Var7.c, false);
                    sedVar = sedVar2;
                    nqbVar.setText(ue6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, gl.j0(rr3Var7.b[x], false, false)));
                    bqbVarArr = bqbVarArr3;
                } else {
                    sedVar = sedVar2;
                    bp6VarArr3[0].setText(ue6.M0(2131753817, null));
                    bqbVarArr3[0].f(ue6.M0(2131753798, null), rr3Var7.d, false);
                    nqbVar.setText(ue6.M0(2131753797, null));
                    bqbVarArr = bqbVarArr3;
                }
            } else {
                sedVar = sedVar2;
                bp6VarArr3[0] = null;
                bqbVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                cub.h(etb.d7, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                bqbVarArr = bqbVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r15 = 0;
                        arrayList = null;
                        bp6VarArr3[0].a(null, false);
                        bqbVarArr[0].e(null, false);
                        break;
                    }
                    if (ypbVarArr3[i18].b.h) {
                        arrayList = null;
                        r15 = 0;
                        break;
                    }
                    i18++;
                }
                if (rr3Var7.b[x] <= 2097152) {
                    bqbVarArr[r15].e(arrayList, r15);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            linearLayout.addView(frameLayout, vxe.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = etb.n5;
            cub.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(gl.o());
            textView2.setText(ue6.M0(2131752562, null).toUpperCase());
            textView2.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
            frameLayout.addView(textView2, vxe.e(-2, 36, 51));
            final sed sedVar3 = sedVar;
            textView2.setOnClickListener(new f91(sedVar3, (byte) 26));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            cub.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(gl.o());
            textView3.setText(ue6.M0(2131745664, null).toUpperCase());
            textView3.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
            frameLayout.addView(textView3, vxe.e(-2, 36, 53));
            final String str5 = str;
            final String str6 = str2;
            final int i20 = i2;
            final int i21 = i8;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: s73
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.p0(ypbVarArr3, i21, bp6VarArr3, x, bqbVarArr, i20, str5, str6, sedVar3, view);
                }
            });
            showDialog((yx0) sedVar3.a);
        }
    }

    public final void r0(zra zraVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            rr3 rr3Var = (rr3) arrayList.get(i);
            if (rr3Var == this.E) {
                strArr[i] = ue6.M0(2131753818, null);
            } else if (rr3Var == this.F) {
                strArr[i] = ue6.M0(2131753814, null);
            } else if (rr3Var == this.G) {
                strArr[i] = ue6.M0(2131753819, null);
            } else {
                strArr[i] = ue6.M0(2131753825, null);
            }
        }
        zraVar.b(this.d, null, strArr);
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
