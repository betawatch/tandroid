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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final ax3 H;
    public final ax3 I;
    public final ax3 J;
    public final ax3 K;
    public final ax3 L;
    public boolean M;
    public final String N;
    public final String O;
    public la2 a;
    private int autoDownloadRow;
    public pn9 b;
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
        ax3 ax3Var = bx3.q(this.currentAccount).N;
        this.H = ax3Var;
        ax3 ax3Var2 = bx3.q(this.currentAccount).O;
        this.I = ax3Var2;
        ax3 ax3Var3 = bx3.q(this.currentAccount).P;
        this.J = ax3Var3;
        if (i == 0) {
            this.e = bx3.q(this.currentAccount).T;
            this.K = bx3.q(this.currentAccount).Q;
            this.L = ax3Var2;
            this.N = "mobilePreset";
            this.O = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = bx3.q(i2).U;
            this.K = bx3.q(this.currentAccount).R;
            this.L = ax3Var3;
            this.N = "wifiPreset";
            this.O = "currentWifiPreset";
            return;
        }
        this.e = bx3.q(i2).V;
        this.K = bx3.q(this.currentAccount).S;
        this.L = ax3Var;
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
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.H6));
        hashSet.add(Integer.valueOf(fqd.G6));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.a6));
        hashSet.add(Integer.valueOf(fqd.Y5));
        hashSet.add(Integer.valueOf(fqd.Z5));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(oo6.M0(2131753778, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(oo6.M0(2131753773, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(oo6.M0(2131753776, null));
        }
        ww5 ww5Var = this.parentLayout;
        if (ww5Var != null && ((ActionBarLayout) ww5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 9));
        this.a = new la2(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        pn9 pn9Var = new pn9(context, null);
        this.b = pn9Var;
        pn9Var.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((kh3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new vh6(1, false));
        frameLayout.addView(this.b, hyg.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new nq2(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.b, 16, new Class[]{mr5.class, b48.class, f5b.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
        arrayList.add(new jrd(this.b, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.I6));
        arrayList.add(new jrd(this.b, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.J6));
        arrayList.add(new jrd(this.b, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.K6));
        arrayList.add(new jrd(this.b, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.L6));
        arrayList.add(new jrd(this.b, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.M6));
        arrayList.add(new jrd(this.b, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.N6));
        arrayList.add(new jrd(this.b, 0, new Class[]{b48.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.G6));
        arrayList.add(new jrd(this.b, 0, new Class[]{b48.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.H6));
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
            bx3.q(this.currentAccount).w(this.f);
            this.M = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        la2 la2Var = this.a;
        if (la2Var != null) {
            la2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ax3 ax3Var = this.H;
        arrayList.add(ax3Var);
        ax3 ax3Var2 = this.I;
        arrayList.add(ax3Var2);
        ax3 ax3Var3 = this.J;
        arrayList.add(ax3Var3);
        ax3 ax3Var4 = this.K;
        if (!ax3Var4.a(ax3Var) && !ax3Var4.a(ax3Var2) && !ax3Var4.a(ax3Var3)) {
            arrayList.add(ax3Var4);
        }
        Collections.sort(arrayList, new u43((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && ax3Var4.a(ax3Var))) {
            this.d = arrayList.indexOf(ax3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && ax3Var4.a(ax3Var2))) {
                this.d = arrayList.indexOf(ax3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && ax3Var4.a(ax3Var3))) {
                    this.d = arrayList.indexOf(ax3Var3);
                } else {
                    this.d = arrayList.indexOf(ax3Var4);
                }
            }
        }
        pn9 pn9Var = this.b;
        if (pn9Var != null) {
            qo9 N = pn9Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof f5b) {
                    z0((f5b) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void w0(zmd zmdVar, zmd[] zmdVarArr, int i, bz6[] bz6VarArr, cnd[] cndVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            zmdVar.setChecked(!zmdVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= zmdVarArr.length) {
                    z = false;
                    break;
                } else if (zmdVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || bz6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            bz6VarArr[0].a(arrayList, z);
            if (bz6VarArr[0].getSize() > 2097152) {
                cndVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new pi2((Object) animatorSetArr, (byte) 8));
            animatorSetArr[0].setDuration(150L);
            animatorSetArr[0].start();
        }
    }

    public final void x0(zmd[] zmdVarArr, int i, bz6[] bz6VarArr, int i2, cnd[] cndVarArr, int i3, String str, String str2, xef xefVar, View view) {
        int i4 = this.e;
        ax3 ax3Var = this.K;
        if (i4 != 3) {
            if (i4 == 0) {
                ax3Var.c(this.H);
            } else if (i4 == 1) {
                ax3Var.c(this.I);
            } else if (i4 == 2) {
                ax3Var.c(this.J);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (zmdVarArr[i5].b.h) {
                int[] iArr = ax3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = ax3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        bz6 bz6Var = bz6VarArr[0];
        if (bz6Var != null) {
            bz6Var.getSize();
            ax3Var.b[i2] = (int) bz6VarArr[0].getSize();
        }
        cnd cndVar = cndVarArr[0];
        if (cndVar != null) {
            int i6 = this.videosRow;
            Switch r9 = cndVar.e;
            if (i3 == i6) {
                ax3Var.c = r9.h;
            } else {
                ax3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = wp7.w1(this.currentAccount).d4.edit();
        edit.putString(str, ax3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            bx3.q(i7).T = this.e;
        } else if (i8 == 1) {
            bx3.q(i7).U = this.e;
        } else {
            bx3.q(i7).V = this.e;
        }
        edit.commit();
        ((d01) xefVar.b).z0.run();
        qo9 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        bx3.q(this.currentAccount).g();
        this.M = true;
        v0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v20 */
    public final void y0(float f, int i, final View view) {
        ax3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        final cnd[] cndVarArr;
        ?? r12;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        ax3 ax3Var = this.J;
        ax3 ax3Var2 = this.I;
        ax3 ax3Var3 = this.H;
        int i4 = this.f;
        ax3 ax3Var4 = this.K;
        bqd bqdVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    ax3Var4.c(ax3Var3);
                } else if (i5 == 1) {
                    ax3Var4.c(ax3Var2);
                } else if (i5 == 2) {
                    ax3Var4.c(ax3Var);
                }
            }
            cnd cndVar = (cnd) view;
            boolean z3 = cndVar.e.h;
            if (z3 || !ax3Var4.g) {
                ax3Var4.g = !ax3Var4.g;
            } else {
                System.arraycopy(this.L.a, 0, ax3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(ax3Var4.g ? fqd.Z5 : fqd.Y5));
            boolean z4 = !z3;
            cndVar.b(fqd.v0(null, ax3Var4.g ? fqd.Z5 : fqd.Y5, false), z4);
            A0();
            boolean z5 = ax3Var4.g;
            la2 la2Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                la2Var.p(i6, 9);
            } else {
                la2Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = wp7.w1(this.currentAccount).d4.edit();
            edit.putString(this.N, ax3Var4.toString());
            this.e = 3;
            edit.putInt(this.O, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                bx3.q(i7).T = this.e;
            } else if (i4 == 1) {
                bx3.q(i7).U = this.e;
            } else {
                bx3.q(i7).V = this.e;
            }
            edit.commit();
            cndVar.setChecked(z4);
            bx3.q(this.currentAccount).g();
            this.M = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = bx3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = bx3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = bx3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = bx3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            b48 b48Var = (b48) view;
            boolean z6 = b48Var.e.h;
            if (i2 == this.storiesRow || ((oo6.a0 && f <= an.M(76.0f)) || (!oo6.a0 && f >= view.getMeasuredWidth() - an.M(76.0f)))) {
                ax3 ax3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        ax3Var4.c(ax3Var3);
                    } else if (i11 == 1) {
                        ax3Var4.c(ax3Var2);
                    } else if (i11 == 2) {
                        ax3Var4.c(ax3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= ax3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((ax3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = ax3Var4.a;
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
                    ax3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = wp7.w1(this.currentAccount).d4.edit();
                edit2.putString(str3, ax3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    bx3.q(i14).T = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        bx3.q(i14).U = this.e;
                    } else {
                        bx3.q(i14).V = this.e;
                    }
                }
                edit2.commit();
                b48Var.setChecked(z6 ^ z2);
                pn9 pn9Var = this.b;
                View I = pn9Var.I(view);
                qo9 W = I == null ? null : pn9Var.W(I);
                if (W != null) {
                    this.a.t(W, i2);
                }
                bx3.q(this.currentAccount).g();
                this.M = true;
                v0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            final xef xefVar = new xef(getParentActivity(), (bqd) null);
            Object obj = xefVar.b;
            d01 d01Var = (d01) obj;
            d01Var.w0 = false;
            d01Var.x0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((d01) obj).Q = linearLayout;
            mr5 mr5Var = new mr5(getParentActivity(), fqd.h5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                mr5Var.setText(oo6.M0(2131753769, null));
            } else if (i2 == this.videosRow) {
                mr5Var.setText(oo6.M0(2131753758, null));
            } else {
                mr5Var.setText(oo6.M0(2131753790, null));
            }
            linearLayout.addView(mr5Var, hyg.c(-2.0f, -1));
            bz6[] bz6VarArr = new bz6[1];
            cnd[] cndVarArr2 = new cnd[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            zmd[] zmdVarArr = new zmd[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                zmd zmdVar = new zmd(parentActivity);
                boolean z7 = oo6.a0;
                TextView textView = new TextView(parentActivity);
                zmdVar.a = textView;
                bz6[] bz6VarArr2 = bz6VarArr;
                hrd.X(textView, fqd.d5, bqdVar);
                g09.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((oo6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                zmdVar.addView(textView, hyg.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                zmdVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                zmdVar.addView(checkBoxSquare, hyg.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                zmdVarArr[i16] = zmdVar;
                if (i16 == 0) {
                    zmdVar.a(oo6.M0(2131753730, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    zmdVar.a(oo6.M0(2131753728, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    zmdVar.a(oo6.M0(2131753729, null), (o.a[2] & i8) != 0, true);
                } else {
                    zmdVar.a(oo6.M0(2131753731, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                zmdVarArr[i16].setBackgroundDrawable(fqd.L0(false));
                zmd zmdVar2 = zmdVarArr[i16];
                ax3 ax3Var6 = o;
                int i17 = i2;
                zmd[] zmdVarArr2 = zmdVarArr;
                hb3 hb3Var = new hb3(this, zmdVar, zmdVarArr2, i17, bz6VarArr2, cndVarArr2, animatorSetArr);
                i2 = i17;
                zmdVar2.setOnClickListener(hb3Var);
                linearLayout.addView(zmdVarArr2[i16], hyg.c(50.0f, -1));
                i16++;
                o = ax3Var6;
                zmdVarArr = zmdVarArr2;
                bz6VarArr = bz6VarArr2;
                i15 = 4;
                bqdVar = null;
            }
            ax3 ax3Var7 = o;
            final bz6[] bz6VarArr3 = bz6VarArr;
            final zmd[] zmdVarArr3 = zmdVarArr;
            if (i2 != this.photosRow) {
                ond ondVar = new ond(getParentActivity());
                jb3 jb3Var = new jb3(this, getParentActivity(), i2, ondVar, cndVarArr2, animatorSetArr);
                cnd[] cndVarArr3 = cndVarArr2;
                bz6VarArr3[0] = jb3Var;
                jb3Var.setSize(ax3Var7.b[x]);
                linearLayout.addView(bz6VarArr3[0], hyg.o(-1, 50));
                View cndVar2 = new cnd(21, null, getParentActivity(), true);
                cndVarArr3[0] = cndVar2;
                linearLayout.addView(cndVar2, hyg.o(-1, 48));
                cndVarArr3[0].setOnClickListener(new s91(cndVarArr3, (byte) 27));
                hrd.h(fqd.U6, null, ondVar);
                linearLayout.addView(ondVar, hyg.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    bz6VarArr3[0].setText(oo6.M0(2131753785, null));
                    cndVarArr3[0].f(oo6.M0(2131753765, null), ax3Var7.c, false);
                    ondVar.setText(oo6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, an.j0(ax3Var7.b[x], false, false)));
                    ax3Var7 = ax3Var7;
                    cndVarArr = cndVarArr3;
                } else {
                    bz6VarArr3[0].setText(oo6.M0(2131753786, null));
                    cndVarArr3[0].f(oo6.M0(2131753767, null), ax3Var7.d, false);
                    ondVar.setText(oo6.M0(2131753766, null));
                    cndVarArr = cndVarArr3;
                }
            } else {
                bz6VarArr3[0] = null;
                cndVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                hrd.h(fqd.X6, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                cndVarArr = cndVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r12 = 0;
                        arrayList = null;
                        bz6VarArr3[0].a(null, false);
                        cndVarArr[0].e(null, false);
                        break;
                    }
                    if (zmdVarArr3[i18].b.h) {
                        arrayList = null;
                        r12 = 0;
                        break;
                    }
                    i18++;
                }
                if (ax3Var7.b[x] <= 2097152) {
                    cndVarArr[r12].e(arrayList, r12);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
            linearLayout.addView(frameLayout, hyg.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = fqd.h5;
            hrd.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(an.o());
            textView2.setText(oo6.M0(2131752532, null).toUpperCase());
            textView2.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
            frameLayout.addView(textView2, hyg.e(-2, 36, 51));
            textView2.setOnClickListener(new s91(xefVar, (byte) 28));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            hrd.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(an.o());
            textView3.setText(oo6.M0(2131745508, null).toUpperCase());
            textView3.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
            frameLayout.addView(textView3, hyg.e(-2, 36, 53));
            final int i20 = i2;
            final int i21 = i8;
            final String str5 = str;
            final String str6 = str2;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: ib3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.x0(zmdVarArr3, i21, bz6VarArr3, x, cndVarArr, i20, str5, str6, xefVar, view);
                }
            });
            showDialog((d01) obj);
        }
    }

    public final void z0(f5b f5bVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            ax3 ax3Var = (ax3) arrayList.get(i);
            if (ax3Var == this.H) {
                strArr[i] = oo6.M0(2131753787, null);
            } else if (ax3Var == this.I) {
                strArr[i] = oo6.M0(2131753783, null);
            } else if (ax3Var == this.J) {
                strArr[i] = oo6.M0(2131753788, null);
            } else {
                strArr[i] = oo6.M0(2131753794, null);
            }
        }
        f5bVar.b(this.d, null, strArr);
    }
}
