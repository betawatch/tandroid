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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final fx3 H;
    public final fx3 I;
    public final fx3 J;
    public final fx3 K;
    public final fx3 L;
    public boolean M;
    public final String N;
    public final String O;
    public ra2 a;
    private int autoDownloadRow;
    public un9 b;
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
        fx3 fx3Var = gx3.q(this.currentAccount).N;
        this.H = fx3Var;
        fx3 fx3Var2 = gx3.q(this.currentAccount).O;
        this.I = fx3Var2;
        fx3 fx3Var3 = gx3.q(this.currentAccount).P;
        this.J = fx3Var3;
        if (i == 0) {
            this.e = gx3.q(this.currentAccount).T;
            this.K = gx3.q(this.currentAccount).Q;
            this.L = fx3Var2;
            this.N = "mobilePreset";
            this.O = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = gx3.q(i2).U;
            this.K = gx3.q(this.currentAccount).R;
            this.L = fx3Var3;
            this.N = "wifiPreset";
            this.O = "currentWifiPreset";
            return;
        }
        this.e = gx3.q(i2).V;
        this.K = gx3.q(this.currentAccount).S;
        this.L = fx3Var;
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
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.H6));
        hashSet.add(Integer.valueOf(d7c.G6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.a6));
        hashSet.add(Integer.valueOf(d7c.Y5));
        hashSet.add(Integer.valueOf(d7c.Z5));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(uo6.M0(2131753778, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(uo6.M0(2131753773, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(uo6.M0(2131753776, null));
        }
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 9));
        this.a = new ra2(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((rh3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new bi6(1, false));
        frameLayout.addView(this.b, eff.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new uq2(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.b, 16, new Class[]{tr5.class, g48.class, m5b.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.I6));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.J6));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.K6));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.L6));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.M6));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.N6));
        arrayList.add(new h8c(this.b, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.G6));
        arrayList.add(new h8c(this.b, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.H6));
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
            gx3.q(this.currentAccount).w(this.f);
            this.M = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ra2 ra2Var = this.a;
        if (ra2Var != null) {
            ra2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        fx3 fx3Var = this.H;
        arrayList.add(fx3Var);
        fx3 fx3Var2 = this.I;
        arrayList.add(fx3Var2);
        fx3 fx3Var3 = this.J;
        arrayList.add(fx3Var3);
        fx3 fx3Var4 = this.K;
        if (!fx3Var4.a(fx3Var) && !fx3Var4.a(fx3Var2) && !fx3Var4.a(fx3Var3)) {
            arrayList.add(fx3Var4);
        }
        Collections.sort(arrayList, new b53((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && fx3Var4.a(fx3Var))) {
            this.d = arrayList.indexOf(fx3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && fx3Var4.a(fx3Var2))) {
                this.d = arrayList.indexOf(fx3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && fx3Var4.a(fx3Var3))) {
                    this.d = arrayList.indexOf(fx3Var3);
                } else {
                    this.d = arrayList.indexOf(fx3Var4);
                }
            }
        }
        un9 un9Var = this.b;
        if (un9Var != null) {
            vo9 N = un9Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof m5b) {
                    z0((m5b) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void w0(x3c x3cVar, x3c[] x3cVarArr, int i, iz6[] iz6VarArr, a4c[] a4cVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            x3cVar.setChecked(!x3cVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= x3cVarArr.length) {
                    z = false;
                    break;
                } else if (x3cVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || iz6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            iz6VarArr[0].a(arrayList, z);
            if (iz6VarArr[0].getSize() > 2097152) {
                a4cVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new xi2((Object) animatorSetArr, (byte) 8));
            animatorSetArr[0].setDuration(150L);
            animatorSetArr[0].start();
        }
    }

    public final void x0(x3c[] x3cVarArr, int i, iz6[] iz6VarArr, int i2, a4c[] a4cVarArr, int i3, String str, String str2, wvd wvdVar, View view) {
        int i4 = this.e;
        fx3 fx3Var = this.K;
        if (i4 != 3) {
            if (i4 == 0) {
                fx3Var.c(this.H);
            } else if (i4 == 1) {
                fx3Var.c(this.I);
            } else if (i4 == 2) {
                fx3Var.c(this.J);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (x3cVarArr[i5].b.h) {
                int[] iArr = fx3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = fx3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        iz6 iz6Var = iz6VarArr[0];
        if (iz6Var != null) {
            iz6Var.getSize();
            fx3Var.b[i2] = (int) iz6VarArr[0].getSize();
        }
        a4c a4cVar = a4cVarArr[0];
        if (a4cVar != null) {
            int i6 = this.videosRow;
            Switch r9 = a4cVar.e;
            if (i3 == i6) {
                fx3Var.c = r9.h;
            } else {
                fx3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = cq7.w1(this.currentAccount).d4.edit();
        edit.putString(str, fx3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            gx3.q(i7).T = this.e;
        } else if (i8 == 1) {
            gx3.q(i7).U = this.e;
        } else {
            gx3.q(i7).V = this.e;
        }
        edit.commit();
        ((h01) wvdVar.b).z0.run();
        vo9 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        gx3.q(this.currentAccount).g();
        this.M = true;
        v0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v20 */
    public final void y0(float f, int i, final View view) {
        fx3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        final a4c[] a4cVarArr;
        ?? r12;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        fx3 fx3Var = this.J;
        fx3 fx3Var2 = this.I;
        fx3 fx3Var3 = this.H;
        int i4 = this.f;
        fx3 fx3Var4 = this.K;
        z6c z6cVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    fx3Var4.c(fx3Var3);
                } else if (i5 == 1) {
                    fx3Var4.c(fx3Var2);
                } else if (i5 == 2) {
                    fx3Var4.c(fx3Var);
                }
            }
            a4c a4cVar = (a4c) view;
            boolean z3 = a4cVar.e.h;
            if (z3 || !fx3Var4.g) {
                fx3Var4.g = !fx3Var4.g;
            } else {
                System.arraycopy(this.L.a, 0, fx3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(fx3Var4.g ? d7c.Z5 : d7c.Y5));
            boolean z4 = !z3;
            a4cVar.b(d7c.v0(null, fx3Var4.g ? d7c.Z5 : d7c.Y5, false), z4);
            A0();
            boolean z5 = fx3Var4.g;
            ra2 ra2Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                ra2Var.p(i6, 9);
            } else {
                ra2Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = cq7.w1(this.currentAccount).d4.edit();
            edit.putString(this.N, fx3Var4.toString());
            this.e = 3;
            edit.putInt(this.O, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                gx3.q(i7).T = this.e;
            } else if (i4 == 1) {
                gx3.q(i7).U = this.e;
            } else {
                gx3.q(i7).V = this.e;
            }
            edit.commit();
            a4cVar.setChecked(z4);
            gx3.q(this.currentAccount).g();
            this.M = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = gx3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = gx3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = gx3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = gx3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            g48 g48Var = (g48) view;
            boolean z6 = g48Var.e.h;
            if (i2 == this.storiesRow || ((uo6.a0 && f <= cn.M(76.0f)) || (!uo6.a0 && f >= view.getMeasuredWidth() - cn.M(76.0f)))) {
                fx3 fx3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        fx3Var4.c(fx3Var3);
                    } else if (i11 == 1) {
                        fx3Var4.c(fx3Var2);
                    } else if (i11 == 2) {
                        fx3Var4.c(fx3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= fx3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((fx3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = fx3Var4.a;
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
                    fx3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = cq7.w1(this.currentAccount).d4.edit();
                edit2.putString(str3, fx3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    gx3.q(i14).T = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        gx3.q(i14).U = this.e;
                    } else {
                        gx3.q(i14).V = this.e;
                    }
                }
                edit2.commit();
                g48Var.setChecked(z6 ^ z2);
                un9 un9Var = this.b;
                View I = un9Var.I(view);
                vo9 W = I == null ? null : un9Var.W(I);
                if (W != null) {
                    this.a.t(W, i2);
                }
                gx3.q(this.currentAccount).g();
                this.M = true;
                v0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            final wvd wvdVar = new wvd(getParentActivity(), (z6c) null);
            Object obj = wvdVar.b;
            h01 h01Var = (h01) obj;
            h01Var.w0 = false;
            h01Var.x0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((h01) obj).Q = linearLayout;
            tr5 tr5Var = new tr5(getParentActivity(), d7c.h5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                tr5Var.setText(uo6.M0(2131753769, null));
            } else if (i2 == this.videosRow) {
                tr5Var.setText(uo6.M0(2131753758, null));
            } else {
                tr5Var.setText(uo6.M0(2131753790, null));
            }
            linearLayout.addView(tr5Var, eff.c(-2.0f, -1));
            iz6[] iz6VarArr = new iz6[1];
            a4c[] a4cVarArr2 = new a4c[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            x3c[] x3cVarArr = new x3c[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                x3c x3cVar = new x3c(parentActivity);
                boolean z7 = uo6.a0;
                TextView textView = new TextView(parentActivity);
                x3cVar.a = textView;
                iz6[] iz6VarArr2 = iz6VarArr;
                f8c.X(textView, d7c.d5, z6cVar);
                k09.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((uo6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                x3cVar.addView(textView, eff.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                x3cVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                x3cVar.addView(checkBoxSquare, eff.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                x3cVarArr[i16] = x3cVar;
                if (i16 == 0) {
                    x3cVar.a(uo6.M0(2131753730, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    x3cVar.a(uo6.M0(2131753728, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    x3cVar.a(uo6.M0(2131753729, null), (o.a[2] & i8) != 0, true);
                } else {
                    x3cVar.a(uo6.M0(2131753731, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                x3cVarArr[i16].setBackgroundDrawable(d7c.L0(false));
                x3c x3cVar2 = x3cVarArr[i16];
                fx3 fx3Var6 = o;
                int i17 = i2;
                x3c[] x3cVarArr2 = x3cVarArr;
                ob3 ob3Var = new ob3(this, x3cVar, x3cVarArr2, i17, iz6VarArr2, a4cVarArr2, animatorSetArr);
                i2 = i17;
                x3cVar2.setOnClickListener(ob3Var);
                linearLayout.addView(x3cVarArr2[i16], eff.c(50.0f, -1));
                i16++;
                o = fx3Var6;
                x3cVarArr = x3cVarArr2;
                iz6VarArr = iz6VarArr2;
                i15 = 4;
                z6cVar = null;
            }
            fx3 fx3Var7 = o;
            final iz6[] iz6VarArr3 = iz6VarArr;
            final x3c[] x3cVarArr3 = x3cVarArr;
            if (i2 != this.photosRow) {
                m4c m4cVar = new m4c(getParentActivity());
                qb3 qb3Var = new qb3(this, getParentActivity(), i2, m4cVar, a4cVarArr2, animatorSetArr);
                a4c[] a4cVarArr3 = a4cVarArr2;
                iz6VarArr3[0] = qb3Var;
                qb3Var.setSize(fx3Var7.b[x]);
                linearLayout.addView(iz6VarArr3[0], eff.o(-1, 50));
                View a4cVar2 = new a4c(21, null, getParentActivity(), true);
                a4cVarArr3[0] = a4cVar2;
                linearLayout.addView(a4cVar2, eff.o(-1, 48));
                a4cVarArr3[0].setOnClickListener(new x91(a4cVarArr3, (byte) 27));
                f8c.h(d7c.U6, null, m4cVar);
                linearLayout.addView(m4cVar, eff.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    iz6VarArr3[0].setText(uo6.M0(2131753785, null));
                    a4cVarArr3[0].f(uo6.M0(2131753765, null), fx3Var7.c, false);
                    m4cVar.setText(uo6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, cn.j0(fx3Var7.b[x], false, false)));
                    fx3Var7 = fx3Var7;
                    a4cVarArr = a4cVarArr3;
                } else {
                    iz6VarArr3[0].setText(uo6.M0(2131753786, null));
                    a4cVarArr3[0].f(uo6.M0(2131753767, null), fx3Var7.d, false);
                    m4cVar.setText(uo6.M0(2131753766, null));
                    a4cVarArr = a4cVarArr3;
                }
            } else {
                iz6VarArr3[0] = null;
                a4cVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                f8c.h(d7c.X6, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                a4cVarArr = a4cVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r12 = 0;
                        arrayList = null;
                        iz6VarArr3[0].a(null, false);
                        a4cVarArr[0].e(null, false);
                        break;
                    }
                    if (x3cVarArr3[i18].b.h) {
                        arrayList = null;
                        r12 = 0;
                        break;
                    }
                    i18++;
                }
                if (fx3Var7.b[x] <= 2097152) {
                    a4cVarArr[r12].e(arrayList, r12);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
            linearLayout.addView(frameLayout, eff.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = d7c.h5;
            f8c.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(cn.o());
            textView2.setText(uo6.M0(2131752532, null).toUpperCase());
            textView2.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
            frameLayout.addView(textView2, eff.e(-2, 36, 51));
            textView2.setOnClickListener(new x91(wvdVar, (byte) 28));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            f8c.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(cn.o());
            textView3.setText(uo6.M0(2131745508, null).toUpperCase());
            textView3.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
            frameLayout.addView(textView3, eff.e(-2, 36, 53));
            final int i20 = i2;
            final int i21 = i8;
            final String str5 = str;
            final String str6 = str2;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: pb3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.x0(x3cVarArr3, i21, iz6VarArr3, x, a4cVarArr, i20, str5, str6, wvdVar, view);
                }
            });
            showDialog((h01) obj);
        }
    }

    public final void z0(m5b m5bVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            fx3 fx3Var = (fx3) arrayList.get(i);
            if (fx3Var == this.H) {
                strArr[i] = uo6.M0(2131753787, null);
            } else if (fx3Var == this.I) {
                strArr[i] = uo6.M0(2131753783, null);
            } else if (fx3Var == this.J) {
                strArr[i] = uo6.M0(2131753788, null);
            } else {
                strArr[i] = uo6.M0(2131753794, null);
            }
        }
        m5bVar.b(this.d, null, strArr);
    }
}
