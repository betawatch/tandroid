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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final zt3 H;
    public final zt3 I;
    public final zt3 J;
    public final zt3 K;
    public final zt3 L;
    public boolean M;
    public final String N;
    public final String O;
    public m82 a;
    private int autoDownloadRow;
    public kf9 b;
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
        zt3 zt3Var = au3.q(this.currentAccount).N;
        this.H = zt3Var;
        zt3 zt3Var2 = au3.q(this.currentAccount).O;
        this.I = zt3Var2;
        zt3 zt3Var3 = au3.q(this.currentAccount).P;
        this.J = zt3Var3;
        if (i == 0) {
            this.e = au3.q(this.currentAccount).T;
            this.K = au3.q(this.currentAccount).Q;
            this.L = zt3Var2;
            this.N = "mobilePreset";
            this.O = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = au3.q(i2).U;
            this.K = au3.q(this.currentAccount).R;
            this.L = zt3Var3;
            this.N = "wifiPreset";
            this.O = "currentWifiPreset";
            return;
        }
        this.e = au3.q(i2).V;
        this.K = au3.q(this.currentAccount).S;
        this.L = zt3Var;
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
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.H6));
        hashSet.add(Integer.valueOf(aje.G6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.a6));
        hashSet.add(Integer.valueOf(aje.Y5));
        hashSet.add(Integer.valueOf(aje.Z5));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(ki6.M0(2131753778, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(ki6.M0(2131753773, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(ki6.M0(2131753776, null));
        }
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 9));
        this.a = new m82(this, context, (byte) 3);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((qe3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new tb6(1, false));
        frameLayout.addView(this.b, nqh.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new zn2(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.b, 16, new Class[]{zl5.class, kx7.class, cva.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.I6));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.J6));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.K6));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.L6));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.M6));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.N6));
        arrayList.add(new eke(this.b, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.G6));
        arrayList.add(new eke(this.b, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.H6));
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
            au3.q(this.currentAccount).w(this.f);
            this.M = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.a;
        if (m82Var != null) {
            m82Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        zt3 zt3Var = this.H;
        arrayList.add(zt3Var);
        zt3 zt3Var2 = this.I;
        arrayList.add(zt3Var2);
        zt3 zt3Var3 = this.J;
        arrayList.add(zt3Var3);
        zt3 zt3Var4 = this.K;
        if (!zt3Var4.a(zt3Var) && !zt3Var4.a(zt3Var2) && !zt3Var4.a(zt3Var3)) {
            arrayList.add(zt3Var4);
        }
        Collections.sort(arrayList, new a23((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && zt3Var4.a(zt3Var))) {
            this.d = arrayList.indexOf(zt3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && zt3Var4.a(zt3Var2))) {
                this.d = arrayList.indexOf(zt3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && zt3Var4.a(zt3Var3))) {
                    this.d = arrayList.indexOf(zt3Var3);
                } else {
                    this.d = arrayList.indexOf(zt3Var4);
                }
            }
        }
        kf9 kf9Var = this.b;
        if (kf9Var != null) {
            kg9 N = kf9Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof cva) {
                    z0((cva) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void w0(ufe ufeVar, ufe[] ufeVarArr, int i, rs6[] rs6VarArr, xfe[] xfeVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            ufeVar.setChecked(!ufeVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= ufeVarArr.length) {
                    z = false;
                    break;
                } else if (ufeVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || rs6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            rs6VarArr[0].a(arrayList, z);
            if (rs6VarArr[0].getSize() > 2097152) {
                xfeVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new ch2((Object) animatorSetArr, (byte) 7));
            animatorSetArr[0].setDuration(150L);
            animatorSetArr[0].start();
        }
    }

    public final void x0(ufe[] ufeVarArr, int i, rs6[] rs6VarArr, int i2, xfe[] xfeVarArr, int i3, String str, String str2, i75 i75Var, View view) {
        int i4 = this.e;
        zt3 zt3Var = this.K;
        if (i4 != 3) {
            if (i4 == 0) {
                zt3Var.c(this.H);
            } else if (i4 == 1) {
                zt3Var.c(this.I);
            } else if (i4 == 2) {
                zt3Var.c(this.J);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (ufeVarArr[i5].b.h) {
                int[] iArr = zt3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = zt3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        rs6 rs6Var = rs6VarArr[0];
        if (rs6Var != null) {
            rs6Var.getSize();
            zt3Var.b[i2] = (int) rs6VarArr[0].getSize();
        }
        xfe xfeVar = xfeVarArr[0];
        if (xfeVar != null) {
            int i6 = this.videosRow;
            Switch r9 = xfeVar.e;
            if (i3 == i6) {
                zt3Var.c = r9.h;
            } else {
                zt3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = gj7.w1(this.currentAccount).d4.edit();
        edit.putString(str, zt3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            au3.q(i7).T = this.e;
        } else if (i8 == 1) {
            au3.q(i7).U = this.e;
        } else {
            au3.q(i7).V = this.e;
        }
        edit.commit();
        ((dz0) i75Var.b).z0.run();
        kg9 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        au3.q(this.currentAccount).g();
        this.M = true;
        v0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v17 */
    public final void y0(float f, int i, final View view) {
        zt3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        i75 i75Var;
        final xfe[] xfeVarArr;
        ?? r15;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        zt3 zt3Var = this.J;
        zt3 zt3Var2 = this.I;
        zt3 zt3Var3 = this.H;
        int i4 = this.f;
        zt3 zt3Var4 = this.K;
        wie wieVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    zt3Var4.c(zt3Var3);
                } else if (i5 == 1) {
                    zt3Var4.c(zt3Var2);
                } else if (i5 == 2) {
                    zt3Var4.c(zt3Var);
                }
            }
            xfe xfeVar = (xfe) view;
            boolean z3 = xfeVar.e.h;
            if (z3 || !zt3Var4.g) {
                zt3Var4.g = !zt3Var4.g;
            } else {
                System.arraycopy(this.L.a, 0, zt3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(zt3Var4.g ? aje.Z5 : aje.Y5));
            boolean z4 = !z3;
            xfeVar.b(aje.v0(null, zt3Var4.g ? aje.Z5 : aje.Y5, false), z4);
            A0();
            boolean z5 = zt3Var4.g;
            m82 m82Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                m82Var.p(i6, 9);
            } else {
                m82Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = gj7.w1(this.currentAccount).d4.edit();
            edit.putString(this.N, zt3Var4.toString());
            this.e = 3;
            edit.putInt(this.O, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                au3.q(i7).T = this.e;
            } else if (i4 == 1) {
                au3.q(i7).U = this.e;
            } else {
                au3.q(i7).V = this.e;
            }
            edit.commit();
            xfeVar.setChecked(z4);
            au3.q(this.currentAccount).g();
            this.M = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = au3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = au3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = au3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = au3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            kx7 kx7Var = (kx7) view;
            boolean z6 = kx7Var.e.h;
            if (i2 == this.storiesRow || ((ki6.a0 && f <= nm.M(76.0f)) || (!ki6.a0 && f >= view.getMeasuredWidth() - nm.M(76.0f)))) {
                zt3 zt3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        zt3Var4.c(zt3Var3);
                    } else if (i11 == 1) {
                        zt3Var4.c(zt3Var2);
                    } else if (i11 == 2) {
                        zt3Var4.c(zt3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= zt3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((zt3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = zt3Var4.a;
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
                    zt3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = gj7.w1(this.currentAccount).d4.edit();
                edit2.putString(str3, zt3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    au3.q(i14).T = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        au3.q(i14).U = this.e;
                    } else {
                        au3.q(i14).V = this.e;
                    }
                }
                edit2.commit();
                kx7Var.setChecked(z6 ^ z2);
                kf9 kf9Var = this.b;
                View I = kf9Var.I(view);
                kg9 W = I == null ? null : kf9Var.W(I);
                if (W != null) {
                    this.a.t(W, i2);
                }
                au3.q(this.currentAccount).g();
                this.M = true;
                v0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            i75 i75Var2 = new i75(getParentActivity(), (wie) null);
            dz0 dz0Var = (dz0) i75Var2.b;
            dz0Var.w0 = false;
            dz0Var.x0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((dz0) i75Var2.b).Q = linearLayout;
            zl5 zl5Var = new zl5(getParentActivity(), aje.h5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                zl5Var.setText(ki6.M0(2131753769, null));
            } else if (i2 == this.videosRow) {
                zl5Var.setText(ki6.M0(2131753758, null));
            } else {
                zl5Var.setText(ki6.M0(2131753790, null));
            }
            linearLayout.addView(zl5Var, nqh.c(-2.0f, -1));
            rs6[] rs6VarArr = new rs6[1];
            xfe[] xfeVarArr2 = new xfe[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            ufe[] ufeVarArr = new ufe[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                ufe ufeVar = new ufe(parentActivity);
                boolean z7 = ki6.a0;
                TextView textView = new TextView(parentActivity);
                ufeVar.a = textView;
                cke.X(textView, aje.d5, wieVar);
                vs8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((ki6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                ufeVar.addView(textView, nqh.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                ufeVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                ufeVar.addView(checkBoxSquare, nqh.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                ufeVarArr[i16] = ufeVar;
                if (i16 == 0) {
                    ufeVar.a(ki6.M0(2131753730, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    ufeVar.a(ki6.M0(2131753728, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    ufeVar.a(ki6.M0(2131753729, null), (o.a[2] & i8) != 0, true);
                } else {
                    ufeVar.a(ki6.M0(2131753731, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                ufeVarArr[i16].setBackgroundDrawable(aje.L0(false));
                ufe ufeVar2 = ufeVarArr[i16];
                zt3 zt3Var6 = o;
                rs6[] rs6VarArr2 = rs6VarArr;
                int i17 = i2;
                ufe[] ufeVarArr2 = ufeVarArr;
                l83 l83Var = new l83(this, ufeVar, ufeVarArr2, i17, rs6VarArr2, xfeVarArr2, animatorSetArr);
                i2 = i17;
                ufeVar2.setOnClickListener(l83Var);
                linearLayout.addView(ufeVarArr2[i16], nqh.c(50.0f, -1));
                i16++;
                rs6VarArr = rs6VarArr2;
                ufeVarArr = ufeVarArr2;
                i15 = 4;
                wieVar = null;
                animatorSetArr = animatorSetArr;
                o = zt3Var6;
            }
            zt3 zt3Var7 = o;
            final ufe[] ufeVarArr3 = ufeVarArr;
            AnimatorSet[] animatorSetArr2 = animatorSetArr;
            final rs6[] rs6VarArr3 = rs6VarArr;
            if (i2 != this.photosRow) {
                jge jgeVar = new jge(getParentActivity());
                n83 n83Var = new n83(this, getParentActivity(), i2, jgeVar, xfeVarArr2, animatorSetArr2);
                xfe[] xfeVarArr3 = xfeVarArr2;
                rs6VarArr3[0] = n83Var;
                n83Var.setSize(zt3Var7.b[x]);
                linearLayout.addView(rs6VarArr3[0], nqh.o(-1, 50));
                View xfeVar2 = new xfe(21, null, getParentActivity(), true);
                xfeVarArr3[0] = xfeVar2;
                linearLayout.addView(xfeVar2, nqh.o(-1, 48));
                xfeVarArr3[0].setOnClickListener(new o81(xfeVarArr3, (byte) 27));
                cke.h(aje.U6, null, jgeVar);
                linearLayout.addView(jgeVar, nqh.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    rs6VarArr3[0].setText(ki6.M0(2131753785, null));
                    xfeVarArr3[0].f(ki6.M0(2131753765, null), zt3Var7.c, false);
                    i75Var = i75Var2;
                    jgeVar.setText(ki6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, nm.j0(zt3Var7.b[x], false, false)));
                    xfeVarArr = xfeVarArr3;
                } else {
                    i75Var = i75Var2;
                    rs6VarArr3[0].setText(ki6.M0(2131753786, null));
                    xfeVarArr3[0].f(ki6.M0(2131753767, null), zt3Var7.d, false);
                    jgeVar.setText(ki6.M0(2131753766, null));
                    xfeVarArr = xfeVarArr3;
                }
            } else {
                i75Var = i75Var2;
                rs6VarArr3[0] = null;
                xfeVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                cke.h(aje.X6, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                xfeVarArr = xfeVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r15 = 0;
                        arrayList = null;
                        rs6VarArr3[0].a(null, false);
                        xfeVarArr[0].e(null, false);
                        break;
                    }
                    if (ufeVarArr3[i18].b.h) {
                        arrayList = null;
                        r15 = 0;
                        break;
                    }
                    i18++;
                }
                if (zt3Var7.b[x] <= 2097152) {
                    xfeVarArr[r15].e(arrayList, r15);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
            linearLayout.addView(frameLayout, nqh.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = aje.h5;
            cke.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(nm.o());
            textView2.setText(ki6.M0(2131752532, null).toUpperCase());
            textView2.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
            frameLayout.addView(textView2, nqh.e(-2, 36, 51));
            final i75 i75Var3 = i75Var;
            textView2.setOnClickListener(new o81(i75Var3, (byte) 28));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            cke.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(nm.o());
            textView3.setText(ki6.M0(2131745508, null).toUpperCase());
            textView3.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
            frameLayout.addView(textView3, nqh.e(-2, 36, 53));
            final String str5 = str;
            final String str6 = str2;
            final int i20 = i2;
            final int i21 = i8;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: m83
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.x0(ufeVarArr3, i21, rs6VarArr3, x, xfeVarArr, i20, str5, str6, i75Var3, view);
                }
            });
            showDialog((dz0) i75Var3.b);
        }
    }

    public final void z0(cva cvaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            zt3 zt3Var = (zt3) arrayList.get(i);
            if (zt3Var == this.H) {
                strArr[i] = ki6.M0(2131753787, null);
            } else if (zt3Var == this.I) {
                strArr[i] = ki6.M0(2131753783, null);
            } else if (zt3Var == this.J) {
                strArr[i] = ki6.M0(2131753788, null);
            } else {
                strArr[i] = ki6.M0(2131753794, null);
            }
        }
        cvaVar.b(this.d, null, strArr);
    }
}
