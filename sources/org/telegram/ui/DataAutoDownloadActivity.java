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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final au3 H;
    public final au3 I;
    public final au3 J;
    public final au3 K;
    public final au3 L;
    public boolean M;
    public final String N;
    public final String O;
    public n82 a;
    private int autoDownloadRow;
    public ch9 b;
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
        au3 au3Var = bu3.q(this.currentAccount).N;
        this.H = au3Var;
        au3 au3Var2 = bu3.q(this.currentAccount).O;
        this.I = au3Var2;
        au3 au3Var3 = bu3.q(this.currentAccount).P;
        this.J = au3Var3;
        if (i == 0) {
            this.e = bu3.q(this.currentAccount).T;
            this.K = bu3.q(this.currentAccount).Q;
            this.L = au3Var2;
            this.N = "mobilePreset";
            this.O = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = bu3.q(i2).U;
            this.K = bu3.q(this.currentAccount).R;
            this.L = au3Var3;
            this.N = "wifiPreset";
            this.O = "currentWifiPreset";
            return;
        }
        this.e = bu3.q(i2).V;
        this.K = bu3.q(this.currentAccount).S;
        this.L = au3Var;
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
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.H6));
        hashSet.add(Integer.valueOf(yle.G6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.a6));
        hashSet.add(Integer.valueOf(yle.Y5));
        hashSet.add(Integer.valueOf(yle.Z5));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(fj6.M0(2131753778, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(fj6.M0(2131753773, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(fj6.M0(2131753776, null));
        }
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 9));
        this.a = new n82(this, context, (byte) 3);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((re3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new xb6(1, false));
        frameLayout.addView(this.b, euh.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ao2(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.b, 16, new Class[]{bm5.class, qy7.class, xwa.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.I6));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.J6));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.K6));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.L6));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.M6));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.N6));
        arrayList.add(new cne(this.b, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        arrayList.add(new cne(this.b, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.H6));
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
            bu3.q(this.currentAccount).w(this.f);
            this.M = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        au3 au3Var = this.H;
        arrayList.add(au3Var);
        au3 au3Var2 = this.I;
        arrayList.add(au3Var2);
        au3 au3Var3 = this.J;
        arrayList.add(au3Var3);
        au3 au3Var4 = this.K;
        if (!au3Var4.a(au3Var) && !au3Var4.a(au3Var2) && !au3Var4.a(au3Var3)) {
            arrayList.add(au3Var4);
        }
        Collections.sort(arrayList, new b23((byte) 2));
        int i = this.e;
        if (i == 0 || (i == 3 && au3Var4.a(au3Var))) {
            this.d = arrayList.indexOf(au3Var);
        } else {
            int i2 = this.e;
            if (i2 == 1 || (i2 == 3 && au3Var4.a(au3Var2))) {
                this.d = arrayList.indexOf(au3Var2);
            } else {
                int i3 = this.e;
                if (i3 == 2 || (i3 == 3 && au3Var4.a(au3Var3))) {
                    this.d = arrayList.indexOf(au3Var3);
                } else {
                    this.d = arrayList.indexOf(au3Var4);
                }
            }
        }
        ch9 ch9Var = this.b;
        if (ch9Var != null) {
            ci9 N = ch9Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof xwa) {
                    z0((xwa) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void w0(qie qieVar, qie[] qieVarArr, int i, yt6[] yt6VarArr, tie[] tieVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            qieVar.setChecked(!qieVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 >= qieVarArr.length) {
                    z = false;
                    break;
                } else if (qieVarArr[i2].b.h) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i != this.videosRow || yt6VarArr[0].isEnabled() == z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            yt6VarArr[0].a(arrayList, z);
            if (yt6VarArr[0].getSize() > 2097152) {
                tieVarArr[0].e(arrayList, z);
            }
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
                animatorSetArr[0] = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            animatorSet2.playTogether(arrayList);
            animatorSetArr[0].addListener(new dh2((Object) animatorSetArr, (byte) 7));
            animatorSetArr[0].setDuration(150L);
            animatorSetArr[0].start();
        }
    }

    public final void x0(qie[] qieVarArr, int i, yt6[] yt6VarArr, int i2, tie[] tieVarArr, int i3, String str, String str2, j75 j75Var, View view) {
        int i4 = this.e;
        au3 au3Var = this.K;
        if (i4 != 3) {
            if (i4 == 0) {
                au3Var.c(this.H);
            } else if (i4 == 1) {
                au3Var.c(this.I);
            } else if (i4 == 2) {
                au3Var.c(this.J);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (qieVarArr[i5].b.h) {
                int[] iArr = au3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = au3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        yt6 yt6Var = yt6VarArr[0];
        if (yt6Var != null) {
            yt6Var.getSize();
            au3Var.b[i2] = (int) yt6VarArr[0].getSize();
        }
        tie tieVar = tieVarArr[0];
        if (tieVar != null) {
            int i6 = this.videosRow;
            Switch r9 = tieVar.e;
            if (i3 == i6) {
                au3Var.c = r9.h;
            } else {
                au3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = mk7.w1(this.currentAccount).d4.edit();
        edit.putString(str, au3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            bu3.q(i7).T = this.e;
        } else if (i8 == 1) {
            bu3.q(i7).U = this.e;
        } else {
            bu3.q(i7).V = this.e;
        }
        edit.commit();
        ((dz0) j75Var.b).z0.run();
        ci9 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        bu3.q(this.currentAccount).g();
        this.M = true;
        v0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v17 */
    public final void y0(float f, int i, final View view) {
        au3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        j75 j75Var;
        final tie[] tieVarArr;
        ?? r15;
        ArrayList arrayList;
        int i2 = i;
        int i3 = this.autoDownloadRow;
        au3 au3Var = this.J;
        au3 au3Var2 = this.I;
        au3 au3Var3 = this.H;
        int i4 = this.f;
        au3 au3Var4 = this.K;
        ule uleVar = null;
        if (i2 == i3) {
            int i5 = this.e;
            if (i5 != 3) {
                if (i5 == 0) {
                    au3Var4.c(au3Var3);
                } else if (i5 == 1) {
                    au3Var4.c(au3Var2);
                } else if (i5 == 2) {
                    au3Var4.c(au3Var);
                }
            }
            tie tieVar = (tie) view;
            boolean z3 = tieVar.e.h;
            if (z3 || !au3Var4.g) {
                au3Var4.g = !au3Var4.g;
            } else {
                System.arraycopy(this.L.a, 0, au3Var4.a, 0, 4);
            }
            view.setTag(Integer.valueOf(au3Var4.g ? yle.Z5 : yle.Y5));
            boolean z4 = !z3;
            tieVar.b(yle.v0(null, au3Var4.g ? yle.Z5 : yle.Y5, false), z4);
            A0();
            boolean z5 = au3Var4.g;
            n82 n82Var = this.a;
            int i6 = (this.n ? 1 : 0) + 1;
            if (z5) {
                n82Var.p(i6, 9);
            } else {
                n82Var.q(i6, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = mk7.w1(this.currentAccount).d4.edit();
            edit.putString(this.N, au3Var4.toString());
            this.e = 3;
            edit.putInt(this.O, 3);
            int i7 = this.currentAccount;
            if (i4 == 0) {
                bu3.q(i7).T = this.e;
            } else if (i4 == 1) {
                bu3.q(i7).U = this.e;
            } else {
                bu3.q(i7).V = this.e;
            }
            edit.commit();
            tieVar.setChecked(z4);
            bu3.q(this.currentAccount).g();
            this.M = true;
            return;
        }
        if ((i2 == this.photosRow || i2 == this.videosRow || i2 == this.filesRow || i2 == this.storiesRow) && view.isEnabled()) {
            int i8 = i2 == this.photosRow ? 1 : i2 == this.videosRow ? 4 : i2 == this.storiesRow ? -1 : 8;
            final int x = bu3.x(i8);
            int i9 = this.currentAccount;
            if (i4 == 0) {
                o = bu3.q(i9).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i4 == 1) {
                o = bu3.q(i9).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = bu3.q(i9).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            qy7 qy7Var = (qy7) view;
            boolean z6 = qy7Var.e.h;
            if (i2 == this.storiesRow || ((fj6.a0 && f <= nm.M(76.0f)) || (!fj6.a0 && f >= view.getMeasuredWidth() - nm.M(76.0f)))) {
                au3 au3Var5 = o;
                int i10 = i8;
                String str3 = str;
                String str4 = str2;
                int i11 = this.e;
                if (i11 != 3) {
                    if (i11 == 0) {
                        au3Var4.c(au3Var3);
                    } else if (i11 == 1) {
                        au3Var4.c(au3Var2);
                    } else if (i11 == 2) {
                        au3Var4.c(au3Var);
                    }
                }
                if (i2 != this.storiesRow) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= au3Var4.a.length) {
                            z = false;
                            break;
                        } else {
                            if ((au3Var5.a[i12] & i10) != 0) {
                                z = true;
                                break;
                            }
                            i12++;
                        }
                    }
                    int i13 = 0;
                    while (true) {
                        int[] iArr = au3Var4.a;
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
                    au3Var4.e = !z6;
                }
                SharedPreferences.Editor edit2 = mk7.w1(this.currentAccount).d4.edit();
                edit2.putString(str3, au3Var4.toString());
                this.e = 3;
                edit2.putInt(str4, 3);
                int i14 = this.currentAccount;
                if (i4 == 0) {
                    bu3.q(i14).T = this.e;
                    z2 = true;
                } else {
                    z2 = true;
                    if (i4 == 1) {
                        bu3.q(i14).U = this.e;
                    } else {
                        bu3.q(i14).V = this.e;
                    }
                }
                edit2.commit();
                qy7Var.setChecked(z6 ^ z2);
                ch9 ch9Var = this.b;
                View I = ch9Var.I(view);
                ci9 W = I == null ? null : ch9Var.W(I);
                if (W != null) {
                    this.a.t(W, i2);
                }
                bu3.q(this.currentAccount).g();
                this.M = true;
                v0();
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            j75 j75Var2 = new j75(getParentActivity(), (ule) null);
            dz0 dz0Var = (dz0) j75Var2.b;
            dz0Var.w0 = false;
            dz0Var.x0 = false;
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            ((dz0) j75Var2.b).Q = linearLayout;
            bm5 bm5Var = new bm5(getParentActivity(), yle.h5, 21, 15, false, null);
            if (i2 == this.photosRow) {
                bm5Var.setText(fj6.M0(2131753769, null));
            } else if (i2 == this.videosRow) {
                bm5Var.setText(fj6.M0(2131753758, null));
            } else {
                bm5Var.setText(fj6.M0(2131753790, null));
            }
            linearLayout.addView(bm5Var, euh.c(-2.0f, -1));
            yt6[] yt6VarArr = new yt6[1];
            tie[] tieVarArr2 = new tie[1];
            AnimatorSet[] animatorSetArr = new AnimatorSet[1];
            int i15 = 4;
            qie[] qieVarArr = new qie[4];
            int i16 = 0;
            while (i16 < i15) {
                Activity parentActivity = getParentActivity();
                qie qieVar = new qie(parentActivity);
                boolean z7 = fj6.a0;
                TextView textView = new TextView(parentActivity);
                qieVar.a = textView;
                ane.X(textView, yle.d5, uleVar);
                nu8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setGravity((fj6.a0 ? 5 : 3) | 16);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                qieVar.addView(textView, euh.d(-1, -1.0f, (z7 ? 5 : 3) | 48, z7 ? 66.0f : 21.0f, 0.0f, z7 ? 21.0f : 66.0f, 0.0f));
                CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                qieVar.b = checkBoxSquare;
                checkBoxSquare.setDuplicateParentStateEnabled(false);
                checkBoxSquare.setFocusable(false);
                checkBoxSquare.setFocusableInTouchMode(false);
                checkBoxSquare.setClickable(false);
                qieVar.addView(checkBoxSquare, euh.d(18, 18.0f, (z7 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                qieVarArr[i16] = qieVar;
                if (i16 == 0) {
                    qieVar.a(fj6.M0(2131753730, null), (o.a[0] & i8) != 0, true);
                } else if (i16 == 1) {
                    qieVar.a(fj6.M0(2131753728, null), (o.a[1] & i8) != 0, true);
                } else if (i16 == 2) {
                    qieVar.a(fj6.M0(2131753729, null), (o.a[2] & i8) != 0, true);
                } else {
                    qieVar.a(fj6.M0(2131753731, null), (o.a[3] & i8) != 0, i2 != this.photosRow);
                }
                qieVarArr[i16].setBackgroundDrawable(yle.L0(false));
                qie qieVar2 = qieVarArr[i16];
                au3 au3Var6 = o;
                yt6[] yt6VarArr2 = yt6VarArr;
                int i17 = i2;
                qie[] qieVarArr2 = qieVarArr;
                m83 m83Var = new m83(this, qieVar, qieVarArr2, i17, yt6VarArr2, tieVarArr2, animatorSetArr);
                i2 = i17;
                qieVar2.setOnClickListener(m83Var);
                linearLayout.addView(qieVarArr2[i16], euh.c(50.0f, -1));
                i16++;
                yt6VarArr = yt6VarArr2;
                qieVarArr = qieVarArr2;
                i15 = 4;
                uleVar = null;
                animatorSetArr = animatorSetArr;
                o = au3Var6;
            }
            au3 au3Var7 = o;
            final qie[] qieVarArr3 = qieVarArr;
            AnimatorSet[] animatorSetArr2 = animatorSetArr;
            final yt6[] yt6VarArr3 = yt6VarArr;
            if (i2 != this.photosRow) {
                fje fjeVar = new fje(getParentActivity());
                o83 o83Var = new o83(this, getParentActivity(), i2, fjeVar, tieVarArr2, animatorSetArr2);
                tie[] tieVarArr3 = tieVarArr2;
                yt6VarArr3[0] = o83Var;
                o83Var.setSize(au3Var7.b[x]);
                linearLayout.addView(yt6VarArr3[0], euh.o(-1, 50));
                View tieVar2 = new tie(21, null, getParentActivity(), true);
                tieVarArr3[0] = tieVar2;
                linearLayout.addView(tieVar2, euh.o(-1, 48));
                tieVarArr3[0].setOnClickListener(new p81(tieVarArr3, (byte) 27));
                ane.h(yle.U6, null, fjeVar);
                linearLayout.addView(fjeVar, euh.o(-1, -2));
                i2 = i;
                if (i2 == this.videosRow) {
                    yt6VarArr3[0].setText(fj6.M0(2131753785, null));
                    tieVarArr3[0].f(fj6.M0(2131753765, null), au3Var7.c, false);
                    j75Var = j75Var2;
                    fjeVar.setText(fj6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, nm.j0(au3Var7.b[x], false, false)));
                    tieVarArr = tieVarArr3;
                } else {
                    j75Var = j75Var2;
                    yt6VarArr3[0].setText(fj6.M0(2131753786, null));
                    tieVarArr3[0].f(fj6.M0(2131753767, null), au3Var7.d, false);
                    fjeVar.setText(fj6.M0(2131753766, null));
                    tieVarArr = tieVarArr3;
                }
            } else {
                j75Var = j75Var2;
                yt6VarArr3[0] = null;
                tieVarArr2[0] = null;
                View view2 = new View(getParentActivity());
                ane.h(yle.X6, null, view2);
                linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                tieVarArr = tieVarArr2;
            }
            if (i2 == this.videosRow) {
                int i18 = 0;
                while (true) {
                    if (i18 >= 4) {
                        r15 = 0;
                        arrayList = null;
                        yt6VarArr3[0].a(null, false);
                        tieVarArr[0].e(null, false);
                        break;
                    }
                    if (qieVarArr3[i18].b.h) {
                        arrayList = null;
                        r15 = 0;
                        break;
                    }
                    i18++;
                }
                if (au3Var7.b[x] <= 2097152) {
                    tieVarArr[r15].e(arrayList, r15);
                }
            }
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            frameLayout.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
            linearLayout.addView(frameLayout, euh.o(-1, 52));
            TextView textView2 = new TextView(getParentActivity());
            textView2.setTextSize(1, 14.0f);
            int i19 = yle.h5;
            ane.X(textView2, i19, null);
            textView2.setGravity(17);
            textView2.setTypeface(nm.o());
            textView2.setText(fj6.M0(2131752532, null).toUpperCase());
            textView2.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
            frameLayout.addView(textView2, euh.e(-2, 36, 51));
            final j75 j75Var3 = j75Var;
            textView2.setOnClickListener(new p81(j75Var3, (byte) 28));
            TextView textView3 = new TextView(getParentActivity());
            textView3.setTextSize(1, 14.0f);
            ane.X(textView3, i19, null);
            textView3.setGravity(17);
            textView3.setTypeface(nm.o());
            textView3.setText(fj6.M0(2131745475, null).toUpperCase());
            textView3.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
            frameLayout.addView(textView3, euh.e(-2, 36, 53));
            final String str5 = str;
            final String str6 = str2;
            final int i20 = i2;
            final int i21 = i8;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: n83
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    DataAutoDownloadActivity.this.x0(qieVarArr3, i21, yt6VarArr3, x, tieVarArr, i20, str5, str6, j75Var3, view);
                }
            });
            showDialog((dz0) j75Var3.b);
        }
    }

    public final void z0(xwa xwaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            au3 au3Var = (au3) arrayList.get(i);
            if (au3Var == this.H) {
                strArr[i] = fj6.M0(2131753787, null);
            } else if (au3Var == this.I) {
                strArr[i] = fj6.M0(2131753783, null);
            } else if (au3Var == this.J) {
                strArr[i] = fj6.M0(2131753788, null);
            } else {
                strArr[i] = fj6.M0(2131753794, null);
            }
        }
        xwaVar.b(this.d, null, strArr);
    }
}
