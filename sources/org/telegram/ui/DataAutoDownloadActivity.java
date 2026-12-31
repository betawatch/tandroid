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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final ks3 H;
    public final ks3 I;
    public final ks3 J;
    public final ks3 K;
    public final ks3 L;
    public boolean M;
    public final String N;
    public final String O;
    public st a;
    private int autoDownloadRow;
    public rb9 b;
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
        ks3 ks3Var = ls3.q(this.currentAccount).N;
        this.H = ks3Var;
        ks3 ks3Var2 = ls3.q(this.currentAccount).O;
        this.I = ks3Var2;
        ks3 ks3Var3 = ls3.q(this.currentAccount).P;
        this.J = ks3Var3;
        if (i == 0) {
            this.e = ls3.q(this.currentAccount).T;
            this.K = ls3.q(this.currentAccount).Q;
            this.L = ks3Var2;
            this.N = "mobilePreset";
            this.O = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = ls3.q(i2).U;
            this.K = ls3.q(this.currentAccount).R;
            this.L = ks3Var3;
            this.N = "wifiPreset";
            this.O = "currentWifiPreset";
            return;
        }
        this.e = ls3.q(i2).V;
        this.K = ls3.q(this.currentAccount).S;
        this.L = ks3Var;
        this.N = "roamingPreset";
        this.O = "currentRoamingPreset";
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.H6));
        hashSet.add(Integer.valueOf(ave.G6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.a6));
        hashSet.add(Integer.valueOf(ave.Y5));
        hashSet.add(Integer.valueOf(ave.Z5));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(rf6.M0(2131753778, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(rf6.M0(2131753773, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(rf6.M0(2131753776, null));
        }
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 9));
        this.a = new st((byte) 4, context, (Object) this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((ad3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new l86(1, false));
        frameLayout.addView(this.b, g2i.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new mm2(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 16, new Class[]{xi5.class, iu7.class, fqa.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.I6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.J6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.K6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.L6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.M6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.N6));
        arrayList.add(new dwe(this.b, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        arrayList.add(new dwe(this.b, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.H6));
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
        z0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.M) {
            ls3.q(this.currentAccount).w(this.f);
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

    public final void u0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ks3 ks3Var = this.H;
        arrayList.add(ks3Var);
        ks3 ks3Var2 = this.I;
        arrayList.add(ks3Var2);
        ks3 ks3Var3 = this.J;
        arrayList.add(ks3Var3);
        ks3 ks3Var4 = this.K;
        if (!ks3Var4.a(ks3Var) && !ks3Var4.a(ks3Var2) && !ks3Var4.a(ks3Var3)) {
            arrayList.add(ks3Var4);
        }
        Collections.sort(arrayList, new m03((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && ks3Var4.a(ks3Var))) {
            this.d = arrayList.indexOf(ks3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && ks3Var4.a(ks3Var2))) {
                this.d = arrayList.indexOf(ks3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && ks3Var4.a(ks3Var3))) {
                    this.d = arrayList.indexOf(ks3Var3);
                } else {
                    this.d = arrayList.indexOf(ks3Var4);
                }
            }
        }
        rb9 rb9Var = this.b;
        if (rb9Var != null) {
            rc9 N = rb9Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof fqa) {
                    y0((fqa) view);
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

    public final void v0(sre sreVar, sre[] sreVarArr, int i, dq6[] dq6VarArr, vre[] vreVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            sreVar.setChecked(!sreVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= sreVarArr.length) {
                    z = false;
                    break;
                } else if (sreVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || dq6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            dq6VarArr[0].a(arrayList, z);
            if (dq6VarArr[0].getSize() > 2097152) {
                vreVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new qf2((Object) animatorSetArr, (byte) 7));
            animatorSetArr[0].setDuration(150L);
            animatorSetArr[0].start();
        }
    }

    public final void w0(sre[] sreVarArr, int i, dq6[] dq6VarArr, int i2, vre[] vreVarArr, int i3, String str, String str2, jt2 jt2Var, View view) {
        int i4 = this.e;
        ks3 ks3Var = this.K;
        if (i4 != 3) {
            if (i4 == 0) {
                ks3Var.c(this.H);
            } else if (i4 == 1) {
                ks3Var.c(this.I);
            } else if (i4 == 2) {
                ks3Var.c(this.J);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (sreVarArr[i5].b.h) {
                int[] iArr = ks3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = ks3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        dq6 dq6Var = dq6VarArr[0];
        if (dq6Var != null) {
            dq6Var.getSize();
            ks3Var.b[i2] = (int) dq6VarArr[0].getSize();
        }
        vre vreVar = vreVarArr[0];
        if (vreVar != null) {
            int i6 = this.videosRow;
            Switch r9 = vreVar.e;
            if (i3 == i6) {
                ks3Var.c = r9.h;
            } else {
                ks3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = gg7.w1(this.currentAccount).d4.edit();
        edit.putString(str, ks3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            ls3.q(i7).T = this.e;
        } else if (i8 == 1) {
            ls3.q(i7).U = this.e;
        } else {
            ls3.q(i7).V = this.e;
        }
        edit.commit();
        ((sy0) jt2Var.b).z0.run();
        rc9 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        ls3.q(this.currentAccount).g();
        this.M = true;
        u0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v20 */
    public final void x0(float f, int i, final View view) {
        ks3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        final vre[] vreVarArr;
        ?? r12;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        ks3 ks3Var = this.J;
        ks3 ks3Var2 = this.I;
        ks3 ks3Var3 = this.H;
        int i4 = this.f;
        ks3 ks3Var4 = this.K;
        wue wueVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    ks3Var4.c(ks3Var3);
                } else if (i5 == 1) {
                    ks3Var4.c(ks3Var2);
                } else if (i5 == 2) {
                    ks3Var4.c(ks3Var);
                }
            }
            vre vreVar = (vre) view;
            boolean z3 = vreVar.e.h;
            if (z3 || !ks3Var4.g) {
                ks3Var4.g = !ks3Var4.g;
            } else {
                System.arraycopy(this.L.a, 0, ks3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(ks3Var4.g ? ave.Z5 : ave.Y5));
            boolean z4 = !z3;
            vreVar.b(ave.v0(null, ks3Var4.g ? ave.Z5 : ave.Y5, false), z4);
            z0();
            boolean z5 = ks3Var4.g;
            st stVar = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                stVar.p(i6, 9);
            } else {
                stVar.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = gg7.w1(this.currentAccount).d4.edit();
            edit.putString(this.N, ks3Var4.toString());
            this.e = 3;
            edit.putInt(this.O, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                ls3.q(i7).T = this.e;
            } else if (i4 == 1) {
                ls3.q(i7).U = this.e;
            } else {
                ls3.q(i7).V = this.e;
            }
            edit.commit();
            vreVar.setChecked(z4);
            ls3.q(this.currentAccount).g();
            this.M = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = ls3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = ls3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = ls3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = ls3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            iu7 iu7Var = (iu7) view;
            boolean z6 = iu7Var.e.h;
            if (i2 == this.storiesRow || ((rf6.a0 && f <= pm.M(76.0f)) || (!rf6.a0 && f >= view.getMeasuredWidth() - pm.M(76.0f)))) {
                ks3 ks3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        ks3Var4.c(ks3Var3);
                    } else if (i11 == 1) {
                        ks3Var4.c(ks3Var2);
                    } else if (i11 == 2) {
                        ks3Var4.c(ks3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= ks3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((ks3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = ks3Var4.a;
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
                    ks3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = gg7.w1(this.currentAccount).d4.edit();
                edit2.putString(str3, ks3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    ls3.q(i14).T = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        ls3.q(i14).U = this.e;
                    } else {
                        ls3.q(i14).V = this.e;
                    }
                }
                edit2.commit();
                iu7Var.setChecked(z6 ^ z2);
                rb9 rb9Var = this.b;
                View I = rb9Var.I(view);
                rc9 W = I == null ? null : rb9Var.W(I);
                if (W != null) {
                    this.a.t(W, i2);
                }
                ls3.q(this.currentAccount).g();
                this.M = true;
                u0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            final jt2 jt2Var = new jt2(getParentActivity(), (wue) null);
            Object obj = jt2Var.b;
            sy0 sy0Var = (sy0) obj;
            sy0Var.w0 = false;
            sy0Var.x0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((sy0) obj).Q = linearLayout;
            xi5 xi5Var = new xi5(getParentActivity(), ave.h5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                xi5Var.setText(rf6.M0(2131753769, null));
            } else if (i2 == this.videosRow) {
                xi5Var.setText(rf6.M0(2131753758, null));
            } else {
                xi5Var.setText(rf6.M0(2131753790, null));
            }
            linearLayout.addView(xi5Var, g2i.c(-2.0f, -1));
            dq6[] dq6VarArr = new dq6[1];
            vre[] vreVarArr2 = new vre[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            sre[] sreVarArr = new sre[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                sre sreVar = new sre(parentActivity);
                boolean z7 = rf6.a0;
                TextView textView = new TextView(parentActivity);
                sreVar.a = textView;
                dq6[] dq6VarArr2 = dq6VarArr;
                bwe.X(textView, ave.d5, wueVar);
                qp8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((rf6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                sreVar.addView(textView, g2i.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                sreVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                sreVar.addView(checkBoxSquare, g2i.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                sreVarArr[i16] = sreVar;
                if (i16 == 0) {
                    sreVar.a(rf6.M0(2131753730, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    sreVar.a(rf6.M0(2131753728, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    sreVar.a(rf6.M0(2131753729, null), (o.a[2] & i8) != 0, true);
                } else {
                    sreVar.a(rf6.M0(2131753731, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                sreVarArr[i16].setBackgroundDrawable(ave.L0(false));
                sre sreVar2 = sreVarArr[i16];
                ks3 ks3Var6 = o;
                int i17 = i2;
                sre[] sreVarArr2 = sreVarArr;
                x63 x63Var = new x63(this, sreVar, sreVarArr2, i17, dq6VarArr2, vreVarArr2, animatorSetArr);
                i2 = i17;
                sreVar2.setOnClickListener(x63Var);
                linearLayout.addView(sreVarArr2[i16], g2i.c(50.0f, -1));
                i16++;
                o = ks3Var6;
                sreVarArr = sreVarArr2;
                dq6VarArr = dq6VarArr2;
                i15 = 4;
                wueVar = null;
            }
            ks3 ks3Var7 = o;
            final dq6[] dq6VarArr3 = dq6VarArr;
            final sre[] sreVarArr3 = sreVarArr;
            if (i2 != this.photosRow) {
                hse hseVar = new hse(getParentActivity());
                z63 z63Var = new z63(this, getParentActivity(), i2, hseVar, vreVarArr2, animatorSetArr);
                vre[] vreVarArr3 = vreVarArr2;
                dq6VarArr3[0] = z63Var;
                z63Var.setSize(ks3Var7.b[x]);
                linearLayout.addView(dq6VarArr3[0], g2i.o(-1, 50));
                View vreVar2 = new vre(21, null, getParentActivity(), true);
                vreVarArr3[0] = vreVar2;
                linearLayout.addView(vreVar2, g2i.o(-1, 48));
                vreVarArr3[0].setOnClickListener(new d81(vreVarArr3, (byte) 27));
                bwe.h(ave.U6, null, hseVar);
                linearLayout.addView(hseVar, g2i.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    dq6VarArr3[0].setText(rf6.M0(2131753785, null));
                    vreVarArr3[0].f(rf6.M0(2131753765, null), ks3Var7.c, false);
                    hseVar.setText(rf6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, pm.j0(ks3Var7.b[x], false, false)));
                    ks3Var7 = ks3Var7;
                    vreVarArr = vreVarArr3;
                } else {
                    dq6VarArr3[0].setText(rf6.M0(2131753786, null));
                    vreVarArr3[0].f(rf6.M0(2131753767, null), ks3Var7.d, false);
                    hseVar.setText(rf6.M0(2131753766, null));
                    vreVarArr = vreVarArr3;
                }
            } else {
                dq6VarArr3[0] = null;
                vreVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                bwe.h(ave.X6, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                vreVarArr = vreVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r12 = 0;
                        arrayList = null;
                        dq6VarArr3[0].a(null, false);
                        vreVarArr[0].e(null, false);
                        break;
                    }
                    if (sreVarArr3[i18].b.h) {
                        arrayList = null;
                        r12 = 0;
                        break;
                    }
                    i18++;
                }
                if (ks3Var7.b[x] <= 2097152) {
                    vreVarArr[r12].e(arrayList, r12);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
            linearLayout.addView(frameLayout, g2i.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = ave.h5;
            bwe.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(pm.o());
            textView2.setText(rf6.M0(2131752532, null).toUpperCase());
            textView2.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
            frameLayout.addView(textView2, g2i.e(-2, 36, 51));
            textView2.setOnClickListener(new d81(jt2Var, (byte) 28));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            bwe.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(pm.o());
            textView3.setText(rf6.M0(2131745475, null).toUpperCase());
            textView3.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
            frameLayout.addView(textView3, g2i.e(-2, 36, 53));
            final int i20 = i2;
            final int i21 = i8;
            final String str5 = str;
            final String str6 = str2;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: y63
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.w0(sreVarArr3, i21, dq6VarArr3, x, vreVarArr, i20, str5, str6, jt2Var, view);
                }
            });
            showDialog((sy0) obj);
        }
    }

    public final void y0(fqa fqaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            ks3 ks3Var = (ks3) arrayList.get(i);
            if (ks3Var == this.H) {
                strArr[i] = rf6.M0(2131753787, null);
            } else if (ks3Var == this.I) {
                strArr[i] = rf6.M0(2131753783, null);
            } else if (ks3Var == this.J) {
                strArr[i] = rf6.M0(2131753788, null);
            } else {
                strArr[i] = rf6.M0(2131753794, null);
            }
        }
        fqaVar.b(this.d, null, strArr);
    }

    public final void z0() {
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
}
