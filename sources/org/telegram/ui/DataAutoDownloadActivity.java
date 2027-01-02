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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final br3 H;
    public final br3 I;
    public final br3 J;
    public final br3 K;
    public final br3 L;
    public boolean M;
    public final String N;
    public final String O;
    public st a;
    private int autoDownloadRow;
    public a89 b;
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
        br3 br3Var = cr3.q(this.currentAccount).N;
        this.H = br3Var;
        br3 br3Var2 = cr3.q(this.currentAccount).O;
        this.I = br3Var2;
        br3 br3Var3 = cr3.q(this.currentAccount).P;
        this.J = br3Var3;
        if (i == 0) {
            this.e = cr3.q(this.currentAccount).T;
            this.K = cr3.q(this.currentAccount).Q;
            this.L = br3Var2;
            this.N = "mobilePreset";
            this.O = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = cr3.q(i2).U;
            this.K = cr3.q(this.currentAccount).R;
            this.L = br3Var3;
            this.N = "wifiPreset";
            this.O = "currentWifiPreset";
            return;
        }
        this.e = cr3.q(i2).V;
        this.K = cr3.q(this.currentAccount).S;
        this.L = br3Var;
        this.N = "roamingPreset";
        this.O = "currentRoamingPreset";
    }

    public final void A0() {
        this.autoDownloadRow = 0;
        this.y = 2;
        this.n = true;
        if (!this.K.g) {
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
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.H6));
        hashSet.add(Integer.valueOf(eve.G6));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.a6));
        hashSet.add(Integer.valueOf(eve.Y5));
        hashSet.add(Integer.valueOf(eve.Z5));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(md6.M0(2131753778, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(md6.M0(2131753773, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(md6.M0(2131753776, null));
        }
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 10));
        this.a = new st((byte) 4, context, (Object) this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a89 a89Var = new a89(context, null);
        this.b = a89Var;
        a89Var.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((wb3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new h66(1, false));
        frameLayout.addView(this.b, f2i.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ql2(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.b, 16, new Class[]{bh5.class, vr7.class, jla.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        arrayList.add(new hwe(this.b, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.I6));
        arrayList.add(new hwe(this.b, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.J6));
        arrayList.add(new hwe(this.b, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.K6));
        arrayList.add(new hwe(this.b, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.L6));
        arrayList.add(new hwe(this.b, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.M6));
        arrayList.add(new hwe(this.b, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.N6));
        arrayList.add(new hwe(this.b, 0, new Class[]{vr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.G6));
        arrayList.add(new hwe(this.b, 0, new Class[]{vr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.H6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        v0();
        A0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.M) {
            cr3.q(this.currentAccount).w(this.f);
            this.M = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        st stVar = this.a;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        br3 br3Var = this.H;
        arrayList.add(br3Var);
        br3 br3Var2 = this.I;
        arrayList.add(br3Var2);
        br3 br3Var3 = this.J;
        arrayList.add(br3Var3);
        br3 br3Var4 = this.K;
        if (!br3Var4.a(br3Var) && !br3Var4.a(br3Var2) && !br3Var4.a(br3Var3)) {
            arrayList.add(br3Var4);
        }
        Collections.sort(arrayList, new mz2((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && br3Var4.a(br3Var))) {
            this.d = arrayList.indexOf(br3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && br3Var4.a(br3Var2))) {
                this.d = arrayList.indexOf(br3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && br3Var4.a(br3Var3))) {
                    this.d = arrayList.indexOf(br3Var3);
                } else {
                    this.d = arrayList.indexOf(br3Var4);
                }
            }
        }
        a89 a89Var = this.b;
        if (a89Var != null) {
            z89 N = a89Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof jla) {
                    z0((jla) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void w0(xre xreVar, xre[] xreVarArr, int i, xn6[] xn6VarArr, ase[] aseVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            xreVar.setChecked(!xreVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= xreVarArr.length) {
                    z = false;
                    break;
                } else if (xreVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || xn6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            xn6VarArr[0].a(arrayList, z);
            if (xn6VarArr[0].getSize() > 2097152) {
                aseVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new ve2((Object) animatorSetArr, (byte) 7));
            animatorSetArr[0].setDuration(150L);
            animatorSetArr[0].start();
        }
    }

    public final void x0(xre[] xreVarArr, int i, xn6[] xn6VarArr, int i2, ase[] aseVarArr, int i3, String str, String str2, t25 t25Var, View view) {
        int i4 = this.e;
        br3 br3Var = this.K;
        if (i4 != 3) {
            if (i4 == 0) {
                br3Var.c(this.H);
            } else if (i4 == 1) {
                br3Var.c(this.I);
            } else if (i4 == 2) {
                br3Var.c(this.J);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (xreVarArr[i5].b.h) {
                int[] iArr = br3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = br3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        xn6 xn6Var = xn6VarArr[0];
        if (xn6Var != null) {
            xn6Var.getSize();
            br3Var.b[i2] = (int) xn6VarArr[0].getSize();
        }
        ase aseVar = aseVarArr[0];
        if (aseVar != null) {
            int i6 = this.videosRow;
            Switch r9 = aseVar.e;
            if (i3 == i6) {
                br3Var.c = r9.h;
            } else {
                br3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = rd7.w1(this.currentAccount).d4.edit();
        edit.putString(str, br3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            cr3.q(i7).T = this.e;
        } else if (i8 == 1) {
            cr3.q(i7).U = this.e;
        } else {
            cr3.q(i7).V = this.e;
        }
        edit.commit();
        ((ny0) t25Var.a).z0.run();
        z89 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        cr3.q(this.currentAccount).g();
        this.M = true;
        v0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v17 */
    public final void y0(float f, int i, final View view) {
        br3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        t25 t25Var;
        final ase[] aseVarArr;
        ?? r15;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        br3 br3Var = this.J;
        br3 br3Var2 = this.I;
        br3 br3Var3 = this.H;
        int i4 = this.f;
        br3 br3Var4 = this.K;
        ave aveVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    br3Var4.c(br3Var3);
                } else if (i5 == 1) {
                    br3Var4.c(br3Var2);
                } else if (i5 == 2) {
                    br3Var4.c(br3Var);
                }
            }
            ase aseVar = (ase) view;
            boolean z3 = aseVar.e.h;
            if (z3 || !br3Var4.g) {
                br3Var4.g = !br3Var4.g;
            } else {
                System.arraycopy(this.L.a, 0, br3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(br3Var4.g ? eve.Z5 : eve.Y5));
            boolean z4 = !z3;
            aseVar.b(eve.v0(null, br3Var4.g ? eve.Z5 : eve.Y5, false), z4);
            A0();
            boolean z5 = br3Var4.g;
            st stVar = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                stVar.p(i6, 9);
            } else {
                stVar.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = rd7.w1(this.currentAccount).d4.edit();
            edit.putString(this.N, br3Var4.toString());
            this.e = 3;
            edit.putInt(this.O, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                cr3.q(i7).T = this.e;
            } else if (i4 == 1) {
                cr3.q(i7).U = this.e;
            } else {
                cr3.q(i7).V = this.e;
            }
            edit.commit();
            aseVar.setChecked(z4);
            cr3.q(this.currentAccount).g();
            this.M = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = cr3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = cr3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = cr3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = cr3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            vr7 vr7Var = (vr7) view;
            boolean z6 = vr7Var.e.h;
            if (i2 == this.storiesRow || ((md6.a0 && f <= pm.M(76.0f)) || (!md6.a0 && f >= view.getMeasuredWidth() - pm.M(76.0f)))) {
                br3 br3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        br3Var4.c(br3Var3);
                    } else if (i11 == 1) {
                        br3Var4.c(br3Var2);
                    } else if (i11 == 2) {
                        br3Var4.c(br3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= br3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((br3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = br3Var4.a;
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
                    br3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = rd7.w1(this.currentAccount).d4.edit();
                edit2.putString(str3, br3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    cr3.q(i14).T = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        cr3.q(i14).U = this.e;
                    } else {
                        cr3.q(i14).V = this.e;
                    }
                }
                edit2.commit();
                vr7Var.setChecked(z6 ^ z2);
                a89 a89Var = this.b;
                View I = a89Var.I(view);
                z89 W = I == null ? null : a89Var.W(I);
                if (W != null) {
                    this.a.t(W, i2);
                }
                cr3.q(this.currentAccount).g();
                this.M = true;
                v0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            t25 t25Var2 = new t25(getParentActivity(), null);
            ny0 ny0Var = (ny0) t25Var2.a;
            ny0Var.w0 = false;
            ny0Var.x0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((ny0) t25Var2.a).Q = linearLayout;
            bh5 bh5Var = new bh5(getParentActivity(), eve.h5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                bh5Var.setText(md6.M0(2131753769, null));
            } else if (i2 == this.videosRow) {
                bh5Var.setText(md6.M0(2131753758, null));
            } else {
                bh5Var.setText(md6.M0(2131753790, null));
            }
            linearLayout.addView(bh5Var, f2i.c(-2.0f, -1));
            xn6[] xn6VarArr = new xn6[1];
            ase[] aseVarArr2 = new ase[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            xre[] xreVarArr = new xre[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                xre xreVar = new xre(parentActivity);
                boolean z7 = md6.a0;
                TextView textView = new TextView(parentActivity);
                xreVar.a = textView;
                fwe.X(textView, eve.d5, aveVar);
                qm8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((md6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                xreVar.addView(textView, f2i.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                xreVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                xreVar.addView(checkBoxSquare, f2i.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                xreVarArr[i16] = xreVar;
                if (i16 == 0) {
                    xreVar.a(md6.M0(2131753730, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    xreVar.a(md6.M0(2131753728, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    xreVar.a(md6.M0(2131753729, null), (o.a[2] & i8) != 0, true);
                } else {
                    xreVar.a(md6.M0(2131753731, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                xreVarArr[i16].setBackgroundDrawable(eve.L0(false));
                xre xreVar2 = xreVarArr[i16];
                br3 br3Var6 = o;
                xn6[] xn6VarArr2 = xn6VarArr;
                int i17 = i2;
                xre[] xreVarArr2 = xreVarArr;
                t53 t53Var = new t53(this, xreVar, xreVarArr2, i17, xn6VarArr2, aseVarArr2, animatorSetArr);
                i2 = i17;
                xreVar2.setOnClickListener(t53Var);
                linearLayout.addView(xreVarArr2[i16], f2i.c(50.0f, -1));
                i16++;
                xn6VarArr = xn6VarArr2;
                xreVarArr = xreVarArr2;
                i15 = 4;
                aveVar = null;
                animatorSetArr = animatorSetArr;
                o = br3Var6;
            }
            br3 br3Var7 = o;
            final xre[] xreVarArr3 = xreVarArr;
            AnimatorSet[] animatorSetArr2 = animatorSetArr;
            final xn6[] xn6VarArr3 = xn6VarArr;
            if (i2 != this.photosRow) {
                mse mseVar = new mse(getParentActivity());
                v53 v53Var = new v53(this, getParentActivity(), i2, mseVar, aseVarArr2, animatorSetArr2);
                ase[] aseVarArr3 = aseVarArr2;
                xn6VarArr3[0] = v53Var;
                v53Var.setSize(br3Var7.b[x]);
                linearLayout.addView(xn6VarArr3[0], f2i.o(-1, 50));
                View aseVar2 = new ase(21, null, getParentActivity(), true);
                aseVarArr3[0] = aseVar2;
                linearLayout.addView(aseVar2, f2i.o(-1, 48));
                aseVarArr3[0].setOnClickListener(new x71(aseVarArr3, (byte) 27));
                fwe.h(eve.U6, null, mseVar);
                linearLayout.addView(mseVar, f2i.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    xn6VarArr3[0].setText(md6.M0(2131753785, null));
                    aseVarArr3[0].f(md6.M0(2131753765, null), br3Var7.c, false);
                    t25Var = t25Var2;
                    mseVar.setText(md6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, pm.j0(br3Var7.b[x], false, false)));
                    aseVarArr = aseVarArr3;
                } else {
                    t25Var = t25Var2;
                    xn6VarArr3[0].setText(md6.M0(2131753786, null));
                    aseVarArr3[0].f(md6.M0(2131753767, null), br3Var7.d, false);
                    mseVar.setText(md6.M0(2131753766, null));
                    aseVarArr = aseVarArr3;
                }
            } else {
                t25Var = t25Var2;
                xn6VarArr3[0] = null;
                aseVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                fwe.h(eve.X6, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                aseVarArr = aseVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r15 = 0;
                        arrayList = null;
                        xn6VarArr3[0].a(null, false);
                        aseVarArr[0].e(null, false);
                        break;
                    }
                    if (xreVarArr3[i18].b.h) {
                        arrayList = null;
                        r15 = 0;
                        break;
                    }
                    i18++;
                }
                if (br3Var7.b[x] <= 2097152) {
                    aseVarArr[r15].e(arrayList, r15);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
            linearLayout.addView(frameLayout, f2i.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = eve.h5;
            fwe.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(pm.o());
            textView2.setText(md6.M0(2131752532, null).toUpperCase());
            textView2.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
            frameLayout.addView(textView2, f2i.e(-2, 36, 51));
            final t25 t25Var3 = t25Var;
            textView2.setOnClickListener(new x71(t25Var3, (byte) 28));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            fwe.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(pm.o());
            textView3.setText(md6.M0(2131745475, null).toUpperCase());
            textView3.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
            frameLayout.addView(textView3, f2i.e(-2, 36, 53));
            final String str5 = str;
            final String str6 = str2;
            final int i20 = i2;
            final int i21 = i8;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: u53
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.x0(xreVarArr3, i21, xn6VarArr3, x, aseVarArr, i20, str5, str6, t25Var3, view);
                }
            });
            showDialog((ny0) t25Var3.a);
        }
    }

    public final void z0(jla jlaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            br3 br3Var = (br3) arrayList.get(i);
            if (br3Var == this.H) {
                strArr[i] = md6.M0(2131753787, null);
            } else if (br3Var == this.I) {
                strArr[i] = md6.M0(2131753783, null);
            } else if (br3Var == this.J) {
                strArr[i] = md6.M0(2131753788, null);
            } else {
                strArr[i] = md6.M0(2131753794, null);
            }
        }
        jlaVar.b(this.d, null, strArr);
    }
}
