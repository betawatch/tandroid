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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class WallpapersListActivity extends org.telegram.ui.ActionBar.e implements a38 {
    public static final int[][] k0 = {new int[]{-2368069, -9722489, -2762611, -7817084}, new int[]{-7487253, -4599318, -3755537, -1320977}, new int[]{-6832405, -5117462, -3755537, -1067044}, new int[]{-7676942, -7827988, -1859606, -9986835}, new int[]{-5190165, -6311702, -4461867, -5053475}, new int[]{-2430264, -6114049, -1258497, -4594945}, new int[]{-2298990, -7347754, -9985038, -8006011}, new int[]{-1399954, -990074, -876865, -1523602}, new int[]{-15438, -1916673, -6222, -471346}, new int[]{-2891798}, new int[]{-5913125}, new int[]{-9463352}, new int[]{-2956375}, new int[]{-5974898}, new int[]{-8537234}, new int[]{-1647186}, new int[]{-2769263}, new int[]{-3431303}, new int[]{-1326919}, new int[]{-2054243}, new int[]{-3573648}, new int[]{-1328696}, new int[]{-2056777}, new int[]{-2984557}, new int[]{-2440467}, new int[]{-2906649}, new int[]{-4880430}, new int[]{-4013331}, new int[]{-5921305}, new int[]{-8421424}, new int[]{-4005139}, new int[]{-5908761}, new int[]{-8406320}, new int[]{-2702663}, new int[]{-6518654}, new int[]{-16777216}};
    public static final int[][] l0 = {new int[]{-14797481, -15394250, -14924974, -14006975}, new int[]{-14867905, -14870478, -14997181, -15460815}, new int[]{-14666695, -15720408, -14861254, -15260107}, new int[]{-14932175, -15066075, -14208965, -15000799}, new int[]{-12968902, -14411460, -13029826, -15067598}, new int[]{-13885157, -12307670, -14542561, -12899018}, new int[]{-14797481, -15196106, -14924974, -15325638}, new int[]{-15658442, -15449521, -16047308, -12897955}, new int[]{-13809610, -15258855, -13221071, -15715791}, new int[]{-14865092}, new int[]{-15656154}, new int[]{-16051170}, new int[]{-14731745}, new int[]{-15524075}, new int[]{-15853808}, new int[]{-13685209}, new int[]{-14014945}, new int[]{-15132649}, new int[]{-12374480}, new int[]{-13755362}, new int[]{-14740716}, new int[]{-12374468}, new int[]{-13755352}, new int[]{-14740709}, new int[]{-12833213}, new int[]{-14083026}, new int[]{-14872031}, new int[]{-13554109}, new int[]{-14803922}, new int[]{-15461855}, new int[]{-13680833}, new int[]{-14602960}, new int[]{-15458784}, new int[]{-14211804}, new int[]{-15132906}, new int[]{-16777216}};
    public static final int[] m0 = {-16746753, -65536, -30208, -13824, -16718798, -14702165, -9240406, -409915, -9224159, -16777216, -10725281, -1};
    public static final String[] n0 = {"Blue", "Red", "Orange", "Yellow", "Green", "Teal", "Purple", "Pink", "Brown", "Black", "Gray", "White"};
    public static final int[] o0 = {2131753630, 2131745907, 2131747333, 2131742192, 2131749145, 2131743702, 2131746140, 2131746798, 2131752822, 2131753651, 2131749146, 2131742229};
    public g3f H;
    public h3f I;
    public oo9 J;
    public i3f K;
    public j3f L;
    public yt M;
    public u4b N;
    public w94 O;
    public df P;
    public jq2 Q;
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
    public g3f x;
    public h3f y;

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
                arrayList.add(new g3f(iArr[0], 0, 45, "c"));
            } else {
                arrayList.add(new g3f(iArr[0], iArr[1], iArr[2], iArr[3], "c"));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v14, types: [org.telegram.tgnet.TLRPC$TL_wallPaper, org.telegram.tgnet.TLRPC$WallPaper] */
    /* JADX WARN: Type inference failed for: r5v15, types: [g3f] */
    public final void J0() {
        HashMap hashMap;
        TLRPC.TL_wallPaper tL_wallPaper;
        final String str;
        final long j;
        Object obj;
        TLRPC.TL_wallPaper tL_wallPaper2;
        TLRPC.WallPaper wallPaper;
        g3f g3fVar;
        int i;
        int i2;
        g3f g3fVar2;
        int i3;
        int i4;
        String str2;
        TLRPC.TL_wallPaper tL_wallPaper3;
        Object obj2;
        ?? r0 = this.r;
        if (r0 == 0 || r0 == 2) {
            kq7.g1();
            g3f g3fVar3 = this.x;
            ArrayList arrayList = this.e0;
            if (g3fVar3 != null) {
                arrayList.remove(g3fVar3);
                this.x = null;
            }
            h3f h3fVar = this.y;
            if (h3fVar != null) {
                arrayList.remove(h3fVar);
                this.y = null;
            }
            g3f g3fVar4 = this.H;
            if (g3fVar4 == null) {
                g3f g3fVar5 = new g3f(-2368069, -9722489, -2762611, -7817084, "d");
                this.H = g3fVar5;
                g3fVar5.h = 0.34f;
            } else {
                arrayList.remove(g3fVar4);
            }
            h3f h3fVar2 = this.I;
            if (h3fVar2 != null) {
                arrayList.remove(h3fVar2);
            }
            int size = arrayList.size();
            int i5 = 0;
            while (true) {
                hashMap = this.c0;
                if (i5 >= size) {
                    tL_wallPaper = 0;
                    break;
                }
                Object obj3 = arrayList.get(i5);
                if (obj3 instanceof g3f) {
                    tL_wallPaper = (g3f) obj3;
                    String str3 = tL_wallPaper.a;
                    if (str3 != null) {
                        tL_wallPaper.g = (TLRPC.TL_wallPaper) hashMap.get(str3);
                    }
                    if (!"c".equals(tL_wallPaper.a)) {
                        String str4 = tL_wallPaper.a;
                        if (str4 != null && !TextUtils.equals(this.S, str4)) {
                            i5++;
                        }
                    }
                    if (this.T == tL_wallPaper.b) {
                        int i6 = this.U;
                        if (i6 != tL_wallPaper.c) {
                            continue;
                        } else if (this.V != tL_wallPaper.d) {
                            continue;
                        } else if (this.W != tL_wallPaper.e) {
                            continue;
                        } else if (i6 == 0 || this.X == tL_wallPaper.f) {
                            break;
                        }
                    } else {
                        continue;
                    }
                    i5++;
                } else {
                    if (obj3 instanceof TLRPC.TL_wallPaper) {
                        tL_wallPaper = (TLRPC.TL_wallPaper) obj3;
                        if (tL_wallPaper.settings != null && TextUtils.equals(this.S, tL_wallPaper.slug) && this.T == ord.a1(tL_wallPaper.settings.background_color) && this.U == ord.a1(tL_wallPaper.settings.second_background_color) && this.V == ord.a1(tL_wallPaper.settings.third_background_color) && this.W == ord.a1(tL_wallPaper.settings.fourth_background_color) && ((this.U == 0 || this.X == an.u1(tL_wallPaper.settings.rotation, false)) && Math.abs(ord.U0(tL_wallPaper.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
                            break;
                        }
                    } else {
                        continue;
                    }
                    i5++;
                }
            }
            if (tL_wallPaper instanceof TLRPC.WallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper4 = tL_wallPaper;
                jrd jrdVar = ord.I.m0;
                TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper4.settings;
                if (wallPaperSettings != null && this.T == ord.a1(wallPaperSettings.background_color) && this.U == ord.a1(tL_wallPaper4.settings.second_background_color) && this.V == ord.a1(tL_wallPaper4.settings.third_background_color) && this.W == ord.a1(tL_wallPaper4.settings.fourth_background_color) && (this.U == 0 || this.V != 0 || this.X == an.u1(tL_wallPaper4.settings.rotation, false) || Math.abs(ord.U0(tL_wallPaper4.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
                    str2 = this.S;
                    tL_wallPaper3 = null;
                    obj2 = tL_wallPaper;
                } else {
                    str2 = "";
                    tL_wallPaper3 = tL_wallPaper4;
                    obj2 = null;
                }
                str = str2;
                tL_wallPaper2 = tL_wallPaper3;
                obj = obj2;
                j = tL_wallPaper4.id;
            } else {
                str = this.S;
                j = (!(tL_wallPaper instanceof g3f) || (wallPaper = tL_wallPaper.k) == null) ? 0L : wallPaper.id;
                obj = tL_wallPaper;
                tL_wallPaper2 = null;
            }
            final boolean o = ord.B0().o();
            try {
                Collections.sort(arrayList, new Comparator() { // from class: a3f
                    /* JADX WARN: Code restructure failed: missing block: B:41:0x0072, code lost:
                    
                        if (r7 == false) goto L36;
                     */
                    @Override // java.util.Comparator
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final int compare(Object obj4, Object obj5) {
                        ArrayList arrayList2 = WallpapersListActivity.this.b0;
                        if (obj4 instanceof g3f) {
                            obj4 = ((g3f) obj4).k;
                        }
                        if (obj5 instanceof g3f) {
                            obj5 = ((g3f) obj5).k;
                        }
                        if (!(obj4 instanceof TLRPC.WallPaper) || !(obj5 instanceof TLRPC.WallPaper)) {
                            return 0;
                        }
                        TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) obj4;
                        TLRPC.WallPaper wallPaper3 = (TLRPC.WallPaper) obj5;
                        long j2 = j;
                        if (j2 == 0) {
                            String str5 = wallPaper2.slug;
                            String str6 = str;
                            if (str6.equals(str5)) {
                                return -1;
                            }
                            if (str6.equals(wallPaper3.slug)) {
                                return 1;
                            }
                        } else {
                            if (wallPaper2.id == j2) {
                                return -1;
                            }
                            if (wallPaper3.id == j2) {
                                return 1;
                            }
                        }
                        boolean z = o;
                        if (!z) {
                            if ("qeZWES8rGVIEAAAARfWlK1lnfiI".equals(wallPaper2.slug)) {
                                return -1;
                            }
                            if ("qeZWES8rGVIEAAAARfWlK1lnfiI".equals(wallPaper3.slug)) {
                                return 1;
                            }
                        }
                        int indexOf = arrayList2.indexOf(wallPaper2);
                        int indexOf2 = arrayList2.indexOf(wallPaper3);
                        boolean z2 = wallPaper2.dark;
                        boolean z3 = wallPaper3.dark;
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
                mk4.g(e, true);
            }
            if (ord.f1() && TextUtils.isEmpty(ord.e0)) {
                h3f h3fVar3 = this.I;
                if (h3fVar3 == null) {
                    h3fVar3 = new h3f();
                    h3fVar3.a = "t";
                    h3fVar3.b = -2;
                    h3fVar3.c = -2;
                    this.I = h3fVar3;
                }
                arrayList.add(0, h3fVar3);
            } else {
                this.I = null;
            }
            nrd nrdVar = ord.I;
            if (TextUtils.isEmpty(this.S) || (!"d".equals(this.S) && obj == null)) {
                if ("c".equals(this.S) || (i2 = this.T) == 0) {
                    int i7 = this.T;
                    if (i7 != 0) {
                        int i8 = this.U;
                        if (i8 == 0 || (i = this.V) == 0) {
                            g3fVar = new g3f(i7, i8, this.X, this.S);
                            this.x = g3fVar;
                        } else {
                            g3fVar = new g3f(i7, i8, i, this.W, this.S);
                            this.x = g3fVar;
                            g3fVar.f = this.X;
                        }
                        arrayList.add(0, g3fVar);
                    } else if (nrdVar.m0 != null && !hashMap.containsKey(this.S)) {
                        h3f h3fVar4 = new h3f(l2f.e(nrdVar.m0.a), l2f.e(nrdVar.m0.b), this.S);
                        this.y = h3fVar4;
                        arrayList.add(this.I != null ? 1 : 0, h3fVar4);
                    }
                } else if (nrdVar.m0 != null) {
                    g3f g3fVar6 = new g3f(this.S, i2, this.U, this.V, this.W, this.X, this.Y, this.Z);
                    this.x = g3fVar6;
                    g3fVar6.g = tL_wallPaper2;
                    arrayList.add(0, g3fVar6);
                }
            } else if (obj == null && this.T != 0 && "c".equals(this.S)) {
                int i9 = this.U;
                if (i9 == 0 || (i3 = this.V) == 0 || (i4 = this.W) == 0) {
                    g3fVar2 = new g3f(this.T, i9, this.X, this.S);
                    this.x = g3fVar2;
                } else {
                    g3fVar2 = new g3f(this.T, i9, i3, i4, this.S);
                    this.x = g3fVar2;
                    g3fVar2.f = this.X;
                }
                arrayList.add(0, g3fVar2);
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
        if (this.simpleActionBar.M()) {
            this.i0.clear();
            this.simpleActionBar.L();
            Q0();
        }
        df dfVar = new df(3, null, getParentActivity());
        this.P = dfVar;
        dfVar.m0 = false;
        dfVar.show();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new rtc(), new sja(this, (byte) 25));
    }

    public final void L0(int i) {
        if (getParentActivity() == null || this.J.getAdapter() == this.L) {
            return;
        }
        if (i == this.uploadImageRow) {
            this.Q.B();
            return;
        }
        if (i == this.b) {
            WallpapersListActivity wallpapersListActivity = new WallpapersListActivity(1);
            wallpapersListActivity.g0 = this.g0;
            presentFragment(wallpapersListActivity);
        } else if (i == this.e) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qo6.M0(2131745667, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131745668, null);
            alertDialog$Builder.j(qo6.M0(2131745679, null), new b3f(this));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, null);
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
                if (obj instanceof TLRPC.WallPaper) {
                    long j3 = ((TLRPC.WallPaper) obj).id;
                    if (j3 >= 0) {
                        j2 = q57.s(j2, j3);
                    }
                }
            }
            j = j2;
        }
        ctc ctcVar = new ctc();
        ctcVar.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(ctcVar, new pb1((byte) 13, this, z)), this.classGuid);
    }

    public final void N0(q52 q52Var, Object obj, int i) {
        Object obj2 = obj;
        boolean z = true;
        if (this.simpleActionBar.M()) {
            Object obj3 = obj2 instanceof g3f ? ((g3f) obj2).k : obj2;
            if (obj3 instanceof TLRPC.WallPaper) {
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj3;
                long j = wallPaper.id;
                LongSparseArray longSparseArray = this.i0;
                int indexOfKey = longSparseArray.indexOfKey(j);
                long j2 = wallPaper.id;
                if (indexOfKey >= 0) {
                    longSparseArray.remove(j2);
                } else {
                    longSparseArray.put(j2, obj2);
                }
                int size = longSparseArray.size();
                n4b n4bVar = this.simpleActionBar;
                if (size == 0) {
                    n4bVar.L();
                } else {
                    n4bVar.Z(longSparseArray.size(), true);
                }
                this.j0 = false;
                q52Var.c(i, longSparseArray.indexOfKey(wallPaper.id) >= 0, true);
                return;
            }
            return;
        }
        boolean z2 = obj2 instanceof TLRPC.TL_wallPaper;
        Bitmap bitmap = null;
        String str = z2 ? ((TLRPC.TL_wallPaper) obj2).slug : obj2 instanceof g3f ? ((g3f) obj2).a : obj2 instanceof h3f ? ((h3f) obj2).a : null;
        if (z2) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
            if (tL_wallPaper.pattern) {
                String str2 = tL_wallPaper.slug;
                TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
                g3f g3fVar = new g3f(str2, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, an.u1(wallPaperSettings.rotation, false), r1.intensity / 100.0f, tL_wallPaper.settings.motion);
                g3fVar.g = tL_wallPaper;
                g3fVar.k = tL_wallPaper;
                obj2 = g3fVar;
            }
        }
        ii2 ii2Var = new ii2(obj2, bitmap, z, (byte) 4);
        if (this.r) {
            ii2Var.N1 = new b3f(this);
        }
        if (this.S.equals(str)) {
            boolean z3 = this.a0;
            boolean z4 = this.Z;
            float f = this.Y;
            ii2Var.K1 = z3;
            ii2Var.J1 = z4;
            ii2Var.s1 = f;
        }
        ii2Var.Z0 = this.g0;
        if (ii2Var.b == 1 || (ii2Var.G1 instanceof g3f)) {
            ((g3f) ii2Var.G1).getClass();
        }
        ii2Var.p1(0L);
        ti0 ti0Var = new ti0();
        ti0Var.a = true;
        ii2Var.a.a = this.resourceProvider;
        ti0Var.c = new wbb((byte) 20);
        ti0Var.e = true;
        showAsSheet(ii2Var, ti0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean O0(q52 q52Var, Object obj, int i) {
        boolean z = this.r;
        if (z != 2 && z != 3) {
            Object obj2 = obj instanceof g3f ? ((g3f) obj).k : obj;
            if (!this.simpleActionBar.M() && getParentActivity() != null && (obj2 instanceof TLRPC.WallPaper)) {
                an.x1(getParentActivity().getCurrentFocus());
                this.i0.put(((TLRPC.WallPaper) obj2).id, obj);
                this.simpleActionBar.Z(1, false);
                this.j0 = false;
                this.simpleActionBar.h0();
                q52Var.c(i, true, true);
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
        i3f i3fVar = this.K;
        if (i3fVar != null) {
            this.j0 = true;
            i3fVar.f();
        }
    }

    public final void Q0() {
        int childCount = this.J.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.J.getChildAt(i);
            if (childAt instanceof j2f) {
                j2f j2fVar = (j2f) childAt;
                for (int i2 = 0; i2 < 5; i2++) {
                    j2fVar.c(i2, false, true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.Y6));
        hashSet.add(Integer.valueOf(ord.Z6));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        paint.setStrokeWidth(an.M(1.0f));
        this.w.setStyle(Paint.Style.STROKE);
        this.w.setColor(855638016);
        this.Q = new jq2(getParentActivity(), this, new c3f(this));
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.r;
        if (z == 0) {
            this.simpleActionBar.setTitle(qo6.M0(2131752168, null));
        } else if (z == 2) {
            this.simpleActionBar.setTitle("Channel Wallpaper");
        } else if (z == 1) {
            this.simpleActionBar.setTitle(qo6.M0(2131745218, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new e3f(this));
        boolean z2 = false;
        if (z == 0) {
            u4b a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
            a.N();
            a.H0 = new h40(this, (byte) 25);
            this.N = a;
            a.setSearchFieldHint(qo6.M0(2131745378, null));
            t4b B = this.simpleActionBar.B();
            B.c(3, R.drawable.msg_forward, an.M(54.0f), qo6.M0(2131750505, null));
            B.c(4, R.drawable.msg_delete, an.M(54.0f), qo6.M0(2131751521, null));
            this.i0.clear();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.J = oo9Var;
        oo9Var.z1();
        oo9 oo9Var2 = this.J;
        int i = ord.U6;
        qsd.h(i, getResourceProvider(), oo9Var2);
        this.J.setHorizontalScrollBarEnabled(false);
        this.J.setVerticalScrollBarEnabled(false);
        this.J.setItemAnimator(null);
        this.J.setLayoutAnimation(null);
        oo9 oo9Var3 = this.J;
        byte b2 = 19;
        yt ytVar = new yt(b2, b, z2);
        this.M = ytVar;
        oo9Var3.setLayoutManager(ytVar);
        frameLayout.addView(this.J, tzg.e(-1, -1, 51));
        oo9 oo9Var4 = this.J;
        i3f i3fVar = new i3f(this, context);
        this.K = i3fVar;
        oo9Var4.setAdapter(i3fVar);
        this.L = new j3f(this, context);
        qsd.H(this.J, ord.Y7, null);
        this.J.setOnItemClickListener(new kbe(this, b));
        this.J.setOnScrollListener(new ncb(this, b2));
        w94 w94Var = new w94(context, null);
        this.O = w94Var;
        w94Var.setVisibility(8);
        this.O.setShowAtCenter(true);
        qsd.h(i, null, this.O);
        this.O.setText(qo6.M0(2131747736, null));
        this.J.setEmptyView(this.O);
        frameLayout.addView(this.O, tzg.c(-1.0f, -1));
        P0();
        return this.fragmentView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        ArrayList arrayList;
        g3f g3fVar;
        HashMap hashMap;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i3;
        boolean z2;
        TLRPC.WallPaperSettings wallPaperSettings2;
        TLRPC.WallPaperSettings wallPaperSettings3;
        boolean z3 = true;
        if (i != e38.n4) {
            if (i != e38.I4) {
                if (i == e38.o4) {
                    getMessagesStorage().p0();
                    return;
                }
                return;
            }
            oo9 oo9Var = this.J;
            if (oo9Var != null) {
                oo9Var.n1();
            }
            n4b n4bVar = this.simpleActionBar;
            if (n4bVar != null) {
                n4bVar.y(true);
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
            TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) arrayList2.get(i4);
            if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(wallPaper.slug)) {
                arrayList = arrayList2;
                hashMap = hashMap2;
                z = z5;
            } else {
                if (wallPaper instanceof TLRPC.TL_wallPaper) {
                    TLRPC.Document document = wallPaper.document;
                    if (!(document instanceof TLRPC.TL_documentEmpty)) {
                        if (!wallPaper.pattern || document == null) {
                            z = z5;
                        } else {
                            z = z5;
                            if (!hashMap2.containsKey(Long.valueOf(document.id))) {
                                this.g0.add(wallPaper);
                                hashMap2.put(Long.valueOf(wallPaper.document.id), wallPaper);
                            }
                        }
                        hashMap3.put(wallPaper.slug, wallPaper);
                        if (z != z3 && ((!(z2 = wallPaper.pattern) || ((wallPaperSettings3 = wallPaper.settings) != null && wallPaperSettings3.background_color != 0)) && ((z != 2 || z2) && (ord.I.o() || (wallPaperSettings2 = wallPaper.settings) == null || wallPaperSettings2.intensity >= 0)))) {
                            arrayList4.add(wallPaper);
                        }
                        arrayList = arrayList2;
                        hashMap = hashMap2;
                    }
                }
                z = z5;
                TLRPC.WallPaperSettings wallPaperSettings4 = wallPaper.settings;
                int i5 = wallPaperSettings4.background_color;
                if (i5 != 0) {
                    int i6 = wallPaperSettings4.second_background_color;
                    if (i6 == 0 || (i3 = wallPaperSettings4.third_background_color) == 0) {
                        arrayList = arrayList2;
                        hashMap = hashMap2;
                        g3fVar = new g3f(i5, i6, wallPaperSettings4.rotation, null);
                    } else {
                        arrayList = arrayList2;
                        g3fVar = new g3f(i5, i6, i3, wallPaperSettings4.fourth_background_color, null);
                        hashMap = hashMap2;
                    }
                    g3fVar.a = wallPaper.slug;
                    g3fVar.h = wallPaperSettings4.intensity / 100.0f;
                    g3fVar.f = an.u1(wallPaperSettings4.rotation, false);
                    g3fVar.k = wallPaper;
                    if (wallPaper.id < 0) {
                        String a = g3fVar.a();
                        if (hashMap4.containsKey(a)) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(wallPaper);
                        } else {
                            arrayList3.add(g3fVar);
                            hashMap4.put(a, g3fVar);
                        }
                    }
                    if (ord.I.o() || (wallPaperSettings = wallPaper.settings) == null || wallPaperSettings.intensity >= 0) {
                        arrayList4.add(g3fVar);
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
                at7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new bs7(messagesStorage, ((TLRPC.WallPaper) arrayList6.get(i7)).id, (byte) 3));
            }
        }
        this.S = ord.I0();
        J0();
        M0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.J;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.U6));
        arrayList.add(new ssd(this.O, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.W6));
        arrayList.add(new ssd(this.O, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b6));
        arrayList.add(new ssd(this.O, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.Q.s(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        oo9 oo9Var = this.J;
        if (oo9Var != null) {
            oo9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 11));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = e38.n4;
        boolean z = this.r;
        if (z == 0 || z == 2) {
            e38.e().b(this, i);
            e38.e().b(this, e38.I4);
            e38.e().b(this, e38.o4);
            getMessagesStorage().p0();
        } else {
            I0(this.e0, ord.I.o());
            if (z == 1 && this.g0.isEmpty()) {
                e38.e().b(this, i);
                getMessagesStorage().p0();
            }
        }
        return super.onFragmentCreate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        int i = e38.n4;
        boolean z = this.r;
        if (z == 0 || z == 2) {
            j3f j3fVar = this.L;
            if (j3fVar.s != 0) {
                ConnectionsManager.getInstance(j3fVar.I.currentAccount).cancelRequest(j3fVar.s, true);
                j3fVar.s = 0;
            }
            e38.e().n(this, i);
            e38.e().n(this, e38.I4);
            e38.e().n(this, e38.o4);
        } else if (z == 1) {
            e38.e().n(this, i);
        }
        this.Q.getClass();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        kq7.g1();
        jrd jrdVar = ord.I.m0;
        if (jrdVar != null) {
            String str = jrdVar.c;
            this.S = str;
            if (str == null) {
                this.S = "";
            }
            this.T = jrdVar.d;
            this.U = jrdVar.e;
            this.V = jrdVar.f;
            this.W = jrdVar.g;
            this.X = jrdVar.h;
            this.Y = jrdVar.k;
            this.Z = jrdVar.j;
            this.a0 = jrdVar.i;
        } else {
            this.S = ord.f1() ? "t" : "d";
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
        oo9 oo9Var = this.J;
        if (oo9Var != null) {
            oo9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 11));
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
