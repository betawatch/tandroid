package org.telegram.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class WallpapersListActivity extends org.telegram.ui.ActionBar.e implements fq7 {
    public static final int[][] k0 = {new int[]{-2368069, -9722489, -2762611, -7817084}, new int[]{-7487253, -4599318, -3755537, -1320977}, new int[]{-6832405, -5117462, -3755537, -1067044}, new int[]{-7676942, -7827988, -1859606, -9986835}, new int[]{-5190165, -6311702, -4461867, -5053475}, new int[]{-2430264, -6114049, -1258497, -4594945}, new int[]{-2298990, -7347754, -9985038, -8006011}, new int[]{-1399954, -990074, -876865, -1523602}, new int[]{-15438, -1916673, -6222, -471346}, new int[]{-2891798}, new int[]{-5913125}, new int[]{-9463352}, new int[]{-2956375}, new int[]{-5974898}, new int[]{-8537234}, new int[]{-1647186}, new int[]{-2769263}, new int[]{-3431303}, new int[]{-1326919}, new int[]{-2054243}, new int[]{-3573648}, new int[]{-1328696}, new int[]{-2056777}, new int[]{-2984557}, new int[]{-2440467}, new int[]{-2906649}, new int[]{-4880430}, new int[]{-4013331}, new int[]{-5921305}, new int[]{-8421424}, new int[]{-4005139}, new int[]{-5908761}, new int[]{-8406320}, new int[]{-2702663}, new int[]{-6518654}, new int[]{-16777216}};
    public static final int[][] l0 = {new int[]{-14797481, -15394250, -14924974, -14006975}, new int[]{-14867905, -14870478, -14997181, -15460815}, new int[]{-14666695, -15720408, -14861254, -15260107}, new int[]{-14932175, -15066075, -14208965, -15000799}, new int[]{-12968902, -14411460, -13029826, -15067598}, new int[]{-13885157, -12307670, -14542561, -12899018}, new int[]{-14797481, -15196106, -14924974, -15325638}, new int[]{-15658442, -15449521, -16047308, -12897955}, new int[]{-13809610, -15258855, -13221071, -15715791}, new int[]{-14865092}, new int[]{-15656154}, new int[]{-16051170}, new int[]{-14731745}, new int[]{-15524075}, new int[]{-15853808}, new int[]{-13685209}, new int[]{-14014945}, new int[]{-15132649}, new int[]{-12374480}, new int[]{-13755362}, new int[]{-14740716}, new int[]{-12374468}, new int[]{-13755352}, new int[]{-14740709}, new int[]{-12833213}, new int[]{-14083026}, new int[]{-14872031}, new int[]{-13554109}, new int[]{-14803922}, new int[]{-15461855}, new int[]{-13680833}, new int[]{-14602960}, new int[]{-15458784}, new int[]{-14211804}, new int[]{-15132906}, new int[]{-16777216}};
    public static final int[] m0 = {-16746753, -65536, -30208, -13824, -16718798, -14702165, -9240406, -409915, -9224159, -16777216, -10725281, -1};
    public static final String[] n0 = {"Blue", "Red", "Orange", "Yellow", "Green", "Teal", "Purple", "Pink", "Brown", "Black", "Gray", "White"};
    public static final int[] o0 = {2131753630, 2131745874, 2131747300, 2131742093, 2131749145, 2131743604, 2131746107, 2131746765, 2131752822, 2131753651, 2131749146, 2131742130};
    public b5g H;
    public c5g I;
    public a89 J;
    public aaa K;
    public d5g L;
    public nt M;
    public zja N;
    public q24 O;
    public bf P;
    public ll2 Q;
    public byte R;
    public String S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public float Y;
    public boolean Z;
    public int a;
    public boolean a0;
    public int b;
    public final ArrayList b0;
    public int c;
    public final HashMap c0;
    public int d;
    public final HashMap d0;
    public int e;
    public final ArrayList e0;
    public int f;
    public final ArrayList f0;
    public ArrayList g0;
    public int h;
    public final HashMap h0;
    public final LongSparseArray i0;
    public boolean j0;
    public int n;
    public final boolean r;
    public Paint s;
    private int uploadImageRow;
    public Paint w;
    public b5g x;
    public c5g y;

    /* JADX WARN: Multi-variable type inference failed */
    public WallpapersListActivity(int i) {
        super(null);
        this.R = (byte) 3;
        this.S = "";
        this.b0 = new ArrayList();
        this.c0 = new HashMap();
        this.d0 = new HashMap();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.h0 = new HashMap();
        this.i0 = new LongSparseArray();
        this.r = i;
    }

    public static void I0(ArrayList arrayList, boolean z) {
        for (int[] iArr : z ? l0 : k0) {
            if (iArr.length == 1) {
                arrayList.add(new b5g(iArr[0], 0, 45, "c"));
            } else {
                arrayList.add(new b5g(iArr[0], iArr[1], iArr[2], iArr[3], "c"));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v14, types: [mbd, qbd] */
    /* JADX WARN: Type inference failed for: r5v15, types: [b5g] */
    public final void J0() {
        HashMap hashMap;
        qbd qbdVar;
        final String str;
        final long j;
        Object obj;
        qbd qbdVar2;
        mbd mbdVar;
        b5g b5gVar;
        int i;
        int i2;
        b5g b5gVar2;
        int i3;
        int i4;
        String str2;
        qbd qbdVar3;
        Object obj2;
        ?? r0 = this.r;
        if (r0 == 0 || r0 == 2) {
            rd7.g1();
            b5g b5gVar3 = this.x;
            ArrayList arrayList = this.e0;
            if (b5gVar3 != null) {
                arrayList.remove(b5gVar3);
                this.x = null;
            }
            c5g c5gVar = this.y;
            if (c5gVar != null) {
                arrayList.remove(c5gVar);
                this.y = null;
            }
            b5g b5gVar4 = this.H;
            if (b5gVar4 == null) {
                b5g b5gVar5 = new b5g(-2368069, -9722489, -2762611, -7817084, "d");
                this.H = b5gVar5;
                b5gVar5.h = 0.34f;
            } else {
                arrayList.remove(b5gVar4);
            }
            c5g c5gVar2 = this.I;
            if (c5gVar2 != null) {
                arrayList.remove(c5gVar2);
            }
            int size = arrayList.size();
            int i5 = 0;
            while (true) {
                hashMap = this.c0;
                if (i5 >= size) {
                    qbdVar = 0;
                    break;
                }
                Object obj3 = arrayList.get(i5);
                if (obj3 instanceof b5g) {
                    qbdVar = (b5g) obj3;
                    String str3 = qbdVar.a;
                    if (str3 != null) {
                        qbdVar.g = (qbd) hashMap.get(str3);
                    }
                    if (!"c".equals(qbdVar.a)) {
                        String str4 = qbdVar.a;
                        if (str4 != null && !TextUtils.equals(this.S, str4)) {
                            i5++;
                        }
                    }
                    if (this.T == qbdVar.b) {
                        int i6 = this.U;
                        if (i6 != qbdVar.c) {
                            continue;
                        } else if (this.V != qbdVar.d) {
                            continue;
                        } else if (this.W != qbdVar.e) {
                            continue;
                        } else if (i6 == 0 || this.X == qbdVar.f) {
                            break;
                        }
                    } else {
                        continue;
                    }
                    i5++;
                } else {
                    if (obj3 instanceof qbd) {
                        qbdVar = (qbd) obj3;
                        if (qbdVar.settings != null && TextUtils.equals(this.S, qbdVar.slug) && this.T == eve.a1(qbdVar.settings.background_color) && this.U == eve.a1(qbdVar.settings.second_background_color) && this.V == eve.a1(qbdVar.settings.third_background_color) && this.W == eve.a1(qbdVar.settings.fourth_background_color) && ((this.U == 0 || this.X == pm.u1(qbdVar.settings.rotation, false)) && Math.abs(eve.U0(qbdVar.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
                            break;
                        }
                    } else {
                        continue;
                    }
                    i5++;
                }
            }
            if (qbdVar instanceof mbd) {
                qbd qbdVar4 = qbdVar;
                zue zueVar = eve.I.m0;
                nbd nbdVar = qbdVar4.settings;
                if (nbdVar != null && this.T == eve.a1(nbdVar.background_color) && this.U == eve.a1(qbdVar4.settings.second_background_color) && this.V == eve.a1(qbdVar4.settings.third_background_color) && this.W == eve.a1(qbdVar4.settings.fourth_background_color) && (this.U == 0 || this.V != 0 || this.X == pm.u1(qbdVar4.settings.rotation, false) || Math.abs(eve.U0(qbdVar4.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
                    str2 = this.S;
                    qbdVar3 = null;
                    obj2 = qbdVar;
                } else {
                    str2 = "";
                    qbdVar3 = qbdVar4;
                    obj2 = null;
                }
                str = str2;
                qbdVar2 = qbdVar3;
                obj = obj2;
                j = qbdVar4.id;
            } else {
                str = this.S;
                j = (!(qbdVar instanceof b5g) || (mbdVar = qbdVar.k) == null) ? 0L : mbdVar.id;
                obj = qbdVar;
                qbdVar2 = null;
            }
            final boolean o = eve.B0().o();
            try {
                Collections.sort(arrayList, new Comparator() { // from class: x4g
                    /* JADX WARN: Code restructure failed: missing block: B:41:0x0072, code lost:
                    
                        if (r7 == false) goto L36;
                     */
                    @Override // java.util.Comparator
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final int compare(Object obj4, Object obj5) {
                        ArrayList arrayList2 = WallpapersListActivity.this.b0;
                        if (obj4 instanceof b5g) {
                            obj4 = ((b5g) obj4).k;
                        }
                        if (obj5 instanceof b5g) {
                            obj5 = ((b5g) obj5).k;
                        }
                        if (!(obj4 instanceof mbd) || !(obj5 instanceof mbd)) {
                            return 0;
                        }
                        mbd mbdVar2 = (mbd) obj4;
                        mbd mbdVar3 = (mbd) obj5;
                        long j2 = j;
                        if (j2 == 0) {
                            String str5 = mbdVar2.slug;
                            String str6 = str;
                            if (str6.equals(str5)) {
                                return -1;
                            }
                            if (str6.equals(mbdVar3.slug)) {
                                return 1;
                            }
                        } else {
                            if (mbdVar2.id == j2) {
                                return -1;
                            }
                            if (mbdVar3.id == j2) {
                                return 1;
                            }
                        }
                        boolean z = o;
                        if (!z) {
                            if ("qeZWES8rGVIEAAAARfWlK1lnfiI".equals(mbdVar2.slug)) {
                                return -1;
                            }
                            if ("qeZWES8rGVIEAAAARfWlK1lnfiI".equals(mbdVar3.slug)) {
                                return 1;
                            }
                        }
                        int indexOf = arrayList2.indexOf(mbdVar2);
                        int indexOf2 = arrayList2.indexOf(mbdVar3);
                        boolean z2 = mbdVar2.dark;
                        boolean z3 = mbdVar3.dark;
                        if (z2) {
                            if (!z3) {
                                if (!z3) {
                                    return z ? -1 : 1;
                                }
                                return z ? 1 : -1;
                            }
                            if (indexOf <= indexOf2) {
                                return indexOf < indexOf2 ? -1 : 0;
                            }
                            return 1;
                        }
                    }
                });
            } catch (Exception e) {
                xc4.g(e, true);
            }
            if (eve.f1() && TextUtils.isEmpty(eve.e0)) {
                c5g c5gVar3 = this.I;
                if (c5gVar3 == null) {
                    c5gVar3 = new c5g();
                    c5gVar3.a = "t";
                    c5gVar3.b = -2;
                    c5gVar3.c = -2;
                    this.I = c5gVar3;
                }
                arrayList.add(0, c5gVar3);
            } else {
                this.I = null;
            }
            dve dveVar = eve.I;
            if (TextUtils.isEmpty(this.S) || (!"d".equals(this.S) && obj == null)) {
                if ("c".equals(this.S) || (i2 = this.T) == 0) {
                    int i7 = this.T;
                    if (i7 != 0) {
                        int i8 = this.U;
                        if (i8 == 0 || (i = this.V) == 0) {
                            b5gVar = new b5g(i7, i8, this.X, this.S);
                            this.x = b5gVar;
                        } else {
                            b5gVar = new b5g(i7, i8, i, this.W, this.S);
                            this.x = b5gVar;
                            b5gVar.f = this.X;
                        }
                        arrayList.add(0, b5gVar);
                    } else if (dveVar.m0 != null && !hashMap.containsKey(this.S)) {
                        c5g c5gVar4 = new c5g(h4g.e(dveVar.m0.a), h4g.e(dveVar.m0.b), this.S);
                        this.y = c5gVar4;
                        arrayList.add(this.I != null ? 1 : 0, c5gVar4);
                    }
                } else if (dveVar.m0 != null) {
                    b5g b5gVar6 = new b5g(this.S, i2, this.U, this.V, this.W, this.X, this.Y, this.Z);
                    this.x = b5gVar6;
                    b5gVar6.g = qbdVar2;
                    arrayList.add(0, b5gVar6);
                }
            } else if (obj == null && this.T != 0 && "c".equals(this.S)) {
                int i9 = this.U;
                if (i9 == 0 || (i3 = this.V) == 0 || (i4 = this.W) == 0) {
                    b5gVar2 = new b5g(this.T, i9, this.X, this.S);
                    this.x = b5gVar2;
                } else {
                    b5gVar2 = new b5g(this.T, i9, i3, i4, this.S);
                    this.x = b5gVar2;
                    b5gVar2.f = this.X;
                }
                arrayList.add(0, b5gVar2);
            }
            if ("d".equals(this.S) || arrayList.isEmpty()) {
                arrayList.add(0, this.H);
            } else {
                arrayList.add(1, this.H);
            }
            P0();
        }
    }

    public final void K0() {
        if (this.simpleActionBar.N()) {
            this.i0.clear();
            this.simpleActionBar.M();
            Q0();
        }
        bf bfVar = new bf(3, null, getParentActivity());
        this.P = bfVar;
        bfVar.m0 = false;
        bfVar.show();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new yxd(), new xfa(this, (byte) 24));
    }

    public final void L0(int i) {
        if (getParentActivity() == null || this.J.getAdapter() == this.L) {
            return;
        }
        if (i == this.uploadImageRow) {
            this.Q.G();
            return;
        }
        if (i == this.b) {
            WallpapersListActivity wallpapersListActivity = new WallpapersListActivity(1);
            wallpapersListActivity.g0 = this.g0;
            presentFragment(wallpapersListActivity);
        } else if (i == this.e) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(2131745634, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131745635, null);
            alertDialog$Builder.j(md6.M0(2131745646, null), new y4g(this));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                fwe.X(textView, eve.k7, null);
            }
        }
    }

    public final void M0(boolean z) {
        long j = 0;
        if (!z) {
            ArrayList arrayList = this.b0;
            int size = arrayList.size();
            long j2 = 0;
            for (int i = 0; i < size; i++) {
                Object obj = arrayList.get(i);
                if (obj instanceof mbd) {
                    long j3 = ((mbd) obj).id;
                    if (j3 >= 0) {
                        j2 = ut6.s(j2, j3);
                    }
                }
            }
            j = j2;
        }
        jxd jxdVar = new jxd();
        jxdVar.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(jxdVar, new r91(this, z, (byte) 13)), this.classGuid);
    }

    public final void N0(c22 c22Var, Object obj, int i) {
        Object obj2 = obj;
        boolean z = true;
        if (this.simpleActionBar.N()) {
            Object obj3 = obj2 instanceof b5g ? ((b5g) obj2).k : obj2;
            if (obj3 instanceof mbd) {
                mbd mbdVar = (mbd) obj3;
                long j = mbdVar.id;
                LongSparseArray longSparseArray = this.i0;
                int indexOfKey = longSparseArray.indexOfKey(j);
                long j2 = mbdVar.id;
                if (indexOfKey >= 0) {
                    longSparseArray.remove(j2);
                } else {
                    longSparseArray.put(j2, obj2);
                }
                int size = longSparseArray.size();
                sja sjaVar = this.simpleActionBar;
                if (size == 0) {
                    sjaVar.M();
                } else {
                    sjaVar.Z(longSparseArray.size(), true);
                }
                this.j0 = false;
                c22Var.c(i, longSparseArray.indexOfKey(mbdVar.id) >= 0, true);
                return;
            }
            return;
        }
        boolean z2 = obj2 instanceof qbd;
        Bitmap bitmap = null;
        String str = z2 ? ((qbd) obj2).slug : obj2 instanceof b5g ? ((b5g) obj2).a : obj2 instanceof c5g ? ((c5g) obj2).a : null;
        if (z2) {
            qbd qbdVar = (qbd) obj2;
            if (qbdVar.pattern) {
                String str2 = qbdVar.slug;
                nbd nbdVar = qbdVar.settings;
                b5g b5gVar = new b5g(str2, nbdVar.background_color, nbdVar.second_background_color, nbdVar.third_background_color, nbdVar.fourth_background_color, pm.u1(nbdVar.rotation, false), r1.intensity / 100.0f, qbdVar.settings.motion);
                b5gVar.g = qbdVar;
                b5gVar.k = qbdVar;
                obj2 = b5gVar;
            }
        }
        vd2 vd2Var = new vd2(obj2, bitmap, z, (byte) 4);
        if (this.r) {
            vd2Var.N1 = new y4g(this);
        }
        if (this.S.equals(str)) {
            vd2Var.q1(this.a0, this.Z, this.Y);
        }
        vd2Var.Z0 = this.g0;
        if (vd2Var.b == 1 || (vd2Var.G1 instanceof b5g)) {
            ((b5g) vd2Var.G1).getClass();
        }
        vd2Var.p1(0L);
        th0 th0Var = new th0();
        th0Var.a = true;
        vd2Var.a.a = this.resourceProvider;
        th0Var.c = new hja((byte) 24);
        th0Var.e = true;
        showAsSheet(vd2Var, th0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean O0(c22 c22Var, Object obj, int i) {
        boolean z = this.r;
        if (z != 2 && z != 3) {
            Object obj2 = obj instanceof b5g ? ((b5g) obj).k : obj;
            if (!this.simpleActionBar.N() && getParentActivity() != null && (obj2 instanceof mbd)) {
                pm.x1(getParentActivity().getCurrentFocus());
                this.i0.put(((mbd) obj2).id, obj);
                this.simpleActionBar.Z(1, false);
                this.j0 = false;
                this.simpleActionBar.h0();
                c22Var.c(i, true, true);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0() {
        this.a = 0;
        boolean z = this.r;
        if (z == 0) {
            this.uploadImageRow = 0;
            this.a = 2;
            this.b = 1;
            this.h = -1;
            this.n = -1;
        } else if (z == 2) {
            this.uploadImageRow = -1;
            this.b = -1;
            this.h = 0;
            this.a = 2;
            this.n = 1;
        } else {
            this.uploadImageRow = -1;
            this.b = -1;
            this.h = -1;
            this.n = -1;
        }
        if (this.e0.isEmpty()) {
            this.c = -1;
        } else {
            int ceil = (int) Math.ceil(r0.size() / this.R);
            this.d = ceil;
            int i = this.a;
            this.c = i;
            this.a = i + ceil;
        }
        if (z == 0) {
            int i2 = this.a;
            this.e = i2;
            this.a = i2 + 2;
            this.f = i2 + 1;
        } else {
            this.e = -1;
            this.f = -1;
        }
        aaa aaaVar = this.K;
        if (aaaVar != null) {
            this.j0 = true;
            aaaVar.f();
        }
    }

    public final void Q0() {
        int childCount = this.J.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.J.getChildAt(i);
            if (childAt instanceof f4g) {
                f4g f4gVar = (f4g) childAt;
                for (int i2 = 0; i2 < 5; i2++) {
                    f4gVar.c(i2, false, true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.Y6));
        hashSet.add(Integer.valueOf(eve.Z6));
        hashSet.add(Integer.valueOf(eve.g6));
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        paint.setStrokeWidth(pm.M(1.0f));
        this.w.setStyle(Paint.Style.STROKE);
        this.w.setColor(855638016);
        byte b2 = 12;
        this.Q = new ll2(getParentActivity(), this, new cla(this, b2));
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.r;
        if (z == 0) {
            this.simpleActionBar.setTitle(md6.M0(2131752168, null));
        } else if (z == 2) {
            this.simpleActionBar.setTitle("Channel Wallpaper");
        } else if (z == 1) {
            this.simpleActionBar.setTitle(md6.M0(2131745185, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new d0f(this, b2));
        byte b3 = 26;
        boolean z2 = false;
        if (z == 0) {
            zja a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
            a.O();
            a.H0 = new m30(this, b3);
            this.N = a;
            a.setSearchFieldHint(md6.M0(2131745345, null));
            yja B = this.simpleActionBar.B();
            B.c(3, R.drawable.msg_forward, pm.M(54.0f), md6.M0(2131750505, null));
            B.c(4, R.drawable.msg_delete, pm.M(54.0f), md6.M0(2131751521, null));
            this.i0.clear();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a89 a89Var = new a89(context, null);
        this.J = a89Var;
        a89Var.z1();
        a89 a89Var2 = this.J;
        int i = eve.U6;
        fwe.h(i, getResourceProvider(), a89Var2);
        this.J.setHorizontalScrollBarEnabled(false);
        this.J.setVerticalScrollBarEnabled(false);
        this.J.setItemAnimator(null);
        this.J.setLayoutAnimation(null);
        a89 a89Var3 = this.J;
        nt ntVar = new nt((byte) 19, b, z2);
        this.M = ntVar;
        a89Var3.setLayoutManager(ntVar);
        frameLayout.addView(this.J, f2i.e(-1, -1, 51));
        a89 a89Var4 = this.J;
        aaa aaaVar = new aaa(this, context, (byte) 8);
        this.K = aaaVar;
        a89Var4.setAdapter(aaaVar);
        this.L = new d5g(this, context);
        fwe.H(this.J, eve.Y7, null);
        this.J.setOnItemClickListener(new aef(this, b));
        this.J.setOnScrollListener(new uha(this, b3));
        q24 q24Var = new q24(context, null);
        this.O = q24Var;
        q24Var.setVisibility(8);
        this.O.setShowAtCenter(true);
        fwe.h(i, null, this.O);
        this.O.setText(md6.M0(2131747703, null));
        this.J.setEmptyView(this.O);
        frameLayout.addView(this.O, f2i.c(-1.0f, -1));
        P0();
        return this.fragmentView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        ArrayList arrayList;
        b5g b5gVar;
        HashMap hashMap;
        nbd nbdVar;
        int i3;
        boolean z2;
        nbd nbdVar2;
        nbd nbdVar3;
        boolean z3 = true;
        if (i != jq7.n4) {
            if (i != jq7.I4) {
                if (i == jq7.o4) {
                    getMessagesStorage().q0();
                    return;
                }
                return;
            }
            a89 a89Var = this.J;
            if (a89Var != null) {
                a89Var.n1();
            }
            sja sjaVar = this.simpleActionBar;
            if (sjaVar != null) {
                sjaVar.y(true);
                return;
            }
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[0];
        this.g0.clear();
        HashMap hashMap2 = this.h0;
        hashMap2.clear();
        HashMap hashMap3 = this.c0;
        ArrayList arrayList3 = this.f0;
        boolean z4 = this.r;
        HashMap hashMap4 = this.d0;
        ArrayList arrayList4 = this.e0;
        if (z4 != 1 && z4 != 2) {
            arrayList4.clear();
            arrayList3.clear();
            hashMap4.clear();
            ArrayList arrayList5 = this.b0;
            arrayList5.clear();
            hashMap3.clear();
            arrayList5.addAll(arrayList2);
        }
        int size = arrayList2.size();
        int i4 = 0;
        ArrayList arrayList6 = null;
        boolean z5 = z4;
        while (i4 < size) {
            mbd mbdVar = (mbd) arrayList2.get(i4);
            if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(mbdVar.slug)) {
                arrayList = arrayList2;
                hashMap = hashMap2;
                z = z5;
            } else {
                if (mbdVar instanceof qbd) {
                    dsb dsbVar = mbdVar.document;
                    if (!(dsbVar instanceof ssb)) {
                        if (!mbdVar.pattern || dsbVar == null) {
                            z = z5;
                        } else {
                            z = z5;
                            if (!hashMap2.containsKey(Long.valueOf(dsbVar.id))) {
                                this.g0.add(mbdVar);
                                hashMap2.put(Long.valueOf(mbdVar.document.id), mbdVar);
                            }
                        }
                        hashMap3.put(mbdVar.slug, mbdVar);
                        if (z != z3 && ((!(z2 = mbdVar.pattern) || ((nbdVar3 = mbdVar.settings) != null && nbdVar3.background_color != 0)) && ((z != 2 || z2) && (eve.I.o() || (nbdVar2 = mbdVar.settings) == null || nbdVar2.intensity >= 0)))) {
                            arrayList4.add(mbdVar);
                        }
                        arrayList = arrayList2;
                        hashMap = hashMap2;
                    }
                }
                z = z5;
                nbd nbdVar4 = mbdVar.settings;
                int i5 = nbdVar4.background_color;
                if (i5 != 0) {
                    int i6 = nbdVar4.second_background_color;
                    if (i6 == 0 || (i3 = nbdVar4.third_background_color) == 0) {
                        arrayList = arrayList2;
                        hashMap = hashMap2;
                        b5gVar = new b5g(i5, i6, nbdVar4.rotation, null);
                    } else {
                        arrayList = arrayList2;
                        b5gVar = new b5g(i5, i6, i3, nbdVar4.fourth_background_color, null);
                        hashMap = hashMap2;
                    }
                    b5gVar.a = mbdVar.slug;
                    b5gVar.h = nbdVar4.intensity / 100.0f;
                    b5gVar.f = pm.u1(nbdVar4.rotation, false);
                    b5gVar.k = mbdVar;
                    if (mbdVar.id < 0) {
                        String a = b5gVar.a();
                        if (hashMap4.containsKey(a)) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(mbdVar);
                        } else {
                            arrayList3.add(b5gVar);
                            hashMap4.put(a, b5gVar);
                        }
                    }
                    if (eve.I.o() || (nbdVar = mbdVar.settings) == null || nbdVar.intensity >= 0) {
                        arrayList4.add(b5gVar);
                    }
                }
                arrayList = arrayList2;
                hashMap = hashMap2;
            }
            i4++;
            z5 = z;
            hashMap2 = hashMap;
            arrayList2 = arrayList;
            z3 = true;
        }
        if (arrayList6 != null) {
            int size2 = arrayList6.size();
            for (int i7 = 0; i7 < size2; i7++) {
                hg7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new jf7(messagesStorage, ((mbd) arrayList6.get(i7)).id, (byte) 3));
            }
        }
        this.S = eve.I0();
        J0();
        M0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.J;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.U6));
        arrayList.add(new hwe(this.O, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.W6));
        arrayList.add(new hwe(this.O, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b6));
        arrayList.add(new hwe(this.O, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.Q.z(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a89 a89Var = this.J;
        if (a89Var != null) {
            a89Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 11));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = jq7.n4;
        boolean z = this.r;
        if (z == 0 || z == 2) {
            jq7.e().b(this, i);
            jq7.e().b(this, jq7.I4);
            jq7.e().b(this, jq7.o4);
            getMessagesStorage().q0();
        } else {
            I0(this.e0, eve.I.o());
            if (z == 1 && this.g0.isEmpty()) {
                jq7.e().b(this, i);
                getMessagesStorage().q0();
            }
        }
        return super.onFragmentCreate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        int i = jq7.n4;
        boolean z = this.r;
        if (z == 0 || z == 2) {
            d5g d5gVar = this.L;
            if (d5gVar.s != 0) {
                ConnectionsManager.getInstance(d5gVar.I.currentAccount).cancelRequest(d5gVar.s, true);
                d5gVar.s = 0;
            }
            jq7.e().n(this, i);
            jq7.e().n(this, jq7.I4);
            jq7.e().n(this, jq7.o4);
        } else if (z == 1) {
            jq7.e().n(this, i);
        }
        this.Q.getClass();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        rd7.g1();
        zue zueVar = eve.I.m0;
        if (zueVar != null) {
            String str = zueVar.c;
            this.S = str;
            if (str == null) {
                this.S = "";
            }
            this.T = zueVar.d;
            this.U = zueVar.e;
            this.V = zueVar.f;
            this.W = zueVar.g;
            this.X = zueVar.h;
            this.Y = zueVar.k;
            this.Z = zueVar.j;
            this.a0 = zueVar.i;
        } else {
            this.S = eve.f1() ? "t" : "d";
            this.T = 0;
            this.U = 0;
            this.V = 0;
            this.W = 0;
            this.X = 45;
            this.Y = 1.0f;
            this.Z = false;
            this.a0 = false;
        }
        J0();
        a89 a89Var = this.J;
        if (a89Var != null) {
            a89Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 11));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        this.Q.b = bundle.getString("path");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str = (String) this.Q.b;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
