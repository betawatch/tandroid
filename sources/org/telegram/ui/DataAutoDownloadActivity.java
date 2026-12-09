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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final vs3 E;
    public final vs3 F;
    public final vs3 G;
    public final vs3 H;
    public final vs3 I;
    public boolean J;
    public final String K;
    public final String L;
    public a40 a;
    private int autoDownloadRow;
    public hf9 b;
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
        vs3 vs3Var = ws3.q(this.currentAccount).K;
        this.E = vs3Var;
        vs3 vs3Var2 = ws3.q(this.currentAccount).L;
        this.F = vs3Var2;
        vs3 vs3Var3 = ws3.q(this.currentAccount).M;
        this.G = vs3Var3;
        if (i == 0) {
            this.e = ws3.q(this.currentAccount).Q;
            this.H = ws3.q(this.currentAccount).N;
            this.I = vs3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = ws3.q(i2).R;
            this.H = ws3.q(this.currentAccount).O;
            this.I = vs3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = ws3.q(i2).S;
        this.H = ws3.q(this.currentAccount).P;
        this.I = vs3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.N6));
        hashSet.add(Integer.valueOf(nwb.M6));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.g6));
        hashSet.add(Integer.valueOf(nwb.e6));
        hashSet.add(Integer.valueOf(nwb.f6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        byte b = 2;
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(kh6.M0(2131753809, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(kh6.M0(2131753804, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(kh6.M0(2131753807, null));
        }
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 8));
        this.a = new a40(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        hf9 hf9Var = new hf9(context, null);
        this.b = hf9Var;
        hf9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((je3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new ra6(1, false));
        frameLayout.addView(this.b, k1f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new nv2(this, (byte) 13));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.b, 16, new Class[]{zk5.class, ow7.class, kva.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.O6));
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.P6));
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.Q6));
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.R6));
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.S6));
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.T6));
        arrayList.add(new nxb(this.b, 0, new Class[]{ow7.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.M6));
        arrayList.add(new nxb(this.b, 0, new Class[]{ow7.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.N6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        vs3 vs3Var = this.E;
        arrayList.add(vs3Var);
        vs3 vs3Var2 = this.F;
        arrayList.add(vs3Var2);
        vs3 vs3Var3 = this.G;
        arrayList.add(vs3Var3);
        vs3 vs3Var4 = this.H;
        if (!vs3Var4.a(vs3Var) && !vs3Var4.a(vs3Var2) && !vs3Var4.a(vs3Var3)) {
            arrayList.add(vs3Var4);
        }
        Collections.sort(arrayList, new l23((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && vs3Var4.a(vs3Var))) {
            this.d = arrayList.indexOf(vs3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && vs3Var4.a(vs3Var2))) {
                this.d = arrayList.indexOf(vs3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && vs3Var4.a(vs3Var3))) {
                    this.d = arrayList.indexOf(vs3Var3);
                } else {
                    this.d = arrayList.indexOf(vs3Var4);
                }
            }
        }
        hf9 hf9Var = this.b;
        if (hf9Var != null) {
            ig9 L = hf9Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof kva) {
                    r0((kva) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void o0(htb htbVar, htb[] htbVarArr, int i, tr6[] tr6VarArr, ktb[] ktbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            htbVar.setChecked(!htbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= htbVarArr.length) {
                    z = false;
                    break;
                } else if (htbVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || tr6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            tr6VarArr[0].a(arrayList, z);
            if (tr6VarArr[0].getSize() > 2097152) {
                ktbVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new ni2(animatorSetArr, (byte) 5));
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
            ws3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        a40 a40Var = this.a;
        if (a40Var != null) {
            a40Var.f();
        }
    }

    public final void p0(htb[] htbVarArr, int i, tr6[] tr6VarArr, int i2, ktb[] ktbVarArr, int i3, String str, String str2, oo6 oo6Var, View view) {
        int i4 = this.e;
        vs3 vs3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                vs3Var.c(this.E);
            } else if (i4 == 1) {
                vs3Var.c(this.F);
            } else if (i4 == 2) {
                vs3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (htbVarArr[i5].b.h) {
                int[] iArr = vs3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = vs3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        tr6 tr6Var = tr6VarArr[0];
        if (tr6Var != null) {
            tr6Var.getSize();
            vs3Var.b[i2] = (int) tr6VarArr[0].getSize();
        }
        ktb ktbVar = ktbVarArr[0];
        if (ktbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = ktbVar.e;
            if (i3 == i6) {
                vs3Var.c = r9.h;
            } else {
                vs3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = xi7.s1(this.currentAccount).a4.edit();
        edit.putString(str, vs3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            ws3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            ws3.q(i7).R = this.e;
        } else {
            ws3.q(i7).S = this.e;
        }
        edit.commit();
        ((vy0) oo6Var.a).w0.run();
        ig9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        ws3.q(this.currentAccount).g();
        this.J = true;
        n0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v17 */
    public final void q0(float f, int i, final View view) {
        vs3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        oo6 oo6Var;
        final ktb[] ktbVarArr;
        ?? r15;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        vs3 vs3Var = this.G;
        vs3 vs3Var2 = this.F;
        vs3 vs3Var3 = this.E;
        int i4 = this.f;
        vs3 vs3Var4 = this.H;
        iwb iwbVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    vs3Var4.c(vs3Var3);
                } else if (i5 == 1) {
                    vs3Var4.c(vs3Var2);
                } else if (i5 == 2) {
                    vs3Var4.c(vs3Var);
                }
            }
            ktb ktbVar = (ktb) view;
            boolean z3 = ktbVar.e.h;
            if (z3 || !vs3Var4.g) {
                vs3Var4.g = !vs3Var4.g;
            } else {
                System.arraycopy(this.I.a, 0, vs3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(vs3Var4.g ? nwb.f6 : nwb.e6));
            boolean z4 = !z3;
            ktbVar.b(nwb.x0(null, vs3Var4.g ? nwb.f6 : nwb.e6, false), z4);
            s0();
            boolean z5 = vs3Var4.g;
            a40 a40Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                a40Var.p(i6, 9);
            } else {
                a40Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = xi7.s1(this.currentAccount).a4.edit();
            edit.putString(this.K, vs3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                ws3.q(i7).Q = this.e;
            } else if (i4 == 1) {
                ws3.q(i7).R = this.e;
            } else {
                ws3.q(i7).S = this.e;
            }
            edit.commit();
            ktbVar.setChecked(z4);
            ws3.q(this.currentAccount).g();
            this.J = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = ws3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = ws3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = ws3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = ws3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            ow7 ow7Var = (ow7) view;
            boolean z6 = ow7Var.e.h;
            if (i2 == this.storiesRow || ((kh6.a0 && f <= bm.M(76.0f)) || (!kh6.a0 && f >= view.getMeasuredWidth() - bm.M(76.0f)))) {
                vs3 vs3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        vs3Var4.c(vs3Var3);
                    } else if (i11 == 1) {
                        vs3Var4.c(vs3Var2);
                    } else if (i11 == 2) {
                        vs3Var4.c(vs3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= vs3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((vs3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = vs3Var4.a;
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
                    vs3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = xi7.s1(this.currentAccount).a4.edit();
                edit2.putString(str3, vs3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    ws3.q(i14).Q = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        ws3.q(i14).R = this.e;
                    } else {
                        ws3.q(i14).S = this.e;
                    }
                }
                edit2.commit();
                ow7Var.setChecked(z6 ^ z2);
                hf9 hf9Var = this.b;
                View G = hf9Var.G(view);
                ig9 U = G == null ? null : hf9Var.U(G);
                if (U != null) {
                    this.a.t(U, i2);
                }
                ws3.q(this.currentAccount).g();
                this.J = true;
                n0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            oo6 oo6Var2 = new oo6(getParentActivity(), null);
            vy0 vy0Var = (vy0) oo6Var2.a;
            vy0Var.t0 = false;
            vy0Var.u0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((vy0) oo6Var2.a).N = linearLayout;
            zk5 zk5Var = new zk5(getParentActivity(), nwb.n5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                zk5Var.setText(kh6.M0(2131753800, null));
            } else if (i2 == this.videosRow) {
                zk5Var.setText(kh6.M0(2131753789, null));
            } else {
                zk5Var.setText(kh6.M0(2131753821, null));
            }
            linearLayout.addView(zk5Var, k1f.c(-2.0f, -1));
            tr6[] tr6VarArr = new tr6[1];
            ktb[] ktbVarArr2 = new ktb[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            htb[] htbVarArr = new htb[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                htb htbVar = new htb(parentActivity);
                boolean z7 = kh6.a0;
                TextView textView = new TextView(parentActivity);
                htbVar.a = textView;
                lxb.X(textView, nwb.j5, iwbVar);
                js8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((kh6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                htbVar.addView(textView, k1f.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                htbVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                htbVar.addView(checkBoxSquare, k1f.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                htbVarArr[i16] = htbVar;
                if (i16 == 0) {
                    htbVar.a(kh6.M0(2131753761, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    htbVar.a(kh6.M0(2131753759, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    htbVar.a(kh6.M0(2131753760, null), (o.a[2] & i8) != 0, true);
                } else {
                    htbVar.a(kh6.M0(2131753762, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                htbVarArr[i16].setBackgroundDrawable(nwb.M0(false));
                htb htbVar2 = htbVarArr[i16];
                vs3 vs3Var6 = o;
                tr6[] tr6VarArr2 = tr6VarArr;
                int i17 = i2;
                htb[] htbVarArr2 = htbVarArr;
                u83 u83Var = new u83(this, htbVar, htbVarArr2, i17, tr6VarArr2, ktbVarArr2, animatorSetArr);
                i2 = i17;
                htbVar2.setOnClickListener(u83Var);
                linearLayout.addView(htbVarArr2[i16], k1f.c(50.0f, -1));
                i16++;
                tr6VarArr = tr6VarArr2;
                htbVarArr = htbVarArr2;
                i15 = 4;
                iwbVar = null;
                animatorSetArr = animatorSetArr;
                o = vs3Var6;
            }
            vs3 vs3Var7 = o;
            final htb[] htbVarArr3 = htbVarArr;
            AnimatorSet[] animatorSetArr2 = animatorSetArr;
            final tr6[] tr6VarArr3 = tr6VarArr;
            if (i2 != this.photosRow) {
                wtb wtbVar = new wtb(getParentActivity());
                w83 w83Var = new w83(this, getParentActivity(), i2, wtbVar, ktbVarArr2, animatorSetArr2);
                ktb[] ktbVarArr3 = ktbVarArr2;
                tr6VarArr3[0] = w83Var;
                w83Var.setSize(vs3Var7.b[x]);
                linearLayout.addView(tr6VarArr3[0], k1f.o(-1, 50));
                View ktbVar2 = new ktb(21, null, getParentActivity(), true);
                ktbVarArr3[0] = ktbVar2;
                linearLayout.addView(ktbVar2, k1f.o(-1, 48));
                ktbVarArr3[0].setOnClickListener(new u81(ktbVarArr3, (byte) 26));
                lxb.h(nwb.a7, null, wtbVar);
                linearLayout.addView(wtbVar, k1f.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    tr6VarArr3[0].setText(kh6.M0(2131753816, null));
                    ktbVarArr3[0].f(kh6.M0(2131753796, null), vs3Var7.c, false);
                    oo6Var = oo6Var2;
                    wtbVar.setText(kh6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, bm.j0(vs3Var7.b[x], false, false)));
                    ktbVarArr = ktbVarArr3;
                } else {
                    oo6Var = oo6Var2;
                    tr6VarArr3[0].setText(kh6.M0(2131753817, null));
                    ktbVarArr3[0].f(kh6.M0(2131753798, null), vs3Var7.d, false);
                    wtbVar.setText(kh6.M0(2131753797, null));
                    ktbVarArr = ktbVarArr3;
                }
            } else {
                oo6Var = oo6Var2;
                tr6VarArr3[0] = null;
                ktbVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                lxb.h(nwb.d7, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                ktbVarArr = ktbVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r15 = 0;
                        arrayList = null;
                        tr6VarArr3[0].a(null, false);
                        ktbVarArr[0].e(null, false);
                        break;
                    }
                    if (htbVarArr3[i18].b.h) {
                        arrayList = null;
                        r15 = 0;
                        break;
                    }
                    i18++;
                }
                if (vs3Var7.b[x] <= 2097152) {
                    ktbVarArr[r15].e(arrayList, r15);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            linearLayout.addView(frameLayout, k1f.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = nwb.n5;
            lxb.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(bm.o());
            textView2.setText(kh6.M0(2131752563, null).toUpperCase());
            textView2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            frameLayout.addView(textView2, k1f.e(-2, 36, 51));
            final oo6 oo6Var3 = oo6Var;
            textView2.setOnClickListener(new u81(oo6Var3, (byte) 27));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            lxb.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(bm.o());
            textView3.setText(kh6.M0(2131745610, null).toUpperCase());
            textView3.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            frameLayout.addView(textView3, k1f.e(-2, 36, 53));
            final String str5 = str;
            final String str6 = str2;
            final int i20 = i2;
            final int i21 = i8;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: v83
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.p0(htbVarArr3, i21, tr6VarArr3, x, ktbVarArr, i20, str5, str6, oo6Var3, view);
                }
            });
            showDialog((vy0) oo6Var3.a);
        }
    }

    public final void r0(kva kvaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            vs3 vs3Var = (vs3) arrayList.get(i);
            if (vs3Var == this.E) {
                strArr[i] = kh6.M0(2131753818, null);
            } else if (vs3Var == this.F) {
                strArr[i] = kh6.M0(2131753814, null);
            } else if (vs3Var == this.G) {
                strArr[i] = kh6.M0(2131753819, null);
            } else {
                strArr[i] = kh6.M0(2131753825, null);
            }
        }
        kvaVar.b(this.d, null, strArr);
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
