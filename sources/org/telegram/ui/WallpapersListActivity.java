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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class WallpapersListActivity extends org.telegram.ui.ActionBar.e implements ax7 {
    public static final int[][] k0 = {new int[]{-2368069, -9722489, -2762611, -7817084}, new int[]{-7487253, -4599318, -3755537, -1320977}, new int[]{-6832405, -5117462, -3755537, -1067044}, new int[]{-7676942, -7827988, -1859606, -9986835}, new int[]{-5190165, -6311702, -4461867, -5053475}, new int[]{-2430264, -6114049, -1258497, -4594945}, new int[]{-2298990, -7347754, -9985038, -8006011}, new int[]{-1399954, -990074, -876865, -1523602}, new int[]{-15438, -1916673, -6222, -471346}, new int[]{-2891798}, new int[]{-5913125}, new int[]{-9463352}, new int[]{-2956375}, new int[]{-5974898}, new int[]{-8537234}, new int[]{-1647186}, new int[]{-2769263}, new int[]{-3431303}, new int[]{-1326919}, new int[]{-2054243}, new int[]{-3573648}, new int[]{-1328696}, new int[]{-2056777}, new int[]{-2984557}, new int[]{-2440467}, new int[]{-2906649}, new int[]{-4880430}, new int[]{-4013331}, new int[]{-5921305}, new int[]{-8421424}, new int[]{-4005139}, new int[]{-5908761}, new int[]{-8406320}, new int[]{-2702663}, new int[]{-6518654}, new int[]{-16777216}};
    public static final int[][] l0 = {new int[]{-14797481, -15394250, -14924974, -14006975}, new int[]{-14867905, -14870478, -14997181, -15460815}, new int[]{-14666695, -15720408, -14861254, -15260107}, new int[]{-14932175, -15066075, -14208965, -15000799}, new int[]{-12968902, -14411460, -13029826, -15067598}, new int[]{-13885157, -12307670, -14542561, -12899018}, new int[]{-14797481, -15196106, -14924974, -15325638}, new int[]{-15658442, -15449521, -16047308, -12897955}, new int[]{-13809610, -15258855, -13221071, -15715791}, new int[]{-14865092}, new int[]{-15656154}, new int[]{-16051170}, new int[]{-14731745}, new int[]{-15524075}, new int[]{-15853808}, new int[]{-13685209}, new int[]{-14014945}, new int[]{-15132649}, new int[]{-12374480}, new int[]{-13755362}, new int[]{-14740716}, new int[]{-12374468}, new int[]{-13755352}, new int[]{-14740709}, new int[]{-12833213}, new int[]{-14083026}, new int[]{-14872031}, new int[]{-13554109}, new int[]{-14803922}, new int[]{-15461855}, new int[]{-13680833}, new int[]{-14602960}, new int[]{-15458784}, new int[]{-14211804}, new int[]{-15132906}, new int[]{-16777216}};
    public static final int[] m0 = {-16746753, -65536, -30208, -13824, -16718798, -14702165, -9240406, -409915, -9224159, -16777216, -10725281, -1};
    public static final String[] n0 = {"Blue", "Red", "Orange", "Yellow", "Green", "Teal", "Purple", "Pink", "Brown", "Black", "Gray", "White"};
    public static final int[] o0 = {2131753630, 2131745874, 2131747300, 2131742157, 2131749145, 2131743668, 2131746107, 2131746765, 2131752822, 2131753651, 2131749146, 2131742194};
    public mxf H;
    public nxf I;
    public ch9 J;
    public oxf K;
    public pxf L;
    public lt M;
    public nva N;
    public h64 O;
    public ze P;
    public vn2 Q;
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
    public mxf x;
    public nxf y;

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
                arrayList.add(new mxf(iArr[0], 0, 45, "c"));
            } else {
                arrayList.add(new mxf(iArr[0], iArr[1], iArr[2], iArr[3], "c"));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v14, types: [m4d, q4d] */
    /* JADX WARN: Type inference failed for: r5v15, types: [mxf] */
    public final void J0() {
        HashMap hashMap;
        q4d q4dVar;
        final String str;
        final long j;
        Object obj;
        q4d q4dVar2;
        m4d m4dVar;
        mxf mxfVar;
        int i;
        int i2;
        mxf mxfVar2;
        int i3;
        int i4;
        String str2;
        q4d q4dVar3;
        Object obj2;
        ?? r0 = this.r;
        if (r0 == 0 || r0 == 2) {
            mk7.g1();
            mxf mxfVar3 = this.x;
            ArrayList arrayList = this.e0;
            if (mxfVar3 != null) {
                arrayList.remove(mxfVar3);
                this.x = null;
            }
            nxf nxfVar = this.y;
            if (nxfVar != null) {
                arrayList.remove(nxfVar);
                this.y = null;
            }
            mxf mxfVar4 = this.H;
            if (mxfVar4 == null) {
                mxf mxfVar5 = new mxf(-2368069, -9722489, -2762611, -7817084, "d");
                this.H = mxfVar5;
                mxfVar5.h = 0.34f;
            } else {
                arrayList.remove(mxfVar4);
            }
            nxf nxfVar2 = this.I;
            if (nxfVar2 != null) {
                arrayList.remove(nxfVar2);
            }
            int size = arrayList.size();
            int i5 = 0;
            while (true) {
                hashMap = this.c0;
                if (i5 >= size) {
                    q4dVar = 0;
                    break;
                }
                Object obj3 = arrayList.get(i5);
                if (obj3 instanceof mxf) {
                    q4dVar = (mxf) obj3;
                    String str3 = q4dVar.a;
                    if (str3 != null) {
                        q4dVar.g = (q4d) hashMap.get(str3);
                    }
                    if (!"c".equals(q4dVar.a)) {
                        String str4 = q4dVar.a;
                        if (str4 != null && !TextUtils.equals(this.S, str4)) {
                            i5++;
                        }
                    }
                    if (this.T == q4dVar.b) {
                        int i6 = this.U;
                        if (i6 != q4dVar.c) {
                            continue;
                        } else if (this.V != q4dVar.d) {
                            continue;
                        } else if (this.W != q4dVar.e) {
                            continue;
                        } else if (i6 == 0 || this.X == q4dVar.f) {
                            break;
                        }
                    } else {
                        continue;
                    }
                    i5++;
                } else {
                    if (obj3 instanceof q4d) {
                        q4dVar = (q4d) obj3;
                        if (q4dVar.settings != null && TextUtils.equals(this.S, q4dVar.slug) && this.T == yle.a1(q4dVar.settings.background_color) && this.U == yle.a1(q4dVar.settings.second_background_color) && this.V == yle.a1(q4dVar.settings.third_background_color) && this.W == yle.a1(q4dVar.settings.fourth_background_color) && ((this.U == 0 || this.X == nm.u1(q4dVar.settings.rotation, false)) && Math.abs(yle.U0(q4dVar.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
                            break;
                        }
                    } else {
                        continue;
                    }
                    i5++;
                }
            }
            if (q4dVar instanceof m4d) {
                q4d q4dVar4 = q4dVar;
                tle tleVar = yle.I.m0;
                n4d n4dVar = q4dVar4.settings;
                if (n4dVar != null && this.T == yle.a1(n4dVar.background_color) && this.U == yle.a1(q4dVar4.settings.second_background_color) && this.V == yle.a1(q4dVar4.settings.third_background_color) && this.W == yle.a1(q4dVar4.settings.fourth_background_color) && (this.U == 0 || this.V != 0 || this.X == nm.u1(q4dVar4.settings.rotation, false) || Math.abs(yle.U0(q4dVar4.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
                    str2 = this.S;
                    q4dVar3 = null;
                    obj2 = q4dVar;
                } else {
                    str2 = "";
                    q4dVar3 = q4dVar4;
                    obj2 = null;
                }
                str = str2;
                q4dVar2 = q4dVar3;
                obj = obj2;
                j = q4dVar4.id;
            } else {
                str = this.S;
                j = (!(q4dVar instanceof mxf) || (m4dVar = q4dVar.k) == null) ? 0L : m4dVar.id;
                obj = q4dVar;
                q4dVar2 = null;
            }
            final boolean o = yle.B0().o();
            try {
                Collections.sort(arrayList, new Comparator() { // from class: gxf
                    /* JADX WARN: Code restructure failed: missing block: B:41:0x0072, code lost:
                    
                        if (r7 == false) goto L36;
                     */
                    @Override // java.util.Comparator
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final int compare(Object obj4, Object obj5) {
                        ArrayList arrayList2 = WallpapersListActivity.this.b0;
                        if (obj4 instanceof mxf) {
                            obj4 = ((mxf) obj4).k;
                        }
                        if (obj5 instanceof mxf) {
                            obj5 = ((mxf) obj5).k;
                        }
                        if (!(obj4 instanceof m4d) || !(obj5 instanceof m4d)) {
                            return 0;
                        }
                        m4d m4dVar2 = (m4d) obj4;
                        m4d m4dVar3 = (m4d) obj5;
                        long j2 = j;
                        if (j2 == 0) {
                            String str5 = m4dVar2.slug;
                            String str6 = str;
                            if (str6.equals(str5)) {
                                return -1;
                            }
                            if (str6.equals(m4dVar3.slug)) {
                                return 1;
                            }
                        } else {
                            if (m4dVar2.id == j2) {
                                return -1;
                            }
                            if (m4dVar3.id == j2) {
                                return 1;
                            }
                        }
                        boolean z = o;
                        if (!z) {
                            if ("qeZWES8rGVIEAAAARfWlK1lnfiI".equals(m4dVar2.slug)) {
                                return -1;
                            }
                            if ("qeZWES8rGVIEAAAARfWlK1lnfiI".equals(m4dVar3.slug)) {
                                return 1;
                            }
                        }
                        int indexOf = arrayList2.indexOf(m4dVar2);
                        int indexOf2 = arrayList2.indexOf(m4dVar3);
                        boolean z2 = m4dVar2.dark;
                        boolean z3 = m4dVar3.dark;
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
                ug4.g(e, true);
            }
            if (yle.f1() && TextUtils.isEmpty(yle.e0)) {
                nxf nxfVar3 = this.I;
                if (nxfVar3 == null) {
                    nxfVar3 = new nxf();
                    nxfVar3.a = "t";
                    nxfVar3.b = -2;
                    nxfVar3.c = -2;
                    this.I = nxfVar3;
                }
                arrayList.add(0, nxfVar3);
            } else {
                this.I = null;
            }
            xle xleVar = yle.I;
            if (TextUtils.isEmpty(this.S) || (!"d".equals(this.S) && obj == null)) {
                if ("c".equals(this.S) || (i2 = this.T) == 0) {
                    int i7 = this.T;
                    if (i7 != 0) {
                        int i8 = this.U;
                        if (i8 == 0 || (i = this.V) == 0) {
                            mxfVar = new mxf(i7, i8, this.X, this.S);
                            this.x = mxfVar;
                        } else {
                            mxfVar = new mxf(i7, i8, i, this.W, this.S);
                            this.x = mxfVar;
                            mxfVar.f = this.X;
                        }
                        arrayList.add(0, mxfVar);
                    } else if (xleVar.m0 != null && !hashMap.containsKey(this.S)) {
                        nxf nxfVar4 = new nxf(qwf.e(xleVar.m0.a), qwf.e(xleVar.m0.b), this.S);
                        this.y = nxfVar4;
                        arrayList.add(this.I != null ? 1 : 0, nxfVar4);
                    }
                } else if (xleVar.m0 != null) {
                    mxf mxfVar6 = new mxf(this.S, i2, this.U, this.V, this.W, this.X, this.Y, this.Z);
                    this.x = mxfVar6;
                    mxfVar6.g = q4dVar2;
                    arrayList.add(0, mxfVar6);
                }
            } else if (obj == null && this.T != 0 && "c".equals(this.S)) {
                int i9 = this.U;
                if (i9 == 0 || (i3 = this.V) == 0 || (i4 = this.W) == 0) {
                    mxfVar2 = new mxf(this.T, i9, this.X, this.S);
                    this.x = mxfVar2;
                } else {
                    mxfVar2 = new mxf(this.T, i9, i3, i4, this.S);
                    this.x = mxfVar2;
                    mxfVar2.f = this.X;
                }
                arrayList.add(0, mxfVar2);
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
        ze zeVar = new ze(3, null, getParentActivity());
        this.P = zeVar;
        zeVar.m0 = false;
        zeVar.show();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new rod(), new dra(this, (byte) 24));
    }

    public final void L0(int i) {
        if (getParentActivity() == null || this.J.getAdapter() == this.L) {
            return;
        }
        if (i == this.uploadImageRow) {
            this.Q.F();
            return;
        }
        if (i == this.b) {
            WallpapersListActivity wallpapersListActivity = new WallpapersListActivity(1);
            wallpapersListActivity.g0 = this.g0;
            presentFragment(wallpapersListActivity);
        } else if (i == this.e) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fj6.M0(2131745634, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131745635, null);
            alertDialog$Builder.j(fj6.M0(2131745646, null), new hxf(this));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, null);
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
                if (obj instanceof m4d) {
                    long j3 = ((m4d) obj).id;
                    if (j3 >= 0) {
                        j2 = zz6.s(j2, j3);
                    }
                }
            }
            j = j2;
        }
        cod codVar = new cod();
        codVar.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(codVar, new la1(this, z, (byte) 13)), this.classGuid);
    }

    public final void N0(t32 t32Var, Object obj, int i) {
        Object obj2 = obj;
        boolean z = true;
        if (this.simpleActionBar.N()) {
            Object obj3 = obj2 instanceof mxf ? ((mxf) obj2).k : obj2;
            if (obj3 instanceof m4d) {
                m4d m4dVar = (m4d) obj3;
                long j = m4dVar.id;
                LongSparseArray longSparseArray = this.i0;
                int indexOfKey = longSparseArray.indexOfKey(j);
                long j2 = m4dVar.id;
                if (indexOfKey >= 0) {
                    longSparseArray.remove(j2);
                } else {
                    longSparseArray.put(j2, obj2);
                }
                int size = longSparseArray.size();
                gva gvaVar = this.simpleActionBar;
                if (size == 0) {
                    gvaVar.M();
                } else {
                    gvaVar.a0(longSparseArray.size(), true);
                }
                this.j0 = false;
                t32Var.c(i, longSparseArray.indexOfKey(m4dVar.id) >= 0, true);
                return;
            }
            return;
        }
        boolean z2 = obj2 instanceof q4d;
        Bitmap bitmap = null;
        String str = z2 ? ((q4d) obj2).slug : obj2 instanceof mxf ? ((mxf) obj2).a : obj2 instanceof nxf ? ((nxf) obj2).a : null;
        if (z2) {
            q4d q4dVar = (q4d) obj2;
            if (q4dVar.pattern) {
                String str2 = q4dVar.slug;
                n4d n4dVar = q4dVar.settings;
                mxf mxfVar = new mxf(str2, n4dVar.background_color, n4dVar.second_background_color, n4dVar.third_background_color, n4dVar.fourth_background_color, nm.u1(n4dVar.rotation, false), r1.intensity / 100.0f, q4dVar.settings.motion);
                mxfVar.g = q4dVar;
                mxfVar.k = q4dVar;
                obj2 = mxfVar;
            }
        }
        ag2 ag2Var = new ag2(obj2, bitmap, z, (byte) 4);
        if (this.r) {
            ag2Var.N1 = new hxf(this);
        }
        if (this.S.equals(str)) {
            ag2Var.q1(this.a0, this.Z, this.Y);
        }
        ag2Var.Z0 = this.g0;
        if (ag2Var.b == 1 || (ag2Var.G1 instanceof mxf)) {
            ((mxf) ag2Var.G1).getClass();
        }
        ag2Var.p1(0L);
        ai0 ai0Var = new ai0();
        ai0Var.a = true;
        ag2Var.a.a = this.resourceProvider;
        ai0Var.c = new uua((byte) 24);
        ai0Var.e = true;
        showAsSheet(ag2Var, ai0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean O0(t32 t32Var, Object obj, int i) {
        boolean z = this.r;
        if (z != 2 && z != 3) {
            Object obj2 = obj instanceof mxf ? ((mxf) obj).k : obj;
            if (!this.simpleActionBar.N() && getParentActivity() != null && (obj2 instanceof m4d)) {
                nm.x1(getParentActivity().getCurrentFocus());
                this.i0.put(((m4d) obj2).id, obj);
                this.simpleActionBar.a0(1, false);
                this.j0 = false;
                this.simpleActionBar.h0();
                t32Var.c(i, true, true);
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
        oxf oxfVar = this.K;
        if (oxfVar != null) {
            this.j0 = true;
            oxfVar.f();
        }
    }

    public final void Q0() {
        int childCount = this.J.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.J.getChildAt(i);
            if (childAt instanceof owf) {
                owf owfVar = (owf) childAt;
                for (int i2 = 0; i2 < 5; i2++) {
                    owfVar.c(i2, false, true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.Y6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        paint.setStrokeWidth(nm.M(1.0f));
        this.w.setStyle(Paint.Style.STROKE);
        this.w.setColor(855638016);
        this.Q = new vn2(getParentActivity(), this, new whe(this, (byte) 6));
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.r;
        if (z == 0) {
            this.simpleActionBar.setTitle(fj6.M0(2131752168, null));
        } else if (z == 2) {
            this.simpleActionBar.setTitle("Channel Wallpaper");
        } else if (z == 1) {
            this.simpleActionBar.setTitle(fj6.M0(2131745185, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new kxf(this));
        boolean z2 = false;
        Object[] objArr = 0;
        if (z == 0) {
            nva a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
            a.O();
            a.H0 = new s30(this, (byte) 26);
            this.N = a;
            a.setSearchFieldHint(fj6.M0(2131745345, null));
            mva B = this.simpleActionBar.B();
            B.c(3, R.drawable.msg_forward, nm.M(54.0f), fj6.M0(2131750505, null));
            B.c(4, R.drawable.msg_delete, nm.M(54.0f), fj6.M0(2131751521, null));
            this.i0.clear();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.J = ch9Var;
        ch9Var.z1();
        ch9 ch9Var2 = this.J;
        int i = yle.U6;
        ane.h(i, getResourceProvider(), ch9Var2);
        this.J.setHorizontalScrollBarEnabled(false);
        this.J.setVerticalScrollBarEnabled(false);
        this.J.setItemAnimator(null);
        this.J.setLayoutAnimation(null);
        ch9 ch9Var3 = this.J;
        lt ltVar = new lt((byte) 19, b, z2);
        this.M = ltVar;
        ch9Var3.setLayoutManager(ltVar);
        frameLayout.addView(this.J, euh.e(-1, -1, 51));
        ch9 ch9Var4 = this.J;
        oxf oxfVar = new oxf(objArr == true ? 1 : 0, context, this);
        this.K = oxfVar;
        ch9Var4.setAdapter(oxfVar);
        this.L = new pxf(this, context);
        ane.H(this.J, yle.Y7, null);
        this.J.setOnItemClickListener(new v5f(this, b));
        this.J.setOnScrollListener(new aua(this, (byte) 25));
        h64 h64Var = new h64(context, null);
        this.O = h64Var;
        h64Var.setVisibility(8);
        this.O.setShowAtCenter(true);
        ane.h(i, null, this.O);
        this.O.setText(fj6.M0(2131747703, null));
        this.J.setEmptyView(this.O);
        frameLayout.addView(this.O, euh.c(-1.0f, -1));
        P0();
        return this.fragmentView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        ArrayList arrayList;
        mxf mxfVar;
        HashMap hashMap;
        n4d n4dVar;
        int i3;
        boolean z2;
        n4d n4dVar2;
        n4d n4dVar3;
        boolean z3 = true;
        if (i != ex7.n4) {
            if (i != ex7.I4) {
                if (i == ex7.o4) {
                    getMessagesStorage().q0();
                    return;
                }
                return;
            }
            ch9 ch9Var = this.J;
            if (ch9Var != null) {
                ch9Var.n1();
            }
            gva gvaVar = this.simpleActionBar;
            if (gvaVar != null) {
                gvaVar.y(true);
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
            m4d m4dVar = (m4d) arrayList2.get(i4);
            if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(m4dVar.slug)) {
                arrayList = arrayList2;
                hashMap = hashMap2;
                z = z5;
            } else {
                if (m4dVar instanceof q4d) {
                    TLRPC.Document document = m4dVar.document;
                    if (!(document instanceof TLRPC.TL_documentEmpty)) {
                        if (!m4dVar.pattern || document == null) {
                            z = z5;
                        } else {
                            z = z5;
                            if (!hashMap2.containsKey(Long.valueOf(document.id))) {
                                this.g0.add(m4dVar);
                                hashMap2.put(Long.valueOf(m4dVar.document.id), m4dVar);
                            }
                        }
                        hashMap3.put(m4dVar.slug, m4dVar);
                        if (z != z3 && ((!(z2 = m4dVar.pattern) || ((n4dVar3 = m4dVar.settings) != null && n4dVar3.background_color != 0)) && ((z != 2 || z2) && (yle.I.o() || (n4dVar2 = m4dVar.settings) == null || n4dVar2.intensity >= 0)))) {
                            arrayList4.add(m4dVar);
                        }
                        arrayList = arrayList2;
                        hashMap = hashMap2;
                    }
                }
                z = z5;
                n4d n4dVar4 = m4dVar.settings;
                int i5 = n4dVar4.background_color;
                if (i5 != 0) {
                    int i6 = n4dVar4.second_background_color;
                    if (i6 == 0 || (i3 = n4dVar4.third_background_color) == 0) {
                        arrayList = arrayList2;
                        hashMap = hashMap2;
                        mxfVar = new mxf(i5, i6, n4dVar4.rotation, null);
                    } else {
                        arrayList = arrayList2;
                        mxfVar = new mxf(i5, i6, i3, n4dVar4.fourth_background_color, null);
                        hashMap = hashMap2;
                    }
                    mxfVar.a = m4dVar.slug;
                    mxfVar.h = n4dVar4.intensity / 100.0f;
                    mxfVar.f = nm.u1(n4dVar4.rotation, false);
                    mxfVar.k = m4dVar;
                    if (m4dVar.id < 0) {
                        String a = mxfVar.a();
                        if (hashMap4.containsKey(a)) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(m4dVar);
                        } else {
                            arrayList3.add(mxfVar);
                            hashMap4.put(a, mxfVar);
                        }
                    }
                    if (yle.I.o() || (n4dVar = m4dVar.settings) == null || n4dVar.intensity >= 0) {
                        arrayList4.add(mxfVar);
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
                cn7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new cm7(messagesStorage, ((m4d) arrayList6.get(i7)).id, (byte) 3));
            }
        }
        this.S = yle.I0();
        J0();
        M0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.J;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.U6));
        arrayList.add(new cne(this.O, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
        arrayList.add(new cne(this.O, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
        arrayList.add(new cne(this.O, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.Q.x(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ch9 ch9Var = this.J;
        if (ch9Var != null) {
            ch9Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 11));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = ex7.n4;
        boolean z = this.r;
        if (z == 0 || z == 2) {
            ex7.e().b(this, i);
            ex7.e().b(this, ex7.I4);
            ex7.e().b(this, ex7.o4);
            getMessagesStorage().q0();
        } else {
            I0(this.e0, yle.I.o());
            if (z == 1 && this.g0.isEmpty()) {
                ex7.e().b(this, i);
                getMessagesStorage().q0();
            }
        }
        return super.onFragmentCreate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        int i = ex7.n4;
        boolean z = this.r;
        if (z == 0 || z == 2) {
            pxf pxfVar = this.L;
            if (pxfVar.s != 0) {
                ConnectionsManager.getInstance(pxfVar.I.currentAccount).cancelRequest(pxfVar.s, true);
                pxfVar.s = 0;
            }
            ex7.e().n(this, i);
            ex7.e().n(this, ex7.I4);
            ex7.e().n(this, ex7.o4);
        } else if (z == 1) {
            ex7.e().n(this, i);
        }
        this.Q.getClass();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        mk7.g1();
        tle tleVar = yle.I.m0;
        if (tleVar != null) {
            String str = tleVar.c;
            this.S = str;
            if (str == null) {
                this.S = "";
            }
            this.T = tleVar.d;
            this.U = tleVar.e;
            this.V = tleVar.f;
            this.W = tleVar.g;
            this.X = tleVar.h;
            this.Y = tleVar.k;
            this.Z = tleVar.j;
            this.a0 = tleVar.i;
        } else {
            this.S = yle.f1() ? "t" : "d";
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
        ch9 ch9Var = this.J;
        if (ch9Var != null) {
            ch9Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 11));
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
