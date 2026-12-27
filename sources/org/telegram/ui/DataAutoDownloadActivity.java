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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final bx3 H;
    public final bx3 I;
    public final bx3 J;
    public final bx3 K;
    public final bx3 L;
    public boolean M;
    public final String N;
    public final String O;
    public ma2 a;
    private int autoDownloadRow;
    public oo9 b;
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
        bx3 bx3Var = cx3.q(this.currentAccount).N;
        this.H = bx3Var;
        bx3 bx3Var2 = cx3.q(this.currentAccount).O;
        this.I = bx3Var2;
        bx3 bx3Var3 = cx3.q(this.currentAccount).P;
        this.J = bx3Var3;
        if (i == 0) {
            this.e = cx3.q(this.currentAccount).T;
            this.K = cx3.q(this.currentAccount).Q;
            this.L = bx3Var2;
            this.N = "mobilePreset";
            this.O = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = cx3.q(i2).U;
            this.K = cx3.q(this.currentAccount).R;
            this.L = bx3Var3;
            this.N = "wifiPreset";
            this.O = "currentWifiPreset";
            return;
        }
        this.e = cx3.q(i2).V;
        this.K = cx3.q(this.currentAccount).S;
        this.L = bx3Var;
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
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.H6));
        hashSet.add(Integer.valueOf(ord.G6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.a6));
        hashSet.add(Integer.valueOf(ord.Y5));
        hashSet.add(Integer.valueOf(ord.Z5));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(qo6.M0(2131753778, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(qo6.M0(2131753773, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(qo6.M0(2131753776, null));
        }
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 9));
        this.a = new ma2(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((lh3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new xh6(1, false));
        frameLayout.addView(this.b, tzg.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new oq2(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.b, 16, new Class[]{or5.class, p48.class, e6b.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.I6));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.J6));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.K6));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.L6));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.M6));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.N6));
        arrayList.add(new ssd(this.b, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.G6));
        arrayList.add(new ssd(this.b, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.H6));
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
            cx3.q(this.currentAccount).w(this.f);
            this.M = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ma2 ma2Var = this.a;
        if (ma2Var != null) {
            ma2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        bx3 bx3Var = this.H;
        arrayList.add(bx3Var);
        bx3 bx3Var2 = this.I;
        arrayList.add(bx3Var2);
        bx3 bx3Var3 = this.J;
        arrayList.add(bx3Var3);
        bx3 bx3Var4 = this.K;
        if (!bx3Var4.a(bx3Var) && !bx3Var4.a(bx3Var2) && !bx3Var4.a(bx3Var3)) {
            arrayList.add(bx3Var4);
        }
        Collections.sort(arrayList, new v43((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && bx3Var4.a(bx3Var))) {
            this.d = arrayList.indexOf(bx3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && bx3Var4.a(bx3Var2))) {
                this.d = arrayList.indexOf(bx3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && bx3Var4.a(bx3Var3))) {
                    this.d = arrayList.indexOf(bx3Var3);
                } else {
                    this.d = arrayList.indexOf(bx3Var4);
                }
            }
        }
        oo9 oo9Var = this.b;
        if (oo9Var != null) {
            pp9 N = oo9Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof e6b) {
                    z0((e6b) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void w0(iod iodVar, iod[] iodVarArr, int i, pz6[] pz6VarArr, lod[] lodVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            iodVar.setChecked(!iodVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= iodVarArr.length) {
                    z = false;
                    break;
                } else if (iodVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || pz6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            pz6VarArr[0].a(arrayList, z);
            if (pz6VarArr[0].getSize() > 2097152) {
                lodVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new qi2((Object) animatorSetArr, (byte) 8));
            animatorSetArr[0].setDuration(150L);
            animatorSetArr[0].start();
        }
    }

    public final void x0(iod[] iodVarArr, int i, pz6[] pz6VarArr, int i2, lod[] lodVarArr, int i3, String str, String str2, mgf mgfVar, View view) {
        int i4 = this.e;
        bx3 bx3Var = this.K;
        if (i4 != 3) {
            if (i4 == 0) {
                bx3Var.c(this.H);
            } else if (i4 == 1) {
                bx3Var.c(this.I);
            } else if (i4 == 2) {
                bx3Var.c(this.J);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (iodVarArr[i5].b.h) {
                int[] iArr = bx3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = bx3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        pz6 pz6Var = pz6VarArr[0];
        if (pz6Var != null) {
            pz6Var.getSize();
            bx3Var.b[i2] = (int) pz6VarArr[0].getSize();
        }
        lod lodVar = lodVarArr[0];
        if (lodVar != null) {
            int i6 = this.videosRow;
            Switch r9 = lodVar.e;
            if (i3 == i6) {
                bx3Var.c = r9.h;
            } else {
                bx3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = kq7.w1(this.currentAccount).d4.edit();
        edit.putString(str, bx3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            cx3.q(i7).T = this.e;
        } else if (i8 == 1) {
            cx3.q(i7).U = this.e;
        } else {
            cx3.q(i7).V = this.e;
        }
        edit.commit();
        ((d01) mgfVar.b).z0.run();
        pp9 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        cx3.q(this.currentAccount).g();
        this.M = true;
        v0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v20 */
    public final void y0(float f, int i, final View view) {
        bx3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        final lod[] lodVarArr;
        ?? r12;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        bx3 bx3Var = this.J;
        bx3 bx3Var2 = this.I;
        bx3 bx3Var3 = this.H;
        int i4 = this.f;
        bx3 bx3Var4 = this.K;
        krd krdVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    bx3Var4.c(bx3Var3);
                } else if (i5 == 1) {
                    bx3Var4.c(bx3Var2);
                } else if (i5 == 2) {
                    bx3Var4.c(bx3Var);
                }
            }
            lod lodVar = (lod) view;
            boolean z3 = lodVar.e.h;
            if (z3 || !bx3Var4.g) {
                bx3Var4.g = !bx3Var4.g;
            } else {
                System.arraycopy(this.L.a, 0, bx3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(bx3Var4.g ? ord.Z5 : ord.Y5));
            boolean z4 = !z3;
            lodVar.b(ord.v0(null, bx3Var4.g ? ord.Z5 : ord.Y5, false), z4);
            A0();
            boolean z5 = bx3Var4.g;
            ma2 ma2Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                ma2Var.p(i6, 9);
            } else {
                ma2Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = kq7.w1(this.currentAccount).d4.edit();
            edit.putString(this.N, bx3Var4.toString());
            this.e = 3;
            edit.putInt(this.O, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                cx3.q(i7).T = this.e;
            } else if (i4 == 1) {
                cx3.q(i7).U = this.e;
            } else {
                cx3.q(i7).V = this.e;
            }
            edit.commit();
            lodVar.setChecked(z4);
            cx3.q(this.currentAccount).g();
            this.M = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = cx3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = cx3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = cx3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = cx3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            p48 p48Var = (p48) view;
            boolean z6 = p48Var.e.h;
            if (i2 == this.storiesRow || ((qo6.a0 && f <= an.M(76.0f)) || (!qo6.a0 && f >= view.getMeasuredWidth() - an.M(76.0f)))) {
                bx3 bx3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        bx3Var4.c(bx3Var3);
                    } else if (i11 == 1) {
                        bx3Var4.c(bx3Var2);
                    } else if (i11 == 2) {
                        bx3Var4.c(bx3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= bx3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((bx3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = bx3Var4.a;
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
                    bx3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = kq7.w1(this.currentAccount).d4.edit();
                edit2.putString(str3, bx3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    cx3.q(i14).T = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        cx3.q(i14).U = this.e;
                    } else {
                        cx3.q(i14).V = this.e;
                    }
                }
                edit2.commit();
                p48Var.setChecked(z6 ^ z2);
                oo9 oo9Var = this.b;
                View I = oo9Var.I(view);
                pp9 W = I == null ? null : oo9Var.W(I);
                if (W != null) {
                    this.a.t(W, i2);
                }
                cx3.q(this.currentAccount).g();
                this.M = true;
                v0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            final mgf mgfVar = new mgf(getParentActivity(), (krd) null);
            Object obj = mgfVar.b;
            d01 d01Var = (d01) obj;
            d01Var.w0 = false;
            d01Var.x0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((d01) obj).Q = linearLayout;
            or5 or5Var = new or5(getParentActivity(), ord.h5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                or5Var.setText(qo6.M0(2131753769, null));
            } else if (i2 == this.videosRow) {
                or5Var.setText(qo6.M0(2131753758, null));
            } else {
                or5Var.setText(qo6.M0(2131753790, null));
            }
            linearLayout.addView(or5Var, tzg.c(-2.0f, -1));
            pz6[] pz6VarArr = new pz6[1];
            lod[] lodVarArr2 = new lod[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            iod[] iodVarArr = new iod[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                iod iodVar = new iod(parentActivity);
                boolean z7 = qo6.a0;
                TextView textView = new TextView(parentActivity);
                iodVar.a = textView;
                pz6[] pz6VarArr2 = pz6VarArr;
                qsd.X(textView, ord.d5, krdVar);
                g19.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((qo6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                iodVar.addView(textView, tzg.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                iodVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                iodVar.addView(checkBoxSquare, tzg.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                iodVarArr[i16] = iodVar;
                if (i16 == 0) {
                    iodVar.a(qo6.M0(2131753730, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    iodVar.a(qo6.M0(2131753728, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    iodVar.a(qo6.M0(2131753729, null), (o.a[2] & i8) != 0, true);
                } else {
                    iodVar.a(qo6.M0(2131753731, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                iodVarArr[i16].setBackgroundDrawable(ord.L0(false));
                iod iodVar2 = iodVarArr[i16];
                bx3 bx3Var6 = o;
                int i17 = i2;
                iod[] iodVarArr2 = iodVarArr;
                ib3 ib3Var = new ib3(this, iodVar, iodVarArr2, i17, pz6VarArr2, lodVarArr2, animatorSetArr);
                i2 = i17;
                iodVar2.setOnClickListener(ib3Var);
                linearLayout.addView(iodVarArr2[i16], tzg.c(50.0f, -1));
                i16++;
                o = bx3Var6;
                iodVarArr = iodVarArr2;
                pz6VarArr = pz6VarArr2;
                i15 = 4;
                krdVar = null;
            }
            bx3 bx3Var7 = o;
            final pz6[] pz6VarArr3 = pz6VarArr;
            final iod[] iodVarArr3 = iodVarArr;
            if (i2 != this.photosRow) {
                xod xodVar = new xod(getParentActivity());
                kb3 kb3Var = new kb3(this, getParentActivity(), i2, xodVar, lodVarArr2, animatorSetArr);
                lod[] lodVarArr3 = lodVarArr2;
                pz6VarArr3[0] = kb3Var;
                kb3Var.setSize(bx3Var7.b[x]);
                linearLayout.addView(pz6VarArr3[0], tzg.o(-1, 50));
                View lodVar2 = new lod(21, null, getParentActivity(), true);
                lodVarArr3[0] = lodVar2;
                linearLayout.addView(lodVar2, tzg.o(-1, 48));
                lodVarArr3[0].setOnClickListener(new t91(lodVarArr3, (byte) 27));
                qsd.h(ord.U6, null, xodVar);
                linearLayout.addView(xodVar, tzg.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    pz6VarArr3[0].setText(qo6.M0(2131753785, null));
                    lodVarArr3[0].f(qo6.M0(2131753765, null), bx3Var7.c, false);
                    xodVar.setText(qo6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, an.j0(bx3Var7.b[x], false, false)));
                    bx3Var7 = bx3Var7;
                    lodVarArr = lodVarArr3;
                } else {
                    pz6VarArr3[0].setText(qo6.M0(2131753786, null));
                    lodVarArr3[0].f(qo6.M0(2131753767, null), bx3Var7.d, false);
                    xodVar.setText(qo6.M0(2131753766, null));
                    lodVarArr = lodVarArr3;
                }
            } else {
                pz6VarArr3[0] = null;
                lodVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                qsd.h(ord.X6, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                lodVarArr = lodVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r12 = 0;
                        arrayList = null;
                        pz6VarArr3[0].a(null, false);
                        lodVarArr[0].e(null, false);
                        break;
                    }
                    if (iodVarArr3[i18].b.h) {
                        arrayList = null;
                        r12 = 0;
                        break;
                    }
                    i18++;
                }
                if (bx3Var7.b[x] <= 2097152) {
                    lodVarArr[r12].e(arrayList, r12);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
            linearLayout.addView(frameLayout, tzg.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = ord.h5;
            qsd.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(an.o());
            textView2.setText(qo6.M0(2131752532, null).toUpperCase());
            textView2.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
            frameLayout.addView(textView2, tzg.e(-2, 36, 51));
            textView2.setOnClickListener(new t91(mgfVar, (byte) 28));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            qsd.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(an.o());
            textView3.setText(qo6.M0(2131745508, null).toUpperCase());
            textView3.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
            frameLayout.addView(textView3, tzg.e(-2, 36, 53));
            final int i20 = i2;
            final int i21 = i8;
            final String str5 = str;
            final String str6 = str2;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: jb3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.x0(iodVarArr3, i21, pz6VarArr3, x, lodVarArr, i20, str5, str6, mgfVar, view);
                }
            });
            showDialog((d01) obj);
        }
    }

    public final void z0(e6b e6bVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            bx3 bx3Var = (bx3) arrayList.get(i);
            if (bx3Var == this.H) {
                strArr[i] = qo6.M0(2131753787, null);
            } else if (bx3Var == this.I) {
                strArr[i] = qo6.M0(2131753783, null);
            } else if (bx3Var == this.J) {
                strArr[i] = qo6.M0(2131753788, null);
            } else {
                strArr[i] = qo6.M0(2131753794, null);
            }
        }
        e6bVar.b(this.d, null, strArr);
    }
}
