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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final aw3 H;
    public final aw3 I;
    public final aw3 J;
    public final aw3 K;
    public final aw3 L;
    public boolean M;
    public final String N;
    public final String O;
    public w92 a;
    private int autoDownloadRow;
    public bn9 b;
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
        aw3 aw3Var = bw3.q(this.currentAccount).N;
        this.H = aw3Var;
        aw3 aw3Var2 = bw3.q(this.currentAccount).O;
        this.I = aw3Var2;
        aw3 aw3Var3 = bw3.q(this.currentAccount).P;
        this.J = aw3Var3;
        if (i == 0) {
            this.e = bw3.q(this.currentAccount).T;
            this.K = bw3.q(this.currentAccount).Q;
            this.L = aw3Var2;
            this.N = "mobilePreset";
            this.O = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = bw3.q(i2).U;
            this.K = bw3.q(this.currentAccount).R;
            this.L = aw3Var3;
            this.N = "wifiPreset";
            this.O = "currentWifiPreset";
            return;
        }
        this.e = bw3.q(i2).V;
        this.K = bw3.q(this.currentAccount).S;
        this.L = aw3Var;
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
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.H6));
        hashSet.add(Integer.valueOf(j6c.G6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.a6));
        hashSet.add(Integer.valueOf(j6c.Y5));
        hashSet.add(Integer.valueOf(j6c.Z5));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(on6.M0(2131753810, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(on6.M0(2131753805, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(on6.M0(2131753808, null));
        }
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 9));
        this.a = new w92(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((pg3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new ug6(1, false));
        frameLayout.addView(this.b, zdf.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new lz2(this, (byte) 11));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.b, 16, new Class[]{qq5.class, g38.class, o4b.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.I6));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.J6));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.K6));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.L6));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.M6));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.N6));
        arrayList.add(new o7c(this.b, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.G6));
        arrayList.add(new o7c(this.b, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.H6));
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
            bw3.q(this.currentAccount).w(this.f);
            this.M = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        w92 w92Var = this.a;
        if (w92Var != null) {
            w92Var.f();
        }
    }

    public final void u0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        aw3 aw3Var = this.H;
        arrayList.add(aw3Var);
        aw3 aw3Var2 = this.I;
        arrayList.add(aw3Var2);
        aw3 aw3Var3 = this.J;
        arrayList.add(aw3Var3);
        aw3 aw3Var4 = this.K;
        if (!aw3Var4.a(aw3Var) && !aw3Var4.a(aw3Var2) && !aw3Var4.a(aw3Var3)) {
            arrayList.add(aw3Var4);
        }
        Collections.sort(arrayList, new a43((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && aw3Var4.a(aw3Var))) {
            this.d = arrayList.indexOf(aw3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && aw3Var4.a(aw3Var2))) {
                this.d = arrayList.indexOf(aw3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && aw3Var4.a(aw3Var3))) {
                    this.d = arrayList.indexOf(aw3Var3);
                } else {
                    this.d = arrayList.indexOf(aw3Var4);
                }
            }
        }
        bn9 bn9Var = this.b;
        if (bn9Var != null) {
            co9 N = bn9Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof o4b) {
                    y0((o4b) view);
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

    public final void v0(c3c c3cVar, c3c[] c3cVarArr, int i, my6[] my6VarArr, f3c[] f3cVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            c3cVar.setChecked(!c3cVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= c3cVarArr.length) {
                    z = false;
                    break;
                } else if (c3cVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || my6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            my6VarArr[0].a(arrayList, z);
            if (my6VarArr[0].getSize() > 2097152) {
                f3cVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new bk2(animatorSetArr, (byte) 6));
            animatorSetArr[0].setDuration(150L);
            animatorSetArr[0].start();
        }
    }

    public final void w0(c3c[] c3cVarArr, int i, my6[] my6VarArr, int i2, f3c[] f3cVarArr, int i3, String str, String str2, sud sudVar, View view) {
        int i4 = this.e;
        aw3 aw3Var = this.K;
        if (i4 != 3) {
            if (i4 == 0) {
                aw3Var.c(this.H);
            } else if (i4 == 1) {
                aw3Var.c(this.I);
            } else if (i4 == 2) {
                aw3Var.c(this.J);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (c3cVarArr[i5].b.h) {
                int[] iArr = aw3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = aw3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        my6 my6Var = my6VarArr[0];
        if (my6Var != null) {
            my6Var.getSize();
            aw3Var.b[i2] = (int) my6VarArr[0].getSize();
        }
        f3c f3cVar = f3cVarArr[0];
        if (f3cVar != null) {
            int i6 = this.videosRow;
            Switch r9 = f3cVar.e;
            if (i3 == i6) {
                aw3Var.c = r9.h;
            } else {
                aw3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = ep7.s1(this.currentAccount).d4.edit();
        edit.putString(str, aw3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            bw3.q(i7).T = this.e;
        } else if (i8 == 1) {
            bw3.q(i7).U = this.e;
        } else {
            bw3.q(i7).V = this.e;
        }
        edit.commit();
        ((jz0) sudVar.b).z0.run();
        co9 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        bw3.q(this.currentAccount).g();
        this.M = true;
        u0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v20 */
    public final void x0(float f, int i, final View view) {
        aw3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        final f3c[] f3cVarArr;
        ?? r12;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        aw3 aw3Var = this.J;
        aw3 aw3Var2 = this.I;
        aw3 aw3Var3 = this.H;
        int i4 = this.f;
        aw3 aw3Var4 = this.K;
        f6c f6cVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    aw3Var4.c(aw3Var3);
                } else if (i5 == 1) {
                    aw3Var4.c(aw3Var2);
                } else if (i5 == 2) {
                    aw3Var4.c(aw3Var);
                }
            }
            f3c f3cVar = (f3c) view;
            boolean z3 = f3cVar.e.h;
            if (z3 || !aw3Var4.g) {
                aw3Var4.g = !aw3Var4.g;
            } else {
                System.arraycopy(this.L.a, 0, aw3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(aw3Var4.g ? j6c.Z5 : j6c.Y5));
            boolean z4 = !z3;
            f3cVar.b(j6c.v0(null, aw3Var4.g ? j6c.Z5 : j6c.Y5, false), z4);
            A0();
            boolean z5 = aw3Var4.g;
            w92 w92Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                w92Var.p(i6, 9);
            } else {
                w92Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = ep7.s1(this.currentAccount).d4.edit();
            edit.putString(this.N, aw3Var4.toString());
            this.e = 3;
            edit.putInt(this.O, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                bw3.q(i7).T = this.e;
            } else if (i4 == 1) {
                bw3.q(i7).U = this.e;
            } else {
                bw3.q(i7).V = this.e;
            }
            edit.commit();
            f3cVar.setChecked(z4);
            bw3.q(this.currentAccount).g();
            this.M = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = bw3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = bw3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = bw3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = bw3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            g38 g38Var = (g38) view;
            boolean z6 = g38Var.e.h;
            if (i2 == this.storiesRow || ((on6.a0 && f <= cm.M(76.0f)) || (!on6.a0 && f >= view.getMeasuredWidth() - cm.M(76.0f)))) {
                aw3 aw3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        aw3Var4.c(aw3Var3);
                    } else if (i11 == 1) {
                        aw3Var4.c(aw3Var2);
                    } else if (i11 == 2) {
                        aw3Var4.c(aw3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= aw3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((aw3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = aw3Var4.a;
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
                    aw3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = ep7.s1(this.currentAccount).d4.edit();
                edit2.putString(str3, aw3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    bw3.q(i14).T = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        bw3.q(i14).U = this.e;
                    } else {
                        bw3.q(i14).V = this.e;
                    }
                }
                edit2.commit();
                g38Var.setChecked(z6 ^ z2);
                bn9 bn9Var = this.b;
                View I = bn9Var.I(view);
                co9 W = I == null ? null : bn9Var.W(I);
                if (W != null) {
                    this.a.t(W, i2);
                }
                bw3.q(this.currentAccount).g();
                this.M = true;
                u0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            final sud sudVar = new sud(getParentActivity(), (f6c) null);
            Object obj = sudVar.b;
            jz0 jz0Var = (jz0) obj;
            jz0Var.w0 = false;
            jz0Var.x0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((jz0) obj).Q = linearLayout;
            qq5 qq5Var = new qq5(getParentActivity(), j6c.h5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                qq5Var.setText(on6.M0(2131753801, null));
            } else if (i2 == this.videosRow) {
                qq5Var.setText(on6.M0(2131753790, null));
            } else {
                qq5Var.setText(on6.M0(2131753822, null));
            }
            linearLayout.addView(qq5Var, zdf.c(-2.0f, -1));
            my6[] my6VarArr = new my6[1];
            f3c[] f3cVarArr2 = new f3c[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            c3c[] c3cVarArr = new c3c[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                c3c c3cVar = new c3c(parentActivity);
                boolean z7 = on6.a0;
                TextView textView = new TextView(parentActivity);
                c3cVar.a = textView;
                my6[] my6VarArr2 = my6VarArr;
                m7c.X(textView, j6c.d5, f6cVar);
                wz8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((on6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                c3cVar.addView(textView, zdf.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                c3cVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                c3cVar.addView(checkBoxSquare, zdf.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                c3cVarArr[i16] = c3cVar;
                if (i16 == 0) {
                    c3cVar.a(on6.M0(2131753762, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    c3cVar.a(on6.M0(2131753760, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    c3cVar.a(on6.M0(2131753761, null), (o.a[2] & i8) != 0, true);
                } else {
                    c3cVar.a(on6.M0(2131753763, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                c3cVarArr[i16].setBackgroundDrawable(j6c.K0(false));
                c3c c3cVar2 = c3cVarArr[i16];
                aw3 aw3Var6 = o;
                int i17 = i2;
                c3c[] c3cVarArr2 = c3cVarArr;
                ma3 ma3Var = new ma3(this, c3cVar, c3cVarArr2, i17, my6VarArr2, f3cVarArr2, animatorSetArr);
                i2 = i17;
                c3cVar2.setOnClickListener(ma3Var);
                linearLayout.addView(c3cVarArr2[i16], zdf.c(50.0f, -1));
                i16++;
                o = aw3Var6;
                c3cVarArr = c3cVarArr2;
                my6VarArr = my6VarArr2;
                i15 = 4;
                f6cVar = null;
            }
            aw3 aw3Var7 = o;
            final my6[] my6VarArr3 = my6VarArr;
            final c3c[] c3cVarArr3 = c3cVarArr;
            if (i2 != this.photosRow) {
                r3c r3cVar = new r3c(getParentActivity());
                oa3 oa3Var = new oa3(this, getParentActivity(), i2, r3cVar, f3cVarArr2, animatorSetArr);
                f3c[] f3cVarArr3 = f3cVarArr2;
                my6VarArr3[0] = oa3Var;
                oa3Var.setSize(aw3Var7.b[x]);
                linearLayout.addView(my6VarArr3[0], zdf.o(-1, 50));
                View f3cVar2 = new f3c(21, null, getParentActivity(), true);
                f3cVarArr3[0] = f3cVar2;
                linearLayout.addView(f3cVar2, zdf.o(-1, 48));
                f3cVarArr3[0].setOnClickListener(new o91(f3cVarArr3, (byte) 26));
                m7c.h(j6c.U6, null, r3cVar);
                linearLayout.addView(r3cVar, zdf.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    my6VarArr3[0].setText(on6.M0(2131753817, null));
                    f3cVarArr3[0].f(on6.M0(2131753797, null), aw3Var7.c, false);
                    r3cVar.setText(on6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, cm.j0(aw3Var7.b[x], false, false)));
                    aw3Var7 = aw3Var7;
                    f3cVarArr = f3cVarArr3;
                } else {
                    my6VarArr3[0].setText(on6.M0(2131753818, null));
                    f3cVarArr3[0].f(on6.M0(2131753799, null), aw3Var7.d, false);
                    r3cVar.setText(on6.M0(2131753798, null));
                    f3cVarArr = f3cVarArr3;
                }
            } else {
                my6VarArr3[0] = null;
                f3cVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                m7c.h(j6c.X6, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                f3cVarArr = f3cVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r12 = 0;
                        arrayList = null;
                        my6VarArr3[0].a(null, false);
                        f3cVarArr[0].e(null, false);
                        break;
                    }
                    if (c3cVarArr3[i18].b.h) {
                        arrayList = null;
                        r12 = 0;
                        break;
                    }
                    i18++;
                }
                if (aw3Var7.b[x] <= 2097152) {
                    f3cVarArr[r12].e(arrayList, r12);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
            linearLayout.addView(frameLayout, zdf.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = j6c.h5;
            m7c.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(cm.o());
            textView2.setText(on6.M0(2131752564, null).toUpperCase());
            textView2.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
            frameLayout.addView(textView2, zdf.e(-2, 36, 51));
            textView2.setOnClickListener(new o91(sudVar, (byte) 27));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            m7c.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(cm.o());
            textView3.setText(on6.M0(2131745550, null).toUpperCase());
            textView3.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
            frameLayout.addView(textView3, zdf.e(-2, 36, 53));
            final int i20 = i2;
            final int i21 = i8;
            final String str5 = str;
            final String str6 = str2;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: na3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.w0(c3cVarArr3, i21, my6VarArr3, x, f3cVarArr, i20, str5, str6, sudVar, view);
                }
            });
            showDialog((jz0) obj);
        }
    }

    public final void y0(o4b o4bVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            aw3 aw3Var = (aw3) arrayList.get(i);
            if (aw3Var == this.H) {
                strArr[i] = on6.M0(2131753819, null);
            } else if (aw3Var == this.I) {
                strArr[i] = on6.M0(2131753815, null);
            } else if (aw3Var == this.J) {
                strArr[i] = on6.M0(2131753820, null);
            } else {
                strArr[i] = on6.M0(2131753826, null);
            }
        }
        o4bVar.b(this.d, null, strArr);
    }
}
