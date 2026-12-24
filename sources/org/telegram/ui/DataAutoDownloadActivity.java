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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final hx3 H;
    public final hx3 I;
    public final hx3 J;
    public final hx3 K;
    public final hx3 L;
    public boolean M;
    public final String N;
    public final String O;
    public ta2 a;
    private int autoDownloadRow;
    public uo9 b;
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
        hx3 hx3Var = ix3.q(this.currentAccount).N;
        this.H = hx3Var;
        hx3 hx3Var2 = ix3.q(this.currentAccount).O;
        this.I = hx3Var2;
        hx3 hx3Var3 = ix3.q(this.currentAccount).P;
        this.J = hx3Var3;
        if (i == 0) {
            this.e = ix3.q(this.currentAccount).T;
            this.K = ix3.q(this.currentAccount).Q;
            this.L = hx3Var2;
            this.N = "mobilePreset";
            this.O = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = ix3.q(i2).U;
            this.K = ix3.q(this.currentAccount).R;
            this.L = hx3Var3;
            this.N = "wifiPreset";
            this.O = "currentWifiPreset";
            return;
        }
        this.e = ix3.q(i2).V;
        this.K = ix3.q(this.currentAccount).S;
        this.L = hx3Var;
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
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.H6));
        hashSet.add(Integer.valueOf(l8c.G6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.a6));
        hashSet.add(Integer.valueOf(l8c.Y5));
        hashSet.add(Integer.valueOf(l8c.Z5));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(xo6.M0(2131753778, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(xo6.M0(2131753773, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(xo6.M0(2131753776, null));
        }
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 9));
        this.a = new ta2(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        uo9 uo9Var = new uo9(context, null);
        this.b = uo9Var;
        uo9Var.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((th3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new di6(1, false));
        frameLayout.addView(this.b, mgf.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new wq2(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.b, 16, new Class[]{xr5.class, u48.class, l6b.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.I6));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.J6));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.K6));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.L6));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.M6));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.N6));
        arrayList.add(new p9c(this.b, 0, new Class[]{u48.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.G6));
        arrayList.add(new p9c(this.b, 0, new Class[]{u48.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.H6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        u0();
        A0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.M) {
            ix3.q(this.currentAccount).w(this.f);
            this.M = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ta2 ta2Var = this.a;
        if (ta2Var != null) {
            ta2Var.f();
        }
    }

    public final void u0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        hx3 hx3Var = this.H;
        arrayList.add(hx3Var);
        hx3 hx3Var2 = this.I;
        arrayList.add(hx3Var2);
        hx3 hx3Var3 = this.J;
        arrayList.add(hx3Var3);
        hx3 hx3Var4 = this.K;
        if (!hx3Var4.a(hx3Var) && !hx3Var4.a(hx3Var2) && !hx3Var4.a(hx3Var3)) {
            arrayList.add(hx3Var4);
        }
        Collections.sort(arrayList, new d53((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && hx3Var4.a(hx3Var))) {
            this.d = arrayList.indexOf(hx3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && hx3Var4.a(hx3Var2))) {
                this.d = arrayList.indexOf(hx3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && hx3Var4.a(hx3Var3))) {
                    this.d = arrayList.indexOf(hx3Var3);
                } else {
                    this.d = arrayList.indexOf(hx3Var4);
                }
            }
        }
        uo9 uo9Var = this.b;
        if (uo9Var != null) {
            vp9 N = uo9Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof l6b) {
                    z0((l6b) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(d5c d5cVar, d5c[] d5cVarArr, int i, xz6[] xz6VarArr, g5c[] g5cVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            d5cVar.setChecked(!d5cVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= d5cVarArr.length) {
                    z = false;
                    break;
                } else if (d5cVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || xz6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            xz6VarArr[0].a(arrayList, z);
            if (xz6VarArr[0].getSize() > 2097152) {
                g5cVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new zi2((Object) animatorSetArr, (byte) 8));
            animatorSetArr[0].setDuration(150L);
            animatorSetArr[0].start();
        }
    }

    public final void x0(d5c[] d5cVarArr, int i, xz6[] xz6VarArr, int i2, g5c[] g5cVarArr, int i3, String str, String str2, fxd fxdVar, View view) {
        int i4 = this.e;
        hx3 hx3Var = this.K;
        if (i4 != 3) {
            if (i4 == 0) {
                hx3Var.c(this.H);
            } else if (i4 == 1) {
                hx3Var.c(this.I);
            } else if (i4 == 2) {
                hx3Var.c(this.J);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (d5cVarArr[i5].b.h) {
                int[] iArr = hx3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = hx3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        xz6 xz6Var = xz6VarArr[0];
        if (xz6Var != null) {
            xz6Var.getSize();
            hx3Var.b[i2] = (int) xz6VarArr[0].getSize();
        }
        g5c g5cVar = g5cVarArr[0];
        if (g5cVar != null) {
            int i6 = this.videosRow;
            Switch r9 = g5cVar.e;
            if (i3 == i6) {
                hx3Var.c = r9.h;
            } else {
                hx3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = pq7.v1(this.currentAccount).d4.edit();
        edit.putString(str, hx3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            ix3.q(i7).T = this.e;
        } else if (i8 == 1) {
            ix3.q(i7).U = this.e;
        } else {
            ix3.q(i7).V = this.e;
        }
        edit.commit();
        ((i01) fxdVar.b).z0.run();
        vp9 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        ix3.q(this.currentAccount).g();
        this.M = true;
        u0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v20 */
    public final void y0(float f, int i, final View view) {
        hx3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        final g5c[] g5cVarArr;
        ?? r12;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        hx3 hx3Var = this.J;
        hx3 hx3Var2 = this.I;
        hx3 hx3Var3 = this.H;
        int i4 = this.f;
        hx3 hx3Var4 = this.K;
        h8c h8cVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    hx3Var4.c(hx3Var3);
                } else if (i5 == 1) {
                    hx3Var4.c(hx3Var2);
                } else if (i5 == 2) {
                    hx3Var4.c(hx3Var);
                }
            }
            g5c g5cVar = (g5c) view;
            boolean z3 = g5cVar.e.h;
            if (z3 || !hx3Var4.g) {
                hx3Var4.g = !hx3Var4.g;
            } else {
                System.arraycopy(this.L.a, 0, hx3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(hx3Var4.g ? l8c.Z5 : l8c.Y5));
            boolean z4 = !z3;
            g5cVar.b(l8c.v0(null, hx3Var4.g ? l8c.Z5 : l8c.Y5, false), z4);
            A0();
            boolean z5 = hx3Var4.g;
            ta2 ta2Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                ta2Var.p(i6, 9);
            } else {
                ta2Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = pq7.v1(this.currentAccount).d4.edit();
            edit.putString(this.N, hx3Var4.toString());
            this.e = 3;
            edit.putInt(this.O, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                ix3.q(i7).T = this.e;
            } else if (i4 == 1) {
                ix3.q(i7).U = this.e;
            } else {
                ix3.q(i7).V = this.e;
            }
            edit.commit();
            g5cVar.setChecked(z4);
            ix3.q(this.currentAccount).g();
            this.M = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = ix3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = ix3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = ix3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = ix3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            u48 u48Var = (u48) view;
            boolean z6 = u48Var.e.h;
            if (i2 == this.storiesRow || ((xo6.a0 && f <= cn.M(76.0f)) || (!xo6.a0 && f >= view.getMeasuredWidth() - cn.M(76.0f)))) {
                hx3 hx3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        hx3Var4.c(hx3Var3);
                    } else if (i11 == 1) {
                        hx3Var4.c(hx3Var2);
                    } else if (i11 == 2) {
                        hx3Var4.c(hx3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= hx3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((hx3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = hx3Var4.a;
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
                    hx3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = pq7.v1(this.currentAccount).d4.edit();
                edit2.putString(str3, hx3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    ix3.q(i14).T = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        ix3.q(i14).U = this.e;
                    } else {
                        ix3.q(i14).V = this.e;
                    }
                }
                edit2.commit();
                u48Var.setChecked(z6 ^ z2);
                uo9 uo9Var = this.b;
                View I = uo9Var.I(view);
                vp9 W = I == null ? null : uo9Var.W(I);
                if (W != null) {
                    this.a.t(W, i2);
                }
                ix3.q(this.currentAccount).g();
                this.M = true;
                u0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            final fxd fxdVar = new fxd(getParentActivity(), (h8c) null);
            Object obj = fxdVar.b;
            i01 i01Var = (i01) obj;
            i01Var.w0 = false;
            i01Var.x0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((i01) obj).Q = linearLayout;
            xr5 xr5Var = new xr5(getParentActivity(), l8c.h5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                xr5Var.setText(xo6.M0(2131753769, null));
            } else if (i2 == this.videosRow) {
                xr5Var.setText(xo6.M0(2131753758, null));
            } else {
                xr5Var.setText(xo6.M0(2131753790, null));
            }
            linearLayout.addView(xr5Var, mgf.c(-2.0f, -1));
            xz6[] xz6VarArr = new xz6[1];
            g5c[] g5cVarArr2 = new g5c[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            d5c[] d5cVarArr = new d5c[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                d5c d5cVar = new d5c(parentActivity);
                boolean z7 = xo6.a0;
                TextView textView = new TextView(parentActivity);
                d5cVar.a = textView;
                xz6[] xz6VarArr2 = xz6VarArr;
                n9c.X(textView, l8c.d5, h8cVar);
                j19.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((xo6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                d5cVar.addView(textView, mgf.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                d5cVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                d5cVar.addView(checkBoxSquare, mgf.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                d5cVarArr[i16] = d5cVar;
                if (i16 == 0) {
                    d5cVar.a(xo6.M0(2131753730, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    d5cVar.a(xo6.M0(2131753728, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    d5cVar.a(xo6.M0(2131753729, null), (o.a[2] & i8) != 0, true);
                } else {
                    d5cVar.a(xo6.M0(2131753731, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                d5cVarArr[i16].setBackgroundDrawable(l8c.L0(false));
                d5c d5cVar2 = d5cVarArr[i16];
                hx3 hx3Var6 = o;
                int i17 = i2;
                d5c[] d5cVarArr2 = d5cVarArr;
                qb3 qb3Var = new qb3(this, d5cVar, d5cVarArr2, i17, xz6VarArr2, g5cVarArr2, animatorSetArr);
                i2 = i17;
                d5cVar2.setOnClickListener(qb3Var);
                linearLayout.addView(d5cVarArr2[i16], mgf.c(50.0f, -1));
                i16++;
                o = hx3Var6;
                d5cVarArr = d5cVarArr2;
                xz6VarArr = xz6VarArr2;
                i15 = 4;
                h8cVar = null;
            }
            hx3 hx3Var7 = o;
            final xz6[] xz6VarArr3 = xz6VarArr;
            final d5c[] d5cVarArr3 = d5cVarArr;
            if (i2 != this.photosRow) {
                s5c s5cVar = new s5c(getParentActivity());
                sb3 sb3Var = new sb3(this, getParentActivity(), i2, s5cVar, g5cVarArr2, animatorSetArr);
                g5c[] g5cVarArr3 = g5cVarArr2;
                xz6VarArr3[0] = sb3Var;
                sb3Var.setSize(hx3Var7.b[x]);
                linearLayout.addView(xz6VarArr3[0], mgf.o(-1, 50));
                View g5cVar2 = new g5c(21, null, getParentActivity(), true);
                g5cVarArr3[0] = g5cVar2;
                linearLayout.addView(g5cVar2, mgf.o(-1, 48));
                g5cVarArr3[0].setOnClickListener(new z91(g5cVarArr3, (byte) 27));
                n9c.h(l8c.U6, null, s5cVar);
                linearLayout.addView(s5cVar, mgf.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    xz6VarArr3[0].setText(xo6.M0(2131753785, null));
                    g5cVarArr3[0].f(xo6.M0(2131753765, null), hx3Var7.c, false);
                    s5cVar.setText(xo6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, cn.j0(hx3Var7.b[x], false, false)));
                    hx3Var7 = hx3Var7;
                    g5cVarArr = g5cVarArr3;
                } else {
                    xz6VarArr3[0].setText(xo6.M0(2131753786, null));
                    g5cVarArr3[0].f(xo6.M0(2131753767, null), hx3Var7.d, false);
                    s5cVar.setText(xo6.M0(2131753766, null));
                    g5cVarArr = g5cVarArr3;
                }
            } else {
                xz6VarArr3[0] = null;
                g5cVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                n9c.h(l8c.X6, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                g5cVarArr = g5cVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r12 = 0;
                        arrayList = null;
                        xz6VarArr3[0].a(null, false);
                        g5cVarArr[0].e(null, false);
                        break;
                    }
                    if (d5cVarArr3[i18].b.h) {
                        arrayList = null;
                        r12 = 0;
                        break;
                    }
                    i18++;
                }
                if (hx3Var7.b[x] <= 2097152) {
                    g5cVarArr[r12].e(arrayList, r12);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
            linearLayout.addView(frameLayout, mgf.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = l8c.h5;
            n9c.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(cn.o());
            textView2.setText(xo6.M0(2131752532, null).toUpperCase());
            textView2.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
            frameLayout.addView(textView2, mgf.e(-2, 36, 51));
            textView2.setOnClickListener(new z91(fxdVar, (byte) 28));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            n9c.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(cn.o());
            textView3.setText(xo6.M0(2131745505, null).toUpperCase());
            textView3.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
            frameLayout.addView(textView3, mgf.e(-2, 36, 53));
            final int i20 = i2;
            final int i21 = i8;
            final String str5 = str;
            final String str6 = str2;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: rb3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.x0(d5cVarArr3, i21, xz6VarArr3, x, g5cVarArr, i20, str5, str6, fxdVar, view);
                }
            });
            showDialog((i01) obj);
        }
    }

    public final void z0(l6b l6bVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            hx3 hx3Var = (hx3) arrayList.get(i);
            if (hx3Var == this.H) {
                strArr[i] = xo6.M0(2131753787, null);
            } else if (hx3Var == this.I) {
                strArr[i] = xo6.M0(2131753783, null);
            } else if (hx3Var == this.J) {
                strArr[i] = xo6.M0(2131753788, null);
            } else {
                strArr[i] = xo6.M0(2131753794, null);
            }
        }
        l6bVar.b(this.d, null, strArr);
    }
}
