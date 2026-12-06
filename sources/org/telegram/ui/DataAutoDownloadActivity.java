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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final rs3 E;
    public final rs3 F;
    public final rs3 G;
    public final rs3 H;
    public final rs3 I;
    public boolean J;
    public final String K;
    public final String L;
    public v30 a;
    private int autoDownloadRow;
    public ce9 b;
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
        rs3 rs3Var = ss3.q(this.currentAccount).K;
        this.E = rs3Var;
        rs3 rs3Var2 = ss3.q(this.currentAccount).L;
        this.F = rs3Var2;
        rs3 rs3Var3 = ss3.q(this.currentAccount).M;
        this.G = rs3Var3;
        if (i == 0) {
            this.e = ss3.q(this.currentAccount).Q;
            this.H = ss3.q(this.currentAccount).N;
            this.I = rs3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = ss3.q(i2).R;
            this.H = ss3.q(this.currentAccount).O;
            this.I = rs3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = ss3.q(i2).S;
        this.H = ss3.q(this.currentAccount).P;
        this.I = rs3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.N6));
        hashSet.add(Integer.valueOf(svb.M6));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.g6));
        hashSet.add(Integer.valueOf(svb.e6));
        hashSet.add(Integer.valueOf(svb.f6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        byte b = 2;
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(fg6.M0(2131753809, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(fg6.M0(2131753804, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(fg6.M0(2131753807, null));
        }
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 8));
        this.a = new v30(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((ee3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new l96(1, false));
        frameLayout.addView(this.b, n0f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new yv2(this, (byte) 12));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.b, 16, new Class[]{vj5.class, jv7.class, nua.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.O6));
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.P6));
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.Q6));
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.R6));
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.S6));
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.T6));
        arrayList.add(new swb(this.b, 0, new Class[]{jv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.M6));
        arrayList.add(new swb(this.b, 0, new Class[]{jv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.N6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        rs3 rs3Var = this.E;
        arrayList.add(rs3Var);
        rs3 rs3Var2 = this.F;
        arrayList.add(rs3Var2);
        rs3 rs3Var3 = this.G;
        arrayList.add(rs3Var3);
        rs3 rs3Var4 = this.H;
        if (!rs3Var4.a(rs3Var) && !rs3Var4.a(rs3Var2) && !rs3Var4.a(rs3Var3)) {
            arrayList.add(rs3Var4);
        }
        Collections.sort(arrayList, new g23((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && rs3Var4.a(rs3Var))) {
            this.d = arrayList.indexOf(rs3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && rs3Var4.a(rs3Var2))) {
                this.d = arrayList.indexOf(rs3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && rs3Var4.a(rs3Var3))) {
                    this.d = arrayList.indexOf(rs3Var3);
                } else {
                    this.d = arrayList.indexOf(rs3Var4);
                }
            }
        }
        ce9 ce9Var = this.b;
        if (ce9Var != null) {
            ef9 L = ce9Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof nua) {
                    r0((nua) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void o0(lsb lsbVar, lsb[] lsbVarArr, int i, mq6[] mq6VarArr, osb[] osbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            lsbVar.setChecked(!lsbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= lsbVarArr.length) {
                    z = false;
                    break;
                } else if (lsbVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || mq6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            mq6VarArr[0].a(arrayList, z);
            if (mq6VarArr[0].getSize() > 2097152) {
                osbVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new ji2(animatorSetArr, (byte) 5));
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
            ss3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        v30 v30Var = this.a;
        if (v30Var != null) {
            v30Var.f();
        }
    }

    public final void p0(lsb[] lsbVarArr, int i, mq6[] mq6VarArr, int i2, osb[] osbVarArr, int i3, String str, String str2, in6 in6Var, View view) {
        int i4 = this.e;
        rs3 rs3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                rs3Var.c(this.E);
            } else if (i4 == 1) {
                rs3Var.c(this.F);
            } else if (i4 == 2) {
                rs3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (lsbVarArr[i5].b.h) {
                int[] iArr = rs3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = rs3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        mq6 mq6Var = mq6VarArr[0];
        if (mq6Var != null) {
            mq6Var.getSize();
            rs3Var.b[i2] = (int) mq6VarArr[0].getSize();
        }
        osb osbVar = osbVarArr[0];
        if (osbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = osbVar.e;
            if (i3 == i6) {
                rs3Var.c = r9.h;
            } else {
                rs3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = qh7.s1(this.currentAccount).a4.edit();
        edit.putString(str, rs3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            ss3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            ss3.q(i7).R = this.e;
        } else {
            ss3.q(i7).S = this.e;
        }
        edit.commit();
        ((qy0) in6Var.a).w0.run();
        ef9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        ss3.q(this.currentAccount).g();
        this.J = true;
        n0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v17 */
    public final void q0(float f, int i, final View view) {
        rs3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        in6 in6Var;
        final osb[] osbVarArr;
        ?? r15;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        rs3 rs3Var = this.G;
        rs3 rs3Var2 = this.F;
        rs3 rs3Var3 = this.E;
        int i4 = this.f;
        rs3 rs3Var4 = this.H;
        nvb nvbVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    rs3Var4.c(rs3Var3);
                } else if (i5 == 1) {
                    rs3Var4.c(rs3Var2);
                } else if (i5 == 2) {
                    rs3Var4.c(rs3Var);
                }
            }
            osb osbVar = (osb) view;
            boolean z3 = osbVar.e.h;
            if (z3 || !rs3Var4.g) {
                rs3Var4.g = !rs3Var4.g;
            } else {
                System.arraycopy(this.I.a, 0, rs3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(rs3Var4.g ? svb.f6 : svb.e6));
            boolean z4 = !z3;
            osbVar.b(svb.x0(null, rs3Var4.g ? svb.f6 : svb.e6, false), z4);
            s0();
            boolean z5 = rs3Var4.g;
            v30 v30Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                v30Var.p(i6, 9);
            } else {
                v30Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = qh7.s1(this.currentAccount).a4.edit();
            edit.putString(this.K, rs3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                ss3.q(i7).Q = this.e;
            } else if (i4 == 1) {
                ss3.q(i7).R = this.e;
            } else {
                ss3.q(i7).S = this.e;
            }
            edit.commit();
            osbVar.setChecked(z4);
            ss3.q(this.currentAccount).g();
            this.J = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = ss3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = ss3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = ss3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = ss3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            jv7 jv7Var = (jv7) view;
            boolean z6 = jv7Var.e.h;
            if (i2 == this.storiesRow || ((fg6.a0 && f <= ul.M(76.0f)) || (!fg6.a0 && f >= view.getMeasuredWidth() - ul.M(76.0f)))) {
                rs3 rs3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        rs3Var4.c(rs3Var3);
                    } else if (i11 == 1) {
                        rs3Var4.c(rs3Var2);
                    } else if (i11 == 2) {
                        rs3Var4.c(rs3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= rs3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((rs3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = rs3Var4.a;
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
                    rs3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = qh7.s1(this.currentAccount).a4.edit();
                edit2.putString(str3, rs3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    ss3.q(i14).Q = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        ss3.q(i14).R = this.e;
                    } else {
                        ss3.q(i14).S = this.e;
                    }
                }
                edit2.commit();
                jv7Var.setChecked(z6 ^ z2);
                ce9 ce9Var = this.b;
                View G = ce9Var.G(view);
                ef9 U = G == null ? null : ce9Var.U(G);
                if (U != null) {
                    this.a.t(U, i2);
                }
                ss3.q(this.currentAccount).g();
                this.J = true;
                n0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            in6 in6Var2 = new in6(getParentActivity(), null);
            qy0 qy0Var = (qy0) in6Var2.a;
            qy0Var.t0 = false;
            qy0Var.u0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((qy0) in6Var2.a).N = linearLayout;
            vj5 vj5Var = new vj5(getParentActivity(), svb.n5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                vj5Var.setText(fg6.M0(2131753800, null));
            } else if (i2 == this.videosRow) {
                vj5Var.setText(fg6.M0(2131753789, null));
            } else {
                vj5Var.setText(fg6.M0(2131753821, null));
            }
            linearLayout.addView(vj5Var, n0f.c(-2.0f, -1));
            mq6[] mq6VarArr = new mq6[1];
            osb[] osbVarArr2 = new osb[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            lsb[] lsbVarArr = new lsb[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                lsb lsbVar = new lsb(parentActivity);
                boolean z7 = fg6.a0;
                TextView textView = new TextView(parentActivity);
                lsbVar.a = textView;
                qwb.X(textView, svb.j5, nvbVar);
                er8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((fg6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                lsbVar.addView(textView, n0f.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                lsbVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                lsbVar.addView(checkBoxSquare, n0f.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                lsbVarArr[i16] = lsbVar;
                if (i16 == 0) {
                    lsbVar.a(fg6.M0(2131753761, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    lsbVar.a(fg6.M0(2131753759, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    lsbVar.a(fg6.M0(2131753760, null), (o.a[2] & i8) != 0, true);
                } else {
                    lsbVar.a(fg6.M0(2131753762, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                lsbVarArr[i16].setBackgroundDrawable(svb.M0(false));
                lsb lsbVar2 = lsbVarArr[i16];
                rs3 rs3Var6 = o;
                mq6[] mq6VarArr2 = mq6VarArr;
                int i17 = i2;
                lsb[] lsbVarArr2 = lsbVarArr;
                p83 p83Var = new p83(this, lsbVar, lsbVarArr2, i17, mq6VarArr2, osbVarArr2, animatorSetArr);
                i2 = i17;
                lsbVar2.setOnClickListener(p83Var);
                linearLayout.addView(lsbVarArr2[i16], n0f.c(50.0f, -1));
                i16++;
                mq6VarArr = mq6VarArr2;
                lsbVarArr = lsbVarArr2;
                i15 = 4;
                nvbVar = null;
                animatorSetArr = animatorSetArr;
                o = rs3Var6;
            }
            rs3 rs3Var7 = o;
            final lsb[] lsbVarArr3 = lsbVarArr;
            AnimatorSet[] animatorSetArr2 = animatorSetArr;
            final mq6[] mq6VarArr3 = mq6VarArr;
            if (i2 != this.photosRow) {
                atb atbVar = new atb(getParentActivity());
                r83 r83Var = new r83(this, getParentActivity(), i2, atbVar, osbVarArr2, animatorSetArr2);
                osb[] osbVarArr3 = osbVarArr2;
                mq6VarArr3[0] = r83Var;
                r83Var.setSize(rs3Var7.b[x]);
                linearLayout.addView(mq6VarArr3[0], n0f.o(-1, 50));
                View osbVar2 = new osb(21, null, getParentActivity(), true);
                osbVarArr3[0] = osbVar2;
                linearLayout.addView(osbVar2, n0f.o(-1, 48));
                osbVarArr3[0].setOnClickListener(new x91(osbVarArr3, (byte) 25));
                qwb.h(svb.a7, null, atbVar);
                linearLayout.addView(atbVar, n0f.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    mq6VarArr3[0].setText(fg6.M0(2131753816, null));
                    osbVarArr3[0].f(fg6.M0(2131753796, null), rs3Var7.c, false);
                    in6Var = in6Var2;
                    atbVar.setText(fg6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, ul.j0(rs3Var7.b[x], false, false)));
                    osbVarArr = osbVarArr3;
                } else {
                    in6Var = in6Var2;
                    mq6VarArr3[0].setText(fg6.M0(2131753817, null));
                    osbVarArr3[0].f(fg6.M0(2131753798, null), rs3Var7.d, false);
                    atbVar.setText(fg6.M0(2131753797, null));
                    osbVarArr = osbVarArr3;
                }
            } else {
                in6Var = in6Var2;
                mq6VarArr3[0] = null;
                osbVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                qwb.h(svb.d7, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                osbVarArr = osbVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r15 = 0;
                        arrayList = null;
                        mq6VarArr3[0].a(null, false);
                        osbVarArr[0].e(null, false);
                        break;
                    }
                    if (lsbVarArr3[i18].b.h) {
                        arrayList = null;
                        r15 = 0;
                        break;
                    }
                    i18++;
                }
                if (rs3Var7.b[x] <= 2097152) {
                    osbVarArr[r15].e(arrayList, r15);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
            linearLayout.addView(frameLayout, n0f.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = svb.n5;
            qwb.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(ul.o());
            textView2.setText(fg6.M0(2131752563, null).toUpperCase());
            textView2.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
            frameLayout.addView(textView2, n0f.e(-2, 36, 51));
            final in6 in6Var3 = in6Var;
            textView2.setOnClickListener(new x91(in6Var3, (byte) 26));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            qwb.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(ul.o());
            textView3.setText(fg6.M0(2131745619, null).toUpperCase());
            textView3.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
            frameLayout.addView(textView3, n0f.e(-2, 36, 53));
            final String str5 = str;
            final String str6 = str2;
            final int i20 = i2;
            final int i21 = i8;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: q83
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.p0(lsbVarArr3, i21, mq6VarArr3, x, osbVarArr, i20, str5, str6, in6Var3, view);
                }
            });
            showDialog((qy0) in6Var3.a);
        }
    }

    public final void r0(nua nuaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            rs3 rs3Var = (rs3) arrayList.get(i);
            if (rs3Var == this.E) {
                strArr[i] = fg6.M0(2131753818, null);
            } else if (rs3Var == this.F) {
                strArr[i] = fg6.M0(2131753814, null);
            } else if (rs3Var == this.G) {
                strArr[i] = fg6.M0(2131753819, null);
            } else {
                strArr[i] = fg6.M0(2131753825, null);
            }
        }
        nuaVar.b(this.d, null, strArr);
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
